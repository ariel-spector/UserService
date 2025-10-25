package com.example.UserService.DTO;

public class UserValidationDTO {
	private Long userId;
	private boolean isValid;


	public UserValidationDTO() {
	}

	public UserValidationDTO(Long userId, boolean isValid) {
		this.userId = userId;
		this.isValid= isValid;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public boolean isValid() {
		return isValid;
	}

	public void setValid(boolean valid) {
		isValid = valid;
	}
}
