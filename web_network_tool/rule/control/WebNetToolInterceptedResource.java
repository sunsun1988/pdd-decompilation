package com.xunmeng.pinduoduo.web_network_tool.rule.control;

import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WebNetToolInterceptedResource implements Serializable {
    private long startTimestamp;
    private String url;

    public WebNetToolInterceptedResource(String str, long j) {
        this.url = str;
        this.startTimestamp = j;
    }

    public void setStartTimestamp(long j) {
        this.startTimestamp = j;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public WebNetToolInterceptedResource() {
    }

    public long getStartTimestamp() {
        return this.startTimestamp;
    }

    public String getUrl() {
        return this.url;
    }
}
