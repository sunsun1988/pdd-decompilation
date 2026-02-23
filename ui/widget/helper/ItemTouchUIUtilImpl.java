package com.xunmeng.pinduoduo.ui.widget.helper;

import android.graphics.Canvas;
import android.support.v4.view.u;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.a.b;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ItemTouchUIUtilImpl {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    static class Lollipop extends Honeycomb {
        @Override // com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchUIUtilImpl.Honeycomb, android.support.v7.widget.a.b
        public void onDraw(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
            if (z && view.getTag(R.id.pdd_res_0x7f09009b) == null) {
                Float valueOf = Float.valueOf(u.I(view));
                u.H(view, findMaxElevation(recyclerView, view) + 1.0f);
                view.setTag(R.id.pdd_res_0x7f09009b, valueOf);
            }
            super.onDraw(canvas, recyclerView, view, f, f2, i, z);
        }

        private float findMaxElevation(RecyclerView recyclerView, View view) {
            int childCount = recyclerView.getChildCount();
            float f = 0.0f;
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (childAt != view) {
                    float I = u.I(childAt);
                    if (I > f) {
                        f = I;
                    }
                }
            }
            return f;
        }

        @Override // com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchUIUtilImpl.Honeycomb, android.support.v7.widget.a.b
        public void clearView(View view) {
            Object tag = view.getTag(R.id.pdd_res_0x7f09009b);
            if (tag != null && (tag instanceof Float)) {
                u.H(view, p.d((Float) tag));
            }
            view.setTag(R.id.pdd_res_0x7f09009b, null);
            super.clearView(view);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    static class Gingerbread implements b {
        @Override // android.support.v7.widget.a.b
        public void clearView(View view) {
            l.T(view, 0);
        }

        @Override // android.support.v7.widget.a.b
        public void onDraw(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
            if (i != 2) {
                draw(canvas, recyclerView, view, f, f2);
            }
        }

        @Override // android.support.v7.widget.a.b
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
            if (i == 2) {
                draw(canvas, recyclerView, view, f, f2);
            }
        }

        @Override // android.support.v7.widget.a.b
        public void onSelected(View view) {
            l.T(view, 4);
        }

        private void draw(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2) {
            canvas.save();
            canvas.translate(f, f2);
            recyclerView.drawChild(canvas, view, 0L);
            canvas.restore();
        }

        Gingerbread() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    static class Honeycomb implements b {
        @Override // android.support.v7.widget.a.b
        public void clearView(View view) {
            u.F(view, 0.0f);
            u.G(view, 0.0f);
        }

        @Override // android.support.v7.widget.a.b
        public void onDraw(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
            u.F(view, f);
            u.G(view, f2);
        }

        @Override // android.support.v7.widget.a.b
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
        }

        @Override // android.support.v7.widget.a.b
        public void onSelected(View view) {
        }
    }

    ItemTouchUIUtilImpl() {
    }
}
