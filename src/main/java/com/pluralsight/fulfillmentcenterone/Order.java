package com.pluralsight.fulfillmentcenterone;

import java.util.Date;
import java.util.List;

import javax.xml.bind.annotation.XmlRootElement;

/**
 * Domain model representing a customer order included in an {@link OrderRequest}.
 *
 * <h2>JSON shape</h2>
 *
 * <pre>
 * {
 *   "firstName": "Tester",
 *   "lastName": "Test",
 *   "email": "test@test.com",
 *   "orderNumber": "1234",
 *   "timeOrderPlaced": "2014-12-23T17:38:03Z",
 *   "orderItems": [
 *     { "itemNumber": "SKU-1234", "price": 12.33, "quantity": 5 }
 *   ]
 * }
 * </pre>
 */
@XmlRootElement
public class Order {

   private String firstName;
   private String lastName;
   private String email;
   private String orderNumber;
   private Date timeOrderPlaced;
   private List<OrderItem> orderItems;

   /**
    * Creates an empty order.
    *
    * <p>
    * Required by JAXB/MOXy for deserialization.
    * </p>
    */
   public Order() {

   }

   /**
    * Creates an order with the given values.
    *
    * @param firstName customer's first name.
    * @param lastName customer's last name.
    * @param email customer email address.
    * @param orderNumber external order identifier.
    * @param timeOrderPlaced when the order was placed.
    * @param orderItems line items included in the order.
    */
   public Order(String firstName, String lastName, String email, String orderNumber,
         Date timeOrderPlaced, List<OrderItem> orderItems) {
      super();
      this.firstName = firstName;
      this.lastName = lastName;
      this.email = email;
      this.orderNumber = orderNumber;
      this.timeOrderPlaced = timeOrderPlaced;
      this.orderItems = orderItems;
   }

   /**
    * Returns the customer's first name.
    *
    * @return first name (may be {@code null}).
    */
   public String getFirstName() {
      return firstName;
   }

   /**
    * Sets the customer's first name.
    *
    * @param firstName first name.
    */
   public void setFirstName(String firstName) {
      this.firstName = firstName;
   }

   /**
    * Returns the customer's last name.
    *
    * @return last name (may be {@code null}).
    */
   public String getLastName() {
      return lastName;
   }

   /**
    * Sets the customer's last name.
    *
    * @param lastName last name.
    */
   public void setLastName(String lastName) {
      this.lastName = lastName;
   }

   /**
    * Returns the customer's email address.
    *
    * @return email (may be {@code null}).
    */
   public String getEmail() {
      return email;
   }

   /**
    * Sets the customer's email address.
    *
    * @param email email address.
    */
   public void setEmail(String email) {
      this.email = email;
   }

   /**
    * Returns the order number (external identifier).
    *
    * @return order number (may be {@code null}).
    */
   public String getOrderNumber() {
      return orderNumber;
   }

   /**
    * Sets the order number (external identifier).
    *
    * @param orderNumber order number.
    */
   public void setOrderNumber(String orderNumber) {
      this.orderNumber = orderNumber;
   }

   /**
    * Returns the time the order was placed.
    *
    * @return time order was placed (may be {@code null}).
    */
   public Date getTimeOrderPlaced() {
      return timeOrderPlaced;
   }

   /**
    * Sets the time the order was placed.
    *
    * @param timeOrderPlaced time order was placed.
    */
   public void setTimeOrderPlaced(Date timeOrderPlaced) {
      this.timeOrderPlaced = timeOrderPlaced;
   }

   /**
    * Returns the line items included in the order.
    *
    * @return order items (may be {@code null}).
    */
   public List<OrderItem> getOrderItems() {
      return orderItems;
   }

   /**
    * Sets the line items included in the order.
    *
    * @param orderItems order items.
    */
   public void setOrderItems(List<OrderItem> orderItems) {
      this.orderItems = orderItems;
   }

   /*
    * (non-Javadoc)
    * 
    * @see java.lang.Object#toString()
    */
   @Override
   public String toString() {
      StringBuilder builder = new StringBuilder();
      builder.append("Order [");
      if (firstName != null) {
         builder.append("firstName=");
         builder.append(firstName);
         builder.append(", ");
      }
      if (lastName != null) {
         builder.append("lastName=");
         builder.append(lastName);
         builder.append(", ");
      }
      if (email != null) {
         builder.append("email=");
         builder.append(email);
         builder.append(", ");
      }
      if (orderNumber != null) {
         builder.append("orderNumber=");
         builder.append(orderNumber);
         builder.append(", ");
      }
      if (timeOrderPlaced != null) {
         builder.append("timeOrderPlaced=");
         builder.append(timeOrderPlaced);
         builder.append(", ");
      }
      if (orderItems != null) {
         builder.append("orderItems=");
         builder.append(orderItems);
      }
      builder.append("]");
      return builder.toString();
   }
}
