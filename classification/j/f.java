package com.xunmeng.pinduoduo.classification.j;

import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.aq;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    public static String a(String str, Map<String, String> map) {
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/search/opt/" + str + "/groups?" + aq.a(map);
    }

    public static String b(String str, Map<String, String> map) {
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/search/opt/" + str + "/groups?" + aq.a(map);
    }
}
