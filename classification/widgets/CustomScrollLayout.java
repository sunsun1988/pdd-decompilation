package com.xunmeng.pinduoduo.classification.widgets;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.classification.viewmodel.ClassificationViewModel;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CustomScrollLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private ClassificationViewModel f13325a;

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        PLog.logD("NestedScrollContainer2", "scrollTo:" + i2, "0");
        boolean z = false;
        if (i2 < 0) {
            i2 = 0;
        }
        if (this.f13325a.k() && i2 > this.f13325a.m()) {
            i2 = this.f13325a.m();
        }
        ClassificationViewModel classificationViewModel = this.f13325a;
        if (i2 != 0) {
            z = true;
        }
        classificationViewModel.b(z);
        super.scrollTo(i, i2);
    }

    public CustomScrollLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13325a = (ClassificationViewModel) ViewModelProviders.of((FragmentActivity) context).get(ClassificationViewModel.class);
    }

    public CustomScrollLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
