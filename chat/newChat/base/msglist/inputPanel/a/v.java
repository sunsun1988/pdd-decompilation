package com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a;

import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.MentionUsersClickAction;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.GroupMember;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.InputPanelComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.v;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.model.InputPanelAtControl;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.GroupInfoManager;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.friends.TimelineFriend;
import com.xunmeng.pinduoduo.timeline.extension.selection.Selection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    public InputPanelComponent f12211a;
    private MsgPageProps v;
    private InputPanelAtControl w;
    private Group x;
    private String y = com.pushsdk.a.d;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.v$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Selection.a {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b() {
            v.this.f12211a.dispatchSingleEvent(Event.obtain("input_panel_toggle_keyboard", null));
        }

        @Override // com.xunmeng.pinduoduo.timeline.extension.selection.Selection.a
        public void e(Bundle bundle) {
            if (bundle != null && bundle.getSerializable("selected_friends") != null) {
                v.this.e((List) bundle.getSerializable("selected_friends"));
            }
        }

        @Override // com.xunmeng.pinduoduo.timeline.extension.selection.Selection.a
        public void f() {
            ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "InputPanelGroupPresenter#Selection", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.al

                /* renamed from: a  reason: collision with root package name */
                private final v.AnonymousClass1 f12149a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12149a.b();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12149a = this;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.timeline.extension.selection.Selection.a
        public void g(boolean z) {
            com.xunmeng.pinduoduo.timeline.extension.selection.c.b(this, z);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.v$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements Selection.a {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b() {
            v.this.f12211a.dispatchSingleEvent(Event.obtain("input_panel_toggle_keyboard", null));
        }

        @Override // com.xunmeng.pinduoduo.timeline.extension.selection.Selection.a
        public void e(Bundle bundle) {
            if (bundle != null && bundle.getSerializable("selected_friends") != null) {
                v.this.e((List) bundle.getSerializable("selected_friends"));
            }
        }

        @Override // com.xunmeng.pinduoduo.timeline.extension.selection.Selection.a
        public void f() {
            ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "InputPanelGroupPresenter#Selection", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.am

                /* renamed from: a  reason: collision with root package name */
                private final v.AnonymousClass2 f12150a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12150a.b();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12150a = this;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.timeline.extension.selection.Selection.a
        public void g(boolean z) {
            com.xunmeng.pinduoduo.timeline.extension.selection.c.b(this, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ TimelineFriend m(Group group, final GroupMember groupMember) {
        TimelineFriend timelineFriend = new TimelineFriend();
        timelineFriend.setScid(groupMember.getUid());
        timelineFriend.setNickname(groupMember.getUserNick());
        timelineFriend.setNicknamePinyin(com.xunmeng.pinduoduo.chat.api.foundation.f.g(groupMember.getGroupExt().userNickPinyin, TimelineFriend.PinyinEntity.class));
        timelineFriend.setAvatar(groupMember.getAvatar());
        timelineFriend.setDisplayName(groupMember.getRemarkName());
        timelineFriend.setDisplayNamePinyin(com.xunmeng.pinduoduo.chat.api.foundation.f.g(groupMember.getPingYin(), TimelineFriend.PinyinEntity.class));
        timelineFriend.setUserTag((String) m.b.a(group).g(aj.f12147a).g(ak.f12148a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(groupMember) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.y

            /* renamed from: a  reason: collision with root package name */
            private final GroupMember f12216a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return v.o(this.f12216a, (List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12216a = groupMember;
            }
        }).g(z.f12217a).b());
        return timelineFriend;
    }

    private String z(final Group group) {
        return com.xunmeng.pinduoduo.chat.api.foundation.f.e(m.b.i(m.b.i(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.v.identifier).e().k(this.v.uid, group.getGroupMembers())).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.x

            /* renamed from: a  reason: collision with root package name */
            private final v f12215a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f12215a.q((GroupMember) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12215a = this;
            }
        }).k()).n(new com.xunmeng.pinduoduo.arch.foundation.a.c(group) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.ad

            /* renamed from: a  reason: collision with root package name */
            private final Group f12141a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return v.m(this.f12141a, (GroupMember) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12141a = group;
            }
        }).k());
    }

    public boolean d(Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_card_avatar_long_click", event.name)) {
            GroupInfoManager.MemberUserInfo c = GroupInfoManager.b().c(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(6), this.v.uid, ((Message) event.object).getFrom());
            if (c != null) {
                this.f12211a.addSelectMemberToEditTextByLongClick(c.nickName, c.uid);
            }
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("input_panel_input_at_text_clear_old_text", event.name)) {
            final MentionUsersClickAction.MentionUserParams mentionUserParams = (MentionUsersClickAction.MentionUserParams) event.object;
            if (mentionUserParams != null) {
                this.w.d(this.v, mentionUserParams.scid_list, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, mentionUserParams) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.af

                    /* renamed from: a  reason: collision with root package name */
                    private final v f12143a;
                    private final MentionUsersClickAction.MentionUserParams b;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        this.f12143a.j(this.b, (String) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12143a = this;
                        this.b = mentionUserParams;
                    }
                });
            }
            return true;
        } else {
            return false;
        }
    }

    public void e(List<FriendInfo> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            final FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
            ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "InputPanelGroupPresenter#getGroupMemberAt", new Runnable(this, friendInfo) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.ag

                /* renamed from: a  reason: collision with root package name */
                private final v f12144a;
                private final FriendInfo b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12144a.i(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12144a = this;
                    this.b = friendInfo;
                }
            });
        }
    }

    public com.google.gson.g f(final String str) {
        InputPanelAtControl inputPanelAtControl = this.w;
        if (inputPanelAtControl != null) {
            List k = m.b.i(inputPanelAtControl.b()).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(str) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.ah

                /* renamed from: a  reason: collision with root package name */
                private final String f12145a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return v.h(this.f12145a, (InputPanelAtControl.AtMemberInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12145a = str;
                }
            }).k();
            this.w.g();
            return InputPanelAtControl.f(k);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(FriendInfo friendInfo) {
        this.f12211a.concatSelectMemberToEditText(friendInfo.getNickname(), friendInfo.getScid());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(MentionUsersClickAction.MentionUserParams mentionUserParams, final String str) {
        if (mentionUserParams.welcome_text != null && com.xunmeng.pinduoduo.aop_defensor.l.u(mentionUserParams.welcome_text) > 0) {
            str = str + ((String) com.xunmeng.pinduoduo.aop_defensor.l.y(mentionUserParams.welcome_text, new Random().nextInt(com.xunmeng.pinduoduo.aop_defensor.l.u(mentionUserParams.welcome_text))));
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "InputPanelGroupPresenter#atText", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.ai

            /* renamed from: a  reason: collision with root package name */
            private final v f12146a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f12146a.k(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12146a = this;
                this.b = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(String str) {
        this.f12211a.addAtMemberToEditTextClearOldText(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l() {
        this.x = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(this.v.identifier).o(this.v.uid);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r() {
        if (this.x != null) {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_use_new_at_6120", true)) {
                final String z = z(this.x);
                ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "InputPanelGroupPresenter#afterTextChanged", new Runnable(this, z) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.aa

                    /* renamed from: a  reason: collision with root package name */
                    private final v f12138a;
                    private final String b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f12138a.u(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12138a = this;
                        this.b = z;
                    }
                });
                return;
            }
            final String b = com.xunmeng.pinduoduo.timeline.extension.b.b.b();
            final List k = m.b.i(this.x.getGroupMembers()).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(b) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.ab

                /* renamed from: a  reason: collision with root package name */
                private final String f12139a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return v.t(this.f12139a, (String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12139a = b;
                }
            }).k();
            ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "InputPanelGroupPresenter#afterTextChanged", new Runnable(this, k) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.ac

                /* renamed from: a  reason: collision with root package name */
                private final v f12140a;
                private final List b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12140a.s(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12140a = this;
                    this.b = k;
                }
            });
        }
    }

    public v(InputPanelComponent inputPanelComponent, MsgPageProps msgPageProps, InputPanelAtControl inputPanelAtControl) {
        this.f12211a = inputPanelComponent;
        this.v = msgPageProps;
        this.w = inputPanelAtControl;
    }

    private void A() {
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "InputPanelGroupPresenter#initGroupInfo", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.ae

            /* renamed from: a  reason: collision with root package name */
            private final v f12142a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12142a.l();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12142a = this;
            }
        });
    }

    private boolean B(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!TextUtils.isEmpty(str2) && com.xunmeng.pinduoduo.aop_defensor.l.m(str) <= com.xunmeng.pinduoduo.aop_defensor.l.m(str2)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean h(String str, InputPanelAtControl.AtMemberInfo atMemberInfo) {
        if (!TextUtils.isEmpty(str)) {
            if (!str.contains("@" + atMemberInfo.nickName + " ")) {
                if (str.endsWith("@" + atMemberInfo.nickName)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Group.UserLabelInfo o(GroupMember groupMember, List list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        Group.UserLabelInfo userLabelInfo = null;
        while (V.hasNext()) {
            Group.UserLabelInfo userLabelInfo2 = (Group.UserLabelInfo) V.next();
            if (!TextUtils.isEmpty(userLabelInfo2.scid) && TextUtils.equals(groupMember.getUid(), userLabelInfo2.scid)) {
                userLabelInfo = userLabelInfo2;
            }
        }
        return userLabelInfo;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean t(String str, String str2) {
        return !TextUtils.equals(str2, str);
    }

    public void c(String str, int i) {
        if (!TextUtils.isEmpty(str) && B(str, this.y) && i > 0 && i <= com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
            if (TextUtils.equals(com.pushsdk.a.d + str.charAt(i - 1), "@")) {
                this.f12211a.dispatchSingleEvent(Event.obtain("hide_keyboard_only_event", null));
                ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "InputPanelGroupPresenter#afterTextChanged", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.w

                    /* renamed from: a  reason: collision with root package name */
                    private final v f12214a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f12214a.r();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12214a = this;
                    }
                });
            }
        }
        this.y = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean q(GroupMember groupMember) {
        return !TextUtils.equals(groupMember.getUid(), this.v.selfUserId);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(List list) {
        FragmentActivity fragmentActivity;
        Selection build = Selection.Builder.get().setMainTitle("选择提醒的人").setSelectMode(Selection.SelectMode.SINGLE_ONLY).setLimitedSelectedScids(list).setCanSelectNone(false).setConfirmMode(Selection.ConfirmMode.MESSAGE).build();
        if (this.f12211a.getContext() instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) this.f12211a.getContext();
        } else {
            fragmentActivity = null;
        }
        build.f(fragmentActivity, new AnonymousClass2());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(String str) {
        FragmentActivity fragmentActivity;
        Selection build = Selection.Builder.get().setMainTitle("选择提醒的人").setSelectMode(Selection.SelectMode.SINGLE_ONLY).setLimitedSelectedFriendsListStr(str).setCanSelectNone(false).setConfirmMode(Selection.ConfirmMode.MESSAGE).build();
        if (this.f12211a.getContext() instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) this.f12211a.getContext();
        } else {
            fragmentActivity = null;
        }
        build.f(fragmentActivity, new AnonymousClass1());
    }

    public void b() {
        A();
    }

    public void g() {
    }
}
