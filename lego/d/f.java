package com.xunmeng.pinduoduo.lego.d;

import android.content.Context;
import com.xunmeng.pinduoduo.threadpool.PddHandler;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public String f16743a;
    public e b;
    private PddHandler g = com.xunmeng.pinduoduo.lego.a.i();
    private String h;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a implements Runnable {
        private b b;

        a(b bVar) {
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.b.b(f.this.f16743a, this.b);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void f(String str, String str2, int i, int i2);

        void g(String str, int i, int i2, Exception exc);
    }

    public void c(com.xunmeng.pinduoduo.lego.d.a aVar) {
        this.b.i(aVar);
    }

    public void d(String str) {
        this.h = str;
        this.b.j(str);
    }

    public void e(b bVar) {
        if (this.b instanceof h) {
            com.xunmeng.pinduoduo.lego.dependency.a.g().r("LegoLoaderStartLoadSync", new a(new g(this.g, bVar)));
        } else {
            new a(bVar).run();
        }
    }

    public f(Context context, String str, int i) {
        this.f16743a = str;
        this.b = new j(context, null);
    }

    public f(Context context, String str, boolean z, boolean z2) {
        this.f16743a = str;
        h hVar = new h(context);
        if (z2) {
            this.b = hVar;
        } else if (z) {
            this.b = new com.xunmeng.pinduoduo.lego.d.b(context, hVar, this.g);
        } else {
            this.b = new j(context, new com.xunmeng.pinduoduo.lego.d.b(context, hVar, this.g));
        }
    }

    public void f(b bVar) {
        e(bVar);
    }
}
