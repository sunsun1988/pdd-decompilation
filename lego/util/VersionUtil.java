package com.xunmeng.pinduoduo.lego.util;

import android.app.PddActivityThread;
import android.net.Uri;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VersionUtil {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private enum LegoType {
        V3("v3", "pdd_lego_v3_container"),
        V8("v8", "pdd_lego_v8_container");
        
        String fragmentType;
        String type;

        static LegoType getEnum(String str) {
            LegoType legoType = V3;
            if (l.R(legoType.type, str)) {
                return legoType;
            }
            LegoType legoType2 = V8;
            if (l.R(legoType2.type, str)) {
                return legoType2;
            }
            return null;
        }

        LegoType(String str, String str2) {
            this.type = str;
            this.fragmentType = str2;
        }
    }

    public static int a(String str, String str2) throws Exception {
        if (str != null && str2 != null) {
            String[] split = str.split("\\.");
            String[] split2 = str2.split("\\.");
            int min = Math.min(split.length, split2.length);
            int i = 0;
            for (int i2 = 0; i2 < min; i2++) {
                i = split[i2].length() - split2[i2].length();
                if (i != 0 || (i = split[i2].compareTo(split2[i2])) != 0) {
                    break;
                }
            }
            if (i == 0) {
                return split.length - split2.length;
            }
            return i;
        }
        throw new Exception("compareVersion error:illegal params.");
    }

    public static boolean c(Uri uri) {
        if (LegoType.getEnum(q.a(uri, "lego_type")) == LegoType.V8) {
            return true;
        }
        return false;
    }

    public static boolean d(Uri uri) {
        if (LegoType.getEnum(q.a(uri, "lego_type")) == LegoType.V3) {
            return false;
        }
        String a2 = q.a(uri, "lego_minversion");
        if (TextUtils.isEmpty(a2)) {
            return true;
        }
        try {
            if (a(VersionUtils.getVersionName(PddActivityThread.getApplication().getApplicationContext()), a2) < 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return false;
        }
    }

    public static String b(String str) {
        LegoType legoType;
        if (TextUtils.isEmpty(str) || (legoType = LegoType.getEnum(q.a(r.a(str), "lego_type"))) == null) {
            return com.pushsdk.a.d;
        }
        return legoType.fragmentType;
    }
}
