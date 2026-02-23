package com.xunmeng.pinduoduo.cs_disperse;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    public static boolean a(String str, String str2, DateFormat dateFormat) {
        if (str != null && l.m(str) == l.m(str2)) {
            try {
                Date parse = dateFormat.parse(str);
                if (parse == null) {
                    return false;
                }
                return str.equals(dateFormat.format(parse));
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static String c(long j) {
        if (j <= 0) {
            return "0";
        }
        return new SimpleDateFormat("HH:mm:ss", Locale.CHINA).format(Long.valueOf(j));
    }

    public static long b(long j, DateFormat dateFormat) {
        try {
            Date parse = dateFormat.parse(c(j));
            if (parse != null) {
                return parse.getTime();
            }
            return 0L;
        } catch (ParseException e) {
            ThrowableExtension.printStackTrace(e);
            return 0L;
        }
    }
}
