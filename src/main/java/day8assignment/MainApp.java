package day8assignment;

import java.util.*;
import java.util.stream.*;
import java.time.*;

public class MainApp {

    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
                new Product("P1", "iPhone", "Electronics", 50000, 5, "TechStore", 4.5),
                new Product("P2", "Shoes", "Clothing", 2000, 50, "FashionHub", 3.5),
                new Product("P3", "Book", "Books", 500, 100, "BookStore", 4.8)
        );

        List<Customer> customers = Arrays.asList(
                new Customer("C1", "Vivek", "Hyderabad", true),
                new Customer("C2", "Ashuu", "Delhi", false),
                new Customer("C3", "Lavan", "Mumbai", true)
        );

        List<Order> orders = Arrays.asList(
                new Order("O1", "C1", "P1", 1, 50000, "DELIVERED", "CARD", "Hyderabad", true),
                new Order("O2", "C2", "P2", 2, 4000, "PLACED", "UPI", "Delhi", false),
                new Order("O3", "C3", "P3", 3, 1500, "CANCELLED", "COD", "Mumbai", true),
                new Order("O4", "C1", "P2", 1, 2000, "DELIVERED", "UPI", "Hyderabad", true)
        );

        System.out.println("=== AMAZON ORDER ANALYTICS DASHBOARD ===");
        System.out.println("Date: " + LocalDate.now());

        long todayOrders = orders.stream()
                .filter(o -> o.orderDate.toLocalDate().equals(LocalDate.now()))
                .count();

        double totalRevenue = orders.stream()
                .filter(o -> o.status.equals("DELIVERED"))
                .mapToDouble(o -> o.orderAmount)
                .sum();

        long cancelled = orders.stream()
                .filter(o -> o.status.equals("CANCELLED"))
                .count();

        double avgOrderValue = orders.stream()
                .mapToDouble(o -> o.orderAmount)
                .average().orElse(0);

        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("EXECUTIVE SUMMARY");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("Total Orders Today: " + todayOrders);
        System.out.println("Total Revenue: ₹" + totalRevenue);
        System.out.println("Average Order Value: ₹" + avgOrderValue);
        System.out.println("Cancellation Rate: " + cancelled * 100.0 / orders.size() + "%");

        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("REVENUE ANALYSIS");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        Map<String, Double> categoryRevenue = orders.stream()
                .filter(o -> o.status.equals("DELIVERED"))
                .collect(Collectors.groupingBy(o ->
                                products.stream()
                                        .filter(p -> p.productId.equals(o.productId))
                                        .findFirst().get().category,
                        Collectors.summingDouble(o -> o.orderAmount)
                ));

        categoryRevenue.forEach((k, v) -> System.out.println(k + ": ₹" + v));

        double primeRevenue = orders.stream()
                .filter(o -> o.isPrime)
                .mapToDouble(o -> o.orderAmount)
                .sum();

        double nonPrimeRevenue = orders.stream()
                .filter(o -> !o.isPrime)
                .mapToDouble(o -> o.orderAmount)
                .sum();

        System.out.println("\nPrime Members: ₹" + primeRevenue);
        System.out.println("Non-Prime: ₹" + nonPrimeRevenue);

        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("TOP PERFORMERS");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        Map<String, Double> customerSpend = orders.stream()
                .collect(Collectors.groupingBy(o -> o.customerId,
                        Collectors.summingDouble(o -> o.orderAmount)));

        customerSpend.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(e -> {
                    String name = customers.stream()
                            .filter(c -> c.customerId.equals(e.getKey()))
                            .findFirst().get().name;
                    System.out.println(e.getKey() + " - " + name + ": ₹" + e.getValue());
                });

        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("GEOGRAPHICAL INSIGHTS");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        Map<String, Long> cityOrders = orders.stream()
                .collect(Collectors.groupingBy(o -> o.deliveryCity, Collectors.counting()));

        cityOrders.forEach((k, v) -> System.out.println(k + ": " + v + " orders"));

        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("PAYMENT PREFERENCES");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        Map<String, Double> paymentPref = orders.stream()
                .collect(Collectors.groupingBy(o -> o.paymentMode,
                        Collectors.summingDouble(o -> o.orderAmount)));

        paymentPref.forEach((k, v) -> System.out.println(k + ": ₹" + v));

        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("FRAUD DETECTION");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        Map<String, List<Order>> grouped = orders.stream()
                .collect(Collectors.groupingBy(o -> o.customerId));

        for (String cid : grouped.keySet()) {
            Set<String> cities = grouped.get(cid).stream()
                    .map(o -> o.deliveryCity)
                    .collect(Collectors.toSet());

            if (cities.size() > 1) {
                System.out.println("Fraud Alert: " + cid);
            }
        }
    }
}