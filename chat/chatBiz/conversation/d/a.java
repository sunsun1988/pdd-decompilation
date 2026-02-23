package com.xunmeng.pinduoduo.chat.chatBiz.conversation.d;

import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a<T extends Conversation> extends Trackable<T> {
    public abstract void b(BaseFragment baseFragment);

    public void a(BaseFragment baseFragment) {
        if (this.t == 0) {
            return;
        }
        if (!b.a().contains(((Conversation) this.t).getUid())) {
            b.a().add(((Conversation) this.t).getUid());
            b(baseFragment);
        }
        if (!b.b().containsKey(((Conversation) this.t).getUid()) || ((Conversation) this.t).getAllUnreadCount() != com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(b.b(), ((Conversation) this.t).getUid()))) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(b.b(), ((Conversation) this.t).getUid(), Integer.valueOf(((Conversation) this.t).getAllUnreadCount()));
            c(baseFragment);
        }
    }

    public a(T t) {
        super(t);
    }

    public void c(BaseFragment baseFragment) {
    }
}
