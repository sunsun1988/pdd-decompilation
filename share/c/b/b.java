package com.xunmeng.pinduoduo.share.c.b;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
class b {
    @SerializedName("title")

    /* renamed from: a  reason: collision with root package name */
    private String f20733a;
    @SerializedName("message")
    private String b;
    @SerializedName("thumb_url")
    private String c;
    @SerializedName("share_url")
    private String d;
    @SerializedName("image_url")
    private String e;
    @SerializedName("cipher_content")
    private Map<String, String> f;
    @SerializedName("cipher_window")
    private Map<String, String> g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(com.xunmeng.pinduoduo.share.b.a aVar, boolean z) {
        if (aVar != null) {
            this.f20733a = aVar.l;
            this.b = aVar.m;
            this.c = aVar.n;
            this.d = aVar.o;
            this.e = aVar.p;
            if (z) {
                this.f = aVar.z;
                this.g = aVar.A;
            }
        }
    }
}
