package com.xunmeng.pinduoduo.mall.view;

import android.content.Context;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class MallDefaultSortPageView extends MallTabPageView {
    public abstract void a(List<GoodsCategoryEntity> list, boolean z);

    public abstract void b(GoodsCategoryEntity goodsCategoryEntity, String str, int i, int i2, String str2, boolean z, String str3, boolean z2, String str4, com.xunmeng.pinduoduo.mall.l.e eVar);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.mall.view.MallBaseTabPageView
    public int getLazyMode() {
        if (com.xunmeng.pinduoduo.mall.c.s.bq()) {
            return 2;
        }
        return super.getLazyMode();
    }

    public MallDefaultSortPageView(Context context) {
        super(context);
    }
}
