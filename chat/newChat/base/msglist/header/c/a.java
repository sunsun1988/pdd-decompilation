package com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.c;

import android.app.Activity;
import android.arch.lifecycle.ViewModelProviders;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.b.c;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.HeaderComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.c.a;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.model.ChatViewModel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private MsgPageProps k;
    private HeaderComponent l;
    private C0546a m;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class C0546a implements c.a<Group> {
        private com.xunmeng.pinduoduo.chat.api.foundation.g<Group> c;
        private String d;

        public C0546a(com.xunmeng.pinduoduo.chat.api.foundation.g<Group> gVar, String str) {
            this.c = gVar;
            this.d = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(Group group) {
            if (TextUtils.equals(group.getGroupId(), this.d)) {
                this.c.a(group);
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onChange(List<Group> list) {
            m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.c.g

                /* renamed from: a  reason: collision with root package name */
                private final a.C0546a f12095a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f12095a.b((Group) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12095a = this;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onAdd(List<Group> list) {
            com.xunmeng.pinduoduo.chat.base.b.d.a(this, list);
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onDelete(List<Group> list) {
            com.xunmeng.pinduoduo.chat.base.b.d.b(this, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ChatViewModel h(Activity activity) {
        return (ChatViewModel) ViewModelProviders.of((FragmentActivity) activity).get(ChatViewModel.class);
    }

    public void c(com.xunmeng.pinduoduo.chat.api.foundation.g<Group> gVar) {
        this.m = new C0546a(gVar, this.k.uid);
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(this.k.identifier).h(this.m);
    }

    public void d() {
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(this.k.identifier).i(this.m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(final Group group) {
        final int i;
        if (group != null) {
            if (group.getGroupExt().groupMemberSize > 0) {
                i = group.getGroupExt().groupMemberSize;
            } else if (group.getGroupMembers() != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.l.u(group.getGroupMembers());
            } else {
                i = 0;
            }
            ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "HeaderGroupPresenter#onGroupChangeUpdateTitle2", new Runnable(this, group, i) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.c.d

                /* renamed from: a  reason: collision with root package name */
                private final a f12092a;
                private final Group b;
                private final int c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12092a.i(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12092a = this;
                    this.b = group;
                    this.c = i;
                }
            });
            m.b.a(this.l.getActivity()).g(e.f12093a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(group) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.c.f

                /* renamed from: a  reason: collision with root package name */
                private final Group f12094a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((ChatViewModel) obj).b(this.f12094a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12094a = group;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j() {
        Group o = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(this.k.identifier).o(this.k.uid);
        if (o != null) {
            b(o);
        }
    }

    public a(HeaderComponent headerComponent, MsgPageProps msgPageProps) {
        this.l = headerComponent;
        this.k = msgPageProps;
        n();
        c(new com.xunmeng.pinduoduo.chat.api.foundation.g<Group>() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.c.a.1
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            /* renamed from: d */
            public void a(Group group) {
                a.this.b(group);
            }

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            public void b(String str, Object obj) {
            }
        });
    }

    private void n() {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "HeaderGroupPresenter#initGroupTitle", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.c.b

            /* renamed from: a  reason: collision with root package name */
            private final a f12090a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12090a.j();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12090a = this;
            }
        });
    }

    public void b(final Group group) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "HeaderGroupPresenter#onGroupChangeUpdateTitle", new Runnable(this, group) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.c.c

            /* renamed from: a  reason: collision with root package name */
            private final a f12091a;
            private final Group b;

            @Override // java.lang.Runnable
            public void run() {
                this.f12091a.f(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12091a = this;
                this.b = group;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(Group group, int i) {
        if (!TextUtils.isEmpty(group.getGroupName())) {
            if (this.k.userInfo != null) {
                this.k.userInfo.nickname = group.getGroupName();
            }
            this.l.updateTitle(group.getGroupName());
        } else {
            this.l.updateTitle("群聊");
        }
        if (com.xunmeng.pinduoduo.chat.base.c.b.b(group.getGroupMembers())) {
            this.l.showGroupMember(com.pushsdk.a.d);
        } else {
            HeaderComponent headerComponent = this.l;
            headerComponent.showGroupMember("(" + i + ")");
        }
        this.l.showRightIcon(false);
    }

    public void a() {
    }

    public void e() {
        d();
    }
}
