package com.xunmeng.pinduoduo.comment.view;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.comment.h.e;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VisibilityConstraintLayout extends ConstraintLayout {
    private e n;

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        e eVar;
        super.onVisibilityChanged(view, i);
        if (view == this && (eVar = this.n) != null) {
            eVar.a(i);
        }
    }

    public void setOnViewVisibilityChangeListener(e eVar) {
        this.n = eVar;
    }

    public VisibilityConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VisibilityConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
