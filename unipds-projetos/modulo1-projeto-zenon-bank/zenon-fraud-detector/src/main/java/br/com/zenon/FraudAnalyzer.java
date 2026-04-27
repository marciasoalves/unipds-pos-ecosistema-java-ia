package br.com.zenon;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FraudAnalyzer {

    private final List<Transaction> transactions;

    public FraudAnalyzer(List<Transaction>transaction){
        Objects.requireNonNull(transaction);
        this.transactions = transaction;
    };

    public long countFrauds(){
         return fraudStream()
                 .count();
    }


    public List<Transaction> findTopHighesValueFrauds(int limit){
        return  highesFraudsStream()
                .limit(limit)
                .toList();

    }


    public List<String> findTopSuspiciousClients(int limit) {
        return highesFraudsStream()
                .map(transaction -> transaction.origin().name())
                .distinct()
                .limit(limit)
                .toList();
    }

    public BigDecimal calculateTotalFraudsLoss() {
        return fraudStream()
                .map(transaction -> transaction.amount())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<TransactionType,Long> countFraudsByType() {
        return fraudStream()
                .collect(Collectors.groupingBy(Transaction::type, Collectors.counting()));
    }

    private Stream<Transaction> fraudStream(){
        return  transactions
                .stream()
                .filter(Transaction::isFraud);
    }

    private Stream<Transaction> highesFraudsStream(){
        return fraudStream()
                .sorted(Comparator.comparing(Transaction::amount).reversed());
    }


}
