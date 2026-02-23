package com.xunmeng.pinduoduo.apm.nleak.protocol;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {
    @SerializedName("eventType")

    /* renamed from: a  reason: collision with root package name */
    public String f6703a;
    @SerializedName("msg")
    public String b;
    @SerializedName("traceId")
    public String c;
    @SerializedName("payload")
    public String d;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        g f6704a = new g();

        public static a b() {
            return new a();
        }

        public a c(String str) {
            this.f6704a.f6703a = str;
            return this;
        }

        public a d(String str) {
            this.f6704a.b = str;
            return this;
        }

        public a e(String str) {
            this.f6704a.c = str;
            return this;
        }

        public a f(String str) {
            this.f6704a.d = str;
            return this;
        }

        private a() {
        }

        public g g() {
            return this.f6704a;
        }
    }
}
