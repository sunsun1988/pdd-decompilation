package com.xunmeng.pinduoduo.basekit.http.dns.model;

import android.util.Pair;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class IPListPackage {
    private Pair<List<String>, Boolean> ipv4;
    private Pair<List<String>, Boolean> ipv6;

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("DomainIPInfo{");
        stringBuffer.append(", ipv4=");
        stringBuffer.append(this.ipv4);
        stringBuffer.append(", ipv6=");
        stringBuffer.append(this.ipv6);
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    public void setIpv4(Pair<List<String>, Boolean> pair) {
        this.ipv4 = pair;
    }

    public void setIpv6(Pair<List<String>, Boolean> pair) {
        this.ipv6 = pair;
    }

    public Pair<List<String>, Boolean> getIpv4() {
        return this.ipv4;
    }

    public Pair<List<String>, Boolean> getIpv6() {
        return this.ipv6;
    }
}
