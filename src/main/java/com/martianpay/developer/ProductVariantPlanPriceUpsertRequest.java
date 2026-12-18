package com.martianpay.developer;

import com.google.gson.annotations.SerializedName;

/** Request to create or update a recurring price override for a variant-plan pair. */
public class ProductVariantPlanPriceUpsertRequest {
    @SerializedName("price")
    private AssetAmount price;

    /** Optional optimistic-lock version. Omit to use the current version. */
    @SerializedName("expected_version")
    private Long expectedVersion;

    public AssetAmount getPrice() { return price; }
    public void setPrice(AssetAmount price) { this.price = price; }

    public Long getExpectedVersion() { return expectedVersion; }
    public void setExpectedVersion(Long expectedVersion) { this.expectedVersion = expectedVersion; }
}
