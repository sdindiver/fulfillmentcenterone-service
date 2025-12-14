package com.pluralsight.fulfillmentcenterone;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.xml.bind.annotation.XmlRootElement;

import com.google.gson.Gson;

/**
 * Request DTO for the {@link OrderService} API.
 *
 * <h2>JSON shape</h2>
 *
 * <pre>
 * {
 *   "orders": [
 *     {
 *       "firstName": "Tester",
 *       "lastName": "Test",
 *       "email": "test@test.com",
 *       "orderNumber": "1234",
 *       "timeOrderPlaced": "2014-12-23T17:38:03Z",
 *       "orderItems": [
 *         { "itemNumber": "SKU-1234", "price": 12.33, "quantity": 5 }
 *       ]
 *     }
 *   ]
 * }
 * </pre>
 *
 * <h2>Usage</h2>
 * This class is primarily intended to be instantiated by the JAX-RS runtime when
 * deserializing incoming JSON. It may also be constructed programmatically in tests
 * or client code.
 */
@XmlRootElement
public class OrderRequest {

   private List<Order> orders;

   /**
    * Creates an empty request.
    *
    * <p>
    * Required by JAXB/MOXy for deserialization.
    * </p>
    */
   public OrderRequest() {

   }

   /**
    * Creates a request containing the given orders.
    *
    * @param orders orders to fulfill.
    */
   public OrderRequest(List<Order> orders) {
      super();
      this.orders = orders;
   }

   /**
    * Returns the list of orders included in this request.
    *
    * @return orders (may be {@code null}).
    */
   public List<Order> getOrders() {
      return orders;
   }

   /**
    * Sets the list of orders included in this request.
    *
    * @param orders orders to fulfill.
    */
   public void setOrders(List<Order> orders) {
      this.orders = orders;
   }

   /*
    * (non-Javadoc)
    * 
    * @see java.lang.Object#toString()
    */
   @Override
   public String toString() {
      StringBuilder builder = new StringBuilder();
      builder.append("OrderRequest [");
      if (orders != null) {
         builder.append("orders=");
         builder.append(orders);
      }
      builder.append("]");
      return builder.toString();
   }

   /**
    * Convenience/demo main that prints a sample {@link OrderRequest} as JSON.
    *
    * <p>
    * This is useful for quickly generating a request payload for manual testing.
    * It is not used by the server at runtime.
    * </p>
    *
    * @param args CLI args (unused).
    */
   public static void main(String[] args) {
      OrderItem orderItem = new OrderItem("1234", new BigDecimal(12.33), 5);
      List<OrderItem> orderItems = new ArrayList<OrderItem>();
      orderItems.add(orderItem);
      Order order = new Order("Tester", "Test", "test@test.com", "1234", new Date(
            System.currentTimeMillis()), orderItems);
      List<Order> orders = new ArrayList<Order>();
      orders.add(order);
      OrderRequest orderRequest = new OrderRequest(orders);
      System.err.println(new Gson().toJson(orderRequest));
   }

}
