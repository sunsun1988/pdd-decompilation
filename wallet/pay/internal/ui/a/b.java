package com.xunmeng.pinduoduo.wallet.pay.internal.ui.a;

import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.support.v4.app.Fragment;
import android.support.v7.widget.SwitchCompat;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayCombineInfo;
import com.xunmeng.pinduoduo.widget.pay.SafetyPayNumberView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends com.xunmeng.pinduoduo.wallet.pay.internal.ui.a.a<PayCombineInfo> {
    public SafetyPayNumberView d;
    public Boolean e;
    public boolean f;
    public final a g;
    private View n;
    private TextView o;
    private SwitchCompat p;
    private final int q;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void c(boolean z);
    }

    public void i(PayCombineInfo payCombineInfo) {
        int i;
        if (payCombineInfo == null) {
            c(this.n, false);
        } else if (payCombineInfo.getIsSupportCombine() && !payCombineInfo.forbidShowCombineEntityValue) {
            c(this.n, true);
            String str = payCombineInfo.shouldBalance;
            if (!TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, com.xunmeng.pinduoduo.wallet.common.a.b.a(ImString.getString(R.string.wallet_pay_balance_desc, str), this.o.getContext()));
                this.o.setVisibility(0);
                SafetyPayNumberView safetyPayNumberView = this.d;
                if (payCombineInfo.outShowBalanceNewStyle) {
                    i = R.string.wallet_pay_balance_cost_variant;
                } else if (payCombineInfo.combineNewStyle) {
                    i = R.string.wallet_pay_balance_cost_new;
                } else {
                    i = R.string.wallet_pay_balance_cost;
                }
                safetyPayNumberView.setText(ImString.getString(i, str));
            } else {
                this.o.setVisibility(4);
            }
            this.d.post(new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.a.c

                /* renamed from: a  reason: collision with root package name */
                private final b f25879a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25879a.m();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25879a = this;
                }
            });
        } else {
            c(this.n, false);
        }
    }

    private void r(int i, int i2, int i3, int i4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setSize(i, i2);
        float f = i3;
        gradientDrawable.setCornerRadius(f);
        gradientDrawable.setColor(-1);
        gradientDrawable.setStroke(i4, com.xunmeng.pinduoduo.aop_defensor.h.a("#4bd763"));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setSize(i, i2);
        gradientDrawable2.setCornerRadius(f);
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setStroke(i4, com.xunmeng.pinduoduo.aop_defensor.h.a("#e5e5e6"));
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setSize(ScreenUtil.dip2px(32.0f), i2);
        gradientDrawable3.setCornerRadius(f);
        gradientDrawable3.setColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#4bd763"));
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setSize(ScreenUtil.dip2px(32.0f), i2);
        gradientDrawable4.setCornerRadius(f);
        gradientDrawable4.setColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#E9E9EA"));
        gradientDrawable4.setStroke(i4, com.xunmeng.pinduoduo.aop_defensor.h.a("#e5e5e6"));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842912}, gradientDrawable);
        stateListDrawable.addState(new int[0], gradientDrawable2);
        this.p.setThumbDrawable(stateListDrawable);
        StateListDrawable stateListDrawable2 = new StateListDrawable();
        stateListDrawable2.addState(new int[]{16842912}, gradientDrawable3);
        stateListDrawable2.addState(new int[0], gradientDrawable4);
        this.p.setTrackDrawable(stateListDrawable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m() {
        int dip2px = ScreenUtil.dip2px(20.0f);
        int right = this.d.getRight() - this.o.getLeft();
        TextPaint paint = this.d.getPaint();
        CharSequence text = this.o.getText();
        CharSequence text2 = this.d.getText();
        int i = 0;
        this.f = false;
        if (!TextUtils.isEmpty(text2) && !TextUtils.isEmpty(text)) {
            int i2 = 14;
            while (true) {
                if (i2 < 11) {
                    break;
                } else if (right - ((int) Math.ceil(paint.measureText(text, 0, com.xunmeng.pinduoduo.aop_defensor.l.t(text)) + paint.measureText(text2, 0, com.xunmeng.pinduoduo.aop_defensor.l.t(text2)))) >= dip2px) {
                    this.f = true;
                    break;
                } else {
                    float f = i2 - 1;
                    this.o.setTextSize(1, f);
                    this.d.setTextSize(1, f);
                    i2--;
                }
            }
            if (!this.f) {
                this.o.setTextSize(1, 14.0f);
            }
        }
        this.d.setVisibility((this.f && p.g(this.e)) ? 4 : 4);
    }

    public boolean k() {
        if (this.n.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public boolean l() {
        return this.p.isChecked();
    }

    public b(Fragment fragment, a aVar) {
        super(fragment);
        this.q = 14;
        this.g = aVar;
    }

    public void h(View view) {
        this.n = view.findViewById(R.id.pdd_res_0x7f090cce);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f090312);
        this.p = (SwitchCompat) view.findViewById(R.id.pdd_res_0x7f090313);
        SafetyPayNumberView safetyPayNumberView = (SafetyPayNumberView) view.findViewById(R.id.pdd_res_0x7f090311);
        this.d = safetyPayNumberView;
        safetyPayNumberView.setTextSize(1, 14.0f);
        this.o.setTextSize(1, 14.0f);
        r(ScreenUtil.dip2px(18.0f), ScreenUtil.dip2px(18.0f), ScreenUtil.dip2px(9.0f), ScreenUtil.dip2px(0.5f));
        this.p.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.a.b.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i;
                if (p.g(b.this.e) != z && b.this.g != null) {
                    b.this.e = Boolean.valueOf(z);
                    SafetyPayNumberView safetyPayNumberView2 = b.this.d;
                    if (z && b.this.f) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    safetyPayNumberView2.setVisibility(i);
                    b.this.g.c(p.g(b.this.e));
                }
            }
        });
    }

    public void j(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        this.e = valueOf;
        this.p.setChecked(p.g(valueOf));
    }
}
