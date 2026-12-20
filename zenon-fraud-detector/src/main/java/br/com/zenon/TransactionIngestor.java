package br.com.zenon;

import br.com.zenon.model.Transaction;
import br.com.zenon.model.TransactionCustomer;
import br.com.zenon.model.TransactionType;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

public class TransactionIngestor {

    private final String fileName;

    public TransactionIngestor(String fileName) {
        this.fileName = fileName;
    }

    public List<Transaction> ingest() throws IOException {
        Path path = Path.of("../data/", fileName);
        List<Transaction> transactions;
        try (Stream<String> lines = Files.lines(path)) {
            transactions = lines
                    .skip(1) // skip 1 ignora os nomes dos campos
                    .limit(1000)
                    .map(this::getTransaction)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .toList();
        }
        return transactions;
    }

    private Optional<Transaction> getTransaction(String line) {
        try {
            String[] a = line.split(",");

            int step = Integer.parseInt(a[0]);
            TransactionType type = TransactionType.valueOf(a[1]);
            if(a[2] == null || a[2].trim().isEmpty())
                throw new IllegalArgumentException("amount deve ser informado");
            BigDecimal amount = new BigDecimal(a[2]);
            String nameOrigin = a[3];
            BigDecimal oldBalanceOrigin = new BigDecimal(a[4]);
            BigDecimal newBalanceOrigin = new BigDecimal(a[5]);
            String nameDest = a[6];
            BigDecimal oldBalanceDest = new BigDecimal(a[7]);
            BigDecimal newBalanceDest = new BigDecimal(a[8]);
            boolean isFraud = "1".equals(a[9]);
            boolean isFlaggedFraud = "1".equals(a[10]);

            Transaction transaction = new Transaction(step, type, amount,
                    new TransactionCustomer(nameOrigin, oldBalanceOrigin, newBalanceOrigin),
                    new TransactionCustomer(nameDest, oldBalanceDest, newBalanceDest),
                    isFraud, isFlaggedFraud);
            return Optional.of(transaction);
        } catch (IllegalArgumentException e) {
            System.err.println("Erro ao fazer o parse" + line + e);
        }
        return Optional.empty();
    }
}
