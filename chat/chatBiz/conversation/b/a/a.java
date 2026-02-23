package com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.newChat.daren.IDarenService;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends b {
    public static com.android.efix.a i;
    private com.xunmeng.pinduoduo.chat.foundation.a.t o;

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void d(Collection<Conversation> collection) {
        if (com.android.efix.d.c(new Object[]{collection}, this, i, false, 21369).f1422a) {
            return;
        }
        ((IDarenService) Router.build("chat_daren_inner_service").getModuleService(IDarenService.class)).fillUserInfo(new ArrayList(collection), this.k);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.b, com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void h() {
        if (com.android.efix.d.c(new Object[0], this, i, false, 21384).f1422a) {
            return;
        }
        super.h();
        this.l.i(this.o);
    }

    public a(String str) {
        super(str);
        this.o = new com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f10054a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void c(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10054a, false, 21371).f1422a) {
                    return;
                }
                a.this.d(collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void d(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10054a, false, 21382).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.a(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void e(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10054a, false, 21373).f1422a) {
                    return;
                }
                a.this.d(collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void f(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10054a, false, 21399).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.d(this, collection);
            }
        };
        this.l.h(this.o);
    }
}
