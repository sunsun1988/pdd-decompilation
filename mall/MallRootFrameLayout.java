package com.xunmeng.pinduoduo.mall;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.widget.OnSizeChangedFrameLayout;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallRootFrameLayout extends OnSizeChangedFrameLayout {
    private void a() {
        com.xunmeng.pinduoduo.mall.m.d dVar = com.xunmeng.pinduoduo.mall.m.d.c;
        if (dVar != null) {
            dVar.o();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                a();
            }
        } else {
            MessageCenter.getInstance().send(new Message0("notification_move_up"));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public MallRootFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public MallRootFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
