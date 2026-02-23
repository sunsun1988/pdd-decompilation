package com.xunmeng.pinduoduo.timeline.moment_detail;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.SimpleItemAnimator;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.reflect.TypeToken;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.rich.BottomBoardContainer;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalElementDef;
import com.xunmeng.pinduoduo.social.common.internal.RegisterEvent;
import com.xunmeng.pinduoduo.social.common.util.ak;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.common.view.BottomPanelContainer;
import com.xunmeng.pinduoduo.social.common.view.ScrollGridLayoutManager;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.PanelStrategy;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.KeyboardMonitor;
import com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.b.ap;
import com.xunmeng.pinduoduo.timeline.b.ar;
import com.xunmeng.pinduoduo.timeline.entity.BottomFriendGoodsRecModel;
import com.xunmeng.pinduoduo.timeline.entity.BottomRecModel;
import com.xunmeng.pinduoduo.timeline.entity.CommentResp;
import com.xunmeng.pinduoduo.timeline.entity.MomentResp;
import com.xunmeng.pinduoduo.timeline.entity.MomentTemplateInfo;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.ClickGuideTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.MomentsRedEnvelopeTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.MomentsUgcLikeEnterTLTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.StarFriendAttachAvatarTipManager;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.presenter.MomentsDetailPresenter;
import com.xunmeng.pinduoduo.timeline.presenter.bd;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.timeline.service.dd;
import com.xunmeng.pinduoduo.timeline.service.de;
import com.xunmeng.pinduoduo.timeline.service.dk;
import com.xunmeng.pinduoduo.ui.widget.ScrollingWrapperVerticalView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@RegisterEvent({BotMessageConstants.MOMENTS_ADD_COMMENT, BotMessageConstants.MOMENTS_DELETE_COMMENT, BotMessageConstants.MOMENTS_ADD_LIKE, BotMessageConstants.MOMENTS_DELETE_LIKE, "moments_badge_update_like_and_comment", "moments_comment_selected_postcard_delete_changed", "PDDUpdateTimelineSingleGroupOrderStatusNotification", "im_update_user_remark_name", "MSG_MY_OWN_AVATAR_CHANGED", "moments_update_work_spec_and_timeline", "PDDTimelineRedPacketOpenedFromH5", "PDDTimelineRedPacketOpenedFromNative", "app_rich_update_component_com.xunmeng.pinduoduo.emoji", "PDDMomentsCommentUpdateFromH5", "moments_normal_invite_friends_resp", "moments_update_trend_by_normal_invite_friends", "PDDTimelineRedPacketOpenedUniqueFromNative", "PDDMomentsSettingsChanged", "moments_template_invite_friends_resp", "moments_update_trend_by_force_refresh", "PDDMomentsForceScrollAndRefreshOnShareSucc", BotMessageConstants.LOGIN_USER_INFO, "MOMENTS_REFRESH_AT_INFO", "MOMENTS_BATCH_ADD_LIKE", "moments_add_local_comment", "PDDMomentsForceRefreshFromH5", "PDDMomentsRemoveFooterFromLego", "PDDRpAssistantPopupOpened"})
/* loaded from: classes6.dex */
public class MomentsDetailFragmentV2 extends BaseSocialFragment<TimelineInternalServiceImpl, bd, MomentsDetailPresenter, com.xunmeng.pinduoduo.timeline.moment_detail.a.a> implements BaseLoadingListAdapter.OnLoadMoreListener, PddTitleBar.OnTitleBarListener, BottomPanelContainer.a, bd {
    private static final int bw = ScreenUtil.dip2px(48.0f);
    private static final int bx = ScreenUtil.dip2px(44.0f);
    public static com.android.efix.a w;
    private FrameLayout aY;
    private ProductListView aZ;
    private ViewStub bA;
    private boolean bB;
    private KeyboardMonitor bC;
    private View bD;
    private ScrollingWrapperVerticalView ba;
    private String bb;
    private long bc;
    private String bd;
    private String be;
    private String bf;
    private boolean bg;
    private ScrollGridLayoutManager bh;
    private StaggeredGridLayoutManager bi;
    private TimelineInternalService bj;
    private int bk;
    private int bl;
    private List<ConversationInfo> bm;
    private ImpressionTracker bn;
    private LinearLayout bo;
    private boolean bp;
    private BottomRecModel bq;
    private int br;
    private String bs;
    private LinearLayout by;
    private PddTitleBar bz;
    @EventTrackInfo(key = "page_sn", value = "10190")
    private String pageSn;
    @EventTrackInfo(key = "soc_from")
    private int sourceFrom;
    protected com.xunmeng.pinduoduo.social.common.view.switchpanel.k x;
    protected com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e y;
    private final Map<Moment, Pair<String, List<CommentPostcard>>> bt = new HashMap();
    private final TimelineInternalService bu = new TimelineInternalServiceImpl();
    private final int bv = com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.moments_detail_size_limit", "500"), 500);
    private int bE = 1;
    private final String bF = com.xunmeng.pinduoduo.social.common.m.b.a().b(true);
    private boolean bG = ap.aS();
    private boolean bH = false;
    private final de bI = new de() { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.MomentsDetailFragmentV2.1
        @Override // com.xunmeng.pinduoduo.timeline.service.de
        public void c(Moment moment, Comment comment, String str, String str2, List<ConversationInfo> list) {
            PLog.logI("Timeline.MomentsDetailFragmentV2", "onEnQueue comment content is " + str, "0");
            MomentsDetailFragmentV2.this.cV.c(moment, comment, str, str2, list);
        }

        @Override // com.xunmeng.pinduoduo.timeline.service.de
        public void d(Moment moment, String str, String str2, String str3) {
            PLog.logI("Timeline.MomentsDetailFragmentV2", "onSuccess comment requestNanoTime is " + str2, "0");
            MomentsDetailFragmentV2.this.da();
            if (str3 != null) {
                MomentsDetailFragmentV2.this.cP.a(str3);
            }
            MomentsDetailFragmentV2.this.cX();
        }

        @Override // com.xunmeng.pinduoduo.timeline.service.de
        public void e(String str) {
            MomentsDetailFragmentV2.this.cV.e(str);
        }
    };
    private final Runnable bJ = new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.a

        /* renamed from: a  reason: collision with root package name */
        private final MomentsDetailFragmentV2 f23633a;

        @Override // java.lang.Runnable
        public void run() {
            this.f23633a.ax();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f23633a = this;
        }
    };

    private void bK(RecyclerView.LayoutManager layoutManager) {
        BottomRecModel bottomRecModel;
        int i;
        int i2;
        if (!com.android.efix.d.c(new Object[]{layoutManager}, this, w, false, 16431).f1422a && (bottomRecModel = this.bq) != null && bottomRecModel.getBottomRecommendType() == 5) {
            if (layoutManager instanceof LinearLayoutManager) {
                i = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                i = com.xunmeng.pinduoduo.aop_defensor.l.b(((StaggeredGridLayoutManager) layoutManager).t(null), 0);
            } else {
                i = 0;
            }
            if (this.cG != 0) {
                i2 = ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).aw() + 1;
            } else {
                i2 = Integer.MAX_VALUE;
            }
            LinearLayout linearLayout = this.by;
            if (linearLayout != null) {
                if (i >= i2) {
                    linearLayout.setVisibility(0);
                } else {
                    linearLayout.setVisibility(8);
                }
            }
        }
    }

    private int bL() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 16437);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int[] iArr = new int[2];
        this.bz.getLocationOnScreen(iArr);
        View view = this.bD;
        if (view != null) {
            return view.getTop() - (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) + this.bz.getHeight());
        }
        return 0;
    }

    private void bM(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, w, false, 16438).f1422a) {
            return;
        }
        ScrollGridLayoutManager scrollGridLayoutManager = new ScrollGridLayoutManager(getContext(), 2);
        this.bh = scrollGridLayoutManager;
        scrollGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.MomentsDetailFragmentV2.4
            public static com.android.efix.a b;

            @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                int i2 = 0;
                com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 16457);
                if (c.f1422a) {
                    return ((Integer) c.b).intValue();
                }
                if (MomentsDetailFragmentV2.this.cG != null) {
                    i2 = ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) MomentsDetailFragmentV2.this.cG).getItemViewType(i);
                }
                if (i2 == 31) {
                    return 1;
                }
                return MomentsDetailFragmentV2.this.bh.getSpanCount();
            }
        });
        ProductListView productListView = (ProductListView) view.findViewById(R.id.pdd_res_0x7f09122c);
        this.aZ = productListView;
        productListView.setLayoutManager(this.bh);
        this.cM = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09077e);
        this.aZ.setTag(R.id.pdd_res_0x7f0902b8, this.cM);
        if (this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).setOnLoadMoreListener(this);
        }
        this.aZ.setAdapter(this.cG);
        this.aZ.setHasFixedSize(true);
        this.aZ.setLoadWhenScrollSlow(false);
        this.aZ.setItemAnimator(null);
        this.aZ.addOnScrollListener(this.cN);
        this.aZ.addItemDecoration(new com.xunmeng.pinduoduo.timeline.f.b());
        this.aZ.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.m

            /* renamed from: a  reason: collision with root package name */
            private final MomentsDetailFragmentV2 f23673a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f23673a.av(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23673a = this;
            }
        });
        RecyclerViewTrackableManager recyclerViewTrackableManager = new RecyclerViewTrackableManager(this.aZ, this.cG, (ITrack) this.cG);
        recyclerViewTrackableManager.setTrackEndEnabled(true);
        this.bn = new ImpressionTracker(recyclerViewTrackableManager);
    }

    private void bN() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16439).f1422a) {
            return;
        }
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.x
            private final MomentsDetailFragmentV2 b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.at();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("Timeline.MomentsDetailFragmentV2");
    }

    private long bO() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 16440);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        String configuration = Configuration.getInstance().getConfiguration("timeline.deleted_detail_jump_timeline_time", "500");
        PLog.logD(com.pushsdk.a.d, "\u0005\u00075gI\u0005\u0007%s", "0", configuration);
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(configuration, 500L);
    }

    private void bP(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 16444).f1422a) {
            return;
        }
        if (z && this.bg) {
            Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.ae

                /* renamed from: a  reason: collision with root package name */
                private final MomentsDetailFragmentV2 f23641a;

                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    return this.f23641a.ao();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23641a = this;
                }
            });
        }
        showLoading(com.pushsdk.a.d, new String[0]);
        bQ();
    }

    private void bQ() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16445).f1422a) {
            return;
        }
        ((MomentsDetailPresenter) this.cF).requestMomentsDetail(getContext(), this.bb, this.bc, this.bd, this.bp);
    }

    private void bR() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16446).f1422a) {
            return;
        }
        Context context = getContext();
        if (context == null) {
            bP(true);
            return;
        }
        TimelineInternalService timelineInternalService = this.bj;
        if (timelineInternalService != null) {
            timelineInternalService.getTimelinePublish(context, true, false, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.af

                /* renamed from: a  reason: collision with root package name */
                private final MomentsDetailFragmentV2 f23642a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f23642a.ak((Pair) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23642a = this;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
                }
            });
        }
    }

    private void bS(int i) {
        String str;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, w, false, 16447).f1422a) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            str = ((BaseActivity) activity).getReturnUrl();
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            ar.r(getContext(), i, 2, null);
        }
        finish();
    }

    private void bT(Moment moment, Comment comment, int i) {
        if (com.android.efix.d.c(new Object[]{moment, comment, new Integer(i)}, this, w, false, 16453).f1422a) {
            return;
        }
        bU();
        J(moment, comment, i);
    }

    private void bU() {
        ViewStub viewStub;
        if (!com.android.efix.d.c(new Object[0], this, w, false, 16458).f1422a && !this.bB && (viewStub = this.bA) != null) {
            bV(viewStub.inflate());
            this.bB = true;
        }
    }

    private void bV(final View view) {
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{view}, this, w, false, 16460).f1422a) {
            return;
        }
        this.bD = view;
        ((RelativeLayout.LayoutParams) this.aY.getLayoutParams()).addRule(2, view.getId());
        this.y = (com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e) view.findViewById(R.id.pdd_res_0x7f09095a);
        com.xunmeng.pinduoduo.social.common.view.switchpanel.a.a aVar = new com.xunmeng.pinduoduo.social.common.view.switchpanel.a.a((BottomBoardContainer) view.findViewById(R.id.pdd_res_0x7f090352));
        if (this.y == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075io", "0");
            return;
        }
        Pair<String, List<CommentPostcard>> a2 = com.xunmeng.pinduoduo.timeline.b.r.a(this.bm);
        String str = (String) a2.first;
        if (this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).aB(this.bl, str);
        }
        if (!((List) a2.second).isEmpty()) {
            this.cO.addAll((Collection) a2.second);
        }
        if (this.y.getEtInput() != null) {
            this.y.getEtInput().setText(str);
        }
        BottomRecModel bottomRecModel = this.bq;
        this.x = com.xunmeng.pinduoduo.social.common.view.switchpanel.r.a(getContext()).l((bottomRecModel == null || !bottomRecModel.hasAddFriends()) ? false : false).s(this.y).n(this.bC).w(ImString.get(R.string.app_timeline_detail_comment_hint)).t(aVar).q(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.d
            private final MomentsDetailFragmentV2 b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.ah(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        }).o(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.e
            private final MomentsDetailFragmentV2 b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.ag(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        }).m(new com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.b(this, view) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.f
            private final MomentsDetailFragmentV2 b;
            private final View c;

            @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.b
            public void a() {
                this.b.af(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = view;
            }
        }).u(PanelStrategy.EMOTION_HOLD);
    }

    private void bW(final Moment moment) {
        Comment comment;
        if (com.android.efix.d.c(new Object[]{moment}, this, w, false, 16469).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        User user = moment.getUser();
        final List<Comment> comments = moment.getComments();
        try {
            jSONObject.put("broadcast_sn", com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(t.f23680a).j(com.pushsdk.a.d));
            if (!TextUtils.isEmpty(moment.getCommentCursor())) {
                jSONObject.put("last_cursor", moment.getCommentCursor());
            }
            if (user != null) {
                jSONObject.put("scid", user.getScid());
            }
            jSONObject.put("timestamp", moment.getTimestamp());
            if (comments.size() > 0 && (comment = comments.get(comments.size() - 1)) != null) {
                User fromUser = comment.getFromUser();
                if (fromUser != null) {
                    jSONObject.put("last_from_scid", fromUser.getScid());
                }
                jSONObject.put("last_nano_time", comment.getNanoTime());
            }
            jSONObject.put("limit", com.xunmeng.pinduoduo.social.common.e.a.b.k());
            jSONObject.put("contact_permission", com.xunmeng.pinduoduo.social.common.util.b.c(getContext()));
            jSONObject.put("social_request_id", com.xunmeng.pinduoduo.social.common.util.ac.a());
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        Context context = getContext();
        if (context != null) {
            this.bu.requestMoreComment(context, jSONObject.toString(), new ModuleServiceCallback(this, comments, moment) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.u

                /* renamed from: a  reason: collision with root package name */
                private final MomentsDetailFragmentV2 f23681a;
                private final List b;
                private final Moment c;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f23681a.aa(this.b, this.c, (CommentResp) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23681a = this;
                    this.b = comments;
                    this.c = moment;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bX() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16479).f1422a || bZ()) {
            return;
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "Timeline.MomentsDetailFragmentV2#updateCommentUiBeforeRequest", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.w

            /* renamed from: a  reason: collision with root package name */
            private final MomentsDetailFragmentV2 f23683a;

            @Override // java.lang.Runnable
            public void run() {
                this.f23683a.Y();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23683a = this;
            }
        }, 300L);
    }

    private boolean bY() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 16480);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        BottomRecModel bottomRecModel = this.bq;
        return bottomRecModel != null && bottomRecModel.hasMoreGoodsRec();
    }

    private boolean bZ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 16481);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return BottomRecModel.hasMoreRec(this.bq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ca() {
        if (!com.android.efix.d.c(new Object[0], this, w, false, 16485).f1422a && this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).stopLoadingMore(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cb() {
        BottomRecModel bottomRecModel;
        if (com.android.efix.d.c(new Object[0], this, w, false, 16487).f1422a || this.by != null) {
            return;
        }
        Context context = getContext();
        if (this.aY != null && context != null && (bottomRecModel = this.bq) != null) {
            int bottomRecommendType = bottomRecModel.getBottomRecommendType();
            List<UniversalElementDef> content = this.bq.getBottomRecommendTitle().getContent();
            if (bottomRecommendType == 5 && com.xunmeng.pinduoduo.aop_defensor.l.u(content) > 0) {
                LinearLayout linearLayout = new LinearLayout(context);
                this.by = linearLayout;
                linearLayout.setOrientation(1);
                this.by.setBackgroundColor(context.getResources().getColor(R.color.pdd_res_0x7f060086));
                this.by.setVisibility(8);
                TextAreaTypeView textAreaTypeView = new TextAreaTypeView(context);
                UniversalDetailConDef universalDetailConDef = new UniversalDetailConDef();
                universalDetailConDef.setType("text_area");
                universalDetailConDef.setContent(content);
                textAreaTypeView.getTextViewRender().c(universalDetailConDef).i(17).j();
                this.by.addView(textAreaTypeView, new LinearLayout.LayoutParams(-1, bw));
                View view = new View(context);
                view.setBackgroundColor(context.getResources().getColor(R.color.pdd_res_0x7f060261));
                this.by.addView(view, new LinearLayout.LayoutParams(-1, 1));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.gravity = 48;
                layoutParams.topMargin = bx;
                this.aY.addView(this.by, layoutParams);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cc() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16492).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.y;
        if (eVar != null) {
            eVar.d();
        }
        EventTrackSafetyUtils.with(this).pageElSn(3664724).impr().track();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    /* renamed from: A */
    public MomentsDetailPresenter an() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 16434);
        if (c.f1422a) {
            return (MomentsDetailPresenter) c.b;
        }
        return new MomentsDetailPresenter();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void B(RecyclerView recyclerView, int i) {
        if (!com.android.efix.d.c(new Object[]{recyclerView, new Integer(i)}, this, w, false, 16427).f1422a && i == 1) {
            j();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    /* renamed from: C */
    public com.xunmeng.pinduoduo.timeline.moment_detail.a.a am() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 16435);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.timeline.moment_detail.a.a) c.b;
        }
        return new com.xunmeng.pinduoduo.timeline.moment_detail.a.a(this);
    }

    public boolean D(int i) {
        return i == 1 || i == 3;
    }

    public void F() {
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar;
        EditText etInput;
        if (com.android.efix.d.c(new Object[0], this, w, false, 16451).f1422a || (eVar = this.y) == null || (etInput = eVar.getEtInput()) == null || this.cQ == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.bt, this.cQ, new Pair(com.xunmeng.pinduoduo.aop_defensor.l.l(etInput.getText().toString()), new ArrayList(this.cO)));
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.BottomPanelContainer.a
    public void G_() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16463).f1422a) {
            return;
        }
        hideSoftInputFromWindow(getContext(), (View) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.y).h(l.f23672a).j(null));
        onBack(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void H(String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, w, false, 16429).f1422a && this.cG != 0 && i()) {
            dd.a(this.cG, ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).ai(), str, str2);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void I(RecyclerView recyclerView, int i, int i2) {
        if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, this, w, false, 16430).f1422a) {
            return;
        }
        super.I(recyclerView, i, i2);
        bK(recyclerView.getLayoutManager());
    }

    public void J(Moment moment, Comment comment, int i) {
        if (com.android.efix.d.c(new Object[]{moment, comment, new Integer(i)}, this, w, false, 16454).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar = this.x;
        if (kVar != null && kVar.r()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075hQ", "0");
            j();
            return;
        }
        this.cQ = moment;
        this.cR = comment;
        com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar2 = this.x;
        if (kVar2 != null) {
            kVar2.n(L(comment));
            this.x.p(moment.getStorageType());
            this.x.h();
        }
        K(moment, i);
        EventTrackSafetyUtils.with(this).pageElSn(3664724).impr().track();
    }

    public void K(Moment moment, int i) {
        String str;
        if (com.android.efix.d.c(new Object[]{moment, new Integer(i)}, this, w, false, 16455).f1422a) {
            return;
        }
        this.cO.clear();
        String str2 = com.pushsdk.a.d;
        if (moment == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075hS", "0");
            return;
        }
        Pair pair = (Pair) com.xunmeng.pinduoduo.aop_defensor.l.h(this.bt, moment);
        List<CommentPostcard> list = null;
        if (pair == null) {
            str = null;
        } else {
            str = (String) pair.first;
        }
        if (str != null) {
            str2 = str;
        }
        if (pair != null) {
            list = (List) pair.second;
        }
        PLog.logI("Timeline.MomentsDetailFragmentV2", "setInputText draftText is " + str2 + ", postcardList is " + list, "0");
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.y;
        if (eVar != null) {
            EditText etInput = eVar.getEtInput();
            if (etInput != null) {
                etInput.setTag(moment);
                etInput.setTag(R.id.pdd_res_0x7f0902b4, Integer.valueOf(i));
                etInput.setText(str2);
                etInput.setSelection(com.xunmeng.pinduoduo.aop_defensor.l.m(str2));
            }
            this.y.n(list);
            if (list != null) {
                this.cO.addAll(list);
            }
        }
    }

    public String L(Comment comment) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{comment}, this, w, false, 16456);
        if (c.f1422a) {
            return (String) c.b;
        }
        String str = ImString.get(R.string.app_timeline_detail_comment_hint);
        if (comment == null) {
            return str;
        }
        User fromUser = comment.getFromUser();
        if (fromUser != null && !com.xunmeng.pinduoduo.timeline.extension.b.b.a(fromUser.getScid())) {
            return ImString.format(R.string.app_timeline_comment_relay_text, fromUser.getDisplayName());
        }
        return str;
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void M(Moment moment, Comment comment, String str, String str2, List<ConversationInfo> list) {
        if (com.android.efix.d.c(new Object[]{moment, comment, str, str2, list}, this, w, false, 16475).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075j2", "0");
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.y;
        if (eVar != null && eVar.getEtInput() != null) {
            this.y.getEtInput().setText(com.pushsdk.a.d);
            this.cO.clear();
            this.y.n(this.cO);
        }
        super.M(moment, comment, str, str2, list);
        bX();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void N() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16441).f1422a) {
            return;
        }
        EventTrackSafetyUtils.with(getContext()).pageElSn(3664724).click().track();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.cO) >= this.bk) {
            ActivityToastUtil.showActivityToast(getActivity(), ImString.format(R.string.app_timeline_comment_goods_mall_selected_limit_v2, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.cO))));
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar = this.x;
        if (kVar != null && kVar.s()) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).h(ab.f23640a).f(ac.b);
        }
        ar.a(this, this.cO);
    }

    public void O() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16462).f1422a) {
            return;
        }
        if (this.y == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075iq", "0");
        } else if (i() && al() != null) {
            if (this.cK != null && this.cG != 0) {
                int optInt = this.cK.optInt("target_pos", -1);
                boolean optBoolean = this.cK.optBoolean("scroll_section_bottom", true);
                PLog.logI("Timeline.MomentsDetailFragmentV2", "scrollRecyclerToPosition adapter pos is " + optInt, "0");
                if (optBoolean) {
                    String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.cQ).h(g.f23667a).g(h.f23668a).h(i.f23669a).h(j.f23670a).j(com.pushsdk.a.d);
                    String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.cQ).h(k.f23671a).j(com.pushsdk.a.d);
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        optInt = ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).az(str2, str);
                    }
                }
                new com.xunmeng.pinduoduo.timeline.b.bd().d(this.aZ, optInt + 1, -bL());
            }
            if (this.cG != 0) {
                ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).a();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.bd
    public void Q(List<MomentTemplateInfo> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, w, false, 16468).f1422a && this.cG != 0 && i()) {
            ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).aC(list);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void R(String str) {
        EditText editText;
        if (com.android.efix.d.c(new Object[]{str}, this, w, false, 16474).f1422a) {
            return;
        }
        aq(this.cQ);
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.y;
        if (eVar != null) {
            editText = eVar.getEtInput();
        } else {
            editText = null;
        }
        String str2 = StringUtil.get32UUID();
        if (com.xunmeng.pinduoduo.social.common.comment.e.a()) {
            com.xunmeng.pinduoduo.social.common.comment.e.c(getContext(), com.xunmeng.pinduoduo.social.common.comment.aa.a(this.cQ, this.cR, str, this.cO, com.xunmeng.pinduoduo.timeline.b.r.e(editText), 0), new com.xunmeng.pinduoduo.social.common.comment.z() { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.MomentsDetailFragmentV2.5
                public static com.android.efix.a f;

                @Override // com.xunmeng.pinduoduo.social.common.comment.z, com.xunmeng.pinduoduo.social.common.comment.v
                /* renamed from: d */
                public void a(com.xunmeng.pinduoduo.social.common.comment.y yVar) {
                    if (com.android.efix.d.c(new Object[]{yVar}, this, f, false, 16461).f1422a) {
                        return;
                    }
                    super.a(yVar);
                    MomentsDetailFragmentV2.this.cO.clear();
                    if (MomentsDetailFragmentV2.this.y != null && MomentsDetailFragmentV2.this.y.getEtInput() != null) {
                        MomentsDetailFragmentV2.this.y.getEtInput().setText(com.pushsdk.a.d);
                        MomentsDetailFragmentV2.this.y.n(MomentsDetailFragmentV2.this.cO);
                    }
                    MomentsDetailFragmentV2.this.j();
                    if (!ci.ar()) {
                        MomentsDetailFragmentV2 momentsDetailFragmentV2 = MomentsDetailFragmentV2.this;
                        momentsDetailFragmentV2.dg(momentsDetailFragmentV2.cQ, yVar.f);
                    }
                    MomentsDetailFragmentV2.this.bX();
                }

                @Override // com.xunmeng.pinduoduo.social.common.comment.z, com.xunmeng.pinduoduo.social.common.comment.v
                /* renamed from: h */
                public void b(com.xunmeng.pinduoduo.social.common.comment.y yVar) {
                    if (com.android.efix.d.c(new Object[]{yVar}, this, f, false, 16464).f1422a) {
                        return;
                    }
                    MomentsDetailFragmentV2.this.da();
                }
            });
        } else {
            com.xunmeng.pinduoduo.timeline.b.r.b(this, this.cQ, this.cR, str, this.cO, str2, this.cP, com.xunmeng.pinduoduo.timeline.b.r.e(editText), this.bI);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void T(CommentPostcard commentPostcard) {
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar;
        if (!com.android.efix.d.c(new Object[]{commentPostcard}, this, w, false, 16449).f1422a && this.cO.remove(commentPostcard) && (eVar = this.y) != null) {
            eVar.n(this.cO);
        }
    }

    public void U() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16471).f1422a) {
            return;
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "Timeline.MomentsDetailFragmentV2#tryScrollToSpecPosition", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.v

            /* renamed from: a  reason: collision with root package name */
            private final MomentsDetailFragmentV2 f23682a;

            @Override // java.lang.Runnable
            public void run() {
                this.f23682a.Z();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23682a = this;
            }
        }, 300L);
    }

    public void V() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16478).f1422a) {
            return;
        }
        bX();
    }

    public void W(Set<String> set) {
        if (!com.android.efix.d.c(new Object[]{set}, this, w, false, 16490).f1422a && this.cF != 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kb", "0");
            ((MomentsDetailPresenter) this.cF).requestTemplateInfoList(getContext(), this.pageSn, set);
        }
    }

    public void X(final boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 16491).f1422a) {
            return;
        }
        if (!ap.W()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kL", "0");
            return;
        }
        PLog.logI("Timeline.MomentsDetailFragmentV2", "requestFriendRecommendGoods isFirstLoad = " + z + ", pageIndex = " + this.bE + ", scid = " + this.bb + ", listId = " + this.bF, "0");
        com.xunmeng.pinduoduo.timeline.i.a.a().b(this.bb, this.bE, this.bF, requestTag(), new CMTCallback<BottomFriendGoodsRecModel>() { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.MomentsDetailFragmentV2.7

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f23632a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, BottomFriendGoodsRecModel bottomFriendGoodsRecModel) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), bottomFriendGoodsRecModel}, this, f23632a, false, 16466).f1422a || !MomentsDetailFragmentV2.this.i()) {
                    return;
                }
                if (bottomFriendGoodsRecModel != null) {
                    PLog.logI("Timeline.MomentsDetailFragmentV2", "requestFriendRecommendGoods onResponseSuccess isFirstLoad = " + z + ", pageIndex = " + MomentsDetailFragmentV2.this.bE + ", size = " + com.xunmeng.pinduoduo.aop_defensor.l.u(bottomFriendGoodsRecModel.getRecommendGoodsList()), "0");
                    if (MomentsDetailFragmentV2.this.cG != null) {
                        if (z) {
                            ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) MomentsDetailFragmentV2.this.cG).as(bottomFriendGoodsRecModel.isShowAllGoodsStyle());
                            ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) MomentsDetailFragmentV2.this.cG).at(bottomFriendGoodsRecModel.getTitle());
                        } else {
                            ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) MomentsDetailFragmentV2.this.cG).stopLoadingMore(true);
                        }
                        ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) MomentsDetailFragmentV2.this.cG).setHasMorePage(bottomFriendGoodsRecModel.isHasMore());
                        ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) MomentsDetailFragmentV2.this.cG).au(bottomFriendGoodsRecModel.getRecommendGoodsList(), z);
                        if (z && com.xunmeng.pinduoduo.aop_defensor.l.u(bottomFriendGoodsRecModel.getRecommendGoodsList()) > 0) {
                            if (!bottomFriendGoodsRecModel.isShowAllGoodsStyle()) {
                                MomentsDetailFragmentV2.this.bi = new StaggeredGridLayoutManager(2, 1);
                                MomentsDetailFragmentV2.this.bi.n(0);
                                MomentsDetailFragmentV2.this.aZ.setLayoutManager(MomentsDetailFragmentV2.this.bi);
                                RecyclerView.e itemAnimator = MomentsDetailFragmentV2.this.aZ.getItemAnimator();
                                if (itemAnimator instanceof SimpleItemAnimator) {
                                    ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
                                    itemAnimator.setChangeDuration(0L);
                                }
                            }
                            MomentsDetailFragmentV2.this.j();
                            MomentsDetailFragmentV2.this.ba.setBackgroundColor(0);
                            MomentsDetailFragmentV2.this.cb();
                        }
                    }
                    MomentsDetailFragmentV2.aV(MomentsDetailFragmentV2.this);
                } else if (!z) {
                    MomentsDetailFragmentV2.this.ca();
                } else {
                    MomentsDetailFragmentV2.this.cc();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str}, this, f23632a, false, 16470).f1422a) {
                    return;
                }
                super.onErrorWithOriginResponse(i, httpError, str);
                if (MomentsDetailFragmentV2.this.i()) {
                    if (z) {
                        MomentsDetailFragmentV2.this.cc();
                    } else {
                        MomentsDetailFragmentV2.this.ca();
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (!com.android.efix.d.c(new Object[]{exc}, this, f23632a, false, 16467).f1422a && MomentsDetailFragmentV2.this.i()) {
                    if (z) {
                        MomentsDetailFragmentV2.this.cc();
                    } else {
                        MomentsDetailFragmentV2.this.ca();
                    }
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public void a() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16433).f1422a) {
            return;
        }
        this.cL.start(getLifecycle(), this.aZ, this.cM).addTipManager(new ClickGuideTipManager(new com.xunmeng.pinduoduo.timeline.guidance.b.d())).addTipManager(new MomentsRedEnvelopeTipManager(new com.xunmeng.pinduoduo.timeline.guidance.b.c())).addTipManager(new StarFriendAttachAvatarTipManager(new com.xunmeng.pinduoduo.timeline.guidance.b.g())).addTipManager(new com.xunmeng.pinduoduo.timeline.guidance.base.r() { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.MomentsDetailFragmentV2.3
            @Override // com.xunmeng.pinduoduo.timeline.guidance.base.r
            public AbstractTipManager<?> b() {
                return new MomentsUgcLikeEnterTLTipManager(new com.xunmeng.pinduoduo.timeline.guidance.b.a());
            }

            @Override // com.xunmeng.pinduoduo.timeline.guidance.base.r
            public boolean c() {
                return true;
            }
        }).end();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void aq(Moment moment) {
        if (!com.android.efix.d.c(new Object[]{moment}, this, w, false, 16428).f1422a && i() && moment != null && this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).aA(moment.getBroadcastSn());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void at() {
        PLog.logD(com.pushsdk.a.d, "\u0005\u00075mB\u0005\u0007%s", "0", Boolean.valueOf(this.bp));
        if (this.bp) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u00075mC", "0");
            ActivityToastUtil.showActivityToast(getActivity(), ImString.get(R.string.app_timeline_comment_moment_not_exist));
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.bJ).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.aa
                private final MomentsDetailFragmentV2 b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.au((Runnable) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public void d(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, w, false, 16436).f1422a) {
            return;
        }
        this.bj = new TimelineInternalServiceImpl();
        this.bk = dk.b();
        this.aY = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906bb);
        this.bz = (PddTitleBar) view.findViewById(R.id.pdd_res_0x7f09057a);
        bM(view);
        this.bz.setOnTitleBarListener(this);
        this.ba = (ScrollingWrapperVerticalView) view.findViewById(R.id.pdd_res_0x7f0914bd);
        this.bo = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e43);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f38);
        linearLayout.setVisibility(0);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.b

            /* renamed from: a  reason: collision with root package name */
            private final MomentsDetailFragmentV2 f23643a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23643a.aw(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23643a = this;
            }
        });
        this.bA = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e6f);
        this.bC = new KeyboardMonitor(getContext());
        cX();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void da() {
        if (!com.android.efix.d.c(new Object[0], this, w, false, 16476).f1422a && this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).aB(-1, null);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public void g(Moment moment, Comment comment, int i, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{moment, comment, new Integer(i), jSONObject}, this, w, false, 16452).f1422a) {
            return;
        }
        this.cK = jSONObject;
        bT(moment, comment, i);
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.d
    public void j() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16450).f1422a) {
            return;
        }
        if (this.x != null) {
            this.x.k(bZ(), true);
        }
        F();
        db();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public void k(Moment moment, String str, int i, int i2) {
        if (com.android.efix.d.c(new Object[]{moment, str, new Integer(i), new Integer(i2)}, this, w, false, 16482).f1422a || moment == null) {
            return;
        }
        if (com.xunmeng.pinduoduo.social.common.comment.e.a()) {
            com.xunmeng.pinduoduo.social.common.comment.e.c(getContext(), com.xunmeng.pinduoduo.social.common.comment.aa.a(moment, null, str, null, i, i2), new com.xunmeng.pinduoduo.social.common.comment.z() { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.MomentsDetailFragmentV2.6
                public static com.android.efix.a f;

                @Override // com.xunmeng.pinduoduo.social.common.comment.z, com.xunmeng.pinduoduo.social.common.comment.v
                /* renamed from: h */
                public void b(com.xunmeng.pinduoduo.social.common.comment.y yVar) {
                    if (com.android.efix.d.c(new Object[]{yVar}, this, f, false, 16459).f1422a) {
                        return;
                    }
                    MomentsDetailFragmentV2.this.da();
                }
            });
            return;
        }
        cX();
        com.xunmeng.pinduoduo.timeline.b.r.c(this, moment, null, str, Collections.emptyList(), cW(), this.cP, i, i2, this.bI);
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment, com.xunmeng.pinduoduo.social.common.apm.TimelineLifecycleFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, w, false, 16443).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075hk", "0");
        bR();
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, w, false, 16477).f1422a) {
            return;
        }
        if (i == 1083) {
            if (intent == null) {
                return;
            }
            String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "moments_comment_selected_postcard");
            if (!TextUtils.isEmpty(f)) {
                CommentPostcard commentPostcard = (CommentPostcard) JSONFormatUtils.fromJson(f, CommentPostcard.class);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075jA\u0005\u0007%s", "0", commentPostcard);
                if (!this.cO.contains(commentPostcard)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.C(this.cO, 0, commentPostcard);
                }
                com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.y;
                if (eVar != null) {
                    eVar.n(this.cO);
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075jC\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.cO)));
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075k9\u0005\u0007%s", "0", f);
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
    public void onBack(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, w, false, 16448).f1422a && isAdded()) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).f(ag.b);
            TimelineInternalService timelineInternalService = this.bj;
            if (timelineInternalService != null) {
                timelineInternalService.markTimelineInteractionRead(requestTag(), this.bd, this.bb, this.bc, null, c.f23647a);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 16473).f1422a) {
            return;
        }
        super.onBecomeVisible(z);
        if (z) {
            this.bn.startTracking();
        } else {
            this.bn.stopTracking();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        ForwardProps forwardProps;
        boolean z;
        if (com.android.efix.d.c(new Object[]{bundle}, this, w, false, 16432).f1422a) {
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null && forwardProps.getProps() != null) {
            try {
                JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                this.bb = jSONObject.optString("tl_scid");
                this.bc = jSONObject.optLong("tl_timestamp");
                this.bd = jSONObject.optString("broadcast_sn");
                this.be = jSONObject.optString("nano_time");
                this.bf = jSONObject.optString("comment_sn");
                this.bl = jSONObject.optInt(Consts.ERRPR_CODE);
                this.bg = jSONObject.optBoolean("arouse_keyboard", false);
                this.bm = (List) JSONFormatUtils.getGson().fromJson(jSONObject.optString("conversation_info"), new TypeToken<List<ConversationInfo>>() { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.MomentsDetailFragmentV2.2
                }.getType());
                String optString = jSONObject.optString("msgid");
                int optInt = jSONObject.optInt("_p_landing");
                if (!TextUtils.isEmpty(optString) && optInt == 1) {
                    z = true;
                } else {
                    z = false;
                }
                this.bp = z;
                this.sourceFrom = jSONObject.optInt("soc_from");
                PLog.logI("Timeline.MomentsDetailFragmentV2", "tl_scid = %s, tl_timestamp = %s, nano_time = %s error_code = %s, conversation_info = %s, fromPush is %s", "0", this.bb, Long.valueOf(this.bc), this.be, Integer.valueOf(this.bl), this.bm, Boolean.valueOf(this.bp));
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.BaseTimelineFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16493).f1422a) {
            return;
        }
        super.onDestroy();
        if (this.bG && this.bH) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kN", "0");
            MessageCenter.getInstance().send(new Message0("MSG_REFRESH_TL_RP_ASSISTANT_MODULE"));
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        BottomRecModel bottomRecModel;
        if (!com.android.efix.d.c(new Object[0], this, w, false, 16484).f1422a && i() && (bottomRecModel = this.bq) != null && bottomRecModel.getBottomRecommendType() == 5) {
            X(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16442).f1422a) {
            return;
        }
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null && activity.isFinishing()) {
            if (this.cG != 0) {
                ak.a(getContext(), ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).c());
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075hg", "0");
        }
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.ad
            private final MomentsDetailFragmentV2 b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.ap();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("Timeline.MomentsDetailFragmentV2");
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        TimelineInternalService timelineInternalService;
        if (com.android.efix.d.c(new Object[]{message0}, this, w, false, 16426).f1422a) {
            return;
        }
        super.onReceive(message0);
        String str = message0.name;
        char c = 65535;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -1938298211:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_badge_update_like_and_comment")) {
                    c = 0;
                    break;
                }
                break;
            case -1690542062:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineRedPacketOpenedFromNative")) {
                    c = 4;
                    break;
                }
                break;
            case -1408412852:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_USER_INFO)) {
                    c = 2;
                    break;
                }
                break;
            case -1222267389:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineRedPacketOpenedUniqueFromNative")) {
                    c = 5;
                    break;
                }
                break;
            case 4991131:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_update_trend_by_normal_invite_friends")) {
                    c = 6;
                    break;
                }
                break;
            case 1008365253:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDRpAssistantPopupOpened")) {
                    c = '\b';
                    break;
                }
                break;
            case 1314869832:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineRedPacketOpenedFromH5")) {
                    c = 3;
                    break;
                }
                break;
            case 1403006185:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDMomentsForceScrollAndRefreshOnShareSucc")) {
                    c = 7;
                    break;
                }
                break;
            case 1764264299:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_update_trend_by_force_refresh")) {
                    c = 1;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
                if (i()) {
                    MomentResp momentResp = (MomentResp) message0.payload.opt("timeline");
                    if (this.cG != 0 && momentResp != null && dk.a(this, ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).ai(), momentResp.getList())) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075gG", "0");
                        return;
                    }
                    return;
                }
                return;
            case 2:
                if (this.cG != 0) {
                    dd.a(this.cG, ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).ai(), com.xunmeng.pinduoduo.timeline.extension.b.b.b(), com.xunmeng.pinduoduo.timeline.extension.b.a.b());
                    return;
                }
                return;
            case 3:
            case 4:
                if (this.cG != 0) {
                    ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).H(message0.payload);
                    return;
                }
                return;
            case 5:
                if (message0.payload != null) {
                    String optString = message0.payload.optString("broadcast_sn");
                    String optString2 = message0.payload.optString("owner_scid");
                    if (!TextUtils.isEmpty(optString) && (timelineInternalService = this.bj) != null) {
                        dd(timelineInternalService, optString, optString2);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                if (TextUtils.equals(message0.payload.optString("signature"), this.cJ)) {
                    return;
                }
                bP(false);
                return;
            case 7:
                if (i()) {
                    bP(false);
                    return;
                }
                return;
            case '\b':
                if (i()) {
                    String optString3 = message0.payload.optString("red_packet_from");
                    PLog.logI("Timeline.MomentsDetailFragmentV2", "MSG_RP_ASSISTANT_POPUP_OPENED redPacketFrom = " + optString3, "0");
                    if (TextUtils.equals("detail", optString3)) {
                        this.bH = true;
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16472).f1422a) {
            return;
        }
        this.be = com.pushsdk.a.d;
        bQ();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, w, false, 16494).f1422a) {
            return;
        }
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    static /* synthetic */ int aV(MomentsDetailFragmentV2 momentsDetailFragmentV2) {
        int i = momentsDetailFragmentV2.bE;
        momentsDetailFragmentV2.bE = i + 1;
        return i;
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.bd
    public void P(MomentResp momentResp) {
        boolean z;
        boolean z2;
        if (com.android.efix.d.c(new Object[]{momentResp}, this, w, false, 16465).f1422a || !isAdded()) {
            return;
        }
        hideLoading();
        Moment timeline = momentResp.getTimeline();
        HttpError error = momentResp.getError();
        this.bq = momentResp.getBottomRecModel();
        int i = -1;
        if (timeline != null) {
            dismissErrorStateView();
            this.br = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.bq).h(n.f23674a).j(0));
            this.bs = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.bq).h(o.f23675a).j(com.pushsdk.a.d);
            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.bq).h(p.f23676a).j(false));
            if (this.cG != 0) {
                com.xunmeng.pinduoduo.timeline.moment_detail.a.a aVar = (com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG;
                if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.bq).h(q.f23677a).j(false)) && g) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                aVar.setHasMorePage(z2);
                ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).av(timeline, this.bq, momentResp.getMidModule(), momentResp.getBroadcastSeparateInfo());
            }
            this.cQ = timeline;
            if (!timeline.isIs_comment_load() && com.xunmeng.pinduoduo.aop_defensor.l.u(timeline.getComments()) >= com.xunmeng.pinduoduo.social.common.e.a.b.f()) {
                bW(timeline);
            }
            ScrollingWrapperVerticalView scrollingWrapperVerticalView = this.ba;
            if (bY()) {
                i = 0;
            }
            scrollingWrapperVerticalView.setBackgroundColor(i);
            boolean bZ = bZ();
            if (!bZ) {
                bU();
            }
            if (com.xunmeng.pinduoduo.social.common.util.ap.b(timeline)) {
                if (timeline.getAdsConfig() != null && timeline.getAdsConfig().isShowComments()) {
                    com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar = this.x;
                    if (kVar != null) {
                        kVar.p(timeline.getStorageType());
                    }
                    com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.y;
                    if (eVar != null) {
                        eVar.d();
                    }
                    EventTrackSafetyUtils.with(this).pageElSn(3664724).impr().track();
                } else {
                    com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar2 = this.y;
                    if (eVar2 != null) {
                        eVar2.e();
                    }
                }
            } else if (bZ()) {
                com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar3 = this.y;
                if (eVar3 != null) {
                    eVar3.e();
                }
            } else {
                com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar2 = this.x;
                if (kVar2 != null) {
                    kVar2.p(timeline.getStorageType());
                }
                BottomRecModel bottomRecModel = this.bq;
                if (bottomRecModel != null && bottomRecModel.getBottomRecommendType() == 5) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    cc();
                }
            }
            TimelineInternalService timelineInternalService = this.bj;
            if (timelineInternalService != null) {
                timelineInternalService.markTimelineInteractionRead(requestTag(), this.bd, this.bb, this.bc, null, r.f23678a);
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075iZ\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(isResumed()), Boolean.valueOf(bZ));
            if (!bZ) {
                U();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075j0", "0");
            }
            cb();
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar4 = this.y;
        if (eVar4 != null) {
            eVar4.e();
        }
        if (error != null) {
            if (error.getError_code() == 52001) {
                TimelineInternalService timelineInternalService2 = this.bj;
                if (timelineInternalService2 != null) {
                    timelineInternalService2.markTimelineInteractionRead(requestTag(), this.bd, this.bb, this.bc, null, s.f23679a);
                }
                this.aZ.setVisibility(8);
                this.bo.setVisibility(0);
                bN();
                return;
            }
            showErrorStateView(error.getError_code());
            return;
        }
        showErrorStateView(-1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aa(List list, Moment moment, CommentResp commentResp) {
        if (commentResp != null) {
            list.addAll(commentResp.getList());
            boolean isEmpty = TextUtils.isEmpty(commentResp.getCursor());
            if (!TextUtils.isEmpty(commentResp.getCursor())) {
                moment.setCommentCursor(commentResp.getCursor());
            }
            if (!isEmpty && com.xunmeng.pinduoduo.aop_defensor.l.u(list) < this.bv) {
                bW(moment);
                return;
            }
            moment.setIs_comment_load(true);
            if (this.cG != 0) {
                ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).h(SectionEvent.obtain("cell_action_moment_reload", moment.getBroadcastSn()));
            }
            V();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075lk", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ag(View view) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075lX", "0");
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.y;
        if (eVar != null && eVar.getEtInput() != null) {
            cZ(com.xunmeng.pinduoduo.aop_defensor.l.l(this.y.getEtInput().getText().toString()));
        }
        com.xunmeng.pinduoduo.social.common.util.h.c(getActivity(), this.cQ).pageElSn(96130).click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean ao() {
        com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar = this.x;
        if (kVar != null && this.y != null) {
            kVar.h();
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ap() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.bJ).f(z.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void au(Runnable runnable) {
        HandlerBuilder.getMainHandler(ThreadBiz.PXQ).postDelayed("MomentsDetailFragment#goTimelineRunnable", runnable, bO());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean av(View view, MotionEvent motionEvent) {
        com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar = this.x;
        if (kVar != null && kVar.r()) {
            j();
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aw(View view) {
        RouterService.getInstance().builder(getContext(), new Uri.Builder().path("timeline.html").appendQueryParameter("pr_page_strategy", GalerieService.APPID_C).build().toString()).r();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Comment ad(List list) {
        return (Comment) com.xunmeng.pinduoduo.aop_defensor.l.y(list, com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean ae(List list) {
        return !list.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Y() {
        if (i()) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).h(y.f23684a).j(0));
            ScrollGridLayoutManager scrollGridLayoutManager = this.bh;
            if (scrollGridLayoutManager != null) {
                scrollGridLayoutManager.scrollToPositionWithOffset(b - 1, Integer.MIN_VALUE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Z() {
        if (i() && this.cG != 0) {
            int az = ((com.xunmeng.pinduoduo.timeline.moment_detail.a.a) this.cG).az(this.bd, this.bf);
            com.xunmeng.pinduoduo.timeline.b.bd bdVar = new com.xunmeng.pinduoduo.timeline.b.bd();
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.aZ.findViewHolderForAdapterPosition(az);
            if (findViewHolderForAdapterPosition != null) {
                bdVar.d(this.aZ, az, (-bL()) + findViewHolderForAdapterPosition.itemView.getHeight());
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075li", "0");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void af(View view) {
        O();
        this.cU = view.getTop() - this.bz.getBottom();
        PLog.logI("Timeline.MomentsDetailFragmentV2", "onTopChanged bottomPanelContainerSpareTop is " + this.cU, "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ak(Pair pair) {
        int i;
        if (!i()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075my", "0");
            return;
        }
        if (pair != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.second);
        } else {
            i = 0;
        }
        PLog.logI("Timeline.MomentsDetailFragmentV2", "timelineEntranceStatus: " + i, "0");
        if (D(i)) {
            bS(i);
        } else {
            bP(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ax() {
        ar.o(getContext(), 0, 0, null);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ah(View view) {
        N();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
    public void onClickRightIcon(View view) {
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
    public void onClickTitle(View view) {
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
    public void onShare(View view) {
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    /* renamed from: E */
    public ProductListView al() {
        return this.aZ;
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public int b() {
        return R.layout.pdd_res_0x7f0c0746;
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public int p() {
        return this.cU;
    }
}
