package com.warehousesystem.rest.order;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class OrderBSTTest {

    @Test
    public void inOrderReturnsOrdersInAscendingOrder() {
        OrderBST orderBST = new OrderBST();

        Order firstOrder = new Order();
        Order secondOrder = new Order();
        Order thirdOrder = new Order();
        Order fourthOrder = new Order();

        firstOrder.setPriorityLevel(5);
        secondOrder.setPriorityLevel(2);
        thirdOrder.setPriorityLevel(8);
        fourthOrder.setPriorityLevel(5);

        orderBST.insert(firstOrder);
        orderBST.insert(secondOrder);
        orderBST.insert(thirdOrder);
        orderBST.insert(fourthOrder);

        List<Order> expectedOrders = new ArrayList<>(List.of(secondOrder, firstOrder, fourthOrder, thirdOrder));

        Assertions.assertEquals(expectedOrders, orderBST.inOrder());
    }

    @Test
    public void highestPriorityReturnsHighestPriorityOrder() {
        OrderBST orderBST = new OrderBST();

        Order firstOrder = new Order();
        Order secondOrder = new Order();
        Order thirdOrder = new Order();

        firstOrder.setPriorityLevel(5);
        secondOrder.setPriorityLevel(2);
        thirdOrder.setPriorityLevel(8);

        orderBST.insert(firstOrder);
        orderBST.insert(secondOrder);
        orderBST.insert(thirdOrder);

        Assertions.assertEquals(8, orderBST.findHighest().getPriorityLevel());
    }

    @Test
    public void lowestPriorityReturnsLowestPriorityOrder() {
        OrderBST orderBST = new OrderBST();

        Order firstOrder = new Order();
        Order secondOrder = new Order();
        Order thirdOrder = new Order();

        firstOrder.setPriorityLevel(5);
        secondOrder.setPriorityLevel(2);
        thirdOrder.setPriorityLevel(8);

        orderBST.insert(firstOrder);
        orderBST.insert(secondOrder);
        orderBST.insert(thirdOrder);

        Assertions.assertEquals(2, orderBST.findLowest().getPriorityLevel());
    }
}
