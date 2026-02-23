package com.xunmeng.pinduoduo.sku_checkout.checkout.components.a;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.checkout_core.data.ConcentratedTransportationVo;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public ConcentratedTransportationVo f21233a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public int h;
    public int i;
    private List<ConcentratedTransportationVo.RichContext> l;

    public void j(ConcentratedTransportationVo concentratedTransportationVo) {
        ConcentratedTransportationVo.ConfirmPageOrderDescribeInfo confirmPageOrderDescribeInfo;
        ConcentratedTransportationVo.RichContext richContext;
        ConcentratedTransportationVo.Feature feature;
        this.f21233a = concentratedTransportationVo;
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.s()) {
            confirmPageOrderDescribeInfo = (ConcentratedTransportationVo.ConfirmPageOrderDescribeInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(concentratedTransportationVo).h(b.f21235a).h(c.f21236a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c<JsonElement, ConcentratedTransportationVo.ConfirmPageOrderDescribeInfo>() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.a.1
                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                /* renamed from: b */
                public ConcentratedTransportationVo.ConfirmPageOrderDescribeInfo apply(JsonElement jsonElement) {
                    if (jsonElement != null && !jsonElement.isJsonNull() && (jsonElement instanceof JsonObject)) {
                        return (ConcentratedTransportationVo.ConfirmPageOrderDescribeInfo) JSONFormatUtils.fromJson(((JsonObject) jsonElement).getAsJsonObject("confirm_page_order_describe_info"), ConcentratedTransportationVo.ConfirmPageOrderDescribeInfo.class);
                    }
                    return null;
                }
            }).j(null);
        } else {
            confirmPageOrderDescribeInfo = (ConcentratedTransportationVo.ConfirmPageOrderDescribeInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(concentratedTransportationVo).h(j.f21243a).h(k.f21244a).j(null);
        }
        if (concentratedTransportationVo != null && (feature = concentratedTransportationVo.getFeature()) != null) {
            com.xunmeng.pinduoduo.sku_checkout.i.a.P(feature.isStationPreGrey());
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.Q() && concentratedTransportationVo != null) {
            richContext = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aM(concentratedTransportationVo);
            ConcentratedTransportationVo.DeliveryTypeInfoMap aL = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aL(concentratedTransportationVo.getConsoServiceProviderInfo());
            if (aL != null && !TextUtils.isEmpty(aL.getStationName())) {
                this.e = aL.getDeliveryTypeDesc() + "：" + aL.getStationName();
            }
            if (richContext == null) {
                richContext = (ConcentratedTransportationVo.RichContext) com.xunmeng.pinduoduo.arch.foundation.b.f.c(confirmPageOrderDescribeInfo).h(l.f21245a).j(null);
            }
        } else {
            richContext = (ConcentratedTransportationVo.RichContext) com.xunmeng.pinduoduo.arch.foundation.b.f.c(confirmPageOrderDescribeInfo).h(m.f21246a).j(null);
        }
        ConcentratedTransportationVo.RichContext richContext2 = (ConcentratedTransportationVo.RichContext) com.xunmeng.pinduoduo.arch.foundation.b.f.c(confirmPageOrderDescribeInfo).h(n.f21247a).j(null);
        this.b = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(richContext).h(o.f21248a).j(null);
        this.c = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(richContext).h(p.f21249a).j(null);
        this.d = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(richContext2).h(q.f21250a).j(null);
        this.f = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(richContext).h(d.f21237a).j("#151516");
        this.g = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(richContext2).h(e.f21238a).j("#9C9C9C");
        this.h = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(richContext).h(f.f21239a).j(14));
        this.i = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(richContext2).h(g.f21240a).j(12));
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.Z()) {
            List<ConcentratedTransportationVo.RichContext> aN = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aN(concentratedTransportationVo);
            this.l = aN;
            if (aN == null) {
                this.l = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(confirmPageOrderDescribeInfo).h(h.f21241a).j(null);
                return;
            }
            return;
        }
        this.l = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(confirmPageOrderDescribeInfo).h(i.f21242a).j(null);
    }

    public List<ConcentratedTransportationVo.RichContext> k() {
        return this.l;
    }
}
