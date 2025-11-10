package com.example.Migration.Delegate;

import java.math.BigDecimal;                    // ✅ correct import

import org.camunda.bpm.engine.delegate.BpmnError;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class ProcessPaymentDelegate implements JavaDelegate {
  @Override public void execute(DelegateExecution ex) {
    BigDecimal amountDue = (BigDecimal) ex.getVariable("amountDue");
    boolean success = amountDue == null
        || BigDecimal.ZERO.compareTo(amountDue) == 0   // ✅ use BigDecimal.ZERO
        || Math.random() > 0.2;

    if (!success) {
      throw new BpmnError("PAYMENT_FAILED", "Payment gateway error");
    }
  }
}
