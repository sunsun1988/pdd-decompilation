package com.xunmeng.pinduoduo.widget;

import android.app.Activity;
import com.xunmeng.pinduoduo.app_base_ui.widget.CommonPtrHeader;
import in.srain.cube.views.ptr.PtrFrameLayout;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k {
    private PtrFrameLayout f;
    private CommonPtrHeader g;
    private boolean h = true;
    private int i = 1000;

    public void a(Activity activity, PtrFrameLayout ptrFrameLayout, in.srain.cube.views.ptr.b bVar) {
        this.f = ptrFrameLayout;
        this.g = new CommonPtrHeader(activity);
        b(this.i);
        c(this.g);
        d(this.h);
        e(bVar);
    }

    public void b(int i) {
        PtrFrameLayout ptrFrameLayout = this.f;
        if (ptrFrameLayout != null) {
            ptrFrameLayout.setDurationToCloseHeader(i);
        }
    }

    public void c(CommonPtrHeader commonPtrHeader) {
        PtrFrameLayout ptrFrameLayout = this.f;
        if (ptrFrameLayout != null) {
            ptrFrameLayout.setHeaderView(commonPtrHeader);
            this.f.o(commonPtrHeader);
        }
    }

    public void d(boolean z) {
        PtrFrameLayout ptrFrameLayout = this.f;
        if (ptrFrameLayout != null) {
            ptrFrameLayout.setEnabledNextPtrAtOnce(z);
        }
    }

    public void e(in.srain.cube.views.ptr.b bVar) {
        PtrFrameLayout ptrFrameLayout = this.f;
        if (ptrFrameLayout != null) {
            ptrFrameLayout.setPtrHandler(bVar);
        }
    }
}
