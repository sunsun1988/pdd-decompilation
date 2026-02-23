package com.xunmeng.pinduoduo.effect.effect_ui.font.b;

import android.text.TextUtils;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.effect_core_api.foundation.d;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import com.xunmeng.pinduoduo.effect.base.api.support.def.EffectBiz;
import com.xunmeng.pinduoduo.effect.effect_ui.font.utils.b;
import java.io.File;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static final String d = b.a("EffectFontStatistics");

    public static void a(String str, String str2) {
        String str3;
        try {
            HashMap hashMap = new HashMap();
            String str4 = "UNKNOWN##default";
            if (!TextUtils.isEmpty(str)) {
                str4 = EffectBiz.b(str);
            }
            String str5 = EBizType.UNKNOWN_BIZCODE;
            if (!TextUtils.isEmpty(str)) {
                str5 = EffectBiz.c(str);
            }
            hashMap.put("bizType", str4);
            hashMap.put("sceneId", str5);
            hashMap.put("eType", "effectFont");
            hashMap.put("status", "SUCCESS");
            try {
                str3 = new File(str2).getName();
            } catch (Exception e) {
                com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(e, "EffectFont");
                str3 = str2;
            }
            hashMap.put("template", str3);
            HashMap hashMap2 = new HashMap();
            hashMap2.put("wholePath", str2);
            d.a().PMM().a(new c.a().q(70106L).l(hashMap).n(hashMap2).v());
            d.a().LOG().f(d, "reportTemplateApply called with: templateFolderName = %s", str2);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(th, "reportTemplateApply");
        }
    }

    public static void b(String str, String str2, int i) {
        String str3;
        try {
            HashMap hashMap = new HashMap();
            String str4 = "UNKNOWN##default";
            if (!TextUtils.isEmpty(str)) {
                str4 = EffectBiz.b(str);
            }
            String str5 = EBizType.UNKNOWN_BIZCODE;
            if (!TextUtils.isEmpty(str)) {
                str5 = EffectBiz.c(str);
            }
            hashMap.put("bizType", str4);
            hashMap.put("sceneId", str5);
            hashMap.put("eType", "effectFont");
            hashMap.put("status", "FAIL");
            hashMap.put(Consts.ERRPR_CODE, i + com.pushsdk.a.d);
            try {
                str3 = new File(str2).getName();
            } catch (Exception e) {
                com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(e, "EffectFont");
                str3 = str2;
            }
            hashMap.put("template", str3);
            HashMap hashMap2 = new HashMap();
            if (i == 1) {
                hashMap2.put("error", "file_not_exist");
            } else if (i == 2) {
                hashMap2.put("error", "json_parse_failed");
            } else {
                hashMap2.put("error", "unknown code: " + i);
            }
            hashMap2.put("wholePath", str2);
            d.a().PMM().a(new c.a().q(70106L).l(hashMap).n(hashMap2).v());
            d.a().LOG().f(d, "reportTemplateApply called with: templateFolderName = %s , error = %s", str2, Integer.valueOf(i));
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(th, "reportTemplateApplyError");
        }
    }

    public static void c(String str, String str2, String str3, boolean z, boolean z2, float f) {
        String str4;
        String str5;
        try {
            HashMap hashMap = new HashMap();
            String str6 = "UNKNOWN##default";
            if (!TextUtils.isEmpty(str)) {
                str6 = EffectBiz.b(str);
            }
            String str7 = EBizType.UNKNOWN_BIZCODE;
            if (!TextUtils.isEmpty(str)) {
                str7 = EffectBiz.c(str);
            }
            hashMap.put("bizType", str6);
            hashMap.put("sceneId", str7);
            hashMap.put("eType", "effectTypeface");
            if (z) {
                str4 = "SUCCESS";
            } else {
                str4 = "FAIL";
            }
            hashMap.put("success", str4);
            if (z2) {
                str5 = "cache";
            } else {
                str5 = "fetch";
            }
            hashMap.put("status", str5);
            hashMap.put("playType", str3);
            try {
                str2 = new File(str2).getName();
            } catch (Exception e) {
                com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(e, "EffectFont");
            }
            hashMap.put("template", str2);
            HashMap hashMap2 = new HashMap();
            hashMap2.put("duration_fetch", Float.valueOf(f));
            d.a().PMM().a(new c.a().q(70106L).l(hashMap).p(hashMap2).v());
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(th, "reportTypefaceResult");
        }
    }
}
