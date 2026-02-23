package com.xunmeng.pinduoduo.timeline.view.template;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.AdsConfig;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.util.ae;
import com.xunmeng.pinduoduo.social.common.util.ap;
import com.xunmeng.pinduoduo.social.common.util.z;
import com.xunmeng.pinduoduo.social.common.view.template.HorizontalCardTypeView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsHorizontalCardTypeView extends HorizontalCardTypeView {
    private Moment y;
    private String z;

    public MomentsHorizontalCardTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int A(Moment moment) {
        int i = 0;
        if (moment == null) {
            return 0;
        }
        List<UniversalDetailConDef> templateDetail = moment.getTemplateDetail();
        if (templateDetail != null && !templateDetail.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(templateDetail);
            while (V.hasNext()) {
                UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) V.next();
                if (universalDetailConDef != null) {
                    String type = universalDetailConDef.getType();
                    if (!TextUtils.isEmpty(type) && TextUtils.equals(type, "card")) {
                        i++;
                    }
                }
            }
        }
        return i;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.template.HorizontalCardTypeView
    protected boolean l() {
        return ap.b(this.y);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.template.HorizontalCardTypeView
    protected int m() {
        return A(this.y);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.template.HorizontalCardTypeView
    protected int n() {
        Moment moment = this.y;
        if (moment == null || !ap.b(moment)) {
            return -1;
        }
        AdsConfig adsConfig = this.y.getAdsConfig();
        int i = 0;
        if (adsConfig != null) {
            i = adsConfig.getAdsType();
        }
        if (1 == i || 2 != i) {
            return -1;
        }
        return 12;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.template.HorizontalCardTypeView
    protected Map<String, String> o() {
        String str;
        String str2;
        String str3;
        boolean b = ap.b(this.y);
        String str4 = com.pushsdk.a.d;
        if (b) {
            EventTrackSafetyUtils.Builder g = com.xunmeng.pinduoduo.social.common.util.h.g(getContext(), this.y);
            if (this.y.getAdsConfig() != null && g != null) {
                if (1 == this.y.getAdsConfig().getAdsType()) {
                    EventTrackSafetyUtils.Builder append = g.pageElSn(3716074).append("ad", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.y.getAdsConfig()).h(a.f25033a).j(com.pushsdk.a.d));
                    if (!TextUtils.isEmpty(this.i)) {
                        str3 = this.i;
                    } else {
                        str3 = com.pushsdk.a.d;
                    }
                    EventTrackSafetyUtils.Builder append2 = append.append("brand_id", str3);
                    if (!TextUtils.isEmpty(this.h)) {
                        str4 = this.h;
                    }
                    return append2.append("mall_id", str4).click().track();
                } else if (2 == this.y.getAdsConfig().getAdsType()) {
                    return g.pageElSn(3716077).append("ad", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.y.getAdsConfig()).h(b.f25034a).j(com.pushsdk.a.d)).click().track();
                } else {
                    if (3 == this.y.getAdsConfig().getAdsType()) {
                        EventTrackSafetyUtils.Builder append3 = g.pageElSn(3716076).append("ad", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.y.getAdsConfig()).h(c.f25035a).j(com.pushsdk.a.d));
                        if (!TextUtils.isEmpty(this.f)) {
                            str2 = this.f;
                        } else {
                            str2 = com.pushsdk.a.d;
                        }
                        EventTrackSafetyUtils.Builder append4 = append3.append("goods_id", str2);
                        if (!TextUtils.isEmpty(this.h)) {
                            str4 = this.h;
                        }
                        return append4.append("mall_id", str4).click().track();
                    }
                }
            }
        } else {
            EventTrackSafetyUtils.Builder c = com.xunmeng.pinduoduo.social.common.util.h.c(getContext(), this.y);
            if (c != null) {
                if (this.j != null && this.j.clickTrackRequired()) {
                    return c.pageElSn(this.j.getPageElSn()).append(ae.e(this.j.getParams())).click().track();
                }
                EventTrackSafetyUtils.Builder pageElSn = c.pageElSn(2413097);
                if (!TextUtils.isEmpty(this.f)) {
                    str = this.f;
                } else {
                    str = com.pushsdk.a.d;
                }
                EventTrackSafetyUtils.Builder append5 = pageElSn.append("goods_id", str);
                if (!TextUtils.isEmpty(this.h)) {
                    str4 = this.h;
                }
                append5.append("mall_id", str4);
                return c.click().track();
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.template.HorizontalCardTypeView
    protected void q() {
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.y).h(d.f25036a).h(e.f25037a).j(null);
        if (!TextUtils.isEmpty(this.f) && str != null && !TextUtils.isEmpty(str)) {
            String valueOf = String.valueOf(2413097);
            if (this.j != null && this.j.clickTrackRequired() && this.j.getPageElSn() > 0) {
                valueOf = String.valueOf(this.j.getPageElSn());
            }
            z.b(getContext(), "click", this.z, valueOf, str, String.valueOf(this.f), p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.y).h(f.f25038a).j(-1L)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.y).h(g.f25039a).j(com.pushsdk.a.d));
        }
    }

    public void x(UniversalDetailConDef universalDetailConDef, Moment moment, String str) {
        this.y = moment;
        this.z = str;
        super.k(universalDetailConDef);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.template.HorizontalCardTypeView
    protected EventTrackSafetyUtils.Builder p() {
        return com.xunmeng.pinduoduo.social.common.util.h.c(getContext(), this.y);
    }

    public MomentsHorizontalCardTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
