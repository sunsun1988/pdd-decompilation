package com.xunmeng.pinduoduo.apm.common.protocol;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h {
    @SerializedName("id")

    /* renamed from: a  reason: collision with root package name */
    public String f6551a;
    @SerializedName("eventType")
    public String b;
    @SerializedName("otherData")
    public Map<String, String> c;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        h f6552a = new h();

        public static a b() {
            return new a();
        }

        public a c(String str) {
            this.f6552a.f6551a = str;
            return this;
        }

        public a d(String str) {
            this.f6552a.b = str;
            return this;
        }

        public a e(Map<String, String> map) {
            this.f6552a.c = map;
            return this;
        }

        private a() {
        }

        public h f() {
            return this.f6552a;
        }
    }
}
