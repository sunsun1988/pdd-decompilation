package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2;

import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.deprecated.chat.entity.LogisticsMessage;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.aa;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.e;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.f;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.g;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.h;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.i;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.j;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.k;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.l;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.n;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.o;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.p;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.q;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.v;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.w;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.x;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.y;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.z;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.b f = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.b();
    private Map<Integer, Class<? extends com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a>> g = new HashMap<Integer, Class<? extends com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a>>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.MsgFlowBinderConfig$1
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            put(-1, y.class);
            put(0, x.class);
            put(2, x.class);
            put(1, j.class);
            put(14, z.class);
            put(6, q.class);
            put(10003, g.class);
            put(10004, w.class);
            put(10013, p.class);
            put(-2, com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.c.class);
            put(5, h.class);
            put(31, com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.d.class);
            put(-5, e.class);
            put(-7, v.class);
            put(-8, o.class);
            put(32, aa.class);
            put(48, n.class);
            put(52, com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.b.class);
            put(68, k.class);
            put(96, f.class);
            put(58, l.class);
            put(56, q.class);
            if (com.xunmeng.pinduoduo.chat.base.c.a.i()) {
                put(77, i.class);
            }
        }
    };
    private Map<Class<? extends com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a>, com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a> h = new HashMap<Class<? extends com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a>, com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.MsgFlowBinderConfig$2
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            put(y.class, new y());
        }
    };

    private Class<? extends com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a> i(Message message) {
        if (message == null) {
            return y.class;
        }
        int c = c(message);
        if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.b.d(c)) {
            return com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.e.class;
        }
        if (this.g.containsKey(Integer.valueOf(c))) {
            return (Class) com.xunmeng.pinduoduo.aop_defensor.l.h(this.g, Integer.valueOf(c));
        }
        return y.class;
    }

    public com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a a(Message message) {
        Class<? extends com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a> i = i(message);
        if (this.h.containsKey(i)) {
            return (com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a) com.xunmeng.pinduoduo.aop_defensor.l.h(this.h, i);
        }
        try {
            com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a newInstance = i.newInstance();
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.h, i, newInstance);
            return newInstance;
        } catch (IllegalAccessException e) {
            PLog.logE("MsgFlowBinderConfig", Log.getStackTraceString(e), "0");
            return (com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a) com.xunmeng.pinduoduo.aop_defensor.l.h(this.h, y.class);
        } catch (InstantiationException e2) {
            PLog.logE("MsgFlowBinderConfig", Log.getStackTraceString(e2), "0");
            return (com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a) com.xunmeng.pinduoduo.aop_defensor.l.h(this.h, y.class);
        }
    }

    public static int c(Message message) {
        int type = message.getType();
        LstMessage lstMessage = message.getLstMessage();
        if (type != 0) {
            if (type != 4) {
                if (type != 8) {
                    return type;
                }
                if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(lstMessage.getInfo()).h(b.f10411a).g(c.f10412a).h(d.f10413a).j(-1)) != 1) {
                    return 8;
                }
                return 38;
            } else if (!(lstMessage instanceof LogisticsMessage)) {
                return 4;
            } else {
                return 10014;
            }
        }
        return j(lstMessage);
    }

    public static int d(LstMessage lstMessage) {
        int type = lstMessage.getType();
        if (type == 0) {
            return j(lstMessage);
        }
        return type;
    }

    private static int j(LstMessage lstMessage) {
        if (lstMessage.isRichText()) {
            return 6;
        }
        if (lstMessage.getSub_type() != -1) {
            switch (lstMessage.getSub_type()) {
                case 0:
                case 2:
                    return 10005;
                case 1:
                    return 10006;
                case 3:
                    return 10007;
                case 4:
                    return 10008;
                case 5:
                default:
                    return 0;
                case 6:
                    return 10009;
                case 7:
                    return 10010;
                case 8:
                    return 10011;
                case 9:
                    return 10012;
                case 10:
                    return 10013;
            }
        } else if (lstMessage.getIs_faq() == 1) {
            return 10003;
        } else {
            if (!lstMessage.is_system_hint()) {
                return 0;
            }
            return 10004;
        }
    }

    public int b(Message message) {
        int b = a(message).b(message, this.f);
        if (b == -1) {
            return ((com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a) com.xunmeng.pinduoduo.aop_defensor.l.h(this.h, y.class)).b(message, this.f);
        }
        return b;
    }
}
