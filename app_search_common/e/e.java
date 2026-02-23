package com.xunmeng.pinduoduo.app_search_common.e;

import android.content.Context;
import android.content.res.Resources;
import android.support.constraint.ConstraintLayout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.g.g;
import com.xunmeng.pinduoduo.app_search_common.g.s;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends SimpleHolder<String> implements View.OnClickListener {
    private static int j;

    /* renamed from: a  reason: collision with root package name */
    protected TextView f7783a;
    protected int b;
    public com.xunmeng.pinduoduo.app_search_common.d.e c;
    private TextView g;
    private TextView h;
    private TextView i;
    private String k;
    private String l;
    private int m;

    private void q(TextView textView, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        View.OnClickListener onClickListener;
        if (z) {
            i = g.j;
        } else {
            i = 0;
        }
        if (z) {
            i2 = g.H;
        } else {
            i2 = 0;
        }
        if (z) {
            i3 = g.N;
        } else {
            i3 = 0;
        }
        if (z) {
            i4 = -13092549;
        } else {
            i4 = -6513508;
        }
        textView.setTextColor(i4);
        textView.setPadding(i, i2, i, i2);
        if (z) {
            onClickListener = this;
        } else {
            onClickListener = null;
        }
        textView.setOnClickListener(onClickListener);
        textView.setClickable(z);
        if (textView instanceof FlexibleTextView) {
            com.xunmeng.pinduoduo.amui.flexibleview.a.b render = ((FlexibleTextView) textView).getRender();
            render.ai(i3);
            render.T(z ? -723724 : 0);
        }
    }

    private void r(String str, String str2, boolean z) {
        boolean z2 = false;
        if (z && str2 != null && !str2.isEmpty() && str != null && str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new ForegroundColorSpan(this.b), 0, l.m(str2), 33);
            l.O(this.f7783a, spannableString);
            z2 = true;
        }
        if (!z2) {
            l.O(this.f7783a, str);
        }
    }

    private static FlexibleTextView n(Context context, int i, int i2) {
        FlexibleTextView flexibleTextView = new FlexibleTextView(context);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        flexibleTextView.setId(i);
        layoutParams.rightMargin = i2;
        flexibleTextView.setTextColor(h.a("#9C9C9C"));
        flexibleTextView.setTextSize(1, 13.0f);
        layoutParams.bottomToBottom = 0;
        layoutParams.topToTop = 0;
        flexibleTextView.setLayoutParams(layoutParams);
        return flexibleTextView;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c A[EDGE_INSN: B:53:0x008c->B:43:0x008c ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void p(java.util.List<java.lang.String> r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_search_common.e.e.p(java.util.List, boolean):void");
    }

    public void f(String str, String str2, String str3, int i, boolean z, List<String> list, List<String> list2, boolean z2) {
        this.l = str2;
        this.k = str3;
        this.m = i;
        CollectionUtils.removeNull(list);
        if (TextUtils.isEmpty(str)) {
            l.T(this.itemView, 8);
            return;
        }
        l.T(this.itemView, 0);
        try {
            if (!list.isEmpty()) {
                this.f7783a.setTextColor(-15395562);
                this.f7783a.setText(s.b(str, list));
            } else {
                r(str, str3, z);
            }
        } catch (Exception e) {
            Logger.logE("SuggestionVH", l.s(e), "0");
        }
        p(list2, z2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view instanceof FlexibleTextView) {
            CharSequence text = ((FlexibleTextView) view).getText();
            com.xunmeng.pinduoduo.app_search_common.d.e eVar = this.c;
            if (eVar != null && text != null) {
                eVar.a(this.itemView.getTag(), this.l, this.k, text.toString(), this.m);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public e(View view) {
        super(view);
        this.b = -6513508;
        this.f7783a = (TextView) findById(R.id.pdd_res_0x7f090290);
        this.g = (TextView) findById(R.id.pdd_res_0x7f09028d);
        this.h = (TextView) findById(R.id.pdd_res_0x7f09028e);
        this.i = (TextView) findById(R.id.pdd_res_0x7f09028f);
        if (j == 0) {
            j = ScreenUtil.getDisplayWidth(view.getContext());
        }
    }

    public static e d(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new e(o(layoutInflater.getContext()));
    }

    private static View o(Context context) {
        Resources resources = context.getResources();
        ConstraintLayout constraintLayout = new ConstraintLayout(context);
        constraintLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, resources.getDimensionPixelOffset(R.dimen.pdd_res_0x7f08011e)));
        constraintLayout.setBackgroundResource(R.drawable.pdd_res_0x7f0703bd);
        TextView textView = new TextView(context);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, g.S);
        textView.setId(R.id.pdd_res_0x7f090290);
        textView.setSingleLine();
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(19);
        textView.setTextColor(resources.getColor(R.color.pdd_res_0x7f060362));
        textView.setTextSize(1, 15.0f);
        layoutParams.leftMargin = g.N;
        layoutParams.leftToLeft = 0;
        layoutParams.topToTop = 0;
        layoutParams.bottomToBottom = 0;
        layoutParams.rightToRight = 0;
        layoutParams.constrainedWidth = true;
        layoutParams.horizontalBias = 0.0f;
        textView.setLayoutParams(layoutParams);
        constraintLayout.addView(textView);
        FlexibleTextView n = n(context, R.id.pdd_res_0x7f09028d, g.M);
        ((ConstraintLayout.LayoutParams) n.getLayoutParams()).rightToRight = 0;
        constraintLayout.addView(n);
        FlexibleTextView n2 = n(context, R.id.pdd_res_0x7f09028e, g.H);
        ((ConstraintLayout.LayoutParams) n2.getLayoutParams()).rightToLeft = R.id.pdd_res_0x7f09028d;
        constraintLayout.addView(n2);
        FlexibleTextView n3 = n(context, R.id.pdd_res_0x7f09028f, g.H);
        ((ConstraintLayout.LayoutParams) n3.getLayoutParams()).rightToLeft = R.id.pdd_res_0x7f09028e;
        constraintLayout.addView(n3);
        return constraintLayout;
    }

    public void e(String str, String str2, boolean z, List<String> list, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            l.T(this.itemView, 8);
            return;
        }
        boolean z3 = false;
        l.T(this.itemView, 0);
        if (z && !TextUtils.isEmpty(str2) && str != null && str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new ForegroundColorSpan(this.b), 0, l.m(str2), 33);
            l.O(this.f7783a, spannableString);
            z3 = true;
        }
        if (!z3) {
            l.O(this.f7783a, str);
        }
        p(list, z2);
    }
}
