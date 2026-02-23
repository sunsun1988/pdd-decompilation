package com.xunmeng.pinduoduo.app_mall_video.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.xunmeng.core.log.Logger;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class PddH5NativeVideoLayout extends FrameLayout {
    private static final Object c = new Object();
    private WeakHashMap<MotionEvent, Object> d;
    private float e;
    private float f;
    private boolean g;
    private boolean h;

    public void a(MotionEvent motionEvent) {
        this.d.put(motionEvent, c);
    }

    public boolean b() {
        if (!this.h && !this.g) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.d.containsKey(motionEvent)) {
            this.d.remove(motionEvent);
            this.g = false;
            Logger.logD(com.pushsdk.a.d, "\u0005\u000726t\u0005\u0007%d", "0", Integer.valueOf(motionEvent.getAction()));
            if (motionEvent.getAction() == 0) {
                this.e = motionEvent.getRawX();
                this.f = motionEvent.getRawY();
            } else if (motionEvent.getAction() == 1 && Math.abs(motionEvent.getRawX() - this.e) + Math.abs(motionEvent.getRawY() - this.f) < 3.0f) {
                this.g = true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return this.h;
    }

    public PddH5NativeVideoLayout(Context context) {
        super(context);
        this.d = new WeakHashMap<>();
        this.g = false;
        this.h = false;
    }

    public PddH5NativeVideoLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new WeakHashMap<>();
        this.g = false;
        this.h = false;
    }

    public PddH5NativeVideoLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new WeakHashMap<>();
        this.g = false;
        this.h = false;
    }

    public View getOperationView() {
        if (getChildCount() == 0) {
            return null;
        }
        return getChildAt(0);
    }

    public void setFullScreen(boolean z) {
        this.h = z;
    }
}
