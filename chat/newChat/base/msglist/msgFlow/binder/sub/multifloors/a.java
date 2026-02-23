package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.multifloors;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.model.bean.UpdateChatInfoResponse;
import com.xunmeng.pinduoduo.chat.service.live.f;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private MsgPageProps e;

    public a(MsgPageProps msgPageProps) {
        this.e = msgPageProps;
    }

    public void a(UpdateChatInfoResponse updateChatInfoResponse) {
        f.b().q(this.e.uid, p.g((Boolean) m.b.a(updateChatInfoResponse).g(b.f12572a).g(c.f12573a).g(d.f12574a).c(false)));
    }
}
