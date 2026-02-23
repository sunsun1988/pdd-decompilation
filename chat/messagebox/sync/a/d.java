package com.xunmeng.pinduoduo.chat.messagebox.sync.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.push.PushEntity;
import java.util.HashSet;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    public static void b(String str) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007315\u0005\u0007%s", "0", str);
        Set<String> J = com.aimi.android.common.e.d.a().J(null);
        HashSet hashSet = new HashSet();
        if (J != null && J.size() > 0) {
            hashSet.addAll(J);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007316\u0005\u0007%s", "0", J);
        hashSet.add(str);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000731n\u0005\u0007%s", "0", hashSet);
        com.aimi.android.common.e.d.a().K(hashSet);
    }

    public static int a(PushEntity pushEntity) {
        return c(pushEntity);
    }

    private static int c(PushEntity pushEntity) {
        String cid = pushEntity.getCid();
        Set<String> J = com.aimi.android.common.e.d.a().J(null);
        HashSet hashSet = new HashSet();
        if (J != null && J.size() > 0) {
            hashSet.addAll(J);
        }
        int i = 0;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000730y\u0005\u0007%s", "0", hashSet);
        if (hashSet.contains(cid)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000730R\u0005\u0007%s", "0", cid);
            hashSet.remove(cid);
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007314\u0005\u0007%s", "0", cid);
            com.aimi.android.common.e.d.a().K(hashSet);
            i = 1;
        }
        if (pushEntity.isRemindClosed()) {
            return 1;
        }
        return i;
    }
}
