package com.warehousesystem.rest.product;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> sortProducts(String sortValue) {
        String normalizedSortValue = sortValue.toLowerCase().trim();

        if (!normalizedSortValue.equals("price") && !normalizedSortValue.equals("stock")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Sort value must be 'price' or 'stock'");
        }

        List<Product> products = productRepository.findAll();

        if (normalizedSortValue.equals("price")) {
            sortProductsByPrice(products);
        } else {
            sortProductsByStock(products);
        }

        return products;
    }

    private void sortProductsByPrice(List<Product> products) {
        for (int i = 1; i < products.size(); i++) {
            Product heldProduct = products.get(i);
            int j = i - 1;

            while (j >= 0 && products.get(j).getPrice() > heldProduct.getPrice()) {
                products.set(j + 1, products.get(j));
                j--;
            }

            products.set(j + 1, heldProduct);
        }
    }

    private void sortProductsByStock(List<Product> products) {
        for (int i = 1; i < products.size(); i++) {
            Product heldProduct = products.get(i);
            int j = i - 1;

            while (j >= 0 && products.get(j).getStock() > heldProduct.getStock()) {
                products.set(j + 1, products.get(j));
                j--;
            }

            products.set(j + 1, heldProduct);
        }
    }
}
