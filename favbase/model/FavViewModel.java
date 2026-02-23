package com.xunmeng.pinduoduo.favbase.model;

import android.arch.lifecycle.ViewModel;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.favbase.entity.DiscountInfo;
import com.xunmeng.pinduoduo.favbase.entity.o;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FavViewModel extends ViewModel {
    private final Map<String, e<f>> i = new HashMap();
    private Map<String, e<DiscountInfo.MallPrice>> j = new HashMap();
    private final Map<String, e<o>> k = new HashMap();

    public e<f> d(String str) {
        e<f> eVar = (e) l.h(this.i, str);
        if (eVar == null) {
            Map<String, e<f>> map = this.i;
            e<f> eVar2 = new e<>();
            l.I(map, str, eVar2);
            return eVar2;
        }
        return eVar;
    }

    public e<DiscountInfo.MallPrice> g(String str) {
        e<DiscountInfo.MallPrice> eVar = (e) l.h(this.j, str);
        if (eVar == null) {
            Map<String, e<DiscountInfo.MallPrice>> map = this.j;
            e<DiscountInfo.MallPrice> eVar2 = new e<>();
            l.I(map, str, eVar2);
            return eVar2;
        }
        return eVar;
    }

    public e<o> h(String str) {
        e<o> eVar = (e) l.h(this.k, str);
        if (eVar == null) {
            Map<String, e<o>> map = this.k;
            e<o> eVar2 = new e<>();
            l.I(map, str, eVar2);
            return eVar2;
        }
        return eVar;
    }

    public void e(String str, f fVar) {
        e<f> d = d(str);
        d.setValue(fVar);
        l.I(this.i, str, d);
    }

    public void f(String str, f fVar) {
        d(str).postValue(fVar);
    }

    public Map<String, e<f>> a() {
        return this.i;
    }

    public Map<String, e<DiscountInfo.MallPrice>> b() {
        return this.j;
    }

    public Map<String, e<o>> c() {
        return this.k;
    }
}
