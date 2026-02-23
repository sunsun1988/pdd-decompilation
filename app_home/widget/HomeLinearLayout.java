package com.xunmeng.pinduoduo.app_home.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HomeLinearLayout extends LinearLayout {
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            PLog.logI("HomeLinearLayout", "detect dispatchTouchEvent, ev =" + motionEvent.toString(), "0");
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public HomeLinearLayout(Context context) {
        super(context);
    }
}
