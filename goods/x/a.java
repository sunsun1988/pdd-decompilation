package com.xunmeng.pinduoduo.goods.x;

import android.support.v7.widget.StaggeredGridLayoutManager;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.b.h;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<StaggeredGridLayoutManager> f16305a;
    private WeakReference<h> b;
    private String c;

    @Override // java.lang.Runnable
    public void run() {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f16305a.get();
        h hVar = this.b.get();
        if (staggeredGridLayoutManager != null && hVar != null) {
            hVar.x(staggeredGridLayoutManager, this.c);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073EW", "0");
        }
    }

    public a(StaggeredGridLayoutManager staggeredGridLayoutManager, h hVar, String str) {
        this.f16305a = new WeakReference<>(staggeredGridLayoutManager);
        this.b = new WeakReference<>(hVar);
        this.c = str;
    }
}
