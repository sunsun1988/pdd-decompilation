package com.xunmeng.pinduoduo.chat.mallsdk;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.y;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.z;
import com.xunmeng.pinduoduo.chat.mallsdk.impl.node.t;
import com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.router.Router;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i {
    private static volatile Map<String, i> h = new ConcurrentHashMap();
    private String i;
    private volatile z j = null;
    private volatile y k = null;
    private volatile com.xunmeng.pinduoduo.chat.mallsdk.impl.e l = null;
    private volatile f m = null;

    public synchronized y c() {
        if (this.k == null) {
            this.k = new a(this.i);
        }
        return this.k;
    }

    public synchronized x d() {
        if (this.j == null) {
            this.j = new j(this.i);
        }
        return this.j;
    }

    public static synchronized i a(String str) {
        synchronized (i.class) {
            if (TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_sdk_fix_npe_6120", true)) {
                str = ((IMallSDKOpenPoint) Router.build("chat_mall_sdk_open_point_service").getModuleService(IMallSDKOpenPoint.class)).getMallIdentifier();
            }
            if (h.containsKey(str)) {
                return (i) l.h(h, str);
            }
            i iVar = new i(str);
            l.I(h, str, iVar);
            return iVar;
        }
    }

    public static synchronized void g() {
        synchronized (i.class) {
            for (Map.Entry<String, i> entry : h.entrySet()) {
                entry.getValue().c().A();
                entry.getValue().d().j();
            }
        }
    }

    public com.xunmeng.pinduoduo.chat.mallsdk.impl.e b() {
        if (this.l == null) {
            this.l = new com.xunmeng.pinduoduo.chat.mallsdk.impl.g(NewBaseApplication.getContext(), this.i);
        }
        return this.l;
    }

    public f e() {
        if (this.m == null) {
            this.m = new f(this.i);
        }
        return this.m;
    }

    public void f() {
        t.a(this.i).c();
    }

    private i(String str) {
        this.i = str;
        g.a();
    }
}
