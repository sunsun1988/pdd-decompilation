package com.xunmeng.pinduoduo.apm.common.utils;

import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import java.lang.reflect.Field;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i {
    private static i e = new i();
    private Field f = j(Looper.class, "mQueue");
    private Field g = j(MessageQueue.class, "mMessages");
    private Field h = j(Message.class, "next");

    private static Field j(Class cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            if (!declaredField.isAccessible()) {
                declaredField.setAccessible(true);
            }
            return declaredField;
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.f("Papm.MsgQueueHooker", "findField error.", com.xunmeng.pinduoduo.aop_defensor.l.r(th));
            return null;
        }
    }

    private void i(Message message, StringBuilder sb, int i) {
        if (message == null) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.MsgQueueHooker", "traversalMsgInMsgQueue msg == null");
        } else if (i == 50) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.MsgQueueHooker", "traversalMsgInMsgQueue too many msg.");
        } else {
            try {
                sb.append(message.toString());
                sb.append("\n");
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.MsgQueueHooker", "traversalMsgInMsgQueue append msg info error.", th);
            }
            try {
                i((Message) this.h.get(message), sb, i + 1);
            } catch (IllegalAccessException e2) {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.MsgQueueHooker", "traversalMsgInMsgQueue error.", e2);
            }
        }
    }

    public String b() {
        StringBuilder sb = new StringBuilder();
        i(c(), sb, 0);
        return sb.toString();
    }

    public Message c() {
        try {
            Message message = (Message) this.g.get((MessageQueue) this.f.get(Looper.getMainLooper()));
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.MsgQueueHooker", "hookMainThreadMsgQueue success");
            return message;
        } catch (IllegalAccessException e2) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.MsgQueueHooker", "hookMainThreadMsgQueue error.", e2);
            return null;
        }
    }

    private i() {
    }

    public static i a() {
        return e;
    }

    public Field d() {
        return this.h;
    }
}
