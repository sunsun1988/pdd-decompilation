package com.xunmeng.pinduoduo.apm.bitmap;

import android.os.Build;
import com.xunmeng.pinduoduo.shook.ShadowHook;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static volatile b e;
    private com.xunmeng.pinduoduo.apm.bitmap.a.a f;
    private a g;

    public static b a() {
        if (e == null) {
            synchronized (b.class) {
                if (e == null) {
                    e = new b();
                }
            }
        }
        return e;
    }

    public void d() {
        if (Build.VERSION.SDK_INT < 26 && Build.VERSION.SDK_INT > 21) {
            com.xunmeng.pinduoduo.apm.bitmap.a.a aVar = this.f;
            if (aVar == null) {
                com.xunmeng.pinduoduo.apm.common.b.a("Papm.BitmapPlugin", "bitmap plugin callback not init! return!");
                return;
            }
            a b = aVar.b();
            this.g = b;
            if (b == null) {
                this.g = new a();
            }
            if (this.g.b && this.f.a()) {
                if (!this.f.c()) {
                    com.xunmeng.pinduoduo.apm.common.b.a("Papm.BitmapPlugin", "so load failed! return!");
                    return;
                }
                ShadowHook.e(new ShadowHook.b().b(ShadowHook.Mode.UNIQUE).c());
                NativeBitmapOpt.b().c();
                com.xunmeng.pinduoduo.apm.common.b.a("Papm.BitmapPlugin", "BitmapPlugin start!");
                return;
            }
            com.xunmeng.pinduoduo.apm.common.b.a("Papm.BitmapPlugin", "not enable! return!");
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.a("Papm.BitmapPlugin", "bitmap plugin not support!");
    }

    private b() {
    }

    public a c() {
        return this.g;
    }

    public void b(com.xunmeng.pinduoduo.apm.bitmap.a.a aVar) {
        this.f = aVar;
    }
}
