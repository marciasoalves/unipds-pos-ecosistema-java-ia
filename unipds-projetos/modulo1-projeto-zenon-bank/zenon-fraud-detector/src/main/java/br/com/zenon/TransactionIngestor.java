package br.com.zenon;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public class TransactionIngestor {

    public List<Transaction>read(String fileName) {
        Path path = Path.of(fileName);
        try {
            List<String> lines = Files.readAllLines(path);
            return lines.stream()
                    .skip(1)
                    .limit(1000)
                    .map(this::parseTransaction)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .toList();
        } catch (Exception ex) {
            throw new RuntimeException("Erro ao ler o arquivo: " + fileName, ex);
        }
    }
    private Optional<Transaction> parseTransaction(String line) {

        try {


        String[] chuncks = line.split(",");
        int step = Integer.parseInt(chuncks[0]);

        TransactionType type = TransactionType.valueOf(chuncks[1]);

        if (chuncks[2] == null || chuncks[2].trim().isEmpty())throw new IllegalArgumentException("Valor de ammount não pode ser nulo ou vazio");
        BigDecimal amount = new BigDecimal(chuncks[2]);

       if (chuncks[4] == null || chuncks[4].trim().isEmpty())throw new IllegalArgumentException("Valor de ammount não pode ser nulo ou vazio");
       if (chuncks[5] == null || chuncks[5].trim().isEmpty())throw new IllegalArgumentException("Valor de ammount não pode ser nulo ou vazio");
       var origin = new TransactionCustomer(chuncks[3], new BigDecimal(chuncks[4]), new BigDecimal(chuncks[5]));

       if (chuncks[7] == null || chuncks[7].trim().isEmpty())throw new IllegalArgumentException("Valor de ammount não pode ser nulo ou vazio");
       if (chuncks[8] == null || chuncks[8].trim().isEmpty())throw new IllegalArgumentException("Valor de ammount não pode ser nulo ou vazio");
       var recipient = new TransactionCustomer(chuncks[6], new BigDecimal(chuncks[7]), new BigDecimal(chuncks[7]));

        boolean isFraud = "1".equals(chuncks[9]);
        boolean isFlaggedFraud = "1".equals(chuncks[10]);

        return Optional.of(new Transaction(step, type, amount, origin, recipient, isFraud, isFlaggedFraud));

        } catch (Exception e) {
            System.err.println("Erro ao fazer parse: " + line + " | " + e);
            e.printStackTrace();
        }
        return Optional.empty();
    }

}