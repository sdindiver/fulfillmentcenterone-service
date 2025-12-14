package com.pluralsight.fulfillmentcenterone;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

/**
 * Order fulfillment REST resource.
 *
 * <h2>Base path</h2>
 * This resource is mounted at:
 *
 * <pre>
 * /orderFulfillment
 * </pre>
 *
 * <h2>Endpoints</h2>
 * <h3>POST /orderFulfillment/processOrders</h3>
 * Accepts an {@link OrderRequest} payload containing one or more orders to be fulfilled.
 *
 * <h4>Content types</h4>
 * - Request: {@code application/json}<br>
 * - Response: {@code application/json}
 *
 * <h4>Example request (curl)</h4>
 *
 * <pre>
 * curl -sS -X POST \
 *   -H 'Content-Type: application/json' \
 *   -d '{
 *     "orders": [{
 *       "firstName": "Tester",
 *       "lastName": "Test",
 *       "email": "test@test.com",
 *       "orderNumber": "1234",
 *       "timeOrderPlaced": "2014-12-23T17:38:03Z",
 *       "orderItems": [{
 *         "itemNumber": "SKU-1234",
 *         "price": 12.33,
 *         "quantity": 5
 *       }]
 *     }]
 *   }' \
 *   'http://localhost:8090/services/orderFulfillment/processOrders'
 * </pre>
 *
 * <h4>Example response</h4>
 *
 * <pre>
 * {"responseCode":200,"response":"Success!"}
 * </pre>
 *
 * <h2>Notes</h2>
 * This sample implementation currently logs the incoming request and always returns
 * a successful {@link FulfillmentResponse}. In a production-ready implementation,
 * this method would validate inputs, perform fulfillment steps, and return appropriate
 * error codes/messages.
 */
@Path("orderFulfillment")
public class OrderService {

   /**
    * Processes an order fulfillment request.
    *
    * <p>
    * Input is deserialized from JSON into an {@link OrderRequest} object.
    * The current implementation prints the request to stderr and returns a constant
    * success response.
    * </p>
    *
    * @param orderRequest request payload containing one or more orders; may be {@code null}
    *                     if the client sends an empty/invalid body.
    * @return response payload indicating success/failure.
    */
   @POST
   @Path("processOrders")
   @Consumes(MediaType.APPLICATION_JSON)
   @Produces(MediaType.APPLICATION_JSON)
   public FulfillmentResponse processOrders(OrderRequest orderRequest) {
      System.err.println(orderRequest);
      FulfillmentResponse response = new FulfillmentResponse(200, "Success!");
      return response;
   }
}
