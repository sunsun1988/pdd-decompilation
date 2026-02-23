package com.xunmeng.pinduoduo.wallet.common.paytypelist;

import android.content.res.Resources;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.wallet.common.card.CardInfo;
import com.xunmeng.pinduoduo.wallet.common.paytypelist.b;
import com.xunmeng.pinduoduo.wallet.common.util.DynamicImageRegistry;
import com.xunmeng.pinduoduo.wallet.common.widget.j;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    protected IconSVGView f25629a;
    protected ImageView b;
    protected TextView c;
    protected TextView d;
    protected View e;
    protected View f;
    protected View g;
    public e h;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a();

        void b(CardInfo cardInfo);
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.common.paytypelist.b$b  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0940b {

        /* renamed from: a  reason: collision with root package name */
        public boolean f25633a;
        public boolean b;
        public boolean c;
        public boolean d;
        public boolean e;
        public boolean f;
        public boolean g;
    }

    private boolean p(CardInfo cardInfo) {
        if (cardInfo.displayMsgType == 0) {
            return !TextUtils.isEmpty(cardInfo.displayMsgUrl);
        }
        if (cardInfo.displayMsgType == 1) {
            return true;
        }
        return false;
    }

    private void q(C0940b c0940b) {
        int dimensionPixelSize;
        int i;
        View view = this.f;
        if (view != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
            if (c0940b.c) {
                dimensionPixelSize = NewBaseApplication.getContext().getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801b7);
            } else {
                dimensionPixelSize = NewBaseApplication.getContext().getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0801b8);
            }
            layoutParams.leftMargin = dimensionPixelSize;
            this.f.setLayoutParams(layoutParams);
            View view2 = this.f;
            if (c0940b.c && c0940b.f) {
                i = 8;
            } else {
                i = 0;
            }
            l.T(view2, i);
        }
    }

    public void i() {
        l.T(this.itemView, 8);
        this.itemView.setClickable(true);
        this.itemView.setOnClickListener(null);
        IconSVGView iconSVGView = this.f25629a;
        if (iconSVGView != null) {
            iconSVGView.setVisibility(8);
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            l.U(imageView, 8);
            this.b.setAlpha(1.0f);
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view = this.e;
        if (view != null) {
            l.T(view, 8);
        }
        View view2 = this.f;
        if (view2 != null) {
            l.T(view2, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void j(CardInfo cardInfo, int i) {
        String str;
        String str2 = cardInfo.bankShort;
        String str3 = com.pushsdk.a.d;
        if (str2 != null) {
            str = cardInfo.bankShort;
        } else {
            str = com.pushsdk.a.d;
        }
        String c = com.xunmeng.pinduoduo.wallet.common.a.a.c(cardInfo);
        if (cardInfo.cardEnc != null) {
            str3 = com.xunmeng.pinduoduo.wallet.common.a.a.h(cardInfo.cardEnc);
        }
        if (i == -1) {
            com.xunmeng.pinduoduo.wallet.common.util.l.b(this.c, str, c, str3);
        } else {
            com.xunmeng.pinduoduo.wallet.common.util.l.c(this.c, str, c, str3, i);
        }
    }

    protected void l(final CardInfo cardInfo, C0940b c0940b, final a aVar) {
        float f;
        int i;
        if (this.c != null) {
            j(cardInfo, -1);
            TextView textView = this.c;
            Resources resources = this.itemView.getContext().getResources();
            if (c0940b.b) {
                i = R.color.pdd_res_0x7f060361;
            } else {
                i = R.color.pdd_res_0x7f060363;
            }
            textView.setTextColor(resources.getColor(i));
        }
        if (this.b != null && !TextUtils.isEmpty(cardInfo.getIconUrl())) {
            l.U(this.b, 0);
            ImageView imageView = this.b;
            if (c0940b.b) {
                f = 1.0f;
            } else {
                f = 0.3f;
            }
            imageView.setAlpha(f);
            String iconUrl = cardInfo.getIconUrl();
            if (iconUrl != null) {
                GlideUtils.with(this.itemView.getContext()).load(iconUrl).placeholder(R.drawable.pdd_res_0x7f070706).fitCenter().into(this.b);
            }
        }
        if (this.d != null) {
            String str = cardInfo.subTitle;
            if (!TextUtils.isEmpty(str)) {
                this.d.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                if (p(cardInfo)) {
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) " \ue617");
                    int i2 = length + 1;
                    int i3 = length + 2;
                    spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.base.widget.a(this.d.getContext(), ScreenUtil.dip2px(12.0f)), i2, i3, 33);
                    spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.wallet.common.widget.span.a(), i2, i3, 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(-10987173), 0, length, 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(637534208), i2, i3, 33);
                    this.d.setOnClickListener(new View.OnClickListener(aVar, cardInfo) { // from class: com.xunmeng.pinduoduo.wallet.common.paytypelist.c

                        /* renamed from: a  reason: collision with root package name */
                        private final b.a f25634a;
                        private final CardInfo b;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f25634a.b(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f25634a = aVar;
                            this.b = cardInfo;
                        }
                    });
                } else {
                    this.d.setTextColor(-6513508);
                }
                spannableStringBuilder.setSpan(new j(ScreenUtil.dip2px(17.0f)), 0, l.m(str), 33);
                l.O(this.d, spannableStringBuilder);
                return;
            }
            this.d.setVisibility(8);
        }
    }

    public b(View view) {
        super(view);
        this.f25629a = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0908cc);
        this.b = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b7d);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091a34);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091a33);
        this.e = view.findViewById(R.id.pdd_res_0x7f0908d0);
        this.f = view.findViewById(R.id.pdd_res_0x7f091d3f);
        this.g = view.findViewById(R.id.pdd_res_0x7f090cbd);
        this.h = new e(view.findViewById(R.id.pdd_res_0x7f090f07));
    }

    public void k(CardInfo cardInfo, final C0940b c0940b, final a aVar) {
        i();
        int i = 0;
        l.T(this.itemView, 0);
        l(cardInfo, c0940b, aVar);
        View view = this.e;
        if (view != null) {
            if (!c0940b.f25633a) {
                i = 8;
            }
            l.T(view, i);
        }
        q(c0940b);
        this.itemView.setClickable(c0940b.b);
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.wallet.common.paytypelist.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!aa.a() && c0940b.b) {
                    aVar.a();
                } else {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075HE", "0");
                }
            }
        });
    }

    public void m(String str, C0940b c0940b, final a aVar) {
        i();
        l.T(this.itemView, 0);
        IconSVGView iconSVGView = this.f25629a;
        if (iconSVGView != null) {
            iconSVGView.setText(59938);
            this.f25629a.setVisibility(0);
        }
        TextView textView = this.c;
        if (textView != null) {
            l.O(textView, str);
            this.c.setTextColor(this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f060361));
        }
        q(c0940b);
        this.itemView.setClickable(true);
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.wallet.common.paytypelist.b.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a aVar2;
                if (!aa.a() && (aVar2 = aVar) != null) {
                    aVar2.a();
                }
            }
        });
    }

    public void n(CharSequence charSequence, String str, final C0940b c0940b, final a aVar) {
        int i;
        float f;
        i();
        int i2 = 0;
        l.T(this.itemView, 0);
        ImageView imageView = this.b;
        if (imageView != null) {
            l.U(imageView, 0);
            DynamicImageRegistry.buildGlide(this.itemView.getContext(), DynamicImageRegistry.DynamicImage.BALANCE_ICON).into(this.b);
            ImageView imageView2 = this.b;
            if (c0940b.b) {
                f = 1.0f;
            } else {
                f = 0.3f;
            }
            imageView2.setAlpha(f);
        }
        TextView textView = this.c;
        if (textView != null) {
            l.O(textView, charSequence);
            TextView textView2 = this.c;
            Resources resources = this.itemView.getContext().getResources();
            if (c0940b.b) {
                i = R.color.pdd_res_0x7f060361;
            } else {
                i = R.color.pdd_res_0x7f060363;
            }
            textView2.setTextColor(resources.getColor(i));
        }
        if (this.d != null) {
            if (!TextUtils.isEmpty(str)) {
                this.d.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new j(ScreenUtil.dip2px(17.0f)), 0, l.m(str), 33);
                l.O(this.d, spannableStringBuilder);
            } else {
                this.d.setVisibility(8);
            }
        }
        View view = this.e;
        if (view != null) {
            if (!c0940b.f25633a) {
                i2 = 8;
            }
            l.T(view, i2);
        }
        q(c0940b);
        this.itemView.setClickable(c0940b.b);
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.wallet.common.paytypelist.b.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                a aVar2;
                if (c0940b.b && (aVar2 = aVar) != null) {
                    aVar2.a();
                }
            }
        });
    }
}
