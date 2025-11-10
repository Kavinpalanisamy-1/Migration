package com.example.Migration.Delegate;

import java.math.BigDecimal;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import com.example.Migration.dao.InventoryDAO;


@Component


public class EvaluateProposalDelegate implements JavaDelegate {
  private final InventoryDAO inventoryDAO;
  public EvaluateProposalDelegate(InventoryDAO inv) { this.inventoryDAO = inv; }

  @Override public void execute(DelegateExecution ex) {
    Long origProductId = (Long) ex.getVariable("selectedProductId");
    Long chosenAltId = (Long) ex.getVariable("chosenAlternativeId"); // set via Postman when user picks an alt

    BigDecimal oldPrice = inventoryDAO.currentPrice(origProductId);
    BigDecimal newPrice = chosenAltId != null ? inventoryDAO.currentPrice(chosenAltId) : oldPrice;

    if (newPrice == null || oldPrice == null) {
      ex.setVariable("approved", false);
      return;
    }

    BigDecimal delta = newPrice.subtract(oldPrice);
    ex.setVariable("amountDue", delta.max(BigDecimal.ZERO)); // pay only extra
    // simple auto-approval rule: approve if delta <= 20% of old price
    boolean approved = delta.compareTo(oldPrice.multiply(new BigDecimal("0.2"))) <= 0;
    ex.setVariable("approved", approved);
  }
}

