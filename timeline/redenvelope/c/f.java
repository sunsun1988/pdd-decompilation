package com.xunmeng.pinduoduo.timeline.redenvelope.c;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f {
    public static void b(TextView textView, Moment.RedEnvelopeInfo redEnvelopeInfo) {
        String inactiveDesc;
        String inactiveTagBgColor;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (redEnvelopeInfo.getStatus() == 0) {
            inactiveDesc = redEnvelopeInfo.getDesc();
        } else {
            inactiveDesc = redEnvelopeInfo.getInactiveDesc();
        }
        Moment.RedEnvelopeInfo.TagTemplate tagTemplate = redEnvelopeInfo.getTagTemplate();
        if (tagTemplate != null && !TextUtils.isEmpty(tagTemplate.getTagText())) {
            spannableStringBuilder.append((CharSequence) tagTemplate.getTagText());
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(tagTemplate.getTagFontSize(), true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(tagTemplate.getTagText()), spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.social.common.util.m.a(tagTemplate.getTagColor(), -2085340)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(tagTemplate.getTagText()), spannableStringBuilder.length(), 33);
            Paint.FontMetricsInt fontMetricsInt = (Paint.FontMetricsInt) com.xunmeng.pinduoduo.arch.foundation.b.f.c(textView.getPaint()).h(g.f24448a).j(null);
            if (redEnvelopeInfo.getStatus() == 0) {
                inactiveTagBgColor = tagTemplate.getTagBgColor();
            } else {
                inactiveTagBgColor = tagTemplate.getInactiveTagBgColor();
            }
            com.xunmeng.pinduoduo.rich.span.g gVar = new com.xunmeng.pinduoduo.rich.span.g(fontMetricsInt, com.xunmeng.pinduoduo.social.common.util.m.a(inactiveTagBgColor, -70219), com.xunmeng.pinduoduo.social.common.util.m.a(tagTemplate.getTagColor(), -2085340), ScreenUtil.dip2px(tagTemplate.getTagFontSize()), ScreenUtil.dip2px(2.0f));
            gVar.b(0, ScreenUtil.dip2px(4.0f));
            spannableStringBuilder.setSpan(gVar, spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(tagTemplate.getTagText()), spannableStringBuilder.length(), 33);
        }
        if (!TextUtils.isEmpty(inactiveDesc)) {
            spannableStringBuilder.append((CharSequence) inactiveDesc);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, spannableStringBuilder);
    }

    public static void d(Context context, Moment moment, com.xunmeng.pinduoduo.social.common.g.d dVar, int i, JSONObject jSONObject, RouterService.a aVar) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("activity_style_", 1);
            jSONObject2.put("support_anim", true);
            jSONObject2.put("from", String.valueOf(i));
            jSONObject2.put("red_envelope_owner_scid", com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment.getUser()).h(h.f24449a).j(com.pushsdk.a.d));
            jSONObject2.put("broadcast_sn", moment.getBroadcastSn());
            jSONObject2.put("tl_timestamp", String.valueOf(moment.getTimestamp()));
            if (jSONObject != null) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject2.putOpt(next, jSONObject.opt(next));
                }
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        RouterService.getInstance().builder(context, "timeline_interaction_red_envelope.html").C(0, 0).s(jSONObject2).y(aVar).r();
    }

    public static void a(FlexibleConstraintLayout flexibleConstraintLayout, Moment.RedEnvelopeInfo redEnvelopeInfo) {
        boolean z;
        int a2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) flexibleConstraintLayout.getLayoutParams();
        if (ScreenUtil.getDisplayWidth(flexibleConstraintLayout.getContext()) <= ScreenUtil.dip2px(375.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            marginLayoutParams.width = -1;
            marginLayoutParams.rightMargin = ScreenUtil.dip2px(12.0f);
        } else {
            marginLayoutParams.width = ScreenUtil.dip2px(301.0f);
            marginLayoutParams.rightMargin = 0;
        }
        flexibleConstraintLayout.setLayoutParams(marginLayoutParams);
        if (redEnvelopeInfo.getStatus() == 0) {
            a2 = com.xunmeng.pinduoduo.social.common.util.m.a(redEnvelopeInfo.getBgColor(), -24260);
        } else {
            a2 = com.xunmeng.pinduoduo.social.common.util.m.a(redEnvelopeInfo.getInactiveBgColor(), -269887);
        }
        flexibleConstraintLayout.getRender().as().f(a2).o();
    }

    public static void c(ImageView imageView, Moment.RedEnvelopeInfo redEnvelopeInfo) {
        String inactivePicUrl;
        if (redEnvelopeInfo.getStatus() == 0) {
            inactivePicUrl = redEnvelopeInfo.getPicUrl();
        } else {
            inactivePicUrl = redEnvelopeInfo.getInactivePicUrl();
        }
        com.xunmeng.pinduoduo.social.common.util.e.a(imageView.getContext()).load(inactivePicUrl).centerCrop().into(imageView);
    }
}
