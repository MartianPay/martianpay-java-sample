package com.martianpay.developer;

import com.google.gson.annotations.SerializedName;

/** Request parameters for listing webhook endpoints. */
public class WebhookEndpointListRequest {
    @SerializedName("page")
    private Integer page;

    @SerializedName("page_size")
    private Integer pageSize;

    public Integer getPage() { return page; }
    public void setPage(Integer page) { this.page = page; }

    public Integer getPageSize() { return pageSize; }
    public void setPageSize(Integer pageSize) { this.pageSize = pageSize; }
}
