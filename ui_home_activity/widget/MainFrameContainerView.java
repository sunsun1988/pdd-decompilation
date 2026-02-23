package com.xunmeng.pinduoduo.ui_home_activity.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.ui_home_activity.widget.tab.PddTabView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MainFrameContainerView extends RelativeLayout {
    public MainFrameContainerView(Context context) {
        super(context);
        initView();
    }

    public MainFrameContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView();
    }

    public MainFrameContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    private void initView() {
        Resources resources = getResources();
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        setId(R.id.pdd_res_0x7f090230);
        setBackgroundColor(-1);
        setVisibility(0);
        FrameLayout frameLayout = new FrameLayout(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(10);
        layoutParams.bottomMargin = ((int) (resources.getDimension(R.dimen.pdd_res_0x7f0800fc) + 0.5f)) + 1;
        frameLayout.setId(R.id.pdd_res_0x7f09022c);
        addView(frameLayout, layoutParams);
        View view = new View(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, 1);
        layoutParams2.addRule(12);
        layoutParams2.bottomMargin = (int) (resources.getDimension(R.dimen.pdd_res_0x7f0800fc) + 0.5f);
        l.T(view, 0);
        view.setBackgroundColor(h.a("#e0e0e0"));
        view.setId(R.id.pdd_res_0x7f09022b);
        addView(view, layoutParams2);
        PddTabView pddTabView = new PddTabView(getContext());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, (int) (resources.getDimension(R.dimen.pdd_res_0x7f0800fd) + 0.5f));
        layoutParams3.addRule(12);
        pddTabView.setId(R.id.pdd_res_0x7f09022f);
        pddTabView.setVisibility(0);
        addView(pddTabView, layoutParams3);
    }
}
