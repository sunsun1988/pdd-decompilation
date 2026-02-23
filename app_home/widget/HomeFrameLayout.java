package com.xunmeng.pinduoduo.app_home.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HomeFrameLayout extends FrameLayout {
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            PLog.logI("HomeFrameLayout", "detect dispatchTouchEvent, ev =" + motionEvent.toString(), "0");
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public HomeFrameLayout(Context context) {
        super(context);
    }
}
