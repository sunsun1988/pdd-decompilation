package com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.HomePageProps;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<Conversation>, e> {
    public static com.android.efix.a e = null;
    public static int g = 0;
    public static int h = 1;
    public static int i = 2;
    protected HomePageProps f;
    private final String m = com.xunmeng.pinduoduo.arch.config.m.j().y("ab_chat_conversation_list_cell_show_style_7000", com.pushsdk.a.d);

    public void d(e eVar, Conversation conversation) {
        if (com.android.efix.d.c(new Object[]{eVar, conversation}, this, e, false, 5008).f1422a) {
            return;
        }
        eVar.d(conversation);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    /* renamed from: j */
    public e b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup}, this, e, false, 5006);
        if (c.f1422a) {
            return (e) c.b;
        }
        int i2 = g;
        if (com.xunmeng.pinduoduo.chat.base.c.a.n()) {
            if (TextUtils.equals("1", this.m)) {
                i2 = h;
                inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0124, viewGroup, false);
            } else if (TextUtils.equals("2", this.m)) {
                i2 = i;
                inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0125, viewGroup, false);
            } else {
                inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0818, viewGroup, false);
            }
        } else {
            inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0818, viewGroup, false);
        }
        return new e(inflate, i2);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    /* renamed from: k */
    public void c(final e eVar, com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<Conversation> eVar2, int i2) {
        if (com.android.efix.d.c(new Object[]{eVar, eVar2, new Integer(i2)}, this, e, false, 5007).f1422a) {
            return;
        }
        if (i2 != com.xunmeng.pinduoduo.aop_defensor.l.u(this.f.getListAdapter().c()) - 1) {
            int i3 = i2 + 1;
            if (((com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f.getListAdapter().c(), i3)).f10146a != 3 && (i3 >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.f.getListAdapter().c()) || ((com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f.getListAdapter().c(), i3)).f10146a != 21)) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(eVar.b, 0);
                final Conversation b = eVar2.b();
                if (this.f.getListAdapter().d() == null && b != null) {
                    d(eVar, b);
                    eVar.f10209a.setOnClickListener(new View.OnClickListener(this, eVar, b) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.d

                        /* renamed from: a  reason: collision with root package name */
                        private final c f10208a;
                        private final e b;
                        private final Conversation c;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f10208a.l(this.b, this.c, view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f10208a = this;
                            this.b = eVar;
                            this.c = b;
                        }
                    });
                    if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.am.b().f10110a) && TextUtils.equals(com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.am.b().f10110a, b.getUid())) {
                        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.ac.b(eVar.f10209a);
                        return;
                    } else {
                        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.ac.a(eVar.f10209a, b.isTop());
                        return;
                    }
                }
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(eVar.b, 8);
        final Conversation b2 = eVar2.b();
        if (this.f.getListAdapter().d() == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(e eVar, Conversation conversation, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.ac.b(eVar.f10209a);
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.am.b().f10110a = conversation.getUid();
        this.f.getListAdapter().d().e(view, conversation);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    public void a(HomePageProps homePageProps) {
        this.f = homePageProps;
    }
}
