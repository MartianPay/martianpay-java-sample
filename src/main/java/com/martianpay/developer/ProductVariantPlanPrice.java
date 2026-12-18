package com.martianpay.developer;

import com.google.gson.annotations.SerializedName;

/** Effective recurring price override for one product variant and selling plan. */
public class ProductVariantPlanPrice {
    @SerializedName("product_id")
    private String productId;

    @SerializedName("variant_id")
    private String variantId;

    @SerializedName("selling_plan_id")
    private String sellingPlanId;

    @SerializedName("price")
    private AssetAmount price;

    @SerializedName("version")
    private Long version;

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getVariantId() { return variantId; }
    public void setVariantId(String variantId) { this.variantId = variantId; }

    public String getSellingPlanId() { return sellingPlanId; }
    public void setSellingPlanId(String sellingPlanId) { this.sellingPlanId = sellingPlanId; }

    public AssetAmount getPrice() { return price; }
    public void setPrice(AssetAmount price) { this.price = price; }

    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }
}
