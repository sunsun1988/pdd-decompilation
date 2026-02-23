package com.xunmeng.pinduoduo.goods.z;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.entity.section.UnifyPriceResponse;
import com.xunmeng.pinduoduo.goods.z.n;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aa extends n.a<List<com.xunmeng.pinduoduo.goods.entity.h>> implements l {
    public static aa a() {
        return new aa();
    }

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        List list = (List) this.t;
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.goods.dynamic.b.b.e(context, (com.xunmeng.pinduoduo.goods.entity.h) V.next());
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.z.n.a
    public Trackable<List<com.xunmeng.pinduoduo.goods.entity.h>> b(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        List<com.xunmeng.pinduoduo.goods.entity.h> emptyList;
        UnifyPriceResponse b = com.xunmeng.pinduoduo.goods.model.n.b(mVar);
        if (b != null) {
            emptyList = b.getImpTracks();
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Fm", "0");
            emptyList = Collections.emptyList();
        }
        return new aa(emptyList, str);
    }

    private aa() {
    }

    public aa(List<com.xunmeng.pinduoduo.goods.entity.h> list, String str) {
        super(list, str);
    }
}
