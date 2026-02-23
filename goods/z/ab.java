package com.xunmeng.pinduoduo.goods.z;

import android.content.Context;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallEntity;
import com.xunmeng.pinduoduo.goods.z.n;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ab extends n.a<com.xunmeng.pinduoduo.goods.model.m> implements l {
    public static ab c() {
        return new ab();
    }

    @Override // com.xunmeng.pinduoduo.goods.z.n.a
    /* renamed from: a */
    public n.a<com.xunmeng.pinduoduo.goods.model.m> b(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        return new ab(mVar, str);
    }

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        GoodsMallEntity.MallLogo mallLogo;
        if (this.t == 0) {
            return;
        }
        com.xunmeng.pinduoduo.goods.model.ae ak = ((com.xunmeng.pinduoduo.goods.model.m) this.t).ak();
        int i = ak.c;
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(96514).f("mall_show_type", i).f("mallname_overlength", ak.t).o().p();
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(96515).f("mall_show_type", i).o().p();
        List<GoodsMallEntity.MallLogo> C = ak.C();
        CollectionUtils.removeNull(C);
        int i2 = 0;
        if (C != null && com.xunmeng.pinduoduo.aop_defensor.l.u(C) > 0 && (mallLogo = (GoodsMallEntity.MallLogo) com.xunmeng.pinduoduo.aop_defensor.l.y(C, 0)) != null) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(338789).f("logo_type", mallLogo.getLogoType()).o().p();
        }
        if (ak.A()) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(6082773).h("active_time", ak.j).o().p();
        }
        GoodsMallEntity.b bVar = ak.s;
        if (bVar != null && bVar.b) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(context).o().b(8058325).p();
        }
        if (ak.i != null) {
            GoodsResponse d = ((com.xunmeng.pinduoduo.goods.model.m) this.t).d();
            if (d != null) {
                i2 = d.getStatus();
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "goods_id", ((com.xunmeng.pinduoduo.goods.model.m) this.t).u());
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "goods_status", String.valueOf(i2));
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_id", ak.d);
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "new_vern", "0");
            List<String> b = com.xunmeng.pinduoduo.goods.dynamic.section.mall.c.b(ak.i);
            if (b != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_promise_tag", b.toString());
            }
            com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(7693811).g(hashMap).o().p();
        }
    }

    private ab() {
    }

    public ab(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        super(mVar, str);
    }
}
