package com.martianpay.developer;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/** Paginated webhook delivery attempts for an endpoint. */
public class WebhookDeliveryListResponse {
    @SerializedName("deliveries")
    private List<WebhookDelivery> deliveries;

    @SerializedName("total")
    private Integer total;

    @SerializedName("page")
    private Integer page;

    @SerializedName("page_size")
    private Integer pageSize;

    public List<WebhookDelivery> getDeliveries() { return deliveries; }
    public void setDeliveries(List<WebhookDelivery> deliveries) { this.deliveries = deliveries; }

    public Integer getTotal() { return total; }
    public void setTotal(Integer total) { this.total = total; }

    public Integer getPage() { return page; }
    public void setPage(Integer page) { this.page = page; }

    public Integer getPageSize() { return pageSize; }
    public void setPageSize(Integer pageSize) { this.pageSize = pageSize; }
}
