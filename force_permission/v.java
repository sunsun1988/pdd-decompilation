package com.xunmeng.pinduoduo.force_permission;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class v {
    public static boolean b(String str) {
        if (!TextUtils.equals("main_baidu_seo", str) && str.contains("baidu")) {
            return true;
        }
        return false;
    }

    private static List<String> d() {
        return Arrays.asList("qihu360", "baidu", "pp", "lsd", "appchina", "anzhi", "zgyd", "jl_yoyo", "jl", "cz", "sg", "coolsafe", "google", "gw", "main_guanwang", "main_baidu_seo", "oppo", "vivo", "hw", "honor", "xm", "mz", "yyb", "yyb_hengli_yyb", "sx");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a() {
        if (g.t() != 0 && c()) {
            return true;
        }
        return false;
    }

    private static boolean c() {
        List<String> fromJson2List;
        String c = com.xunmeng.pinduoduo.basekit.a.b.b().c();
        if (TextUtils.isEmpty(c)) {
            return false;
        }
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("base.privacy_policy_channels", com.pushsdk.a.d);
        if (TextUtils.isEmpty(y)) {
            fromJson2List = d();
        } else {
            fromJson2List = JSONFormatUtils.fromJson2List(y, String.class);
        }
        if (!fromJson2List.contains(c) && !b(c)) {
            return false;
        }
        return true;
    }
}
