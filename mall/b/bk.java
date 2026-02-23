package com.xunmeng.pinduoduo.mall.b;

import android.util.SparseArray;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bk {
    private View[] g = new View[0];
    private int[] h = new int[0];
    private SparseArray<View>[] i;
    private int j;
    private SparseArray<View> k;

    public void a(int i) {
        if (i >= 1) {
            SparseArray<View>[] sparseArrayArr = new SparseArray[i];
            for (int i2 = 0; i2 < i; i2++) {
                sparseArrayArr[i2] = new SparseArray<>();
            }
            this.j = i;
            this.k = sparseArrayArr[0];
            this.i = sparseArrayArr;
            return;
        }
        throw new IllegalArgumentException("Can't have a viewTypeCount < 1");
    }

    private void l() {
        int length = this.g.length;
        int i = this.j;
        SparseArray<View>[] sparseArrayArr = this.i;
        for (int i2 = 0; i2 < i; i2++) {
            SparseArray<View> sparseArray = sparseArrayArr[i2];
            int size = sparseArray.size();
            int i3 = size - length;
            int i4 = size - 1;
            int i5 = 0;
            while (i5 < i3) {
                sparseArray.remove(sparseArray.keyAt(i4));
                i5++;
                i4--;
            }
        }
    }

    protected boolean b(int i) {
        if (i >= 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View c(int i, int i2) {
        if (this.j == 1) {
            return f(this.k, i);
        }
        if (i2 >= 0) {
            SparseArray<View>[] sparseArrayArr = this.i;
            if (i2 < sparseArrayArr.length) {
                return f(sparseArrayArr[i2], i);
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(View view, int i, int i2) {
        if (this.j == 1) {
            this.k.put(i, view);
        } else {
            this.i[i2].put(i, view);
        }
        view.setAccessibilityDelegate(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        boolean z;
        View[] viewArr = this.g;
        int[] iArr = this.h;
        if (this.j > 1) {
            z = true;
        } else {
            z = false;
        }
        SparseArray<View> sparseArray = this.k;
        for (int length = viewArr.length - 1; length >= 0; length--) {
            View view = viewArr[length];
            if (view != null) {
                int i = iArr[length];
                viewArr[length] = null;
                iArr[length] = -1;
                if (b(i)) {
                    if (z) {
                        sparseArray = this.i[i];
                    }
                    sparseArray.put(length, view);
                    view.setAccessibilityDelegate(null);
                }
            }
        }
        l();
    }

    static View f(SparseArray<View> sparseArray, int i) {
        int size = sparseArray.size();
        if (size > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                int keyAt = sparseArray.keyAt(i2);
                View view = sparseArray.get(keyAt);
                if (keyAt == i) {
                    sparseArray.remove(keyAt);
                    return view;
                }
            }
            int i3 = size - 1;
            View valueAt = sparseArray.valueAt(i3);
            sparseArray.remove(sparseArray.keyAt(i3));
            return valueAt;
        }
        return null;
    }
}
