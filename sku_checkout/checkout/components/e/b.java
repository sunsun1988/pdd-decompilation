package com.xunmeng.pinduoduo.sku_checkout.checkout.components.e;

import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private List<DisplayItem> C;
    private List<DisplayItem> D;
    private List<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b> E;

    /* renamed from: a  reason: collision with root package name */
    public boolean f21288a;
    public boolean b;
    public boolean c;
    public com.xunmeng.pinduoduo.sku_checkout.entity.a d = new com.xunmeng.pinduoduo.sku_checkout.entity.a();
    public com.xunmeng.pinduoduo.sku_checkout.entity.b e = new com.xunmeng.pinduoduo.sku_checkout.entity.b();
    public JsonElement f;
    @Deprecated
    public com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b g;
    public JsonElement h;
    public boolean i;

    public void j(boolean z) {
        this.d.c = z;
    }

    public boolean k() {
        return this.d.c;
    }

    public JsonElement l() {
        return this.d.e;
    }

    public void m(JsonElement jsonElement) {
        this.d.e = jsonElement;
    }

    public void s(String str) {
        this.d.f21622a = str;
    }

    public String t() {
        return this.d.f21622a;
    }

    public void u(String str) {
        this.d.f = str;
    }

    public boolean v() {
        return this.d.b;
    }

    public void w(boolean z) {
        this.d.h(z);
    }

    public void x(boolean z) {
        this.d.g = z;
    }

    public void y(boolean z) {
        this.d.d = z;
    }

    public void A(List<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b> list) {
        this.E = list;
    }

    public void o(List<DisplayItem> list) {
        this.C = list;
    }

    public void q(List<DisplayItem> list) {
        this.D = list;
    }

    public void r(boolean z) {
    }

    public JsonElement B() {
        return null;
    }

    public List<DisplayItem> n() {
        return this.C;
    }

    public List<DisplayItem> p() {
        return this.D;
    }

    public List<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b> z() {
        return this.E;
    }
}
