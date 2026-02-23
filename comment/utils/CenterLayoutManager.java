package com.xunmeng.pinduoduo.comment.utils;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.aa;
import android.util.AttributeSet;
import android.util.DisplayMetrics;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CenterLayoutManager extends LinearLayoutManager {
    private boolean b;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a extends aa {
        @Override // android.support.v7.widget.aa
        public int p(int i, int i2, int i3, int i4, int i5) {
            return (i3 + ((i4 - i3) / 2)) - (i + ((i2 - i) / 2));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.support.v7.widget.aa
        public float j(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        a(Context context) {
            super(context);
        }
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        RecyclerView.n aaVar;
        if (this.b) {
            aaVar = new a(recyclerView.getContext());
        } else {
            aaVar = new aa(recyclerView.getContext());
        }
        if (i != -1) {
            aaVar.u(i);
            startSmoothScroll(aaVar);
        }
    }

    public CenterLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
        this.b = false;
    }

    public CenterLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.b = false;
    }

    public void a(boolean z) {
        this.b = z;
    }
}
