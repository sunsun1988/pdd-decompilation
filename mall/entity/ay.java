package com.xunmeng.pinduoduo.mall.entity;

import android.app.Activity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ay {

    /* renamed from: a  reason: collision with root package name */
    public Activity f17582a;
    public com.xunmeng.pinduoduo.mall.a.f b;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        private Activity d;
        private com.xunmeng.pinduoduo.mall.a.f e;

        public ay c() {
            ay ayVar = new ay();
            ayVar.f17582a = this.d;
            ayVar.b = this.e;
            return ayVar;
        }

        public a a(Activity activity) {
            this.d = activity;
            return this;
        }

        public a b(com.xunmeng.pinduoduo.mall.a.f fVar) {
            this.e = fVar;
            return this;
        }
    }

    private ay() {
    }

    public Activity c() {
        return this.f17582a;
    }

    public com.xunmeng.pinduoduo.mall.a.f d() {
        return this.b;
    }
}
