package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ak {
    private static int h = 2;
    private static int i = 1;
    @SerializedName("mall_logo")

    /* renamed from: a  reason: collision with root package name */
    public String f17566a;
    @SerializedName("mall_name_text")
    public List<w> b;
    @SerializedName("click_raw_text")
    public List<w> c;
    @SerializedName("click_pay_text")
    public List<w> d;

    public w e(List<w> list) {
        if (list == null) {
            return w.g();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            w wVar = (w) V.next();
            if (wVar != null) {
                return wVar;
            }
        }
        return w.g();
    }

    public w f() {
        List<w> list = this.d;
        if (list == null) {
            return w.f();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            w wVar = (w) V.next();
            if (wVar != null && wVar.f17618a == h) {
                return wVar;
            }
        }
        return w.f();
    }

    public w g() {
        List<w> list = this.d;
        if (list == null) {
            return w.g();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            w wVar = (w) V.next();
            if (wVar != null && wVar.f17618a == i) {
                return wVar;
            }
        }
        return w.g();
    }
}
