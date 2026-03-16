package com.tap.model;

public class Restaurant {

	  private int restaurantId;
	    private String name;
	    private int adminUserId;
	    private String address;
	    private String cuisineType;
	    private double rating;
	    private int eta;
	    private String restaurantImageUrl;
	    private boolean isAvailable;
		public int getRestaurantId() {
			return restaurantId;
		}
		public void setRestaurantId(int restaurantId) {
			this.restaurantId = restaurantId;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public int getAdminUserId() {
			return adminUserId;
		}
		public void setAdminUserId(int adminUserId) {
			this.adminUserId = adminUserId;
		}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		public String getCuisineType() {
			return cuisineType;
		}
		public void setCuisineType(String cuisineType) {
			this.cuisineType = cuisineType;
		}
		public double getRating() {
			return rating;
		}
		public void setRating(double rating) {
			this.rating = rating;
		}
		public int getEta() {
			return eta;
		}
		public void setEta(int eta) {
			this.eta = eta;
		}
		public String getRestaurantImageUrl() {
			return restaurantImageUrl;
		}
		public void setRestaurantImageUrl(String restaurantImageUrl) {
			this.restaurantImageUrl = restaurantImageUrl;
		}
		public boolean isAvailable() {
			return isAvailable;
		}
		public void setAvailable(boolean isAvailable) {
			this.isAvailable = isAvailable;
		}
		public Restaurant() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Restaurant(int restaurantId, String name, int adminUserId, String address, String cuisineType,
				double rating, int eta, String restaurantImageUrl, boolean isAvailable) {
			super();
			this.restaurantId = restaurantId;
			this.name = name;
			this.adminUserId = adminUserId;
			this.address = address;
			this.cuisineType = cuisineType;
			this.rating = rating;
			this.eta = eta;
			this.restaurantImageUrl = restaurantImageUrl;
			this.isAvailable = isAvailable;
		}
		
		
		
		
		
		@Override
		public String toString() {
			return "Restaurant [restaurantId=" + restaurantId + ", name=" + name + ", adminUserId=" + adminUserId
					+ ", address=" + address + ", cuisineType=" + cuisineType + ", rating=" + rating + ", eta=" + eta
					+ ", restaurantImageUrl=" + restaurantImageUrl + ", isAvailable=" + isAvailable + "]";
		}
	    
}
