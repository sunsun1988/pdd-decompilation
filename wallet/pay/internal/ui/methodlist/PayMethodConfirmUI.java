package com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.CreditInstallRateInfo;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayCombineInfo;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayOuterTipInfo;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayPromotion;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PaySignInfo;
import java.io.Serializable;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PayMethodConfirmUI {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class UiParams implements Serializable {
        public String amountDesc;
        public String amountTitle;
        public String bankShort;
        public String bottomTip;
        public String bubbleContent;
        public int cardScene;
        public String cardType;
        public String confirmTitle;
        public CreditInstallRateInfo creditInstallRateInfo;
        public String extraTitle;
        public boolean forbidSwitchPayTool;
        public boolean isOpenBalance;
        public String language;
        public PayOuterTipInfo outerTipInfo;
        public String payCardEnc;
        public PayCombineInfo payCombineInfo;
        public String payMethodDesc;
        public String payMethodHeader;
        public int payMethodIconResId;
        public String payMethodIconUrl;
        public PayPromotion payPromotion;
        public boolean recommendPromotionShowed;
        public PaySignInfo signInfo;
        public String tradeSummary;
        public boolean useNewFontForMoney;
    }

    public static void a(View view, UiParams uiParams) {
        boolean z;
        int i;
        int i2;
        ImageView imageView;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        int i7;
        if (uiParams.payCombineInfo != null && uiParams.payCombineInfo.combineNewStyle && !uiParams.payCombineInfo.forbidShowCombineEntityValue) {
            z = true;
        } else {
            z = false;
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090ccc);
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f090ccd);
        if (z) {
            i = R.id.pdd_res_0x7f091a35;
        } else {
            i = R.id.pdd_res_0x7f091a34;
        }
        TextView textView = (TextView) view.findViewById(i);
        if (z) {
            i2 = R.id.pdd_res_0x7f091a2b;
        } else {
            i2 = R.id.pdd_res_0x7f091a2a;
        }
        TextView textView2 = (TextView) view.findViewById(i2);
        if (z) {
            imageView = null;
        } else {
            imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b7a);
        }
        if (z) {
            i3 = R.id.pdd_res_0x7f090b7c;
        } else {
            i3 = R.id.pdd_res_0x7f090b7b;
        }
        View findViewById3 = view.findViewById(i3);
        int[] iArr = {R.id.pdd_res_0x7f091a19, R.id.pdd_res_0x7f091a1a, R.id.pdd_res_0x7f090314};
        for (int i8 = 0; i8 < 3; i8++) {
            d(view, l.b(iArr, i8), z);
        }
        if (findViewById != null) {
            if (z) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            l.T(findViewById, i7);
            TextView textView3 = (TextView) findViewById.findViewById(R.id.pdd_res_0x7f091a32);
            if (!TextUtils.isEmpty(uiParams.payMethodHeader)) {
                l.O(textView3, uiParams.payMethodHeader);
            }
        }
        if (findViewById2 != null) {
            if (z) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            l.T(findViewById2, i6);
        }
        if (uiParams.forbidSwitchPayTool) {
            view.setBackgroundResource(R.color.pdd_res_0x7f060086);
            if (findViewById3 != null) {
                l.T(findViewById3, 8);
            }
        }
        if (textView != null) {
            if (uiParams.useNewFontForMoney) {
                l.O(textView, com.xunmeng.pinduoduo.wallet.common.a.b.a(uiParams.payMethodDesc, NewBaseApplication.getContext()));
            } else if (z && TextUtils.isEmpty(uiParams.language)) {
                if (uiParams.bankShort != null) {
                    i4 = l.m(uiParams.bankShort);
                } else {
                    i4 = 0;
                }
                if (uiParams.cardType != null) {
                    i5 = l.m(uiParams.cardType);
                } else {
                    i5 = 0;
                }
                String str2 = uiParams.bankShort;
                String str3 = com.pushsdk.a.d;
                if (str2 != null) {
                    str = uiParams.bankShort;
                } else {
                    str = com.pushsdk.a.d;
                }
                if (i4 > 0 && i4 + i5 >= 8) {
                    str = i.b(str, 0, 6 - i5) + "...";
                }
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                if (uiParams.cardType != null) {
                    str3 = uiParams.cardType;
                }
                sb.append(str3);
                l.O(textView, sb.toString());
            } else {
                com.xunmeng.pinduoduo.wallet.common.util.l.d(textView, uiParams.bankShort, uiParams.cardType);
            }
        }
        if (textView2 != null) {
            if (TextUtils.isEmpty(uiParams.payCardEnc)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                l.O(textView2, uiParams.payCardEnc);
            }
        }
        if (imageView != null) {
            imageView.setAlpha(1.0f);
            if (!TextUtils.isEmpty(uiParams.payMethodIconUrl)) {
                imageView.setImageDrawable(null);
                GlideUtils.with(imageView.getContext()).load(uiParams.payMethodIconUrl).placeholder(R.drawable.pdd_res_0x7f070706).into(imageView);
            } else if (uiParams.payMethodIconResId != 0) {
                imageView.setImageDrawable(imageView.getContext().getResources().getDrawable(uiParams.payMethodIconResId));
                imageView.setAlpha(1.0f);
            } else {
                imageView.setImageDrawable(null);
            }
        }
    }

    public static void b(View view, UiParams uiParams, PayPromotion payPromotion) {
        boolean z;
        final TextView textView;
        String str;
        if (uiParams.payCombineInfo != null && uiParams.payCombineInfo.combineNewStyle && !uiParams.payCombineInfo.forbidShowCombineEntityValue) {
            z = true;
        } else {
            z = false;
        }
        if (z && (textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091a2c)) != null) {
            if (payPromotion != null) {
                str = payPromotion.bankAmountDisplay;
            } else {
                str = com.pushsdk.a.d;
            }
            if (!TextUtils.isEmpty(str)) {
                final SpannableString a2 = com.xunmeng.pinduoduo.wallet.common.a.b.a(ImString.getString(R.string.wallet_pay_balance_cost_new, str), textView.getContext());
                textView.post(new Runnable(a2, textView) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.a

                    /* renamed from: a  reason: collision with root package name */
                    private final SpannableString f25896a;
                    private final TextView b;

                    @Override // java.lang.Runnable
                    public void run() {
                        PayMethodConfirmUI.c(this.f25896a, this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25896a = a2;
                        this.b = textView;
                    }
                });
                return;
            }
            textView.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(SpannableString spannableString, TextView textView) {
        if (spannableString != null) {
            String spannableString2 = spannableString.toString();
            TextPaint paint = textView.getPaint();
            for (int i = 14; i >= 12 && paint != null; i--) {
                paint.setTextSize(ScreenUtil.dip2px(i));
                if (paint.measureText(spannableString2) <= textView.getWidth()) {
                    break;
                }
            }
            l.O(textView, spannableString);
            textView.setVisibility(0);
        }
    }

    private static void d(View view, int i, boolean z) {
        int i2;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            Resources resources = NewBaseApplication.getContext().getResources();
            if (z) {
                i2 = R.color.pdd_res_0x7f0603cc;
            } else {
                i2 = R.color.pdd_res_0x7f0603ad;
            }
            textView.setTextColor(resources.getColor(i2));
        }
    }
}
