package com.example.Migration.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import com.example.Migration.model.Order;
import com.example.Migration.model.OrderItem;

@Repository
public class OrderDAO {

  @PersistenceContext
  private EntityManager em;

  public Order findOrder(Long orderId) {
    return em.find(Order.class, orderId);
  }

  public List<OrderItem> findItems(Long orderId) {
    return em.createQuery(
        "select i from OrderItem i where i.order.id=:oid", OrderItem.class)
        .setParameter("oid", orderId)
        .getResultList();
  }
}

