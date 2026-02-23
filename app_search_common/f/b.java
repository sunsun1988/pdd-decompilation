package com.xunmeng.pinduoduo.app_search_common.f;

import android.content.Context;
import com.xunmeng.pinduoduo.entity.Goods;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends a<Goods> {
    public int b;
    public boolean c;
    public String d;

    public b(Goods goods, int i, String str) {
        super(goods, str);
        this.b = i;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
    }

    public b e(boolean z) {
        this.c = z;
        return this;
    }
}
