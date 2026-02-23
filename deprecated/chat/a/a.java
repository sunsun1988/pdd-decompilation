package com.xunmeng.pinduoduo.deprecated.chat.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.b;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static boolean a(String str) {
        if (!g(str) && !l.R("320875", str)) {
            return false;
        }
        return true;
    }

    public static boolean b(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && l.t(charSequence) >= 1 && l.t(charSequence) < 16) {
            return true;
        }
        return false;
    }

    public static boolean c() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_supprot_predictive_switch_5240", true);
    }

    public static long d() {
        return b.f(com.xunmeng.pinduoduo.apollo.a.l().y("chat.queue_number_interval", GalerieService.APPID_OTHERS), 10L);
    }

    public static boolean e(String str) {
        if (NewAppConfig.c()) {
            if (!l.R("1", str) && !l.R("236902", str) && !l.R("236651", str)) {
                return false;
            }
            return true;
        } else if (!l.R("606", str) && !l.R("320875", str) && !l.R("1", str)) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean f(String str) {
        if (!g(str) && !h(str)) {
            return false;
        }
        return true;
    }

    private static boolean g(String str) {
        return l.R(MConversation.getOfficialMallId(), str);
    }

    private static boolean h(String str) {
        if (NewAppConfig.c()) {
            return l.R("236902", str);
        }
        return l.R("320875", str);
    }
}
