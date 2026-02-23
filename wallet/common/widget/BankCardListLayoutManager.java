package com.xunmeng.pinduoduo.wallet.common.widget;

import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.LinearLayoutManager;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class BankCardListLayoutManager extends LinearLayoutManager {

    /* renamed from: a  reason: collision with root package name */
    private final int f25664a;

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void setMeasuredDimension(Rect rect, int i, int i2) {
        super.setMeasuredDimension(rect, i, View.MeasureSpec.makeMeasureSpec(this.f25664a, Integer.MIN_VALUE));
    }

    public BankCardListLayoutManager(Context context) {
        super(context);
        this.f25664a = (int) (ScreenUtil.getScreenHeight() * 0.62f);
    }
}
