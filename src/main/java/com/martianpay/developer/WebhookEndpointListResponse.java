package com.martianpay.developer;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/** Paginated webhook endpoint list. */
public class WebhookEndpointListResponse {
    @SerializedName("webhook_endpoints")
    private List<WebhookEndpoint> webhookEndpoints;

    @SerializedName("total")
    private Integer total;

    @SerializedName("page")
    private Integer page;

    @SerializedName("page_size")
    private Integer pageSize;

    public List<WebhookEndpoint> getWebhookEndpoints() { return webhookEndpoints; }
    public void setWebhookEndpoints(List<WebhookEndpoint> webhookEndpoints) { this.webhookEndpoints = webhookEndpoints; }

    public Integer getTotal() { return total; }
    public void setTotal(Integer total) { this.total = total; }

    public Integer getPage() { return page; }
    public void setPage(Integer page) { this.page = page; }

    public Integer getPageSize() { return pageSize; }
    public void setPageSize(Integer pageSize) { this.pageSize = pageSize; }
}
