package br.com.zenon;

import br.com.zenon.model.Transaction;

import java.io.IOException;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    void main() throws IOException {
//        var ingestor = new TransactionIngestor("PS_20174392719_1491204439457_log.csv");
        var ingestor = new TransactionIngestor("paysim_with_bad_data.csv");
        List<Transaction> transactionList = ingestor.ingest();
        transactionList.stream().limit(10).forEach(IO::println);
        IO.println("Size: " + transactionList.size());

/* PROJETO PRÁTICO - RESOLUÇÃO TAREFA 02 - modelagem dos dados
        var t1 = new Transaction(1, TransactionType.PAYMENT, new BigDecimal("9839.64"),
                    new TransactionCustomer("C1231006815", new BigDecimal("170136.0"), new BigDecimal("160296.36")),
                    new TransactionCustomer("M1979787155", new BigDecimal("0.0"), new BigDecimal("0.0")),
                    false, false);
        var t2 = new Transaction(743, TransactionType.CASH_OUT, new BigDecimal("850002.52"),
                    new TransactionCustomer("C1280323807", new BigDecimal("850002.52"), new BigDecimal("0.0")),
                    new TransactionCustomer("C873221189", new BigDecimal("6510099.11"), new BigDecimal("7360101.63")),
                    true, false);

        IO.println(t1);
        IO.println(t2);*/
    }
}
