package com.xunmeng.pinduoduo.lego.v8.list;

import android.util.Pair;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import com.alibaba.android.vlayout.b;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m extends com.alibaba.android.vlayout.b {
    public List<k> s(List<Integer> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    LinkedList linkedList = new LinkedList();
                    int i = 0;
                    b.a aVar = null;
                    int i2 = 0;
                    for (Integer num : list) {
                        int intValue = num.intValue();
                        if (intValue >= i + i2) {
                            Pair<b.C0084b, b.a> m = m(intValue);
                            aVar = (b.a) m.second;
                            i = ((b.C0084b) m.first).g;
                            i2 = aVar.getItemCount();
                        }
                        int i3 = intValue - i;
                        if (aVar instanceof j) {
                            linkedList.add(((j) aVar).l(i3));
                        }
                    }
                    return linkedList;
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return null;
    }

    public List<String> u() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < k(); i++) {
            b.a o = o(i);
            if (o instanceof j) {
                for (int i2 = 0; i2 < o.getItemCount(); i2++) {
                    arrayList.add(((j) o).l(i2).f());
                }
            }
        }
        return arrayList;
    }

    public k t(int i) {
        Pair<b.C0084b, b.a> m = m(i);
        if (m == null) {
            return null;
        }
        b.a aVar = (b.a) m.second;
        if (!(aVar instanceof j)) {
            return null;
        }
        return ((j) aVar).l(i - ((b.C0084b) m.first).g);
    }

    public int v(int i) {
        Pair<b.C0084b, b.a> m = m(i);
        if (m != null) {
            b.a aVar = (b.a) m.second;
            for (int i2 = 0; i2 < k(); i2++) {
                if (o(i2) == aVar) {
                    return i2;
                }
            }
            return -1;
        }
        return -1;
    }

    public m(VirtualLayoutManager virtualLayoutManager, boolean z) {
        super(virtualLayoutManager, z);
    }
}
