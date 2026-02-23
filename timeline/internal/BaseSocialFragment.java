package com.xunmeng.pinduoduo.timeline.internal;

import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.Observer;
import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.FrameLayout;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.aimi.android.common.mvp.a;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.BaseTimelineFragment;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.event.observer.SocialObserver;
import com.xunmeng.pinduoduo.social.common.util.MarmotErrorEvent;
import com.xunmeng.pinduoduo.social.common.util.bn;
import com.xunmeng.pinduoduo.social.common.util.y;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.b.ap;
import com.xunmeng.pinduoduo.timeline.b.ar;
import com.xunmeng.pinduoduo.timeline.b.aw;
import com.xunmeng.pinduoduo.timeline.b.r;
import com.xunmeng.pinduoduo.timeline.c.j;
import com.xunmeng.pinduoduo.timeline.entity.InviteFriendsResponse;
import com.xunmeng.pinduoduo.timeline.entity.MomentResp;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.guidance.PXQPageTipMediatorV2;
import com.xunmeng.pinduoduo.timeline.internal.BasePresenterImpl;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.manager.MallLotteryGifManager;
import com.xunmeng.pinduoduo.timeline.manager.auto_play.AutoPlayManager;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ai;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.ch;
import com.xunmeng.pinduoduo.timeline.service.ci;
import com.xunmeng.pinduoduo.timeline.service.de;
import com.xunmeng.pinduoduo.timeline.service.dk;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.ModuleService;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class BaseSocialFragment<M extends ModuleService, V extends com.aimi.android.common.mvp.a, P extends BasePresenterImpl<V, M>, A extends com.xunmeng.pinduoduo.timeline.c.j> extends BaseTimelineFragment implements BaseLoadingListAdapter.OnBindListener, com.xunmeng.pinduoduo.social.common.g.d, com.xunmeng.pinduoduo.social.common.k.e {
    public static com.android.efix.a cE;
    private Moment A;
    private Moment C;
    protected P cF;
    protected A cG;
    protected com.xunmeng.pinduoduo.timeline.template.a.a cH;
    protected JSONObject cK;
    protected FrameLayout cM;
    protected Moment cQ;
    protected Comment cR;
    protected int cU;
    private MallLotteryGifManager w;
    private AutoPlayManager x;
    private String y;
    protected boolean cI = y.C();
    public String cJ = StringUtil.get32UUID();
    protected PXQPageTipMediatorV2 cL = new PXQPageTipMediatorV2();
    protected RecyclerView.OnScrollListener cN = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment.1
        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            BaseSocialFragment.this.B(recyclerView, i);
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            BaseSocialFragment.this.I(recyclerView, i, i2);
        }
    };
    protected final List<CommentPostcard> cO = new ArrayList();
    protected final ch cP = ci.d();
    protected final int cS = dk.b();
    protected final Map<Moment, Pair<String, List<CommentPostcard>>> cT = new HashMap();
    protected final de cV = new AnonymousClass2();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 implements de {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f23402a;

        @Override // com.xunmeng.pinduoduo.timeline.service.de
        public void c(Moment moment, Comment comment, String str, String str2, List<ConversationInfo> list) {
            if (com.android.efix.d.c(new Object[]{moment, comment, str, str2, list}, this, f23402a, false, 16385).f1422a) {
                return;
            }
            PLog.logI("Timeline.BaseSocialFragment", "onEnQueue comment content is " + str, "0");
            BaseSocialFragment.this.M(moment, comment, str, str2, list);
        }

        @Override // com.xunmeng.pinduoduo.timeline.service.de
        public void d(Moment moment, String str, String str2, String str3) {
            if (com.android.efix.d.c(new Object[]{moment, str, str2, str3}, this, f23402a, false, 16386).f1422a) {
                return;
            }
            PLog.logI("Timeline.BaseSocialFragment", "onSuccess comment requestNanoTime is " + str2, "0");
            if (ap.k()) {
                if (r.d(moment, BaseSocialFragment.this.cQ)) {
                    BaseSocialFragment.this.db();
                }
            } else {
                BaseSocialFragment.this.db();
            }
            BaseSocialFragment.this.da();
            BaseSocialFragment.this.cP.a(str3);
            BaseSocialFragment.this.cX();
        }

        @Override // com.xunmeng.pinduoduo.timeline.service.de
        public void e(final String str) {
            if (com.android.efix.d.c(new Object[]{str}, this, f23402a, false, 16387).f1422a) {
                return;
            }
            BaseSocialFragment.this.cP.c(str, new ch.a(this, str) { // from class: com.xunmeng.pinduoduo.timeline.internal.n
                private final BaseSocialFragment.AnonymousClass2 b;
                private final String c;

                @Override // com.xunmeng.pinduoduo.timeline.service.ch.a
                public void a(Object obj) {
                    this.b.f(this.c, (WorkSpec) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = str;
                }
            });
        }

        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(String str, WorkSpec workSpec) {
            if (BaseSocialFragment.this.i()) {
                dk.f(workSpec, BaseSocialFragment.this.cP, str, "Timeline.BaseSocialFragment");
                BaseSocialFragment.this.cX();
            }
        }
    }

    private void D(LifecycleOwner lifecycleOwner) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, cE, false, 16411).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.star_friend.c.a().b(lifecycleOwner, new SocialObserver() { // from class: com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment.3
            public static com.android.efix.a efixTag;

            @Override // com.xunmeng.pinduoduo.social.common.event.observer.SocialObserver
            public void onDataSetChanged(com.xunmeng.pinduoduo.social.common.event.b bVar) {
                if (com.android.efix.d.c(new Object[]{bVar}, this, efixTag, false, 16384).f1422a) {
                    return;
                }
                PLog.logI("Timeline.BaseSocialFragment", "onDataSetChanged:current is " + com.xunmeng.pinduoduo.aop_defensor.l.h(BaseSocialFragment.this.pageContext, "page_sn") + ",action.type=" + bVar.d(), "0");
                if (bVar instanceof com.xunmeng.pinduoduo.social.common.star_friend.a.b) {
                    com.xunmeng.pinduoduo.social.common.star_friend.a.b bVar2 = (com.xunmeng.pinduoduo.social.common.star_friend.a.b) bVar;
                    int d = bVar2.d();
                    if (BaseSocialFragment.this.cG != null && BaseSocialFragment.this.i()) {
                        List<StarFriendEntity> list = bVar2.h;
                        if (d == 1) {
                            BaseSocialFragment.this.cG.ae("add", list);
                        } else if (d == 2) {
                            BaseSocialFragment.this.cG.ae("REMOVE", list);
                        } else if (d == 3) {
                            BaseSocialFragment.this.cG.ae("manager", list);
                        }
                        BaseSocialFragment.this.cG.a();
                        BaseSocialFragment.this.ai(bVar2);
                    }
                }
            }
        });
    }

    private void E(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, cE, false, 16416).f1422a || jSONObject == null) {
            return;
        }
        PLog.logI("Timeline.BaseSocialFragment", "forceRefreshSingleTrends: payload = " + jSONObject, "0");
        final String optString = jSONObject.optString("broadcast_sn");
        final String optString2 = jSONObject.optString("scid");
        long optLong = jSONObject.optLong("delay_time");
        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075dZ\u0005\u0007%s", "0", Long.valueOf(optLong));
            if (optLong > 0) {
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "BaseSocialFragment#forceRefreshSingleTrends", new Runnable(this, optString, optString2) { // from class: com.xunmeng.pinduoduo.timeline.internal.m

                    /* renamed from: a  reason: collision with root package name */
                    private final BaseSocialFragment f23410a;
                    private final String b;
                    private final String c;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f23410a.di(this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f23410a = this;
                        this.b = optString;
                        this.c = optString2;
                    }
                }, optLong);
                return;
            } else {
                com.xunmeng.pinduoduo.timeline.helper.n.a(optString, optString2);
                return;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075dY", "0");
    }

    private void F(JSONObject jSONObject) {
        boolean z = false;
        if (!com.android.efix.d.c(new Object[]{jSONObject}, this, cE, false, 16417).f1422a && jSONObject != null && this.cG != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075e0\u0005\u0007%s", "0", jSONObject);
            int optInt = jSONObject.optInt("text_chain_type", -1);
            if (optInt < 0) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075e1", "0");
                return;
            }
            List<com.xunmeng.pinduoduo.social.new_moments.b.a> ai = this.cG.ai();
            if (ai != null && !ai.isEmpty()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(ai);
                while (V.hasNext()) {
                    com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
                    if (aVar instanceof ai) {
                        Moment moment = (Moment) com.xunmeng.pinduoduo.arch.foundation.b.f.c((ai) aVar).h(c.f23404a).j(null);
                        int b = p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c((UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(d.f23405a).j(null)).h(e.f23406a).j(-1));
                        if (moment != null && aVar != null && b == optInt) {
                            moment.setDynamicLinkText(null);
                            aVar.b();
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.cG.a();
                }
            }
        }
    }

    public void B(RecyclerView recyclerView, int i) {
        if (!com.android.efix.d.c(new Object[]{recyclerView, new Integer(i)}, this, cE, false, 16396).f1422a && i == 1) {
            j();
        }
    }

    public void G(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, cE, false, 16399).f1422a) {
            return;
        }
        H(message0.payload.optString("scid"), message0.payload.optString("remark_name"));
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public void H_() {
        if (com.android.efix.d.c(new Object[0], this, cE, false, 16391).f1422a) {
            return;
        }
        A am = am();
        this.cG = am;
        this.cL.setAdapter(am);
    }

    public void M(Moment moment, Comment comment, String str, String str2, List<ConversationInfo> list) {
        String str3;
        boolean z;
        if (com.android.efix.d.c(new Object[]{moment, comment, str, str2, list}, this, cE, false, 16405).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075dr\u0005\u0007%s\u0005\u0007%s", "0", moment, str);
        Comment comment2 = new Comment();
        User user = new User();
        user.setDisplayName(com.xunmeng.pinduoduo.timeline.extension.b.a.b());
        user.setScid(com.xunmeng.pinduoduo.timeline.extension.b.b.b());
        user.setSelf(true);
        user.setAvatar(com.aimi.android.common.auth.b.p());
        comment2.setFromUser(user);
        comment2.setCommentTime(p.c(TimeStamp.getRealLocalTime()) / 1000);
        comment2.setConversation(str);
        comment2.setNanoTime(str2);
        comment2.setLocal(true);
        if (comment != null) {
            str3 = comment.getNanoTime();
            if (!comment.isAtFriends()) {
                comment2.setToUser(comment.getFromUser());
            }
            z = true;
        } else {
            str3 = null;
            z = false;
        }
        comment2.setConversationInfo(list);
        if (!moment.getComments().contains(comment2)) {
            moment.getComments().add(comment2);
        } else {
            com.xunmeng.pinduoduo.social.common.q.b.a.a(MarmotErrorEvent.MOMENTS_COMMENT_DUPLICATE_ADD).n("nano_time", comment2.getNanoTime()).n("conversation", str).o();
        }
        this.cO.clear();
        j();
        String broadcastSn = moment.getBroadcastSn();
        if (!TextUtils.isEmpty(broadcastSn)) {
            aw.a(broadcastSn, str, list, str2, str3, null, z);
        }
    }

    public void N() {
        if (com.android.efix.d.c(new Object[0], this, cE, false, 16402).f1422a) {
            return;
        }
        EventTrackSafetyUtils.with(getContext()).pageElSn(3664724).click().track();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.cO) >= this.cS) {
            ToastUtil.showCustomToast(ImString.format(R.string.app_timeline_comment_goods_mall_selected_limit_v2, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.cO))));
            return;
        }
        if (i() && dk.d(getActivity())) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).h(h.f23407a).f(i.b);
        }
        ar.a(this, this.cO);
    }

    public abstract RecyclerView al();

    public abstract A am();

    public abstract P an();

    public void cX() {
        if (com.android.efix.d.c(new Object[0], this, cE, false, 16401).f1422a) {
            return;
        }
        this.y = StringUtil.get32UUID();
    }

    public void cZ(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, cE, false, 16403).f1422a) {
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        if (isEmpty && this.cO.isEmpty()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075dp", "0");
            return;
        }
        if (isEmpty) {
            str = ImString.get(R.string.app_timeline_comment_default_conversation);
        }
        PLog.logI("Timeline.BaseSocialFragment", "post comment start.content is " + str, "0");
        R(str);
        com.xunmeng.pinduoduo.social.common.util.h.c(getActivity(), this.cQ).pageElSn(96130).click().track();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public MvpBasePresenter createPresenter() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cE, false, 16390);
        if (c.f1422a) {
            return (MvpBasePresenter) c.b;
        }
        P an = an();
        this.cF = an;
        an.attachView(this);
        getLifecycle().a(this.cF);
        return this.cF;
    }

    public void db() {
        if (!com.android.efix.d.c(new Object[0], this, cE, false, 16404).f1422a && this.cQ != null && AbTest.instance().isFlowControl("ab_timeline_enable_comment_reset_5690", false)) {
            this.cQ = null;
            this.cR = null;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075dq", "0");
        }
    }

    public void dc() {
        if (com.android.efix.d.c(new Object[0], this, cE, false, 16406).f1422a) {
            return;
        }
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.internal.j
            private final BaseSocialFragment b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.dm();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("Timeline.BaseSocialFragment");
    }

    public void dd(TimelineInternalService timelineInternalService, String str, String str2) {
        if (com.android.efix.d.c(new Object[]{timelineInternalService, str, str2}, this, cE, false, 16407).f1422a || timelineInternalService == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("scid", str2);
            jSONObject.put("broadcast_sn", str);
            jSONObject.put("init_comment_num", com.xunmeng.pinduoduo.social.common.e.a.b.i());
            jSONObject.put("init_quote_num", com.xunmeng.pinduoduo.social.common.e.a.b.c());
            jSONObject.put("contact_permission", com.xunmeng.pinduoduo.social.common.util.b.c(getContext()));
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        PLog.logI("Timeline.BaseSocialFragment", "request moment detail: broadcast_sn = " + str + ", ownerScid = " + str2, "0");
        timelineInternalService.requestMomentsDetail(requestTag(), jSONObject.toString(), new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.internal.k

            /* renamed from: a  reason: collision with root package name */
            private final BaseSocialFragment f23408a;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                this.f23408a.dk((MomentResp) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23408a = this;
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str3) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str3);
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str3, String str4) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str3, str4);
            }
        });
    }

    public void de(JSONObject jSONObject, final int i) {
        Moment moment;
        if (com.android.efix.d.c(new Object[]{jSONObject, new Integer(i)}, this, cE, false, 16409).f1422a || jSONObject == null) {
            return;
        }
        String str = null;
        if (1 == i) {
            moment = this.A;
        } else if (2 == i) {
            moment = this.C;
        } else {
            moment = null;
        }
        if (moment != null) {
            str = moment.getBroadcastSn();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        List fromJson2List = JSONFormatUtils.fromJson2List(jSONObject.optString("selected_friends"), FriendInfo.class);
        JSONArray jSONArray = new JSONArray();
        if (!fromJson2List.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fromJson2List);
            while (V.hasNext()) {
                FriendInfo friendInfo = (FriendInfo) V.next();
                if (!TextUtils.isEmpty(friendInfo.getScid())) {
                    jSONArray.put(friendInfo.getScid());
                }
            }
        }
        if (jSONArray.length() == 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075dW", "0");
            return;
        }
        EventTrackSafetyUtils.with(getContext()).pageElSn(2856926).append("select_scid_list", (Object) jSONArray).click().track();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (jSONArray.length() > 0) {
                jSONObject2.put("friend_scid_list", jSONArray);
            }
            jSONObject2.put("broadcast_sn", str);
            if (2 == i) {
                jSONObject2.put("at_source", 20);
                jSONObject2.put("at_choose_friend_type", 0);
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        ((TimelineInternalService) Router.build("app_route_timeline_internal_service").getGlobalService(TimelineInternalService.class)).sendInviteFriends(requestTag(), jSONObject2.toString(), i, new ModuleServiceCallback(this, i) { // from class: com.xunmeng.pinduoduo.timeline.internal.l

            /* renamed from: a  reason: collision with root package name */
            private final BaseSocialFragment f23409a;
            private final int b;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                this.f23409a.dj(this.b, (Pair) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23409a = this;
                this.b = i;
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i2, String str2) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i2, str2);
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i2, String str2, String str3) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i2, str2, str3);
            }
        });
    }

    public void df(String str) {
        A a2;
        if (!com.android.efix.d.c(new Object[]{str}, this, cE, false, 16412).f1422a && i() && (a2 = this.cG) != null) {
            a2.an(a2.ah(str));
        }
    }

    public void dg(Moment moment, Comment comment) {
        if (com.android.efix.d.c(new Object[]{moment, comment}, this, cE, false, 16413).f1422a) {
            return;
        }
        if (moment != null && comment != null) {
            if (!moment.getComments().contains(comment)) {
                moment.getComments().add(comment);
                dh(moment);
                return;
            }
            com.xunmeng.pinduoduo.social.common.q.b.a.a(MarmotErrorEvent.MOMENTS_COMMENT_DUPLICATE_ADD).n("nano_time", comment.getNanoTime()).n("conversation", comment.getConversation()).o();
            return;
        }
        PLog.logI("Timeline.BaseSocialFragment", "addLocalComment moment is null or comment is null ==" + comment, "0");
    }

    public void dh(Moment moment) {
        A a2;
        if (!com.android.efix.d.c(new Object[]{moment}, this, cE, false, 16414).f1422a && (a2 = this.cG) != null) {
            a2.d(moment);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public void f() {
        if (!com.android.efix.d.c(new Object[0], this, cE, false, 16392).f1422a && al() != null) {
            this.w = new MallLotteryGifManager(getLifecycle(), al());
            this.x = new AutoPlayManager(getLifecycle(), al());
        }
    }

    public void g(Moment moment, Comment comment, int i, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{moment, comment, new Integer(i), jSONObject}, this, cE, false, 16418).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.g.e.a(this, moment, comment, i, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cE, false, 16400);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return isAdded() && !com.xunmeng.pinduoduo.util.a.c(getContext());
    }

    public void k(Moment moment, String str, int i, int i2) {
        if (com.android.efix.d.c(new Object[]{moment, str, new Integer(i), new Integer(i2)}, this, cE, false, 16410).f1422a || moment == null) {
            return;
        }
        cX();
        r.c(this, moment, null, str, Collections.emptyList(), cW(), this.cP, i, i2, this.cV);
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.d
    public void l(Moment moment, int i) {
        if (!com.android.efix.d.c(new Object[]{moment, new Integer(i)}, this, cE, false, 16408).f1422a && i() && moment != null) {
            if (1 == i) {
                this.A = moment;
                com.xunmeng.pinduoduo.timeline.b.k.a(this, moment);
            } else if (2 == i) {
                this.C = moment;
                com.xunmeng.pinduoduo.timeline.b.k.b(this, moment);
            }
        }
    }

    public void m(Object obj) {
        if (com.android.efix.d.c(new Object[]{obj}, this, cE, false, 16419).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.g.e.b(this, obj);
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.d
    public int n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cE, false, 16420);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.social.common.g.e.c(this);
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.d
    public boolean o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cE, false, 16394);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return i();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, cE, false, 16388).f1422a) {
            return;
        }
        super.onAttach(context);
        D(this);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, cE, false, 16389).f1422a) {
            return;
        }
        super.onCreate(bundle);
        if (com.xunmeng.pinduoduo.social.common.comment.e.a()) {
            MessageCenter.getInstance().register(com.xunmeng.pinduoduo.social.common.comment.d.f21789a, com.xunmeng.pinduoduo.social.common.comment.d.b());
            com.xunmeng.pinduoduo.social.common.comment.e.f();
            if (com.xunmeng.pinduoduo.social.common.util.ci.ar() && getActivity() != null) {
                com.xunmeng.pinduoduo.social.common.l.b.a().c("moments_add_local_comment", getActivity(), new Observer(this) { // from class: com.xunmeng.pinduoduo.timeline.internal.a

                    /* renamed from: a  reason: collision with root package name */
                    private final BaseSocialFragment f23403a;

                    @Override // android.arch.lifecycle.Observer
                    public void onChanged(Object obj) {
                        this.f23403a.dq((JSONObject) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f23403a = this;
                    }
                });
            }
        } else {
            MessageCenter.getInstance().register(com.xunmeng.pinduoduo.timeline.work.c.c(), com.xunmeng.pinduoduo.timeline.work.c.c().b());
            com.xunmeng.pinduoduo.timeline.work.c.c().e();
        }
        b.C0342b.a(b.b).c("Timeline.BaseSocialFragment");
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, cE, false, 16397).f1422a) {
            return;
        }
        super.onDestroy();
        com.xunmeng.pinduoduo.social.common.m.c.a().j(bn.a(getContext()));
        dc();
        b.C0342b.a(g.b).c("Timeline.BaseSocialFragment");
        com.xunmeng.pinduoduo.timeline.at_friends.d.a().d();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r1, com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants.MOMENTS_ADD_COMMENT) != false) goto L15;
     */
    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(com.xunmeng.pinduoduo.basekit.message.Message0 r7) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment.onReceive(com.xunmeng.pinduoduo.basekit.message.Message0):void");
    }

    public int p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cE, false, 16421);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.social.common.g.e.d(this);
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.d
    public RecyclerView q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cE, false, 16395);
        if (c.f1422a) {
            return (RecyclerView) c.b;
        }
        return al();
    }

    public int r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cE, false, 16422);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.social.common.g.e.e(this);
    }

    public int t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cE, false, 16423);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.social.common.g.e.f(this);
    }

    @Override // com.xunmeng.pinduoduo.social.common.k.e
    public RecyclerView v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cE, false, 16398);
        if (c.f1422a) {
            return (RecyclerView) c.b;
        }
        return al();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dl(MomentResp momentResp) {
        A a2;
        if (momentResp != null && momentResp.getTimeline() != null && momentResp.getError() == null && (a2 = this.cG) != null) {
            a2.K(momentResp.getTimeline());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dm() {
        this.cL.hideAllPopup();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dq(JSONObject jSONObject) {
        A a2 = this.cG;
        if (a2 != null && jSONObject != null) {
            a2.F(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void di(String str, String str2) {
        if (i()) {
            com.xunmeng.pinduoduo.timeline.helper.n.a(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dj(int i, Pair pair) {
        InviteFriendsResponse inviteFriendsResponse;
        if (i()) {
            if (pair != null && (inviteFriendsResponse = (InviteFriendsResponse) pair.first) != null && inviteFriendsResponse.isExecuted()) {
                String str = ImString.get(R.string.app_timeline_faq_invite_friends_succeed);
                if (!TextUtils.isEmpty(inviteFriendsResponse.getToast())) {
                    str = inviteFriendsResponse.getToast();
                }
                ToastUtil.showCustomToast(str);
                if (this.cG != null) {
                    if (1 == i) {
                        Moment moment = this.A;
                        if (moment != null) {
                            moment.setAtInfo(inviteFriendsResponse.getAtInfo());
                            this.cG.J(this.A);
                        }
                        aw.x(this.cJ);
                    } else if (2 == i) {
                        com.xunmeng.pinduoduo.timeline.b.k.c(this.C);
                    }
                }
            } else {
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_faq_invite_friends_failed));
            }
            if (1 == i) {
                this.A = null;
            } else if (2 == i) {
                this.C = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void dk(final MomentResp momentResp) {
        if (!i()) {
            return;
        }
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, momentResp) { // from class: com.xunmeng.pinduoduo.timeline.internal.f
            private final BaseSocialFragment b;
            private final MomentResp c;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.dl(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = momentResp;
            }
        }).c("Timeline.BaseSocialFragment");
    }

    public void H(String str, String str2) {
    }

    public void onBind(RecyclerView.Adapter adapter, int i) {
    }

    public void R(String str) {
    }

    public void T(CommentPostcard commentPostcard) {
    }

    public void ai(com.xunmeng.pinduoduo.social.common.star_friend.a.b bVar) {
    }

    public void aq(Moment moment) {
    }

    public void cY(com.xunmeng.pinduoduo.timeline.template.a.a aVar) {
        this.cH = aVar;
    }

    public void S() {
    }

    public String cW() {
        return this.y;
    }

    public void da() {
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.d
    public PXQPageTipMediatorV2 s() {
        return this.cL;
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.d
    public boolean u() {
        return this.cI;
    }

    public void z() {
    }

    public void I(RecyclerView recyclerView, int i, int i2) {
    }
}
