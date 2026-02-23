package com.xunmeng.pinduoduo.translink.response;

import com.pushsdk.a;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TransLinkResponse {
    private String url = a.d;
    private Map<String, ?> bizData = new HashMap();

    public void setBizData(Map<String, ?> map) {
        this.bizData = map;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public Map<String, ?> getBizData() {
        return this.bizData;
    }

    public String getUrl() {
        return this.url;
    }
}
