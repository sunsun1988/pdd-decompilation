package com.xunmeng.pinduoduo.chat.base.db.table;

import android.content.Context;
import com.orm.c;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static volatile boolean b;

    public static synchronized void a(Context context) {
        synchronized (a.class) {
            if (b) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(NotificationRecord.class);
            arrayList.add(DelConversation.class);
            arrayList.add(MallConversationRecord.class);
            arrayList.add(MallRecord.class);
            arrayList.add(MallMessageRecord.class);
            c.d(context, arrayList);
            b = true;
        }
    }
}
