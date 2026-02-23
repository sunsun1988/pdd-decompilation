package com.xunmeng.pinduoduo.effectservice_cimpl.d;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.effect_plgx.External;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static final String g = g.a("EffectServiceFileUtils");

    public static void a(String str) {
        if (str != null) {
            File file = new File(str);
            if (l.G(file) && file.isFile()) {
                External.instance.storage().delete(file, g);
            }
        }
    }

    public static String b(String str) {
        return l.i(String.valueOf(str)) + "_" + System.currentTimeMillis() + ".zip";
    }

    public static String c() {
        return External.instance.storage().getFilesDir().getAbsolutePath() + File.separator + "magic_video_effects" + File.separator;
    }

    public static String d(String str) {
        return External.instance.storage().getFilesDir().getAbsolutePath() + File.separator + "magic_video_unzip_effects" + File.separator + str + File.separator;
    }

    public static String e() {
        return External.instance.storage().getFilesDir().getAbsolutePath() + File.separator + "fonts" + File.separator;
    }

    public static boolean f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return l.G(new File(str));
    }
}
