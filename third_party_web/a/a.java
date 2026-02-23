package com.xunmeng.pinduoduo.third_party_web.a;

import android.text.TextUtils;
import com.aimi.android.hybrid.b.h;
import com.aimi.android.hybrid.b.j;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a implements j {
    private static final j.a b = new j.a(2, 0);
    private static final j.a c = new j.a(0, 60015);
    private Page d;
    private List<String> e = JSONFormatUtils.fromJson2List(com.xunmeng.pinduoduo.apollo.a.l().y("uno.third_party_web_jsapi_white_list_host", "[\".yangkeduo.com\",\".pinduoduo.com\",\".hutaojie.com\",\".pinduoduo.net\", \".pddpic.com\"]"), String.class);

    @Override // com.aimi.android.hybrid.b.j
    public j.a a(BridgeRequest bridgeRequest, h hVar) {
        String o = this.d.o();
        String u = com.xunmeng.pinduoduo.web_url_handler.b.a.u(com.xunmeng.pinduoduo.web_url_handler.a.a().f(o));
        Iterator V = l.V(this.e);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(u) && u.endsWith(str)) {
                return b;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000756X\u0005\u0007%s", "0", o);
        return c;
    }

    public a(Page page) {
        this.d = page;
    }
}
