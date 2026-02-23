package com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import java.util.Collection;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends b {
    public static com.android.efix.a i;
    private com.xunmeng.pinduoduo.chat.foundation.a.t o;

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.b, com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void h() {
        if (com.android.efix.d.c(new Object[0], this, i, false, 21383).f1422a) {
            return;
        }
        super.h();
        this.l.i(this.o);
    }

    public e(String str) {
        super(str);
        this.o = new com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.e.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f10077a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void c(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10077a, false, 21395).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.b(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void d(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10077a, false, 21387).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.a(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void e(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10077a, false, 21385).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.messagebox.b.b.a(com.xunmeng.pinduoduo.chat.messagebox.service.a.f11959a, "true");
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void f(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10077a, false, 21396).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.d(this, collection);
            }
        };
        this.l.h(this.o);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void d(Collection<Conversation> collection) {
    }
}
