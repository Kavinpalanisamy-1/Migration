package com.example.Migration.Delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import com.example.Migration.dao.InventoryDAO;

@Component
public class CheckAvailabilityDelegate implements JavaDelegate {
  private final InventoryDAO inventoryDAO;
  public CheckAvailabilityDelegate(InventoryDAO inv) { this.inventoryDAO = inv; }

  @Override public void execute(DelegateExecution ex) {
    Long productId = (Long) ex.getVariable("selectedProductId");
    boolean ok = inventoryDAO.isAvailable(productId);
    ex.setVariable("availability", ok ? "AVAILABLE" : "NOT_AVAILABLE");
  }
}
