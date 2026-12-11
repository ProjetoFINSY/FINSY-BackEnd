package mapper;

import com.finsy.apifinancas.domain.Transaction;
import com.finsy.apifinancas.domain.TransactionType;
import com.finsy.apifinancas.dto.TransactionResponseDTO;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Objects;

@Component
public class TransactionMapper {

    public TransactionResponseDTO toResponseDto(Transaction transaction) {
        BigDecimal amount = (Objects.equals(transaction.getType(), TransactionType.INCOME)
                ? transaction.getReceivedAmount()
                : transaction.getSpentAmount());

        return new TransactionResponseDTO(
                transaction.getId(),
                transaction.getType(),
                transaction.getDate(),
                transaction.getItem(),
                transaction.getExpenseCategory(),
                amount
        );
    }

}
