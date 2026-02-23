package com.xunmeng.pinduoduo.chat.biz.multiMedia;

import android.support.v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class be extends android.support.v7.widget.ae {
    public RecyclerView k;
    public a l;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a(int i);
    }

    @Override // android.support.v7.widget.ae, android.support.v7.widget.am
    protected android.support.v7.widget.aa d(RecyclerView.LayoutManager layoutManager) {
        if (!(layoutManager instanceof RecyclerView.n.b)) {
            return null;
        }
        return new android.support.v7.widget.aa(this.k.getContext()) { // from class: com.xunmeng.pinduoduo.chat.biz.multiMedia.be.1
            @Override // android.support.v7.widget.aa, android.support.v7.widget.RecyclerView.n
            protected void f() {
                if (be.this.l != null) {
                    be.this.l.a(A());
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.support.v7.widget.aa, android.support.v7.widget.RecyclerView.n
            public void g(View view, RecyclerView.State state, RecyclerView.n.a aVar) {
                int[] a2;
                RecyclerView.LayoutManager layoutManager2 = be.this.k.getLayoutManager();
                if (layoutManager2 != null && (a2 = be.this.a(layoutManager2, view)) != null) {
                    int i = a2[0];
                    int i2 = a2[1];
                    int k = k(Math.max(Math.abs(i), Math.abs(i2)));
                    if (k > 0) {
                        aVar.d(i, i2, k, this.b);
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.support.v7.widget.aa
            public float j(DisplayMetrics displayMetrics) {
                return 100.0f / displayMetrics.densityDpi;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.support.v7.widget.aa
            public int l(int i) {
                return Math.min(100, super.l(i));
            }
        };
    }

    @Override // android.support.v7.widget.am
    public void g(RecyclerView recyclerView) throws IllegalStateException {
        this.k = recyclerView;
        super.g(recyclerView);
    }
}
