package com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.fragment.ComponentFragment;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.component.IComponent;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class PopLayerDialogFragment extends ComponentFragment implements DialogInterface.OnDismissListener {
    private Animation g;
    private Animation h;
    android.support.v7.app.e k;
    boolean l;
    boolean m;
    boolean n;
    int i = 0;
    int j = 0;

    /* renamed from: a  reason: collision with root package name */
    private boolean f10501a = false;
    private boolean e = true;

    protected abstract IComponent f();

    public void q() {
        r(false);
    }

    public void t(android.support.v7.app.e eVar, int i) {
        if (i != 1 && i != 2) {
            if (i == 3) {
                m.b.a(eVar).g(m.f10530a).f(d.f10521a);
            } else {
                return;
            }
        }
        m.b.a(eVar).f(e.f10522a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void y(Window window) {
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.setStatusBarColor(16777215);
    }

    public void o(Context context, FragmentManager fragmentManager, String str) {
        if (fragmentManager != null && !fragmentManager.isStateSaved()) {
            this.m = false;
            this.n = true;
            FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
            beginTransaction.add(this, str);
            beginTransaction.commit();
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (!this.l) {
            r(true);
        }
    }

    public void p() {
        if (this.f10501a) {
            return;
        }
        this.f10501a = true;
        if (this.e) {
            getView().startAnimation(this.h);
            this.h.setAnimationListener(new Animation.AnimationListener() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.PopLayerDialogFragment.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    PopLayerDialogFragment.this.q();
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
            return;
        }
        q();
    }

    void r(boolean z) {
        if (!this.m) {
            this.m = true;
            this.n = false;
            android.support.v7.app.e eVar = this.k;
            if (eVar != null) {
                eVar.dismiss();
            }
            this.l = true;
            FragmentTransaction fragmentTransaction = (FragmentTransaction) m.b.a(getFragmentManager()).g(l.f10529a).b();
            if (fragmentTransaction != null) {
                fragmentTransaction.remove(this);
                if (z) {
                    fragmentTransaction.commitAllowingStateLoss();
                } else {
                    fragmentTransaction.commit();
                }
            }
        }
    }

    public android.support.v7.app.e s(Bundle bundle) {
        android.support.v7.app.e eVar = new android.support.v7.app.e(getContext(), this.j);
        com.xunmeng.pinduoduo.router.h.a.c("android.support.v7.app.AppCompatDialog");
        return eVar;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        final View view = getView();
        if (view != null && view.getParent() == null) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.k, new com.xunmeng.pinduoduo.chat.api.foundation.c(view) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.b

                /* renamed from: a  reason: collision with root package name */
                private final View f10519a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((android.support.v7.app.e) obj).setContentView(this.f10519a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10519a = view;
                }
            });
        } else {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072VZ", "0");
        }
        final FragmentActivity activity = getActivity();
        if (activity != null) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.k, new com.xunmeng.pinduoduo.chat.api.foundation.c(activity) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.c

                /* renamed from: a  reason: collision with root package name */
                private final Activity f10520a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((android.support.v7.app.e) obj).setOwnerActivity(this.f10520a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10520a = activity;
                }
            });
        }
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.k, new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.f

            /* renamed from: a  reason: collision with root package name */
            private final PopLayerDialogFragment f10523a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10523a.z((android.support.v7.app.e) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10523a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (!this.n) {
            this.m = false;
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.i = 1;
        this.j = R.style.pdd_res_0x7f110223;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        android.support.v7.app.e eVar = this.k;
        if (eVar != null) {
            this.l = true;
            eVar.dismiss();
            this.k = null;
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDetach() {
        super.onDetach();
        if (!this.n && !this.m) {
            this.m = true;
        }
    }

    @Override // android.support.v4.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        android.support.v7.app.e s = s(bundle);
        this.k = s;
        t(s, this.i);
        return super.onGetLayoutInflater(bundle);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (Build.VERSION.SDK_INT >= 21) {
            m.b.a(this.k).g(g.f10524a).f(h.f10525a);
        }
        m.b.a(this.k).g(i.f10526a).f(j.f10527a);
        View view = getView();
        if (view != null) {
            view.setFocusableInTouchMode(true);
            view.requestFocus();
            view.setOnKeyListener(new View.OnKeyListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.k

                /* renamed from: a  reason: collision with root package name */
                private final PopLayerDialogFragment f10528a;

                @Override // android.view.View.OnKeyListener
                public boolean onKey(View view2, int i, KeyEvent keyEvent) {
                    return this.f10528a.w(view2, i, keyEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10528a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        android.support.v7.app.e eVar = this.k;
        if (eVar != null) {
            this.l = false;
            eVar.show();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        android.support.v7.app.e eVar = this.k;
        if (eVar != null) {
            eVar.hide();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        getLifecycle().a(f());
        this.g = AnimationUtils.loadAnimation(getContext(), R.anim.pdd_res_0x7f0100a1);
        this.h = AnimationUtils.loadAnimation(getContext(), R.anim.pdd_res_0x7f0100a4);
        if (getArguments() != null) {
            this.e = !TextUtils.equals(getArguments().getString("animation"), "no");
        }
        if (this.e) {
            f().getUIView().startAnimation(this.g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean w(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i == 4) {
            if (!f().dispatchEvent(Event.obtain("popup_container_back_press", null))) {
                p();
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z(android.support.v7.app.e eVar) {
        eVar.setOnDismissListener(this);
    }
}
