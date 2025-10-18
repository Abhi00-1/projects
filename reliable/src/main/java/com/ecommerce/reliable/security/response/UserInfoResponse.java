package com.ecommerce.reliable.security.response;

import java.util.List;

public class UserInfoResponse   {
    private Long id;
    private String jwtToken;
    private String userName;
    private List<String> roles;

    public UserInfoResponse(Long id,String userName, List<String> roles, String jwtToken) {
        this.id=id;
        this.userName = userName;
        this.roles = roles;
        this.jwtToken = jwtToken;
    }

    public UserInfoResponse(Long id, String username, List<String> roles) {
        this.id=id;
        this.userName = username;
        this.roles = roles;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
