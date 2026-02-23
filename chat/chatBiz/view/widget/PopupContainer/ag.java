package com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.item.PopupComponent;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ag {

    /* renamed from: a  reason: collision with root package name */
    public ArrayList<PopupComponent<? extends BaseProps, ?, ?, ?>> f10511a = new ArrayList<>();
    private Context j;
    private FrameLayout k;
    private ArrayList<Runnable> l;

    private void m(PopupComponent<? extends BaseProps, ?, ?, ?> popupComponent, BaseProps baseProps, boolean z) {
        if (popupComponent == null) {
            return;
        }
        this.f10511a.add(popupComponent);
        popupComponent.onComponentCreate(this.j, b(), baseProps);
        ((com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.item.a) popupComponent.getPresenter()).z = this;
        popupComponent.addComponentEventListener(new com.xunmeng.pinduoduo.chat.foundation.baseComponent.e(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.ah

            /* renamed from: a  reason: collision with root package name */
            private final ag f10513a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
            public boolean handleEvent(Event event) {
                return this.f10513a.i(event);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10513a = this;
            }
        });
        View uIView = popupComponent.getUIView();
        FrameLayout frameLayout = (FrameLayout) b();
        if (z) {
            ObjectAnimator.ofFloat(uIView, "translationX", ScreenUtil.getDisplayWidth(this.j), 0.0f).setDuration(250L).start();
        }
        frameLayout.addView(uIView, new FrameLayout.LayoutParams(-1, -1));
    }

    private void n() {
        ArrayList<Runnable> arrayList = this.l;
        if (arrayList != null) {
            Iterator W = com.xunmeng.pinduoduo.aop_defensor.l.W(arrayList);
            while (W.hasNext()) {
                ((Runnable) W.next()).run();
            }
        }
        Iterator W2 = com.xunmeng.pinduoduo.aop_defensor.l.W(this.f10511a);
        while (W2.hasNext()) {
            PopupComponent popupComponent = (PopupComponent) W2.next();
            if (popupComponent != null) {
                popupComponent.onComponentDestroy();
            }
        }
    }

    public void c(Runnable runnable) {
        if (this.l == null) {
            this.l = new ArrayList<>();
        }
        this.l.add(runnable);
    }

    public PopupComponent<? extends BaseProps, ?, ?, ?> f() {
        ArrayList<PopupComponent<? extends BaseProps, ?, ?, ?>> arrayList = this.f10511a;
        return (PopupComponent) com.xunmeng.pinduoduo.aop_defensor.l.z(arrayList, com.xunmeng.pinduoduo.aop_defensor.l.v(arrayList) - 1);
    }

    public int g() {
        ArrayList<PopupComponent<? extends BaseProps, ?, ?, ?>> arrayList = this.f10511a;
        if (arrayList == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.v(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean i(Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("common_dialog_close_click", event.name)) {
            n();
            return true;
        }
        return true;
    }

    public ag(Context context, PopupComponent<? extends BaseProps, ?, ?, ?> popupComponent, BaseProps baseProps) {
        this.j = context;
        this.k = new FrameLayout(context);
        m(popupComponent, baseProps, false);
    }

    public void e(boolean z) {
        final FrameLayout frameLayout = (FrameLayout) b();
        if (frameLayout.getChildCount() == 0) {
            return;
        }
        final int v = com.xunmeng.pinduoduo.aop_defensor.l.v(this.f10511a) - 1;
        final PopupComponent popupComponent = (PopupComponent) com.xunmeng.pinduoduo.aop_defensor.l.z(this.f10511a, v);
        final View uIView = popupComponent.getUIView();
        if (com.xunmeng.pinduoduo.aop_defensor.l.v(this.f10511a) < 2) {
            n();
            return;
        }
        if (z) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(uIView, "translationX", 0.0f, ScreenUtil.getDisplayWidth(this.j));
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.ag.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    frameLayout.removeView(uIView);
                    popupComponent.onComponentDestroy();
                    if (com.xunmeng.pinduoduo.aop_defensor.l.v(ag.this.f10511a) > v) {
                        ag.this.f10511a.remove(v);
                    }
                }
            });
            ofFloat.setDuration(250L).start();
        } else {
            frameLayout.removeView(uIView);
            popupComponent.onComponentDestroy();
            this.f10511a.remove(v);
        }
        h();
    }

    public void h() {
        PopupComponent<? extends BaseProps, ?, ?, ?> f = f();
        if (f != null) {
            f.onComponentResume();
        }
    }

    public void d(PopupComponent<? extends BaseProps, ?, ?, ?> popupComponent, BaseProps baseProps, boolean z) {
        m(popupComponent, baseProps, z);
    }

    public View b() {
        return this.k;
    }
}
