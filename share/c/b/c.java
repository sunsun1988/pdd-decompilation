package com.xunmeng.pinduoduo.share.c.b;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.share.b.a;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    @SerializedName("origin")

    /* renamed from: a  reason: collision with root package name */
    public String f20734a;
    @SerializedName("page_sn")
    public String b;
    @SerializedName("page_info")
    public a.b c;
    @SerializedName("share_type")
    public int d;
    @SerializedName("share_method")
    public String e;
    @SerializedName("share_form")
    public String f;
    @SerializedName("share_params")
    public com.xunmeng.pinduoduo.share.c.b.b g;
    @SerializedName("extra")
    public Map<String, String> h;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a<T> {
        private final T i = this;

        /* renamed from: a  reason: collision with root package name */
        protected c f20735a = new c();

        public T b(String str) {
            this.f20735a.f20734a = str;
            return this.i;
        }

        public T c(String str) {
            this.f20735a.b = str;
            return this.i;
        }

        public T d(a.b bVar) {
            this.f20735a.c = bVar;
            return this.i;
        }

        protected T e(int i) {
            this.f20735a.d = i;
            return this.i;
        }

        protected T f(String str) {
            this.f20735a.e = str;
            return this.i;
        }

        protected T g(com.xunmeng.pinduoduo.share.b.a aVar, boolean z) {
            this.f20735a.g = new com.xunmeng.pinduoduo.share.c.b.b(aVar, z);
            this.f20735a.h = aVar.D;
            return this.i;
        }

        public c h() {
            return this.f20735a;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b extends a<b> {
        public b k(com.xunmeng.pinduoduo.share.b.a aVar) {
            super.g(aVar, true);
            if (this.f20735a.h != null) {
                this.f20735a.h.remove("cipher_content");
                this.f20735a.h.remove("cipher_window");
            }
            if (!TextUtils.isEmpty(aVar.f)) {
                if (this.f20735a.h == null) {
                    this.f20735a.h = new HashMap();
                }
                l.I(this.f20735a.h, "scene_id", aVar.f);
            }
            return this;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.xunmeng.pinduoduo.share.c.b.c$b, java.lang.Object] */
        @Override // com.xunmeng.pinduoduo.share.c.b.c.a
        public /* bridge */ /* synthetic */ b b(String str) {
            return super.b(str);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.xunmeng.pinduoduo.share.c.b.c$b, java.lang.Object] */
        @Override // com.xunmeng.pinduoduo.share.c.b.c.a
        public /* bridge */ /* synthetic */ b c(String str) {
            return super.c(str);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.xunmeng.pinduoduo.share.c.b.c$b, java.lang.Object] */
        @Override // com.xunmeng.pinduoduo.share.c.b.c.a
        public /* bridge */ /* synthetic */ b d(a.b bVar) {
            return super.d(bVar);
        }

        @Override // com.xunmeng.pinduoduo.share.c.b.c.a
        public /* bridge */ /* synthetic */ c h() {
            return super.h();
        }

        @Override // com.xunmeng.pinduoduo.share.c.b.c.a
        /* renamed from: i */
        public b e(int i) {
            return (b) super.e(i);
        }

        @Override // com.xunmeng.pinduoduo.share.c.b.c.a
        /* renamed from: j */
        public b f(String str) {
            return (b) super.f(str);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.share.c.b.c$c  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0852c extends a<C0852c> {
        public C0852c i(com.xunmeng.pinduoduo.share.b.a aVar) {
            return (C0852c) super.g(aVar, false);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.xunmeng.pinduoduo.share.c.b.c$c, java.lang.Object] */
        @Override // com.xunmeng.pinduoduo.share.c.b.c.a
        public /* bridge */ /* synthetic */ C0852c b(String str) {
            return super.b(str);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.xunmeng.pinduoduo.share.c.b.c$c, java.lang.Object] */
        @Override // com.xunmeng.pinduoduo.share.c.b.c.a
        public /* bridge */ /* synthetic */ C0852c c(String str) {
            return super.c(str);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.xunmeng.pinduoduo.share.c.b.c$c, java.lang.Object] */
        @Override // com.xunmeng.pinduoduo.share.c.b.c.a
        public /* bridge */ /* synthetic */ C0852c d(a.b bVar) {
            return super.d(bVar);
        }

        @Override // com.xunmeng.pinduoduo.share.c.b.c.a
        public /* bridge */ /* synthetic */ c h() {
            return super.h();
        }
    }

    public String i() {
        return JSONFormatUtils.toJson(this);
    }
}
