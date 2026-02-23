package com.xunmeng.pinduoduo.search.widgets;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.graphics.Canvas;
import android.support.v4.app.FragmentActivity;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.search.apm.SearchApmViewModel;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchHistoryApmView extends View {

    /* renamed from: a  reason: collision with root package name */
    private boolean f20497a;

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (!this.f20497a) {
            ((SearchApmViewModel) ViewModelProviders.of((FragmentActivity) getContext()).get(SearchApmViewModel.class)).setRenderEndTimeMills();
            this.f20497a = true;
        }
    }

    public SearchHistoryApmView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20497a = false;
    }

    public SearchHistoryApmView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f20497a = false;
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }
}
