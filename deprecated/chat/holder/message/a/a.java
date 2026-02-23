package com.xunmeng.pinduoduo.deprecated.chat.holder.message.a;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class a {
    private int e = -1;
    private int f = -1;
    private int g = -1;

    public abstract Class<? extends com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.k> d(int i);

    /* JADX INFO: Access modifiers changed from: protected */
    public int c(int i) {
        if (i == this.e) {
            return 0;
        }
        if (i == this.f) {
            return 1;
        }
        if (i != this.g) {
            return 0;
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int a(Message message) {
        if (message.isMiddle()) {
            return 2;
        }
        if (com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.e(message.getLstMessage())) {
            return 0;
        }
        return 1;
    }

    public int b(Message message, com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.b bVar) {
        if (a(message) == 0) {
            if (this.e == -1) {
                this.e = bVar.a();
            }
            return this.e;
        } else if (a(message) == 1) {
            if (this.f == -1) {
                this.f = bVar.a();
            }
            return this.f;
        } else if (a(message) == 2) {
            if (this.g == -1) {
                this.g = bVar.a();
            }
            return this.g;
        } else {
            return 0;
        }
    }
}
