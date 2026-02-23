package com.xunmeng.pinduoduo.lego.v8.view;

import android.content.Context;
import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LegoTextView2 extends TextView {

    /* renamed from: a  reason: collision with root package name */
    private d f16959a;

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        d dVar = this.f16959a;
        if (dVar != null) {
            return dVar.a(0, i);
        }
        return super.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        d dVar = this.f16959a;
        if (dVar != null) {
            return dVar.a(1, i);
        }
        return super.canScrollVertically(i);
    }

    public LegoTextView2(Context context) {
        super(context);
    }

    public void setCanScrollDelegate(d dVar) {
        this.f16959a = dVar;
    }
}
