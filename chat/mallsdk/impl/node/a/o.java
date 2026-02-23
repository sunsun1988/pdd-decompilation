package com.xunmeng.pinduoduo.chat.mallsdk.impl.node.a;

import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sync.MsgSyncItem;
import com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkbean.MessageSyncJsonElement;
import com.xunmeng.pinduoduo.chat.mallsdk.impl.node.InstructMessageSyncNode;
import com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.router.Router;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o {
    private com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.a f = new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.a();
    private String g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MsgSyncItem e(int i, MessageSyncJsonElement messageSyncJsonElement) {
        return new MsgSyncItem((LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.d(messageSyncJsonElement.message, LstMessage.class), messageSyncJsonElement.message.toString(), i);
    }

    public void a(String str, final int i) {
        List k = m.b.i(com.xunmeng.pinduoduo.chat.api.foundation.f.g(str, MessageSyncJsonElement.class)).n(new com.xunmeng.pinduoduo.arch.foundation.a.c(i) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.a.p

            /* renamed from: a  reason: collision with root package name */
            private final int f11897a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return o.e(this.f11897a, (MessageSyncJsonElement) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11897a = i;
            }
        }).k();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) <= 0) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("SyncMessageNode", "onMessageSync, messageSyncItems is null");
            return;
        }
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("SyncMessageNode", "onMessageSync, syncType = " + i + ", messageSyncItems.size = " + com.xunmeng.pinduoduo.aop_defensor.l.u(k));
        m.b.i(com.xunmeng.pinduoduo.chat.datasdk.sync.a.a(m.b.i(k).o(q.f11898a).k())).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, i) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.a.r

            /* renamed from: a  reason: collision with root package name */
            private final o f11899a;
            private final int b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11899a.d(this.b, (List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11899a = this;
                this.b = i;
            }
        });
    }

    public o(String str) {
        this.g = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean c(MsgSyncItem msgSyncItem) {
        return !com.xunmeng.pinduoduo.chat.datasdk.sync.a.b(msgSyncItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void d(List<MsgSyncItem> list, int i) {
        final int i2;
        List<MsgSyncItem> k = m.b.i(list).o(s.f11900a).k();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) > 0) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("SyncMessageNode", "instructSyncItemList size " + com.xunmeng.pinduoduo.aop_defensor.l.u(k));
            new InstructMessageSyncNode(this.g, com.aimi.android.common.auth.b.g()).a(k);
        }
        List k2 = m.b.i(list).o(t.f11901a).k();
        if (i == 2) {
            i2 = 1;
        } else {
            i2 = 99;
        }
        IMallSDKOpenPoint iMallSDKOpenPoint = (IMallSDKOpenPoint) Router.build("chat_mall_sdk_open_point_service").getModuleService(IMallSDKOpenPoint.class);
        m.b n = m.b.i(k2).n(u.f11902a);
        iMallSDKOpenPoint.getClass();
        List<Message> k3 = n.n(v.a(iMallSDKOpenPoint)).k();
        m.b.i(k3).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(i2) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.a.w

            /* renamed from: a  reason: collision with root package name */
            private final int f11903a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((MMessage) ((Message) obj)).getMessageExt().type = this.f11903a;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11903a = i2;
            }
        });
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(k3) > 0) {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_check_userid_when_sync_6010", true)) {
                List<Message> list2 = null;
                if (this.g.contains(com.aimi.android.common.auth.b.g())) {
                    list2 = new b(this.g).a(k3);
                }
                if (this.g.contains(com.aimi.android.common.auth.b.g())) {
                    new com.xunmeng.pinduoduo.chat.mallsdk.impl.node.b(this.g, this.f).c(list2);
                    return;
                }
                return;
            }
            new com.xunmeng.pinduoduo.chat.mallsdk.impl.node.b(this.g, this.f).c(new b(this.g).a(k3));
        }
    }
}
