package com.xunmeng.pinduoduo.web.modules.api_pre_request;

import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ApiReqConfig {
    private int cacheTime;
    private Map<String, FetchConfig> customHeaders;
    private List<String> defaultHeaders;
    private int forceAntiToken;
    private String method;
    private List<String> negligibleHeaders;
    private List<String> negligibleParams;
    private Map<String, FetchConfig> params;
    private Map<String, FetchConfig> pathComponents;
    private int timeout;
    private String url;

    public void setCacheTime(int i) {
        this.cacheTime = i;
    }

    public void setCustomHeaders(Map<String, FetchConfig> map) {
        this.customHeaders = map;
    }

    public void setDefaultHeaders(List<String> list) {
        this.defaultHeaders = list;
    }

    public void setForceAntiToken(int i) {
        this.forceAntiToken = i;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setNegligibleHeaders(List<String> list) {
        this.negligibleHeaders = list;
    }

    public void setNegligibleParams(List<String> list) {
        this.negligibleParams = list;
    }

    public void setParams(Map<String, FetchConfig> map) {
        this.params = map;
    }

    public void setPathComponents(Map<String, FetchConfig> map) {
        this.pathComponents = map;
    }

    public void setTimeout(int i) {
        this.timeout = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public int getCacheTime() {
        return this.cacheTime;
    }

    public Map<String, FetchConfig> getCustomHeaders() {
        return this.customHeaders;
    }

    public List<String> getDefaultHeaders() {
        return this.defaultHeaders;
    }

    public int getForceAntiToken() {
        return this.forceAntiToken;
    }

    public String getMethod() {
        return this.method;
    }

    public List<String> getNegligibleHeaders() {
        return this.negligibleHeaders;
    }

    public List<String> getNegligibleParams() {
        return this.negligibleParams;
    }

    public Map<String, FetchConfig> getParams() {
        return this.params;
    }

    public Map<String, FetchConfig> getPathComponents() {
        return this.pathComponents;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public String getUrl() {
        return this.url;
    }
}
