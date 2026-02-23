package com.xunmeng.pinduoduo.chat.base.db.table;

import com.orm.dsl.Column;
import com.orm.dsl.Table;
import com.orm.e;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
@Table(name = "t_mall_del_conversation", primary = false)
/* loaded from: classes3.dex */
public class DelConversation extends e implements Comparable<DelConversation> {
    @Column(name = "mall_id")
    public String mall_id;
    @Column(name = "msg_id")
    public String msg_id;
    @Column(name = "user_id")
    public String user_id;

    public static List<DelConversation> find(String str) {
        try {
            return e.find(DelConversation.class, "user_id = ?", str);
        } catch (Exception e) {
            PLog.logE("DelConversation", "find " + l.s(e), "0");
            return new ArrayList();
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(DelConversation delConversation) {
        if (l.R(this.mall_id, delConversation.mall_id) && l.R(this.msg_id, delConversation.msg_id)) {
            return 0;
        }
        if (l.R(this.mall_id, delConversation.mall_id)) {
            return this.msg_id.compareTo(delConversation.msg_id);
        }
        return this.mall_id.compareTo(delConversation.mall_id);
    }

    public DelConversation() {
        this.mall_id = com.pushsdk.a.d;
        this.msg_id = com.pushsdk.a.d;
        this.user_id = com.pushsdk.a.d;
    }

    public DelConversation(String str, String str2, String str3) {
        this.mall_id = com.pushsdk.a.d;
        this.msg_id = com.pushsdk.a.d;
        this.user_id = com.pushsdk.a.d;
        this.mall_id = str;
        this.msg_id = str2;
        this.user_id = str3;
    }
}
