package com.process.sh4re.domain.auth.domain;

import com.process.sh4re.global.domain.Base;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name = "user_refresh_token")
@Getter
@Setter
@NoArgsConstructor
public class UserRefreshToken extends Base {
    private String username;
    private String refreshToken;
    private Date expiryDate;

    public UserRefreshToken(String username, String refreshToken, Date expiryDate) {
        this.username = username;
        this.refreshToken = refreshToken;
        this.expiryDate = expiryDate;
    }
}