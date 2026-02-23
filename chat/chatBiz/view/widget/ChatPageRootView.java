package com.xunmeng.pinduoduo.chat.chatBiz.view.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ChatPageRootView extends FrameLayout implements com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.g {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f10496a;
    private ContextMenuHelper c;
    private TextView d;

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.g
    public void b(ContextMenuHelper contextMenuHelper) {
        if (com.android.efix.d.c(new Object[]{contextMenuHelper}, this, f10496a, false, 5138).f1422a) {
            return;
        }
        this.c = contextMenuHelper;
        if (contextMenuHelper != null) {
            this.d = contextMenuHelper.w();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{motionEvent}, this, f10496a, false, 5137);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.d != null && this.c != null) {
            float rawY = motionEvent.getRawY();
            float rawX = motionEvent.getRawX();
            int[] iArr = new int[2];
            this.d.getLocationOnScreen(iArr);
            if (rawY < iArr[1] || rawY > iArr[1] + this.d.getHeight() || rawX < iArr[0] || rawX > iArr[0] + this.d.getWidth()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072W0", "0");
                if (com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.b.c()) {
                    if (motionEvent.getAction() == 0) {
                        this.c.D();
                    }
                } else {
                    this.c.C();
                    this.c = null;
                    this.d = null;
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.g
    public int getBottomThreshold() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f10496a, false, 5139);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        View findViewById = findViewById(R.id.pdd_res_0x7f090df8);
        if (findViewById != null && findViewById.getVisibility() == 0) {
            int[] iArr = new int[2];
            findViewById.getLocationInWindow(iArr);
            return iArr[1];
        }
        return ScreenUtil.getDisplayHeight(getContext());
    }

    public ChatPageRootView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ChatPageRootView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
