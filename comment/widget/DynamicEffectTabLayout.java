package com.xunmeng.pinduoduo.comment.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.android_ui.tablayout.TabLayout;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class DynamicEffectTabLayout extends TabLayout {

    /* renamed from: a  reason: collision with root package name */
    private View.OnClickListener f13748a;

    @Override // com.xunmeng.android_ui.tablayout.TabLayout
    public void addTab(TabLayout.d dVar, int i, boolean z) {
        super.addTab(dVar, i, z);
        if (dVar.e() != null) {
            TabLayout.TabView e = dVar.e();
            e.setTag(R.id.pdd_res_0x7f0905ed, Integer.valueOf(i));
            e.setOnClickListener(this.f13748a);
        }
    }

    public void setOnTabClickListener(View.OnClickListener onClickListener) {
        this.f13748a = onClickListener;
    }

    public DynamicEffectTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DynamicEffectTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
