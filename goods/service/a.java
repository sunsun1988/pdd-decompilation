package com.xunmeng.pinduoduo.goods.service;

import android.util.SparseArray;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.goods.model.aa;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static a h;
    private SparseArray<WeakReference<aa>> i;
    private SparseArray<List<InterfaceC0672a>> j;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.goods.service.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0672a {
        void b(aa aaVar);
    }

    public static a a() {
        if (h == null) {
            h = new a();
        }
        return h;
    }

    private SparseArray<WeakReference<aa>> k() {
        if (this.i == null) {
            this.i = new SparseArray<>();
        }
        return this.i;
    }

    private SparseArray<List<InterfaceC0672a>> l() {
        if (this.j == null) {
            this.j = new SparseArray<>();
        }
        return this.j;
    }

    public aa b(int i) {
        WeakReference<aa> weakReference;
        SparseArray<WeakReference<aa>> sparseArray = this.i;
        if (sparseArray == null || (weakReference = sparseArray.get(i)) == null) {
            return null;
        }
        return weakReference.get();
    }

    public void e(int i) {
        SparseArray<List<InterfaceC0672a>> sparseArray = this.j;
        if (sparseArray != null) {
            sparseArray.delete(i);
        }
    }

    public void f(int i, InterfaceC0672a interfaceC0672a) {
        if (interfaceC0672a == null) {
            return;
        }
        aa b = b(i);
        if (b != null && b.r()) {
            Logger.logI("GoodsDetail.GoodsModelManager", "postNextRefresh, modelId=" + i, "0");
            SparseArray<List<InterfaceC0672a>> l = l();
            List<InterfaceC0672a> list = l.get(i);
            if (list == null) {
                list = new ArrayList<>();
                l.put(i, list);
            }
            list.add(interfaceC0672a);
            return;
        }
        Logger.logI("GoodsDetail.GoodsModelManager", "postNextRefresh, detail page destroyed with modelId=" + i, "0");
    }

    public void g(aa aaVar) {
        if (this.j != null) {
            int q = aaVar.q();
            Logger.logI("GoodsDetail.GoodsModelManager", "onRefreshSuccess, modelId=" + q, "0");
            List<InterfaceC0672a> list = this.j.get(q);
            if (list != null && !list.isEmpty()) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    InterfaceC0672a interfaceC0672a = (InterfaceC0672a) V.next();
                    if (interfaceC0672a != null) {
                        interfaceC0672a.b(aaVar);
                    }
                }
            }
            this.j.delete(q);
        }
    }

    public void c(int i, aa aaVar) {
        k().put(i, new WeakReference<>(aaVar));
    }

    public void d() {
        SparseArray<WeakReference<aa>> k = k();
        int size = k.size();
        LinkedList linkedList = null;
        for (int i = 0; i < size; i++) {
            WeakReference<aa> valueAt = k.valueAt(i);
            if (valueAt != null && valueAt.get() == null) {
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                linkedList.add(Integer.valueOf(i));
            }
        }
        if (linkedList != null) {
            Iterator V = l.V(linkedList);
            while (V.hasNext()) {
                k.removeAt(p.b((Integer) V.next()));
            }
        }
    }

    private a() {
    }
}
