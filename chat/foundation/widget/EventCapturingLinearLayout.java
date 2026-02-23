package com.xunmeng.pinduoduo.chat.foundation.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class EventCapturingLinearLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private a f11397a;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f11397a != null && motionEvent.getAction() == 1) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Yx\u0005\u0007%f\u0005\u0007%f", "0", Float.valueOf(motionEvent.getRawX()), Float.valueOf(motionEvent.getRawY()));
            this.f11397a.a();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setEventProcessedListener(a aVar) {
        this.f11397a = aVar;
    }

    public EventCapturingLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public EventCapturingLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
