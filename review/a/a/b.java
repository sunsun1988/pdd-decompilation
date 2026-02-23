package com.xunmeng.pinduoduo.review.a.a;

import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.Collection;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends ItemFlex {
    private a i;

    public b f(final int i) {
        super.add(i, new ItemFlex.b(this, i) { // from class: com.xunmeng.pinduoduo.review.a.a.c
            private final b b;
            private final int c;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.h(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = i;
            }
        });
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int h(int i) {
        return this.i.b(i);
    }

    public b(a aVar) {
        this.i = aVar;
    }

    @Override // com.xunmeng.pinduoduo.util.ItemFlex
    /* renamed from: a */
    public b add(int i) {
        super.add(i);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.util.ItemFlex
    /* renamed from: g */
    public b with(ItemFlex.d dVar) {
        super.with(dVar);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.util.ItemFlex
    /* renamed from: b */
    public b add(int i, Collection collection) {
        super.add(i, collection);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.util.ItemFlex
    /* renamed from: c */
    public b add(int i, ItemFlex.b bVar) {
        super.add(i, bVar);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.util.ItemFlex
    /* renamed from: d */
    public b addAndType(int i, int i2) {
        super.addAndType(i, i2);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.util.ItemFlex
    /* renamed from: e */
    public b addOrType(int i, int i2) {
        super.addOrType(i, i2);
        return this;
    }
}
