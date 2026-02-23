package com.xunmeng.pinduoduo.social.common.util;

import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class x {
    private static Pattern b;

    public static Pattern a() {
        Pattern pattern = b;
        if (pattern != null) {
            return pattern;
        }
        StringBuilder sb = new StringBuilder(".hutaojie.com");
        List<String> c = c();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(c) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(c);
            while (V.hasNext()) {
                sb.append("|");
                sb.append((String) V.next());
            }
        }
        String configuration = Configuration.getInstance().getConfiguration("timeline.inner_url_regex_pre", "((http[s]?|ftp|pinduoduo)://)?([a-zA-Z0-9\\-]+)(");
        String configuration2 = Configuration.getInstance().getConfiguration("timeline.inner_url_regex_post", ")(:\\d+)?([a-zA-Z0-9/\\.\\-]+)?(\\/|\\?)?([a-zA-Z0-9.\\-~!@#$%&amp;*+?:;_/=&lt;&gt;]*)?");
        Pattern compile = Pattern.compile(configuration + sb.toString() + configuration2);
        b = compile;
        return compile;
    }

    private static List<String> c() {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray c = com.xunmeng.pinduoduo.aop_defensor.k.c(Configuration.getInstance().getConfiguration("chat.host_whitelist", "[\".yangkeduo.com\",\".pinduoduo.com\"]"));
            if (c.length() > 0) {
                for (int i = 0; i < c.length(); i++) {
                    arrayList.add(c.get(i).toString());
                }
            }
        } catch (JSONException e) {
            PLog.logE("Timeline.HttpTextUtils", "getHostList json error: " + Log.getStackTraceString(e), "0");
        }
        return arrayList;
    }
}
