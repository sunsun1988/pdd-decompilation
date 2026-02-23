package com.xunmeng.pinduoduo.goods.z;

import android.content.Context;
import com.xunmeng.pinduoduo.goods.z.n;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class t extends n.a<com.xunmeng.pinduoduo.goods.model.m> implements l {
    public static t a() {
        return new t();
    }

    @Override // com.xunmeng.pinduoduo.goods.z.n.a
    public Trackable<com.xunmeng.pinduoduo.goods.model.m> b(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        return new t(mVar, str);
    }

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        List<String> G;
        if (this.t != 0 && (G = ((com.xunmeng.pinduoduo.goods.model.m) this.t).ak().G()) != null && !G.isEmpty()) {
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(G);
            for (int i = 0; i < u; i++) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(6490145).f("tab_idx", i).h("tab_name", (String) com.xunmeng.pinduoduo.aop_defensor.l.y(G, i)).o().p();
            }
        }
    }

    private t() {
    }

    public t(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        super(mVar, str);
    }
}
