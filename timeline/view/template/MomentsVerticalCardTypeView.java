package com.xunmeng.pinduoduo.timeline.view.template;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.util.ae;
import com.xunmeng.pinduoduo.social.common.util.ap;
import com.xunmeng.pinduoduo.social.common.util.z;
import com.xunmeng.pinduoduo.social.common.view.template.VerticalCardTypeView;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsVerticalCardTypeView extends VerticalCardTypeView {
    private Moment I;
    private String J;

    public MomentsVerticalCardTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.template.VerticalCardTypeView
    protected void B() {
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.I).h(j.f25041a).h(k.f25042a).j(null);
        if (!TextUtils.isEmpty(this.s) && str != null && !TextUtils.isEmpty(str)) {
            String valueOf = String.valueOf(2413097);
            if (this.w != null && this.w.clickTrackRequired() && this.w.getPageElSn() > 0) {
                valueOf = String.valueOf(this.w.getPageElSn());
            }
            z.b(getContext(), "click", this.J, valueOf, str, String.valueOf(this.s), p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.I).h(l.f25043a).j(-1L)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.I).h(m.f25044a).j(com.pushsdk.a.d));
        }
    }

    public void H(UniversalDetailConDef universalDetailConDef, Moment moment, String str, float f) {
        this.I = moment;
        this.J = str;
        super.x(universalDetailConDef, f);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.template.VerticalCardTypeView
    protected boolean y() {
        return ap.b(this.I);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.template.VerticalCardTypeView
    protected Map<String, String> z() {
        String str;
        String str2;
        boolean b = ap.b(this.I);
        String str3 = com.pushsdk.a.d;
        if (b) {
            EventTrackSafetyUtils.Builder g = com.xunmeng.pinduoduo.social.common.util.h.g(getContext(), this.I);
            if (this.I.getAdsConfig() != null && g != null && 3 == this.I.getAdsConfig().getAdsType()) {
                EventTrackSafetyUtils.Builder append = g.pageElSn(3716076).append("ad", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.I.getAdsConfig()).h(i.f25040a).j(com.pushsdk.a.d));
                if (!TextUtils.isEmpty(this.s)) {
                    str2 = this.s;
                } else {
                    str2 = com.pushsdk.a.d;
                }
                EventTrackSafetyUtils.Builder append2 = append.append("goods_id", str2);
                if (!TextUtils.isEmpty(this.u)) {
                    str3 = this.u;
                }
                return append2.append("mall_id", str3).click().track();
            }
        } else {
            EventTrackSafetyUtils.Builder c = com.xunmeng.pinduoduo.social.common.util.h.c(getContext(), this.I);
            if (c != null) {
                if (this.w != null && this.w.clickTrackRequired()) {
                    return c.pageElSn(this.w.getPageElSn()).append(ae.e(this.w.getParams())).click().track();
                }
                EventTrackSafetyUtils.Builder pageElSn = c.pageElSn(2413097);
                if (!TextUtils.isEmpty(this.s)) {
                    str = this.s;
                } else {
                    str = com.pushsdk.a.d;
                }
                EventTrackSafetyUtils.Builder append3 = pageElSn.append("goods_id", str);
                if (!TextUtils.isEmpty(this.u)) {
                    str3 = this.u;
                }
                return append3.append("mall_id", str3).click().track();
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.template.VerticalCardTypeView
    protected EventTrackSafetyUtils.Builder A() {
        return com.xunmeng.pinduoduo.social.common.util.h.c(getContext(), this.I);
    }

    public MomentsVerticalCardTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
