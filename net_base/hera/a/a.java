package com.xunmeng.pinduoduo.net_base.hera.a;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static boolean a(String str, String str2) {
        String b;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (l.R(str, str2)) {
                return true;
            }
            if (str2.contains("{0}")) {
                int indexOf = str2.indexOf(123);
                if (indexOf == -1) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074aI\u0005\u0007%s", "0", str2);
                    b = com.pushsdk.a.d;
                } else {
                    b = i.b(str2, 0, indexOf);
                }
                if (str.startsWith(b)) {
                    String str3 = "^" + str2.replace("{0}", "([^/]+?)") + "$";
                    try {
                        if (Pattern.compile(str3).matcher(str).matches()) {
                            return true;
                        }
                    } catch (Throwable th) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00074aM\u0005\u0007%s\u0005\u0007%s", "0", l.r(th), str3);
                    }
                }
            }
        }
        return false;
    }

    public static boolean b(String str, List<String> list) {
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            if (list.contains(str)) {
                return true;
            }
            Iterator V = l.V(list);
            while (V.hasNext()) {
                String str2 = (String) V.next();
                if (str2.contains("{0}")) {
                    int indexOf = str2.indexOf(123);
                    if (indexOf == -1) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00074aI\u0005\u0007%s", "0", str2);
                    } else if (str.startsWith(i.b(str2, 0, indexOf))) {
                        String str3 = "^" + str2.replace("{0}", "([^/]+?)") + "$";
                        try {
                            if (Pattern.compile(str3).matcher(str).matches()) {
                                return true;
                            }
                        } catch (Throwable th) {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00074aM\u0005\u0007%s\u0005\u0007%s", "0", l.r(th), str3);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return false;
    }
}
