package com.pluralsight.fulfillmentcenterone;

import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import java.io.IOException;
import java.net.URI;

/**
 * Application entrypoint and embedded HTTP server bootstrap.
 * <p>
 * This project runs an embedded Grizzly HTTP server and exposes JAX-RS resources
 * found in the {@code com.pluralsight.fulfillmentcenterone} package.
 * </p>
 *
 * <h2>Usage</h2>
 * Run via Maven:
 *
 * <pre>
 * mvn exec:java
 * </pre>
 *
 * The service will listen under {@link #BASE_URI}. The primary API endpoint in this
 * project is:
 *
 * <pre>
 * POST {BASE_URI}orderFulfillment/processOrders
 * </pre>
 *
 * The application also exposes a WADL document at:
 *
 * <pre>
 * GET {BASE_URI}application.wadl
 * </pre>
 */
public class Main {
    // Base URI the Grizzly HTTP server will listen on
    public static final String BASE_URI = "http://localhost:8090/services/";

    /**
     * Starts Grizzly HTTP server exposing JAX-RS resources defined in this application.
     *
     * <p>
     * The server is configured to scan the {@code com.pluralsight.fulfillmentcenterone}
     * package for JAX-RS resources (e.g. {@link OrderService}).
     * </p>
     *
     * @return Grizzly HTTP server instance (already started).
     */
    public static HttpServer startServer() {
        // create a resource config that scans for JAX-RS resources and providers
        // in com.pluralsight.fulfillmentcenterone package
        final ResourceConfig rc = new ResourceConfig().packages("com.pluralsight.fulfillmentcenterone");

        // create and start a new instance of grizzly http server
        // exposing the Jersey application at BASE_URI
        return GrizzlyHttpServerFactory.createHttpServer(URI.create(BASE_URI), rc);
    }

    /**
     * Starts the server and blocks until the user hits Enter.
     *
     * @param args CLI args (unused).
     * @throws IOException if reading from stdin fails.
     */
    public static void main(String[] args) throws IOException {
        final HttpServer server = startServer();
        System.out.println(String.format("Jersey app started with WADL available at "
                + "%sapplication.wadl\nHit enter to stop it...", BASE_URI));
        System.in.read();
        server.stop();
    }
}

