package com.xunmeng.pinduoduo.effect.effect_ui.views;

import android.text.TextUtils;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.effect_core_api.c;
import com.xunmeng.effect_core_api.foundation.d;
import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import com.xunmeng.pinduoduo.effect.base.api.support.def.EffectBiz;
import java.io.File;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static final String c = c.a("StickerContainerReporter");

    private static void d(String str, String str2, String str3, String str4, boolean z, Boolean bool) {
        String str5;
        String str6;
        String str7;
        try {
            HashMap hashMap = new HashMap();
            String str8 = "UNKNOWN##default";
            if (!TextUtils.isEmpty(str2)) {
                str8 = EffectBiz.b(str2);
            }
            String str9 = EBizType.UNKNOWN_BIZCODE;
            if (!TextUtils.isEmpty(str2)) {
                str9 = EffectBiz.c(str2);
            }
            hashMap.put("bizType", str8);
            hashMap.put("sceneId", str9);
            hashMap.put("eType", str);
            if (z) {
                str5 = "SUCCESS";
            } else {
                str5 = "FAIL";
            }
            hashMap.put("status", str5);
            if (bool == null) {
                str6 = "unknown";
            } else if (bool.booleanValue()) {
                str6 = "multiple";
            } else {
                str6 = "single";
            }
            hashMap.put("group_type", str6);
            hashMap.put("expFlag", Boolean.toString(d.a().AB().b("ab_cover_with_effect_container_use_multi_sticker_6950", false)));
            try {
                str7 = new File(str3).getName();
            } catch (Exception unused) {
                str7 = str3;
            }
            hashMap.put("template", str7);
            if (!TextUtils.isEmpty(str4)) {
                try {
                    str4 = new File(str4).getName();
                } catch (Exception unused2) {
                }
                hashMap.put("playType2", str4);
            }
            d.a().PMM().a(new c.a().q(70106L).l(hashMap).n(new HashMap()).v());
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(th, "reportStickerApplyInfo");
        }
        d.a().LOG().f(c, "reportStickerApplyInfo called with %s: templateFolderName = %s", str, str3);
    }

    public static void a(String str, String str2, boolean z, Boolean bool) {
        d("effectStickerApply", str, str2, null, z, bool);
    }

    public static void b(String str, String str2, String str3, Boolean bool) {
        d("effectStickerDelete", str, str2, str3, true, bool);
    }
}
