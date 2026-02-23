package com.xunmeng.pinduoduo.web_network_tool.util;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d {
    public static String a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return com.pushsdk.a.d;
                            }
                            return "SSL_INVALID";
                        }
                        return "SSL_DATE_INVALID";
                    }
                    return "SSL_UNTRUSTED";
                }
                return "SSL_IDMISMATCH";
            }
            return "SSL_EXPIRED";
        }
        return "SSL_NOTYETVALID";
    }
}
