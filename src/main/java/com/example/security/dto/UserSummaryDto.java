package com.example.security.dto;

public class UserSummaryDto {
	  private String username;
	    private long orderCount;

	    public UserSummaryDto(String username, long orderCount) {
	        this.username = username;
	        this.orderCount = orderCount;
	    }

	    public String getUsername() { return username; }
	    public long getOrderCount() { return orderCount; }
}
