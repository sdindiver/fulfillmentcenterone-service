package com.pluralsight.fulfillmentcenterone;

import javax.xml.bind.annotation.XmlRootElement;

/**
 * Response DTO returned by the {@link OrderService} API.
 *
 * <h2>JSON shape</h2>
 *
 * <pre>
 * {
 *   "responseCode": 200,
 *   "response": "Success!"
 * }
 * </pre>
 *
 * <h2>Field semantics</h2>
 * - {@code responseCode}: application-level status code (not necessarily the HTTP status).<br>
 * - {@code response}: human-readable message.
 */
@XmlRootElement
public class FulfillmentResponse {

   private int responseCode;
   private String response;

   /**
    * Creates an empty response.
    *
    * <p>
    * Required by JAXB/MOXy for deserialization.
    * </p>
    */
   public FulfillmentResponse() {

   }

   /**
    * Creates a response with the given values.
    *
    * @param responseCode application-level status code.
    * @param response message to return to the caller.
    */
   public FulfillmentResponse(int responseCode, String response) {
      super();
      this.responseCode = responseCode;
      this.response = response;
   }

   /**
    * Returns the application-level status code.
    *
    * @return application-level response code.
    */
   public int getResponseCode() {
      return responseCode;
   }

   /**
    * Sets the application-level status code.
    *
    * @param responseCode application-level response code.
    */
   public void setResponseCode(int responseCode) {
      this.responseCode = responseCode;
   }

   /**
    * Returns the response message.
    *
    * @return response message (may be {@code null}).
    */
   public String getResponse() {
      return response;
   }

   /**
    * Sets the response message.
    *
    * @param response response message.
    */
   public void setResponse(String response) {
      this.response = response;
   }

   /*
    * (non-Javadoc)
    * 
    * @see java.lang.Object#toString()
    */
   @Override
   public String toString() {
      StringBuilder builder = new StringBuilder();
      builder.append("FulfillmentResponse [responseCode=");
      builder.append(responseCode);
      builder.append(", ");
      if (response != null) {
         builder.append("response=");
         builder.append(response);
      }
      builder.append("]");
      return builder.toString();
   }
}
