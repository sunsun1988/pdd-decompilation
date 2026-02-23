package com.xunmeng.pinduoduo.basekit.http.dns.model;

import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HttpDnsPack {
    public String domain = com.pushsdk.a.d;
    public String clientIp = com.pushsdk.a.d;
    public a IPv4 = null;
    public a IPv6 = null;
    public long time = System.currentTimeMillis();

    public List<String> getIPs() {
        return getIp(2, false);
    }

    public boolean isEmpty(int i) {
        if (i == 0) {
            a aVar = this.IPv4;
            return aVar == null || aVar.f8771a == null || this.IPv4.f8771a.isEmpty();
        } else if (i == 1) {
            a aVar2 = this.IPv6;
            return aVar2 == null || aVar2.f8771a == null || this.IPv6.f8771a.isEmpty();
        } else {
            a aVar3 = this.IPv4;
            if (aVar3 == null || aVar3.f8771a == null || this.IPv4.f8771a.isEmpty()) {
                a aVar4 = this.IPv6;
                return aVar4 == null || aVar4.f8771a == null || this.IPv6.f8771a.isEmpty();
            }
            return false;
        }
    }

    public boolean match(int i) {
        a aVar;
        if (i == 0) {
            a aVar2 = this.IPv4;
            return (aVar2 == null || aVar2.f8771a == null || this.IPv4.f8771a.isEmpty()) ? false : true;
        } else if (i == 1) {
            a aVar3 = this.IPv6;
            return (aVar3 == null || aVar3.f8771a == null || this.IPv6.f8771a.isEmpty()) ? false : true;
        } else {
            a aVar4 = this.IPv4;
            return (aVar4 == null || aVar4.f8771a == null || this.IPv4.f8771a.isEmpty() || (aVar = this.IPv6) == null || aVar.f8771a == null || this.IPv6.f8771a.isEmpty()) ? false : true;
        }
    }

    public HttpDnsPack copy() {
        a e;
        HttpDnsPack httpDnsPack = new HttpDnsPack();
        httpDnsPack.domain = this.domain;
        httpDnsPack.clientIp = this.clientIp;
        a aVar = this.IPv4;
        a aVar2 = null;
        if (aVar == null) {
            e = null;
        } else {
            e = aVar.e();
        }
        httpDnsPack.IPv4 = e;
        a aVar3 = this.IPv6;
        if (aVar3 != null) {
            aVar2 = aVar3.e();
        }
        httpDnsPack.IPv6 = aVar2;
        httpDnsPack.time = this.time;
        return httpDnsPack;
    }

    public List<String> getIp(int i, boolean z) {
        List list;
        List list2;
        List list3;
        ArrayList arrayList = new ArrayList();
        if (i == 0) {
            a aVar = this.IPv4;
            if (aVar != null && aVar.f8771a != null) {
                return this.IPv4.f8771a;
            }
            return arrayList;
        } else if (i == 1) {
            a aVar2 = this.IPv6;
            if (aVar2 != null && aVar2.f8771a != null) {
                return this.IPv6.f8771a;
            }
            return arrayList;
        } else {
            a aVar3 = this.IPv4;
            if (aVar3 == null && this.IPv6 == null) {
                return arrayList;
            }
            if (aVar3 == null) {
                a aVar4 = this.IPv6;
                if (aVar4 != null && aVar4.f8771a != null) {
                    return this.IPv6.f8771a;
                }
                return arrayList;
            }
            a aVar5 = this.IPv6;
            if (aVar5 == null) {
                if (aVar3 != null && aVar3.f8771a != null) {
                    return this.IPv4.f8771a;
                }
                return arrayList;
            }
            if (z) {
                if (aVar5.f8771a == null) {
                    list3 = new ArrayList();
                } else {
                    list3 = this.IPv6.f8771a;
                }
                list2 = this.IPv4.f8771a == null ? new ArrayList() : this.IPv4.f8771a;
            } else {
                if (aVar5.f8771a == null) {
                    list = new ArrayList();
                } else {
                    list = this.IPv6.f8771a;
                }
                list2 = list;
                if (this.IPv4.f8771a == null) {
                    list3 = new ArrayList();
                } else {
                    list3 = this.IPv4.f8771a;
                }
            }
            int max = Math.max(list3.size(), list2.size());
            for (int i2 = 0; i2 < max; i2++) {
                if (i2 < list3.size()) {
                    arrayList.add((String) list3.get(i2));
                }
                if (i2 < list2.size()) {
                    arrayList.add((String) list2.get(i2));
                }
            }
            return arrayList;
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("HttpDnsPack{");
        stringBuffer.append("domain='");
        stringBuffer.append(this.domain);
        stringBuffer.append('\'');
        stringBuffer.append(", device_ip='");
        stringBuffer.append(this.clientIp);
        stringBuffer.append('\'');
        stringBuffer.append(", IPv4=");
        stringBuffer.append(this.IPv4);
        stringBuffer.append(", IPv6=");
        stringBuffer.append(this.IPv6);
        stringBuffer.append('}');
        return stringBuffer.toString();
    }
}
