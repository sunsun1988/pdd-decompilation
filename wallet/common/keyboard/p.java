package com.xunmeng.pinduoduo.wallet.common.keyboard;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Window;
import android.widget.FrameLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class p extends com.xunmeng.pinduoduo.aop_defensor.o implements ComponentCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public i f25572a;
    private o f;
    private WalletKeyboardView g;
    private final boolean h;
    private boolean i;

    public p(Context context) {
        this(context, false);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.wallet.common.keyboard.f_0");
    }

    private void j() {
        WalletKeyboardView walletKeyboardView = this.g;
        if (walletKeyboardView != null) {
            walletKeyboardView.h(this.f.f25571a);
            this.g.setCallback(this.f25572a);
            this.g.j(this.f.c);
            this.g.k(this.f.b);
        }
    }

    protected WalletKeyboardView b() {
        return new WalletKeyboardView(getContext());
    }

    public void c(o oVar) {
        this.f = oVar;
        show();
    }

    public void d(o oVar) {
        this.f = oVar;
        j();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        WalletKeyboardView walletKeyboardView;
        boolean z;
        float f = configuration.screenWidthDp;
        float f2 = configuration.screenHeightDp;
        Logger.logI("DDPay.WalletKeyboardDialog", "width = " + f + " height = " + f2, "0");
        if (f > 0.0f && f2 > 0.0f && (walletKeyboardView = this.g) != null) {
            double d = f2;
            Double.isNaN(d);
            if (d * 0.75d < f) {
                z = true;
            } else {
                z = false;
            }
            walletKeyboardView.i(z);
            m.d(z);
        }
    }

    public p(Context context, int i, boolean z) {
        super(context, i);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.f = new o();
        this.i = com.xunmeng.pinduoduo.wallet.common.util.o.i();
        this.h = z;
        setOnShowListener(new DialogInterface.OnShowListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.keyboard.q

            /* renamed from: a  reason: collision with root package name */
            private final p f25573a;

            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                this.f25573a.e(dialogInterface);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25573a = this;
            }
        });
    }

    public p(Context context, boolean z) {
        this(context, R.style.pdd_res_0x7f110293, z);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.wallet.common.keyboard.f_0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(DialogInterface dialogInterface) {
        WalletKeyboardView walletKeyboardView;
        j();
        i iVar = this.f25572a;
        if (iVar != null && (walletKeyboardView = this.g) != null) {
            iVar.o(walletKeyboardView.getHeight());
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.addFlags(8);
            window.clearFlags(131072);
            if (this.h) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075GB", "0");
                window.addFlags(8192);
            }
        }
        if (this.i) {
            NewBaseApplication.getContext().registerComponentCallbacks(this);
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.pdd_res_0x7f0c0914);
        WalletKeyboardView b = b();
        this.g = b;
        ((FrameLayout) findViewById(R.id.pdd_res_0x7f090cba)).addView(b);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.i) {
            NewBaseApplication.getContext().unregisterComponentCallbacks(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public final void show() {
        try {
            super.show();
        } catch (Exception e) {
            Logger.e("DDPay.WalletKeyboardDialog", e);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }
}
