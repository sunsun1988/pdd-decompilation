package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.RecyclerView.ViewHolder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MessageFlowProps;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class a<VH extends RecyclerView.ViewHolder> implements com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a, com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.a<MessageFlowProps, Message, as<VH>> {
    public MessageFlowProps f;
    private final ar t = new ar();
    private int u = -1;
    private int v = -1;
    private int w = -1;

    protected int k(int i) {
        if (i != 1) {
            if (i != 2) {
                return R.layout.pdd_res_0x7f0c0718;
            }
            return R.layout.pdd_res_0x7f0c071e;
        }
        return R.layout.pdd_res_0x7f0c0722;
    }

    protected abstract VH n(ViewGroup viewGroup, int i);

    protected abstract void o(as<VH> asVar, Message message, int i);

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a
    public void b(final Message message, final ClickAction clickAction) {
        m.b.a(this.f).g(c.f12453a).g(d.f12454a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(clickAction, message) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.e

            /* renamed from: a  reason: collision with root package name */
            private final ClickAction f12455a;
            private final Message b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a) obj).d(this.f12455a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12455a = clickAction;
                this.b = message;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int l(int i) {
        if (i == this.u) {
            return 0;
        }
        if (i == this.v) {
            return 1;
        }
        if (i != this.w) {
            return 0;
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int m(Message message) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(this.f.pageProps.selfUserId, message.getFrom())) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean s(Message message, View view) {
        com.xunmeng.pinduoduo.chat.api.debug.a.b(this.f.pageProps.fragment.getContext(), (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(message.getMessageBody(), JsonObject.class));
        return false;
    }

    private void x(View view, int i) {
        if (i != 0 && i != 1) {
            com.xunmeng.pinduoduo.chat.foundation.utils.c.c((LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e2a));
        } else if (q()) {
            com.xunmeng.pinduoduo.chat.foundation.utils.c.a((LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e2a));
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.a
    /* renamed from: h */
    public as<VH> c(ViewGroup viewGroup, int i) {
        int l = l(i);
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(k(l), viewGroup, false);
        x(inflate, l);
        as<VH> asVar = new as<>(inflate, l, p(), this.f);
        VH n = n(asVar.e, i);
        if (n != null && (n instanceof DefaultLifecycleObserver) && (inflate.getContext() instanceof FragmentActivity)) {
            ((FragmentActivity) inflate.getContext()).getLifecycle().a((DefaultLifecycleObserver) n);
        }
        asVar.e.addView(n.itemView);
        asVar.k(n);
        return asVar;
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.a
    /* renamed from: i */
    public void d(as<VH> asVar, final Message message, int i) {
        asVar.l(message, m(message), i);
        o(asVar, message, i);
        if (com.xunmeng.pinduoduo.chat.api.debug.a.a()) {
            asVar.itemView.setOnLongClickListener(new View.OnLongClickListener(this, message) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.b

                /* renamed from: a  reason: collision with root package name */
                private final a f12433a;
                private final Message b;

                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    return this.f12433a.s(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12433a = this;
                    this.b = message;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.a
    /* renamed from: j */
    public int e(Message message, com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.b bVar) {
        if (m(message) == 0) {
            if (this.u == -1) {
                this.u = bVar.a();
            }
            return this.u;
        } else if (m(message) == 1) {
            if (this.v == -1) {
                this.v = bVar.a();
            }
            return this.v;
        } else if (m(message) == 2) {
            if (this.w == -1) {
                this.w = bVar.a();
            }
            return this.w;
        } else {
            return 0;
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.a
    /* renamed from: g */
    public void a(MessageFlowProps messageFlowProps) {
        this.f = messageFlowProps;
    }

    protected ar p() {
        return this.t;
    }

    protected boolean q() {
        return true;
    }
}
