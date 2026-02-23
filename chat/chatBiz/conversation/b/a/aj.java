package com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Collection;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class aj extends b {
    public static com.android.efix.a i;
    private com.xunmeng.pinduoduo.chat.foundation.a.t q;

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void d(Collection<Conversation> collection) {
        if (com.android.efix.d.c(new Object[]{collection}, this, i, false, 21430).f1422a) {
            return;
        }
        final List k = m.b.i(collection).o(ak.f10065a).n(al.f10066a).k();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) > 0) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MomentsGroupUserInfoNode#fillUserInfo", new Runnable(this, k) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.am

                /* renamed from: a  reason: collision with root package name */
                private final aj f10067a;
                private final List b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10067a.o(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10067a = this;
                    this.b = k;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.b, com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void h() {
        if (com.android.efix.d.c(new Object[0], this, i, false, 21432).f1422a) {
            return;
        }
        super.h();
        this.l.i(this.q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(List list) {
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(this.k).n(list);
    }

    public aj(String str) {
        super(str);
        this.q = new com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.aj.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f10064a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void c(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10064a, false, 21434).f1422a) {
                    return;
                }
                aj.this.d(collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void d(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10064a, false, 21455).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.a(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void e(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10064a, false, 21486).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.c(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void f(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10064a, false, 21489).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.d(this, collection);
            }
        };
        this.l.h(this.q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean p(Conversation conversation) {
        if (!TextUtils.isEmpty(conversation.getNickName()) && !TextUtils.isEmpty(conversation.getLogo()) && !com.xunmeng.pinduoduo.basekit.util.q.f(com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "app_timeline_display_name_pinyin"))) {
            return false;
        }
        return true;
    }
}
