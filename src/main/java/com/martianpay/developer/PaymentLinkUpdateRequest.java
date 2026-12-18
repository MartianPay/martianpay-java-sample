package com.martianpay.developer;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Request to update an existing payment link.
 */
public class PaymentLinkUpdateRequest {
    /**
     * Whether the payment link is active and accessible.
     */
    @SerializedName("active")
    private Boolean active;

    /** Whether buyers can change quantity on checkout. */
    @SerializedName("quantity_editable")
    private Boolean quantityEditable;

    /** Allowed payment methods. An empty list enables all methods; null leaves it unchanged. */
    @SerializedName("allowed_payment_methods")
    private List<String> allowedPaymentMethods;

    // Getters and Setters
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }

    public Boolean getQuantityEditable() { return quantityEditable; }
    public void setQuantityEditable(Boolean quantityEditable) { this.quantityEditable = quantityEditable; }

    public List<String> getAllowedPaymentMethods() { return allowedPaymentMethods; }
    public void setAllowedPaymentMethods(List<String> allowedPaymentMethods) { this.allowedPaymentMethods = allowedPaymentMethods; }
}
