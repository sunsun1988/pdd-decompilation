package com.xunmeng.pinduoduo.goods.w.c;

import android.content.Context;
import android.support.v4.app.Fragment;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.w.e;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d implements com.xunmeng.pinduoduo.goods.w.d {
    private com.xunmeng.pinduoduo.goods.w.a.a f;

    public d(com.xunmeng.pinduoduo.goods.w.a.a aVar) {
        this.f = aVar;
    }

    @Override // com.xunmeng.pinduoduo.goods.w.d
    public boolean d(Context context, m mVar) {
        return e.d(this, context, mVar);
    }

    @Override // com.xunmeng.pinduoduo.goods.w.d
    public void a(Fragment fragment) {
        e.a(this, fragment);
    }

    @Override // com.xunmeng.pinduoduo.goods.w.d
    public void b(m mVar) {
        e.b(this, mVar);
    }

    @Override // com.xunmeng.pinduoduo.goods.w.d
    public void c(Fragment fragment) {
        e.c(this, fragment);
    }

    @Override // com.xunmeng.pinduoduo.goods.w.d
    public com.xunmeng.pinduoduo.goods.w.a.a e() {
        return this.f;
    }
}
