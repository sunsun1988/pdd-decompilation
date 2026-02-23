package com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_badge.enitity.BadgeResult;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.HomePageProps;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.PushConversation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Iterator;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class UnreadClearBinder implements com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e, UnreadClearViewHolder> {
    public HomePageProps e;
    public UnreadClearViewHolder f;
    private PDDFragment p;
    public int d = -1;
    private com.xunmeng.pinduoduo.app_badge.c q = new com.xunmeng.pinduoduo.app_badge.c() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.UnreadClearBinder.1
        @Override // com.xunmeng.pinduoduo.app_badge.c
        public void a(BadgeResult badgeResult) {
            if (badgeResult == null || UnreadClearBinder.this.d == badgeResult.count) {
                return;
            }
            UnreadClearBinder.this.d = badgeResult.count;
            if (UnreadClearBinder.this.d <= 0) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072Vc", "0");
                com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.b.c().d();
                m.b.a(UnreadClearBinder.this.e).g(cd.f10206a).f(ce.f10207a);
            } else if (UnreadClearBinder.this.f != null) {
                UnreadClearBinder.this.f.bind(UnreadClearBinder.this.d);
            }
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class UnreadClearViewHolder extends RecyclerView.ViewHolder implements DefaultLifecycleObserver {
        private Runnable lifeDestroyCallback;
        private TextView tvCountNote;

        public void bind(int i) {
            Object valueOf;
            TextView textView = this.tvCountNote;
            Object[] objArr = new Object[1];
            if (i > 99) {
                valueOf = "99+";
            } else {
                valueOf = Integer.valueOf(i);
            }
            objArr[0] = valueOf;
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, com.xunmeng.pinduoduo.aop_defensor.h.h("有%s条消息待查看", objArr));
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onDestroy(LifecycleOwner lifecycleOwner) {
            Runnable runnable = this.lifeDestroyCallback;
            if (runnable != null) {
                runnable.run();
            }
        }

        public UnreadClearViewHolder(View view, View.OnClickListener onClickListener, Runnable runnable) {
            super(view);
            this.tvCountNote = (TextView) view.findViewById(R.id.pdd_res_0x7f0919e2);
            this.lifeDestroyCallback = runnable;
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0917a0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, "一键已读");
            com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v.b(textView, textView.getContext().getResources().getColor(R.color.pdd_res_0x7f0602ba), com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#C51E14"));
            com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v.d(textView, 0, com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#FDF3F2"), ScreenUtil.dip2px(4.0f), 1, textView.getContext().getResources().getColor(R.color.pdd_res_0x7f0602ba), 0);
            textView.setOnClickListener(onClickListener);
            NewEventTrackerUtils.with(view.getContext()).pageElSn(5152632).impr().track();
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onCreate(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.a(this, lifecycleOwner);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onPause(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.d(this, lifecycleOwner);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onResume(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.c(this, lifecycleOwner);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onStart(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.b(this, lifecycleOwner);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onStop(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.e(this, lifecycleOwner);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean n(Conversation conversation) {
        if ((conversation instanceof PushConversation) && conversation.getAllUnreadCount() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    /* renamed from: g */
    public UnreadClearViewHolder b(LayoutInflater layoutInflater, final ViewGroup viewGroup) {
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.a.a.d.a(this.q, false);
        return new UnreadClearViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c015d, viewGroup, false), new View.OnClickListener(this, viewGroup) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.bw

            /* renamed from: a  reason: collision with root package name */
            private final UnreadClearBinder f10199a;
            private final ViewGroup b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f10199a.j(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10199a = this;
                this.b = viewGroup;
            }
        }, new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.bx

            /* renamed from: a  reason: collision with root package name */
            private final UnreadClearBinder f10200a;

            @Override // java.lang.Runnable
            public void run() {
                this.f10200a.i();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10200a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l() {
        PDDFragment pDDFragment = this.p;
        if (pDDFragment != null) {
            pDDFragment.hideLoading();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean m(Conversation conversation) {
        if (conversation.getAllUnreadCount() > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean o(Conversation conversation) {
        if (conversation.getAllUnreadCount() > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_unread_tip_fix_leak_6240", true)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Vd", "0");
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.a.a.d.c(this.q);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(ViewGroup viewGroup, View view) {
        NewEventTrackerUtils.with(viewGroup.getContext()).pageElSn(5152632).click().track();
        if (this.e.getFragment() instanceof PDDFragment) {
            PDDFragment pDDFragment = (PDDFragment) this.e.getFragment();
            this.p = pDDFragment;
            pDDFragment.showLoading(com.pushsdk.a.d, LoadingType.BLACK);
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "UnreadClearBinder", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.by

            /* renamed from: a  reason: collision with root package name */
            private final UnreadClearBinder f10201a;

            @Override // java.lang.Runnable
            public void run() {
                this.f10201a.k();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10201a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k() {
        for (Map.Entry<Integer, com.xunmeng.pinduoduo.chat.unifylayer.config.a> entry : com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().b().entrySet()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(m.b.i(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(entry.getValue().i()).k()).o(bz.f10202a).k());
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(entry.getValue().i()).u(((Conversation) V.next()).getUid());
            }
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(m.b.i(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(8)).k()).o(ca.f10203a).k());
        while (V2.hasNext()) {
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(8)).u(((PushConversation) ((Conversation) V2.next())).getMsgGroup());
        }
        Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(m.b.i(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(2)).k()).o(cb.f10204a).k());
        while (V3.hasNext()) {
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(2)).u(((Conversation) V3.next()).getUid());
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072VF", "0");
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "UnreadClearBinder", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.cc

            /* renamed from: a  reason: collision with root package name */
            private final UnreadClearBinder f10205a;

            @Override // java.lang.Runnable
            public void run() {
                this.f10205a.l();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10205a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    /* renamed from: h */
    public void c(UnreadClearViewHolder unreadClearViewHolder, com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e eVar, int i) {
        this.f = unreadClearViewHolder;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    public void a(HomePageProps homePageProps) {
        this.e = homePageProps;
    }
}
