package com.xunmeng.pinduoduo.wallet.common.keyboard;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.av_converter.controller.VideoCompressConfig;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.widget.pay.SafetyPayNumberView;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WalletKeyboardView extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25550a;
    protected i b;
    protected View c;
    protected SafetyPayNumberView d;
    protected View e;
    protected View f;
    protected final List<SafetyPayNumberView> g;
    private boolean t;

    public WalletKeyboardView(Context context) {
        this(context, null);
    }

    public WalletKeyboardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void u(View view, boolean z) {
        ConstraintLayout.LayoutParams layoutParams;
        String str;
        if (!com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, this, f25550a, false, 23976).f1422a && view != null && (layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams()) != null) {
            if (z) {
                str = "9:2";
            } else {
                str = "5:2";
            }
            layoutParams.dimensionRatio = str;
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
        if (r1 != 2) goto L16;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r6
            com.android.efix.a r3 = com.xunmeng.pinduoduo.wallet.common.keyboard.WalletKeyboardView.f25550a
            r4 = 23991(0x5db7, float:3.3619E-41)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r5, r3, r2, r4)
            boolean r3 = r1.f1422a
            if (r3 == 0) goto L1b
            java.lang.Object r6 = r1.b
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            return r6
        L1b:
            boolean r1 = r5.t
            if (r1 == 0) goto L38
            int r1 = r6.getAction()
            android.view.ViewParent r3 = r5.getParent()
            if (r3 == 0) goto L38
            if (r1 == 0) goto L35
            if (r1 == r0) goto L31
            r2 = 2
            if (r1 == r2) goto L35
            goto L38
        L31:
            r3.requestDisallowInterceptTouchEvent(r2)
            goto L38
        L35:
            r3.requestDisallowInterceptTouchEvent(r0)
        L38:
            boolean r6 = super.dispatchTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.wallet.common.keyboard.WalletKeyboardView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public void h(int i) {
        int i2;
        int i3 = 0;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f25550a, false, 23972).f1422a) {
            return;
        }
        View view = this.c;
        if (view != null) {
            if (2 == i) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i2);
        }
        SafetyPayNumberView safetyPayNumberView = this.d;
        if (safetyPayNumberView != null) {
            if (3 != i) {
                i3 = 8;
            }
            safetyPayNumberView.setVisibility(i3);
        }
    }

    public void i(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f25550a, false, 23973).f1422a || !com.xunmeng.pinduoduo.wallet.common.util.o.h()) {
            return;
        }
        Logger.logI("DDPay.WalletKeyboardView", "[updateSize] " + z, "0");
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.g);
        while (V.hasNext()) {
            u((View) V.next(), z);
        }
        u(this.d, z);
        u(this.c, z);
        u(this.f, z);
    }

    public void j(boolean z) {
        View view;
        int i = 0;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f25550a, false, 23977).f1422a && (view = this.e) != null) {
            if (!z) {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
    }

    public void k(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f25550a, false, 23982).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.g);
        while (V.hasNext()) {
            SafetyPayNumberView safetyPayNumberView = (SafetyPayNumberView) V.next();
            if (safetyPayNumberView != null) {
                safetyPayNumberView.f(z);
            }
        }
        SafetyPayNumberView safetyPayNumberView2 = this.d;
        if (safetyPayNumberView2 != null) {
            safetyPayNumberView2.f(z);
        }
    }

    public void l() {
        if (com.android.efix.d.c(new Object[0], this, f25550a, false, 23983).f1422a) {
            return;
        }
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c0930, (ViewGroup) this, true);
        m(R.id.pdd_res_0x7f09039a, "0");
        m(R.id.pdd_res_0x7f09039b, "1");
        m(R.id.pdd_res_0x7f09039c, "2");
        m(R.id.pdd_res_0x7f09039d, GalerieService.APPID_C);
        m(R.id.pdd_res_0x7f09039e, "4");
        m(R.id.pdd_res_0x7f09039f, "5");
        m(R.id.pdd_res_0x7f0903a0, "6");
        m(R.id.pdd_res_0x7f0903a1, "7");
        m(R.id.pdd_res_0x7f0903a2, "8");
        m(R.id.pdd_res_0x7f0903a3, "9");
        View findViewById = inflate.findViewById(R.id.pdd_res_0x7f091ccf);
        this.f = findViewById;
        o(findViewById);
        p(inflate.findViewById(R.id.pdd_res_0x7f091ce7));
        View findViewById2 = inflate.findViewById(R.id.pdd_res_0x7f091cea);
        this.c = findViewById2;
        n(findViewById2, VideoCompressConfig.EXTRA_FLAG);
        SafetyPayNumberView safetyPayNumberView = (SafetyPayNumberView) inflate.findViewById(R.id.pdd_res_0x7f091cd6);
        this.d = safetyPayNumberView;
        n(safetyPayNumberView, ".");
        this.e = inflate.findViewById(R.id.pdd_res_0x7f091ce7);
        i(m.f25570a);
    }

    public void m(int i, String str) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f25550a, false, 23984).f1422a) {
            return;
        }
        SafetyPayNumberView safetyPayNumberView = (SafetyPayNumberView) findViewById(i);
        this.g.add(safetyPayNumberView);
        n(safetyPayNumberView, str);
    }

    public void n(View view, final String str) {
        if (!com.android.efix.d.c(new Object[]{view, str}, this, f25550a, false, 23985).f1422a && view != null) {
            view.setOnClickListener(new View.OnClickListener(this, str) { // from class: com.xunmeng.pinduoduo.wallet.common.keyboard.e

                /* renamed from: a  reason: collision with root package name */
                private final WalletKeyboardView f25565a;
                private final String b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f25565a.s(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25565a = this;
                    this.b = str;
                }
            });
        }
    }

    public void o(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, f25550a, false, 23986).f1422a && view != null) {
            view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.keyboard.f

                /* renamed from: a  reason: collision with root package name */
                private final WalletKeyboardView f25566a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f25566a.r(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25566a = this;
                }
            });
        }
    }

    public void p(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, f25550a, false, 23990).f1422a && view != null) {
            view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.keyboard.g

                /* renamed from: a  reason: collision with root package name */
                private final WalletKeyboardView f25567a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f25567a.q(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25567a = this;
                }
            });
        }
    }

    public WalletKeyboardView(Context context, AttributeSet attributeSet, int i) {
        super(new ContextThemeWrapper(context, (int) R.style.pdd_res_0x7f110293), attributeSet, i);
        this.g = new LinkedList();
        l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(View view) {
        i iVar = this.b;
        if (iVar != null) {
            iVar.s();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(View view) {
        i iVar = this.b;
        if (iVar != null) {
            iVar.r();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(String str, View view) {
        i iVar = this.b;
        if (iVar != null) {
            iVar.q(str);
        }
    }

    public void setCallback(i iVar) {
        this.b = iVar;
    }

    public void setNoDispatch(boolean z) {
        this.t = z;
    }
}
