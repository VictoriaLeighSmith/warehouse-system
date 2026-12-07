package com.warehousesystem.rest.order;

import java.util.ArrayList;
import java.util.List;

public class OrderBST {

    private OrderNode root;

    public void insert(Order order) {
        root = insertRecursive(root, order);
    }

    private OrderNode insertRecursive(OrderNode current, Order order) {

        if (current == null) {
            return new OrderNode(order);
        }

        if (order.getPriorityLevel() < current.data.getPriorityLevel()) {
            current.left = insertRecursive(current.left, order);
        } else {
            current.right = insertRecursive(current.right, order);
        }

        return current;
    }

    public Order findHighest() {
        OrderNode current = root;

        if (current == null) {
            return null;
        }

        while (current.right != null) {
            current = current.right;
        }

        return current.data;
    }

    public Order findLowest() {
        OrderNode current = root;

        if (current == null) {
            return null;
        }

        while (current.left != null) {
            current = current.left;
        }

        return current.data;
    }

    public List<Order> inOrder() {
        List<Order> orders = new ArrayList<>();

        inOrderHelper(root, orders);

        return orders;
    }

    private void inOrderHelper(OrderNode node, List<Order> orders) {
        if (node == null) {
            return;
        }

        inOrderHelper(node.left, orders);
        orders.add(node.data);
        inOrderHelper(node.right, orders);
    }
}
