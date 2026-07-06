package com.financehub.api.repository;

import com.financehub.api.entity.Transaction;
import com.financehub.api.enums.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long>, JpaSpecificationExecutor<Transaction> {
    Optional<Transaction> findByIdAndUserId(Long id, Long userId);

    @Query("""
            select coalesce(sum(t.amount), 0)
            from Transaction t
            where t.user.id = :userId and t.type = :type
              and t.occurredOn between :start and :end
            """)
    BigDecimal sumByTypeAndPeriod(@Param("userId") Long userId,
                                  @Param("type") TransactionType type,
                                  @Param("start") LocalDate start,
                                  @Param("end") LocalDate end);

    @Query("""
            select t.category.name, coalesce(sum(t.amount), 0)
            from Transaction t
            where t.user.id = :userId and t.type = com.financehub.api.enums.TransactionType.EXPENSE
              and t.occurredOn between :start and :end
            group by t.category.name
            order by sum(t.amount) desc
            """)
    List<Object[]> sumExpensesByCategory(@Param("userId") Long userId,
                                         @Param("start") LocalDate start,
                                         @Param("end") LocalDate end);
}
