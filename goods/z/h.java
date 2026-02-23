package com.xunmeng.pinduoduo.goods.z;

import android.content.Context;
import com.xunmeng.pinduoduo.goods.z.n;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h extends n.a<com.xunmeng.pinduoduo.goods.model.m> implements l {
    public static h a() {
        return new h();
    }

    @Override // com.xunmeng.pinduoduo.goods.z.n.a
    public Trackable<com.xunmeng.pinduoduo.goods.model.m> b(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        return new h(mVar, str);
    }

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        if (this.t == 0 || ((com.xunmeng.pinduoduo.goods.model.m) this.t).x == null) {
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(4277707).o().p();
    }

    public h() {
    }

    public h(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        super(mVar, str);
    }
}
