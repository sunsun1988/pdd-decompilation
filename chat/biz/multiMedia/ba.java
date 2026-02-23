package com.xunmeng.pinduoduo.chat.biz.multiMedia;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ba {
    private Map<Integer, String> b;
    private List<String> c;

    private List<String> e() {
        if (this.c == null) {
            String y = com.xunmeng.pinduoduo.apollo.a.l().y("chat.use_pdic_scene", "{\"load_photo_pdic\":[\"liaoliao\"]}");
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Sa\u0005\u0007%s", "0", y);
            this.c = com.xunmeng.pinduoduo.chat.api.foundation.f.h(com.xunmeng.pinduoduo.basekit.util.l.k((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(y, JsonObject.class), "load_photo_pdic"), String.class);
        }
        return this.c;
    }

    public ba() {
        HashMap hashMap = new HashMap();
        this.b = hashMap;
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, 1, "liaoliao");
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, 6, "liaoliao_group");
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, 2, "mall");
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, 3, "platform");
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, 0, "daren");
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, 7, "datasdk_logistics");
    }

    private String d(String str) {
        return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.b, Integer.valueOf(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(str)));
    }

    public boolean a(String str) {
        String d = d(str);
        if (TextUtils.isEmpty(d)) {
            return false;
        }
        return e().contains(d);
    }
}
