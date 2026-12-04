package com.bootcamp.productos.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.net.URI;
import java.time.OffsetDateTime;
import java.util.*;
import java.util.Objects;
import org.springframework.lang.Nullable;

/**
 * ProductDetailResponse
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-03T22:05:20.804909330-06:00[America/Chicago]", comments = "Generator version: 7.28.0")
public class ProductDetailResponse {

  private @Nullable Long id;

  private @Nullable String name;

  private @Nullable Double basePrice;

  private @Nullable Double discountPercentage;

  private @Nullable Double finalPrice;

  private @Nullable Integer stock;

  public ProductDetailResponse id(@Nullable Long id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  
  @Schema(name = "id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public @Nullable Long getId() {
    return id;
  }

  @JsonProperty("id")
  public void setId(@Nullable Long id) {
    this.id = id;
  }

  public ProductDetailResponse name(@Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
   */
  
  @Schema(name = "name", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("name")
  public @Nullable String getName() {
    return name;
  }

  @JsonProperty("name")
  public void setName(@Nullable String name) {
    this.name = name;
  }

  public ProductDetailResponse basePrice(@Nullable Double basePrice) {
    this.basePrice = basePrice;
    return this;
  }

  /**
   * Get basePrice
   * @return basePrice
   */
  
  @Schema(name = "basePrice", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("basePrice")
  public @Nullable Double getBasePrice() {
    return basePrice;
  }

  @JsonProperty("basePrice")
  public void setBasePrice(@Nullable Double basePrice) {
    this.basePrice = basePrice;
  }

  public ProductDetailResponse discountPercentage(@Nullable Double discountPercentage) {
    this.discountPercentage = discountPercentage;
    return this;
  }

  /**
   * Get discountPercentage
   * @return discountPercentage
   */
  
  @Schema(name = "discountPercentage", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("discountPercentage")
  public @Nullable Double getDiscountPercentage() {
    return discountPercentage;
  }

  @JsonProperty("discountPercentage")
  public void setDiscountPercentage(@Nullable Double discountPercentage) {
    this.discountPercentage = discountPercentage;
  }

  public ProductDetailResponse finalPrice(@Nullable Double finalPrice) {
    this.finalPrice = finalPrice;
    return this;
  }

  /**
   * Get finalPrice
   * @return finalPrice
   */
  
  @Schema(name = "finalPrice", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("finalPrice")
  public @Nullable Double getFinalPrice() {
    return finalPrice;
  }

  @JsonProperty("finalPrice")
  public void setFinalPrice(@Nullable Double finalPrice) {
    this.finalPrice = finalPrice;
  }

  public ProductDetailResponse stock(@Nullable Integer stock) {
    this.stock = stock;
    return this;
  }

  /**
   * Get stock
   * @return stock
   */
  
  @Schema(name = "stock", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("stock")
  public @Nullable Integer getStock() {
    return stock;
  }

  @JsonProperty("stock")
  public void setStock(@Nullable Integer stock) {
    this.stock = stock;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ProductDetailResponse productDetailResponse = (ProductDetailResponse) o;
    return Objects.equals(this.id, productDetailResponse.id) &&
        Objects.equals(this.name, productDetailResponse.name) &&
        Objects.equals(this.basePrice, productDetailResponse.basePrice) &&
        Objects.equals(this.discountPercentage, productDetailResponse.discountPercentage) &&
        Objects.equals(this.finalPrice, productDetailResponse.finalPrice) &&
        Objects.equals(this.stock, productDetailResponse.stock);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, basePrice, discountPercentage, finalPrice, stock);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ProductDetailResponse {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    basePrice: ").append(toIndentedString(basePrice)).append("\n");
    sb.append("    discountPercentage: ").append(toIndentedString(discountPercentage)).append("\n");
    sb.append("    finalPrice: ").append(toIndentedString(finalPrice)).append("\n");
    sb.append("    stock: ").append(toIndentedString(stock)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

