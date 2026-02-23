package com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.base.db.table.MallConversationRecord;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public synchronized List<Conversation> a() {
        List list;
        int i;
        list = null;
        try {
            list = MallConversationRecord.find(MallConversationRecord.class, com.pushsdk.a.d, new String[0]);
            Object[] objArr = new Object[1];
            if (list != null) {
                i = list.size();
            } else {
                i = 0;
            }
            objArr[0] = Integer.valueOf(i);
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("ConversationRecordDao", "getAllConversationList size:%s", objArr);
            com.xunmeng.pinduoduo.chat.mallsdk.impl.b.b();
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("ConversationRecordDao", "getAllConversationList Exception " + l.s(e));
            com.xunmeng.pinduoduo.chat.mallsdk.impl.b.c(e);
            com.xunmeng.pinduoduo.chat.base.db.c.a();
        }
        return com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.h(list);
    }

    public Conversation c(String str) {
        List list;
        try {
            list = com.orm.e.find(MallConversationRecord.class, "c_id = ?", str);
            try {
                com.xunmeng.pinduoduo.chat.mallsdk.impl.b.b();
            } catch (Exception e) {
                e = e;
                com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("ConversationRecordDao", "getConversationByCid Exception " + l.s(e));
                com.xunmeng.pinduoduo.chat.mallsdk.impl.b.c(e);
                if (list == null) {
                }
                com.xunmeng.pinduoduo.chat.mallsdk.b.a.d("ConversationRecordDao", "getConversationPaymentGoodsCount has no conversation in db cid %s", str);
                return null;
            }
        } catch (Exception e2) {
            e = e2;
            list = null;
        }
        if (list == null && l.u(list) > 0) {
            return com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.g((MallConversationRecord) l.y(list, 0));
        }
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.d("ConversationRecordDao", "getConversationPaymentGoodsCount has no conversation in db cid %s", str);
        return null;
    }

    public void d(Conversation conversation) {
        MallConversationRecord i = com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.i(conversation);
        if (i != null) {
            try {
                i.save();
                if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_sdk_add_log_6100", true)) {
                    com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("ConversationRecordDao", "notifyAfterSync, save mallConversationRecord %s", conversation);
                }
                com.xunmeng.pinduoduo.chat.mallsdk.impl.b.b();
            } catch (Exception e) {
                com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("ConversationRecordDao", "notifyAfterSync, save mallConversationRecord , %s", e);
                com.xunmeng.pinduoduo.chat.api.a.d.b().j(e);
                com.xunmeng.pinduoduo.chat.mallsdk.impl.b.c(e);
            }
        }
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("ConversationRecordDao", "cid is null");
            return;
        }
        try {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("ConversationRecordDao", "deleteOneMallConversation count:%s cid:%s", Integer.valueOf(com.orm.e.deleteAll(MallConversationRecord.class, "c_id = ?", str)), str);
            com.xunmeng.pinduoduo.chat.mallsdk.impl.b.b();
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("ConversationRecordDao", "deleteOneMallConversation Exception " + l.s(e));
            com.xunmeng.pinduoduo.chat.mallsdk.impl.b.c(e);
        }
    }

    public boolean e(Conversation conversation) {
        MallConversationRecord i = com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.i(conversation);
        if (i == null) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("ConversationRecordDao", "conversation null");
            return false;
        }
        try {
            i.save();
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("ConversationRecordDao", "addOneConversation %s", i.getC_id());
            com.xunmeng.pinduoduo.chat.mallsdk.impl.b.b();
            return true;
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("ConversationRecordDao", "addOneConversation record Exception " + l.s(e));
            com.xunmeng.pinduoduo.chat.mallsdk.impl.b.c(e);
            return false;
        }
    }

    public boolean f(List<Conversation> list) {
        List<MallConversationRecord> j = com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.j(list);
        if (l.u(j) == 0) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("ConversationRecordDao", "conversationList null");
            return false;
        }
        try {
            for (MallConversationRecord mallConversationRecord : j) {
                mallConversationRecord.save();
                com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("ConversationRecordDao", "addConversationList %s", mallConversationRecord.getC_id());
            }
            com.xunmeng.pinduoduo.chat.mallsdk.impl.b.b();
            return true;
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("ConversationRecordDao", "addOneConversation record Exception " + l.s(e));
            com.xunmeng.pinduoduo.chat.mallsdk.impl.b.c(e);
            return false;
        }
    }
}
