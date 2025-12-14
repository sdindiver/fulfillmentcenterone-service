package com.pluralsight.fulfillmentcenterone;

import java.math.BigDecimal;

import javax.xml.bind.annotation.XmlRootElement;

/**
 * Domain model representing a single line item within an {@link Order}.
 *
 * <h2>JSON shape</h2>
 *
 * <pre>
 * {
 *   "itemNumber": "SKU-1234",
 *   "price": 12.33,
 *   "quantity": 5
 * }
 * </pre>
 */
@XmlRootElement
public class OrderItem {

   private String itemNumber;
   private BigDecimal price;
   private int quantity;

   /**
    * Creates an empty line item.
    *
    * <p>
    * Required by JAXB/MOXy for deserialization.
    * </p>
    */
   public OrderItem() {

   }

   /**
    * Creates a line item with the given values.
    *
    * @param itemNumber item identifier / SKU.
    * @param price unit price.
    * @param quantity quantity ordered.
    */
   public OrderItem(String itemNumber, BigDecimal price, int quantity) {
      super();
      this.itemNumber = itemNumber;
      this.price = price;
      this.quantity = quantity;
   }

   /**
    * Returns the item identifier / SKU.
    *
    * @return item number (may be {@code null}).
    */
   public String getItemNumber() {
      return itemNumber;
   }

   /**
    * Sets the item identifier / SKU.
    *
    * @param itemNumber item number.
    */
   public void setItemNumber(String itemNumber) {
      this.itemNumber = itemNumber;
   }

   /**
    * Returns the unit price.
    *
    * @return unit price (may be {@code null}).
    */
   public BigDecimal getPrice() {
      return price;
   }

   /**
    * Sets the unit price.
    *
    * @param price unit price.
    */
   public void setPrice(BigDecimal price) {
      this.price = price;
   }

   /**
    * Returns the quantity ordered.
    *
    * @return quantity.
    */
   public int getQuantity() {
      return quantity;
   }

   /**
    * Sets the quantity ordered.
    *
    * @param quantity quantity.
    */
   public void setQuantity(int quantity) {
      this.quantity = quantity;
   }

   /*
    * (non-Javadoc)
    * 
    * @see java.lang.Object#toString()
    */
   @Override
   public String toString() {
      StringBuilder builder = new StringBuilder();
      builder.append("OrderItem [");
      if (itemNumber != null) {
         builder.append("itemNumber=");
         builder.append(itemNumber);
         builder.append(", ");
      }
      if (price != null) {
         builder.append("price=");
         builder.append(price);
         builder.append(", ");
      }
      builder.append("quantity=");
      builder.append(quantity);
      builder.append("]");
      return builder.toString();
   }

}
