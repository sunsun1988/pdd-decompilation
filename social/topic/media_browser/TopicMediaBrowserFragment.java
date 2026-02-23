package com.xunmeng.pinduoduo.social.topic.media_browser;

import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.component.AbsUiComponent;
import com.xunmeng.pinduoduo.social.common.component.Event;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.internal.RegisterEvent;
import com.xunmeng.pinduoduo.social.common.media_browser.DanMuComponent;
import com.xunmeng.pinduoduo.social.common.media_browser.UserInfoComponent;
import com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment;
import com.xunmeng.pinduoduo.social.common.vo.Status;
import com.xunmeng.pinduoduo.social.topic.media_browser.TopicMediaBrowserFragment;
import com.xunmeng.pinduoduo.social.topic.media_browser.component.BottomCommentComponent;
import com.xunmeng.pinduoduo.social.topic.media_browser.component.TopicShareComponent;
import com.xunmeng.pinduoduo.social.topic.media_browser.component.TopicThumbUpComponent;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ISocialKeyboardWindowService;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@RegisterEvent({"MOMENTS_MESSAGE_TAB_PRAISE", "PDD_MOMENT_MY_INFO_CHANGE", "MOMENTS_MESSAGE_TAB_SYNC_COMMENT"})
/* loaded from: classes6.dex */
public class TopicMediaBrowserFragment extends BaseMediaBrowserFragment {
    private User M;
    private boolean N;
    private String O;
    private List<User> P;
    private final boolean Q = com.xunmeng.pinduoduo.social.topic.b.b.b();
    @EventTrackInfo(key = "page_name", value = "pxq_topic_pic_view")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "115200")
    private String pageSn;

    private com.xunmeng.pinduoduo.social.common.media_browser.a.a R() {
        return new com.xunmeng.pinduoduo.social.common.media_browser.a.a() { // from class: com.xunmeng.pinduoduo.social.topic.media_browser.TopicMediaBrowserFragment.1

            /* compiled from: Pdd */
            /* renamed from: com.xunmeng.pinduoduo.social.topic.media_browser.TopicMediaBrowserFragment$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes6.dex */
            public class C08901 implements com.xunmeng.pinduoduo.social.common.media_browser.a.d {
                C08901() {
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c c() {
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this) { // from class: com.xunmeng.pinduoduo.social.topic.media_browser.n
                        private final TopicMediaBrowserFragment.AnonymousClass1.C08901 b;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.u(map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    };
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c r() {
                    return new com.xunmeng.pinduoduo.social.common.media_browser.a.c(this) { // from class: com.xunmeng.pinduoduo.social.topic.media_browser.m
                        private final TopicMediaBrowserFragment.AnonymousClass1.C08901 b;

                        @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.c
                        public void a(Map map) {
                            this.b.v(map);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    };
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void u(Map map) {
                    NewEventTrackerUtils.with(TopicMediaBrowserFragment.this.getContext()).pageElSn(6835008).click().track();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void v(Map map) {
                    NewEventTrackerUtils.with(TopicMediaBrowserFragment.this.getContext()).pageElSn(6835010).click().track();
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c a() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.a(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c b() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c d() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.d(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c e() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.e(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c f() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.f(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c g() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.g(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c h() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.h(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c i() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.i(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c j() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.j(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c k() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.k(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c l() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.l(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c m(boolean z) {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.m(this, z);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c n() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.n(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c o() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.o(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c p() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.p(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c q(String str, long j) {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.q(this, str, j);
                }

                @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.d
                public com.xunmeng.pinduoduo.social.common.media_browser.a.c s() {
                    return com.xunmeng.pinduoduo.social.common.media_browser.a.e.s(this);
                }
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> b() {
                return new UserInfoComponent();
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> c() {
                if (TopicMediaBrowserFragment.this.Q) {
                    return null;
                }
                return new DanMuComponent();
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> f() {
                return new BottomCommentComponent();
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> g() {
                return new TopicThumbUpComponent();
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> h() {
                return new TopicShareComponent();
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public com.xunmeng.pinduoduo.social.common.media_browser.a.d j() {
                return new C08901();
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent a() {
                return com.xunmeng.pinduoduo.social.common.media_browser.a.b.a(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent d() {
                return com.xunmeng.pinduoduo.social.common.media_browser.a.b.d(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent e() {
                return com.xunmeng.pinduoduo.social.common.media_browser.a.b.e(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.media_browser.a.a
            public AbsUiComponent i() {
                return com.xunmeng.pinduoduo.social.common.media_browser.a.b.i(this);
            }
        };
    }

    private List<Comment> S() {
        List<User> list = this.P;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(this.P));
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.P); i++) {
                Comment comment = new Comment();
                comment.setUp(true);
                comment.setNanoTime(String.valueOf(System.currentTimeMillis() * 1000000));
                comment.setFromUser((User) com.xunmeng.pinduoduo.aop_defensor.l.y(this.P, i));
                ArrayList arrayList2 = new ArrayList();
                ConversationInfo conversationInfo = new ConversationInfo();
                conversationInfo.setType(1);
                conversationInfo.setContent(ImString.get(R.string.app_social_topic_up));
                arrayList2.add(conversationInfo);
                comment.setConversationInfo(arrayList2);
                arrayList.add(comment);
            }
            return arrayList;
        }
        return new ArrayList(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I(Bundle bundle) {
        this.g.g = (Review) JSONFormatUtils.fromJson(bundle.getString("review_info"), Review.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J(com.xunmeng.pinduoduo.social.common.vo.b bVar) {
        if (bVar == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<Comment> S = S();
        if (bVar.f22251a == Status.SUCCESS && bVar.c != 0) {
            arrayList.addAll((Collection) bVar.c);
        }
        arrayList.addAll(S);
        this.f.dispatchSingleEvent(Event.obtain("event_init_dan_mu_data", arrayList));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void K(Bundle bundle) {
        String string = bundle.getString("from_user", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(string)) {
            this.M = (User) JSONFormatUtils.fromJson(string, User.class);
        }
        String string2 = bundle.getString("liked_friends", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(string2)) {
            this.P = JSONFormatUtils.fromJson2List(string2, User.class);
        }
        this.N = bundle.getBoolean("quoted");
        this.O = bundle.getString("unique_sn", com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment, com.xunmeng.pinduoduo.social.common.media_browser.fq.a
    public void a() {
        HashMap hashMap = new HashMap(1);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "event_key_play_quoted_animation", false);
        this.f.broadcastEvent(Event.obtain("event_double_click_quote", true, hashMap));
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    protected Map<String, String> extraAttributesForPageView() {
        if (TextUtils.isEmpty(this.O)) {
            return null;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "postsn", this.O);
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment
    public com.xunmeng.pinduoduo.social.common.media_browser.b.a n() {
        if (this.g != null) {
            return this.g;
        }
        this.g = new com.xunmeng.pinduoduo.social.common.media_browser.b.a();
        this.g.f21888a = this.k;
        this.g.b = this.l;
        this.g.k = this;
        this.g.l = getPagerAdapter();
        this.g.j = getPhotoBrowserConfig();
        this.g.m = R();
        this.g.o = this.N;
        this.g.c = this.O;
        this.g.n = this.i;
        this.g.q = false;
        if (com.xunmeng.pinduoduo.social.topic.b.b.d()) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).h(j.f22659a).h(k.f22660a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.topic.media_browser.l
                private final TopicMediaBrowserFragment b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.I((Bundle) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
        if (this.M != null) {
            this.g.f = com.xunmeng.pinduoduo.social.common.media_browser.b.b.c().e(ImString.getString((int) R.string.app_social_topic_media_browser_user_hint)).d(this.M);
        }
        return this.g;
    }

    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        ISocialKeyboardWindowService iSocialKeyboardWindowService = (ISocialKeyboardWindowService) Router.build("app_route_social_keyboard_service").getGlobalService(ISocialKeyboardWindowService.class);
        if (iSocialKeyboardWindowService.isShowing()) {
            FragmentActivity activity = getActivity();
            if (activity != null && !com.xunmeng.pinduoduo.util.a.d(activity)) {
                iSocialKeyboardWindowService.hide();
                return true;
            }
            return true;
        }
        return super.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        TopicMediaBrowserViewModel topicMediaBrowserViewModel = (TopicMediaBrowserViewModel) ViewModelProviders.of(this).get(TopicMediaBrowserViewModel.class);
        topicMediaBrowserViewModel.b().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.social.topic.media_browser.i

            /* renamed from: a  reason: collision with root package name */
            private final TopicMediaBrowserFragment f22658a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f22658a.J((com.xunmeng.pinduoduo.social.common.vo.b) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22658a = this;
            }
        });
        if (!this.Q) {
            topicMediaBrowserViewModel.c(this.O);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment, com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).h(f.f22656a).h(g.f22657a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.topic.media_browser.h
            private final TopicMediaBrowserFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.K((Bundle) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        RegisterEvent registerEvent = (RegisterEvent) getClass().getAnnotation(RegisterEvent.class);
        if (registerEvent != null) {
            registerEvent(registerEvent.value());
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment, com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RegisterEvent registerEvent = (RegisterEvent) getClass().getAnnotation(RegisterEvent.class);
        if (registerEvent != null) {
            unRegisterEvent(registerEvent.value());
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        Comment comment;
        super.onReceive(message0);
        if (r() && !TextUtils.isEmpty(message0.name)) {
            PLog.logI("TopicMediaBrowserFragment", "receive message name " + message0.name, "0");
            String str = message0.name;
            char c = 65535;
            int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            if (i != -624930071) {
                if (i != 934420542) {
                    if (i == 1767513674 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "MOMENTS_MESSAGE_TAB_PRAISE")) {
                        c = 1;
                    }
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDD_MOMENT_MY_INFO_CHANGE")) {
                    c = 2;
                }
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "MOMENTS_MESSAGE_TAB_SYNC_COMMENT")) {
                c = 0;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c == 2) {
                        if (this.g != null) {
                            this.g.q = false;
                        }
                        this.f.broadcastEvent(Event.obtain("event_disable_show_topic_share_icon", null));
                        return;
                    }
                    return;
                }
                String optString = message0.payload.optString("moments_action_from_post_sn");
                String optString2 = message0.payload.optString("moments_praise_state");
                if (TextUtils.equals(optString, this.O) && !TextUtils.isEmpty(optString2)) {
                    this.f.broadcastEvent(Event.obtain("event_sync_quote", Boolean.valueOf(TextUtils.equals(optString2, "moments_praise_add_state"))));
                }
            } else if (!TextUtils.equals(message0.payload.optString("moments_action_from_post_sn"), this.O) || (comment = (Comment) message0.payload.opt("moments_add_comment")) == null) {
            } else {
                if (TextUtils.equals(message0.payload.optString("moments_moment_type"), "moments_add")) {
                    this.f.dispatchSingleEvent(Event.obtain("event_insert_dan_mu_item", comment));
                } else {
                    this.f.dispatchSingleEvent(Event.obtain("event_delete_dan_mu_item", comment));
                }
            }
        }
    }
}
