package com.xunmeng.pinduoduo.command_center.internal;

import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f13366a;

    public static boolean b(String str) {
        e c = d.c(new Object[]{str}, null, f13366a, true, 21683);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<String> c2 = c();
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007366\u0005\u0007%s", "0", Integer.valueOf(l.u(c2)));
        return c2.contains(str);
    }

    private static List<String> c() {
        e c = d.c(new Object[0], null, f13366a, true, 21694);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        try {
            String t = m.j().t("app_connect.common_commands", "[\"pnm-app-probe\",\"coverage_stat_patch_a\",\"patch_action\",\"upload_apk_file\",\"get_java_hprof\",\"coverage_xqc_header\",\"upload_dir_detail\",\"pull_app_log\"]");
            if (TextUtils.isEmpty(t)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u0007367", "0");
                return arrayList;
            }
            return (List) com.xunmeng.pinduoduo.arch.config.internal.util.a.b(t, new TypeToken<List<String>>() { // from class: com.xunmeng.pinduoduo.command_center.internal.CommandCommands$1
            }.getType());
        } catch (Exception e) {
            Logger.e("CommandCenter.CommandCommands", "getCommonCommandsList exception", e);
            return arrayList;
        }
    }
}
