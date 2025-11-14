package com.airport.robotdemo.data.model;

import java.io.Serializable;

/**
 * Promotion Entity
 * Represent khuyến mãi tại sân bay
 *
 * Liên quan đến:
 * - BP-05: Airport Promotions and Offers
 *
 * @author Airport Robot Team
 * @version 1.0.0
 */
public class Promotion implements Serializable {

    private String promotionId;
    private String title;
    private String description;
    private String shopName;
    private String locationId;
    private String imageUrl;
    private String discountPercentage;
    private String validFrom;
    private String validUntil;
    private String category; // Food, Shopping, Service
    private boolean isActive;

    // Constructor
    public Promotion() {
    }

    public Promotion(String promotionId, String title, String shopName) {
        this.promotionId = promotionId;
        this.title = title;
        this.shopName = shopName;
        this.isActive = true;
    }

    // Getters and Setters
    public String getPromotionId() {
        return promotionId;
    }

    public void setPromotionId(String promotionId) {
        this.promotionId = promotionId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getLocationId() {
        return locationId;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getDiscountPercentage() {
        return discountPercentage;
    }

    public void setDiscountPercentage(String discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    public String getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(String validFrom) {
        this.validFrom = validFrom;
    }

    public String getValidUntil() {
        return validUntil;
    }

    public void setValidUntil(String validUntil) {
        this.validUntil = validUntil;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return "Promotion{" +
                "title='" + title + '\'' +
                ", shopName='" + shopName + '\'' +
                ", discountPercentage='" + discountPercentage + '\'' +
                '}';
    }
}

