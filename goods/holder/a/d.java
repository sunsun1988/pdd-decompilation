package com.xunmeng.pinduoduo.goods.holder.a;

import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.dynamic.a.p;
import com.xunmeng.pinduoduo.goods.dynamic.a.q;
import com.xunmeng.pinduoduo.goods.dynamic.a.r;
import com.xunmeng.pinduoduo.goods.dynamic.a.s;
import com.xunmeng.pinduoduo.goods.dynamic.a.t;
import com.xunmeng.pinduoduo.goods.dynamic.a.u;
import com.xunmeng.pinduoduo.goods.h.a.j;
import com.xunmeng.pinduoduo.goods.h.a.k;
import com.xunmeng.pinduoduo.goods.h.a.l;
import com.xunmeng.pinduoduo.goods.h.a.n;
import com.xunmeng.pinduoduo.goods.h.a.o;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15897a;
    private static SparseArray<b> f;

    public static void e() {
        if (com.android.efix.d.c(new Object[0], null, f15897a, true, 7652).f1422a) {
            return;
        }
        for (int i = 0; i < f.size(); i++) {
            b valueAt = f.valueAt(i);
            if (valueAt != null && (valueAt.m() != null || valueAt.n() != null)) {
                valueAt.k(null);
                valueAt.l(null);
            }
        }
    }

    public RecyclerView.ViewHolder c(int i, ViewGroup viewGroup, LayoutInflater layoutInflater, ProductDetailFragment productDetailFragment, m mVar, Map<Object, RecyclerView.ViewHolder> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), viewGroup, layoutInflater, productDetailFragment, mVar, map}, this, f15897a, false, 7647);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        b bVar = f.get(i);
        if (bVar != null) {
            bVar.k(productDetailFragment);
            bVar.l(mVar);
            return bVar.a(i, viewGroup, layoutInflater, map);
        }
        return null;
    }

    public void d(RecyclerView.ViewHolder viewHolder, int i, ItemFlex itemFlex, ProductDetailFragment productDetailFragment, m mVar) {
        b bVar;
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Integer(i), itemFlex, productDetailFragment, mVar}, this, f15897a, false, 7649).f1422a && (bVar = f.get(viewHolder.getItemViewType())) != null) {
            bVar.d(viewHolder, i, itemFlex, mVar, productDetailFragment);
        }
    }

    static {
        SparseArray<b> sparseArray = new SparseArray<>();
        f = sparseArray;
        sparseArray.put(513, new i());
        f.put(1, new a());
        f.put(16514816, new com.xunmeng.pinduoduo.goods.j.b.b());
        r rVar = new r();
        f.put(16515071, rVar);
        f.put(16515070, rVar);
        f.put(16449792, new com.xunmeng.pinduoduo.goods.s.a.a());
        f.put(16450048, new q());
        f.put(16450064, new p());
        f.put(16450305, new com.xunmeng.pinduoduo.goods.h.a.e());
        f.put(16450306, new l());
        f.put(16450307, new o());
        f.put(16450308, new com.xunmeng.pinduoduo.goods.h.a.i());
        f.put(16450309, new com.xunmeng.pinduoduo.goods.h.a.c());
        f.put(16450311, new com.xunmeng.pinduoduo.goods.h.a.p());
        f.put(16450312, new com.xunmeng.pinduoduo.goods.h.a.a());
        f.put(16450313, new com.xunmeng.pinduoduo.goods.h.a.g());
        f.put(16450314, new com.xunmeng.pinduoduo.goods.h.a.q());
        f.put(16450318, new com.xunmeng.pinduoduo.goods.h.a.d());
        f.put(16450315, new n());
        f.put(16450316, new j());
        f.put(16450321, new com.xunmeng.pinduoduo.goods.h.a.b());
        f.put(16450317, new com.xunmeng.pinduoduo.goods.h.a.h());
        f.put(16450319, new com.xunmeng.pinduoduo.goods.h.a.m());
        f.put(16450320, new k());
        f.put(16450322, new com.xunmeng.pinduoduo.goods.h.a.b());
        f.put(16450560, new com.xunmeng.pinduoduo.goods.dynamic.a.e());
        f.put(16450896, new com.xunmeng.pinduoduo.goods.dynamic.a.h());
        f.put(16451072, new com.xunmeng.pinduoduo.goods.dynamic.a.g());
        f.put(16451328, new u());
        f.put(16451840, new com.xunmeng.pinduoduo.goods.dynamic.a.a());
        f.put(16452096, new c());
        f.put(16452097, new f());
        f.put(16452352, new com.xunmeng.pinduoduo.goods.dynamic.a.d());
        f.put(16452864, new com.xunmeng.pinduoduo.goods.dynamic.a.o());
        f.put(16457728, new com.xunmeng.pinduoduo.goods.j.b.a());
        f.put(16453120, new com.xunmeng.pinduoduo.goods.dynamic.a.j());
        f.put(16453376, new com.xunmeng.pinduoduo.goods.dynamic.a.n());
        com.xunmeng.pinduoduo.goods.dynamic.a.l lVar = new com.xunmeng.pinduoduo.goods.dynamic.a.l();
        f.put(16453632, lVar);
        f.put(16453633, lVar);
        f.put(16453888, new com.xunmeng.pinduoduo.goods.dynamic.a.k());
        f.put(16454144, new e());
        f.put(16454400, new com.xunmeng.pinduoduo.goods.dynamic.a.f());
        f.put(16454657, new com.xunmeng.pinduoduo.goods.dynamic.a.b());
        f.put(16454912, new t());
        f.put(16455168, new com.xunmeng.pinduoduo.goods.dynamic.a.i());
        com.xunmeng.pinduoduo.goods.dynamic.a.c cVar = new com.xunmeng.pinduoduo.goods.dynamic.a.c();
        f.put(16455424, cVar);
        f.put(16455425, cVar);
        f.put(16455426, cVar);
        f.put(16455427, cVar);
        f.put(16455428, cVar);
        f.put(16455429, cVar);
        f.put(16455434, cVar);
        f.put(16455680, new s());
        f.put(300, new h());
        f.put(284, new g());
    }

    public static SparseArray<b> b() {
        return f;
    }
}
