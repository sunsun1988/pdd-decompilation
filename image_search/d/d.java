package com.xunmeng.pinduoduo.image_search.d;

import android.support.v7.widget.AppCompatTextView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.xunmeng.android_ui.j;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public final class d extends j {
    private final AppCompatTextView J;

    /* renamed from: a  reason: collision with root package name */
    public LinearLayout f16425a;
    public LinearLayout b;
    private int f;
    private int g;

    @Override // com.xunmeng.android_ui.j
    public void bindPriceInfo() {
        AppCompatTextView appCompatTextView = this.J;
        if (appCompatTextView != null) {
            appCompatTextView.setText(ImString.getString((int) R.string.android_ui_after_coupon_price_info));
        }
    }

    public void d(boolean z) {
        AppCompatTextView appCompatTextView = this.J;
        if (appCompatTextView != null) {
            if (z) {
                appCompatTextView.setVisibility(0);
                this.J.setText(ImString.getString((int) R.string.android_ui_after_coupon_price_info));
                return;
            }
            appCompatTextView.setVisibility(8);
            this.J.setText(com.pushsdk.a.d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(java.util.List<java.lang.String> r10, boolean r11) {
        /*
            r9 = this;
            android.widget.LinearLayout r0 = r9.f16425a
            if (r0 != 0) goto L5
            return
        L5:
            r0 = 8
            if (r10 == 0) goto L6d
            int r1 = com.xunmeng.pinduoduo.aop_defensor.l.u(r10)
            if (r1 != 0) goto L10
            goto L6d
        L10:
            android.widget.LinearLayout r11 = r9.f16425a
            r1 = 0
            r11.setVisibility(r1)
            android.widget.LinearLayout r11 = r9.f16425a
            int r11 = r11.getChildCount()
            r2 = 0
            r3 = 0
        L1e:
            if (r2 >= r11) goto L75
            android.widget.LinearLayout r4 = r9.f16425a
            android.view.View r4 = r4.getChildAt(r2)
            android.support.v7.widget.AppCompatTextView r4 = (android.support.v7.widget.AppCompatTextView) r4
            int r5 = com.xunmeng.pinduoduo.aop_defensor.l.u(r10)
            if (r2 >= r5) goto L67
            java.lang.Object r5 = com.xunmeng.pinduoduo.aop_defensor.l.y(r10, r2)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L38
            java.lang.String r5 = ""
        L38:
            int r6 = com.xunmeng.pinduoduo.business_ui.a.a.l
            r7 = 2
            r8 = 1
            if (r2 != r8) goto L46
            int r6 = com.xunmeng.pinduoduo.business_ui.a.a.l
            int r6 = r6 * 2
            int r7 = com.xunmeng.pinduoduo.business_ui.a.a.d
        L44:
            int r6 = r6 + r7
            goto L4d
        L46:
            if (r2 != r7) goto L4d
            int r6 = com.xunmeng.pinduoduo.business_ui.a.a.l
            int r7 = com.xunmeng.pinduoduo.business_ui.a.a.d
            goto L44
        L4d:
            android.text.TextPaint r7 = r4.getPaint()
            float r7 = r7.measureText(r5)
            int r7 = (int) r7
            int r7 = r7 + r6
            int r3 = r3 + r7
            int r6 = r9.x
            if (r3 >= r6) goto L63
            r4.setText(r5)
            r4.setVisibility(r1)
            goto L6a
        L63:
            r4.setVisibility(r0)
            goto L6a
        L67:
            r4.setVisibility(r0)
        L6a:
            int r2 = r2 + 1
            goto L1e
        L6d:
            android.widget.LinearLayout r10 = r9.f16425a
            if (r11 == 0) goto L72
            r0 = 4
        L72:
            r10.setVisibility(r0)
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.image_search.d.d.e(java.util.List, boolean):void");
    }

    public d(View view, int i) {
        super(view, i);
        if (this.C != null) {
            ViewGroup.LayoutParams layoutParams = this.C.getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                this.f = layoutParams2.bottomMargin;
                this.g = layoutParams2.leftMargin;
            }
        }
        this.b = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f7f);
        this.f16425a = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f22);
        this.J = (AppCompatTextView) view.findViewById(R.id.pdd_res_0x7f091a79);
    }

    public static d c(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        return new d(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0292, viewGroup, false), i);
    }

    @Override // com.xunmeng.android_ui.j
    public void bindPrice(Goods goods) {
        super.bindPrice(goods);
        if (com.xunmeng.android_ui.util.d.a(goods)) {
            if (this.C != null) {
                this.C.setTextSize(1, 15.0f);
                ViewGroup.LayoutParams layoutParams = this.C.getLayoutParams();
                if (layoutParams instanceof LinearLayout.LayoutParams) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.bottomMargin = com.xunmeng.android_ui.a.a.b;
                    layoutParams2.leftMargin = this.g + com.xunmeng.android_ui.a.a.b;
                    this.C.setLayoutParams(layoutParams);
                }
            }
        } else if (this.C != null) {
            ViewGroup.LayoutParams layoutParams3 = this.C.getLayoutParams();
            if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.bottomMargin = this.f;
                layoutParams4.leftMargin = this.g;
                this.C.setLayoutParams(layoutParams3);
            }
        }
    }
}
