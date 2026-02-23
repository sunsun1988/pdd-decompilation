package com.xunmeng.pinduoduo.net_logger.c;

import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.util.j;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.aop_defensor.r;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static String g(Map<String, Integer> map) {
        if (map != null) {
            try {
                if (map.size() > 0) {
                    StringBuilder sb = new StringBuilder("{");
                    for (Map.Entry<String, Integer> entry : map.entrySet()) {
                        String key = entry.getKey();
                        int intValue = entry.getValue().intValue();
                        if (!TextUtils.isEmpty(key)) {
                            sb.append(key);
                            sb.append("=");
                            sb.append(intValue);
                            sb.append(",");
                        }
                    }
                    if (sb.length() > 2) {
                        sb = new StringBuilder(sb.substring(0, sb.length() - 1));
                    }
                    sb.append("}");
                    return sb.toString();
                }
            } catch (Exception e) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074bM\u0005\u0007%s", "0", l.s(e));
            }
        }
        return "{}";
    }

    public static Map<String, Integer> c(String str) {
        HashMap hashMap = new HashMap();
        try {
        } catch (Exception e) {
            Logger.logI("NetLog.ProUtil", e.toString(), "0");
        }
        if (str.length() < 5) {
            return hashMap;
        }
        for (String str2 : str.substring(1, str.length() - 1).split(",")) {
            String[] split = str2.split("=");
            if (split.length == 2) {
                hashMap.put(split[0], Integer.valueOf(Integer.parseInt(split[1])));
            }
        }
        return hashMap;
    }

    public static Map<String, Long> d(String str) {
        HashMap hashMap = new HashMap();
        try {
        } catch (Exception e) {
            Logger.logI("NetLog.ProUtil", e.toString(), "0");
        }
        if (str.length() < 5) {
            return hashMap;
        }
        for (String str2 : str.substring(1, str.length() - 1).split(",")) {
            String[] split = str2.split("=");
            if (split.length == 2) {
                hashMap.put(split[0], Long.valueOf(Long.parseLong(split[1])));
            }
        }
        return hashMap;
    }

    public static String h(Map<String, Long> map) {
        if (map != null && l.M(map) > 0) {
            StringBuilder sb = new StringBuilder("{");
            for (Map.Entry<String, Long> entry : map.entrySet()) {
                String key = entry.getKey();
                long c = p.c(entry.getValue());
                if (!TextUtils.isEmpty(key)) {
                    sb.append(key);
                    sb.append("=");
                    sb.append(c);
                    sb.append(",");
                }
            }
            if (sb.length() > 2) {
                sb = new StringBuilder(sb.substring(0, sb.length() - 1));
            }
            sb.append("}");
            return sb.toString();
        }
        return "{}";
    }

    public static String a(String str) {
        Uri a2 = r.a(str);
        String str2 = com.pushsdk.a.d;
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        String host = a2.getHost();
        if (TextUtils.isEmpty(host)) {
            return com.pushsdk.a.d;
        }
        List<d> e = com.xunmeng.pinduoduo.net_logger.d.d().e();
        if (e != null) {
            Iterator V = l.V(e);
            while (V.hasNext()) {
                d dVar = (d) V.next();
                String str3 = dVar.f18329a;
                String str4 = dVar.b;
                if (host.startsWith(str3) && host.endsWith(str4)) {
                    String str5 = dVar.c;
                    if (!TextUtils.isEmpty(str5)) {
                        host = str5;
                    }
                    if (dVar.d) {
                        str2 = com.pushsdk.a.d + host;
                    }
                    if (dVar.e) {
                        return str2 + a2.getPath();
                    }
                    return str2;
                }
            }
        }
        return host;
    }

    public static String b() {
        int q = j.q();
        if (q != -1) {
            if (q != 1) {
                return "mobile";
            }
            return "wifi";
        }
        return "none";
    }

    public static Map<String, Integer> e(Map<String, Integer> map, String str) {
        if (TextUtils.isEmpty(str)) {
            return map;
        }
        try {
            String replace = str.replace(',', '_').replace('=', '-');
            if (map.containsKey(replace)) {
                map.put(replace, Integer.valueOf(((Integer) l.h(map, replace)).intValue() + 1));
            } else {
                map.put(replace, 1);
            }
            return map;
        } catch (Exception e) {
            Logger.logI("NetLog.ProUtil", e.toString(), "0");
            return null;
        }
    }

    public static Map<String, Long> f(Map<String, Long> map, String str, long j) {
        if (!TextUtils.isEmpty(str) && j != 0) {
            try {
                String replace = str.replace(',', '_').replace('=', '-');
                if (map.containsKey(replace)) {
                    map.put(replace, Long.valueOf(((Long) l.h(map, replace)).longValue() + j));
                } else {
                    map.put(replace, Long.valueOf(j));
                }
                return map;
            } catch (Exception e) {
                Logger.logI("NetLog.ProUtil", e.toString(), "0");
                return null;
            }
        }
        return map;
    }
}
