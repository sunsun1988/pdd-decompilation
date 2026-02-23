package com.xunmeng.pinduoduo.chat.messagebox.service.convDb;

import android.arch.persistence.room.RoomDatabase;
import android.content.Context;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class MsgboxDatabase extends RoomDatabase {
    private static volatile Map<String, MsgboxDatabase> instanceMap = new ConcurrentHashMap();

    public abstract IMsgboxConversationDao conversationDao();

    public static synchronized MsgboxDatabase getInstance(Context context, String str) {
        synchronized (MsgboxDatabase.class) {
            if (instanceMap.containsKey(str)) {
                return (MsgboxDatabase) com.xunmeng.pinduoduo.aop_defensor.l.h(instanceMap, str);
            }
            Context applicationContext = context.getApplicationContext();
            MsgboxDatabase msgboxDatabase = (MsgboxDatabase) android.arch.persistence.room.e.a(applicationContext, MsgboxDatabase.class, "MsgboxDB_V2_" + str).c().e().g();
            com.xunmeng.pinduoduo.aop_defensor.l.I(instanceMap, str, msgboxDatabase);
            return msgboxDatabase;
        }
    }
}
