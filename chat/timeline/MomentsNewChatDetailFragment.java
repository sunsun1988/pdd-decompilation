package com.xunmeng.pinduoduo.chat.timeline;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowInsets;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.BarUtils;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.multiMedia.b;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.newChat.apm.MomentsChatApmViewModel;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.HeaderBean;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.model.ChatViewModel;
import com.xunmeng.pinduoduo.chat.newChat.liaoliao.ToastComponent;
import com.xunmeng.pinduoduo.chat.newChat.liaoliao.queryModule.SingleQueryModuleComponent;
import com.xunmeng.pinduoduo.chat.timeline.biz.MomentsChatInputPanelLeftComponent;
import com.xunmeng.pinduoduo.chat.timeline.config.MomentsChatConfig;
import com.xunmeng.pinduoduo.chat.timeline.refactor.MomentsChatVideoComponent;
import com.xunmeng.pinduoduo.chat.timeline.refactor.MomentsHeaderBannerComponent;
import com.xunmeng.pinduoduo.chat.timeline.refactor.MomentsTimelineBannerComponent;
import com.xunmeng.pinduoduo.chat.timeline.refactor.headerBelow.MomentsHeaderBelowComponent;
import com.xunmeng.pinduoduo.chat.timeline.video.MomentsChatSoundVideoBinder;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.GlobalEntity;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.GoodsEntity;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService;
import com.xunmeng.pinduoduo.timeline.extension.selection.Selection;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MomentsNewChatDetailFragment extends BaseChatFragment implements com.xunmeng.pinduoduo.chat.api.c.b {
    private String Q;
    private String ak;
    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.bubble.a.a al;
    private com.xunmeng.pinduoduo.chat.timeline.refactor.b am;
    private MomentsHeaderBannerComponent an;
    private MomentsChatVideoComponent ao;
    private com.xunmeng.pinduoduo.chat.timeline.biz.a.a ap;
    private com.xunmeng.pinduoduo.chat.biz.d.a aq;
    @EventTrackInfo(key = "page_sn", value = "47778")
    private String pageSn;
    @EventTrackInfo(key = "scid")
    private String scid;

    private String[] ar() {
        return new String[]{"other_scid", "group_id"};
    }

    @Override // com.xunmeng.pinduoduo.chat.api.c.b
    public boolean a(GlobalEntity globalEntity) {
        if (globalEntity == null || y() == null) {
            return true;
        }
        String uid = globalEntity.getUid();
        if (TextUtils.isEmpty(uid)) {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_should_show_notification_6190", true)) {
                uid = (String) m.a.a(globalEntity.getExtra()).g(j.f12966a).g(k.f12967a).g(l.f12968a).g(n.f12970a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.o

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsNewChatDetailFragment f12971a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                    public Object apply(Object obj) {
                        return this.f12971a.O((Uri) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12971a = this;
                    }
                }).b();
            } else {
                uid = (String) m.a.a(globalEntity.getExtra()).g(p.f12972a).g(q.f12973a).g(r.f12974a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.s

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsNewChatDetailFragment f13005a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                    public Object apply(Object obj) {
                        return this.f13005a.M((Uri) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f13005a = this;
                    }
                }).b();
            }
        }
        return !TextUtils.equals(y().uid, uid);
    }

    private MsgPageProps as(String str, String str2, String str3, String str4) {
        MsgPageProps msgPageProps = new MsgPageProps();
        String e = e();
        String g = com.xunmeng.pinduoduo.chat.timeline.b.b.g(e);
        if (TextUtils.isEmpty(g)) {
            PLog.logE("LiaoLiaoConfig", "SocialSceneManager.getScid() " + com.xunmeng.pinduoduo.timeline.extension.b.b.b(), "0");
            com.xunmeng.pinduoduo.common.track.a.a().c(NewBaseApplication.getContext()).e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30007")).d(17).g(new HashMap()).l();
        }
        msgPageProps.uid = str;
        msgPageProps.selfUserId = g;
        msgPageProps.identifier = e;
        msgPageProps.fragment = this;
        msgPageProps.iBizPlugin = at();
        msgPageProps.userInfo = new MsgPageProps.UserInfo();
        msgPageProps.userInfo.uid = str;
        msgPageProps.userInfo.nickname = str2;
        msgPageProps.userInfo.avatar = str3;
        msgPageProps.props = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str4, JsonObject.class);
        return msgPageProps;
    }

    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p at() {
        return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p() { // from class: com.xunmeng.pinduoduo.chat.timeline.MomentsNewChatDetailFragment.3
            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o b() {
                return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o() { // from class: com.xunmeng.pinduoduo.chat.timeline.MomentsNewChatDetailFragment.3.1
                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public AbsUIComponent b() {
                        return MomentsNewChatDetailFragment.this.k();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public AbsUIComponent c() {
                        if (!MomentsNewChatDetailFragment.this.t() && com.xunmeng.pinduoduo.chat.foundation.utils.ab.a()) {
                            return new MomentsHeaderBelowComponent();
                        }
                        return null;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public HeaderBean.RightBean e() {
                        return MomentsNewChatDetailFragment.this.s();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public AbsUIComponent f() {
                        return MomentsNewChatDetailFragment.this.m();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public AbsUIComponent g() {
                        return MomentsNewChatDetailFragment.this.n();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public AbsUIComponent i() {
                        return MomentsNewChatDetailFragment.this.l();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public AbsUIComponent j() {
                        return MomentsNewChatDetailFragment.this.j();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public AbsUIComponent k() {
                        return MomentsNewChatDetailFragment.this.o();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public boolean d() {
                        return true;
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r c() {
                return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r() { // from class: com.xunmeng.pinduoduo.chat.timeline.MomentsNewChatDetailFragment.3.2
                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public int[] b() {
                        return new int[]{0, 1, 14, 31, 53, 57, 58, 59, 60, 63, 65, 1004, 66, 35, 72, 73, 48, 64, 5, 67, 71, 75};
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a e(int i) {
                        if (i == 57) {
                            return new MomentsChatSoundVideoBinder();
                        }
                        return super.e(i);
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean i() {
                        return MomentsNewChatDetailFragment.this.u();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean l() {
                        return MomentsNewChatDetailFragment.this.w();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean m() {
                        return MomentsNewChatDetailFragment.this.H();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean n(int i) {
                        if (i == 57) {
                            return false;
                        }
                        return super.n(i);
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean d() {
                        return com.xunmeng.pinduoduo.chat.timeline.b.a.a();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean c() {
                        return true;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean f() {
                        return true;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean h() {
                        return false;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean j() {
                        return true;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean k() {
                        return true;
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q d() {
                return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q() { // from class: com.xunmeng.pinduoduo.chat.timeline.MomentsNewChatDetailFragment.3.3
                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public List<ImageAction> b() {
                        boolean z;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new ImageAction.Builder().logoRes("\ue865").logoResSize(20).name(ImString.getString((int) R.string.app_chat_action_gallery)).type(2).build());
                        arrayList.add(new ImageAction.Builder().logoRes("\ue85e").logoResSize(25).name(ImString.getString((int) R.string.app_chat_action_capture)).type(3).build());
                        arrayList.add(new ImageAction.Builder().logoRes("\ue85d").logoResSize(25).name(ImString.getString((int) R.string.app_chat_action_video_record)).type(10).build());
                        if (com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.a.j() || com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.d.b().f10623a) {
                            if (!MomentsNewChatDetailFragment.this.t()) {
                                arrayList.add(new ImageAction.Builder().logoRes("\ue9fc").logoResSize(18).name("视频通话").type(17).build());
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                NewEventTrackerUtils.with(MomentsNewChatDetailFragment.this.getContext()).pageElSn(669335).impr().track();
                            }
                        }
                        if (MomentsNewChatDetailFragment.this.t()) {
                            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_liaoliao_voice_msg_switch_5400", false) && Build.VERSION.SDK_INT >= 21) {
                                arrayList.add(new ImageAction.Builder().logoRes("\ue606").logoResSize(40).name(ImString.getString((int) R.string.app_chat_action_voice_msg)).type(20).useLocalIconFont(true).build());
                            }
                            arrayList.add(new ImageAction.Builder().logoRes("\ue807").logoResSize(35).name(ImString.getString((int) R.string.app_timeline_chat_edit_action_name_red_envelope)).type(6).build());
                        } else {
                            arrayList.add(new ImageAction.Builder().logoRes("\ue807").logoResSize(35).name(ImString.getString((int) R.string.app_timeline_chat_edit_action_name_red_envelope)).type(6).build());
                        }
                        if (com.xunmeng.pinduoduo.chat.biz.d.a.d() && com.xunmeng.pinduoduo.chat.biz.d.a.b) {
                            arrayList.add(new ImageAction.Builder().logoRes("\ue9cf").logoResSize(29).name(ImString.getString((int) R.string.app_timeline_chat_edit_action_name_location)).type(19).build());
                        }
                        arrayList.add(new ImageAction.Builder().logoRes("\ue608").logoResSize(40).name(ImString.getString((int) R.string.app_timeline_chat_edit_action_name_v4)).type(18).useLocalIconFont(true).build());
                        return MomentsNewChatDetailFragment.this.au(arrayList);
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public List<Integer> c() {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(1);
                        arrayList.add(2);
                        return arrayList;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public AbsUIComponent f() {
                        return MomentsNewChatDetailFragment.this.r();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public boolean i() {
                        return MomentsNewChatDetailFragment.this.I();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public InputFilter[] m() {
                        return com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_modify_300_input_text_5830", true) ? new InputFilter[]{new com.xunmeng.pinduoduo.chat.timeline.c.a(VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS)} : new InputFilter[]{new com.xunmeng.pinduoduo.chat.timeline.c.a(300)};
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public String d() {
                        return "chat.gif_liaoliao";
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q
                    public boolean n() {
                        return true;
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s e() {
                return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s() { // from class: com.xunmeng.pinduoduo.chat.timeline.MomentsNewChatDetailFragment.3.4
                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s
                    public List<AbsUIComponent> b() {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new ToastComponent());
                        List<AbsUIComponent> i = MomentsNewChatDetailFragment.this.i();
                        if (i != null) {
                            arrayList.addAll(i);
                        }
                        return arrayList;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s
                    public com.xunmeng.pinduoduo.chat.newChat.base.msglist.bubble.a.a h() {
                        return MomentsNewChatDetailFragment.this.al;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s
                    public AbsUIComponent i() {
                        if (MomentsNewChatDetailFragment.this.ao == null) {
                            MomentsNewChatDetailFragment.this.ao = new MomentsChatVideoComponent();
                        }
                        return MomentsNewChatDetailFragment.this.ao;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s
                    public AbsUIComponent j() {
                        return MomentsNewChatDetailFragment.this.q();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s
                    public AbsUIComponent k() {
                        return MomentsNewChatDetailFragment.this.p();
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s
                    public boolean l() {
                        return MomentsNewChatDetailFragment.this.t();
                    }
                };
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<ImageAction> au(List<ImageAction> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            return m.b.i(list).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.m

                /* renamed from: a  reason: collision with root package name */
                private final MomentsNewChatDetailFragment f12969a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return this.f12969a.ab((ImageAction) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12969a = this;
                }
            }).k();
        }
        return list;
    }

    private void aw(Intent intent) {
        if (intent == null) {
            return;
        }
        String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "moments_goods_selected_postcard");
        String f2 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "moments_comment_selected_postcard");
        if (!TextUtils.isEmpty(f)) {
            List list = (List) com.xunmeng.pinduoduo.chat.api.foundation.f.b(f, new TypeToken<List<GoodsEntity>>() { // from class: com.xunmeng.pinduoduo.chat.timeline.MomentsNewChatDetailFragment.5
            }.getType());
            if (!com.xunmeng.pinduoduo.social.common.util.a.c(list)) {
                List k = m.b.i(list).o(e.f12936a).k();
                List<GoodsEntity> k2 = m.b.i(list).o(f.f12937a).k();
                if (!com.xunmeng.pinduoduo.social.common.util.a.c(k)) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(k);
                    while (V.hasNext()) {
                        com.xunmeng.pinduoduo.chat.timeline.a.a.a().b(getContext(), y().uid, (GoodsEntity) V.next());
                    }
                }
                if (!com.xunmeng.pinduoduo.social.common.util.a.c(k2)) {
                    ax(k2);
                }
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007330\u0005\u0007%s", "0", f);
        } else if (!TextUtils.isEmpty(f2)) {
            GoodsEntity goodsEntity = (GoodsEntity) com.xunmeng.pinduoduo.chat.api.foundation.f.a(f2, GoodsEntity.class);
            if (goodsEntity != null) {
                if (!TextUtils.isEmpty(goodsEntity.getMallId())) {
                    com.xunmeng.pinduoduo.chat.timeline.a.a.a().b(getContext(), y().uid, goodsEntity);
                } else {
                    ax(Collections.singletonList(goodsEntity));
                }
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007330\u0005\u0007%s", "0", f2);
        }
    }

    private void ax(List<GoodsEntity> list) {
        showLoading(com.pushsdk.a.d, LoadingType.BLACK);
        List k = m.b.i(list).n(g.f12938a).k();
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "MomentsNewChatDetailFragment#sendGoodsCard1", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.h

            /* renamed from: a  reason: collision with root package name */
            private final MomentsNewChatDetailFragment f12964a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12964a.T();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12964a = this;
            }
        });
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.a.c(com.xunmeng.pinduoduo.timeline.extension.b.b.b(), Collections.singletonList(y().uid), k, new com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean>() { // from class: com.xunmeng.pinduoduo.chat.timeline.MomentsNewChatDetailFragment.6
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            public void b(String str, Object obj) {
                ThreadPool threadPool = ThreadPool.getInstance();
                ThreadBiz threadBiz = ThreadBiz.Chat;
                final MomentsNewChatDetailFragment momentsNewChatDetailFragment = MomentsNewChatDetailFragment.this;
                threadPool.uiTask(threadBiz, "MomentsNewChatDetailFragment#sendGoodsCard3", new Runnable(momentsNewChatDetailFragment) { // from class: com.xunmeng.pinduoduo.chat.timeline.ac

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsNewChatDetailFragment f12905a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f12905a.hideLoading();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12905a = momentsNewChatDetailFragment;
                    }
                });
            }

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            /* renamed from: d */
            public void a(Boolean bool) {
                ThreadPool threadPool = ThreadPool.getInstance();
                ThreadBiz threadBiz = ThreadBiz.Chat;
                final MomentsNewChatDetailFragment momentsNewChatDetailFragment = MomentsNewChatDetailFragment.this;
                threadPool.uiTask(threadBiz, "MomentsNewChatDetailFragment#sendGoodsCard2", new Runnable(momentsNewChatDetailFragment) { // from class: com.xunmeng.pinduoduo.chat.timeline.ab

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsNewChatDetailFragment f12904a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f12904a.hideLoading();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12904a = momentsNewChatDetailFragment;
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ay(final List<FriendInfo> list, final int i) {
        if (list == null || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            return;
        }
        final FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("MomentsNewChatDetailFragment#sendPersonalCard", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.timeline.MomentsNewChatDetailFragment.7
            @Override // java.lang.Runnable
            public void run() {
                MomentsNewChatDetailFragment.this.az(friendInfo);
                MomentsNewChatDetailFragment.this.ay(list, i + 1);
            }
        }, 50L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void S(AbsUIComponent absUIComponent) {
        absUIComponent.mUIView.setPadding(0, BarUtils.l(getActivity()), 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Y(View view) {
        new com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.b.a().a(y(), 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Z(View view) {
        new com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.b.a().a(y(), 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean ab(ImageAction imageAction) {
        String str = "app_chat_moments_input_hide_6340_" + imageAction.getType();
        if (t()) {
            str = str + "_group";
        }
        boolean s = com.xunmeng.pinduoduo.apollo.a.l().s(str, false);
        if (s) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000733s\u0005\u0007%s\u0005\u0007%s", "0", imageAction.getName(), Integer.valueOf(imageAction.getType()));
        }
        return !s;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment
    protected boolean h(final Event event) {
        char c;
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_head_right_click", event.name)) {
            J();
            return true;
        }
        String str = event.name;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -91112638:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "inputpanel_grid_item_event")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 577352255:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_flow_card_msg_has_revoked")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1039075541:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_flow_goods_card_click")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1080741752:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_head_change_status_bar_color")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1637566029:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "input_panel_goods_mall")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c != 4) {
                            com.xunmeng.pinduoduo.chat.timeline.refactor.b bVar = this.am;
                            if (bVar != null && bVar.a(event)) {
                                return true;
                            }
                            return false;
                        }
                        av();
                        return true;
                    }
                    if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) event.object)) {
                        L(this, 0, true, false);
                    } else {
                        L(this, -1, true, false);
                    }
                    return true;
                }
                JsonObject jsonObject = (JsonObject) event.object;
                if (!com.xunmeng.pinduoduo.social.common.util.c.c(jsonObject)) {
                    String e = com.xunmeng.pinduoduo.social.common.util.c.e(jsonObject, "goods_id");
                    String e2 = com.xunmeng.pinduoduo.social.common.util.c.e(jsonObject, "msg_id");
                    String e3 = com.xunmeng.pinduoduo.social.common.util.c.e(jsonObject, "sender_id");
                    if (!TextUtils.isEmpty(e) && !TextUtils.isEmpty(e2)) {
                        TimelineService timelineService = (TimelineService) Router.build("app_route_timeline_service").getModuleService(TimelineService.class);
                        boolean t = t();
                        String str2 = com.pushsdk.a.d;
                        if (t && y() != null) {
                            str2 = y().uid;
                        }
                        timelineService.momentsChatReport(getActivity(), "click", v(), String.valueOf(1594415), e3, e, e2, str2);
                    }
                }
                return true;
            }
            if (event.object instanceof Long) {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("MomentsNewChatDetailFragment#revoke", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.timeline.MomentsNewChatDetailFragment.4
                    @Override // java.lang.Runnable
                    public void run() {
                        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().k(com.xunmeng.pinduoduo.aop_defensor.p.c((Long) event.object));
                    }
                });
            }
            return true;
        }
        if (event.object instanceof Integer) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) event.object);
            if (b != 6) {
                if (b != 15) {
                    switch (b) {
                        case 17:
                            NewEventTrackerUtils.with(getContext()).pageElSn(669335).click().track();
                            com.xunmeng.pinduoduo.chat.biz.multiMedia.b.c(getContext()).a(new b.C0520b("视频通话", new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.w

                                /* renamed from: a  reason: collision with root package name */
                                private final MomentsNewChatDetailFragment f13020a;

                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    this.f13020a.Z(view);
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f13020a = this;
                                }
                            }).j("\ue9fc", 1)).a(new b.C0520b("语音通话", new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.x

                                /* renamed from: a  reason: collision with root package name */
                                private final MomentsNewChatDetailFragment f13021a;

                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    this.f13021a.Y(view);
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f13021a = this;
                                }
                            }).j("\ue9fe", 1)).b();
                            break;
                        case 18:
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(y().uid);
                            Selection.Builder.get().setSelectMode(Selection.SelectMode.MULTI_ONLY).setConfirmMode(Selection.ConfirmMode.SET_RESULT).setFilterOutScidList(arrayList).setCanSelectNone(false).setMainTitle(ImString.getString((int) R.string.app_timeline_chat_share_chat_selected_title)).scene("CONTACT_SEND").build().a(this, 998);
                            break;
                        case 19:
                            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.aq, v.f13009a);
                            break;
                    }
                } else {
                    av();
                }
            } else {
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ap, u.f13008a);
            }
        }
        return true;
    }

    public List<AbsUIComponent> i() {
        ArrayList arrayList = new ArrayList();
        if (com.xunmeng.pinduoduo.chat.foundation.utils.ab.e()) {
            arrayList.add(new SingleQueryModuleComponent());
        }
        return arrayList;
    }

    public AbsUIComponent k() {
        if (this.an == null) {
            this.an = new MomentsHeaderBannerComponent();
        }
        return this.an;
    }

    public AbsUIComponent r() {
        return new MomentsChatInputPanelLeftComponent();
    }

    public HeaderBean.RightBean s() {
        HeaderBean.RightBean rightBean = new HeaderBean.RightBean();
        rightBean.iconFont = "\ue95e";
        return rightBean;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean V(GoodsEntity goodsEntity) {
        return !TextUtils.isEmpty(goodsEntity.getMallId());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ChatViewModel X(FragmentActivity fragmentActivity) {
        return (ChatViewModel) ViewModelProviders.of(fragmentActivity).get(ChatViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void ad(FragmentActivity fragmentActivity) {
        ((MomentsChatApmViewModel) ViewModelProviders.of(fragmentActivity).get(MomentsChatApmViewModel.class)).c();
        ((MomentsChatApmViewModel) ViewModelProviders.of(fragmentActivity).get(MomentsChatApmViewModel.class)).d();
    }

    private void av() {
        String str;
        Integer num;
        if (!com.xunmeng.pinduoduo.util.aa.a()) {
            EventTrackSafetyUtils.with(getContext()).pageElSn(2413478).click().track();
            boolean z = false;
            Group group = (Group) m.b.a(this).g(y.f13022a).g(z.f13023a).g(aa.f12903a).g(c.f12933a).b();
            if (group != null && group.getGroupExt().tag == 5) {
                z = true;
            }
            boolean t = t();
            if (y() != null) {
                str = y().uid;
            } else {
                str = com.pushsdk.a.d;
            }
            if (group != null && group.getGroupExt() != null) {
                num = Integer.valueOf(group.getGroupExt().tag);
            } else {
                num = null;
            }
            com.xunmeng.pinduoduo.chat.timeline.a.b.b(this, t, z, str, num);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void az(FriendInfo friendInfo) {
        if (y() != null && !TextUtils.isEmpty(y().uid)) {
            com.xunmeng.pinduoduo.chat.timeline.b.b.e(getContext(), friendInfo, y().uid);
        }
    }

    public void J() {
        Context context = getContext();
        if (y() != null && context != null) {
            EventTrackSafetyUtils.with(getContext()).pageElSn(2667846).click().track();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("userId", y().selfUserId);
            jsonObject.addProperty(GroupMemberFTSPO.UID, y().uid);
            jsonObject.addProperty("identifier", y().identifier);
            ForwardProps forwardProps = new ForwardProps("pdd_chat_setting.html");
            forwardProps.setType("pdd_chat_setting");
            forwardProps.setProps(jsonObject.toString());
            com.xunmeng.pinduoduo.router.e.a(context, forwardProps, null);
        }
    }

    public void K() {
        int i;
        if (isAdded() && this.rootView != null && getActivity() != null) {
            View decorView = getActivity().getWindow().getDecorView();
            if (Build.VERSION.SDK_INT >= 16) {
                i = 1280;
            } else {
                i = 0;
            }
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
            this.rootView.setPadding(0, 0, 0, 0);
            if (Build.VERSION.SDK_INT >= 20) {
                this.rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.xunmeng.pinduoduo.chat.timeline.MomentsNewChatDetailFragment.8
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        return windowInsets.consumeSystemWindowInsets();
                    }
                });
            }
            m.b.a(x().findComponent("HeaderComponent")).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.i

                /* renamed from: a  reason: collision with root package name */
                private final MomentsNewChatDetailFragment f12965a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f12965a.S((AbsUIComponent) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12965a = this;
                }
            });
        }
    }

    public void L(final BaseFragment baseFragment, final int i, final boolean z, boolean z2) {
        long j;
        if (baseFragment.getActivity() instanceof BaseActivity) {
            PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat);
            Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.chat.timeline.MomentsNewChatDetailFragment.9
                @Override // java.lang.Runnable
                public void run() {
                    if (!baseFragment.isAdded()) {
                        return;
                    }
                    BaseActivity baseActivity = (BaseActivity) baseFragment.getActivity();
                    if (baseActivity.isSuitForDarkMode()) {
                        baseActivity.changeStatusBarColor(i, z);
                    } else {
                        baseActivity.changeStatusBarColor(-16777216, false);
                    }
                }
            };
            if (z2) {
                j = 60;
            } else {
                j = 0;
            }
            mainHandler.postDelayed("MomentsNewChatDetailFragment#changeStatus", runnable, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String M(Uri uri) {
        String[] ar = ar();
        String str = com.pushsdk.a.d;
        for (String str2 : ar) {
            str = com.xunmeng.pinduoduo.aop_defensor.q.a(uri, str2);
            if (!TextUtils.isEmpty(str)) {
                break;
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String O(Uri uri) {
        String[] ar = ar();
        String str = com.pushsdk.a.d;
        for (String str2 : ar) {
            str = com.xunmeng.pinduoduo.aop_defensor.q.a(uri, str2);
            if (!TextUtils.isEmpty(str)) {
                break;
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void T() {
        x().dispatchSingleEvent(Event.obtain("msg_flow_sroll_to_bottom", null));
    }

    public String e() {
        return MomentsChatConfig.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0092  */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps f() {
        /*
            r7 = this;
            android.os.Bundle r0 = r7.getArguments()
            if (r0 == 0) goto La9
            java.lang.String r1 = "props"
            boolean r2 = r0.containsKey(r1)
            if (r2 == 0) goto La9
            java.io.Serializable r0 = r0.getSerializable(r1)
            com.aimi.android.common.entity.ForwardProps r0 = (com.aimi.android.common.entity.ForwardProps) r0
            java.lang.String r1 = ""
            r7.scid = r1
            if (r0 == 0) goto L88
            java.lang.String r2 = r0.getProps()
            if (r2 == 0) goto L88
            java.lang.String r0 = r0.getProps()     // Catch: java.lang.Exception -> L68
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L65
            r2.<init>(r0)     // Catch: java.lang.Exception -> L65
            java.lang.String[] r3 = r7.ar()     // Catch: java.lang.Exception -> L65
            int r4 = r3.length     // Catch: java.lang.Exception -> L65
            r5 = 0
        L2f:
            if (r5 >= r4) goto L43
            r6 = r3[r5]     // Catch: java.lang.Exception -> L65
            java.lang.String r6 = r2.optString(r6)     // Catch: java.lang.Exception -> L65
            r7.scid = r6     // Catch: java.lang.Exception -> L65
            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Exception -> L65
            if (r6 != 0) goto L40
            goto L43
        L40:
            int r5 = r5 + 1
            goto L2f
        L43:
            java.lang.String r3 = "display_name"
            java.lang.String r3 = r2.optString(r3)     // Catch: java.lang.Exception -> L65
            java.lang.String r4 = "avatar"
            java.lang.String r4 = r2.optString(r4)     // Catch: java.lang.Exception -> L62
            java.lang.String r5 = "goods_id"
            java.lang.String r5 = r2.optString(r5)     // Catch: java.lang.Exception -> L60
            r7.Q = r5     // Catch: java.lang.Exception -> L60
            java.lang.String r5 = "back_url"
            java.lang.String r2 = r2.optString(r5)     // Catch: java.lang.Exception -> L60
            r7.ak = r2     // Catch: java.lang.Exception -> L60
            goto L86
        L60:
            r2 = move-exception
            goto L6c
        L62:
            r2 = move-exception
            r4 = r1
            goto L6c
        L65:
            r2 = move-exception
            r3 = r1
            goto L6b
        L68:
            r2 = move-exception
            r0 = r1
            r3 = r0
        L6b:
            r4 = r3
        L6c:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r1)
            java.lang.String r1 = com.xunmeng.pinduoduo.aop_defensor.l.s(r2)
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            java.lang.String r2 = "Pdd.MomentsNewChatDetailFragment"
            java.lang.String r5 = "0"
            com.tencent.mars.xlog.PLog.logE(r2, r1, r5)
        L86:
            r1 = r3
            goto L8a
        L88:
            r0 = r1
            r4 = r0
        L8a:
            java.lang.String r2 = r7.Q
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto La2
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.bubble.a.a r2 = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.bubble.a.a
            r3 = 2131757515(0x7f1009cb, float:1.9145968E38)
            java.lang.String r3 = com.xunmeng.pinduoduo.util.ImString.getString(r3)
            java.lang.String r5 = r7.Q
            r2.<init>(r3, r5)
            r7.al = r2
        La2:
            java.lang.String r2 = r7.scid
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps r0 = r7.as(r2, r1, r4, r0)
            return r0
        La9:
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps r0 = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.timeline.MomentsNewChatDetailFragment.f():com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps");
    }

    public AbsUIComponent o() {
        if (com.xunmeng.pinduoduo.chat.foundation.utils.ab.e()) {
            return new MomentsTimelineBannerComponent();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (y() != null) {
            com.xunmeng.pinduoduo.chat.timeline.refactor.a.a(x(), y().userInfo.nickname);
            this.am = new com.xunmeng.pinduoduo.chat.timeline.refactor.b(y());
            this.ap = new com.xunmeng.pinduoduo.chat.timeline.biz.a.a(getContext(), y());
            MsgPageProps y = y();
            this.aq = new com.xunmeng.pinduoduo.chat.biz.d.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().e(y.getIdentifier()), y.uid, y.fragment);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("MomentsNewChatDetailFragment#fitsSystem", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.timeline.MomentsNewChatDetailFragment.1
                @Override // java.lang.Runnable
                public void run() {
                    MomentsNewChatDetailFragment.this.K();
                }
            });
        }
        L(this, -1, true, true);
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().e(new a.InterfaceC0549a() { // from class: com.xunmeng.pinduoduo.chat.timeline.MomentsNewChatDetailFragment.2
            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.InterfaceC0549a
            public void a(long j) {
                if (!MomentsNewChatDetailFragment.this.isAdded()) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(Long.valueOf(j));
                MomentsNewChatDetailFragment.this.x().dispatchSingleEvent(Event.obtain("msg_flow_notify_data_range_changed", arrayList));
            }
        });
        com.xunmeng.pinduoduo.chat.chatBiz.a.a.d(this.ak);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment, com.xunmeng.pinduoduo.chat.base.fragment.ComponentFragment, android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, final Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 998) {
            if (i != 1083) {
                if (i == 1999 && i2 == -1) {
                    com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.aq, new com.xunmeng.pinduoduo.chat.api.foundation.c(intent) { // from class: com.xunmeng.pinduoduo.chat.timeline.d

                        /* renamed from: a  reason: collision with root package name */
                        private final Intent f12935a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            ((com.xunmeng.pinduoduo.chat.biz.d.a) obj).f(this.f12935a);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f12935a = intent;
                        }
                    });
                    return;
                }
                return;
            }
            aw(intent);
        } else if (intent != null && com.xunmeng.pinduoduo.aop_defensor.j.i(intent, "selected_friends") != null) {
            ay((List) com.xunmeng.pinduoduo.aop_defensor.j.i(intent, "selected_friends"), 0);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        final FragmentActivity activity;
        super.onCreate(bundle);
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.d.b().e();
        com.xunmeng.pinduoduo.chat.biz.d.a.c();
        com.xunmeng.pinduoduo.chat.timeline.b.b.a();
        registerEvent("im_update_user_remark_name", "on_recommend_goods_selected");
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_moments_chat_apm_6360", true) && (activity = getActivity()) != null) {
            m.a.a(activity.getWindow()).g(a.f12901a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(activity) { // from class: com.xunmeng.pinduoduo.chat.timeline.b

                /* renamed from: a  reason: collision with root package name */
                private final FragmentActivity f12911a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ThreadPool.getInstance().postTaskWithView((View) obj, ThreadBiz.Chat, "MomentsNewChatDetailFragment#viewPost", new Runnable(this.f12911a) { // from class: com.xunmeng.pinduoduo.chat.timeline.t

                        /* renamed from: a  reason: collision with root package name */
                        private final FragmentActivity f13007a;

                        @Override // java.lang.Runnable
                        public void run() {
                            MomentsNewChatDetailFragment.ad(this.f13007a);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f13007a = r1;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12911a = activity;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pinduoduo.chat.timeline.video.d.a().e();
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().f();
        com.xunmeng.pinduoduo.chat.timeline.biz.a.a aVar = this.ap;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        MomentsHeaderBannerComponent momentsHeaderBannerComponent;
        super.onReceive(message0);
        if (message0 == null) {
            return;
        }
        String str = message0.name;
        char c = 65535;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != -903533551) {
            if (i == 1593395623 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "on_recommend_goods_selected")) {
                c = 1;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "im_update_user_remark_name")) {
            c = 0;
        }
        if (c != 0) {
            if (c == 1 && isAdded() && y() != null) {
                String optString = message0.payload.optString("param_key_uid");
                Object opt = message0.payload.opt("param_key_intent");
                if (TextUtils.equals(optString, y().uid) && (opt instanceof Intent)) {
                    aw((Intent) opt);
                }
            }
        } else if (isAdded()) {
            String optString2 = message0.payload.optString("scid");
            if (y() != null && TextUtils.equals(y().uid, optString2) && (momentsHeaderBannerComponent = this.an) != null) {
                momentsHeaderBannerComponent.updateUserInfo();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.BaseChatFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        MomentsHeaderBannerComponent momentsHeaderBannerComponent = this.an;
        if (momentsHeaderBannerComponent != null) {
            momentsHeaderBannerComponent.refreshNotificationBanner();
        }
    }

    public boolean H() {
        return false;
    }

    public boolean I() {
        return true;
    }

    public AbsUIComponent j() {
        return null;
    }

    public AbsUIComponent l() {
        return null;
    }

    public AbsUIComponent m() {
        return null;
    }

    public AbsUIComponent n() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onFinished() {
        super.onFinished();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
    }

    public AbsUIComponent p() {
        return null;
    }

    public AbsUIComponent q() {
        return null;
    }

    public boolean t() {
        return false;
    }

    public boolean u() {
        return true;
    }

    public String v() {
        return "47778";
    }

    public boolean w() {
        return true;
    }
}
