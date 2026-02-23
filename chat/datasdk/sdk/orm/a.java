package com.xunmeng.pinduoduo.chat.datasdk.sdk.orm;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.po.ConversationPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.po.MessagePO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.po.TempMessagePO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static volatile Map<String, a> c = new ConcurrentHashMap();
    private String d;
    private volatile boolean e = false;

    public static synchronized a a(String str) {
        synchronized (a.class) {
            if (c.containsKey(str)) {
                return (a) l.h(c, str);
            }
            a aVar = new a(str);
            l.I(c, str, aVar);
            return aVar;
        }
    }

    public void b() {
        if (!this.e) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(ConversationPO.class);
            arrayList.add(MessagePO.class);
            arrayList.add(TempMessagePO.class);
            com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.a.c(this.d, arrayList);
            e.a("OrmInitialize", "initSugarORM ");
            this.e = true;
        }
    }

    private a(String str) {
        this.d = str;
    }
}
