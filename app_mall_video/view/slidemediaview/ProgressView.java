package com.xunmeng.pinduoduo.app_mall_video.view.slidemediaview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ProgressView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private View f7609a;
    private View b;
    private SeekBar c;

    public ProgressView(Context context) {
        this(context, null);
    }

    public ProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.c.onTouchEvent(motionEvent);
    }

    public ProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c06e4, (ViewGroup) this, true);
        this.f7609a = inflate;
        this.c = (SeekBar) inflate.findViewById(R.id.pdd_res_0x7f0914b4);
        this.b = this.f7609a.findViewById(R.id.pdd_res_0x7f091646);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000d, code lost:
        if (r0 != 3) goto L8;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r3) {
        /*
            r2 = this;
            int r0 = r3.getAction()
            r1 = 1
            if (r0 == 0) goto L1f
            if (r0 == r1) goto L17
            r1 = 2
            if (r0 == r1) goto L10
            r1 = 3
            if (r0 == r1) goto L17
            goto L26
        L10:
            android.view.View r0 = r2.b
            r1 = 0
            com.xunmeng.pinduoduo.aop_defensor.l.T(r0, r1)
            goto L26
        L17:
            android.view.View r0 = r2.b
            r1 = 8
            com.xunmeng.pinduoduo.aop_defensor.l.T(r0, r1)
            goto L26
        L1f:
            android.view.ViewParent r0 = r2.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
        L26:
            boolean r3 = super.dispatchTouchEvent(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_mall_video.view.slidemediaview.ProgressView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public View getRootView() {
        return this.f7609a;
    }
}
