package com.xunmeng.pinduoduo.goods.u;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.dynamic.b.b;
import com.xunmeng.pinduoduo.goods.entity.GoodsControl;
import com.xunmeng.pinduoduo.goods.entity.section.sub.c;
import com.xunmeng.pinduoduo.goods.model.ag;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.model.n;
import com.xunmeng.pinduoduo.goods.util.ab;
import com.xunmeng.pinduoduo.goods.util.h;
import com.xunmeng.pinduoduo.goods.util.j;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final ProductDetailFragment f16195a;
    private boolean c;

    private boolean d() {
        c o;
        int m;
        m z = this.f16195a.z();
        if (z == null || (o = n.o(z)) == null || (m = com.xunmeng.pinduoduo.goods.helper.c.e().m()) >= com.xunmeng.pinduoduo.goods.util.m.h()) {
            return false;
        }
        com.xunmeng.pinduoduo.goods.helper.c.e().l(m + 1);
        b.d(this.f16195a.getContext(), o.c());
        com.xunmeng.pinduoduo.goods.j.b.b().b(o.f15842a).d(h.b(o.b)).c("goods_detail_retain_window").j().i(1).l(new com.xunmeng.pinduoduo.popup.highlayer.a.a() { // from class: com.xunmeng.pinduoduo.goods.u.a.1
            @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
            public void a(JSONObject jSONObject) {
                if (jSONObject != null) {
                    b.f(a.this.f16195a.getContext(), (com.xunmeng.pinduoduo.goods.entity.h) JSONFormatUtils.fromJson(jSONObject.optJSONObject("track"), com.xunmeng.pinduoduo.goods.entity.h.class));
                    if (jSONObject.optInt("retain_success", 0) == 0) {
                        a.this.f16195a.v();
                    }
                }
            }
        }).n(this.f16195a.getActivity());
        return true;
    }

    public boolean b() {
        if (this.c) {
            return false;
        }
        boolean d = d();
        if (!d) {
            d = e();
        }
        this.c = d;
        return d;
    }

    public a(ProductDetailFragment productDetailFragment) {
        this.f16195a = productDetailFragment;
    }

    private boolean e() {
        m z;
        GoodsControl v;
        ag agVar;
        if (!j.I() || (z = this.f16195a.z()) == null || !com.aimi.android.common.auth.b.K() || (v = ab.v(z)) == null || v.banBackKeepDialog() || (agVar = z.P) == null) {
            return false;
        }
        long c = p.c(TimeStamp.getRealLocalTime());
        if (com.xunmeng.pinduoduo.goods.helper.c.e().o() + com.xunmeng.pinduoduo.goods.util.m.g() > c) {
            return false;
        }
        com.xunmeng.pinduoduo.goods.helper.c.e().n(c);
        agVar.j(ag.b.k(6).m(z.f).q(v.getBackKeepDefaultSkuId()));
        return true;
    }
}
