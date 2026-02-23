package com.xunmeng.pinduoduo.goods.sku;

import android.util.SparseArray;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static a e;
    private SparseArray<WeakReference<ISkuDataProvider>> f;

    public static a a() {
        if (e == null) {
            e = new a();
        }
        return e;
    }

    public ISkuDataProvider b(int i) {
        WeakReference<ISkuDataProvider> weakReference;
        SparseArray<WeakReference<ISkuDataProvider>> sparseArray = this.f;
        if (sparseArray == null || (weakReference = sparseArray.get(i)) == null) {
            return null;
        }
        return weakReference.get();
    }

    public void c(int i, ISkuDataProvider iSkuDataProvider) {
        if (iSkuDataProvider == null) {
            SparseArray<WeakReference<ISkuDataProvider>> sparseArray = this.f;
            if (sparseArray != null) {
                sparseArray.remove(i);
                return;
            }
            return;
        }
        if (this.f == null) {
            this.f = new SparseArray<>();
        }
        this.f.put(i, new WeakReference<>(iSkuDataProvider));
    }

    public void d(int i) {
        SparseArray<WeakReference<ISkuDataProvider>> sparseArray = this.f;
        if (sparseArray != null) {
            sparseArray.remove(i);
        }
    }

    private a() {
    }
}
