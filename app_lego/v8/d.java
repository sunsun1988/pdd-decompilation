package com.xunmeng.pinduoduo.app_lego.v8;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends PopupWindow implements ViewTreeObserver.OnGlobalLayoutListener {
    private static final int n = ScreenUtil.dip2px(100.0f);
    private static final int o = ScreenUtil.dip2px(240.0f);
    private Activity f;
    private View g;
    private a h;
    private int i;
    private boolean j;
    private WindowManager k;
    private final Rect l;
    private int m;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void c(boolean z);
    }

    public boolean d() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.S("OnePlus", Build.MANUFACTURER)) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.S("HD1910", Build.MODEL) || com.xunmeng.pinduoduo.aop_defensor.l.S("GM1910", Build.MODEL)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        if (Build.VERSION.SDK_INT > 15) {
            this.g.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        } else {
            this.g.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
        super.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        PLog.logI("PDD.KeyboardMonitor", "init", "0");
        Activity activity = this.f;
        if (activity != null && !activity.isFinishing()) {
            try {
                if (Build.VERSION.SDK_INT >= 17 && !this.f.isDestroyed()) {
                    showAtLocation(view, 0, 0, 0);
                } else {
                    showAtLocation(view, 0, 0, 0);
                }
            } catch (Exception e) {
                PLog.e("PDD.KeyboardMonitor", "show location ", e);
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007268", "0");
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int b;
        int i;
        boolean z;
        int max;
        Activity activity;
        Window window;
        View decorView;
        this.g.getWindowVisibleDisplayFrame(this.l);
        if (Build.VERSION.SDK_INT > 29 && this.l.bottom < 850) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000725A\u0005\u0007%d", "0", Integer.valueOf(this.l.bottom));
            return;
        }
        if (this.i == 0) {
            if (d() && (activity = this.f) != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                this.i = decorView.getHeight();
            }
            if (this.i == 0) {
                this.i = this.l.bottom;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007264\u0005\u0007%d", "0", Integer.valueOf(this.i));
        }
        if (Build.VERSION.SDK_INT >= 17) {
            i = ScreenUtil.getNavBarHeight(this.f);
            b = ScreenUtil.getFullScreenHeight(this.f) - i;
        } else {
            b = com.xunmeng.pinduoduo.basekit.util.h.a(this.k).b();
            i = 0;
        }
        int i2 = b - this.l.bottom;
        if (i2 > n) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.m != (max = Math.max(Math.max(i2, this.i - this.l.bottom), o))) {
            this.m = max;
        }
        PLog.logI("PDD.KeyboardMonitor", "onGlobalLayout, visible: %b, mIsKeyBoardShowing: %b, keyboardHeight:%d, navHeight: %d, screenHeight: %d, mRect.bottom: %d", "0", Boolean.valueOf(z), Boolean.valueOf(this.j), Integer.valueOf(this.m), Integer.valueOf(i), Integer.valueOf(b), Integer.valueOf(this.l.bottom));
        if (this.j != z) {
            this.j = z;
            a aVar = this.h;
            if (aVar != null) {
                aVar.c(z);
            }
        }
    }

    public d(Activity activity) {
        super(activity);
        com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
        this.l = new Rect();
        this.f = activity;
        this.k = activity.getWindowManager();
        View view = new View(activity);
        this.g = view;
        setContentView(view);
        this.g.getViewTreeObserver().addOnGlobalLayoutListener(this);
        setBackgroundDrawable(new ColorDrawable(0));
        setWidth(0);
        setHeight(-1);
        setSoftInputMode(16);
        setInputMethodMode(1);
        if (Build.VERSION.SDK_INT >= 23) {
            setWindowLayoutType(1003);
        }
    }

    public d a() {
        Activity activity;
        if (!isShowing() && (activity = this.f) != null) {
            final View decorView = activity.getWindow().getDecorView();
            decorView.postDelayed(new Runnable(this, decorView) { // from class: com.xunmeng.pinduoduo.app_lego.v8.e

                /* renamed from: a  reason: collision with root package name */
                private final d f7528a;
                private final View b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7528a.e(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7528a = this;
                    this.b = decorView;
                }
            }, 0L);
        }
        return this;
    }

    public void b(a aVar) {
        this.h = aVar;
    }

    public int c() {
        return this.m;
    }
}
