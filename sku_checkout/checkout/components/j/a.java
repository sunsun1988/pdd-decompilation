package com.xunmeng.pinduoduo.sku_checkout.checkout.components.j;

import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public boolean f21334a;
    public boolean b;
    public String c;
    public String d;
    public com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b e;
    public com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b f;
    private List<DisplayItem> u;
    private List<DisplayItem> v;
    private List<DisplayItem> w;
    private List<DisplayItem> x;
    private List<DisplayItem> y;
    private List<DisplayItem> z;

    public boolean m() {
        List<DisplayItem> list = this.u;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean n() {
        List<DisplayItem> list = this.v;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public void h(List<DisplayItem> list) {
        this.u = list;
    }

    public void j(List<DisplayItem> list) {
        this.v = list;
    }

    public void l(List<DisplayItem> list) {
        this.w = list;
    }

    public void p(List<DisplayItem> list) {
        this.x = list;
    }

    public void r(List<DisplayItem> list) {
        this.y = list;
    }

    public void t(List<DisplayItem> list) {
        this.z = list;
    }

    public List<DisplayItem> g() {
        return this.u;
    }

    public List<DisplayItem> i() {
        return this.v;
    }

    public List<DisplayItem> k() {
        return this.w;
    }

    public List<DisplayItem> o() {
        return this.x;
    }

    public List<DisplayItem> q() {
        return this.y;
    }

    public List<DisplayItem> s() {
        return this.z;
    }
}
