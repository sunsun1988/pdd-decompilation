package com.xunmeng.pinduoduo.goods.dynamic.d;

import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements b {

    /* renamed from: a  reason: collision with root package name */
    private int f15728a;
    private ItemFlex.d c;

    public c(int i, ItemFlex.d dVar) {
        this.f15728a = i;
        this.c = dVar;
    }

    @Override // com.xunmeng.pinduoduo.goods.dynamic.d.b
    public ItemFlex.d b() {
        return this.c;
    }

    @Override // com.xunmeng.pinduoduo.goods.dynamic.d.a
    public int g() {
        return this.f15728a;
    }

    @Override // com.xunmeng.pinduoduo.goods.dynamic.d.b
    public List<b> h() {
        return null;
    }
}
