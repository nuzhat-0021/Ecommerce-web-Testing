package service;

import java.util.Arrays;
import java.util.List;

public class ProductService {
    private List<String> products = Arrays.asList("Laptop", "Smartphone", "Headphones", "Keyboard");

    public int getProductCount() {
        return products.size();
    }

    public boolean isProductAvailable(String productName) {
        if (productName == null) {
            return false;
        }
        return products.contains(productName);
    }
}