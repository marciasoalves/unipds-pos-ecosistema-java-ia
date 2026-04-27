package br.com.zenon;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class FraudAnalyzer {

    private final List<Transaction> transactions;

    public FraudAnalyzer(List<Transaction>transaction){
        Objects.requireNonNull(transaction);
        this.transactions = transaction;
    };

    public long countFrauds(){
         return transactions
                 .stream()
                 .filter(Transaction::isFraud)
                 .count();
    }


    public List<Transaction> findTopHighesValueFrauds(int limit){
        return  transactions
                .stream()
                .filter(Transaction::isFraud)
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .limit(limit)
                .toList();

    }


    public List<String> findTopSuspiciousClients(int limit) {
        return transactions.stream()
                .filter(Transaction::isFraud)
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .map(transaction -> transaction.origin().name())
                .distinct()
                .limit(limit)
                .toList();
    }

    public BigDecimal calculateTotalFraudsLoss() {
        return transactions
                .stream()
                .filter(Transaction::isFraud)
                .map(transaction -> transaction.amount())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<TransactionType,Long> countFraudsByType() {
        return transactions
                .stream()
                .filter(Transaction::isFraud)
                .collect(Collectors.groupingBy(Transaction::type, Collectors.counting()));
    }
}
