package com.company.grocery;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

public class GroceryUtils {
    public static void sort(Product[] products) {
        if (validateProduct(products)) throw new IllegalArgumentException("No Product found");
        Arrays.sort(products, Comparator.
                comparing(Product::getName, String.CASE_INSENSITIVE_ORDER));
    }

    public static void sort(Product[] products, Comparator<Product> comparator) {
        if (validateProduct(products)) throw new IllegalArgumentException("No Product found");
        Arrays.sort(products, comparator);
    }

    public static void sort(String[] name) {
        if (name == null || name.length == 0 || Arrays.stream(name).anyMatch(String::isBlank))
            throw new IllegalArgumentException("Product Name found");
        Arrays.sort(name);
    }

    public static void sort(double[] price) {
        if (price == null || price.length == 0 || Arrays.stream(price).anyMatch(pri -> pri < 0))
            throw new IllegalArgumentException("price should not be non negative");
        Arrays.sort(price);
    }

    public static Product[] filterByCategory(Product[] products, String category) {
        if (products == null || products.length == 0) throw new IllegalArgumentException("No Product for filtering");
        if (category == null || category.isBlank()) throw new IllegalArgumentException("category is empty");
        return Arrays.stream(products).filter(pro -> pro.getCategory().trim()
                .equalsIgnoreCase(category.trim())).toArray(Product[]::new);
    }

    public static Product[] filterByPrice(Product[] products, double minPrice, double maxPrice) {
        if (products == null || products.length == 0) throw new IllegalArgumentException("No Product for filtering");
        if (minPrice > maxPrice) throw new IllegalArgumentException("minPrice should ne less than maxPrice");
        return Arrays.stream(products).filter(pro -> pro.getPrice() > maxPrice || pro.getPrice() < minPrice).toArray(Product[]::new);
    }

    public static Product[] filterByName(Product[] products, String name) {
        if (products == null || products.length == 0) throw new IllegalArgumentException("No Product for filtering");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("category is empty");
        return Arrays.stream(products).filter(pro -> pro.getName().trim().equalsIgnoreCase(name.trim())).toArray(Product[]::new);
    }

    public static Product[] filterByQuantity(Product[] products, int minQuantity) {
        if (products == null || products.length == 0) throw new IllegalArgumentException("No Product for filtering");
        if (minQuantity < 0) throw new IllegalArgumentException("Quantity should not be negative");
        return Arrays.stream(products).filter(pro -> pro.getQuantity() >= minQuantity).toArray(Product[]::new);
    }

    public static String[] productsToStringArray(Product[] products) {
        if (products == null || products.length == 0) throw new IllegalArgumentException("No Product found");
        return Arrays.stream(products).map(product -> product.getName().trim()
                + " " + product.getCategory().trim() + " " + String.valueOf(product.getPrice()).trim()
                + " " + String.valueOf(product.getQuantity()).trim()).toArray(String[]::new);
    }

    public static Product[] stringsToProducts(String[] data) {
        if (data == null || data.length == 0) throw new IllegalArgumentException("No data found");
        Product[] products = new Product[data.length];
        for (int i = 0; i < data.length; i++) {
            if (data[i] == null) throw new IllegalArgumentException("product not valid");
            String[] fields = data[i].split(",", -1);
            if (fields.length != 4) throw new IllegalArgumentException("product fields missing");
            String name = fields[0];
            String category = fields[1];
            double price = Double.parseDouble(fields[2]);
            int quantity = Integer.parseInt(fields[3]);
            products[i] = new Product(name, category, price, quantity);
        }
        return products;
    }

    public static double[] pricesToDoubleArray(double[] price) {
        if (price == null || price.length == 0) return new double[0];
        return Arrays.copyOf(price, price.length);
    }


    public static int[] quantitiesToIntArray(int[] quantities) {
        if (quantities == null || quantities.length == 0) return new int[0];
        return Arrays.copyOf(quantities, quantities.length);
    }

    public static String getProductInfo(Product[] product) {
        if (product == null || product.length == 0) return "";
        return Arrays.stream(product).map(GroceryUtils::getProductInfo).collect(Collectors.joining("/n"));
    }

    public static String getProductInfo(Product product) {
        if (product == null) return "";
        return product.toString();
    }

    public static double getTotalPrice(Product[] products) {
        if (products == null || products.length == 0) return 0.0;
        return Arrays.stream(products).mapToDouble(pro -> pro.getPrice() * pro.getQuantity()).sum();
    }

    public static int getTotalQuantity(Product[] products) {
        if (products == null || products.length == 0) return 0;
        return Arrays.stream(products).mapToInt(Product::getQuantity).sum();
    }


    public static boolean validateProduct(Product[] products) {
        if (products == null || products.length == 0) return true;
        return Arrays.stream(products).anyMatch(product ->
                product.getName().isBlank() || product.getName().isEmpty()
                        || product.getName() == null);
    }


}
