package com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a;

import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.MsgSugarRecord;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.po.ConversationPO;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private String n;

    public boolean c(ConversationPO conversationPO) {
        if (conversationPO != null && conversationPO.getId() != null) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("ConversationDAO", "%s delete  conversationPO  " + conversationPO.getUid(), this.n);
            try {
                return conversationPO.setIdentifier(this.n).delete();
            } catch (Exception e) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("ConversationDAO", "delete  Exception " + l.s(e));
                f.a(e);
                p(e);
                return false;
            }
        }
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("ConversationDAO", "delete  getId empty ");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean j(ConversationPO conversationPO) {
        if (conversationPO != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean m(ConversationPO conversationPO) {
        if (conversationPO != null && conversationPO.getUid() != null) {
            return true;
        }
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("ConversationDAO", "insertInTx  uid empty " + conversationPO.getDisplayTime());
        return false;
    }

    private static String o(List<String> list) {
        StringBuilder sb = new StringBuilder(" uid IN (");
        for (int i = 0; i < l.u(list); i++) {
            if (i < l.u(list) - 1) {
                sb.append("?,");
            } else {
                sb.append('?');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public long a(ConversationPO conversationPO) {
        if (conversationPO != null && conversationPO.getUid() != null) {
            long j = 0;
            try {
                j = conversationPO.setIdentifier(this.n).save();
            } catch (Exception e) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("ConversationDAO", "insert  Exception  " + l.s(e));
                f.a(e);
                p(e);
            }
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("ConversationDAO", "%s insert  conversationPO  " + conversationPO.getUid(), this.n);
            return j;
        }
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("ConversationDAO", "insert  uid empty  ");
        return -1L;
    }

    public void b(List<ConversationPO> list) {
        List k = m.b.i(list).o(b.f10838a).k();
        try {
            i().saveInTx(k);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("ConversationDAO", "insertInTx  Exception  " + l.s(e));
            f.a(e);
            p(e);
        }
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("ConversationDAO", "%s insertInTx  list size  " + l.u(k), this.n);
    }

    public boolean d(ConversationPO conversationPO) {
        if (conversationPO != null && !TextUtils.isEmpty(conversationPO.getUid())) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("ConversationDAO", "%s update  conversationPO  " + conversationPO.getUid(), this.n);
            try {
                if (conversationPO.setIdentifier(this.n).update() <= 0) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("ConversationDAO", "update  Exception " + l.s(e));
                f.a(e);
                p(e);
                return false;
            }
        }
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("ConversationDAO", "update  getUid empty ");
        return false;
    }

    public ConversationPO f(String str) {
        List list;
        try {
            list = i().find(ConversationPO.class, "uid = ?", str);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("ConversationDAO", "listConversationByUid  Exception " + l.s(e));
            f.a(e);
            p(e);
            list = null;
        }
        if (list != null && l.u(list) > 0) {
            return (ConversationPO) l.y(list, 0);
        }
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.e("ConversationDAO", "%s listConversationByUid has no conversation in db", this.n);
        return null;
    }

    public List<ConversationPO> g(List<String> list) {
        if (list != null && l.u(list) != 0) {
            List<ConversationPO> list2 = null;
            try {
                list2 = i().find(ConversationPO.class, o(list), (String[]) list.toArray(new String[0]));
            } catch (Exception e) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("ConversationDAO", "listConversationByUidList  Exception " + l.s(e));
                f.a(e);
                p(e);
            }
            if (list2 != null && l.u(list2) > 0) {
                return list2;
            }
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.e("ConversationDAO", "%s listConversationByUidList has no conversation in db", this.n);
            return new ArrayList();
        }
        return new ArrayList();
    }

    public List<ConversationPO> h() {
        List list;
        try {
            list = i().find(ConversationPO.class, com.pushsdk.a.d, new String[0]);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("ConversationDAO", "listAllConversations Exception " + l.s(e));
            f.a(e);
            p(e);
            com.xunmeng.pinduoduo.chat.base.db.c.a();
            list = null;
        }
        if (list == null || l.u(list) == 0) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("ConversationDAO", "%s listAllConversations empty", this.n);
        }
        return m.b.i(list).o(e.f10841a).k();
    }

    public MsgSugarRecord i() {
        return new ConversationPO().setIdentifier(this.n);
    }

    public a(String str) {
        this.n = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean l(ConversationPO conversationPO) {
        return !TextUtils.isEmpty(conversationPO.getUid());
    }

    private void p(Exception exc) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_database_no_table_delete_5780", true)) {
            String stackTraceString = Log.getStackTraceString(exc);
            if (!TextUtils.isEmpty(stackTraceString) && stackTraceString.contains("no such table: conversation")) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.a.a(this.n).f();
            }
        }
    }

    public void e(List<ConversationPO> list) {
        List k = m.b.i(list).o(c.f10839a).k();
        m.b.i(list).o(d.f10840a).k();
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("ConversationDAO", "%s updateInTx  list size " + l.u(k), this.n);
        try {
            i().updateInTx(k);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("ConversationDAO", "updateInTx  Exception " + l.s(e));
            f.a(e);
            p(e);
        }
    }
}
