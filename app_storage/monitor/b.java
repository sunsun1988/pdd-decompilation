package com.xunmeng.pinduoduo.app_storage.monitor;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static List<String> b = new ArrayList();
    private static final List<String> c = Arrays.asList("/data/data/com.xunmeng.pinduoduo/files", "/data/data/com.xunmeng.pinduoduo/cache", "/data/user/0/com.xunmeng.pinduoduo/files", "/data/user/0/com.xunmeng.pinduoduo/cache", "/data/user/0/com.xunmeng.pinduoduo", "/data/data/com.xunmeng.pinduoduo");

    public static void a(FileCreateMsg fileCreateMsg) {
        String str;
        String str2;
        int i;
        String str3;
        String str4;
        String replace;
        String filePath = fileCreateMsg.getFilePath();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072hs\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", fileCreateMsg.getMethod(), filePath, fileCreateMsg.getCaller());
        Iterator V = l.V(c);
        while (true) {
            str = null;
            if (V.hasNext()) {
                String str5 = (String) V.next();
                if (!l.R(filePath, str5) && filePath.startsWith(str5)) {
                    String a2 = i.a(filePath, l.m(str5) + 1);
                    i = l.m(str5) + 1;
                    str = a2;
                    str2 = str5;
                    break;
                }
            } else {
                str2 = null;
                i = 0;
                break;
            }
        }
        if (str != null && !TextUtils.isEmpty(str)) {
            int indexOf = str.indexOf("/");
            if (indexOf > 0 && indexOf < l.m(str)) {
                int i2 = i + indexOf;
                str3 = i.b(filePath, 0, i2);
                str4 = i.a(filePath, i2 + 1);
            } else {
                str3 = filePath;
                str4 = com.pushsdk.a.d;
            }
            if (str2.startsWith("/data/data/com.xunmeng.pinduoduo")) {
                replace = str3.replace("/data/data/com.xunmeng.pinduoduo", "internal_pdd");
            } else {
                replace = str3.replace("/data/user/0/com.xunmeng.pinduoduo", "internal_pdd");
            }
            if (b.contains(replace)) {
                return;
            }
            b.add(replace);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072hI\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str3, replace, str4);
            HashMap hashMap = new HashMap();
            l.I(hashMap, "class_method", fileCreateMsg.getMethod());
            HashMap hashMap2 = new HashMap();
            l.I(hashMap2, "biz_dir", str3);
            l.I(hashMap2, "simple_biz_dir", replace);
            l.I(hashMap2, "sub_file_path", str4);
            l.I(hashMap2, "file_path", filePath);
            l.I(hashMap2, "caller_class", fileCreateMsg.getCaller());
            ITracker.PMMReport().customReport(new c.a().q(20045L).l(hashMap).n(hashMap2).v());
        }
    }
}
