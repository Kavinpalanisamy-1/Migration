package com.example.Migration.controller;

import java.util.HashMap;
import java.util.LinkedHashMap;                
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;            

import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.TaskService;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.camunda.bpm.engine.task.Task;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.Migration.dao.OrderDAO;

@RestController
@RequestMapping("/api")
public class OrderController {

  private final OrderDAO orderDAO;
  private final RuntimeService runtime;
  private final TaskService taskService;

  public OrderController(OrderDAO orderDAO, RuntimeService runtime, TaskService taskService) {
    this.orderDAO = orderDAO; this.runtime = runtime; this.taskService = taskService;
  }

  @GetMapping("/orders/{orderId}/items")
  public List<Map<String, Object>> getItems(@PathVariable Long orderId) {
    return orderDAO.findItems(orderId).stream()
      .map(i -> {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("itemId", i.getId());
        m.put("productId", i.getProductId());
        m.put("productName", i.getProductName());
        m.put("price", i.getPrice());
        return m;
      })
      .collect(Collectors.toList());          // ✅ avoids the intersection type issue
  }

  @PostMapping("/orders/{orderId}/start")
  public Map<String,Object> start(@PathVariable Long orderId) {
    ProcessInstance pi = runtime.startProcessInstanceByKey("order-process",
      Map.of("orderId", orderId));
    return Map.of("processInstanceId", pi.getId());
  }

  @PostMapping("/choose/complete")
  public void completeChoose(@RequestParam String processInstanceId,
                             @RequestParam Long selectedProductId,
                             @RequestParam(required = false) String selectedProductName) {
    Task task = taskService.createTaskQuery()
      .processInstanceId(processInstanceId)
      .taskDefinitionKey("chooseProducts")
      .singleResult();
    if (task == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found");

    Map<String, Object> vars = new HashMap<>();
    vars.put("selectedProductId", selectedProductId);
    if (selectedProductName != null) vars.put("selectedProductName", selectedProductName);
    taskService.complete(task.getId(), vars);
  }

  @PostMapping("/alternatives/choose")
  public void chooseAlternative(@RequestParam String processInstanceId,
                                @RequestParam Long chosenAlternativeId) {
    runtime.setVariable(processInstanceId, "chosenAlternativeId", chosenAlternativeId);
  }
}
