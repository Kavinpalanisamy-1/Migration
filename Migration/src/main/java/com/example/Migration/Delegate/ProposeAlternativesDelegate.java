package com.example.Migration.Delegate;

import java.util.List;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import com.example.Migration.dao.InventoryDAO;
import com.example.Migration.model.Inventory;

@Component
public class ProposeAlternativesDelegate implements JavaDelegate {
  private final InventoryDAO inventoryDAO;
  public ProposeAlternativesDelegate(InventoryDAO inv) { this.inventoryDAO = inv; }

  @Override public void execute(DelegateExecution ex) {
    // Example: derive a model prefix from original product name
    String productName = (String) ex.getVariable("selectedProductName");
    String modelPrefix = productName != null ? productName.split(" ")[0] : "Item";

    List<Inventory> alts = inventoryDAO.findAlternativesByModelPrefix(modelPrefix);
    if (alts.isEmpty()) {
      ex.setVariable("proposalMade", false);
      return;
      
      
    }

    // For Postman workflow, we return a simple list; user will pick one and call a REST to set chosenAlternativeId
    List<Long> altIds = alts.stream().map(Inventory::getProductId).toList();
    ex.setVariable("alternativeOptions", altIds);
    ex.setVariable("proposalMade", true);
  }
}

