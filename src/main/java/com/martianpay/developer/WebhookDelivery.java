package com.martianpay.developer;

import com.google.gson.annotations.SerializedName;

/** Result of a single webhook delivery attempt. */
public class WebhookDelivery {
    @SerializedName("event_id")
    private String eventId;

    @SerializedName("event_type")
    private String eventType;

    @SerializedName("url")
    private String url;

    @SerializedName("response_status")
    private String responseStatus;

    @SerializedName("response_detail")
    private String responseDetail;

    @SerializedName("created")
    private Long created;

    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getResponseStatus() { return responseStatus; }
    public void setResponseStatus(String responseStatus) { this.responseStatus = responseStatus; }

    public String getResponseDetail() { return responseDetail; }
    public void setResponseDetail(String responseDetail) { this.responseDetail = responseDetail; }

    public Long getCreated() { return created; }
    public void setCreated(Long created) { this.created = created; }
}
