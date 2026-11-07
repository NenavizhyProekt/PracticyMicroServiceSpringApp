package com.optimagrowth.organization.utils;

import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;


@Component
public class UserContext {
    public static final String CORRELATION_ID = "tmx-correlation-id";
    public static final String AUTH_TOKEN     = "tmx-auth-token";
    public static final String USER_ID        = "tmx-user-id";
    public static final String ORG_ID         = "tmx-org-id";

    private static final ThreadLocal<String> correlationId = new ThreadLocal<>();
    private static final ThreadLocal<String> authToken= new ThreadLocal<>();
    private static final ThreadLocal<String> userId = new ThreadLocal<>();
    private static final ThreadLocal<String> orgId = new ThreadLocal<>();

    public static String getCorrelationId() { return correlationId.get();}
    public static void setCorrelationId(String corId) { correlationId.set(corId); }

    public static String getAuthToken() {return authToken.get();}
    public static void setAuthToken(String aToken) { authToken.set(aToken); }

    public static String getUserId() {return userId.get();}
    public static void setUserId(String uId) {userId.set(uId);}

    public static String getOrgId() {return orgId.get();}
    public static void setOrgId(String oId) {orgId.set(oId);}

    public static HttpHeaders getHttpHeaders(){
        HttpHeaders httpHeaders = new org.springframework.http.HttpHeaders();
        httpHeaders.set(CORRELATION_ID, getCorrelationId());

        return httpHeaders;
    }

}