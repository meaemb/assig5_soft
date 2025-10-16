package com.restaurant.facade;

public class RestaurantFacade {
    private Kitchen kitchen = new Kitchen();
    private Waiter waiter = new Waiter();
    private Billing billing = new Billing();

    public void completeOrder() {
        waiter.takeOrder();
        kitchen.prepareFood();
        waiter.serveFood();
        billing.createBill();
    }
}
