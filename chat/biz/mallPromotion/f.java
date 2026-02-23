package com.xunmeng.pinduoduo.chat.biz.mallPromotion;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.model.MallChatViewModel;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview.ChatMsgRecyclerView;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f9567a;
    public com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview.g b;
    private final String n;
    private final Context o;
    private m p;
    private final com.xunmeng.pinduoduo.chat.foundation.baseComponent.e q;
    private a r;
    private ViewGroup s;
    private ViewGroup t;
    private ViewGroup u;
    private ChatMsgRecyclerView v;
    private b w;
    private final boolean x;

    private ViewGroup y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f9567a, false, 4966);
        if (c.f1422a) {
            return (ViewGroup) c.b;
        }
        if (this.x) {
            return this.u;
        }
        if (z()) {
            return this.t;
        }
        return this.s;
    }

    private boolean z() {
        View childAt;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f9567a, false, 4967);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        ChatMsgRecyclerView chatMsgRecyclerView = this.v;
        return (chatMsgRecyclerView == null || (childAt = chatMsgRecyclerView.getChildAt(chatMsgRecyclerView.getChildCount() - 1)) == null || childAt.getBottom() + ScreenUtil.dip2px(15.0f) <= this.v.getHeight()) ? false : true;
    }

    public void c(b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, f9567a, false, 4956).f1422a) {
            return;
        }
        this.w = bVar;
        bVar.b(this);
    }

    public void d(String str, String str2, String str3) {
        int i = 0;
        if (!com.android.efix.d.c(new Object[]{str, str2, str3}, this, f9567a, false, 4959).f1422a && this.o != null && !TextUtils.isEmpty(this.n) && !TextUtils.equals(MConversation.getOfficialMallId(), this.n)) {
            m mVar = new m(this.n, str, new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.biz.mallPromotion.h

                /* renamed from: a  reason: collision with root package name */
                private final f f9569a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f9569a.i((com.xunmeng.pinduoduo.chat.biz.mallPromotion.entity.a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9569a = this;
                }
            });
            this.p = mVar;
            if (!TextUtils.isEmpty(str3)) {
                i = com.xunmeng.pinduoduo.basekit.commonutil.b.a(str3);
            }
            mVar.b(str2, i);
        }
    }

    public void f(String str, int i) {
        m mVar;
        if (!com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f9567a, false, 4964).f1422a && (mVar = this.p) != null) {
            mVar.b(str, i);
        }
    }

    public void g() {
        if (com.android.efix.d.c(new Object[0], this, f9567a, false, 4965).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.r, i.f9570a);
    }

    public int h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f9567a, false, 4968);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        a aVar = this.r;
        if (aVar != null) {
            return aVar.c();
        }
        return 0;
    }

    public void e(LinearLayout linearLayout, FrameLayout frameLayout, LinearLayout linearLayout2, ChatMsgRecyclerView chatMsgRecyclerView) {
        this.s = linearLayout;
        this.t = frameLayout;
        this.u = linearLayout2;
        this.v = chatMsgRecyclerView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(com.xunmeng.pinduoduo.chat.biz.mallPromotion.entity.a aVar) {
        int i;
        if (aVar != null) {
            i = aVar.d.f9564a;
        } else {
            i = -1;
        }
        if (aVar != null && i == 5) {
            if (this.r == null) {
                this.r = new t(this.o, this.s, this.n, i, this.x, this.q);
            }
            this.r.f(this.w);
            this.r.a(y());
            if (this.r.d() != i) {
                return;
            }
            this.r.b(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean j(com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar, Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("update_msg_list_top_padding", event.name)) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) event.object);
            com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview.g gVar = this.b;
            if (gVar != null) {
                gVar.g(b);
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("promotion_header_height_change", event.name)) {
            final int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) event.object);
            m.b.a(this.o).g(j.f9571a).g(k.f9572a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(b2) { // from class: com.xunmeng.pinduoduo.chat.biz.mallPromotion.l

                /* renamed from: a  reason: collision with root package name */
                private final int f9573a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((MallChatViewModel) obj).d(this.f9573a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9573a = b2;
                }
            });
        }
        return eVar.handleEvent(event);
    }

    public f(Context context, String str, boolean z, final com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar) {
        this.o = context;
        this.n = str;
        this.x = z;
        this.q = new com.xunmeng.pinduoduo.chat.foundation.baseComponent.e(this, eVar) { // from class: com.xunmeng.pinduoduo.chat.biz.mallPromotion.g

            /* renamed from: a  reason: collision with root package name */
            private final f f9568a;
            private final com.xunmeng.pinduoduo.chat.foundation.baseComponent.e b;

            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
            public boolean handleEvent(Event event) {
                return this.f9568a.j(this.b, event);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9568a = this;
                this.b = eVar;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallChatViewModel l(FragmentActivity fragmentActivity) {
        return (MallChatViewModel) ViewModelProviders.of(fragmentActivity).get(MallChatViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ FragmentActivity m(Context context) {
        return (FragmentActivity) context;
    }
}
