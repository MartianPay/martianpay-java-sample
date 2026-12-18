package com.martianpay.sdk;

import com.martianpay.developer.Product;
import com.martianpay.developer.ProductCreateRequest;
import com.martianpay.developer.ProductGetRequest;
import com.martianpay.developer.ProductListRequest;
import com.martianpay.developer.ProductListResp;
import com.martianpay.developer.ProductUpdateRequest;
import com.martianpay.developer.ProductVariantPlanPrice;
import com.martianpay.developer.ProductVariantPlanPriceUpsertRequest;

import java.io.IOException;

/**
 * ProductService provides methods for managing products
 */
public class ProductService extends MartianPayClient {

    public ProductService(String apiKey) {
        super(apiKey);
    }

    public ProductService(String apiKey, String baseUrl) {
        super(apiKey, baseUrl);
    }

    /**
     * Lists products with pagination
     *
     * @param params Product list request parameters
     * @return Product list response
     * @throws IOException if request fails
     */
    public ProductListResp listProducts(ProductListRequest params) throws IOException {
        return sendRequestWithQuery("GET", "/v1/products", params, ProductListResp.class);
    }

    /**
     * Creates a product with variants
     *
     * @param params Product creation parameters
     * @return Created product
     * @throws IOException if request fails
     */
    public Product createProduct(ProductCreateRequest params) throws IOException {
        return sendRequest("POST", "/v1/products", params, Product.class);
    }

    /**
     * Retrieves product details
     *
     * @param productID Product ID
     * @return Product details
     * @throws IOException if request fails
     */
    public Product getProduct(String productID) throws IOException {
        return getProduct(productID, null);
    }

    /**
     * Retrieves product details with optional expand parameter
     *
     * @param productID Product ID
     * @param params Optional query parameters (use null for defaults, or set expand="selling_plans" to include selling plan details)
     * @return Product details
     * @throws IOException if request fails
     */
    public Product getProduct(String productID, ProductGetRequest params) throws IOException {
        String path = String.format("/v1/products/%s", productID);
        return sendRequestWithQuery("GET", path, params, Product.class);
    }

    /**
     * Updates product configuration
     *
     * @param productID Product ID
     * @param params Update parameters
     * @return Updated product
     * @throws IOException if request fails
     */
    public Product updateProduct(String productID, ProductUpdateRequest params) throws IOException {
        String path = String.format("/v1/products/%s", productID);
        return sendRequest("POST", path, params, Product.class);
    }

    /** Retrieves the recurring price override for a product variant and selling plan. */
    public ProductVariantPlanPrice getProductVariantPlanPrice(String productId, String variantId, String sellingPlanId) throws IOException {
        String path = productVariantPlanPricePath(productId, variantId, sellingPlanId);
        return sendRequest("GET", path, null, ProductVariantPlanPrice.class);
    }

    /** Creates or updates the recurring price override for a product variant and selling plan. */
    public ProductVariantPlanPrice upsertProductVariantPlanPrice(
            String productId,
            String variantId,
            String sellingPlanId,
            ProductVariantPlanPriceUpsertRequest params) throws IOException {
        String path = productVariantPlanPricePath(productId, variantId, sellingPlanId);
        return sendRequest("POST", path, params, ProductVariantPlanPrice.class);
    }

    /**
     * Deletes inactive product
     *
     * @param productID Product ID
     * @throws IOException if request fails
     */
    public void deleteProduct(String productID) throws IOException {
        String path = String.format("/v1/products/%s", productID);
        sendRequest("DELETE", path, null, Void.class);
    }

    private String productVariantPlanPricePath(String productId, String variantId, String sellingPlanId) {
        return String.format("/v1/products/%s/variants/%s/selling_plans/%s/price", productId, variantId, sellingPlanId);
    }
}
