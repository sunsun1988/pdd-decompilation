package com.xunmeng.pinduoduo.wallet.pay.internal.ui;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.wallet.common.util.q;
import com.xunmeng.pinduoduo.wallet.common.widget.loading.PayLoadingView;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j extends o {
    private static WeakReference<j> l;
    private PayLoadingView m;
    private TextView n;
    private Runnable o;

    public static j g(Context context) {
        return h(context, true, null);
    }

    public static j e() {
        j jVar;
        WeakReference<j> weakReference = l;
        if (weakReference != null && weakReference.get() != null && (jVar = l.get()) != null && jVar.isShowing()) {
            return jVar;
        }
        return null;
    }

    public static void f() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075P5", "0");
        j e = e();
        if (e != null) {
            e.k();
        }
    }

    private void p(String str) {
        if (this.n != null && !TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, str);
        }
    }

    public void a(boolean z) {
        if (z) {
            q.b("DDPay.WalletLoadingDialog#dismissLoading", this.o, 500L);
        } else {
            k();
        }
    }

    /* renamed from: c */
    public void k() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075NG", "0");
        if (isShowing()) {
            dismiss();
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Oj", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(DialogInterface dialogInterface) {
        WeakReference<j> weakReference = l;
        if (weakReference != null && weakReference.get() == this) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Rq", "0");
            l = null;
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075S4", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(DialogInterface dialogInterface) {
        l = new WeakReference<>(this);
    }

    public j(Context context) {
        this(context, R.style.pdd_res_0x7f110299);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.wallet.pay.internal.ui.a_6");
    }

    public j(Context context, int i) {
        super(context, i);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.o = new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.k

            /* renamed from: a  reason: collision with root package name */
            private final j f25891a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25891a.k();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25891a = this;
            }
        };
        setOnShowListener(new DialogInterface.OnShowListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.l

            /* renamed from: a  reason: collision with root package name */
            private final j f25892a;

            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                this.f25892a.j(dialogInterface);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25892a = this;
            }
        });
        setOnDismissListener(new DialogInterface.OnDismissListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.m

            /* renamed from: a  reason: collision with root package name */
            private final j f25893a;

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                this.f25893a.i(dialogInterface);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25893a = this;
            }
        });
        if (context instanceof LifecycleOwner) {
            ((LifecycleOwner) context).getLifecycle().a(new DefaultLifecycleObserver() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.WalletLoadingDialog$1
                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onDestroy(LifecycleOwner lifecycleOwner) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ne", "0");
                    j.this.k();
                }

                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onCreate(LifecycleOwner lifecycleOwner) {
                    android.arch.lifecycle.c.a(this, lifecycleOwner);
                }

                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onPause(LifecycleOwner lifecycleOwner) {
                    android.arch.lifecycle.c.d(this, lifecycleOwner);
                }

                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onResume(LifecycleOwner lifecycleOwner) {
                    android.arch.lifecycle.c.c(this, lifecycleOwner);
                }

                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onStart(LifecycleOwner lifecycleOwner) {
                    android.arch.lifecycle.c.b(this, lifecycleOwner);
                }

                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onStop(LifecycleOwner lifecycleOwner) {
                    android.arch.lifecycle.c.e(this, lifecycleOwner);
                }
            });
        }
    }

    public static boolean d() {
        if (e() != null) {
            return true;
        }
        return false;
    }

    public static j h(Context context, boolean z, String str) {
        j e = e();
        if (z && e != null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075PV", "0");
            e.b(str);
            return e;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075QI", "0");
        j jVar = new j(context);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.wallet.pay.internal.ui.a_6");
        jVar.show();
        jVar.p(str);
        return jVar;
    }

    public void b(String str) {
        p(str);
        q.c(this.o);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PayLoadingView payLoadingView = new PayLoadingView(getContext());
        this.m = payLoadingView;
        setContentView(payLoadingView);
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        this.n = (TextView) this.m.findViewById(R.id.pdd_res_0x7f09195e);
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        PayLoadingView payLoadingView = this.m;
        if (payLoadingView != null) {
            payLoadingView.o();
        }
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        PayLoadingView payLoadingView = this.m;
        if (payLoadingView != null) {
            payLoadingView.p();
        }
    }
}
