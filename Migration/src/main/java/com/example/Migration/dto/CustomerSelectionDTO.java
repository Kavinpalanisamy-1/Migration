package com.example.Migration.dto;

import java.util.List;

public class CustomerSelectionDTO {

    private List<ProductDTO> selectedProducts;

    public List<ProductDTO> getSelectedProducts() {
        return selectedProducts;
    }

    public void setSelectedProducts(List<ProductDTO> selectedProducts) {
        this.selectedProducts = selectedProducts;
    }

    public static class ProductDTO {
        private String productId;
        private int quantity;

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }
}
