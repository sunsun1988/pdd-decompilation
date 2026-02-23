package com.xunmeng.pinduoduo.search.common_mall.ui_tag;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.search.search_mall.j;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    private SparseArray<d> e = new SparseArray<>();
    private final h f;

    private d g(int i) {
        d dVar = this.e.get(i);
        if (dVar == null) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (!NewAppConfig.debuggable()) {
                            dVar = new c();
                        } else {
                            throw new RuntimeException("The mall tag type doesn't register the corresponding ITagViewBuilder.");
                        }
                    } else {
                        dVar = new f(this.f);
                    }
                } else {
                    dVar = new j(this.f);
                }
            } else {
                dVar = new b(this.f);
            }
            this.e.put(i, dVar);
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View a(Context context, LinearLayout linearLayout, g gVar, int i, int i2, boolean z, int i3) {
        if (gVar == null) {
            return null;
        }
        d g = g(gVar.e());
        if (g instanceof j) {
            ((j) g).j(z);
        }
        return g.h(context, linearLayout, gVar, i, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View b(Context context, LinearLayout linearLayout, j.a aVar, com.xunmeng.pinduoduo.search.search_mall.d dVar, int i, int i2, int i3, int i4) {
        if (dVar == null) {
            return null;
        }
        return new j(this.f).k(context, linearLayout, aVar, dVar, i, i2, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(h hVar) {
        this.f = hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(View view, int i, int i2, int i3) {
        g(i).f(view, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public double d(int i) {
        return g(i).g();
    }
}
