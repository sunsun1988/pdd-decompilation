package com.xunmeng.pinduoduo.wallet.common.widget.dialog;

import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.wallet.common.keyboard.m;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class BaseDialogFragment extends DialogFragment {
    protected Context g;
    protected Activity h;
    protected View i;
    protected Animator.AnimatorListener j;
    protected boolean k = true;
    protected float l = 1.0f;

    public abstract View b(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle);

    private void a(Window window) {
        if (Build.VERSION.SDK_INT >= 21) {
            window.clearFlags(67108864);
            int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
            if (Build.VERSION.SDK_INT >= 23) {
                systemUiVisibility |= 8192;
            }
            window.getDecorView().setSystemUiVisibility(systemUiVisibility | 1024);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        } else if (Build.VERSION.SDK_INT >= 19) {
            window.addFlags(67108864);
        }
    }

    private void e(final View view, final boolean z) {
        if (view == null) {
            return;
        }
        view.post(new Runnable(this, view, z) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.dialog.b

            /* renamed from: a  reason: collision with root package name */
            private final BaseDialogFragment f25678a;
            private final View b;
            private final boolean c;

            @Override // java.lang.Runnable
            public void run() {
                this.f25678a.q(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25678a = this;
                this.b = view;
                this.c = z;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void d() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075J4", "0");
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.h == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075IN", "0");
            return super.onCreateDialog(bundle);
        }
        o oVar = new o(this.h, getTheme()) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment.1
            {
                com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
            }

            @Override // android.app.Dialog
            public void onBackPressed() {
                BaseDialogFragment.this.m();
            }
        };
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment$1");
        oVar.setOnShowListener(new DialogInterface.OnShowListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.dialog.a

            /* renamed from: a  reason: collision with root package name */
            private final BaseDialogFragment f25677a;

            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                this.f25677a.r(dialogInterface);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25677a = this;
            }
        });
        return oVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void p() {
        if (this.k) {
            e(c(), true);
            e(o(), false);
            this.k = false;
        }
    }

    public boolean n() {
        Dialog dialog = getDialog();
        if (isAdded() && dialog != null && dialog.isShowing()) {
            return true;
        }
        return false;
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.g = context;
        if (context instanceof Activity) {
            this.h = (Activity) context;
        }
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.pdd_res_0x7f110296);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().requestWindowFeature(1);
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.pdd_res_0x7f060089);
            a(window);
        }
        getDialog().setCanceledOnTouchOutside(false);
        View b = b(layoutInflater, viewGroup, bundle);
        this.i = b;
        return b;
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        super.onViewCreated(view, bundle);
        View c = c();
        if (c != null) {
            c.setAlpha(0.0f);
            c.setScaleX(this.l * 0.9f);
            c.setScaleY(this.l * 0.9f);
        }
        View o = o();
        if (o != null) {
            o.setAlpha(0.0f);
            o.setScaleX(this.l * 0.9f);
            o.setScaleY(this.l * 0.9f);
        }
        int displayWidth = ScreenUtil.getDisplayWidth(getContext());
        int displayHeight = ScreenUtil.getDisplayHeight(getContext());
        Logger.logI("DDPay.BaseDialogFragment", "[onCreate] width = " + displayWidth + " height = " + displayHeight, "0");
        if (displayWidth > 0 && displayHeight > 0 && displayHeight * 0.75f < displayWidth) {
            z = true;
        } else {
            z = false;
        }
        m.f25570a = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(View view, boolean z) {
        Animator.AnimatorListener animatorListener;
        ViewPropertyAnimator duration = view.animate().alpha(1.0f).scaleX(this.l).scaleY(this.l).setDuration(150L);
        if (z) {
            animatorListener = this.j;
        } else {
            animatorListener = null;
        }
        duration.setListener(animatorListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(DialogInterface dialogInterface) {
        p();
    }

    protected View c() {
        return null;
    }

    protected void m() {
        d();
    }

    protected View o() {
        return null;
    }
}
