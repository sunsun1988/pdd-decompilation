package com.xunmeng.pinduoduo.goods.z;

import android.content.Context;
import com.xunmeng.pinduoduo.goods.entity.comment.PgcInfo;
import com.xunmeng.pinduoduo.goods.z.n;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class x extends n.a<PgcInfo> implements l {
    public static x a() {
        return new x();
    }

    @Override // com.xunmeng.pinduoduo.goods.z.n.a
    public Trackable<PgcInfo> b(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        return new x(com.xunmeng.pinduoduo.goods.dynamic.section.t.x(mVar), str);
    }

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        if (this.t != 0) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(765203).h("pgc_id", ((PgcInfo) this.t).getPgcId()).o().p();
        }
    }

    private x() {
    }

    public x(PgcInfo pgcInfo, String str) {
        super(pgcInfo, str);
    }
}
