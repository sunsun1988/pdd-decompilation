package com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.MsgSugarRecord;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.po.TempMessagePO;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {
    private String f;

    public boolean b(TempMessagePO tempMessagePO) {
        if (tempMessagePO != null && tempMessagePO.getId() != null) {
            try {
                return tempMessagePO.setIdentifier(this.f).delete();
            } catch (Exception e) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("TempMessageDAO", "delete  Exception  " + l.s(e));
                f.a(e);
                return false;
            }
        }
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("TempMessageDAO", "delete  getId empty  ");
        return false;
    }

    public List<TempMessagePO> d() {
        List<TempMessagePO> list = null;
        try {
            list = e().find(TempMessagePO.class, null, new String[0]);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("TempMessageDAO", "listAllTempMessage  Exception  " + l.s(e));
            f.a(e);
        }
        if (list != null && l.u(list) != 0) {
            return list;
        }
        return new ArrayList();
    }

    public long a(TempMessagePO tempMessagePO) {
        if (tempMessagePO == null) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("TempMessageDAO", "insert  messagePO empty  ");
            return -1L;
        }
        long j = 0;
        try {
            j = tempMessagePO.setIdentifier(this.f).save();
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("TempMessageDAO", "insert  Exception  " + l.s(e));
            f.a(e);
        }
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("TempMessageDAO", "insert  result  " + j);
        return j;
    }

    public TempMessagePO c(long j) {
        List list;
        try {
            list = e().find(TempMessagePO.class, " localId = ? ", com.pushsdk.a.d + j);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("TempMessageDAO", "listMsgByLocalIdUid  Exception  " + l.s(e));
            f.a(e);
            list = null;
        }
        if (list == null || l.u(list) == 0) {
            return null;
        }
        return (TempMessagePO) l.y(list, 0);
    }

    public MsgSugarRecord e() {
        return new TempMessagePO().setIdentifier(this.f);
    }

    public h(String str) {
        this.f = str;
    }
}
