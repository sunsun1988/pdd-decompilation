package com.xunmeng.pinduoduo.app_bubble;

import android.content.Context;
import android.widget.ViewSwitcher;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class w {
    private o e;
    private ai f;

    public void a(long j) {
        o oVar = this.e;
        if (oVar != null) {
            oVar.n(j);
        }
    }

    public void b(String str, String str2) {
        ai aiVar = this.f;
        if (aiVar != null) {
            aiVar.c(str, str2);
        }
    }

    public void c(String str, String str2) {
        ai aiVar = this.f;
        if (aiVar != null) {
            aiVar.e(str, str2);
        }
    }

    public void d(boolean z) {
        ai aiVar = this.f;
        if (aiVar != null) {
            aiVar.S(z, null);
        }
    }

    public w(com.xunmeng.pinduoduo.base.lifecycle.b bVar, Context context, ViewSwitcher viewSwitcher) {
        if (b.b()) {
            viewSwitcher.removeAllViews();
        }
        ai aiVar = new ai(context);
        this.f = aiVar;
        this.e = f.a(bVar, context, viewSwitcher, aiVar);
    }
}
