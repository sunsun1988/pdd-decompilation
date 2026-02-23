package com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance;

import android.content.Context;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.v;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RecommendEntranceView extends AbstractRecommendEntranceView {
    private Context g;
    private RecommendEntranceViewV2 h;
    private RecommendEntranceViewV3 i;

    public RecommendEntranceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RecommendEntranceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = context;
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance.AbstractRecommendEntranceView
    public void d(v vVar, com.xunmeng.pinduoduo.app_favorite_mall.entity.a.a aVar, int i, boolean z, int i2) {
        super.d(vVar, aVar, i, z, i2);
        removeAllViews();
        if (aVar instanceof com.xunmeng.pinduoduo.app_favorite_mall.entity.a.b) {
            RecommendEntranceViewV3 recommendEntranceViewV3 = new RecommendEntranceViewV3(this.g);
            this.i = recommendEntranceViewV3;
            addView(recommendEntranceViewV3);
            this.i.d(vVar, aVar, i, z, i2);
            return;
        }
        RecommendEntranceViewV2 recommendEntranceViewV2 = new RecommendEntranceViewV2(this.g);
        this.h = recommendEntranceViewV2;
        addView(recommendEntranceViewV2);
        this.h.d(vVar, aVar, i, z, i2);
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance.AbstractRecommendEntranceView
    protected void c(Context context) {
    }
}
