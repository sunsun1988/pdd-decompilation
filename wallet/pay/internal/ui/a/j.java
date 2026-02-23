package com.xunmeng.pinduoduo.wallet.pay.internal.ui.a;

import android.os.Build;
import android.support.v4.app.Fragment;
import android.support.v4.content.ContextCompat;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.widget.span.TouchableImageSpan;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.CreditInstallRateInfo;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayPromotion;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.RecommendInfo;
import com.xunmeng.pinduoduo.wallet.pay.internal.ui.a.j;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j extends com.xunmeng.pinduoduo.wallet.pay.internal.ui.a.a<PayPromotion> implements View.OnClickListener {
    public boolean d;
    public a e;
    public final String f;
    public final String g;
    public final String h;
    public boolean i;
    public TextView j;
    private View o;
    private TextView p;
    private String q;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.pay.internal.ui.a.j$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f25880a;

        AnonymousClass1(boolean z) {
            this.f25880a = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(SpannableStringBuilder spannableStringBuilder) {
            if (j.this.j != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(j.this.j, spannableStringBuilder);
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int i;
            if (j.this.j != null) {
                if (Build.VERSION.SDK_INT >= 16) {
                    j.this.j.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                } else {
                    j.this.j.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                }
                Layout layout = j.this.j.getLayout();
                if (layout != null && j.this.f != null && layout.getLineCount() > 3) {
                    int lineEnd = layout.getLineEnd(2);
                    TextPaint paint = j.this.j.getPaint();
                    if (paint != null) {
                        float dip2px = ScreenUtil.dip2px(16.0f);
                        float measureText = paint.measureText("...");
                        float f = 0.0f;
                        if (!this.f25880a) {
                            dip2px = 0.0f;
                        }
                        float f2 = measureText + dip2px;
                        i = 0;
                        while (f < f2 && i < 6) {
                            i++;
                            f = paint.measureText(com.xunmeng.pinduoduo.aop_defensor.i.b(j.this.f, lineEnd - i, lineEnd));
                        }
                    } else {
                        i = 0;
                    }
                    final SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(com.xunmeng.pinduoduo.wallet.common.a.b.a(com.xunmeng.pinduoduo.aop_defensor.i.b(j.this.f, 0, lineEnd - i), j.this.f25877a));
                    spannableStringBuilder.append((CharSequence) "...");
                    if (this.f25880a) {
                        spannableStringBuilder.append((CharSequence) j.this.l());
                    }
                    j.this.j.post(new Runnable(this, spannableStringBuilder) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.a.k

                        /* renamed from: a  reason: collision with root package name */
                        private final j.AnonymousClass1 f25882a;
                        private final SpannableStringBuilder b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f25882a.c(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f25882a = this;
                            this.b = spannableStringBuilder;
                        }
                    });
                }
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(String str);
    }

    private ViewTreeObserver.OnGlobalLayoutListener r(boolean z) {
        return new AnonymousClass1(z);
    }

    private void s(String str, String str2, String str3) {
        String str4 = str + str2 + str3;
        int dimensionPixelSize = this.f25877a.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801bd) - ScreenUtil.dip2px(110.0f);
        TextPaint paint = this.p.getPaint();
        if (paint == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, t(str4, str3));
            return;
        }
        if (new StaticLayout(str4, this.p.getPaint(), dimensionPixelSize, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineCount() > 1) {
            int measureText = (dimensionPixelSize - ((int) paint.measureText(str2 + str3))) - ((int) paint.measureText("..."));
            if (measureText <= 0) {
                str4 = str2 + str3;
            } else {
                StringBuilder sb = new StringBuilder();
                char[] p = com.xunmeng.pinduoduo.aop_defensor.l.p(str);
                int length = p.length;
                int i = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    char f = com.xunmeng.pinduoduo.aop_defensor.l.f(p, i2);
                    i = (int) (i + paint.measureText(Character.toString(f)));
                    if (i >= measureText) {
                        break;
                    }
                    sb.append(f);
                }
                str4 = sb.toString() + "..." + str2 + str3;
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, t(str4, str3));
    }

    private SpannableString t(String str, String str2) {
        if (str == null) {
            return new SpannableString(com.pushsdk.a.d);
        }
        if (str2 == null) {
            return new SpannableString(str);
        }
        SpannableString spannableString = new SpannableString(str);
        int indexOf = str.indexOf(str2);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.f25877a, R.color.pdd_res_0x7f06035f)), indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m(str2) + indexOf, 33);
        return spannableString;
    }

    public SpannableStringBuilder l() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "\uea3a");
        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.base.widget.a(this.f25877a), 0, 1, 33);
        spannableStringBuilder.setSpan(new TouchableImageSpan(this.f25877a, new TouchableImageSpan.a().q(-6513508, -10987173).A(new com.xunmeng.pinduoduo.wallet.common.base.a.a(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.a.j.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.xunmeng.pinduoduo.wallet.pay.internal.c.e.b(j.this.f25877a, "5388079");
                com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(j.this.f25877a).title(com.xunmeng.pinduoduo.wallet.common.a.b.a(j.this.g, j.this.f25877a)).content(com.xunmeng.pinduoduo.wallet.common.a.b.a(j.this.h, j.this.f25877a)).confirm(ImString.getString((int) R.string.wallet_common_err_known)).create().show();
            }
        }).p("\uea3a").u(ScreenUtil.dip2px(4.0f))), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ");
        return spannableStringBuilder;
    }

    public void m(PayPromotion payPromotion) {
        if (TextUtils.isEmpty(this.f)) {
            if (com.xunmeng.pinduoduo.wallet.pay.internal.c.d.u(this.f25877a)) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.o, 8);
            } else if (this.d) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.o, 8);
            } else if (payPromotion == null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.o, 8);
            } else {
                RecommendInfo recommendInfo = payPromotion.recommendInfo;
                if (recommendInfo != null && !TextUtils.isEmpty(recommendInfo.content) && !TextUtils.isEmpty(recommendInfo.bankName)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.o, 0);
                    this.q = recommendInfo.bindId;
                    s(recommendInfo.bankName, recommendInfo.bankCardTypeDesc, recommendInfo.content);
                    com.xunmeng.pinduoduo.wallet.pay.internal.c.e.a(this.f25877a, "4552311");
                    return;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.o, 8);
            }
        }
    }

    public boolean n() {
        View view = this.o;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public j(Fragment fragment, boolean z, String str, CreditInstallRateInfo creditInstallRateInfo) {
        super(fragment);
        String str2;
        this.d = z;
        this.f = str;
        if (creditInstallRateInfo == null) {
            str2 = null;
        } else {
            str2 = creditInstallRateInfo.mainTitle;
        }
        this.g = str2;
        this.h = creditInstallRateInfo != null ? creditInstallRateInfo.subTitle : null;
    }

    public void k(View view) {
        boolean z;
        this.o = view.findViewById(R.id.pdd_res_0x7f090cd1);
        this.p = (TextView) view.findViewById(R.id.recommend_info_bank_name);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f090570);
        if (this.i) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.o.findViewById(R.id.pdd_res_0x7f09131c), 4);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.o.findViewById(R.id.pdd_res_0x7f09131d), 0);
        }
        if (TextUtils.isEmpty(this.f)) {
            this.o.setOnClickListener(this);
            this.j.setVisibility(8);
            return;
        }
        if (TextUtils.isEmpty(this.g) && TextUtils.isEmpty(this.h)) {
            z = false;
        } else {
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(com.xunmeng.pinduoduo.wallet.common.a.b.a(this.f, this.f25877a));
        if (z) {
            spannableStringBuilder.append((CharSequence) l());
            com.xunmeng.pinduoduo.wallet.pay.internal.c.e.a(this.f25877a, "5388079");
            this.j.setMovementMethod(new com.xunmeng.pinduoduo.wallet.common.widget.span.d());
            this.j.setHighlightColor(0);
        }
        this.j.getViewTreeObserver().addOnGlobalLayoutListener(r(z));
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, spannableStringBuilder);
        this.j.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.o, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(view.findViewById(R.id.pdd_res_0x7f09130e), 8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.pdd_res_0x7f090cd1) {
            a aVar = this.e;
            if (aVar != null) {
                aVar.a(this.q);
            }
            com.xunmeng.pinduoduo.wallet.pay.internal.c.e.b(this.f25877a, "4552311");
        }
    }
}
