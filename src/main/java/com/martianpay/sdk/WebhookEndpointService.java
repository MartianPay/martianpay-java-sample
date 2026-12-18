package com.martianpay.sdk;

import com.martianpay.developer.WebhookEndpoint;
import com.martianpay.developer.WebhookEndpointListRequest;
import com.martianpay.developer.WebhookEndpointListResponse;
import com.martianpay.developer.WebhookEndpointParams;
import com.martianpay.developer.WebhookDeliveryListRequest;
import com.martianpay.developer.WebhookDeliveryListResponse;
import com.martianpay.developer.WebhookEventDeliveriesResponse;
import com.martianpay.developer.WebhookRetryResponse;

import java.io.IOException;

/** Service for managing webhook endpoint delivery configuration. */
public class WebhookEndpointService extends MartianPayClient {
    public WebhookEndpointService(String apiKey) {
        super(apiKey);
    }

    public WebhookEndpointService(String apiKey, String baseUrl) {
        super(apiKey, baseUrl);
    }

    /** Lists active and inactive webhook endpoints. */
    public WebhookEndpointListResponse listWebhookEndpoints(WebhookEndpointListRequest request) throws IOException {
        return sendRequest("POST", "/v1/webhook_endpoints/list", request, WebhookEndpointListResponse.class);
    }

    /** Creates an active webhook endpoint. */
    public WebhookEndpoint createWebhookEndpoint(WebhookEndpointParams request) throws IOException {
        return sendRequest("POST", "/v1/webhook_endpoints", request, WebhookEndpoint.class);
    }

    /** Retrieves one webhook endpoint. */
    public WebhookEndpoint getWebhookEndpoint(String endpointId) throws IOException {
        return sendRequest("GET", String.format("/v1/webhook_endpoints/%s", endpointId), null, WebhookEndpoint.class);
    }

    /** Updates endpoint URL, description, or enabled event types. */
    public WebhookEndpoint updateWebhookEndpoint(String endpointId, WebhookEndpointParams request) throws IOException {
        return sendRequest("POST", String.format("/v1/webhook_endpoints/%s", endpointId), request, WebhookEndpoint.class);
    }

    /** Deletes an endpoint permanently. */
    public void deleteWebhookEndpoint(String endpointId) throws IOException {
        sendRequest("DELETE", String.format("/v1/webhook_endpoints/%s", endpointId), null, Void.class);
    }

    /** Resumes delivery to an inactive endpoint. */
    public WebhookEndpoint activateWebhookEndpoint(String endpointId) throws IOException {
        return updateWebhookEndpointStatus(endpointId, "activate");
    }

    /** Stops delivery until the endpoint is activated again. */
    public WebhookEndpoint deactivateWebhookEndpoint(String endpointId) throws IOException {
        return updateWebhookEndpointStatus(endpointId, "deactivate");
    }

    /** Lists delivery attempts for an endpoint. */
    public WebhookDeliveryListResponse listWebhookEndpointDeliveries(String endpointId, WebhookDeliveryListRequest request) throws IOException {
        return sendRequest("POST", String.format("/v1/webhook_endpoints/%s/deliveries", endpointId), request, WebhookDeliveryListResponse.class);
    }

    /** Retrieves delivery attempts across all endpoints for an event. */
    public WebhookEventDeliveriesResponse getWebhookEventDeliveries(String eventId) throws IOException {
        return sendRequest("GET", String.format("/v1/events/%s/deliveries", eventId), null, WebhookEventDeliveriesResponse.class);
    }

    /** Queues a retry for an event at one endpoint. */
    public WebhookRetryResponse retryWebhookEndpointDelivery(String endpointId, String eventId) throws IOException {
        String path = String.format("/v1/webhook_endpoints/%s/events/%s/retry", endpointId, eventId);
        return sendRequest("POST", path, null, WebhookRetryResponse.class);
    }

    /** Queues delivery retries to all active endpoints for an event. */
    public WebhookRetryResponse retryWebhookEvent(String eventId) throws IOException {
        return sendRequest("POST", String.format("/v1/events/%s/retry", eventId), null, WebhookRetryResponse.class);
    }

    private WebhookEndpoint updateWebhookEndpointStatus(String endpointId, String action) throws IOException {
        String path = String.format("/v1/webhook_endpoints/%s/%s", endpointId, action);
        return sendRequest("POST", path, null, WebhookEndpoint.class);
    }
}
