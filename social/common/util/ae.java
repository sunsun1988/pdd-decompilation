package com.xunmeng.pinduoduo.social.common.util;

import android.content.Context;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.UniversalTemplateTrackInfo;
import com.xunmeng.pinduoduo.social.common.entity.template.ComplexElementDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalElementDef;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ae {
    public static void a(Context context, Moment moment) {
        UniversalTemplateTrackInfo d;
        if (moment == null) {
            return;
        }
        List<UniversalDetailConDef> templateDetail = moment.getTemplateDetail();
        if (!templateDetail.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(templateDetail);
            while (V.hasNext()) {
                UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) V.next();
                if (universalDetailConDef != null) {
                    UniversalTemplateTrackInfo b = b(universalDetailConDef);
                    if (b != null && b.implTrackRequired()) {
                        h.a(context, moment).pageElSn(b.getPageElSn()).append(e(b.getParams())).impr().track();
                    }
                    List<UniversalElementDef> content = universalDetailConDef.getContent();
                    if (!content.isEmpty()) {
                        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(content);
                        while (V2.hasNext()) {
                            UniversalElementDef universalElementDef = (UniversalElementDef) V2.next();
                            if (universalElementDef != null && (d = d(universalElementDef.getTrackInfo())) != null && d.implTrackRequired()) {
                                h.a(context, moment).pageElSn(d.getPageElSn()).append(e(d.getParams())).impr().track();
                            }
                        }
                    }
                }
            }
        }
        h(context, moment, moment.getTitle());
        i(context, moment, moment.getDynamicLinkText());
        g(context, moment, moment.getAtInfo());
        i(context, moment, moment.getBroadcastDescription());
    }

    public static UniversalTemplateTrackInfo b(UniversalDetailConDef universalDetailConDef) {
        if (universalDetailConDef != null && universalDetailConDef.getTrackInfo() != null) {
            return d(universalDetailConDef.getTrackInfo());
        }
        return null;
    }

    public static UniversalTemplateTrackInfo c(UniversalElementDef universalElementDef) {
        if (universalElementDef != null && universalElementDef.getTrackInfo() != null) {
            return d(universalElementDef.getTrackInfo());
        }
        return null;
    }

    public static void f(Context context, Moment moment) {
        UniversalTemplateTrackInfo c;
        if (moment == null) {
            return;
        }
        List<UniversalDetailConDef> templateDetail = moment.getTemplateDetail();
        if (templateDetail.isEmpty()) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(templateDetail);
        while (V.hasNext()) {
            UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) V.next();
            if (universalDetailConDef != null) {
                List<ComplexElementDef> complexContent = universalDetailConDef.getComplexContent();
                if (!a.c(complexContent)) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(complexContent);
                    while (V2.hasNext()) {
                        ComplexElementDef complexElementDef = (ComplexElementDef) V2.next();
                        if (complexElementDef != null && ag.k(complexElementDef) && (c = c(complexElementDef)) != null && c.implTrackRequired()) {
                            h.a(context, moment).pageElSn(c.getPageElSn()).append(e(c.getParams())).impr().track();
                        }
                    }
                }
            }
        }
    }

    private static void h(Context context, Moment moment, UniversalDetailConDef universalDetailConDef) {
        if (universalDetailConDef != null) {
            String type = universalDetailConDef.getType();
            if (!TextUtils.isEmpty(type) && TextUtils.equals(type, "title")) {
                j(context, moment, universalDetailConDef);
            }
        }
    }

    private static void i(Context context, Moment moment, UniversalDetailConDef universalDetailConDef) {
        if (universalDetailConDef != null) {
            String type = universalDetailConDef.getType();
            if (!TextUtils.isEmpty(type)) {
                if (TextUtils.equals(type, "text_area") || TextUtils.equals(type, "text_link_area")) {
                    j(context, moment, universalDetailConDef);
                }
            }
        }
    }

    public static UniversalTemplateTrackInfo d(JsonObject jsonObject) {
        if (!c.c(jsonObject)) {
            UniversalTemplateTrackInfo universalTemplateTrackInfo = new UniversalTemplateTrackInfo();
            universalTemplateTrackInfo.setType(c.h(jsonObject, "type", -1));
            if (!c.d(jsonObject, "params")) {
                JsonObject k = c.k(jsonObject, "params");
                if (!c.c(k)) {
                    universalTemplateTrackInfo.setPageElSn(c.g(k, "page_el_sn"));
                    universalTemplateTrackInfo.setParams(k);
                    return universalTemplateTrackInfo;
                }
                return universalTemplateTrackInfo;
            }
            return universalTemplateTrackInfo;
        }
        return null;
    }

    public static Map<String, String> e(JsonObject jsonObject) {
        if (!c.c(jsonObject)) {
            try {
                return JSONFormatUtils.json2Map(com.xunmeng.pinduoduo.aop_defensor.k.a(JSONFormatUtils.toJson(jsonObject)));
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
                return null;
            }
        }
        return null;
    }

    private static void g(Context context, Moment moment, Moment.AtInfo atInfo) {
        UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(atInfo).h(af.f22117a).j(null);
        if (universalDetailConDef != null) {
            i(context, moment, universalDetailConDef);
        }
    }

    private static void j(Context context, Moment moment, UniversalDetailConDef universalDetailConDef) {
        UniversalTemplateTrackInfo d;
        UniversalTemplateTrackInfo b = b(universalDetailConDef);
        if (b != null && b.implTrackRequired()) {
            h.a(context, moment).pageElSn(b.getPageElSn()).append(e(b.getParams())).impr().track();
        }
        List<UniversalElementDef> content = universalDetailConDef.getContent();
        if (content.isEmpty()) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(content);
        while (V.hasNext()) {
            UniversalElementDef universalElementDef = (UniversalElementDef) V.next();
            if (universalElementDef != null) {
                String type = universalElementDef.getType();
                if (!TextUtils.isEmpty(type) && TextUtils.equals(type, PayChannel.IconContentVO.TYPE_TEXT) && (d = d(universalElementDef.getTrackInfo())) != null && d.implTrackRequired()) {
                    h.a(context, moment).pageElSn(d.getPageElSn()).append(e(d.getParams())).impr().track();
                }
            }
        }
    }
}
