
package com.zomato.user.dto;

public class AuthResponse {

    private String token;
    private String tokenType;
    private String email;
    private String message;

    public AuthResponse() {
    }

    public AuthResponse(String token, String email, String message) {
        this.token = token;
        this.tokenType = "Bearer";
        this.email = email;
        this.message = message;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
