package com.xunmeng.pinduoduo.web.meepo.extension;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import mecox.webkit.WebChromeClient;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    public WebChromeClient.CustomViewCallback f26033a;
    private FrameLayout e;
    private boolean f = false;
    private final Page g;

    public void b(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        if (!i()) {
            return;
        }
        try {
            this.f26033a = customViewCallback;
            if (this.e == null) {
                FrameLayout frameLayout = new FrameLayout(this.g.m());
                this.e = frameLayout;
                frameLayout.setBackgroundColor(-16777216);
            }
            if (this.e.getParent() != null && (this.e.getParent() instanceof ViewGroup)) {
                ((ViewGroup) this.e.getParent()).removeView(this.e);
            }
            PLog.logI("Web.FullScreenCustomViewProcessor", "onShowCustomView : " + view, "0");
            this.e.addView(view, new FrameLayout.LayoutParams(-2, -2, 17));
            this.g.n().getWindow().addContentView(this.e, new FrameLayout.LayoutParams(-1, -1, 17));
            this.e.setAlpha(0.0f);
            this.e.animate().alpha(1.0f).setDuration(200L).setInterpolator(new AccelerateInterpolator()).setListener(null).start();
            this.g.w().a("SUPPORT_SWIPE_BACK", false);
        } catch (Throwable th) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075W8\u0005\u0007%s", "0", Log.getStackTraceString(th));
            this.f = true;
        }
    }

    public void c() {
        if (!i()) {
            return;
        }
        try {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075W9", "0");
            final FrameLayout frameLayout = this.e;
            final ViewParent parent = frameLayout.getParent();
            if (frameLayout != null && (parent instanceof ViewGroup)) {
                frameLayout.animate().alpha(0.0f).setDuration(200L).setInterpolator(new AccelerateInterpolator()).setListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.web.meepo.extension.t.1
                    private void d(ViewGroup viewGroup, FrameLayout frameLayout2) {
                        viewGroup.removeView(frameLayout2);
                        frameLayout2.removeAllViews();
                        if (t.this.f26033a != null) {
                            t.this.f26033a.onCustomViewHidden();
                            t.this.f26033a = null;
                        }
                        frameLayout2.animate().setListener(null);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        super.onAnimationCancel(animator);
                        d((ViewGroup) parent, frameLayout);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        d((ViewGroup) parent, frameLayout);
                    }
                }).start();
            }
            this.g.w().a("SUPPORT_SWIPE_BACK", true);
        } catch (Throwable th) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075Wa\u0005\u0007%s", "0", Log.getStackTraceString(th));
            this.f = true;
        }
    }

    public t(Page page) {
        if (page != null) {
            this.g = page;
            if (page instanceof com.xunmeng.pinduoduo.web.meepo.ui.j) {
                ((com.xunmeng.pinduoduo.web.meepo.ui.j) page).ac(new com.xunmeng.pinduoduo.web.meepo.ui.a(this) { // from class: com.xunmeng.pinduoduo.web.meepo.extension.u
                    private final t b;

                    @Override // com.xunmeng.pinduoduo.web.meepo.ui.a
                    public boolean a() {
                        return this.b.d();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
                return;
            }
            return;
        }
        throw new IllegalArgumentException("page can not be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public boolean d() {
        if (!i()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075Wb", "0");
            return false;
        }
        FrameLayout frameLayout = this.e;
        if (frameLayout == null || frameLayout.getParent() == null) {
            return false;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075WE", "0");
        return true;
    }

    private boolean i() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("web.custom_view_disable_4660", false)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075WF", "0");
            return false;
        } else if (this.f) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075WG", "0");
            return false;
        } else {
            return true;
        }
    }
}
