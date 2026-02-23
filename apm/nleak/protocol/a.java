package com.xunmeng.pinduoduo.apm.nleak.protocol;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.apm.common.protocol.ExtraInfo;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    @SerializedName("leakResult")

    /* renamed from: a  reason: collision with root package name */
    public String[] f6695a;
    @SerializedName("nativeHeap")
    public List<FrameLeakRecord> b;
    @SerializedName("extraInfo")
    public ExtraInfo c;
    @SerializedName("otherData")
    public Map<String, String> d;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apm.nleak.protocol.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0371a {

        /* renamed from: a  reason: collision with root package name */
        a f6696a = new a();

        public static C0371a b() {
            return new C0371a();
        }

        public C0371a c(String[] strArr) {
            this.f6696a.f6695a = strArr;
            return this;
        }

        public C0371a d(List<FrameLeakRecord> list) {
            this.f6696a.b = list;
            return this;
        }

        public C0371a e(ExtraInfo extraInfo) {
            this.f6696a.c = extraInfo;
            return this;
        }

        public C0371a f(Map<String, String> map) {
            this.f6696a.d = map;
            return this;
        }

        private C0371a() {
        }

        public a g() {
            return this.f6696a;
        }
    }
}
