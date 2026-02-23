package com.xunmeng.pinduoduo.app_base_ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class LinearLayoutCellClickAlpha extends LinearLayout {
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                setAlpha(1.0f);
            }
        } else {
            setAlpha(0.6f);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public LinearLayoutCellClickAlpha(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public LinearLayoutCellClickAlpha(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LinearLayoutCellClickAlpha(Context context) {
        super(context);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }
}
