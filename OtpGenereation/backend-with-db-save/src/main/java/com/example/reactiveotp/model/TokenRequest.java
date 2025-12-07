package com.example.reactiveotp.model;

import jakarta.validation.constraints.NotBlank;



public class TokenRequest {

    @NotBlank
    private String idToken;

	public String getIdToken() {
		return idToken;
	}

	public void setIdToken(String idToken) {
		this.idToken = idToken;
	}
}
