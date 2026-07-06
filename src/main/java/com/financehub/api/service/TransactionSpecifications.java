package com.financehub.api.service;

import com.financehub.api.dto.TransactionFilter;
import com.financehub.api.entity.Transaction;
import org.springframework.data.jpa.domain.Specification;

public final class TransactionSpecifications {

    private TransactionSpecifications() {
    }

    public static Specification<Transaction> byFilter(Long userId, TransactionFilter filter) {
        return (root, query, cb) -> {
            var predicate = cb.equal(root.get("user").get("id"), userId);
            if (filter.type() != null) {
                predicate = cb.and(predicate, cb.equal(root.get("type"), filter.type()));
            }
            if (filter.accountId() != null) {
                predicate = cb.and(predicate, cb.equal(root.get("account").get("id"), filter.accountId()));
            }
            if (filter.categoryId() != null) {
                predicate = cb.and(predicate, cb.equal(root.get("category").get("id"), filter.categoryId()));
            }
            if (filter.startDate() != null) {
                predicate = cb.and(predicate, cb.greaterThanOrEqualTo(root.get("occurredOn"), filter.startDate()));
            }
            if (filter.endDate() != null) {
                predicate = cb.and(predicate, cb.lessThanOrEqualTo(root.get("occurredOn"), filter.endDate()));
            }
            if (filter.description() != null && !filter.description().isBlank()) {
                predicate = cb.and(predicate, cb.like(cb.lower(root.get("description")), "%" + filter.description().toLowerCase() + "%"));
            }
            return predicate;
        };
    }
}
