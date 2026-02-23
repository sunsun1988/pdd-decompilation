package com.xunmeng.pinduoduo.goods.l;

import android.support.v4.view.u;
import android.view.View;
import android.view.WindowManager;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private View f16013a;
    private q b;

    @Override // java.lang.Runnable
    public void run() {
        WindowManager windowManager;
        if (this.f16013a == null || (windowManager = (WindowManager) NewBaseApplication.c().getSystemService("window")) == null || !u.ai(this.f16013a)) {
            return;
        }
        try {
            windowManager.removeViewImmediate(this.f16013a);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.DismissFloatTask#run", e);
        }
        q qVar = this.b;
        if (qVar != null) {
            qVar.g();
        }
    }

    public a(View view, q qVar) {
        this.f16013a = view;
        this.b = qVar;
    }
}
