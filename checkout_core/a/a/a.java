package com.xunmeng.pinduoduo.checkout_core.a.a;

import android.app.Activity;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.checkout_core.a.b;
import com.xunmeng.pinduoduo.checkout_core.widget.a.c;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import com.xunmeng.pinduoduo.sku_service.entity.i;
import com.xunmeng.pinduoduo.ui.span.GlideCenterImageSpan;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public boolean f13162a = false;
    private List<c> e = new ArrayList();
    private int f = 0;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.checkout_core.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0566a {
        void a(boolean z, String str);
    }

    private SpannableStringBuilder g(TextView textView, List<DisplayItem> list) {
        if (list != null && !list.isEmpty()) {
            return d(list, textView.getContext().getResources().getColor(R.color.pdd_res_0x7f0600cb), textView);
        }
        return null;
    }

    public SpannableStringBuilder d(List<? extends i> list, int i, TextView textView) {
        float richTxtSize;
        c cVar;
        boolean z;
        float f;
        if (list != null && !list.isEmpty()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                i iVar = (i) V.next();
                if (iVar != null) {
                    String iconString = iVar.getIconString();
                    int iconWidth = iVar.getIconWidth();
                    int iconHeight = iVar.getIconHeight();
                    if (!TextUtils.isEmpty(iconString) && iconWidth > 0 && iconHeight > 0) {
                        float f2 = iconWidth;
                        GlideCenterImageSpan glideCenterImageSpan = new GlideCenterImageSpan(textView, new GlideCenterImageSpan.a().n(iconString).l(ScreenUtil.dip2px(iconHeight)).k(ScreenUtil.dip2px(f2)).q(ScreenUtil.dip2px(4.0f)).r(ScreenUtil.dip2px(4.0f)), null);
                        SpannableString spannableString = new SpannableString("image_tag");
                        spannableString.setSpan(glideCenterImageSpan, 0, l.m("image_tag"), 33);
                        this.f += ScreenUtil.dip2px(f2) + (ScreenUtil.dip2px(4.0f) * 2);
                        spannableStringBuilder.append((CharSequence) spannableString);
                    } else if (!TextUtils.isEmpty(iVar.getRichTxt())) {
                        SpannableString spannableString2 = new SpannableString(iVar.getRichTxt());
                        int b = r.b(iVar.getRichColor(), i);
                        int b2 = r.b(iVar.getRichBgColor(), 0);
                        if (this.f13162a) {
                            richTxtSize = 18.0f;
                        } else {
                            richTxtSize = iVar.getRichTxtSize();
                        }
                        float dip2px = ScreenUtil.dip2px(richTxtSize);
                        if (b.j()) {
                            Boolean bold = iVar.getBold();
                            boolean z2 = true;
                            if (bold != null && p.g(bold)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (b2 != 0) {
                                f = ScreenUtil.dip2px(6.0f);
                            } else {
                                z2 = false;
                                f = 0.0f;
                            }
                            cVar = c.d().A(dip2px).t(b).v(b2).H(z).B(f).C(0.0f).E(z2).I();
                        } else {
                            cVar = new c(dip2px, b, b2, false);
                        }
                        spannableString2.setSpan(cVar, 0, spannableString2.length(), 33);
                        this.e.add(cVar);
                        spannableStringBuilder.append((CharSequence) spannableString2);
                    }
                }
            }
            return spannableStringBuilder;
        }
        return new SpannableStringBuilder(com.pushsdk.a.d);
    }

    public static void b(Activity activity, String str, int i, String str2, String str3, int i2, InterfaceC0566a interfaceC0566a) {
        if (x.a(activity) && !TextUtils.isEmpty(str) && (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3))) {
            String str4 = "pdd_mall_lego_pages.html?lego_minversion=5.78.0&minversion=5.78.0&lego_type=v8&lego_ssr_api=%2Fapi%2Fpdd_mall_lego_pages%2Fget_config%2Fjoin_member_popup&mall_id=" + str + "&scene_id=" + i + "&merchant_tag=" + i2;
            if (!TextUtils.isEmpty(str3)) {
                str4 = str4 + "&coupon_batches=" + Uri.encode(str3);
            } else if (!TextUtils.isEmpty(str2)) {
                str4 = str4 + "&coupon_batch_sn=" + Uri.encode(str2);
            }
            j.w().b(str4).c("pdd_mall_page_join_member_window").i().l().o(500).A(activity);
            interfaceC0566a.a(true, "pull join member dialog success");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000734r", "0");
        interfaceC0566a.a(false, "request param invalid");
    }

    public boolean c(List<DisplayItem> list, TextView textView) {
        if (b.l()) {
            this.e.clear();
        }
        textView.setText(g(textView, list), TextView.BufferType.SPANNABLE);
        if (textView.getParent() instanceof ViewGroup) {
            if (this.f13162a) {
                ((ViewGroup) textView.getParent()).measure(View.MeasureSpec.makeMeasureSpec(ScreenUtil.getDisplayWidthV2(textView.getContext()), 1073741824), View.MeasureSpec.makeMeasureSpec(ScreenUtil.dip2px(56.0f), 1073741824));
            } else {
                ((ViewGroup) textView.getParent()).measure(View.MeasureSpec.makeMeasureSpec(ScreenUtil.getDisplayWidthV2(textView.getContext()), 1073741824), View.MeasureSpec.makeMeasureSpec(ScreenUtil.dip2px(48.0f), 1073741824));
            }
        }
        int measuredWidth = ((textView.getMeasuredWidth() - textView.getPaddingLeft()) - textView.getPaddingRight()) - this.f;
        if (this.e.isEmpty()) {
            return false;
        }
        boolean z = false;
        for (int u = l.u(this.e) - 1; u >= 0; u--) {
            c cVar = (c) l.y(this.e, u);
            if (cVar.c <= measuredWidth) {
                measuredWidth -= cVar.c;
            } else {
                cVar.c = measuredWidth - 1;
                textView.requestLayout();
                if (textView.getText() != null) {
                    measuredWidth = 0;
                    z = true;
                } else {
                    measuredWidth = 0;
                }
            }
        }
        return z;
    }
}
