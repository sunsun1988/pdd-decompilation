package com.xunmeng.pinduoduo.basekit.http.dns;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class DomainInfo {
    public boolean expired;
    public Map<String, String> extraMap = new HashMap();
    public String host;
    public List<String> ip;
    public String url;

    private String list2Str(List<String> list) {
        if (list != null && list.size() != 0) {
            StringBuilder sb = new StringBuilder();
            for (String str : list) {
                sb.append(str);
                sb.append(", ");
            }
            return sb.toString();
        }
        return com.pushsdk.a.d;
    }

    public String toString() {
        return "host: " + this.host + "\nurl: " + this.url + "\nextra: " + this.extraMap + "\nip: " + list2Str(this.ip);
    }
}
