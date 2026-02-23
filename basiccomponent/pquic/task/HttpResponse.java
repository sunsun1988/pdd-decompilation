package com.xunmeng.pinduoduo.basiccomponent.pquic.task;

import java.io.Serializable;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HttpResponse implements Serializable {
    public byte[] body;
    public HashMap<String, String> headers;
    public int statusCode;

    public HttpResponse(int i, HashMap<String, String> hashMap, byte[] bArr) {
        this.statusCode = i;
        if (hashMap != null) {
            this.headers = hashMap;
        } else {
            this.headers = new HashMap<>();
        }
        if (bArr != null && bArr.length > 0) {
            this.body = new byte[bArr.length];
            this.body = bArr;
            return;
        }
        this.body = new byte[0];
    }
}
