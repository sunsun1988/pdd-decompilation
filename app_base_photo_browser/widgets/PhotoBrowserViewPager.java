package com.xunmeng.pinduoduo.app_base_photo_browser.widgets;

import android.content.Context;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PhotoBrowserViewPager extends ViewPager {
    @Override // android.view.ViewGroup
    public boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        try {
            return super.onInterceptHoverEvent(motionEvent);
        } catch (Exception e) {
            PLog.logE("PhotoBrowserViewPager", "onInterceptHoverEvent, e=" + e, "0");
            return false;
        }
    }

    @Override // android.support.v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception e) {
            PLog.logE("PhotoBrowserViewPager", "onInterceptTouchEvent, e=" + e, "0");
            return false;
        }
    }

    @Override // android.support.v4.view.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            PLog.logE("PhotoBrowserViewPager", "onTouchEvent, e=" + e, "0");
            return false;
        }
    }

    public PhotoBrowserViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
