package com.xunmeng.pinduoduo.chat.messagebox.a;

import android.text.TextUtils;
import com.orm.a;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static void a() {
        com.orm.a.a().d(com.orm.a.a.b(NewBaseApplication.getContext()), new a.InterfaceC0117a() { // from class: com.xunmeng.pinduoduo.chat.messagebox.a.a.1
            @Override // com.orm.a.InterfaceC0117a
            public void a(String str) {
                if (TextUtils.equals(str, com.orm.a.a.b(NewBaseApplication.getContext()))) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072ZE", "0");
                    com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.a.b(100, 0L);
                }
            }
        });
    }
}
