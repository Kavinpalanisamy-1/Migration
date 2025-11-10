package com.example.Migration.Delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class ChangePaymentMethodDelegate implements JavaDelegate {
  @Override public void execute(DelegateExecution ex) {
    
    ex.setVariable("paymentMethodChanged", true);
  }
}

