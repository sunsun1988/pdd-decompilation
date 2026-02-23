package com.xunmeng.pinduoduo.common.upload.c;

import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {
    public static int a(Exception exc) {
        if (exc == null) {
            return 0;
        }
        if (exc instanceof JSONException) {
            return -99998;
        }
        return com.xunmeng.pinduoduo.http.exception.a.a(com.xunmeng.pinduoduo.http.exception.a.b(exc));
    }
}
