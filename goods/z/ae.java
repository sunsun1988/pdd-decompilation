package com.xunmeng.pinduoduo.goods.z;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.goods.z.n;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ae extends n.a<String> implements l {
    public static ae a() {
        return new ae();
    }

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        if (TextUtils.isEmpty((CharSequence) this.t)) {
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(446090).o().p();
    }

    @Override // com.xunmeng.pinduoduo.goods.z.n.a
    public Trackable<String> b(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        return new ae(com.xunmeng.pinduoduo.goods.holder.g.a(mVar), str);
    }

    public ae() {
    }

    public ae(String str, String str2) {
        super(str, str2);
    }
}
