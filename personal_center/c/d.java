package com.xunmeng.pinduoduo.personal_center.c;

import android.animation.ValueAnimator;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.personal_center.entity.OrderBannerData;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.CountDownListener;
import com.xunmeng.pinduoduo.widget.CountDownTextView;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public CountDownTextView f19137a;
    public CountDownTextView b;
    public LinearLayout c;
    public OrderBannerData d;
    public Context e;
    private ImageView l;
    private TextView m;
    private ImageView n;
    private ViewGroup o;

    public static boolean f(OrderBannerData orderBannerData) {
        if (orderBannerData != null && orderBannerData.getButton() != null) {
            return true;
        }
        return false;
    }

    private void p() {
        boolean z;
        long expireTime = this.d.getExpireTime();
        long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
        StringBuilder sb = new StringBuilder();
        sb.append("type:");
        sb.append(this.d.promptType);
        sb.append("expire time:");
        sb.append(expireTime);
        sb.append(", current time:");
        sb.append(realLocalTimeV2);
        sb.append(", not expire:");
        if (expireTime > realLocalTimeV2) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        Logger.logI("Personal.GroupOrderViewHolder", sb.toString(), "0");
        com.xunmeng.pinduoduo.personal_center.util.r.a(this.itemView, true);
        this.c.setAlpha(1.0f);
        u();
        if (TextUtils.isEmpty(this.d.getThumbUrl())) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.l, 8);
        } else {
            GlideUtils.with(this.e).load(this.d.getThumbUrl()).isWebp(true).transform(new com.xunmeng.pinduoduo.glide.d(this.e, ScreenUtil.dip2px(1.0f))).asBitmap().build().into(this.l);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.l, 0);
        }
        s();
        for (int i = 0; i < this.o.getChildCount(); i++) {
            View childAt = this.o.getChildAt(i);
            if (childAt instanceof CountDownTextView) {
                ((CountDownTextView) childAt).stopResetInterval();
            }
        }
        r(expireTime, realLocalTimeV2);
    }

    private void q() {
        CountDownTextView countDownTextView = this.b;
        if (countDownTextView != null) {
            countDownTextView.stopResetInterval();
        }
    }

    private void r(long j, long j2) {
        int i;
        int i2;
        CountDownTextView countDownTextView;
        this.o.removeAllViews();
        boolean z = false;
        if (this.d.promptType == 1) {
            this.f19137a.stopResetInterval();
            this.f19137a.setVisibility(8);
            this.o.setVisibility(0);
            if (this.d.promptContents != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.d.promptContents) > 0) {
                int displayWidth = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(164.0f);
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.d.promptContents);
                int i3 = 0;
                while (V.hasNext()) {
                    OrderBannerData.b bVar = (OrderBannerData.b) V.next();
                    if (bVar != null) {
                        if (bVar.f19176a == 1) {
                            q();
                            TextView textView = new TextView(this.itemView.getContext());
                            textView.setIncludeFontPadding(z);
                            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, bVar.b);
                            textView.setTextColor(com.xunmeng.pinduoduo.util.r.b(bVar.d, -10987173));
                            textView.setTextSize(1, bVar.c);
                            textView.setSingleLine();
                            textView.setMaxLines(1);
                            textView.setEllipsize(TextUtils.TruncateAt.END);
                            if (com.xunmeng.pinduoduo.aop_defensor.l.R("medium", bVar.h) && com.xunmeng.pinduoduo.personal_center.util.e.w()) {
                                textView.getPaint().setFakeBoldText(true);
                            }
                            this.o.addView(textView);
                            i3 += (int) textView.getPaint().measureText(textView.getText().toString());
                        } else if (bVar.f19176a == 2 && !TextUtils.isEmpty(bVar.e)) {
                            q();
                            ImageView imageView = new ImageView(this.itemView.getContext());
                            int dip2px = ScreenUtil.dip2px(bVar.f);
                            GlideUtils.with(this.itemView.getContext()).load(bVar.e).override(dip2px, ScreenUtil.dip2px(bVar.g)).build().into(imageView);
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                            int dip2px2 = ScreenUtil.dip2px(1.0f);
                            layoutParams.rightMargin = dip2px2;
                            layoutParams.leftMargin = dip2px2;
                            this.o.addView(imageView, layoutParams);
                            i3 += bVar.f + dip2px + layoutParams.leftMargin + layoutParams.rightMargin;
                        } else if (bVar.f19176a == 3) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074lJ", "0");
                            if (this.b == null) {
                                this.b = new CountDownTextView(this.itemView.getContext());
                            }
                            this.b.setTextColor(com.xunmeng.pinduoduo.util.r.b(bVar.d, -10987173));
                            this.b.setTextSize(1, bVar.c);
                            this.b.setSingleLine();
                            this.b.setMaxLines(1);
                            this.b.setEllipsize(TextUtils.TruncateAt.END);
                            this.b.setCountDownListener(new CountDownListener() { // from class: com.xunmeng.pinduoduo.personal_center.c.d.2
                                @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                                public void onFinish() {
                                    d.this.i();
                                }

                                @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                                public void onTick(long j3, long j4) {
                                    super.onTick(j3, j4);
                                    d.this.b.setText(com.xunmeng.pinduoduo.personal_center.util.e.a(j3 - j4));
                                }
                            });
                            this.b.stopResetInterval();
                            this.b.start(j, 100L);
                            int measureText = (int) (this.b.getPaint().measureText("00:00:00") + ScreenUtil.dip2px(1.0f));
                            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(measureText, -2);
                            layoutParams2.leftMargin = ScreenUtil.dip2px(1.0f);
                            this.o.addView(this.b, layoutParams2);
                            i3 += measureText + layoutParams2.leftMargin;
                        }
                    }
                    z = false;
                }
                int childCount = this.o.getChildCount();
                for (int i4 = 0; i3 > displayWidth && i4 < 6; i4++) {
                    i3 = 0;
                    for (int i5 = 0; i5 < childCount && i4 < 3; i5++) {
                        View childAt = this.o.getChildAt(i5);
                        if (childAt instanceof CountDownTextView) {
                            ((CountDownTextView) childAt).setTextSize(1, ScreenUtil.px2dip(countDownTextView.getTextSize()) - 1);
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                            marginLayoutParams.width -= ScreenUtil.dip2px(1.0f);
                            childAt.setLayoutParams(marginLayoutParams);
                            i = marginLayoutParams.width;
                            i2 = marginLayoutParams.leftMargin;
                        } else {
                            if (childAt instanceof TextView) {
                                TextView textView2 = (TextView) childAt;
                                textView2.setTextSize(1, ScreenUtil.px2dip(textView2.getTextSize()) - 1);
                                i3 = (int) (i3 + textView2.getPaint().measureText(textView2.getText().toString()));
                            } else if (childAt instanceof ImageView) {
                                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                                layoutParams3.width -= ScreenUtil.dip2px(1.0f);
                                layoutParams3.height = (int) (layoutParams3.width * ((layoutParams3.height * 1.0f) / layoutParams3.width));
                                childAt.setLayoutParams(layoutParams3);
                                i = layoutParams3.width + layoutParams3.leftMargin;
                                i2 = layoutParams3.rightMargin;
                            }
                        }
                        i3 += i + i2;
                    }
                    if (i4 >= 3) {
                        ViewGroup viewGroup = this.o;
                        View childAt2 = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
                        if (childAt2 instanceof ImageView) {
                            this.o.removeView(childAt2);
                        }
                    }
                }
                return;
            }
            return;
        }
        q();
        this.o.setVisibility(8);
        this.f19137a.setVisibility(0);
        if (!this.d.isDisableCountDown() && j > j2) {
            this.f19137a.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#58595B"));
            this.f19137a.setCountDownListener(new CountDownListener() { // from class: com.xunmeng.pinduoduo.personal_center.c.d.3
                @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                public void onFinish() {
                    d.this.i();
                }

                @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                public void onTick(long j3, long j4) {
                    super.onTick(j3, j4);
                    String a2 = com.xunmeng.pinduoduo.personal_center.util.e.a(j3 - j4);
                    int indexOf = d.this.d.getOrderPrompt().indexOf("${HH}:${MM}:${SS.S}");
                    SpannableString spannableString = new SpannableString(d.this.d.getOrderPrompt().replace("${HH}:${MM}:${SS.S}", a2));
                    if (indexOf > 0) {
                        spannableString.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.aop_defensor.h.a("#e02e24")), indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m(a2) + indexOf, 33);
                        spannableString.setSpan(new AbsoluteSizeSpan(13, true), indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m(a2) + indexOf, 33);
                    }
                    d.this.f19137a.setText(spannableString);
                }
            });
            this.f19137a.stopResetInterval();
            this.f19137a.start(j, 100L);
            return;
        }
        this.f19137a.setText(this.d.getOrderPrompt().replace("${HH}:${MM}:${SS.S}", com.pushsdk.a.d));
        this.f19137a.stopResetInterval();
    }

    private void s() {
        final String buttonMetricInfo;
        if (com.xunmeng.pinduoduo.personal_center.util.e.A()) {
            if (TextUtils.isEmpty(this.d.getBriefPrompt())) {
                this.m.setVisibility(8);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, this.d.getBriefPrompt());
                this.m.setVisibility(0);
                final IEventTrack.Builder h = h(t(this.d.getButtonMetricInfo()));
                h.impr().track();
                this.m.setOnClickListener(new View.OnClickListener(this, h) { // from class: com.xunmeng.pinduoduo.personal_center.c.e

                    /* renamed from: a  reason: collision with root package name */
                    private final d f19143a;
                    private final IEventTrack.Builder b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f19143a.k(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f19143a = this;
                        this.b = h;
                    }
                });
            }
            this.c.setVisibility(0);
            final boolean useSelfUrlAndMetric = this.d.getUseSelfUrlAndMetric();
            OrderBannerData orderBannerData = this.d;
            if (useSelfUrlAndMetric) {
                buttonMetricInfo = orderBannerData.getCellMetricInfo();
            } else {
                buttonMetricInfo = orderBannerData.getButtonMetricInfo();
            }
            final IEventTrack.Builder h2 = h(t(buttonMetricInfo));
            if (useSelfUrlAndMetric) {
                h2.impr().track();
            }
            this.c.setOnClickListener(new View.OnClickListener(this, useSelfUrlAndMetric, buttonMetricInfo, h2) { // from class: com.xunmeng.pinduoduo.personal_center.c.f

                /* renamed from: a  reason: collision with root package name */
                private final d f19144a;
                private final boolean b;
                private final String c;
                private final IEventTrack.Builder d;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f19144a.j(this.b, this.c, this.d, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19144a = this;
                    this.b = useSelfUrlAndMetric;
                    this.c = buttonMetricInfo;
                    this.d = h2;
                }
            });
            return;
        }
        if (TextUtils.isEmpty(this.d.getBriefPrompt())) {
            this.m.setVisibility(8);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, this.d.getBriefPrompt());
            this.m.setVisibility(0);
        }
        JSONObject jSONObject = null;
        String buttonMetricInfo2 = this.d.getButtonMetricInfo();
        try {
            Logger.logI("Personal.GroupOrderViewHolder", "metricInfo:" + buttonMetricInfo2, "0");
            jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(buttonMetricInfo2);
        } catch (JSONException unused) {
            Logger.logE("Personal.GroupOrderViewHolder", "getMetricInfo JSONException metricInfo:" + buttonMetricInfo2, "0");
        }
        this.c.setVisibility(0);
        final IEventTrack.Builder h3 = h(jSONObject);
        h3.impr().track();
        this.c.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.personal_center.c.d.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (aa.a()) {
                    return;
                }
                RouterService.getInstance().go(d.this.e, d.this.d.getButtonUrl(), h3.click().track());
            }
        });
    }

    private JSONObject t(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Logger.logI("Personal.GroupOrderViewHolder", "metricInfo:" + str, "0");
            return com.xunmeng.pinduoduo.aop_defensor.k.a(str);
        } catch (JSONException unused) {
            Logger.logE("Personal.GroupOrderViewHolder", "getMetricInfo JSONException metricInfo:" + str, "0");
            return null;
        }
    }

    private void u() {
        int index = this.d.getIndex();
        if (-1 == index) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.n, 8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.n, 0);
        float displayWidth = ScreenUtil.getDisplayWidth() / 5;
        this.n.setTranslationX(((index * displayWidth) + (displayWidth / 2.0f)) - ScreenUtil.dip2px(8.35f));
    }

    public void g(OrderBannerData orderBannerData) {
        this.d = orderBannerData;
        p();
    }

    public void i() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074m8", "0");
        final int height = this.itemView.getHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(height, 0.0f);
        ofFloat.setDuration(500L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.personal_center.c.d.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewGroup.LayoutParams layoutParams = d.this.itemView.getLayoutParams();
                layoutParams.height = (int) ((1.0f - valueAnimator.getAnimatedFraction()) * height);
                d.this.itemView.setLayoutParams(layoutParams);
                d.this.c.setAlpha(1.0f - valueAnimator.getAnimatedFraction());
            }
        });
        ofFloat.start();
    }

    public d(View view) {
        super(view);
        this.b = null;
        this.e = this.itemView.getContext();
        this.l = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909e9);
        this.f19137a = (CountDownTextView) view.findViewById(R.id.pdd_res_0x7f091744);
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f091743);
        if (!com.xunmeng.pinduoduo.personal_center.util.e.A()) {
            this.m.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.personal_center.c.d.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    d.this.c.performClick();
                }
            });
        }
        if (com.xunmeng.pinduoduo.personal_center.util.e.q()) {
            this.m.setPadding(ScreenUtil.dip2px(9.0f), 0, ScreenUtil.dip2px(9.0f), 0);
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090dd9);
        this.c = linearLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams();
        marginLayoutParams.topMargin = -ScreenUtil.dip2px(22.0f);
        this.c.setLayoutParams(marginLayoutParams);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f091da3);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) findViewById.getLayoutParams();
        marginLayoutParams2.bottomMargin = ScreenUtil.dip2px(8.0f);
        findViewById.setLayoutParams(marginLayoutParams2);
        this.n = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c5a);
        this.o = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091d73);
        float displayWidth = ScreenUtil.getDisplayWidth() / 5;
        this.n.setTranslationX((displayWidth + (displayWidth / 2.0f)) - ScreenUtil.dip2px(8.35f));
    }

    public IEventTrack.Builder h(JSONObject jSONObject) {
        IEventTrack.Builder with = ITracker.event().with(this.e);
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                with.append(next, jSONObject.optString(next));
            }
        }
        with.append("order_sn", this.d.getOrderSn());
        return with;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(boolean z, String str, IEventTrack.Builder builder, View view) {
        String buttonUrl;
        if (aa.a()) {
            return;
        }
        OrderBannerData orderBannerData = this.d;
        if (z) {
            buttonUrl = orderBannerData.getCellUrl();
        } else {
            buttonUrl = orderBannerData.getButtonUrl();
        }
        Logger.logI("Personal.GroupOrderViewHolder", "useSelfUrlAndMetric: " + z + ",cellMetricInfo: " + str + ",url: " + buttonUrl, "0");
        RouterService.getInstance().go(this.e, buttonUrl, builder.click().track());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(IEventTrack.Builder builder, View view) {
        if (aa.a()) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074mj", "0");
        RouterService.getInstance().go(this.e, this.d.getButtonUrl(), builder.click().track());
    }
}
