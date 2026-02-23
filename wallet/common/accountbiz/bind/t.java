package com.xunmeng.pinduoduo.wallet.common.accountbiz.bind;

import android.content.Context;
import android.os.Build;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.MovementMethod;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.widget.FastBankItemConstraintLayout;
import com.xunmeng.pinduoduo.wallet.common.widget.span.TouchableImageSpan;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class t {
    public static void a(TextView textView, String str, CharSequence charSequence, String str2, int i, int i2, int i3, MovementMethod movementMethod, com.xunmeng.pinduoduo.wallet.common.base.a.a aVar, boolean z, boolean z2, boolean z3) {
        int dip2px = ScreenUtil.dip2px(2.0f);
        TouchableImageSpan.a q = new TouchableImageSpan.a().B(str2).p(str).s(false).t(z3).q(-15395562, -15395562);
        if (z) {
            q.z(i, i2).r(-10987173, -15395562).y(R.drawable.pdd_res_0x7f070709).x(i3).v(dip2px).w(dip2px).A(aVar);
        }
        if (z2) {
            int dip2px2 = ScreenUtil.dip2px(5.0f);
            q.u(dip2px2).w(dip2px2);
        }
        textView.setMovementMethod(movementMethod);
        int indexOf = TextUtils.indexOf(charSequence, str2);
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str2) + indexOf;
        if (textView.getContext() != null && indexOf >= 0 && m < com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence)) {
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new TouchableImageSpan(q), indexOf, m, 33);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, spannableString);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, charSequence);
    }

    public static RecyclerView.ViewHolder b(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.addView(d(context));
        TextView textView = new TextView(context);
        int dip2px = ScreenUtil.dip2px(8.0f);
        textView.setPadding(dip2px, 0, dip2px, 0);
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-6513508);
        textView.setText(R.string.wallet_common_bind_bank_fast_bind_other_choices);
        linearLayout.addView(textView);
        linearLayout.addView(d(context));
        return new SimpleHolder(linearLayout);
    }

    public static View c(Context context, String str) {
        int i;
        FastBankItemConstraintLayout fastBankItemConstraintLayout = new FastBankItemConstraintLayout(context);
        fastBankItemConstraintLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, ScreenUtil.dip2px(41.0f)));
        fastBankItemConstraintLayout.setBackgroundResource(R.drawable.pdd_res_0x7f070704);
        fastBankItemConstraintLayout.setStyle(2);
        float f = 4.0f;
        float dip2px = ScreenUtil.dip2px(4.0f);
        fastBankItemConstraintLayout.q(dip2px).s(dip2px);
        if (Build.VERSION.SDK_INT < 21) {
            fastBankItemConstraintLayout.setLayerType(1, null);
        }
        boolean z = !TextUtils.isEmpty(str);
        TextView textView = new TextView(context);
        textView.setId(R.id.pdd_res_0x7f09188c);
        textView.setDuplicateParentStateEnabled(true);
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-6513508);
        if (!z) {
            str = ImString.getString((int) R.string.wallet_common_fast_bind_v3_unfold_text_content);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        if (z) {
            layoutParams.rightToRight = 0;
            layoutParams.rightMargin = ScreenUtil.dip2px(10.0f);
        } else {
            layoutParams.leftMargin = ScreenUtil.dip2px(12.0f);
        }
        layoutParams.leftToLeft = 0;
        layoutParams.topToTop = 0;
        layoutParams.bottomToBottom = 0;
        fastBankItemConstraintLayout.addView(textView, layoutParams);
        IconView iconView = new IconView(context);
        iconView.setDuplicateParentStateEnabled(true);
        iconView.setTextSize(1, 12.0f);
        iconView.setTextColor(570425344);
        if (z) {
            i = R.string.wallet_common_iconfont_right_arrow;
        } else {
            i = R.string.wallet_common_iconfont_down_arrow;
        }
        iconView.setText(ImString.get(i));
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
        }
        layoutParams2.leftMargin = ScreenUtil.dip2px(f);
        if (z) {
            f2 = 2.0f;
        }
        layoutParams2.topMargin = ScreenUtil.dip2px(f2);
        layoutParams2.leftToRight = R.id.pdd_res_0x7f09188c;
        layoutParams2.topToTop = 0;
        layoutParams2.bottomToBottom = 0;
        fastBankItemConstraintLayout.addView(iconView, layoutParams2);
        return fastBankItemConstraintLayout;
    }

    private static View d(Context context) {
        View view = new View(context);
        view.setLayoutParams(new LinearLayout.LayoutParams(ScreenUtil.dip2px(32.0f), ScreenUtil.dip2px(1.0f)));
        view.setBackgroundColor(603979776);
        return view;
    }
}
