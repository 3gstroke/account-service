package org.gstroke.event;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.eclipse.microprofile.reactive.messaging.Message;
import org.gstroke.entity.Account;
import org.gstroke.event.dto.TransactionEvent;
import org.gstroke.repository.AccountRepository;
import org.jboss.logging.Logger;
import org.slf4j.MDC;

import java.util.concurrent.CompletionStage;


@ApplicationScoped
public class TransactionCompletedConsumer {

    private static final Logger LOG =
            Logger.getLogger(TransactionCompletedConsumer.class);

    @Inject
    AccountRepository accountRepository;

    @Incoming("transactions-completed")
    @Transactional
    public CompletionStage<Void> onTransactionCompleted(Message<TransactionEvent> event) {

        try {
            TransactionEvent transactionEvent = event.getPayload();

            if (transactionEvent.correlationId() == null) {
                throw new IllegalStateException("CorrelationId missing in Kafka event");
            }

            MDC.put("correlationId", transactionEvent.correlationId());

            LOG.infof(
                    "Processing transaction %s",
                    transactionEvent.correlationId()
            );

            if (transactionEvent.fromAccount().equals(transactionEvent.toAccount())) {
                throw new IllegalStateException("Cuenta origen y destino no pueden ser la misma");
            }

            Account from = accountRepository.findByAccountNumber(transactionEvent.fromAccount())
                    .orElseThrow(() -> new IllegalStateException("Cuenta origen no válida"));

            Account to = accountRepository.findByAccountNumber(transactionEvent.toAccount())
                    .orElseThrow(() -> new IllegalStateException("Cuenta destino no válida"));

            if (from.balance.compareTo(transactionEvent.amount()) < 0) {
                throw new IllegalStateException("Saldo insuficiente");
            }

            from.balance = from.balance.subtract(transactionEvent.amount());
            to.balance = to.balance.add(transactionEvent.amount());

            LOG.infof("Processing transaction %s", transactionEvent.transactionId());


            return event.ack();
        } catch (Exception e) {
            return event.nack(e);
        } finally {
            MDC.clear();
        }
    }

}