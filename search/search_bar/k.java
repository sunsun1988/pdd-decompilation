package com.xunmeng.pinduoduo.search.search_bar;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k {
    private Map<Integer, l> k = new LinkedHashMap();

    public String e(boolean z) {
        return f(z, null);
    }

    public void a(int i, l lVar) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.k, Integer.valueOf(i), lVar);
    }

    public l b(int i) {
        l remove = this.k.remove(Integer.valueOf(i));
        for (Map.Entry<Integer, l> entry : this.k.entrySet()) {
            if (l.g(entry.getValue().c())) {
                entry.getValue().d(1);
            }
        }
        return remove;
    }

    public boolean c(int i) {
        return this.k.containsKey(Integer.valueOf(i));
    }

    public boolean d(l lVar) {
        return this.k.containsValue(lVar);
    }

    public String f(boolean z, String str) {
        if (this.k.isEmpty()) {
            return com.pushsdk.a.d;
        }
        boolean z2 = !TextUtils.isEmpty(str);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Integer, l> entry : this.k.entrySet()) {
            l value = entry.getValue();
            if (z || !l.g(value.c())) {
                CharSequence a2 = value.a();
                if (!TextUtils.isEmpty(a2)) {
                    if (z2 && sb.length() > 0) {
                        sb.append(str);
                    }
                    sb.append(a2);
                }
            }
        }
        if (z) {
            this.k.clear();
        }
        return sb.toString();
    }

    public void g() {
        this.k.clear();
    }

    public boolean h() {
        return this.k.isEmpty();
    }

    public void j() {
        for (l lVar : this.k.values()) {
            if (l.g(lVar.c())) {
                lVar.d(2);
            }
        }
    }

    public int i(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar) {
        int i = -1;
        if (!dVar.isSelected()) {
            Iterator<Map.Entry<Integer, l>> it = this.k.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Integer, l> next = it.next();
                if (TextUtils.equals(dVar.getDisplayText(), next.getValue().a()) && l.g(next.getValue().c())) {
                    i = p.b(next.getKey());
                    break;
                }
            }
            if (i > 0) {
                this.k.remove(Integer.valueOf(i));
            }
        }
        return i;
    }
}
