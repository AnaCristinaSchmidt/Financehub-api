package com.financehub.api.service;

import com.financehub.api.dto.TransactionFilter;
import com.financehub.api.entity.User;
import com.financehub.api.repository.TransactionRepository;
import com.financehub.api.util.SimplePdfWriter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final TransactionRepository transactionRepository;

    public String transactionsCsv(User user, TransactionFilter filter) {
        var rows = transactionRepository.findAll(TransactionSpecifications.byFilter(user.getId(), filter), Pageable.unpaged());
        var csv = new StringBuilder("id,date,type,description,amount,status\n");
        rows.forEach(transaction -> csv.append(transaction.getId()).append(',')
                .append(transaction.getOccurredOn()).append(',')
                .append(transaction.getType()).append(',')
                .append(escape(transaction.getDescription())).append(',')
                .append(transaction.getAmount()).append(',')
                .append(transaction.getStatus()).append('\n'));
        return csv.toString();
    }

    public byte[] transactionsPdf(User user, TransactionFilter filter) {
        var rows = transactionRepository.findAll(TransactionSpecifications.byFilter(user.getId(), filter), Pageable.unpaged());
        var lines = new ArrayList<String>();
        rows.forEach(transaction -> lines.add("%s | %s | %s | %s".formatted(
                transaction.getOccurredOn(),
                transaction.getType(),
                transaction.getAmount(),
                transaction.getDescription()
        )));
        return SimplePdfWriter.onePage("FinanceHub - Relatorio de transacoes", lines);
    }

    private String escape(String value) {
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
