package com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static volatile a e;
    private Map<Long, Object> f = new HashMap();

    public static a a() {
        if (e == null) {
            synchronized (a.class) {
                if (e == null) {
                    e = new a();
                }
            }
        }
        return e;
    }

    public void b(long j, Object obj) {
        if (j > 0 && obj != null) {
            l.I(this.f, Long.valueOf(j), obj);
        }
    }

    public Object c(long j) {
        if (j <= 0) {
            return null;
        }
        return l.h(this.f, Long.valueOf(j));
    }

    public void d(long j) {
        if (j <= 0) {
            return;
        }
        this.f.remove(Long.valueOf(j));
    }

    private a() {
    }
}
