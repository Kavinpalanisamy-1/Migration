package com.example.Migration.dao;

import java.math.BigDecimal;                  
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import com.example.Migration.model.Inventory;

@Repository
public class InventoryDAO {
  @PersistenceContext
  private EntityManager em;

  public boolean isAvailable(Long productId) {
    Inventory inv = em.find(Inventory.class, productId);
    return inv != null && inv.getQuantity() != null && inv.getQuantity() > 0;
  }

  public List<Inventory> findAlternativesByModelPrefix(String modelPrefix) {
    return em.createQuery(
        "select i from Inventory i where i.model like :m and i.quantity>0", Inventory.class)
      .setParameter("m", modelPrefix + "%")
      .setMaxResults(5)
      .getResultList();
  }

  public BigDecimal currentPrice(Long productId) {
    Inventory inv = em.find(Inventory.class, productId);
    return inv != null ? inv.getPrice() : null;    
  }
}
