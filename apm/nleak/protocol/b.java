package com.xunmeng.pinduoduo.apm.nleak.protocol;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    @SerializedName("msg")

    /* renamed from: a  reason: collision with root package name */
    public String f6697a;
    @SerializedName("msgType")
    public String b;
    @SerializedName("payload")
    public String c;
    @SerializedName("traceId")
    public String d;
    @SerializedName("platform")
    private String e = "Android";

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        b f6698a = new b();

        public static a b() {
            return new a();
        }

        public a c(String str) {
            this.f6698a.f6697a = str;
            return this;
        }

        public a d(String str) {
            this.f6698a.b = str;
            return this;
        }

        public a e(String str) {
            this.f6698a.c = str;
            return this;
        }

        public a f(String str) {
            this.f6698a.d = str;
            return this;
        }

        private a() {
        }

        public b g() {
            return this.f6698a;
        }
    }
}
