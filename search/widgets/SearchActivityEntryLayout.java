package com.xunmeng.pinduoduo.search.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchActivityEntryLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private boolean f20496a;
    private Paint b;

    private void c(Context context) {
        this.b.setStyle(Paint.Style.FILL);
        this.b.setStrokeWidth(com.xunmeng.pinduoduo.app_search_common.b.a.f7774a);
        this.b.setDither(true);
        this.b.setAntiAlias(true);
        setWillNotDraw(false);
    }

    public void setEnableShowTopLine(boolean z) {
        int i;
        if (this.f20496a == z) {
            return;
        }
        this.f20496a = z;
        if (z) {
            i = com.xunmeng.pinduoduo.app_search_common.b.a.f7774a;
        } else {
            i = 0;
        }
        setPadding(0, i, 0, 0);
        invalidate();
    }

    public SearchActivityEntryLayout(Context context) {
        super(context);
        this.f20496a = false;
        this.b = new Paint();
        c(context);
    }

    public SearchActivityEntryLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20496a = false;
        this.b = new Paint();
        c(context);
    }

    public SearchActivityEntryLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f20496a = false;
        this.b = new Paint();
        c(context);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.b.setColor(-1);
        canvas.drawLine(0.0f, 0.0f, com.xunmeng.pinduoduo.app_search_common.b.a.p, com.xunmeng.pinduoduo.app_search_common.b.a.f7774a, this.b);
        this.b.setColor(-1184275);
        canvas.drawLine(com.xunmeng.pinduoduo.app_search_common.b.a.p, 0.0f, getWidth(), com.xunmeng.pinduoduo.app_search_common.b.a.f7774a, this.b);
    }
}
