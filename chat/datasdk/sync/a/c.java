package com.xunmeng.pinduoduo.chat.datasdk.sync.a;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.o;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.z;
import com.xunmeng.pinduoduo.chat.datasdk.sync.MsgSyncItem;
import com.xunmeng.pinduoduo.chat.datasdk.sync.model.MessageSyncJsonElement;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements com.xunmeng.pinduoduo.chat.sync.messagesynchandler.serviceinterface.a {
    private String i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean h(int i, MessageSyncJsonElement messageSyncJsonElement) {
        if (messageSyncJsonElement != null && messageSyncJsonElement.message != null) {
            JsonObject asJsonObject = messageSyncJsonElement.message.getAsJsonObject();
            if (asJsonObject.has("chat_type_id") && i == asJsonObject.get("chat_type_id").getAsInt()) {
                return true;
            }
        }
        return false;
    }

    public void b(int i, int i2) {
        if (i2 == 1 && !com.xunmeng.pinduoduo.chat.datasdk.sync.b.b(this.i)) {
            com.xunmeng.pinduoduo.chat.datasdk.sync.b.a(this.i);
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("IMsgSyncListenerDistribute", "save onMessageSyncFinish  identifier %s", this.i);
            com.xunmeng.pinduoduo.chat.sync.a.a.b().c(new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sync.a.j

                /* renamed from: a  reason: collision with root package name */
                private final c f11014a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11014a.c();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11014a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean e(MsgSyncItem msgSyncItem) {
        return !TextUtils.equals(msgSyncItem.message.getFrom().getUid(), msgSyncItem.message.getTo().getUid());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean f(String str, MsgSyncItem msgSyncItem) {
        if ((msgSyncItem.message.getFrom() != null && TextUtils.equals(msgSyncItem.message.getFrom().getUid(), str)) || (msgSyncItem.message.getTo() != null && TextUtils.equals(msgSyncItem.message.getTo().getUid(), str))) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c() {
        new o(this.i).b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(List list) {
        ((z) com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.i).c()).A(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ MsgSyncItem g(int i, MessageSyncJsonElement messageSyncJsonElement) {
        String jsonElement = messageSyncJsonElement.message.toString();
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.c("IMsgSyncListenerDistribute", "IMsgSyncListenerDistribute  identifier " + this.i + "  messageStr " + jsonElement);
        return new MsgSyncItem((LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.d(messageSyncJsonElement.message, LstMessage.class), jsonElement, i);
    }

    public c(String str) {
        this.i = str;
    }

    public void a(final int i, String str, int i2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("IMsgSyncListenerDistribute", "IMsgSyncListenerDistribute, data is null");
            return;
        }
        List g = com.xunmeng.pinduoduo.chat.api.foundation.f.g(str, MessageSyncJsonElement.class);
        final int chatTypeId = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.i).f().getChatTypeId(this.i);
        List k = m.b.i(m.b.i(m.b.i(g).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(chatTypeId) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sync.a.d

            /* renamed from: a  reason: collision with root package name */
            private final int f11008a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return c.h(this.f11008a, (MessageSyncJsonElement) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11008a = chatTypeId;
            }
        }).k()).n(new com.xunmeng.pinduoduo.arch.foundation.a.c(this, i) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sync.a.e

            /* renamed from: a  reason: collision with root package name */
            private final c f11009a;
            private final int b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f11009a.g(this.b, (MessageSyncJsonElement) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11009a = this;
                this.b = i;
            }
        }).k()).o(f.f11010a).k();
        if (!com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.i).f().isIdentifierGroup(this.i)) {
            final String selfUserId = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.i).f().getSelfUserId(this.i);
            if (TextUtils.isEmpty(selfUserId)) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("IMsgSyncListenerDistribute", " selfUserId empty ");
            } else {
                k = m.b.i(k).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(selfUserId) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sync.a.g

                    /* renamed from: a  reason: collision with root package name */
                    private final String f11011a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                    public boolean test(Object obj) {
                        return c.f(this.f11011a, (MsgSyncItem) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11011a = selfUserId;
                    }
                }).k();
            }
        }
        m.b.i(com.xunmeng.pinduoduo.chat.datasdk.sync.a.a(m.b.i(k).o(h.f11012a).k())).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sync.a.i

            /* renamed from: a  reason: collision with root package name */
            private final c f11013a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11013a.d((List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11013a = this;
            }
        });
    }
}
