package com.xunmeng.pinduoduo.msg_floating.ui.view;

import android.content.Context;
import android.graphics.Point;
import android.support.v4.widget.t;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class DraggableFrameLayout extends MeasuredDrawLayout {
    private t g;
    private int h;
    private int i;
    private a j;
    private boolean k;
    private Point l;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void b();

        void c();

        void d();

        void e(float f, float f2);
    }

    public DraggableFrameLayout(Context context) {
        this(context, null);
    }

    public DraggableFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void m() {
        this.g = t.h(this, new t.a() { // from class: com.xunmeng.pinduoduo.msg_floating.ui.view.DraggableFrameLayout.1
            private int k;
            private int l;

            private void n() {
                DraggableFrameLayout.this.i = 0;
                DraggableFrameLayout.this.g.n(DraggableFrameLayout.this.l.x, DraggableFrameLayout.this.l.y);
            }

            private void r() {
                if (!DraggableFrameLayout.this.k) {
                    n();
                    return;
                }
                DraggableFrameLayout.this.i = 2;
                DraggableFrameLayout.this.g.n(-DraggableFrameLayout.this.getMeasuredWidth(), DraggableFrameLayout.this.l.y);
            }

            private void s() {
                if (!DraggableFrameLayout.this.k) {
                    n();
                    return;
                }
                DraggableFrameLayout.this.i = 3;
                DraggableFrameLayout.this.g.n(DraggableFrameLayout.this.getMeasuredWidth(), DraggableFrameLayout.this.l.y);
            }

            private void t() {
                DraggableFrameLayout.this.i = 1;
                DraggableFrameLayout.this.g.n(DraggableFrameLayout.this.l.x, -DraggableFrameLayout.this.getMeasuredHeight());
            }

            @Override // android.support.v4.widget.t.a
            public int g(View view, int i, int i2) {
                if (DraggableFrameLayout.this.h == 1) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
                    int paddingLeft = DraggableFrameLayout.this.getPaddingLeft() + layoutParams.leftMargin;
                    int measuredWidth = ((DraggableFrameLayout.this.getMeasuredWidth() - DraggableFrameLayout.this.getPaddingRight()) - view.getWidth()) - layoutParams.rightMargin;
                    if (i < paddingLeft) {
                        return paddingLeft;
                    }
                    if (i > measuredWidth) {
                        return measuredWidth;
                    }
                }
                return i;
            }

            @Override // android.support.v4.widget.t.a
            public int h(View view) {
                return DraggableFrameLayout.this.getMeasuredHeight();
            }

            @Override // android.support.v4.widget.t.a
            public int j(View view) {
                return DraggableFrameLayout.this.getMeasuredWidth();
            }

            @Override // android.support.v4.widget.t.a
            public void c(View view, int i, int i2, int i3, int i4) {
                super.c(view, i, i2, i3, i4);
                if (DraggableFrameLayout.this.h == 0 && DraggableFrameLayout.this.g.f561a != 2) {
                    if (Math.abs(i3) > Math.abs(i4)) {
                        DraggableFrameLayout.this.h = 2;
                    } else {
                        DraggableFrameLayout.this.h = 1;
                    }
                }
            }

            @Override // android.support.v4.widget.t.a
            public void e(View view, float f, float f2) {
                super.e(view, f, f2);
                int measuredWidth = DraggableFrameLayout.this.getMeasuredWidth() / 3;
                int measuredHeight = DraggableFrameLayout.this.getMeasuredHeight() / 3;
                int left = view.getLeft();
                int top = view.getTop();
                int i = left - this.k;
                int i2 = top - this.l;
                boolean z = true;
                if (DraggableFrameLayout.this.h == 2) {
                    if (Math.abs(i) > Math.abs(i2) && (Math.abs(f) > Math.abs(DraggableFrameLayout.this.g.d) || Math.abs(i) > measuredWidth)) {
                        if (i < 0 && f < 0.0f) {
                            r();
                        } else if (i > 0 && f > 0.0f) {
                            s();
                        }
                    }
                    z = false;
                } else {
                    if (DraggableFrameLayout.this.h == 1 && Math.abs(i2) > Math.abs(i) && ((Math.abs(f2) > Math.abs(DraggableFrameLayout.this.g.d) || Math.abs(i2) > measuredHeight) && i2 < 0 && f2 < 0.0f)) {
                        t();
                    }
                    z = false;
                }
                if (!z) {
                    n();
                }
                DraggableFrameLayout.this.invalidate();
                DraggableFrameLayout.this.h = 0;
            }

            @Override // android.support.v4.widget.t.a
            public int f(View view, int i, int i2) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
                if (DraggableFrameLayout.this.h == 2) {
                    int paddingTop = DraggableFrameLayout.this.getPaddingTop() + layoutParams.topMargin;
                    int measuredHeight = ((DraggableFrameLayout.this.getMeasuredHeight() - DraggableFrameLayout.this.getPaddingBottom()) - view.getHeight()) - layoutParams.bottomMargin;
                    if (i < paddingTop) {
                        return paddingTop;
                    }
                    if (i > measuredHeight) {
                        return measuredHeight;
                    }
                } else {
                    int measuredHeight2 = ((DraggableFrameLayout.this.getMeasuredHeight() - DraggableFrameLayout.this.getPaddingBottom()) - view.getHeight()) - layoutParams.bottomMargin;
                    if (i > measuredHeight2) {
                        return measuredHeight2;
                    }
                }
                return i;
            }

            @Override // android.support.v4.widget.t.a
            public void i(View view, int i) {
                super.i(view, i);
                this.k = view.getLeft();
                this.l = view.getTop();
            }

            @Override // android.support.v4.widget.t.a
            public boolean b(View view, int i) {
                return true;
            }
        });
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.g.s(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            this.g.t(motionEvent);
        } catch (Exception e) {
            Logger.logW("LFS.DraggableFrameLayout", "process touch event exception: " + e, "0");
        }
        if (this.j != null && motionEvent.getAction() == 0) {
            this.j.e(motionEvent.getX(), motionEvent.getY());
            return true;
        }
        return true;
    }

    public DraggableFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = new Point();
        m();
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        t tVar = this.g;
        if (tVar != null && tVar.o(true)) {
            invalidate();
            return;
        }
        a aVar = this.j;
        if (aVar != null) {
            int i = this.i;
            if (i == 2) {
                aVar.c();
            } else if (i == 3) {
                aVar.d();
            } else if (i == 1) {
                aVar.b();
            }
            this.i = 0;
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View childAt = getChildAt(0);
        if (childAt != null) {
            this.l.x = childAt.getLeft();
            this.l.y = childAt.getTop();
        }
    }

    public void setCallback(a aVar) {
        this.j = aVar;
    }

    public void setHorizontalEnable(boolean z) {
        this.k = z;
    }
}
