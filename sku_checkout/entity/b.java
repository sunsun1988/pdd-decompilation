package com.xunmeng.pinduoduo.sku_checkout.entity;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.k;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.platform.PlatformPromotionVo;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.platform.PlatformPromotionsVo;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.k f21626a;
    @Deprecated
    public boolean b;
    @Deprecated
    public boolean c;
    @Deprecated
    public String d;
    @Deprecated
    public JsonElement e;
    public PlatformPromotionsVo f;

    private boolean v(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        if (bVar == null || this.f21626a == null) {
            return false;
        }
        return this.f21626a.c == 36 && !TextUtils.isEmpty((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(f.f21630a).h(g.f21631a).j(null));
    }

    private PlatformPromotionVo w() {
        PlatformPromotionsVo platformPromotionsVo = this.f;
        if (platformPromotionsVo == null) {
            return null;
        }
        return platformPromotionsVo.getPlatformPromotionVo();
    }

    public String g() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.k kVar = this.f21626a;
        if (kVar == null) {
            return null;
        }
        return kVar.f21517a;
    }

    public JsonElement h() {
        return (JsonElement) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f21626a).h(c.f21627a).h(d.f21628a).j(null);
    }

    public void i(JsonElement jsonElement) {
        k.a aVar = (k.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f21626a).h(j.f21634a).j(null);
        if (aVar != null) {
            aVar.f21518a = jsonElement;
        }
    }

    public void j(String str, String str2) {
        JsonElement jsonElement = (JsonElement) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f21626a).h(k.f21635a).h(l.f21636a).j(null);
        com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.an(jsonElement, "promotion_entity", str);
        com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.an(jsonElement, "promotion_token", str2);
    }

    public String l() {
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f21626a).h(m.f21637a).h(n.f21638a).j(null);
    }

    public String m() {
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f21626a).h(o.f21639a).h(p.f21640a).j(null);
    }

    public String n() {
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f21626a).h(q.f21641a).h(e.f21629a).j(null);
    }

    public boolean o() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.k kVar = this.f21626a;
        if (kVar != null && kVar.c == 3) {
            return true;
        }
        return false;
    }

    public boolean p(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.k kVar = this.f21626a;
        if (kVar != null && (kVar.c == 1 || v(bVar))) {
            return true;
        }
        return false;
    }

    public void q(int i) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.k kVar = this.f21626a;
        if (kVar != null) {
            kVar.c = i;
        }
    }

    public void u(JsonElement jsonElement) {
        PlatformPromotionVo platformPromotionVo;
        PlatformPromotionsVo platformPromotionsVo = this.f;
        if (platformPromotionsVo != null && (platformPromotionVo = platformPromotionsVo.getPlatformPromotionVo()) != null) {
            platformPromotionVo.setPromotionStatus(1);
            platformPromotionVo.setPromotionIdentityVo(jsonElement);
        }
    }

    public JsonElement k() {
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.ac()) {
            PlatformPromotionVo w = w();
            if (w == null) {
                return null;
            }
            return w.getPromotionIdentityVo();
        }
        return this.e;
    }

    public boolean r() {
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.ac()) {
            PlatformPromotionVo w = w();
            if (w != null && w.getPromotionStatus() == 3) {
                return true;
            }
            return false;
        }
        return this.b;
    }

    public boolean s() {
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.ac()) {
            PlatformPromotionVo w = w();
            if (w == null || w.getPromotionStatus() != 1) {
                return false;
            }
            return true;
        }
        return this.c;
    }

    public String t() {
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.ac()) {
            return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(w()).h(h.f21632a).h(i.f21633a).j(null);
        }
        return this.d;
    }
}
