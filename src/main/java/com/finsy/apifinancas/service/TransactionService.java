package com.finsy.apifinancas.service;
import java.util.List;

import com.finsy.apifinancas.dto.TransactionResponseDTO;
import mapper.TransactionMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.finsy.apifinancas.repository.TransactionRepository;
import com.finsy.apifinancas.domain.Transaction;
import com.finsy.apifinancas.domain.TransactionType;
import com.finsy.apifinancas.domain.User;
import com.finsy.apifinancas.dto.TransactionRequestDTO;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;

    /** Chamado pelo TransactionController (GET /transactions). Lista só as transações do usuário logado. */
    public List<TransactionResponseDTO> findAllTransactionsByUser(User user) {
        return transactionRepository
                .findByUserIdOrderByDateDesc(user.getId())
                .stream()
                .map(transactionMapper::toResponseDto)
                .toList();
    }

    /**
     * Chamado pelo TransactionController e por update()/delete() aqui.
     * Busca pelo id GARANTINDO que a transação pertence ao usuário logado.
     * Se não existir ou for de outro usuário, responde 404 — nunca revela que o registro existe.
     */
    public TransactionResponseDTO findByIdAndUser(Long id, User user) {
        Transaction transaction = transactionRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Transação não encontrada"));

        return transactionMapper.toResponseDto(transaction);
    }

    private Transaction findEntityByIdAndUser(Long id, User user) {
        return transactionRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Transação não encontrada"
                ));
    }

    /** Chamado pelo TransactionController (POST /transactions). Cria uma nova transação para o usuário logado. */
    public TransactionResponseDTO create(TransactionRequestDTO dto, User user) {
        Transaction transaction = new Transaction();
        updateTransactionFromRequest(transaction, dto);
        transaction.setUser(user);
        Transaction savedTransaction = transactionRepository.save(transaction);
        return transactionMapper.toResponseDto(savedTransaction);
    }

    /** Chamado pelo TransactionController (PUT /transactions/{id}). Atualiza uma transação já existente do usuário. */
    public TransactionResponseDTO update(Long id, TransactionRequestDTO dto, User user) {
        Transaction transaction = findEntityByIdAndUser(id, user);
        updateTransactionFromRequest(transaction, dto);
        Transaction updatedTransaction = transactionRepository.save(transaction);
        return transactionMapper.toResponseDto(updatedTransaction);
    }

    /** Chamado pelo TransactionController (DELETE /transactions/{id}). Remove uma transação do usuário. */
    public void delete(Long id, User user) {
        transactionRepository.delete(findEntityByIdAndUser(id, user));
    }

    /**
     * Chamado só por create() e update(). Valida o DTO, copia os dados para a entidade e decide
     * qual coluna de valor recebe o valor enviado (vl_recebido para receita, vl_gasto para
     * despesa), zerando a outra.
     */
    private void updateTransactionFromRequest(Transaction transaction, TransactionRequestDTO dto) {

        transaction.setType(dto.type());
        transaction.setDate(dto.date());
        transaction.setItem(dto.item());

        transaction.setExpenseCategory(dto.type() == TransactionType.EXPENSE ? dto.expenseCategory() : null);

        if (dto.type() == TransactionType.INCOME) {
            transaction.setReceivedAmount(dto.amount());
            transaction.setSpentAmount(null);
        } else {
            transaction.setSpentAmount(dto.amount());
            transaction.setReceivedAmount(null);
        }
    }

}
