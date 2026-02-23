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
public class BottomOverScrollViewWrapper extends ScrollingWrapperVerticalView {

    /* renamed from: a  reason: collision with root package name */
    ClassificationViewModel f13324a;

    @Override // com.xunmeng.pinduoduo.ui.widget.ScrollingWrapperVerticalView, android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.n
    public boolean onStartNestedScroll(View view, View view2, int i) {
        setInterceptVerticalMove(!this.f13324a.n());
        if (view2 != getChildAt(0)) {
            return false;
        }
        return super.onStartNestedScroll(view, view2, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.ui.widget.ScrollingWrapperVerticalView
    public void overscroll() {
        if (this.velocityY <= 0) {
            return;
        }
        super.overscroll();
    }

    public BottomOverScrollViewWrapper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13324a = (ClassificationViewModel) ViewModelProviders.of((FragmentActivity) context).get(ClassificationViewModel.class);
    }

    public BottomOverScrollViewWrapper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
