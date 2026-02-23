package com.xunmeng.pinduoduo.arch.vita.utils;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    private static List<String> d = new ArrayList();

    static {
        c();
        Configuration.getInstance().staticRegisterListener("vita.ignore_comp_sub_md5", false, new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.arch.vita.utils.f.1
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072D7\u0005\u0007%s", "0", str);
                f.c();
            }
        });
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) < 12) {
            return str;
        }
        if (d.contains(com.xunmeng.pinduoduo.vita.patch.b.b.b(com.xunmeng.pinduoduo.aop_defensor.i.a(str, 12)))) {
            return com.xunmeng.pinduoduo.vita.patch.b.b.b(str);
        }
        return str;
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str) || com.xunmeng.pinduoduo.aop_defensor.l.m(str) < 12) {
            return false;
        }
        return d.contains(com.xunmeng.pinduoduo.vita.patch.b.b.b(com.xunmeng.pinduoduo.aop_defensor.i.a(str, 12)));
    }

    public static void c() {
        String configuration = Configuration.getInstance().getConfiguration("vita.ignore_comp_sub_md5", "[\"f2a7a9465bd586e2c20fe329b4c06b4e\",\"353fea5deb6fec2344fc91d32fad995e\",\"d97761eaa60e040d2c542b03958dab46\",\"7f671b7bcfc947f3a8d3dda5baa60712\",\"302d7b1d081ad80d5c79b0a470f02ec8\"]");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072CN\u0005\u0007%s", "0", configuration);
        List<String> list = (List) o.c(configuration, new TypeToken<List<String>>() { // from class: com.xunmeng.pinduoduo.arch.vita.utils.b_0$2
        }.getType());
        if (list == null) {
            list = d;
        }
        d = list;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Dj\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list)));
    }
}
