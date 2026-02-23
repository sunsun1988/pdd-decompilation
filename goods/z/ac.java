package com.xunmeng.pinduoduo.goods.z;

import android.content.Context;
import com.xunmeng.pinduoduo.goods.z.n;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ac extends n.a<String> implements l {
    private final int e;

    public static ac c(int i) {
        return new ac(i);
    }

    @Override // com.xunmeng.pinduoduo.goods.z.n.a
    /* renamed from: a */
    public n.a<String> b(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        return new ac(this.e, str);
    }

    private ac(int i) {
        this.e = i;
    }

    public ac(int i, String str) {
        super(String.valueOf(i), str);
        this.e = i;
    }

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(this.e).o().p();
    }
}
