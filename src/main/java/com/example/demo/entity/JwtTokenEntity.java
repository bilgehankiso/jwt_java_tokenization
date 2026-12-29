package com.example.demo.entity;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "jwt_tokens")
public class JwtTokenEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String uuid;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String token;

    @Column(nullable = false)
    private String tokenType;

    @Column(nullable = false)
    private Date createdDate;

    @Column(nullable = false)
    private Date expiredDate;

    @Column(nullable = false)
    private String createdBy;

    private String inputData;

    public JwtTokenEntity() {

    }
    public JwtTokenEntity(String uuid, String token, String tokenType, Date createdDate, Date expiredDate, String createdBy, String inputData) {
        this.uuid = uuid;
        this.token = token;
        this.tokenType = tokenType;
        this.createdDate = createdDate;
        this.expiredDate = expiredDate;
        this.createdBy = createdBy;
        this.inputData = inputData;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public String getTokenType() { return tokenType; }
    public void setTokenType(String tokenType) { this.tokenType = tokenType; }
    public Date getCreatedDate() { return createdDate; }
    public void setCreatedDate(Date createdDate) { this.createdDate = createdDate; }
    public Date getExpiredDate() { return expiredDate; }
    public void setExpiredDate(Date expiredDate) { this.expiredDate = expiredDate; }
    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
    public String getInputData() { return inputData; }
    public void setInputData(String inputData) { this.inputData = inputData; }
}
