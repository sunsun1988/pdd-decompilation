package com.xunmeng.pinduoduo.translink.strategy.config;

import com.google.gson.reflect.TypeToken;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apollo.g.f;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.util.ac;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static Map<String, List<RegexItem>> c = new HashMap();

    static {
        d();
        com.xunmeng.pinduoduo.apollo.a.l().w("operation.translink_strategy", new f() { // from class: com.xunmeng.pinduoduo.translink.strategy.config.a.1
            @Override // com.xunmeng.pinduoduo.apollo.g.f
            public void onConfigChanged(String str, String str2, String str3) {
                a.d();
            }
        });
    }

    public static List<RegexItem> a(String str) {
        return (List) l.h(c, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d() {
        Map<String, List<RegexItem>> map = (Map) JSONFormatUtils.c(com.xunmeng.pinduoduo.apollo.a.l().y("operation.translink_strategy", "{\"deeplink\":[{\"regex\":\"(((http|https)://)?)(4pn.cn|y4n.cn|social.pinduoduo.com){1}(/.*|$)\",\"strategy\":\"api_strategy\"},{\"regex\":\"(?=.*(%3F|%26)pid%3D)(?=.*(%3F|%26)cpsSign%3D)^.*$\",\"strategy\":\"api_strategy\"},{\"regex\":\"(?=.*(\\\\?|\\\\&)pid=)(?=.*(\\\\?|\\\\&)cpsSign=)^.*$\",\"strategy\":\"api_strategy\"},{\"regex\":\"(?=.*(%253F|%2526)pid%253D)(?=.*(%253F|%2526)cpsSign%253D)^.*$\",\"strategy\":\"api_strategy\"},{\"regex\":\".*\",\"strategy\":\"echo_strategy\"}]}"), new TypeToken<Map<String, List<RegexItem>>>() { // from class: com.xunmeng.pinduoduo.translink.strategy.config.a_0$2
        });
        if (!ac.c(map)) {
            c = map;
        }
    }
}
