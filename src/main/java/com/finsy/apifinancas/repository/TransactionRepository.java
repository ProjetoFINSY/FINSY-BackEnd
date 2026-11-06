package com.finsy.apifinancas.repository;

import com.finsy.apifinancas.domain.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByUserIdOrderByDateDesc(Long userId);

    Optional<Transaction> findByIdAndUserId(Long id, Long userId);

    @Query("""
            select sum(t.receivedAmount)
            from Transaction t
            where t.user.id = :userId and t.date between :start and :end
            """)
    BigDecimal sumReceivedByUserAndPeriod(@Param("userId") Long userId,
                                          @Param("start") LocalDate start,
                                          @Param("end") LocalDate end);

    @Query("""
            select sum(t.spentAmount)
            from Transaction t
            where t.user.id = :userId and t.date between :start and :end
            """)
    BigDecimal sumSpentByUserAndPeriod(@Param("userId") Long userId,
                                       @Param("start") LocalDate start,
                                       @Param("end") LocalDate end);
}