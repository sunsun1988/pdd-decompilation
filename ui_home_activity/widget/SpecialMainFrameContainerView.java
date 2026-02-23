package com.xunmeng.pinduoduo.ui_home_activity.widget;

import android.content.Context;
import android.view.MotionEvent;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SpecialMainFrameContainerView extends MainFrameContainerView {
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            PLog.logI("SpecialMainFrameContainerView", "detect dispatchTouchEvent, ev =" + motionEvent.toString(), "0");
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public SpecialMainFrameContainerView(Context context) {
        super(context);
    }
}
