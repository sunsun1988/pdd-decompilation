package com.xunmeng.pinduoduo.classification.widgets;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.classification.viewmodel.ClassificationViewModel;
import com.xunmeng.pinduoduo.ui.widget.ScrollingWrapperVerticalView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BannerControlWrapper extends ScrollingWrapperVerticalView {

    /* renamed from: a  reason: collision with root package name */
    ClassificationViewModel f13323a;

    @Override // com.xunmeng.pinduoduo.ui.widget.ScrollingWrapperVerticalView, android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public boolean onStartNestedScroll(View view, View view2, int i) {
        setInterceptVerticalMove(!this.f13323a.n());
        return super.onStartNestedScroll(view, view2, i);
    }

    public BannerControlWrapper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13323a = (ClassificationViewModel) ViewModelProviders.of((FragmentActivity) context).get(ClassificationViewModel.class);
    }

    public BannerControlWrapper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
