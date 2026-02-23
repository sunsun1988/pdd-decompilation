package com.xunmeng.pinduoduo.app_favorite_mall.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RecBottomCommentView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    TagCloudLayout f7467a;

    public void b(FavoriteMallInfo.k kVar) {
        setVisibility(0);
        com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance.e.a(this.f7467a, kVar.b());
    }

    public RecBottomCommentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c(context);
    }

    public RecBottomCommentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c(context);
    }

    private void c(Context context) {
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0225, (ViewGroup) this, true);
        this.f7467a = (TagCloudLayout) findViewById(R.id.pdd_res_0x7f091623);
    }
}
