package com.xunmeng.pinduoduo.image_search.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ScrollView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.image_search.h.k;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageScrollView extends ScrollView {

    /* renamed from: a  reason: collision with root package name */
    protected com.xunmeng.pinduoduo.app_search_common.d.b f16606a;
    private com.xunmeng.pinduoduo.image_search.i.d e;
    private int f;
    private boolean g;
    private PointF h;
    private final int i;
    private boolean j;

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.g && d(motionEvent)) {
            return false;
        }
        if (!this.g) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.g) {
            int action = motionEvent.getAction();
            boolean z = true;
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            this.j = true;
                        }
                    } else {
                        if (Math.abs(motionEvent.getX() - this.h.x) <= this.i && Math.abs(motionEvent.getY() - this.h.y) <= this.i) {
                            z = false;
                        }
                        this.j = z;
                    }
                } else if (!this.j) {
                    this.j = true;
                    performClick();
                }
            } else {
                this.j = true;
                this.h.set(motionEvent.getX(), motionEvent.getY());
            }
            return this.j;
        }
        return super.onTouchEvent(motionEvent);
    }

    public ImageScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = true;
        this.h = new PointF();
        this.j = false;
        this.i = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public ImageScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = true;
        this.h = new PointF();
        this.j = false;
        this.i = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public void c(RectF rectF) {
        int i;
        boolean t = k.t();
        if (rectF != null && getChildCount() >= 1) {
            if (this.g || t) {
                int computeVerticalScrollRange = computeVerticalScrollRange();
                int computeVerticalScrollExtent = computeVerticalScrollExtent();
                if (computeVerticalScrollRange <= computeVerticalScrollExtent) {
                    return;
                }
                float scrollY = (rectF.bottom - getScrollY()) - (computeVerticalScrollExtent - this.f);
                if (scrollY > 0.0f) {
                    int min = Math.min((int) scrollY, (computeVerticalScrollRange() - computeVerticalScrollExtent()) - computeVerticalScrollOffset());
                    if (t) {
                        i = ScreenUtil.dip2px(14.0f);
                    } else {
                        i = 0;
                    }
                    scrollBy(0, min + i);
                    return;
                }
                float scrollY2 = rectF.top - getScrollY();
                if (scrollY2 < 0.0f) {
                    scrollBy(0, (int) scrollY2);
                }
            }
        }
    }

    protected boolean d(MotionEvent motionEvent) {
        int scrollY = getScrollY();
        com.xunmeng.pinduoduo.image_search.i.d dVar = this.e;
        if (dVar != null) {
            return dVar.h(motionEvent, scrollY);
        }
        return false;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        com.xunmeng.pinduoduo.app_search_common.d.b bVar = this.f16606a;
        if (bVar != null) {
            bVar.a(i, i2, i3, i4);
        }
    }

    public void b(com.xunmeng.pinduoduo.image_search.i.d dVar) {
        this.e = dVar;
    }

    public void setEnableScrolling(boolean z) {
        this.g = z;
    }

    public void setOnScrollChangedListener(com.xunmeng.pinduoduo.app_search_common.d.b bVar) {
        this.f16606a = bVar;
    }

    public void setPreviewImageListHeight(int i) {
        this.f = i;
    }
}
