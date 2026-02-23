package com.xunmeng.pinduoduo.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import java.util.ArrayList;
import java.util.List;
import mecox.webkit.TouchEventDelegate;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class CustomWebView extends FastJsWebView {
    private List<com.xunmeng.pinduoduo.widget.nested.a.c> ad;
    private com.xunmeng.pinduoduo.widget.nested.a.c ae;
    private c af;
    private d ag;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private class a implements TouchEventDelegate {
        @Override // mecox.webkit.TouchEventDelegate
        public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, View view) {
            return CustomWebView.this.B(i, i2, i3, i4, i5, i6, i7, i8, z);
        }

        private a() {
        }

        @Override // mecox.webkit.TouchEventDelegate
        public void computeScroll(View view) {
            CustomWebView.this.y();
        }

        @Override // mecox.webkit.TouchEventDelegate
        public boolean dispatchTouchEvent(MotionEvent motionEvent, View view) {
            return CustomWebView.this.A(motionEvent);
        }

        @Override // mecox.webkit.TouchEventDelegate
        public boolean onInterceptTouchEvent(MotionEvent motionEvent, View view) {
            return CustomWebView.this.z(motionEvent);
        }

        @Override // mecox.webkit.TouchEventDelegate
        public void onOverScrolled(int i, int i2, boolean z, boolean z2, View view) {
            CustomWebView.this.x(i, i2, z, z2);
        }

        @Override // mecox.webkit.TouchEventDelegate
        public void onScrollChanged(int i, int i2, int i3, int i4, View view) {
            CustomWebView.this.v(i, i2, i3, i4);
            if (CustomWebView.this.ae != null) {
                CustomWebView.this.ae.onScrollChanged(i, i2, i3, i4);
            }
            if (CustomWebView.this.ad != null) {
                for (int u = com.xunmeng.pinduoduo.aop_defensor.l.u(CustomWebView.this.ad) - 1; u >= 0; u--) {
                    ((com.xunmeng.pinduoduo.widget.nested.a.c) com.xunmeng.pinduoduo.aop_defensor.l.y(CustomWebView.this.ad, u)).onScrollChanged(i, i2, i3, i4);
                }
            }
        }

        @Override // mecox.webkit.TouchEventDelegate
        public boolean onTouchEvent(MotionEvent motionEvent, View view) {
            return CustomWebView.this.w(motionEvent);
        }

        @Override // mecox.webkit.TouchEventDelegate
        public void invalidate() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class b implements ActionMode.Callback {

        /* renamed from: a  reason: collision with root package name */
        private ActionMode.Callback f26184a;

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            try {
                this.f26184a.onActionItemClicked(actionMode, menuItem);
                return true;
            } catch (Exception e) {
                Logger.e("CustomWebView", e);
                return true;
            }
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.f26184a.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.f26184a.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return this.f26184a.onPrepareActionMode(actionMode, menu);
        }

        public b(ActionMode.Callback callback) {
            this.f26184a = callback;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public class c {
        private int e;

        private void f() {
            this.e = 0;
        }

        private c() {
            this.e = 0;
        }

        public boolean b(int i) {
            int i2 = this.e;
            if (i2 == 3) {
                return true;
            }
            if (i2 == 1 && i < 0) {
                return true;
            }
            if (i2 == 2 && i > 0) {
                return true;
            }
            return false;
        }

        public void d(MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3) {
                f();
            }
        }

        public void c(int i) {
            this.e = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public class d {
        private int e;

        private void f() {
            this.e = 0;
        }

        private d() {
            this.e = 0;
        }

        public boolean b(int i) {
            int i2 = this.e;
            if (i2 == 3) {
                return true;
            }
            if (i2 == 1 && i < 0) {
                return true;
            }
            if (i2 == 2 && i > 0) {
                return true;
            }
            return false;
        }

        public void d(MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3) {
                f();
            }
        }

        public void c(int i) {
            this.e = i;
        }
    }

    public CustomWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void W(com.xunmeng.pinduoduo.widget.nested.a.c cVar) {
        this.ad.add(cVar);
    }

    public void aa(com.xunmeng.pinduoduo.widget.nested.a.c cVar) {
        this.ad.remove(cVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.af.d(motionEvent);
        this.ag.d(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setHorizontalScroll(int i) {
        this.af.c(i);
    }

    public void setVerticalScroll(int i) {
        this.ag.c(i);
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new b(callback));
    }

    public CustomWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ad = new ArrayList();
        setTouchEventDelegate(new a());
        this.af = new c();
        this.ag = new d();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (!super.canScrollHorizontally(i) && !this.af.b(i)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        if (!super.canScrollVertically(i) && !this.ag.b(i)) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.fastjs.api.FastJsWebView
    public void N() {
        super.N();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Deprecated
    public void setOnCustomScrollChangeListener(com.xunmeng.pinduoduo.widget.nested.a.c cVar) {
        this.ae = cVar;
    }
}
