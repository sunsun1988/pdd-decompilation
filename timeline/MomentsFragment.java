package com.xunmeng.pinduoduo.timeline;

import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.BarUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.VideoShootType;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.Coupon;
import com.xunmeng.pinduoduo.popup.entity.PopupInfoModel;
import com.xunmeng.pinduoduo.popup.page.PopupLoadResult;
import com.xunmeng.pinduoduo.social.common.SocialConsts;
import com.xunmeng.pinduoduo.social.common.comment.e;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.social.common.entity.CommentWorkInfo;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.social.common.entity.HistoryEntranceInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.NewTimelineInfo;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.event.observer.SocialOneForAllObserver;
import com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService;
import com.xunmeng.pinduoduo.social.common.internal.RegisterEvent;
import com.xunmeng.pinduoduo.social.common.ugc.UgcOutBean;
import com.xunmeng.pinduoduo.social.common.util.bz;
import com.xunmeng.pinduoduo.social.common.view.BottomPanelContainer;
import com.xunmeng.pinduoduo.social.common.view.MomentsRefreshTipView;
import com.xunmeng.pinduoduo.social.common.view.RefreshRecyclerView;
import com.xunmeng.pinduoduo.social.common.view.UnSafetyScrollLinearLayoutManager;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.l;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.KeyboardMonitor;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.MomentsFragment;
import com.xunmeng.pinduoduo.timeline.entity.LittleFriendRecData;
import com.xunmeng.pinduoduo.timeline.entity.LittleFriendRecInfo;
import com.xunmeng.pinduoduo.timeline.entity.ModuleGuideStarFriendData;
import com.xunmeng.pinduoduo.timeline.entity.MomentAdditionABTriggerData;
import com.xunmeng.pinduoduo.timeline.entity.MomentAdditionModuleData;
import com.xunmeng.pinduoduo.timeline.entity.MomentListData;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import com.xunmeng.pinduoduo.timeline.entity.MomentResp;
import com.xunmeng.pinduoduo.timeline.entity.MomentTemplateInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentsListResponse;
import com.xunmeng.pinduoduo.timeline.entity.RpAssistantModuleData;
import com.xunmeng.pinduoduo.timeline.entity.UgcEntity;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.extension.utils.urlcompare.LangUtils;
import com.xunmeng.pinduoduo.timeline.g.k;
import com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.ClickGuideTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.MedalInteractiveTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.MomentsRedEnvelopeTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.MomentsUgcLikeEnterTLTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.StarFriendAttachAvatarTipManager;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.manager.MomentsLifeCycleController;
import com.xunmeng.pinduoduo.timeline.presenter.MomentsPresenter;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.timeline.service.ch;
import com.xunmeng.pinduoduo.timeline.service.da;
import com.xunmeng.pinduoduo.timeline.service.dd;
import com.xunmeng.pinduoduo.timeline.service.de;
import com.xunmeng.pinduoduo.timeline.service.di;
import com.xunmeng.pinduoduo.timeline.service.dk;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@RegisterEvent({BotMessageConstants.MOMENTS_INTERACTION_READ_STATUS_CHANGED, "moments_add_local_comment_fail", BotMessageConstants.MOMENTS_ADD_COMMENT, BotMessageConstants.MOMENTS_DELETE_COMMENT, BotMessageConstants.MOMENTS_ADD_LIKE, BotMessageConstants.MOMENTS_DELETE_LIKE, BotMessageConstants.MOMENTS_DELETE_INTERACTION, BotMessageConstants.MOMENTS_BADGE_CHANGE, "PDDUpdateTimelineSingleGroupOrderStatusNotification", "moments_hide_moment_list_from_lego", "im_change_profile_setting", "moments_badge_update_like_and_comment", "moments_comment_selected_postcard_delete_changed", "im_update_user_remark_name", "MSG_MY_OWN_AVATAR_CHANGED", BotMessageConstants.LOGIN_USER_INFO, BotMessageConstants.LOGIN_STATUS_CHANGED, "moments_update_work_spec_and_timeline", "app_rich_update_component_com.xunmeng.pinduoduo.emoji", "PDDTimelineRedPacketOpenedFromH5", "PDDTimelineRedPacketOpenedFromNative", "PDDTimelineClosedFromH5", "PDDMomentsCommentUpdateFromH5", "moments_normal_invite_friends_resp", "moments_update_trend_by_normal_invite_friends", "PDDMomentFeedFlowShareToPinXiaoQuan", "PDDMomentsRefreshOnShareSuccFromH5", "PDDMomentsDelayRefreshOnShareSucc", "PDDMomentsForceScrollAndRefreshOnShareSucc", "PDDMomentsForceScrollAndRefresh", "PDDMomentsDelayRefreshOnShareSuccFromH5", "TIMELINE_TOP_UGC_STAR_FRIEND_SELECT_FRIENDS_ADD", "MOMENTS_STAR_FRIEND_TIMELINE_REC_CONFIRM", "TIMELINE_TOP_UGC_STAR_FRIEND_SELECT_FRIENDS_MANAGER", "PDDTimelineRedPacketOpenedUniqueFromNative", "timeline_notify_interaction_by_get_entrance", "moments_msg_work_spec_add", "PDDMomentsCloseFromH5", "PDDTimelineOpenedFromH5", "moments_template_invite_friends_resp", "moments_update_trend_by_force_refresh", "MOMENTS_REFRESH_AT_INFO", "moments_mark_timeline_view_failed", "MOMENTS_BATCH_ADD_LIKE", "moments_add_local_comment", "PDDTimelineRedPacketModuleShouldReplacedFromLego", "PDDTimelineLittleFriendModuleShouldTopFromLego", "PDDMomentsForceRefreshFromH5", "PDDTimelinePreservedActiveRedPacketMarkRead", "PDDMomentsRemoveFooterFromLego", "PDD_MOMENT_INSERT_GUIDE_STAR_FRIEND_CELL", "PDDMomentsRemoveLegoCellFromLego", "MSG_MOMENT_INTERCEPT_POPUP_ONCE_BY_RED_ASSISTANT", "PDDTimelineClosedFromLego", "msg_timeline_ignore_single_mall_trends", "msg_timeline_ignore_all_mall_trends", "msg_timeline_follow_mall_trends", "msg_timeline_ignore_all_mall_from_lego", "MSG_REFRESH_TL_RP_ASSISTANT_MODULE", "PDDMomentsRedPacketOpen"})
/* loaded from: classes6.dex */
public class MomentsFragment extends BaseSocialFragment<TimelineInternalServiceImpl, com.xunmeng.pinduoduo.timeline.presenter.bf, MomentsPresenter, com.xunmeng.pinduoduo.timeline.new_moments.a.g> implements TextWatcher, View.OnClickListener, BaseLoadingListAdapter.OnLoadMoreListener, ProductListView.OnRefreshListener, com.xunmeng.pinduoduo.popup.page.a, bz.a, BottomPanelContainer.a, com.xunmeng.pinduoduo.timeline.new_moments.c.b, com.xunmeng.pinduoduo.timeline.presenter.bf {
    public static com.android.efix.a w;
    private int dD;
    private RefreshRecyclerView dG;
    private ImageView dH;
    private RelativeLayout dI;
    private TextView dJ;
    private View dK;
    private FrameLayout dL;
    private TextView dM;
    private BottomPanelContainer dN;
    private EditText dO;
    private RecyclerView dP;
    private com.xunmeng.pinduoduo.social.common.view.switchpanel.input.c dQ;
    private ViewStub dR;
    private boolean dS;
    @Deprecated
    private MomentListData dT;
    @Deprecated
    private MomentsListResponse dU;
    private String dW;
    private boolean dX;
    private boolean dZ;
    private boolean eA;
    private boolean eB;
    private boolean eE;
    private boolean eG;
    private View eH;
    private boolean eI;
    private int eJ;
    private String eK;
    private JSONObject eL;
    private JsonObject eM;
    private int eN;
    private int eO;
    private boolean eP;
    private boolean eQ;
    private boolean eR;
    private boolean eS;
    private String eT;
    private TimelineInternalService eW;
    private com.xunmeng.pinduoduo.timeline.helper.k eX;
    private com.xunmeng.pinduoduo.timeline.helper.a eY;
    private com.xunmeng.pinduoduo.social.common.util.bz eZ;
    private boolean ea;
    private boolean ec;
    private boolean ed;
    private boolean ee;
    @Deprecated
    private long ef;
    @Deprecated
    private String eg;
    @Deprecated
    private String eh;
    @Deprecated
    private int ei;
    @Deprecated
    private JsonObject ej;
    @Deprecated
    private boolean ek;
    @Deprecated
    private JsonObject el;
    @Deprecated
    private HistoryEntranceInfo em;
    @Deprecated
    private List<User> en;
    @Deprecated
    private boolean eo;
    private boolean ep;
    private String eq;
    private boolean er;
    private boolean es;
    private boolean et;
    private String eu;
    private String ev;
    private String ew;
    private boolean ex;
    private boolean ey;
    private boolean ez;
    private ImpressionTracker fa;
    private com.xunmeng.pinduoduo.timeline.b.bd fb;
    private com.xunmeng.pinduoduo.timeline.g.a.a fe;
    private com.xunmeng.pinduoduo.popup.container.a ff;
    private com.xunmeng.pinduoduo.timeline.view.a.a fg;
    private int fh;
    private com.xunmeng.pinduoduo.social.common.view.switchpanel.l<Moment> fi;
    private boolean fj;
    private KeyboardMonitor fk;
    @EventTrackInfo(key = "page_sn", value = "10104")
    private String pageSn;
    @EventTrackInfo(key = "soc_from")
    private int sourceFrom;
    @EventTrackInfo(key = "moments_status")
    private final int momentsStatus = com.xunmeng.pinduoduo.timeline.service.a.a().f();
    private final boolean ds = com.xunmeng.pinduoduo.timeline.b.ap.o();
    private final boolean dt = com.xunmeng.pinduoduo.social.common.util.ci.ah();
    private final boolean du = com.xunmeng.pinduoduo.timeline.b.ap.O();
    private final boolean dv = com.xunmeng.pinduoduo.timeline.b.ap.ai();
    private final boolean dw = com.xunmeng.pinduoduo.timeline.b.ap.ap();
    private final boolean dx = da.A();
    private final boolean dy = com.xunmeng.pinduoduo.timeline.b.ap.aZ();
    private final boolean dz = com.xunmeng.pinduoduo.timeline.b.ap.ba();
    private final int dA = com.xunmeng.pinduoduo.social.common.e.a.b.d();
    private boolean dB = false;
    private final int dC = com.xunmeng.pinduoduo.social.common.e.a.b.e();
    private final int dE = com.xunmeng.pinduoduo.social.common.e.a.b.r();
    private final da dF = da.z();
    private final HashMap<String, String> dV = new HashMap<>();
    boolean x = false;
    boolean y = false;
    private boolean dY = true;
    private boolean eb = false;
    private int eC = 0;
    private int eD = 0;
    private long eF = 0;
    private long eU = 0;
    private boolean eV = true;
    private int fc = 0;
    private String fd = null;
    private final ViewTreeObserver.OnGlobalLayoutListener fl = new ViewTreeObserver.OnGlobalLayoutListener(this) { // from class: com.xunmeng.pinduoduo.timeline.af

        /* renamed from: a  reason: collision with root package name */
        private final MomentsFragment f22933a;

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f22933a.bk();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f22933a = this;
        }
    };
    private com.aimi.android.common.g.a fm = new com.aimi.android.common.g.a() { // from class: com.xunmeng.pinduoduo.timeline.MomentsFragment.8

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f22865a;

        @Override // com.aimi.android.common.g.a
        public void onAppBackground() {
            if (com.android.efix.d.c(new Object[0], this, f22865a, false, 15602).f1422a) {
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007585", "0");
            MomentsFragment.this.fq(false);
        }

        @Override // com.aimi.android.common.g.a
        public void onAppExit() {
            if (com.android.efix.d.c(new Object[0], this, f22865a, false, 15603).f1422a) {
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007586", "0");
        }

        @Override // com.aimi.android.common.g.a
        public void onAppFront() {
            if (com.android.efix.d.c(new Object[0], this, f22865a, false, 15604).f1422a) {
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007587", "0");
            MomentsFragment.this.fq(true);
        }

        @Override // com.aimi.android.common.g.a
        public void onAppStart() {
            if (com.android.efix.d.c(new Object[0], this, f22865a, false, 15600).f1422a) {
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007584", "0");
        }
    };
    private final de fn = new de() { // from class: com.xunmeng.pinduoduo.timeline.MomentsFragment.11

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f22861a;

        @Override // com.xunmeng.pinduoduo.timeline.service.de
        public void c(Moment moment, Comment comment, String str, String str2, List<ConversationInfo> list) {
            if (com.android.efix.d.c(new Object[]{moment, comment, str, str2, list}, this, f22861a, false, 15606).f1422a) {
                return;
            }
            PLog.logI("Timeline.MomentsFragment", "onEnQueue comment content is " + str, "0");
            MomentsFragment.this.M(moment, comment, str, str2, list);
        }

        @Override // com.xunmeng.pinduoduo.timeline.service.de
        public void d(Moment moment, String str, String str2, String str3) {
            if (com.android.efix.d.c(new Object[]{moment, str, str2, str3}, this, f22861a, false, 15608).f1422a) {
                return;
            }
            MomentsFragment.this.fB(moment, str3);
        }

        @Override // com.xunmeng.pinduoduo.timeline.service.de
        public void e(String str) {
            if (com.android.efix.d.c(new Object[]{str}, this, f22861a, false, 15609).f1422a) {
                return;
            }
            MomentsFragment.this.fA(str);
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.MomentsFragment$10  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass10 extends com.xunmeng.pinduoduo.social.common.comment.z {
        public static com.android.efix.a f;
        final /* synthetic */ Moment g;

        @Override // com.xunmeng.pinduoduo.social.common.comment.z, com.xunmeng.pinduoduo.social.common.comment.v
        /* renamed from: d */
        public void a(com.xunmeng.pinduoduo.social.common.comment.y yVar) {
            if (com.android.efix.d.c(new Object[]{yVar}, this, f, false, 15607).f1422a) {
                return;
            }
            super.a(yVar);
            if (AbTest.instance().isFlowControl("app_social_enable_not_notify_universal_post_6180", true)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000757Z", "0");
                return;
            }
            MomentsFragment.this.j();
            if (!com.xunmeng.pinduoduo.social.common.util.ci.ar()) {
                Comment comment = yVar.f;
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007581\u0005\u0007%s", "0", comment);
                if (!this.g.getComments().contains(comment)) {
                    this.g.getComments().add(comment);
                    final String broadcastSn = this.g.getBroadcastSn();
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(broadcastSn) { // from class: com.xunmeng.pinduoduo.timeline.cr
                        private final String b;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) obj).h(SectionEvent.obtain("cell_action_moment_reload", this.b));
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = broadcastSn;
                        }
                    });
                }
            }
        }

        AnonymousClass10(Moment moment) {
            this.g = moment;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.MomentsFragment$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.amui.cache.l<String> {
        public static com.android.efix.a c;
        final /* synthetic */ long d;

        @Override // com.xunmeng.pinduoduo.amui.cache.l
        public void b() {
            if (com.android.efix.d.c(new Object[0], this, c, false, 15595).f1422a) {
                return;
            }
            com.xunmeng.pinduoduo.social.common.apm.f.b().s("failure");
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007580\u0005\u0007%s", "0", Long.valueOf(System.currentTimeMillis() - this.d));
            com.xunmeng.pinduoduo.social.common.apm.f.b().q();
            MomentsFragment.this.fO();
        }

        @Override // com.xunmeng.pinduoduo.amui.cache.l
        /* renamed from: f */
        public void a(final String str) {
            if (!com.android.efix.d.c(new Object[]{str}, this, c, false, 15593).f1422a && !TextUtils.isEmpty(str) && MomentsFragment.this.i()) {
                try {
                    com.xunmeng.pinduoduo.social.common.apm.f.b().s("success");
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000757L\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(System.currentTimeMillis() - this.d), Boolean.valueOf(MomentsFragment.this.ec));
                    com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.PXQ, "MomentsFragment#parseMomentCache", new Callable(this, str) { // from class: com.xunmeng.pinduoduo.timeline.cm

                        /* renamed from: a  reason: collision with root package name */
                        private final MomentsFragment.AnonymousClass2 f23090a;
                        private final String b;

                        @Override // java.util.concurrent.Callable
                        public Object call() {
                            return this.f23090a.i(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f23090a = this;
                            this.b = str;
                        }
                    }).h("MomentsFragment#afterParseMomentCache", new com.xunmeng.pinduoduo.bolts.j(this) { // from class: com.xunmeng.pinduoduo.timeline.cn
                        private final MomentsFragment.AnonymousClass2 b;

                        @Override // com.xunmeng.pinduoduo.bolts.j
                        public Object a(com.xunmeng.pinduoduo.bolts.b bVar) {
                            return this.b.h(bVar);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    }, new Callable(this) { // from class: com.xunmeng.pinduoduo.timeline.co

                        /* renamed from: a  reason: collision with root package name */
                        private final MomentsFragment.AnonymousClass2 f23091a;

                        @Override // java.util.concurrent.Callable
                        public Object call() {
                            return this.f23091a.g();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f23091a = this;
                        }
                    });
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }

        AnonymousClass2(long j) {
            this.d = j;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ Boolean g() throws Exception {
            return Boolean.valueOf(MomentsFragment.this.i());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ MomentListData i(String str) throws Exception {
            MomentListData momentListData = (MomentListData) JSONFormatUtils.fromJson(str, MomentListData.class);
            com.xunmeng.pinduoduo.timeline.b.ao.b(MomentsFragment.this.getContext(), momentListData, false);
            if (momentListData != null) {
                List<MomentModuleData> timelineAdditionList = momentListData.getTimelineAdditionList();
                if (!com.xunmeng.pinduoduo.social.common.util.a.c(timelineAdditionList)) {
                    momentListData.setModuleSectionModels(com.xunmeng.pinduoduo.timeline.b.be.b(MomentsFragment.this.getContext(), timelineAdditionList));
                }
                MomentsListResponse timelineData = momentListData.getTimelineData();
                if (timelineData != null) {
                    List<Moment> momentList = timelineData.getMomentList();
                    for (Moment moment : momentList) {
                        if (moment != null) {
                            moment.setDescriptionAdapted(false);
                        }
                    }
                    com.xunmeng.pinduoduo.timeline.b.av.b(momentList);
                    timelineData.setMomentSectionModels(com.xunmeng.pinduoduo.timeline.b.be.g(MomentsFragment.this.getContext(), momentList));
                }
            }
            return momentListData;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ Boolean h(com.xunmeng.pinduoduo.bolts.b bVar) throws Exception {
            List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> arrayList;
            MomentListData momentListData = (MomentListData) bVar.l();
            if (momentListData != null) {
                List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> moduleSectionModels = momentListData.getModuleSectionModels();
                boolean z = false;
                if (momentListData.getTimelineData() != null) {
                    arrayList = momentListData.getTimelineData().getMomentSectionModels();
                } else {
                    arrayList = new ArrayList<>(0);
                }
                if (MomentsFragment.this.dx) {
                    PLog.logI("Timeline.MomentsFragment", "momentListDataCache moduleSectionModels size = " + moduleSectionModels.size() + ", momentSectionModels size = " + arrayList.size(), "0");
                    if (com.xunmeng.pinduoduo.social.common.util.a.c(moduleSectionModels) && com.xunmeng.pinduoduo.social.common.util.a.c(arrayList)) {
                        com.xunmeng.pinduoduo.social.common.apm.f.b().s("failure");
                    } else {
                        ((MomentsPresenter) MomentsFragment.this.cF).setMomentListData(momentListData, false);
                        if (MomentsFragment.this.cG != null) {
                            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG).az(moduleSectionModels);
                        }
                        if (MomentsFragment.this.cG != null) {
                            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG).setHasMorePage(MomentsFragment.this.aa());
                            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG).aM(arrayList, true, true, "disk_cache");
                        }
                    }
                } else {
                    MomentsFragment.this.dT = momentListData;
                    if (MomentsFragment.this.dU == null) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000758n", "0");
                        MomentsFragment.this.dU = momentListData.getTimelineData();
                        if (MomentsFragment.this.dU != null) {
                            MomentsFragment momentsFragment = MomentsFragment.this;
                            momentsFragment.ei = momentsFragment.dU.getTimelineType();
                            MomentsFragment momentsFragment2 = MomentsFragment.this;
                            momentsFragment2.eh = momentsFragment2.dU.getCursor();
                            MomentsFragment momentsFragment3 = MomentsFragment.this;
                            momentsFragment3.ej = momentsFragment3.dU.getRecCursor();
                            MomentsFragment momentsFragment4 = MomentsFragment.this;
                            momentsFragment4.ek = momentsFragment4.dU.isRequestHot();
                        }
                        MomentsFragment.this.el = momentListData.getHistoryCursor();
                        MomentsFragment.this.em = momentListData.getHistoryEntranceInfo();
                    }
                    if (MomentsFragment.this.cG != null && !MomentsFragment.this.ec) {
                        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG).az(moduleSectionModels);
                    }
                    MomentsListResponse timelineData = momentListData.getTimelineData();
                    if (timelineData != null) {
                        arrayList = timelineData.getMomentSectionModels();
                        if (MomentsFragment.this.cG != null && !MomentsFragment.this.ec) {
                            com.xunmeng.pinduoduo.timeline.new_moments.a.g gVar = (com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG;
                            if (arrayList.size() > 0) {
                                z = true;
                            }
                            gVar.setHasMorePage(z);
                            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG).aM(arrayList, true, true, "disk_cache");
                        }
                    } else {
                        com.xunmeng.pinduoduo.social.common.apm.f.b().s("failure");
                    }
                }
                boolean z2 = !moduleSectionModels.isEmpty();
                boolean z3 = !arrayList.isEmpty();
                if (z2 || z3) {
                    MomentsFragment.this.ed = true;
                }
                com.xunmeng.pinduoduo.social.common.apm.f.b().q();
                MomentsFragment.this.fO();
            }
            return true;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.MomentsFragment$9  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass9 extends com.xunmeng.pinduoduo.social.common.comment.z {
        public static com.android.efix.a f;

        @Override // com.xunmeng.pinduoduo.social.common.comment.z, com.xunmeng.pinduoduo.social.common.comment.v
        /* renamed from: d */
        public void a(com.xunmeng.pinduoduo.social.common.comment.y yVar) {
            if (com.android.efix.d.c(new Object[]{yVar}, this, f, false, 15605).f1422a) {
                return;
            }
            super.a(yVar);
            if (MomentsFragment.this.dO != null) {
                MomentsFragment.this.dO.setText(com.pushsdk.a.d);
            }
            MomentsFragment.this.cO.clear();
            MomentsFragment.this.j();
            if (!com.xunmeng.pinduoduo.social.common.util.ci.ar()) {
                Comment comment = yVar.f;
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007581\u0005\u0007%s", "0", comment);
                if (MomentsFragment.this.cQ != null && !MomentsFragment.this.cQ.getComments().contains(comment)) {
                    MomentsFragment.this.cQ.getComments().add(comment);
                    final String broadcastSn = MomentsFragment.this.cQ.getBroadcastSn();
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(broadcastSn) { // from class: com.xunmeng.pinduoduo.timeline.cq
                        private final String b;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) obj).h(SectionEvent.obtain("cell_action_moment_reload", this.b));
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = broadcastSn;
                        }
                    });
                }
            }
        }

        AnonymousClass9() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fA(final String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, w, false, 15642).f1422a) {
            return;
        }
        this.cP.c(str, new ch.a(this, str) { // from class: com.xunmeng.pinduoduo.timeline.cj
            private final MomentsFragment b;
            private final String c;

            @Override // com.xunmeng.pinduoduo.timeline.service.ch.a
            public void a(Object obj) {
                this.b.bj(this.c, (WorkSpec) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fB(Moment moment, String str) {
        String str2;
        if (com.android.efix.d.c(new Object[]{moment, str}, this, w, false, 15643).f1422a) {
            return;
        }
        Object[] objArr = new Object[3];
        objArr[0] = "SUCCEEDED";
        String str3 = com.pushsdk.a.d;
        if (moment != null) {
            str2 = moment.getBroadcastSn();
        } else {
            str2 = com.pushsdk.a.d;
        }
        objArr[1] = str2;
        if (this.cQ != null) {
            str3 = this.cQ.getBroadcastSn();
        }
        objArr[2] = str3;
        PLog.logI("Timeline.MomentsFragment", "workState is %s, origin is %s, current is %s", "0", objArr);
        if (com.xunmeng.pinduoduo.timeline.b.ap.k()) {
            if (com.xunmeng.pinduoduo.timeline.b.r.d(moment, this.cQ)) {
                db();
            }
        } else {
            db();
        }
        this.cP.a(str);
        cX();
    }

    private void fC() {
        this.dD = 0;
    }

    private void fD() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15648).f1422a) {
            return;
        }
        TextView textView = this.dM;
        if (textView != null) {
            textView.setBackgroundResource(R.drawable.pdd_res_0x7f070416);
            this.dM.setTextColor(-1);
        }
        BottomPanelContainer bottomPanelContainer = this.dN;
        if (bottomPanelContainer != null) {
            bottomPanelContainer.setDeleteEnable(true);
        }
    }

    private void fE() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15650).f1422a) {
            return;
        }
        di.f(true);
        fG();
        fF();
    }

    private void fF() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15651).f1422a) {
            return;
        }
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler(this) { // from class: com.xunmeng.pinduoduo.timeline.cl

            /* renamed from: a  reason: collision with root package name */
            private final MomentsFragment f23089a;

            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                return this.f23089a.bi();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23089a = this;
            }
        });
    }

    private void fG() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15652).f1422a) {
            return;
        }
        PLog.logI("Timeline.MomentsFragment", "onActivityContinue use new checkTimelineState progress socTargetUrl is " + this.eq, "0");
        com.xunmeng.pinduoduo.social.common.apm.f.b().f();
        com.xunmeng.pinduoduo.timeline.g.k.n(this, this.eL, this.dL, this.eW).a(new k.a(this) { // from class: com.xunmeng.pinduoduo.timeline.ah
            private final MomentsFragment b;

            @Override // com.xunmeng.pinduoduo.timeline.g.k.a
            public void a(com.xunmeng.pinduoduo.timeline.g.j jVar) {
                this.b.bh(jVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void fH() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15653).f1422a) {
            return;
        }
        this.cL.setCanScanList(false);
        RouterService.getInstance().builder(getContext(), this.eq).x(9527, this).r();
    }

    private void fI() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15654).f1422a) {
            return;
        }
        if (!TextUtils.isEmpty(this.eq)) {
            fH();
        } else if (this.et) {
            com.xunmeng.pinduoduo.timeline.b.ay.b(getActivity(), this.ev, this.ew, this.eu, this.eL, requestTag());
        }
    }

    private void fJ() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15656).f1422a) {
            return;
        }
        fK(1);
    }

    private void fK(int i) {
        boolean z;
        List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> N;
        List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> D;
        List<User> list;
        List<User> list2;
        boolean z2;
        boolean z3 = false;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, w, false, 15657).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075cZ\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(this.eC), Integer.valueOf(i));
        this.eD = i;
        if (2 == i) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            fO();
            return;
        }
        boolean F = this.dF.F();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075d0\u0005\u0007%s", "0", Boolean.valueOf(F));
        boolean i2 = di.i();
        if (!com.xunmeng.pinduoduo.timeline.b.ap.A()) {
            if (com.xunmeng.pinduoduo.social.common.comment.e.a()) {
                b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.ai
                    private final MomentsFragment b;

                    @Override // com.xunmeng.pinduoduo.amui.a.c
                    public void a() {
                        this.b.cy();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                }).c("Timeline.MomentsFragment");
            }
            b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.aj
                private final MomentsFragment b;

                @Override // com.xunmeng.pinduoduo.amui.a.c
                public void a() {
                    this.b.cD();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }).c("Timeline.MomentsFragment");
        }
        if (F && !this.ee) {
            this.dY = this.dF.b;
            if (this.dx) {
                ((MomentsPresenter) this.cF).setMomentListData(this.dF.h, true);
                N = this.dF.N();
                D = this.dF.P();
            } else {
                this.eg = this.dF.j;
                this.ef = this.dF.k;
                this.eh = this.dF.l;
                this.ei = this.dF.m;
                this.ej = this.dF.n;
                this.ek = this.dF.o;
                this.el = this.dF.p;
                this.em = this.dF.q;
                this.en = this.dF.K();
                this.eo = this.dF.t;
                N = this.dF.N();
                da daVar = this.dF;
                D = daVar.D(daVar.E());
                this.dU = this.dF.i;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075de\u0005\u0007%s", "0", this.dF);
            hideLoading();
            com.xunmeng.pinduoduo.social.common.apm.f.b().h();
            if (this.cG != 0) {
                com.xunmeng.pinduoduo.timeline.new_moments.a.g gVar = (com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG;
                if (this.dx) {
                    z2 = aa();
                } else {
                    z2 = this.dF.r;
                }
                gVar.setHasMorePage(z2);
                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).az(N);
                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aK(D, true, "memory_cache");
                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bp(true);
                if (this.dy) {
                    boolean z4 = !N.isEmpty();
                    if (D != null && !D.isEmpty()) {
                        z3 = true;
                    }
                    if (z4 || z3) {
                        this.ed = true;
                    }
                }
            }
            if (this.dx) {
                list = ((MomentsPresenter) this.cF).getFriendSendList();
            } else {
                list = this.en;
            }
            boolean z5 = !com.xunmeng.pinduoduo.social.common.util.a.c(list);
            boolean aa = aa();
            if (!aa && this.cG != 0) {
                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bk();
                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bl(z5);
            }
            if (!aa && gc() && this.cG != 0) {
                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bs();
                com.xunmeng.pinduoduo.timeline.new_moments.a.g gVar2 = (com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG;
                if (this.dx) {
                    list2 = ((MomentsPresenter) this.cF).getFriendSendList();
                } else {
                    list2 = this.en;
                }
                gVar2.bm(list2);
            }
            if (!this.dv) {
                this.dF.g = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
            }
            ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "MomentsFragment#handleCacheManagerSnapshot", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.ak

                /* renamed from: a  reason: collision with root package name */
                private final MomentsFragment f22934a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22934a.bf();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22934a = this;
                }
            });
            this.dF.J();
            return;
        }
        L(i2);
        com.xunmeng.pinduoduo.social.common.apm.f.b().i();
        gg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fL */
    public void cy() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15658).f1422a) {
            return;
        }
        final long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        com.xunmeng.pinduoduo.social.common.comment.e.g(new e.b(this, c) { // from class: com.xunmeng.pinduoduo.timeline.al
            private final MomentsFragment b;
            private final long c;

            @Override // com.xunmeng.pinduoduo.social.common.comment.e.b
            public void a(Object obj) {
                this.b.be(this.c, (List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = c;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fM */
    public void cD() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15659).f1422a) {
            return;
        }
        this.cP.b(4, new ch.a(this) { // from class: com.xunmeng.pinduoduo.timeline.am
            private final MomentsFragment b;

            @Override // com.xunmeng.pinduoduo.timeline.service.ch.a
            public void a(Object obj) {
                this.b.bc((WorkSpec[]) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void fN() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15662).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075dz\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(this.dY), Boolean.valueOf(this.x), Boolean.valueOf(this.y));
        if (this.dY) {
            A(true);
            return;
        }
        int t = t();
        if (t != 2 && t != 3) {
            this.eD = 3;
            ((MomentsPresenter) this.cF).requestMomentListWithAdditionModules(getContext(), getListId(), this.sourceFrom, true, this.eD, com.xunmeng.pinduoduo.social.common.ugc.a.a(), this.eL);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fO() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15663).f1422a) {
            return;
        }
        this.dF.J();
        if (!this.dv) {
            this.dF.g = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        }
        ((MomentsPresenter) this.cF).requestMomentListWithAdditionModules(getContext(), getListId(), this.sourceFrom, false, this.eD, com.xunmeng.pinduoduo.social.common.ugc.a.a(), this.eL);
    }

    private boolean fP() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15665);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        FrameLayout frameLayout = this.dL;
        return frameLayout != null && frameLayout.getVisibility() == 0;
    }

    private void fQ(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15666).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075dO\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(this.eA), Boolean.valueOf(z));
        if (!this.eA || z) {
            com.xunmeng.pinduoduo.timeline.k.a.a(getPassThroughContext(), getReferPageContext());
            this.eA = true;
        }
    }

    private void fR(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, w, false, 15671).f1422a && this.cG != 0) {
            this.ea = true;
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aO(list, false, true, true);
            ThreadPool.getInstance().postTaskWithView(this.dG, ThreadBiz.PXQ, "MomentsFragment#unAwareRefresh", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.ap

                /* renamed from: a  reason: collision with root package name */
                private final MomentsFragment f22936a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22936a.aZ();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22936a = this;
                }
            });
        }
    }

    private void fT() {
        this.eS = false;
    }

    private boolean fU() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15673);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        JSONObject jSONObject = this.eL;
        if (jSONObject == null) {
            return false;
        }
        return (TextUtils.isEmpty(jSONObject.optString("review_id")) || -10086 == this.eL.optInt("review_type", -10086) || TextUtils.isEmpty(this.eL.optString("order_sn")) || TextUtils.isEmpty(this.eL.optString("goods_id"))) ? false : true;
    }

    private void fV() {
        if (!com.android.efix.d.c(new Object[0], this, w, false, 15674).f1422a && !this.eS && fU() && i()) {
            this.eS = true;
            if (this.cF != 0) {
                ((MomentsPresenter) this.cF).requestReviewTrendsPublishByPull(getContext(), this.eL);
            }
        }
    }

    private void fW(final NewTimelineInfo newTimelineInfo) {
        if (com.android.efix.d.c(new Object[]{newTimelineInfo}, this, w, false, 15675).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.eZ).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(newTimelineInfo) { // from class: com.xunmeng.pinduoduo.timeline.aq
            private final NewTimelineInfo b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((com.xunmeng.pinduoduo.social.common.util.bz) obj).b(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = newTimelineInfo;
            }
        });
    }

    private void fX() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15676).f1422a) {
            return;
        }
        boolean i = i();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075eS\u0005\u0007%s", "0", Boolean.valueOf(i));
        if (!i) {
            return;
        }
        if (this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bk();
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bl(false);
        }
        fY();
    }

    private void fY() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15677).f1422a) {
            return;
        }
        boolean gc = gc();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075fa\u0005\u0007%s", "0", Boolean.valueOf(gc));
        if (gc && this.eW != null) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getContext()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.as
                private final MomentsFragment b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.aW((Context) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
    }

    @Deprecated
    private void fZ() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15678).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075fv", "0");
        if (this.eW != null) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getContext()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.at
                private final MomentsFragment b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.aU((Context) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
    }

    private void fo() {
        ForwardProps forwardProps;
        List<String> e;
        if (com.android.efix.d.c(new Object[0], this, w, false, 15612).f1422a || (forwardProps = getForwardProps()) == null) {
            return;
        }
        String props = forwardProps.getProps();
        String url = forwardProps.getUrl();
        PLog.logI(com.pushsdk.a.d, "\u0005\u000758k\u0005\u0007%s\u0005\u0007%s", "0", forwardProps.getProps(), url);
        try {
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(props);
            if (a2 != null && (e = com.xunmeng.pinduoduo.timeline.b.bn.e()) != null && !e.isEmpty()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(e);
                while (V.hasNext()) {
                    String str = (String) V.next();
                    if (!TextUtils.isEmpty(str)) {
                        a2.remove(str);
                        if (!TextUtils.isEmpty(url)) {
                            url = url.replaceAll("&?" + str + "=[^&]*", com.pushsdk.a.d);
                        }
                    }
                }
                if (!TextUtils.isEmpty(url)) {
                    a2.put(BaseFragment.EXTRA_KEY_PUSH_URL, url);
                }
                forwardProps.setProps(a2.toString());
                forwardProps.setUrl(url);
            }
        } catch (JSONException e2) {
            ThrowableExtension.printStackTrace(e2);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000758A\u0005\u0007%s\u0005\u0007%s", "0", forwardProps.getProps(), url);
    }

    private void fp(LifecycleOwner lifecycleOwner) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, w, false, 15616).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.event.c.a().b(lifecycleOwner, new SocialOneForAllObserver() { // from class: com.xunmeng.pinduoduo.timeline.MomentsFragment.3
            public static com.android.efix.a efixTag;

            @Override // com.xunmeng.pinduoduo.social.common.event.observer.SocialOneForAllObserver
            public void onDataSetChanged(List<com.xunmeng.pinduoduo.social.common.event.b> list) {
                List<Moment> bj;
                if (!com.android.efix.d.c(new Object[]{list}, this, efixTag, false, 15597).f1422a && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
                    ArrayList arrayList = new ArrayList();
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                    while (true) {
                        if (!V.hasNext()) {
                            break;
                        }
                        com.xunmeng.pinduoduo.social.common.event.b bVar = (com.xunmeng.pinduoduo.social.common.event.b) V.next();
                        int d = bVar.d();
                        PLog.logI(com.pushsdk.a.d, "\u0005\u0007589\u0005\u0007%s", "0", Integer.valueOf(d));
                        if (MomentsFragment.this.i() && MomentsFragment.this.cG != null) {
                            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG).bU(bVar);
                        }
                        if (d == 2) {
                            arrayList.add(bVar.f());
                            if (com.xunmeng.pinduoduo.basekit.util.q.g(MomentsFragment.this.cG) && ((bj = ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG).bj()) == null || bj.isEmpty())) {
                                MomentsFragment.this.Y();
                            }
                            if (MomentsFragment.this.i() && MomentsFragment.this.cG != null) {
                                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG).bS(bVar.f(), -1);
                                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG).bT(bVar.f(), -1);
                                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG).bQ(bVar.f(), 1);
                            }
                        } else if (d == 1) {
                            arrayList.add(bVar.f());
                            if (MomentsFragment.this.i() && MomentsFragment.this.cG != null) {
                                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG).bS(bVar.f(), 2);
                                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG).bT(bVar.f(), 2);
                            }
                        } else if (d == 6 && MomentsFragment.this.i() && MomentsFragment.this.cG != null) {
                            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG).bQ(bVar.f(), 2);
                        }
                    }
                    if (MomentsFragment.this.i() && MomentsFragment.this.cG != null) {
                        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) MomentsFragment.this.cG).bB(arrayList);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fq(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15620).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075aA\u0005\u0007%s", "0", Boolean.valueOf(z));
        if (!i()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075aB", "0");
        } else if (z) {
            if (fP()) {
                return;
            }
            com.xunmeng.pinduoduo.timeline.badge.a.m().u(3);
            long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(Configuration.getInstance().getConfiguration("timeline.moments_refresh_interval", "180000"));
            if (this.eF > 0 && com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) - this.eF > b) {
                A(true);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075aR", "0");
            }
        } else {
            this.eF = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        }
    }

    private void fr() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15622).f1422a) {
            return;
        }
        fC();
        dc();
        this.dG.scrollToPosition(0);
        this.eE = true;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075b5", "0");
        j();
    }

    private void fs() {
        LinearLayoutManager linearLayoutManager;
        int i;
        int i2;
        if (!com.android.efix.d.c(new Object[0], this, w, false, 15625).f1422a && (linearLayoutManager = (LinearLayoutManager) this.dG.getLayoutManager()) != null) {
            int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            View findViewByPosition = linearLayoutManager.findViewByPosition(findFirstVisibleItemPosition);
            if (findViewByPosition != null) {
                String str = null;
                Object tag = findViewByPosition.getTag(R.id.pdd_res_0x7f0902b1);
                if (tag instanceof com.xunmeng.pinduoduo.social.new_moments.a.ab) {
                    com.xunmeng.pinduoduo.social.new_moments.a.ab abVar = (com.xunmeng.pinduoduo.social.new_moments.a.ab) tag;
                    if (abVar.u != null) {
                        i2 = abVar.u.getRowPos();
                    } else {
                        i2 = 0;
                    }
                    String str2 = abVar.r;
                    i = i2;
                    str = str2;
                } else {
                    i = 0;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075bz\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(findFirstVisibleItemPosition), Integer.valueOf(findViewByPosition.getTop()), str, Integer.valueOf(i));
                fz(findViewByPosition.getTop(), findFirstVisibleItemPosition, i, str);
            }
            int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            String bu = ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bu();
            while (findFirstVisibleItemPosition <= findLastVisibleItemPosition) {
                View findViewByPosition2 = linearLayoutManager.findViewByPosition(findFirstVisibleItemPosition);
                if (findViewByPosition2 != null) {
                    Object tag2 = findViewByPosition2.getTag(R.id.pdd_res_0x7f0902b1);
                    if (tag2 instanceof com.xunmeng.pinduoduo.social.new_moments.a.ab) {
                        String str3 = ((com.xunmeng.pinduoduo.social.new_moments.a.ab) tag2).r;
                        if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(bu) && TextUtils.equals(str3, bu)) {
                            this.x = true;
                            this.y = findViewByPosition2.getTop() <= 0;
                            return;
                        }
                    } else {
                        continue;
                    }
                }
                findFirstVisibleItemPosition++;
            }
        }
    }

    private void ft(int i) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, w, false, 15626).f1422a && i() && i != 0 && this.ey && !this.ez && this.cF != 0) {
            ((MomentsPresenter) this.cF).markMomentsUnread();
            this.ez = true;
        }
    }

    private void fu(View view) {
        int l;
        if (com.android.efix.d.c(new Object[]{view}, this, w, false, 15631).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.basekit.c.e.c(getActivity())) {
            l = 0;
        } else {
            l = BarUtils.l(getActivity());
        }
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f09051a);
        this.dI = relativeLayout;
        if (this.eG) {
            relativeLayout.setPadding(0, l, 0, 0);
            if (com.xunmeng.pinduoduo.social.common.util.f.b(getActivity())) {
                com.xunmeng.pinduoduo.social.common.util.f.a(getActivity(), true);
            } else {
                BarUtils.n(getActivity().getWindow(), Integer.MIN_VALUE);
            }
        } else {
            relativeLayout.setPadding(0, 0, 0, 0);
        }
        this.dI.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.timeline.ci

            /* renamed from: a  reason: collision with root package name */
            private final MomentsFragment f23088a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f23088a.bl(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23088a = this;
            }
        });
        view.findViewById(R.id.pdd_res_0x7f090dd7).setOnClickListener(this);
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        this.dJ = textView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.moment_fragment_title));
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c45);
        this.dH = imageView;
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
    }

    private void fv() {
        RefreshRecyclerView refreshRecyclerView;
        if (com.android.efix.d.c(new Object[0], this, w, false, 15632).f1422a || (refreshRecyclerView = this.dG) == null) {
            return;
        }
        refreshRecyclerView.getViewTreeObserver().addOnGlobalLayoutListener(this.fl);
    }

    private void fw() {
        RefreshRecyclerView refreshRecyclerView;
        if (com.android.efix.d.c(new Object[0], this, w, false, 15633).f1422a || (refreshRecyclerView = this.dG) == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = refreshRecyclerView.getViewTreeObserver();
        if (Build.VERSION.SDK_INT >= 16) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.fl);
        } else {
            viewTreeObserver.removeGlobalOnLayoutListener(this.fl);
        }
    }

    private void fx(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, w, false, 15634).f1422a && this.eX == null) {
            com.xunmeng.pinduoduo.timeline.helper.k kVar = new com.xunmeng.pinduoduo.timeline.helper.k(this);
            this.eX = kVar;
            kVar.a(view);
        }
    }

    private void fy() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15636).f1422a) {
            return;
        }
        fz(0, 0, 0, null);
    }

    @Deprecated
    private void ga() {
        Moment moment;
        if (com.android.efix.d.c(new Object[0], this, w, false, 15679).f1422a) {
            return;
        }
        if (this.cG != 0) {
            moment = ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bi();
        } else {
            moment = null;
        }
        if (moment != null) {
            User user = moment.getUser();
            if (TextUtils.isEmpty(this.eg) && user != null && this.ef == 0) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075fw", "0");
                this.ef = moment.getTimestamp();
                this.eg = user.getScid();
            }
        }
    }

    private void gb(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, w, false, 15680).f1422a) {
            return;
        }
        if (this.fe == null) {
            this.fe = new com.xunmeng.pinduoduo.timeline.g.a.a();
        }
        this.fe.b(this.dJ, j, this);
    }

    private boolean gc() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15681);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return 2 == com.xunmeng.pinduoduo.timeline.badge.a.m().x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gd(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, w, false, 15686).f1422a) {
            return;
        }
        ge(j, false);
    }

    private void ge(long j, final boolean z) {
        if (com.android.efix.d.c(new Object[]{new Long(j), new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15687).f1422a) {
            return;
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "MomentsFragment#delayRefresh", new Runnable(this, z) { // from class: com.xunmeng.pinduoduo.timeline.au

            /* renamed from: a  reason: collision with root package name */
            private final MomentsFragment f22945a;
            private final boolean b;

            @Override // java.lang.Runnable
            public void run() {
                this.f22945a.aT(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22945a = this;
                this.b = z;
            }
        }, j);
    }

    private int gf() {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15691);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.cG != 0 && com.xunmeng.pinduoduo.aop_defensor.l.u(((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).ag()) > 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = this.el != null;
        if (z) {
            if (z2) {
                return 1;
            }
            return 3;
        } else if (z2) {
            return 2;
        } else {
            return 4;
        }
    }

    private void gg() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15694).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.apm.f.b().p();
        com.xunmeng.pinduoduo.social.common.apm.f.b().r();
        final long currentTimeMillis = System.currentTimeMillis();
        PLog.logI("Timeline.MomentsFragment", "loadMomentCache: read moment cache start time is " + currentTimeMillis, "0");
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getContext()).h(aw.f22946a).h(ax.f22947a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, currentTimeMillis) { // from class: com.xunmeng.pinduoduo.timeline.ay
            private final MomentsFragment b;
            private final long c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.aR(this.c, (com.xunmeng.pinduoduo.amui.cache.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = currentTimeMillis;
            }
        });
    }

    private void gh(final String str, final MomentListData momentListData, final boolean z) {
        if (com.android.efix.d.c(new Object[]{str, momentListData, new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15695).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getContext()).h(az.f22948a).h(ba.f22990a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, z, momentListData, str) { // from class: com.xunmeng.pinduoduo.timeline.bb
            private final MomentsFragment b;
            private final boolean c;
            private final MomentListData d;
            private final String e;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.aK(this.c, this.d, this.e, (com.xunmeng.pinduoduo.amui.cache.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = z;
                this.d = momentListData;
                this.e = str;
            }
        });
    }

    private void gi() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15696).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075hI", "0");
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getContext()).h(bd.f23007a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.be
            private final MomentsFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.aJ((com.xunmeng.pinduoduo.amui.cache.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private String gj() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15697);
        if (c.f1422a) {
            return (String) c.b;
        }
        String g = com.aimi.android.common.auth.b.g();
        String str = "com.xunmeng.pinduoduo.moments.new.cache." + g;
        if (this.sourceFrom == 19) {
            str = "com.xunmeng.pinduoduo.moments.new.cache." + this.sourceFrom + "." + g;
        }
        PLog.logI("Timeline.MomentsFragment", "getMomentsCacheKey: userUid = " + g + ", cacheKey = " + str, "0");
        return str;
    }

    private void gk(Moment moment, Comment comment) {
        int storageType;
        if (com.android.efix.d.c(new Object[]{moment, comment}, this, w, false, 15700).f1422a) {
            return;
        }
        if (moment != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075hJ\u0005\u0007%s", "0", moment.getBroadcastSn());
        }
        this.cQ = moment;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075hK\u0005\u0007%s", "0", this.cQ);
        this.cR = comment;
        com.xunmeng.pinduoduo.social.common.view.switchpanel.l<Moment> lVar = this.fi;
        if (lVar != null) {
            if (moment == null) {
                storageType = 107;
            } else {
                storageType = moment.getStorageType();
            }
            lVar.n(storageType).i(com.xunmeng.pinduoduo.timeline.b.r.f(comment), moment);
        }
        EventTrackSafetyUtils.with(this).pageElSn(3664724).impr().track();
    }

    private void gl() {
        if (!com.android.efix.d.c(new Object[0], this, w, false, 15701).f1422a && !this.fj && this.fi == null) {
            this.fj = true;
            com.xunmeng.pinduoduo.social.common.view.switchpanel.l<Moment> c = com.xunmeng.pinduoduo.social.common.view.switchpanel.l.c(getContext());
            this.fi = c;
            if (c == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075hL", "0");
            } else {
                c.h(ImString.get(R.string.app_timeline_detail_comment_hint)).e(this.fk).g(new l.a(this) { // from class: com.xunmeng.pinduoduo.timeline.bg
                    private final MomentsFragment b;

                    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.l.a
                    public void a(List list) {
                        this.b.ad(list);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                }).f(new l.b(this) { // from class: com.xunmeng.pinduoduo.timeline.bh
                    private final MomentsFragment b;

                    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.l.b
                    public void a(String str, List list) {
                        this.b.cx(str, list);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                }).d(new com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.b(this) { // from class: com.xunmeng.pinduoduo.timeline.bi
                    private final MomentsFragment b;

                    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.b
                    public void a() {
                        this.b.aH();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gm */
    public void cx(String str, List<CommentPostcard> list) {
        if (com.android.efix.d.c(new Object[]{str, list}, this, w, false, 15702).f1422a) {
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        if (isEmpty && (list == null || list.isEmpty())) {
            return;
        }
        if (isEmpty) {
            str = ImString.get(R.string.app_timeline_comment_default_conversation);
        }
        this.cO.clear();
        if (list != null) {
            this.cO.addAll(list);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075bR", "0");
        R(str);
        com.xunmeng.pinduoduo.social.common.util.h.c(getActivity(), this.cQ).pageElSn(96130).click().track();
    }

    private void gn() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15704).f1422a) {
            return;
        }
        dc();
        if (i() && this.cK != null && this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).ao(SectionEvent.obtain("cell_action_com_bar_comment_arouse", this.cK.optInt("target_pos", -1), this.cK));
        }
    }

    private void go(Moment moment, Comment comment, int i) {
        String str;
        User user;
        String str2;
        if (com.android.efix.d.c(new Object[]{moment, comment, new Integer(i)}, this, w, false, 15705).f1422a) {
            return;
        }
        if (this.eb) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075if", "0");
            j();
            return;
        }
        if (comment != null) {
            User fromUser = comment.getFromUser();
            if (fromUser != null) {
                if (com.xunmeng.pinduoduo.timeline.extension.b.b.a(fromUser.getScid())) {
                    comment = null;
                    str = com.pushsdk.a.d;
                } else {
                    str = ImString.format(R.string.app_timeline_comment_relay_text, fromUser.getDisplayName());
                }
                EditText editText = this.dO;
                if (editText != null) {
                    editText.setHint(str);
                }
            } else {
                str = com.pushsdk.a.d;
            }
        } else {
            if (moment != null && (user = moment.getUser()) != null) {
                if (TextUtils.isEmpty(user.getDisplayName())) {
                    user.setDisplayName(ImString.get(R.string.im_default_nickname));
                }
                str = ImString.get(R.string.app_timeline_detail_comment_hint);
            } else {
                str = com.pushsdk.a.d;
            }
            EditText editText2 = this.dO;
            if (editText2 != null) {
                editText2.setHint(str);
            }
        }
        this.cO.clear();
        Pair pair = (Pair) com.xunmeng.pinduoduo.aop_defensor.l.h(this.cT, moment);
        if (pair != null && !TextUtils.isEmpty((CharSequence) pair.first)) {
            str2 = (String) pair.first;
        } else {
            str2 = com.pushsdk.a.d;
        }
        if (moment != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075iw\u0005\u0007%s\u0005\u0007%s", "0", moment.getBroadcastSn(), str2);
        }
        EditText editText3 = this.dO;
        if (editText3 != null) {
            editText3.setTag(R.id.pdd_res_0x7f0902b7, moment);
            this.dO.setTag(R.id.pdd_res_0x7f0902b4, Integer.valueOf(i));
            this.dO.setText(str2);
            this.dO.setSelection(com.xunmeng.pinduoduo.aop_defensor.l.m(str2));
            if (TextUtils.isEmpty(this.dO.getText())) {
                this.dO.setHint(str);
            }
        }
        if (pair != null) {
            List<CommentPostcard> list = (List) pair.second;
            if (list != null && !list.isEmpty()) {
                RecyclerView recyclerView = this.dP;
                if (recyclerView != null) {
                    recyclerView.setVisibility(0);
                }
                this.cO.addAll(list);
            } else {
                RecyclerView recyclerView2 = this.dP;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(8);
                }
            }
            com.xunmeng.pinduoduo.social.common.view.switchpanel.input.c cVar = this.dQ;
            if (cVar != null) {
                cVar.c(list);
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075iU\u0005\u0007%s", "0", list);
        } else {
            RecyclerView recyclerView3 = this.dP;
            if (recyclerView3 != null) {
                recyclerView3.setVisibility(8);
            }
        }
        fD();
        this.cQ = moment;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075hK\u0005\u0007%s", "0", this.cQ);
        this.cR = comment;
        BottomPanelContainer bottomPanelContainer = this.dN;
        if (bottomPanelContainer != null) {
            bottomPanelContainer.q(moment);
            this.dN.e();
            if (!this.ds) {
                this.dN.setVisibility(0);
            }
        }
        EditText editText4 = this.dO;
        if (editText4 != null) {
            editText4.setFocusable(true);
            this.dO.setFocusableInTouchMode(true);
            this.dO.requestFocus();
        }
        gp();
        EventTrackSafetyUtils.with(this).pageElSn(3664724).impr().track();
    }

    private void gp() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15706).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075j9\u0005\u0007%s", "0", Boolean.valueOf(this.eb));
        if (this.eb) {
            j();
        } else {
            gq();
        }
    }

    private void gq() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15707).f1422a) {
            return;
        }
        showSoftInputFromWindow(getActivity(), this.dO);
        if (this.dN != null && this.ds) {
            ThreadPool.getInstance().uiTaskDelayWithView(this.dN, ThreadBiz.PXQ, "MomentsFragment#showCommentBottom", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.bj

                /* renamed from: a  reason: collision with root package name */
                private final MomentsFragment f23015a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f23015a.aG();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23015a = this;
                }
            }, 100L);
        }
        this.ea = true;
        cX();
    }

    private void gr(MomentListData momentListData, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{momentListData, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, w, false, 15708).f1422a) {
            return;
        }
        if (z) {
            gi();
        }
        gh(gj(), momentListData, z2);
    }

    private void gs() {
        MomentsListResponse momentsListResponse;
        MomentListData momentListData;
        if (com.android.efix.d.c(new Object[0], this, w, false, 15716).f1422a) {
            return;
        }
        if (this.dx) {
            if (this.cG != 0 && (momentListData = ((MomentsPresenter) this.cF).getMomentListData()) != null) {
                momentListData.setUgcOutBeans(((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bo());
                momentListData.setTimelineAdditionList(((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aG());
                MomentsListResponse timelineData = momentListData.getTimelineData();
                if (timelineData != null) {
                    List<Moment> bj = ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bj();
                    ArrayList arrayList = new ArrayList(0);
                    if (bj != null && !bj.isEmpty()) {
                        if (com.xunmeng.pinduoduo.aop_defensor.l.u(bj) > com.xunmeng.pinduoduo.social.common.e.a.b.d()) {
                            bj = bj.subList(0, com.xunmeng.pinduoduo.social.common.e.a.b.d());
                        }
                        arrayList.addAll(bj);
                    }
                    if (com.xunmeng.pinduoduo.social.common.util.a.c(arrayList)) {
                        arrayList.addAll(((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).br());
                    }
                    timelineData.setMomentList(arrayList);
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075lc", "0");
                gr(momentListData, false, false);
            }
        } else if (this.cG != 0) {
            MomentListData momentListData2 = new MomentListData();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075lc", "0");
            momentListData2.setUgcOutBeans(((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bo());
            momentListData2.setTimelineAdditionList(((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aG());
            momentListData2.setHistoryCursor(this.el);
            momentListData2.setHistoryEntranceInfo(this.em);
            List<Moment> bj2 = ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bj();
            ArrayList arrayList2 = new ArrayList(0);
            if (bj2 != null && !bj2.isEmpty()) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(bj2) > com.xunmeng.pinduoduo.social.common.e.a.b.d()) {
                    bj2 = bj2.subList(0, com.xunmeng.pinduoduo.social.common.e.a.b.d());
                }
                arrayList2.addAll(bj2);
            }
            if (com.xunmeng.pinduoduo.social.common.util.a.c(arrayList2)) {
                arrayList2.addAll(((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).br());
            }
            if (!com.xunmeng.pinduoduo.social.common.util.a.c(arrayList2) && (momentsListResponse = this.dU) != null) {
                momentsListResponse.setMomentList(arrayList2);
                this.dU.setTimelineType(this.ei);
                this.dU.setCursor(this.eh);
                this.dU.setRecCursor(this.ej);
                this.dU.setRequestHot(this.ek);
                momentListData2.setTimelineData(this.dU);
            }
            gr(momentListData2, false, false);
        }
    }

    private void gt(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, w, false, 15727).f1422a) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091460);
        this.dP = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            this.dP.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.timeline.MomentsFragment.5

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f22863a;

                @Override // android.support.v7.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect rect, View view2, RecyclerView recyclerView2, RecyclerView.State state) {
                    int dip2px;
                    if (com.android.efix.d.c(new Object[]{rect, view2, recyclerView2, state}, this, f22863a, false, 15594).f1422a) {
                        return;
                    }
                    if (((RecyclerView.LayoutParams) view2.getLayoutParams()).getViewLayoutPosition() == com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(recyclerView2.getAdapter()).h(cp.f23095a).j(0)) - 1) {
                        dip2px = 0;
                    } else {
                        dip2px = ScreenUtil.dip2px(6.0f);
                    }
                    rect.set(0, 0, 0, dip2px);
                }
            });
            com.xunmeng.pinduoduo.social.common.view.switchpanel.input.c cVar = new com.xunmeng.pinduoduo.social.common.view.switchpanel.input.c();
            this.dQ = cVar;
            this.dP.setAdapter(cVar);
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f0918c0);
        this.eH = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        EditText editText = (EditText) view.findViewById(R.id.pdd_res_0x7f090624);
        this.dO = editText;
        if (editText != null) {
            editText.addTextChangedListener(this);
        }
        BottomPanelContainer bottomPanelContainer = (BottomPanelContainer) view.findViewById(R.id.pdd_res_0x7f090e25);
        this.dN = bottomPanelContainer;
        if (bottomPanelContainer != null) {
            bottomPanelContainer.setOnBottomPanelListener(this);
            this.dN.k(new BottomPanelContainer.b() { // from class: com.xunmeng.pinduoduo.timeline.MomentsFragment.6
                public static com.android.efix.a c;

                @Override // com.xunmeng.pinduoduo.social.common.view.BottomPanelContainer.b
                public void a(boolean z) {
                    if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 15596).f1422a || !MomentsFragment.this.i()) {
                        return;
                    }
                    MomentsFragment.this.eb = z;
                    if (!MomentsFragment.this.eb) {
                        if (MomentsFragment.this.dK.getVisibility() == 4) {
                            com.xunmeng.pinduoduo.aop_defensor.l.T(MomentsFragment.this.dK, 0);
                        }
                    } else if (MomentsFragment.this.dK.getVisibility() == 0) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(MomentsFragment.this.dK, 4);
                    }
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.BottomPanelContainer.b
                public void b(boolean z) {
                    if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 15599).f1422a) {
                        return;
                    }
                    MomentsFragment momentsFragment = MomentsFragment.this;
                    momentsFragment.gu(momentsFragment.dN, z);
                    MomentsFragment momentsFragment2 = MomentsFragment.this;
                    momentsFragment2.cU = momentsFragment2.dN.getTop() - MomentsFragment.this.dI.getBottom();
                }
            });
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075lO", "0");
            this.dN.setPanelVisibleListener(new BottomPanelContainer.c(this) { // from class: com.xunmeng.pinduoduo.timeline.bo
                private final MomentsFragment b;

                @Override // com.xunmeng.pinduoduo.social.common.view.BottomPanelContainer.c
                public void a(int i) {
                    this.b.az(i);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091b41);
        this.dM = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        fD();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gu(BottomPanelContainer bottomPanelContainer, boolean z) {
        if (com.android.efix.d.c(new Object[]{bottomPanelContainer, new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15728).f1422a) {
            return;
        }
        if (!z && bottomPanelContainer != null && !bottomPanelContainer.l()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075lP", "0");
        } else if (i() && bottomPanelContainer != null && al() != null) {
            if (z) {
                dc();
            }
            if (this.cK != null && this.cG != 0) {
                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).ao(SectionEvent.obtain("cell_action_com_bar_comment_arouse", this.cK.optInt("target_pos", -1), this.cK));
            }
        }
    }

    private void gv(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, w, false, 15729).f1422a) {
            return;
        }
        af(JSONFormatUtils.fromJson2List(jSONObject.optString("selected_friends"), StarFriendEntity.class), true);
        ActivityToastUtil.showActivityToast(getActivity(), ImString.get(R.string.app_timeline_star_friends_saved));
    }

    public void A(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15621).f1422a) {
            return;
        }
        fC();
        dc();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075b4", "0");
        j();
        this.dG.scrollToPosition(0);
        fy();
        if (z) {
            this.dG.manuallyPullRefresh();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void B(RecyclerView recyclerView, int i) {
        boolean z;
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i)}, this, w, false, 15623).f1422a) {
            return;
        }
        this.x = false;
        this.y = false;
        if (i == 1) {
            j();
        } else if (i == 0) {
            fs();
        }
        boolean z3 = this.x;
        if (z3 && !this.y) {
            z = true;
        } else {
            z = false;
        }
        this.dY = z;
        da daVar = this.dF;
        if (z3 && !this.y) {
            z2 = true;
        }
        daVar.b = z2;
    }

    public void C(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15627).f1422a) {
            return;
        }
        this.eT = com.xunmeng.pinduoduo.social.common.m.b.a().b(z);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    /* renamed from: D */
    public MomentsPresenter an() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15628);
        if (c.f1422a) {
            return (MomentsPresenter) c.b;
        }
        return new MomentsPresenter();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    /* renamed from: E */
    public com.xunmeng.pinduoduo.timeline.new_moments.a.g am() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15629);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.timeline.new_moments.a.g) c.b;
        }
        return new com.xunmeng.pinduoduo.timeline.new_moments.a.g(this);
    }

    public void F(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, w, false, 15635).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.util.e.e(getContext()).load(str).centerCrop().into(this.dH);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.BottomPanelContainer.a
    public void G_() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15710).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075jJ", "0");
        j();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void H(String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, w, false, 15732).f1422a && this.cG != 0 && i()) {
            dd.a(this.cG, ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).ag(), str, str2);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void I(RecyclerView recyclerView, int i, int i2) {
        if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, this, w, false, 15624).f1422a) {
            return;
        }
        ft(i2);
        com.xunmeng.pinduoduo.timeline.helper.a aVar = this.eY;
        if (aVar != null) {
            aVar.c(recyclerView);
        }
        if (this.dz && !this.dB && i2 > 0) {
            EventTrackSafetyUtils.trackEvent(this, EventWrapper.wrap(EventStat.Op.DOWN_SLIDE), new HashMap());
            this.dB = true;
        }
        if (!recyclerView.canScrollVertically(-1) && this.eE) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075bn", "0");
            this.eE = false;
            fy();
            this.dG.manuallyPullRefresh();
        }
    }

    public void K() {
        com.xunmeng.pinduoduo.timeline.helper.a aVar;
        if (!com.android.efix.d.c(new Object[0], this, w, false, 15647).f1422a && (aVar = this.eY) != null) {
            aVar.b();
        }
    }

    public void L(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15660).f1422a && !z) {
            showLoading(com.pushsdk.a.d, new String[0]);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void M(Moment moment, Comment comment, String str, String str2, List<ConversationInfo> list) {
        if (com.android.efix.d.c(new Object[]{moment, comment, str, str2, list}, this, w, false, 15638).f1422a) {
            return;
        }
        EditText editText = this.dO;
        if (editText != null) {
            editText.setText(com.pushsdk.a.d);
        }
        super.M(moment, comment, str, str2, list);
    }

    public void O(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, w, false, 15664).f1422a) {
            return;
        }
        this.eC = i;
        com.xunmeng.pinduoduo.timeline.badge.a.m().y(i);
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.bf
    public void P(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, w, false, 15667).f1422a && this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aA(list, true);
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bq();
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void Q(Map<String, String> map) {
        String str;
        JSONObject jSONObject;
        if (com.android.efix.d.c(new Object[]{map}, this, w, false, 15615).f1422a) {
            return;
        }
        map.putAll(this.dV);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "source_from", String.valueOf(this.sourceFrom));
        if (this.sourceFrom == 6) {
            str = "true";
        } else {
            str = "false";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "enter_from_home", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "is_manufacture_scene", String.valueOf(this.ey));
        int i = this.eO;
        if (-1 != i) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "entrance_source", String.valueOf(i));
        }
        JSONObject jSONObject2 = this.eL;
        if (jSONObject2 != null && jSONObject2.has("mission_token")) {
            String optString = this.eL.optString("mission_token");
            if (!TextUtils.isEmpty(optString)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "mission_token", optString);
            }
            this.eL.remove("mission_token");
        }
        if (6 == this.sourceFrom && (jSONObject = this.eL) != null && jSONObject.has("top_rec_frnd")) {
            String optString2 = this.eL.optString("top_rec_frnd");
            if (!TextUtils.isEmpty(optString2)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "top_rec_frnd", optString2);
            }
            this.eL.remove("top_rec_frnd");
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void R(String str) {
        int e;
        if (com.android.efix.d.c(new Object[]{str}, this, w, false, 15640).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.helper.e.c().d(getContext(), this.cQ);
        aq(this.cQ);
        if (com.xunmeng.pinduoduo.social.common.comment.e.a()) {
            Moment moment = this.cQ;
            Comment comment = this.cR;
            List<CommentPostcard> list = this.cO;
            if (this.dt) {
                e = this.fh;
            } else {
                e = com.xunmeng.pinduoduo.timeline.b.r.e(this.dO);
            }
            com.xunmeng.pinduoduo.social.common.comment.e.c(getContext(), com.xunmeng.pinduoduo.social.common.comment.aa.a(moment, comment, str, list, 0, e), new AnonymousClass9());
            return;
        }
        com.xunmeng.pinduoduo.timeline.b.r.b(this, this.cQ, this.cR, str, this.cO, cW(), this.cP, com.xunmeng.pinduoduo.timeline.b.r.e(this.dO), this.fn);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void S() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15645).f1422a) {
            return;
        }
        j();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075c5", "0");
        if (i()) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).f(ck.b);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void T(CommentPostcard commentPostcard) {
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.c cVar;
        RecyclerView recyclerView;
        if (com.android.efix.d.c(new Object[]{commentPostcard}, this, w, false, 15637).f1422a) {
            return;
        }
        if (this.cO.remove(commentPostcard) && (cVar = this.dQ) != null) {
            cVar.c(this.cO);
            if (this.cO.isEmpty() && (recyclerView = this.dP) != null) {
                recyclerView.setVisibility(8);
            }
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.l<Moment> lVar = this.fi;
        if (lVar != null) {
            lVar.m(commentPostcard);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.bf
    public void U(List<UgcEntity> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, w, false, 15668).f1422a && i() && this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bV(list);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.bf
    public void V(final List<UgcOutBean> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, w, false, 15669).f1422a) {
            return;
        }
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, list) { // from class: com.xunmeng.pinduoduo.timeline.an
            private final MomentsFragment b;
            private final List c;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.bb(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = list;
            }
        }).c("Timeline.MomentsFragment");
    }

    public void Y() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15688).f1422a) {
            return;
        }
        this.dZ = true;
        onPullRefresh();
    }

    public void Z() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15689).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.eZ).f(av.b);
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public void a() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15613).f1422a) {
            return;
        }
        this.cL.start(getLifecycle(), this.dG, this.cM).addTipManager(new ClickGuideTipManager(new com.xunmeng.pinduoduo.timeline.guidance.b.d())).addTipManager(new MomentsRedEnvelopeTipManager(new com.xunmeng.pinduoduo.timeline.guidance.b.c())).addTipManager(new StarFriendAttachAvatarTipManager(new com.xunmeng.pinduoduo.timeline.guidance.b.g())).addTipManager(new com.xunmeng.pinduoduo.timeline.guidance.base.r() { // from class: com.xunmeng.pinduoduo.timeline.MomentsFragment.7

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f22864a;

            @Override // com.xunmeng.pinduoduo.timeline.guidance.base.r
            public AbstractTipManager<?> b() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f22864a, false, 15598);
                if (c.f1422a) {
                    return (AbstractTipManager) c.b;
                }
                return new MedalInteractiveTipManager(new com.xunmeng.pinduoduo.timeline.guidance.b.b());
            }

            @Override // com.xunmeng.pinduoduo.timeline.guidance.base.r
            public boolean c() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f22864a, false, 15601);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return MomentsFragment.this.fc != 0;
            }
        }).addTipManager(new com.xunmeng.pinduoduo.timeline.guidance.base.r() { // from class: com.xunmeng.pinduoduo.timeline.MomentsFragment.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f22860a;

            @Override // com.xunmeng.pinduoduo.timeline.guidance.base.r
            public AbstractTipManager<?> b() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f22860a, false, 15591);
                if (c.f1422a) {
                    return (AbstractTipManager) c.b;
                }
                return new MomentsUgcLikeEnterTLTipManager(new com.xunmeng.pinduoduo.timeline.guidance.b.a());
            }

            @Override // com.xunmeng.pinduoduo.timeline.guidance.base.r
            public boolean c() {
                return true;
            }
        }).end();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.cL.getTipManager(MedalInteractiveTipManager.class.getCanonicalName())).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.ag
            private final MomentsFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.bp((AbstractTipManager) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aI(Moment moment, Comment comment, int i, ViewStub viewStub, View view) {
        this.dS = true;
        gt(view);
        go(moment, comment, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aJ(com.xunmeng.pinduoduo.amui.cache.a aVar) {
        aVar.d(3).l(gj());
    }

    public boolean aa() {
        boolean z;
        boolean z2;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15692);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.dx) {
            return ((MomentsPresenter) this.cF).hasMoreMoments();
        }
        int i = this.ei;
        if (i == 3) {
            if (this.ej == null && this.ek) {
                z2 = false;
            } else {
                z2 = true;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075gA\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z2), Integer.valueOf(this.ei), this.ej, Boolean.valueOf(this.ek));
            return z2;
        } else if (i == 2) {
            if (this.ej != null) {
                z = true;
            } else {
                z = false;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075gN\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Boolean.valueOf(z), Integer.valueOf(this.ei), this.ej);
            return z;
        } else {
            boolean z3 = !TextUtils.isEmpty(this.eh);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075h9\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Boolean.valueOf(z3), Integer.valueOf(this.ei), this.eh);
            return z3;
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.bf
    public void ab() {
        Moment bh;
        if (!com.android.efix.d.c(new Object[0], this, w, false, 15693).f1422a && this.cG != 0 && (bh = ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bh()) != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ha\u0005\u0007%s", "0", bh.toString());
            long timestamp = bh.getTimestamp();
            long b = di.b();
            Object[] objArr = new Object[3];
            objArr[0] = Long.valueOf(timestamp);
            objArr[1] = Long.valueOf(b);
            objArr[2] = Boolean.valueOf(timestamp > b);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075hp\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr);
            if (timestamp > b) {
                di.c(timestamp);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.bf
    public void ac(MomentListData momentListData) {
        if (!com.android.efix.d.c(new Object[]{momentListData}, this, w, false, 15698).f1422a && momentListData != null) {
            this.dT = momentListData;
            this.dU = momentListData.getTimelineData();
            gr(momentListData, true, true);
        }
    }

    public void ad(List<CommentPostcard> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, w, false, 15703).f1422a) {
            return;
        }
        EventTrackSafetyUtils.with(getContext()).pageElSn(3664724).click().track();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) >= this.cS) {
            ToastUtil.showCustomToast(ImString.format(R.string.app_timeline_comment_goods_mall_selected_limit_v2, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list))));
        } else {
            com.xunmeng.pinduoduo.timeline.b.ar.a(this, this.cO);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.bf
    public void ae(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15718).f1422a && i() && z) {
            gd(1000L);
        }
    }

    public void af(List<StarFriendEntity> list, boolean z) {
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15720).f1422a) {
            return;
        }
        PLog.logI("Timeline.MomentsFragment", "batchAddOrRemoveFriends:isAdd=" + z, "0");
        if (i() && list != null && !list.isEmpty()) {
            com.xunmeng.pinduoduo.social.common.star_friend.d.g(getTag(), z, list, null);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(final Editable editable) {
        if (com.android.efix.d.c(new Object[]{editable}, this, w, false, 15711).f1422a) {
            return;
        }
        fD();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.dO).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, editable) { // from class: com.xunmeng.pinduoduo.timeline.bk
            private final MomentsFragment b;
            private final Editable c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.aF(this.c, (EditText) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = editable;
            }
        });
    }

    public void ag(String str, int i) {
        TimelineInternalService timelineInternalService;
        if (!com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, w, false, 15721).f1422a && (timelineInternalService = this.eW) != null) {
            timelineInternalService.batchQueryRecFriend(getContext(), getListId(), str, i, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.bl

                /* renamed from: a  reason: collision with root package name */
                private final MomentsFragment f23016a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f23016a.aB((LittleFriendRecData) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23016a = this;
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
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.b
    public void ah() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15722).f1422a || !i()) {
            return;
        }
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.bm
            private final MomentsFragment b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.aA();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("Timeline.MomentsFragment");
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void ai(com.xunmeng.pinduoduo.social.common.star_friend.a.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, w, false, 15730).f1422a) {
            return;
        }
        super.ai(bVar);
        if (this.cG != 0 && i()) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bJ();
        }
    }

    public void aj(JSONObject jSONObject, Map<Integer, Integer> map, boolean z) {
        JsonObject jsonObject;
        if (!com.android.efix.d.c(new Object[]{jSONObject, map, new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15723).f1422a && this.cF != 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075lr\u0005\u0007%s", "0", Boolean.valueOf(z));
            if (!z && (jsonObject = this.eM) != null) {
                try {
                    jSONObject.put("extra_params", com.xunmeng.pinduoduo.aop_defensor.k.a(jsonObject.toString()));
                } catch (JSONException e) {
                    PLog.e("Timeline.MomentsFragment", "requestAdditionModuleExtraData", e);
                }
            }
            ((MomentsPresenter) this.cF).requestAdditionModuleExtraData(getContext(), jSONObject, map, z);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.bf
    public void ak(List<MomentAdditionModuleData> list, List<MomentAdditionABTriggerData> list2, Map<Integer, Integer> map, boolean z) {
        if (!com.android.efix.d.c(new Object[]{list, list2, map, new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15724).f1422a && this.cG != 0) {
            PLog.logI("Timeline.MomentsFragment", "onAdditionModuleExtraDataFetched moduleDataList = " + list + ", abTriggerDataList = " + list2 + ", isDelayRequestScene = " + z, "0");
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bF(list, list2, map, z);
        }
    }

    public void ao(Set<String> set) {
        if (!com.android.efix.d.c(new Object[]{set}, this, w, false, 15725).f1422a && this.cF != 0) {
            PLog.logI("Timeline.MomentsFragment", "requestTemplateInfoList templateNameList.size = " + set.size(), "0");
            ((MomentsPresenter) this.cF).requestTemplateInfoList(getContext(), this.pageSn, set);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.bf
    public void ap(List<MomentTemplateInfo> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, w, false, 15726).f1422a && this.cG != 0) {
            PLog.logI("Timeline.MomentsFragment", "onTemplateInfoListFetched templateInfoList.size = " + com.xunmeng.pinduoduo.aop_defensor.l.u(list), "0");
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bH(list);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void aq(Moment moment) {
        if (!com.android.efix.d.c(new Object[]{moment}, this, w, false, 15731).f1422a && i() && moment != null && this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bR(moment.getBroadcastSn());
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.b
    public JsonObject as() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15734);
        if (c.f1422a) {
            return (JsonObject) c.b;
        }
        if (this.dx) {
            return ((MomentsPresenter) this.cF).getHistoryCursor();
        }
        return this.el;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.b
    public HistoryEntranceInfo at() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15735);
        if (c.f1422a) {
            return (HistoryEntranceInfo) c.b;
        }
        if (this.dx) {
            return ((MomentsPresenter) this.cF).getHistoryEntranceInfo();
        }
        return this.em;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.b
    public boolean au() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15736);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.dx) {
            return ((MomentsPresenter) this.cF).isRequestHot();
        }
        return this.ek;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.c.b
    public List<User> av() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15737);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.dx) {
            return ((MomentsPresenter) this.cF).getFriendSendList();
        }
        return this.en;
    }

    public void aw(final int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, w, false, 15738).f1422a) {
            return;
        }
        PLog.logI("Timeline.MomentsFragment", "queryRpAssistantModule moduleType = " + i, "0");
        if (this.eW != null) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getContext()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, i) { // from class: com.xunmeng.pinduoduo.timeline.bp
                private final MomentsFragment b;
                private final int c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.ax(this.c, (Context) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = i;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bd(ArrayList arrayList) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075os\u0005\u0007%s", "0", arrayList);
        Iterator W = com.xunmeng.pinduoduo.aop_defensor.l.W(arrayList);
        while (W.hasNext()) {
            WorkSpec workSpec = (WorkSpec) W.next();
            if (workSpec != null && !TextUtils.isEmpty(workSpec.input)) {
                try {
                    CommentWorkInfo commentWorkInfo = (CommentWorkInfo) JSONFormatUtils.fromJson(new JSONObject(workSpec.input).optString("params"), CommentWorkInfo.class);
                    if (commentWorkInfo != null && (TextUtils.isEmpty(commentWorkInfo.getScid()) || commentWorkInfo.getTimestamp() == 0)) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075oX\u0005\u0007%s\u0005\u0007%s", "0", commentWorkInfo.getScid(), Long.valueOf(commentWorkInfo.getTimestamp()));
                        W.remove();
                        if (!TextUtils.isEmpty(workSpec.id)) {
                            this.cP.a(workSpec.id);
                        }
                    }
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075oP", "0");
            }
        }
        this.dF.U(arrayList);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cA() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15742);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.popup.page.b.c(this);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void cB(Map map) {
        if (com.android.efix.d.c(new Object[]{map}, this, w, false, 15743).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.popup.page.b.d(this, map);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public PopupLoadResult cC(PopupInfoModel popupInfoModel) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{popupInfoModel}, this, w, false, 15744);
        if (c.f1422a) {
            return (PopupLoadResult) c.b;
        }
        return com.xunmeng.pinduoduo.popup.page.b.e(this, popupInfoModel);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cz() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15655);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.eR) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cW", "0");
            this.eR = false;
            return false;
        } else if (this.er) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cX", "0");
            return false;
        } else if (this.ex) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cY", "0");
            this.ex = false;
            return false;
        } else {
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public void d(View view) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{view}, this, w, false, 15630).f1422a) {
            return;
        }
        this.eW = new TimelineInternalServiceImpl();
        com.xunmeng.pinduoduo.social.common.n.a.d().e();
        fp(this);
        C(false);
        this.eG = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).h(bc.f23006a).h(bn.f23017a).j(false));
        ViewStub viewStub = (ViewStub) view.findViewById(R.id.pdd_res_0x7f090ebb);
        if (viewStub != null) {
            this.fg = new com.xunmeng.pinduoduo.timeline.view.a.a(viewStub);
        }
        this.dL = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0907c7);
        RefreshRecyclerView refreshRecyclerView = (RefreshRecyclerView) view.findViewById(R.id.pdd_res_0x7f09122b);
        this.dG = refreshRecyclerView;
        refreshRecyclerView.setRecyclerViewBizType("timeline");
        this.cM = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09077e);
        RefreshRecyclerView refreshRecyclerView2 = this.dG;
        if (refreshRecyclerView2 != null) {
            refreshRecyclerView2.setTag(R.id.pdd_res_0x7f0902b8, this.cM);
            this.dG.setItemViewCacheSize(5);
        }
        fv();
        View findViewById = view.findViewById(R.id.pdd_res_0x7f0906df);
        this.dK = findViewById;
        findViewById.setOnClickListener(this);
        this.eZ = new com.xunmeng.pinduoduo.social.common.util.bz(this.dG, (MomentsRefreshTipView) view.findViewById(R.id.pdd_res_0x7f090f39), this);
        fu(view);
        fx(view);
        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).setPreLoading(true);
        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).setPreLoadingOffset(this.dE);
        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).setOnBindListener(this);
        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).setOnLoadMoreListener(this);
        this.dG.setAdapter(this.cG);
        UnSafetyScrollLinearLayoutManager unSafetyScrollLinearLayoutManager = new UnSafetyScrollLinearLayoutManager(getContext());
        unSafetyScrollLinearLayoutManager.setInitialPrefetchItemCount(4);
        unSafetyScrollLinearLayoutManager.setItemPrefetchEnabled(true);
        this.dG.setLayoutManager(unSafetyScrollLinearLayoutManager);
        this.dG.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.timeline.by

            /* renamed from: a  reason: collision with root package name */
            private final MomentsFragment f23023a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f23023a.bm(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23023a = this;
            }
        });
        this.dG.setOnRefreshListener(this);
        this.dG.setLoadWhenScrollSlow(false);
        this.dG.setItemAnimator(null);
        this.dG.addOnScrollListener(this.cN);
        RecyclerViewTrackableManager recyclerViewTrackableManager = new RecyclerViewTrackableManager(this.dG, this.cG, (ITrack) this.cG);
        recyclerViewTrackableManager.setTrackEndEnabled(true);
        this.fa = new ImpressionTracker(recyclerViewTrackableManager);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.findViewById(R.id.pdd_res_0x7f09011d).getLayoutParams();
        if (!com.xunmeng.pinduoduo.basekit.c.e.c(getActivity())) {
            i = BarUtils.l(getActivity());
        }
        int dip2px = ScreenUtil.dip2px(44.0f);
        if (this.eG) {
            dip2px += i;
        }
        layoutParams.topMargin = dip2px;
        this.dR = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e6e);
        if (this.eY == null && this.cG != 0) {
            this.eY = new com.xunmeng.pinduoduo.timeline.helper.a((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG);
        }
        if (this.dt) {
            this.fk = new KeyboardMonitor(getContext());
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public void g(final Moment moment, final Comment comment, final int i, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{moment, comment, new Integer(i), jSONObject}, this, w, false, 15699).f1422a) {
            return;
        }
        this.cK = jSONObject;
        this.fh = i;
        if (this.dt) {
            gl();
            gk(moment, comment);
        } else if (!this.dS) {
            ViewStub viewStub = this.dR;
            if (viewStub != null) {
                viewStub.setOnInflateListener(new ViewStub.OnInflateListener(this, moment, comment, i) { // from class: com.xunmeng.pinduoduo.timeline.bf

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsFragment f23008a;
                    private final Moment b;
                    private final Comment c;
                    private final int d;

                    @Override // android.view.ViewStub.OnInflateListener
                    public void onInflate(ViewStub viewStub2, View view) {
                        this.f23008a.aI(this.b, this.c, this.d, viewStub2, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f23008a = this;
                        this.b = moment;
                        this.c = comment;
                        this.d = i;
                    }
                });
                this.dR.inflate();
            }
        } else {
            go(moment, comment, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public void h(android.content.res.Configuration configuration) {
        if (!com.android.efix.d.c(new Object[]{configuration}, this, w, false, 15614).f1422a && i() && this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).a();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void hideLoading() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15661).f1422a) {
            return;
        }
        super.hideLoading();
        com.xunmeng.pinduoduo.timeline.view.a.a aVar = this.fg;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.d
    public void j() {
        FragmentActivity activity;
        Window window;
        if (com.android.efix.d.c(new Object[0], this, w, false, 15646).f1422a) {
            return;
        }
        if (i() && (activity = getActivity()) != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(18);
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.l<Moment> lVar = this.fi;
        if (lVar != null) {
            lVar.j();
        }
        hideSoftInputFromWindow(getContext(), this.dO);
        BottomPanelContainer bottomPanelContainer = this.dN;
        if (bottomPanelContainer != null) {
            bottomPanelContainer.setVisibility(8);
        }
        EditText editText = this.dO;
        if (editText == null) {
            return;
        }
        String obj = editText.getText().toString();
        if (this.cQ != null) {
            ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(this.cO));
            arrayList.addAll(this.cO);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.cT, this.cQ, new Pair(obj, arrayList));
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075co\u0005\u0007%s\u0005\u0007%s", "0", this.cQ.getBroadcastSn(), obj);
        }
        if (AbTest.instance().isFlowControl("ab_timeline_reset_comment_data_of_task_5670", true)) {
            db();
        }
        fD();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public void k(Moment moment, String str, int i, int i2) {
        if (com.android.efix.d.c(new Object[]{moment, str, new Integer(i), new Integer(i2)}, this, w, false, 15641).f1422a || moment == null) {
            return;
        }
        if (com.xunmeng.pinduoduo.social.common.comment.e.a()) {
            com.xunmeng.pinduoduo.social.common.comment.e.c(getContext(), com.xunmeng.pinduoduo.social.common.comment.aa.a(moment, null, str, null, i, i2), new AnonymousClass10(moment));
            return;
        }
        cX();
        com.xunmeng.pinduoduo.timeline.b.r.c(this, moment, null, str, Collections.emptyList(), cW(), this.cP, i, i2, this.fn);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public void m(Object obj) {
        Pair<Integer, Moment> bw;
        if (!com.android.efix.d.c(new Object[]{obj}, this, w, false, 15719).f1422a && obj != null && (obj instanceof String)) {
            String str = (String) obj;
            if (!TextUtils.isEmpty(str) && (bw = ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bw(str)) != null && com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) bw.first) >= 0) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) bw.first);
                if (this.fb == null) {
                    this.fb = new com.xunmeng.pinduoduo.timeline.b.bd();
                }
                this.fb.f(this.dG, b, true);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment, com.xunmeng.pinduoduo.social.common.apm.TimelineLifecycleFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, w, false, 15649).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075cC", "0");
        fE();
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, w, false, 15712).f1422a) {
            return;
        }
        PLog.logI("Timeline.MomentsFragment", "onActivityResult " + i, "0");
        if (i != 1065) {
            if (i != 1083) {
                if (i != 9527) {
                    super.onActivityResult(i, i2, intent);
                    return;
                }
                this.es = true;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075ki", "0");
                this.er = false;
                this.cL.setCanScanList(true);
            } else if (intent == null) {
            } else {
                String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "moments_comment_selected_postcard");
                if (!TextUtils.isEmpty(f)) {
                    CommentPostcard commentPostcard = (CommentPostcard) JSONFormatUtils.fromJson(f, CommentPostcard.class);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075k5\u0005\u0007%s", "0", commentPostcard);
                    if (!this.cO.contains(commentPostcard)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.C(this.cO, 0, commentPostcard);
                        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.c cVar = this.dQ;
                        if (cVar != null) {
                            cVar.c(this.cO);
                        }
                        RecyclerView recyclerView = this.dP;
                        if (recyclerView != null) {
                            recyclerView.setVisibility(0);
                        }
                        fD();
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075kh\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.cO)));
                        com.xunmeng.pinduoduo.social.common.view.switchpanel.l<Moment> lVar = this.fi;
                        if (lVar != null) {
                            lVar.l(commentPostcard);
                        }
                    }
                }
            }
        } else if (!i()) {
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075jK", "0");
            gb(0L);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, w, false, 15610).f1422a) {
            return;
        }
        super.onAttach(context);
        getLifecycle().a(new MomentsLifeCycleController(this));
        com.aimi.android.common.g.c.h(this.fm);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15644).f1422a) {
            return;
        }
        super.onBecomeVisible(z);
        if (z) {
            this.fa.startTracking();
        } else {
            this.fa.stopTracking();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
        if (com.android.efix.d.c(new Object[]{adapter, new Integer(i)}, this, w, false, 15684).f1422a) {
            return;
        }
        if (i > 70 && !this.eb) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.dK, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.dK, 8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, w, false, 15639).f1422a || com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090dd7) {
            S();
        } else if (id == R.id.pdd_res_0x7f0906df) {
            fr();
        } else if (id == R.id.pdd_res_0x7f091b41) {
            EditText editText = this.dO;
            if (editText == null) {
                return;
            }
            String l = com.xunmeng.pinduoduo.aop_defensor.l.l(editText.getText().toString());
            boolean isEmpty = TextUtils.isEmpty(l);
            if (isEmpty && this.cO.isEmpty()) {
                return;
            }
            if (isEmpty) {
                l = ImString.get(R.string.app_timeline_comment_default_conversation);
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075bR", "0");
            R(l);
            com.xunmeng.pinduoduo.social.common.util.h.c(getActivity(), this.cQ).pageElSn(96130).click().track();
        } else if (id == R.id.pdd_res_0x7f0918c0) {
            N();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.BaseTimelineFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15715).f1422a) {
            return;
        }
        super.onDestroy();
        com.xunmeng.pinduoduo.social.common.n.a.d().h();
        fT();
        if (this.dX) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kF", "0");
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kG", "0");
            if (this.dw) {
                com.xunmeng.pinduoduo.timeline.k.a.c();
            } else {
                com.xunmeng.pinduoduo.timeline.b.aw.r(0, 6);
            }
            gs();
        }
        fw();
        com.aimi.android.common.g.c.i(this.fm);
        da.z().M();
        com.xunmeng.pinduoduo.rich.e.g();
        if (this.dv) {
            this.dF.g = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        }
        if (this.cG != 0 && this.eC == 2) {
            if (this.dx) {
                this.dF.h = ((MomentsPresenter) this.cF).getMomentListData();
                this.dF.Q(((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).ag());
                this.dF.O(((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aF());
                this.dF.s = 2;
                this.dF.S(((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bo());
            } else {
                this.dF.j = this.eg;
                this.dF.k = this.ef;
                this.dF.l = this.eh;
                this.dF.m = this.ei;
                this.dF.n = this.ej;
                this.dF.o = this.ek;
                this.dF.p = this.el;
                this.dF.q = this.em;
                this.dF.O(((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aF());
                this.dF.i = this.dU;
                da daVar = this.dF;
                daVar.C(daVar.E(), ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).ag());
                this.dF.r = ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).getHasMorePage();
                this.dF.s = 2;
                this.dF.L(this.en);
                this.dF.t = this.eo;
                this.dF.S(((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bo());
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kT\u0005\u0007%s", "0", this.dF);
        }
        BottomPanelContainer bottomPanelContainer = this.dN;
        if (bottomPanelContainer != null) {
            bottomPanelContainer.o();
        }
        Z();
        if (com.xunmeng.pinduoduo.social.common.star_friend.a.c().f22107a) {
            com.xunmeng.pinduoduo.social.common.star_friend.a.c().h(3);
            com.xunmeng.pinduoduo.social.common.star_friend.a.c().e(false);
        }
        com.xunmeng.pinduoduo.social.common.m.d.c().f21856a = TimeStamp.getRealLocalTimeV2();
        da.z().x = false;
        da.z().y = false;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15690).f1422a) {
            return;
        }
        boolean aa = aa();
        if (this.dx) {
            if (aa()) {
                ((MomentsPresenter) this.cF).loadMoreMoments(getContext());
            } else {
                this.ep = true;
            }
        } else if (aa) {
            int i = this.ei;
            if (i == 3) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075fJ\u0005\u0007%s\u0005\u0007%s", "0", this.ej, Boolean.valueOf(this.ek));
                if (this.ej != null && !this.ek) {
                    ((MomentsPresenter) this.cF).requestRecMomentListV2(getContext(), this.ej, false);
                    return;
                }
                int gf = gf();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075g3\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(gf), Boolean.valueOf(this.eo));
                if (gf == 4 && !this.eo) {
                    fZ();
                } else {
                    ((MomentsPresenter) this.cF).requestRecMallMomentList(getContext(), this.ej, gf, false);
                }
            } else if (i == 2) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075gi\u0005\u0007%s", "0", this.ej);
                if (this.ej != null) {
                    ((MomentsPresenter) this.cF).requestRecMomentList(getContext(), this.ej, false);
                }
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075gj\u0005\u0007%s", "0", this.eh);
                ((MomentsPresenter) this.cF).requestMomentList(getContext(), this.ef, this.eh, this.eg, this.dA, false);
            }
        } else {
            this.ep = true;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, w, false, 15740).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.onPassivePullRefresh(this, i);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15713).f1422a) {
            return;
        }
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null && activity.isFinishing()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kD", "0");
            if (this.dw) {
                com.xunmeng.pinduoduo.timeline.k.a.c();
            } else {
                com.xunmeng.pinduoduo.timeline.b.aw.r(0, 6);
            }
            if (this.eB) {
                this.eB = false;
                com.xunmeng.pinduoduo.timeline.k.a.a(getPassThroughContext(), getReferPageContext());
            }
            if (this.cG != 0) {
                com.xunmeng.pinduoduo.social.common.util.ak.a(getContext(), ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).c());
            }
            this.dX = true;
            gs();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075kE", "0");
        this.dX = false;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    @Deprecated
    public void onPullRefresh() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15685).f1422a) {
            return;
        }
        PLog.logI("Timeline.MomentsFragment", "onPullRefresh isOnPullRefreshPassively = " + this.dZ, "0");
        if (this.dZ) {
            this.dZ = false;
            fN();
            return;
        }
        fC();
        this.dG.setFirstEnterMoments(false);
        Z();
        if (!this.dv) {
            this.dF.g = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        }
        fK(2);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15709).f1422a) {
            return;
        }
        super.onResume();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ju", "0");
        com.xunmeng.pinduoduo.social.common.apm.f.b().d();
        long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        if (c - this.eU > SocialConsts.b) {
            com.xunmeng.pinduoduo.timeline.badge.a.m().r();
            this.eU = c;
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15683).f1422a) {
            return;
        }
        fG();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onSlide(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, w, false, 15682).f1422a) {
            return;
        }
        super.onSlide(i);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15617).f1422a) {
            return;
        }
        super.onStart();
        if (this.eI && i() && this.cG != 0) {
            this.eI = false;
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).D();
        }
        fQ(false);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15714).f1422a) {
            return;
        }
        super.onStop();
        dk.e(getActivity());
        com.xunmeng.pinduoduo.social.common.apm.f.b().e();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15741).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public int t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15733);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.dx) {
            return ((MomentsPresenter) this.cF).getTimelineType();
        }
        return this.ei;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, w, false, 15739).f1422a) {
            return;
        }
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void z() {
        BottomPanelContainer bottomPanelContainer;
        if (!com.android.efix.d.c(new Object[0], this, w, false, 15619).f1422a && (bottomPanelContainer = this.dN) != null) {
            bottomPanelContainer.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void aM(com.xunmeng.pinduoduo.amui.cache.a aVar, String str, com.xunmeng.pinduoduo.bolts.b bVar, MomentListData momentListData) {
        boolean z;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075mF", "0");
        aVar.e(str, (String) bVar.l());
        MomentsListResponse timelineData = momentListData.getTimelineData();
        if (timelineData != null) {
            z = !timelineData.getMomentList().isEmpty();
        } else {
            z = false;
        }
        di.h(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean bo(com.xunmeng.pinduoduo.timeline.new_moments.d.ag agVar) {
        com.xunmeng.pinduoduo.timeline.new_moments.d.ci ciVar;
        LittleFriendRecData littleFriendRecData;
        if ((agVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ci) && (littleFriendRecData = (ciVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ci) agVar).p) != null && !littleFriendRecData.getFriendInfoList().isEmpty()) {
            littleFriendRecData.setShowAnimator(true);
            littleFriendRecData.setTopModule(true);
            littleFriendRecData.setShowScene(3);
            ciVar.C(3);
            return true;
        }
        return false;
    }

    private void fS(MomentsListResponse momentsListResponse, int i) {
        int i2;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{momentsListResponse, new Integer(i)}, this, w, false, 15672).f1422a) {
            return;
        }
        PLog.logI("Timeline.MomentsFragment", "normalConsumer: dataLoadType = " + i, "0");
        String lastScid = momentsListResponse.getLastScid();
        List<Moment> momentList = momentsListResponse.getMomentList();
        List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> momentSectionModels = momentsListResponse.getMomentSectionModels();
        long lastTimestamp = momentsListResponse.getLastTimestamp();
        String cursor = momentsListResponse.getCursor();
        int timelineType = momentsListResponse.getTimelineType();
        JsonObject recCursor = momentsListResponse.getRecCursor();
        boolean isRequestHot = momentsListResponse.isRequestHot();
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4 && this.cG != 0) {
                        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).stopLoadingMore(false);
                        return;
                    }
                    return;
                }
                this.ef = lastTimestamp;
                this.eg = lastScid;
                this.eh = cursor;
                this.ei = timelineType;
                this.ej = recCursor;
                this.ek = isRequestHot;
                boolean aa = aa();
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(momentList) > 0) {
                    if (this.cG != 0) {
                        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).setHasMorePage(aa);
                        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aL(momentSectionModels, false);
                        if (aa && com.xunmeng.pinduoduo.aop_defensor.l.u(((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).ag()) < this.dA && (i2 = this.dD) < this.dC) {
                            this.dD = i2 + 1;
                            PLog.logI("Timeline.MomentsFragment", "retryLoadMore, moments.size = " + com.xunmeng.pinduoduo.aop_defensor.l.u(momentList), "0");
                            onLoadMore();
                        }
                    }
                    z = true;
                } else {
                    if (aa) {
                        int i3 = this.dD;
                        if (i3 < this.dC) {
                            this.dD = i3 + 1;
                            PLog.logI("Timeline.MomentsFragment", "retryLoadMore, moments.size = " + com.xunmeng.pinduoduo.aop_defensor.l.u(momentList), "0");
                            onLoadMore();
                        }
                    } else if (this.cG != 0) {
                        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).setHasMorePage(false);
                        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aL(momentSectionModels, false);
                    }
                    z = true;
                }
                if (this.cG != 0 && z) {
                    ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).stopLoadingMore(true);
                }
                if (!aa) {
                    fX();
                    return;
                }
                return;
            }
            this.dG.stopRefresh();
            return;
        }
        this.ec = true;
        this.ef = lastTimestamp;
        this.eg = lastScid;
        this.eh = cursor;
        this.ei = timelineType;
        this.ej = recCursor;
        this.ek = isRequestHot;
        fW(momentsListResponse.getNewTimelineInfo());
        this.dG.stopRefresh();
        if (!this.ey && this.cF != 0) {
            ((MomentsPresenter) this.cF).markMomentsUnread();
        }
        boolean aa2 = aa();
        if (this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).setHasMorePage(aa2);
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aK(momentSectionModels, true, "api_request");
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aP();
        }
        if (aa2 && (com.xunmeng.pinduoduo.aop_defensor.l.u(momentList) < this.dA || this.ep)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076ii", "0");
            this.ep = false;
            onLoadMore();
        }
        if (!aa2) {
            fX();
        }
        gb(2000L);
        fV();
    }

    private void fz(int i, int i2, int i3, String str) {
        this.dF.c = i;
        this.dF.d = i2;
        this.dF.e = i3;
        this.dF.f = str;
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.bf
    public void X(MomentsListResponse momentsListResponse, boolean z, boolean z2, int i) {
        boolean z3;
        if (com.android.efix.d.c(new Object[]{momentsListResponse, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Integer(i)}, this, w, false, 15670).f1422a || !i()) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.manager.p.b().e();
        this.eD = 0;
        if (momentsListResponse == null && !this.ed && !this.ec && i == 2 && !z) {
            z3 = true;
        } else {
            z3 = false;
        }
        PLog.logI("Timeline.MomentsFragment", "onMomentsShow, cacheQuestSucceed is %s, remoteQuestSucceed is %s, dataLoadType is %s, isUnAwareRefresh is %s, displayHostErrorViewRequired is %s", "0", Boolean.valueOf(this.ed), Boolean.valueOf(this.ec), Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(z3));
        hideLoading();
        if (momentsListResponse == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ea", "0");
            if (z) {
                ToastUtil.showCustomToast(ImString.get(R.string.no_network));
                return;
            }
            if (i == 2) {
                if (z3) {
                    showErrorStateView(-1);
                }
                gb(2000L);
            }
            if (this.cG != 0) {
                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).stopLoadingMore(false);
            }
            ga();
            this.dG.stopRefresh();
            ActivityToastUtil.showActivityToast(getActivity(), ImString.get(R.string.no_network));
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ez\u0005\u0007%s", "0", Integer.valueOf(i));
            return;
        }
        if (z2 && 1 == i) {
            if (this.cG != 0) {
                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).as = true;
            }
            C(true);
        }
        String lastScid = momentsListResponse.getLastScid();
        List<Moment> momentList = momentsListResponse.getMomentList();
        List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> momentSectionModels = momentsListResponse.getMomentSectionModels();
        PLog.logI("Timeline.MomentsFragment", "onMomentsShow: detail request success scid = %s, newLastTimestamp = %s, dataType = %s, size of response moments = %d, newTimelineType = %d", "0", lastScid, Long.valueOf(momentsListResponse.getLastTimestamp()), Integer.valueOf(i), com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentList).h(ao.f22935a).j(0), Integer.valueOf(momentsListResponse.getTimelineType()));
        if (z) {
            fR(momentSectionModels);
        } else {
            fS(momentsListResponse, i);
        }
        if (this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bp(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aK(boolean z, final MomentListData momentListData, final String str, final com.xunmeng.pinduoduo.amui.cache.a aVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075mE", "0");
        if (z) {
            com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.PXQ, "MomentsFragment#cacheMomentsData.onMainThread", new Callable(momentListData) { // from class: com.xunmeng.pinduoduo.timeline.bu

                /* renamed from: a  reason: collision with root package name */
                private final MomentListData f23020a;

                @Override // java.util.concurrent.Callable
                public Object call() {
                    String json;
                    json = JSONFormatUtils.toJson(this.f23020a);
                    return json;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23020a = momentListData;
                }
            }).h("MomentsFragment#handleMomentsDataJsonOnMain", new com.xunmeng.pinduoduo.bolts.j(aVar, str, momentListData) { // from class: com.xunmeng.pinduoduo.timeline.bv
                private final com.xunmeng.pinduoduo.amui.cache.a b;
                private final String c;
                private final MomentListData d;

                @Override // com.xunmeng.pinduoduo.bolts.j
                public Object a(com.xunmeng.pinduoduo.bolts.b bVar) {
                    return MomentsFragment.aO(this.b, this.c, this.d, bVar);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = aVar;
                    this.c = str;
                    this.d = momentListData;
                }
            }, new Callable(this) { // from class: com.xunmeng.pinduoduo.timeline.bw

                /* renamed from: a  reason: collision with root package name */
                private final MomentsFragment f23021a;

                @Override // java.util.concurrent.Callable
                public Object call() {
                    return Boolean.valueOf(this.f23021a.i());
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23021a = this;
                }
            });
        } else {
            com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.PXQ, "MomentsFragment#cacheMomentsData", new Callable(this, momentListData) { // from class: com.xunmeng.pinduoduo.timeline.bx

                /* renamed from: a  reason: collision with root package name */
                private final MomentsFragment f23022a;
                private final MomentListData b;

                @Override // java.util.concurrent.Callable
                public Object call() {
                    return this.f23022a.aN(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23022a = this;
                    this.b = momentListData;
                }
            }).i("MomentsFragment#handleMomentsDataJsonOnAsync", new com.xunmeng.pinduoduo.bolts.j(aVar, str, momentListData) { // from class: com.xunmeng.pinduoduo.timeline.bz
                private final com.xunmeng.pinduoduo.amui.cache.a b;
                private final String c;
                private final MomentListData d;

                @Override // com.xunmeng.pinduoduo.bolts.j
                public Object a(com.xunmeng.pinduoduo.bolts.b bVar) {
                    return MomentsFragment.aL(this.b, this.c, this.d, bVar);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = aVar;
                    this.c = str;
                    this.d = momentListData;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String aN(MomentListData momentListData) throws Exception {
        if (this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aH(momentListData.getTimelineAdditionList());
        }
        return JSONFormatUtils.toJson(momentListData);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aU(Context context) {
        this.eW.requestTlAggregateInfo(context, 1, 4, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.cb

            /* renamed from: a  reason: collision with root package name */
            private final MomentsFragment f23084a;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                this.f23084a.aV((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23084a = this;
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aV(String str) {
        JSONException e;
        List list;
        List list2;
        JSONObject a2;
        if (i() && this.cG != 0) {
            List arrayList = new ArrayList(0);
            if (!TextUtils.isEmpty(str)) {
                try {
                    a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
                } catch (JSONException e2) {
                    e = e2;
                    list = arrayList;
                }
                if (a2 != null) {
                    JSONObject optJSONObject = a2.optJSONObject("apply_user_list_response");
                    if (optJSONObject != null) {
                        list = JSONFormatUtils.fromJson2List(optJSONObject.optString("list"), User.class);
                        try {
                            PLog.logI("Timeline.MomentsFragment", "requestFriendSendList: request send List size = " + com.xunmeng.pinduoduo.aop_defensor.l.u(list), "0");
                            list2 = list;
                        } catch (JSONException e3) {
                            e = e3;
                            ThrowableExtension.printStackTrace(e);
                            PLog.logE(com.pushsdk.a.d, "\u0005\u00075n0", "0");
                            list2 = list;
                            arrayList = list2;
                            this.en = arrayList;
                            this.eo = true;
                            onLoadMore();
                        }
                        arrayList = list2;
                    } else {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075mZ", "0");
                    }
                }
            }
            this.en = arrayList;
            this.eo = true;
            onLoadMore();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aW(Context context) {
        this.eW.requestTlAggregateInfo(context, 1, 4, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.cc

            /* renamed from: a  reason: collision with root package name */
            private final MomentsFragment f23085a;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                this.f23085a.aX((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23085a = this;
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ void aX(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "0"
            boolean r2 = r6.i()
            if (r2 == 0) goto L96
            A extends com.xunmeng.pinduoduo.timeline.c.j r2 = r6.cG
            if (r2 == 0) goto L96
            A extends com.xunmeng.pinduoduo.timeline.c.j r2 = r6.cG
            com.xunmeng.pinduoduo.timeline.new_moments.a.g r2 = (com.xunmeng.pinduoduo.timeline.new_moments.a.g) r2
            r2.bs()
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 0
            r2.<init>(r3)
            boolean r3 = android.text.TextUtils.isEmpty(r7)
            if (r3 != 0) goto L6b
            org.json.JSONObject r7 = com.xunmeng.pinduoduo.aop_defensor.k.a(r7)     // Catch: org.json.JSONException -> L5e
            if (r7 == 0) goto L6b
            java.lang.String r3 = "apply_user_list_response"
            org.json.JSONObject r7 = r7.optJSONObject(r3)     // Catch: org.json.JSONException -> L5e
            if (r7 == 0) goto L58
            java.lang.String r3 = "list"
            java.lang.String r7 = r7.optString(r3)     // Catch: org.json.JSONException -> L5e
            java.lang.Class<com.xunmeng.pinduoduo.social.common.entity.User> r3 = com.xunmeng.pinduoduo.social.common.entity.User.class
            java.util.List r7 = com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.fromJson2List(r7, r3)     // Catch: org.json.JSONException -> L5e
            java.lang.String r2 = "Timeline.MomentsFragment"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L56
            r3.<init>()     // Catch: org.json.JSONException -> L56
            java.lang.String r4 = "requestFriendSendList: request send List size = "
            r3.append(r4)     // Catch: org.json.JSONException -> L56
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.u(r7)     // Catch: org.json.JSONException -> L56
            r3.append(r4)     // Catch: org.json.JSONException -> L56
            java.lang.String r3 = r3.toString()     // Catch: org.json.JSONException -> L56
            com.tencent.mars.xlog.PLog.logI(r2, r3, r1)     // Catch: org.json.JSONException -> L56
            goto L6a
        L56:
            r2 = move-exception
            goto L62
        L58:
            java.lang.String r7 = "\u0005\u00075nc"
            com.tencent.mars.xlog.PLog.logI(r0, r7, r1)     // Catch: org.json.JSONException -> L5e
            goto L6b
        L5e:
            r7 = move-exception
            r5 = r2
            r2 = r7
            r7 = r5
        L62:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r2)
            java.lang.String r2 = "\u0005\u00075nd"
            com.tencent.mars.xlog.PLog.logE(r0, r2, r1)
        L6a:
            r2 = r7
        L6b:
            boolean r7 = r6.dx
            r0 = 1
            if (r7 == 0) goto L78
            P extends com.xunmeng.pinduoduo.timeline.internal.BasePresenterImpl<V, M> r7 = r6.cF
            com.xunmeng.pinduoduo.timeline.presenter.MomentsPresenter r7 = (com.xunmeng.pinduoduo.timeline.presenter.MomentsPresenter) r7
            r7.setFriendSendList(r2)
            goto L7c
        L78:
            r6.en = r2
            r6.eo = r0
        L7c:
            boolean r7 = r2.isEmpty()
            r7 = r7 ^ r0
            A extends com.xunmeng.pinduoduo.timeline.c.j r0 = r6.cG
            com.xunmeng.pinduoduo.timeline.new_moments.a.g r0 = (com.xunmeng.pinduoduo.timeline.new_moments.a.g) r0
            r0.bk()
            A extends com.xunmeng.pinduoduo.timeline.c.j r0 = r6.cG
            com.xunmeng.pinduoduo.timeline.new_moments.a.g r0 = (com.xunmeng.pinduoduo.timeline.new_moments.a.g) r0
            r0.bl(r7)
            A extends com.xunmeng.pinduoduo.timeline.c.j r7 = r6.cG
            com.xunmeng.pinduoduo.timeline.new_moments.a.g r7 = (com.xunmeng.pinduoduo.timeline.new_moments.a.g) r7
            r7.bm(r2)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.timeline.MomentsFragment.aX(java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aZ() {
        int bv = ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bv(this.dF.f, this.dF.e);
        if (-1 != bv) {
            final int i = bv + this.dF.e;
            com.xunmeng.pinduoduo.arch.foundation.b.f.c((LinearLayoutManager) this.dG.getLayoutManager()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, i) { // from class: com.xunmeng.pinduoduo.timeline.cd
                private final MomentsFragment b;
                private final int c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.ba(this.c, (LinearLayoutManager) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = i;
                }
            });
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075nB\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(this.dF.c));
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.bf
    @Deprecated
    public void ar(JsonObject jsonObject, HistoryEntranceInfo historyEntranceInfo) {
        this.el = jsonObject;
        this.em = historyEntranceInfo;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ax(final int i, Context context) {
        this.eW.queryRpAssistantModule(getContext(), i, new ModuleServiceCallback(this, i) { // from class: com.xunmeng.pinduoduo.timeline.bq

            /* renamed from: a  reason: collision with root package name */
            private final MomentsFragment f23018a;
            private final int b;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                this.f23018a.ay(this.b, (RpAssistantModuleData) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23018a = this;
                this.b = i;
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i2, String str) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i2, str);
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i2, String str, String str2) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i2, str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ay(int i, RpAssistantModuleData rpAssistantModuleData) {
        if (rpAssistantModuleData != null && i() && this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bZ(i, rpAssistantModuleData);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void az(int i) {
        PLog.logI("Timeline.MomentsFragment", "onVisibilityChanged visibility is " + i, "0");
        if (i == 0) {
            if (this.ff == null) {
                this.ff = com.xunmeng.pinduoduo.popup.j.N(getActivity(), "10104", new int[]{3, 4});
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.popup.container.a aVar = this.ff;
        if (aVar != null) {
            com.xunmeng.pinduoduo.popup.j.O(aVar);
            this.ff = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ba(int i, LinearLayoutManager linearLayoutManager) {
        linearLayoutManager.scrollToPositionWithOffset(i, this.dF.c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bb(List list) {
        if (this.cG != 0 && list != null && !list.isEmpty()) {
            PLog.logI("Timeline.MomentsFragment", "setUgcOutList:" + list, "0");
            List<UgcOutBean> a2 = com.xunmeng.pinduoduo.social.common.ugc.a.a();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(a2);
            while (V.hasNext()) {
                UgcOutBean ugcOutBean = (UgcOutBean) V.next();
                if (ugcOutBean != null && !TextUtils.isEmpty(ugcOutBean.getOutId())) {
                    boolean z = false;
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                    while (V2.hasNext()) {
                        UgcOutBean ugcOutBean2 = (UgcOutBean) V2.next();
                        if (ugcOutBean2 != null && !TextUtils.isEmpty(ugcOutBean2.getOutId()) && com.xunmeng.pinduoduo.aop_defensor.l.R(ugcOutBean.getOutId(), ugcOutBean2.getOutId())) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00075nL", "0");
                            if (ugcOutBean2.getTimelineAuditStatus() == 1) {
                                arrayList.add(ugcOutBean);
                                arrayList2.add(ugcOutBean);
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00075nM", "0");
                            } else if (ugcOutBean2.getTimelineAuditStatus() == 0) {
                                arrayList2.add(ugcOutBean);
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00075oc", "0");
                            } else if (ugcOutBean2.getTimelineAuditStatus() == 2) {
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00075od", "0");
                            }
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075oq", "0");
                        arrayList2.add(ugcOutBean);
                    }
                }
            }
            PLog.logI("Timeline.MomentsFragment", "setUgcOutList unResultList size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList2) + "failList size:" + com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList), "0");
            com.xunmeng.pinduoduo.social.common.ugc.a.b(arrayList2);
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bn(arrayList);
        } else if (this.cG != 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075or", "0");
            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bn(new ArrayList());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void be(long j, List list) {
        PLog.logI("Timeline.MomentsFragment", "handleFailedCommentRequestNew result is " + list, "0");
        if (!i()) {
            return;
        }
        this.dF.Y(list);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075pi\u0005\u0007%s", "0", Long.valueOf(com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) - j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bg(LinearLayoutManager linearLayoutManager) {
        linearLayoutManager.scrollToPositionWithOffset(this.dF.d, this.dF.c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean bi() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075pw", "0");
        if (this.eV) {
            this.eV = false;
        }
        ((ITimelineFriendsInternalService) Router.build("app_timeline_ITimelineFriendOperate").getGlobalService(ITimelineFriendsInternalService.class)).sync();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bk() {
        boolean z;
        if (this.ea) {
            boolean z2 = false;
            this.ea = false;
            if (i()) {
                this.x = false;
                this.y = false;
                fs();
                boolean z3 = this.x;
                if (z3 && !this.y) {
                    z = true;
                } else {
                    z = false;
                }
                this.dY = z;
                da daVar = this.dF;
                if (z3 && !this.y) {
                    z2 = true;
                }
                daVar.b = z2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean bm(View view, MotionEvent motionEvent) {
        if (this.eb) {
            j();
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bp(AbstractTipManager abstractTipManager) {
        ((MedalInteractiveTipManager) abstractTipManager).recordData(this.fc, this.fd);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pdd_av_foundation.pdd_av_gallery_api.l
    public String getListId() {
        String str = this.eT;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x015f A[Catch: Exception -> 0x028c, TryCatch #0 {Exception -> 0x028c, blocks: (B:19:0x007c, B:25:0x00df, B:29:0x014d, B:31:0x015f, B:33:0x018f, B:35:0x019f, B:36:0x01a5, B:37:0x01aa, B:38:0x01ac, B:39:0x01bb, B:41:0x01c1, B:43:0x01cd, B:45:0x01d5, B:47:0x01dd, B:48:0x01e8, B:50:0x01ee, B:52:0x01f4, B:53:0x0200, B:54:0x0208, B:56:0x020e, B:58:0x021c, B:60:0x0228, B:62:0x0234, B:68:0x024d, B:63:0x0237, B:65:0x023f, B:67:0x024b, B:69:0x0259, B:71:0x025d, B:73:0x0261, B:74:0x0265, B:76:0x026f, B:77:0x0274), top: B:100:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c1 A[Catch: Exception -> 0x028c, TryCatch #0 {Exception -> 0x028c, blocks: (B:19:0x007c, B:25:0x00df, B:29:0x014d, B:31:0x015f, B:33:0x018f, B:35:0x019f, B:36:0x01a5, B:37:0x01aa, B:38:0x01ac, B:39:0x01bb, B:41:0x01c1, B:43:0x01cd, B:45:0x01d5, B:47:0x01dd, B:48:0x01e8, B:50:0x01ee, B:52:0x01f4, B:53:0x0200, B:54:0x0208, B:56:0x020e, B:58:0x021c, B:60:0x0228, B:62:0x0234, B:68:0x024d, B:63:0x0237, B:65:0x023f, B:67:0x024b, B:69:0x0259, B:71:0x025d, B:73:0x0261, B:74:0x0265, B:76:0x026f, B:77:0x0274), top: B:100:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x020e A[Catch: Exception -> 0x028c, TryCatch #0 {Exception -> 0x028c, blocks: (B:19:0x007c, B:25:0x00df, B:29:0x014d, B:31:0x015f, B:33:0x018f, B:35:0x019f, B:36:0x01a5, B:37:0x01aa, B:38:0x01ac, B:39:0x01bb, B:41:0x01c1, B:43:0x01cd, B:45:0x01d5, B:47:0x01dd, B:48:0x01e8, B:50:0x01ee, B:52:0x01f4, B:53:0x0200, B:54:0x0208, B:56:0x020e, B:58:0x021c, B:60:0x0228, B:62:0x0234, B:68:0x024d, B:63:0x0237, B:65:0x023f, B:67:0x024b, B:69:0x0259, B:71:0x025d, B:73:0x0261, B:74:0x0265, B:76:0x026f, B:77:0x0274), top: B:100:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x026f A[Catch: Exception -> 0x028c, TryCatch #0 {Exception -> 0x028c, blocks: (B:19:0x007c, B:25:0x00df, B:29:0x014d, B:31:0x015f, B:33:0x018f, B:35:0x019f, B:36:0x01a5, B:37:0x01aa, B:38:0x01ac, B:39:0x01bb, B:41:0x01c1, B:43:0x01cd, B:45:0x01d5, B:47:0x01dd, B:48:0x01e8, B:50:0x01ee, B:52:0x01f4, B:53:0x0200, B:54:0x0208, B:56:0x020e, B:58:0x021c, B:60:0x0228, B:62:0x0234, B:68:0x024d, B:63:0x0237, B:65:0x023f, B:67:0x024b, B:69:0x0259, B:71:0x025d, B:73:0x0261, B:74:0x0265, B:76:0x026f, B:77:0x0274), top: B:100:0x007c }] */
    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 737
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.timeline.MomentsFragment.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        com.xunmeng.pinduoduo.timeline.view.a.a aVar;
        if (com.android.efix.d.c(new Object[]{message0}, this, w, false, 15618).f1422a) {
            return;
        }
        super.onReceive(message0);
        String str = message0.name;
        char c = 65535;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -2104429101:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "MOMENTS_STAR_FRIEND_TIMELINE_REC_CONFIRM")) {
                    c = 28;
                    break;
                }
                break;
            case -1938298211:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_badge_update_like_and_comment")) {
                    c = '\f';
                    break;
                }
                break;
            case -1868463799:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "MSG_REFRESH_TL_RP_ASSISTANT_MODULE")) {
                    c = ')';
                    break;
                }
                break;
            case -1690542062:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineRedPacketOpenedFromNative")) {
                    c = 18;
                    break;
                }
                break;
            case -1658446164:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDMomentsCloseFromH5")) {
                    c = 25;
                    break;
                }
                break;
            case -1643266177:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_mark_timeline_view_failed")) {
                    c = '!';
                    break;
                }
                break;
            case -1548278532:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_add_local_comment_fail")) {
                    c = ' ';
                    break;
                }
                break;
            case -1501577777:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelinePreservedActiveRedPacketMarkRead")) {
                    c = 19;
                    break;
                }
                break;
            case -1497384617:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.MOMENTS_INTERACTION_READ_STATUS_CHANGED)) {
                    c = 1;
                    break;
                }
                break;
            case -1408412852:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_USER_INFO)) {
                    c = 15;
                    break;
                }
                break;
            case -1378934475:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDMomentsRemoveLegoCellFromLego")) {
                    c = '\"';
                    break;
                }
                break;
            case -1258165119:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_msg_work_spec_add")) {
                    c = 31;
                    break;
                }
                break;
            case -1222267389:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineRedPacketOpenedUniqueFromNative")) {
                    c = 23;
                    break;
                }
                break;
            case -1173070038:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TIMELINE_TOP_UGC_STAR_FRIEND_SELECT_FRIENDS_MANAGER")) {
                    c = 29;
                    break;
                }
                break;
            case -1150480541:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_hide_moment_list_from_lego")) {
                    c = 11;
                    break;
                }
                break;
            case -952413950:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "timeline_notify_interaction_by_get_entrance")) {
                    c = 30;
                    break;
                }
                break;
            case -829515148:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineClosedFromH5")) {
                    c = 26;
                    break;
                }
                break;
            case -729293920:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDMomentsRedPacketOpen")) {
                    c = '*';
                    break;
                }
                break;
            case -657869224:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.MOMENTS_BADGE_CHANGE)) {
                    c = 2;
                    break;
                }
                break;
            case -419558047:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDMomentsRefreshOnShareSuccFromH5")) {
                    c = 4;
                    break;
                }
                break;
            case -304137570:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDMomentsDelayRefreshOnShareSuccFromH5")) {
                    c = 6;
                    break;
                }
                break;
            case -164767578:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "im_change_profile_setting")) {
                    c = '\n';
                    break;
                }
                break;
            case 4991131:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_update_trend_by_normal_invite_friends")) {
                    c = 7;
                    break;
                }
                break;
            case 49958602:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.MOMENTS_DELETE_INTERACTION)) {
                    c = 0;
                    break;
                }
                break;
            case 63958131:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_timeline_follow_mall_trends")) {
                    c = '&';
                    break;
                }
                break;
            case 72958997:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "MSG_MOMENT_INTERCEPT_POPUP_ONCE_BY_RED_ASSISTANT")) {
                    c = '#';
                    break;
                }
                break;
            case 233157110:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_timeline_ignore_all_mall_trends")) {
                    c = '\'';
                    break;
                }
                break;
            case 239112113:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineOpenedFromH5")) {
                    c = 24;
                    break;
                }
                break;
            case 807652374:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_timeline_ignore_all_mall_from_lego")) {
                    c = '(';
                    break;
                }
                break;
            case 997811965:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                    c = 16;
                    break;
                }
                break;
            case 1155473031:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDMomentFeedFlowShareToPinXiaoQuan")) {
                    c = 3;
                    break;
                }
                break;
            case 1314869832:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineRedPacketOpenedFromH5")) {
                    c = 17;
                    break;
                }
                break;
            case 1334122142:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TIMELINE_TOP_UGC_STAR_FRIEND_SELECT_FRIENDS_ADD")) {
                    c = 27;
                    break;
                }
                break;
            case 1346448207:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDD_MOMENT_INSERT_GUIDE_STAR_FRIEND_CELL")) {
                    c = 20;
                    break;
                }
                break;
            case 1403006185:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDMomentsForceScrollAndRefreshOnShareSucc")) {
                    c = '\b';
                    break;
                }
                break;
            case 1485885186:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineRedPacketModuleShouldReplacedFromLego")) {
                    c = 21;
                    break;
                }
                break;
            case 1548454311:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDMomentsDelayRefreshOnShareSucc")) {
                    c = 5;
                    break;
                }
                break;
            case 1559370775:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_timeline_ignore_single_mall_trends")) {
                    c = '%';
                    break;
                }
                break;
            case 1700028424:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineClosedFromLego")) {
                    c = '$';
                    break;
                }
                break;
            case 1764264299:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_update_trend_by_force_refresh")) {
                    c = '\r';
                    break;
                }
                break;
            case 1878591164:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "MSG_MY_OWN_AVATAR_CHANGED")) {
                    c = 14;
                    break;
                }
                break;
            case 1913280761:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDMomentsForceScrollAndRefresh")) {
                    c = '\t';
                    break;
                }
                break;
            case 2127889372:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineLittleFriendModuleShouldTopFromLego")) {
                    c = 22;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (this.cG != 0) {
                    ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).be(message0.payload);
                    return;
                }
                return;
            case 1:
            case 2:
                if (!i() || this.cG == 0) {
                    return;
                }
                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aX();
                return;
            case 3:
            case 4:
            case 5:
            case 6:
                com.xunmeng.pinduoduo.timeline.manager.p.b().c(message0.payload);
                long j = com.xunmeng.pinduoduo.timeline.manager.p.b().f23493a;
                if (j == 0) {
                    j = com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.send_rec_to_timeline_util_refresh_time", "500"), 500L);
                }
                gd(j);
                return;
            case 7:
                if (TextUtils.equals(message0.payload.optString("signature"), this.cJ)) {
                    return;
                }
                gd(com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.send_rec_to_timeline_util_refresh_time", "500"), 500L));
                return;
            case '\b':
                ge(com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.send_rec_to_timeline_util_refresh_time", "500"), 500L), true);
                return;
            case '\t':
                boolean optBoolean = message0.payload.optBoolean("show_loading");
                String optString = message0.payload.optString("loading_text");
                if (optBoolean && (aVar = this.fg) != null) {
                    aVar.a(optString);
                }
                ge(com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.send_rec_to_timeline_util_refresh_time", "500"), 500L), true);
                return;
            case '\n':
                JSONObject jSONObject = message0.payload;
                if (jSONObject != null) {
                    String optString2 = jSONObject.optString("scid", com.pushsdk.a.d);
                    int optInt = jSONObject.optInt("type");
                    int optInt2 = jSONObject.optInt("status");
                    if (this.cG != 0) {
                        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bd(optString2, optInt, optInt2);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                List<String> fromJson2List = JSONFormatUtils.fromJson2List(message0.payload.optString("broadcast_keys"), String.class);
                if (this.cG != 0) {
                    ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bf(fromJson2List);
                    return;
                }
                return;
            case '\f':
            case '\r':
                if (i()) {
                    MomentResp momentResp = (MomentResp) message0.payload.opt("timeline");
                    if (this.cG == 0 || momentResp == null || !dk.a(this, ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).ag(), momentResp.getList())) {
                        return;
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000758N", "0");
                    return;
                }
                return;
            case 14:
                F(com.aimi.android.common.auth.b.p());
                return;
            case 15:
                if (this.cG != 0 && i()) {
                    dd.a(this.cG, ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).ag(), com.xunmeng.pinduoduo.timeline.extension.b.b.b(), com.xunmeng.pinduoduo.timeline.extension.b.a.b());
                }
                this.eI = true;
                F(com.aimi.android.common.auth.b.p());
                return;
            case 16:
                int optInt3 = message0.payload.optInt("type");
                if (optInt3 == 0 || optInt3 == 1) {
                    if ((optInt3 == 0) && i()) {
                        A(true);
                        return;
                    }
                    return;
                }
                return;
            case 17:
            case 18:
                if (this.cG != 0) {
                    ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).H(message0.payload);
                    ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bO(message0.payload);
                    return;
                }
                return;
            case 19:
                if (this.cG != 0) {
                    ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bP(message0.payload);
                    return;
                }
                return;
            case 20:
                if (this.cG != 0) {
                    Object opt = message0.payload.opt("module_data");
                    if (opt instanceof ModuleGuideStarFriendData) {
                        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aC((ModuleGuideStarFriendData) opt);
                        break;
                    }
                }
                break;
            case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                break;
            case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                if (this.cG == 0 || !i()) {
                    return;
                }
                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aB(34, ar.f22937a);
                return;
            case VideoShootType.VideoRecordMealByLego /* 23 */:
                if (message0.payload != null) {
                    String optString3 = message0.payload.optString("broadcast_sn");
                    String optString4 = message0.payload.optString("owner_scid");
                    if (TextUtils.isEmpty(optString3)) {
                        return;
                    }
                    dd(this.eW, optString3, optString4);
                    return;
                }
                return;
            case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007594", "0");
                com.xunmeng.pinduoduo.timeline.service.a.a().c(0);
                O(2);
                ge(com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.open_timeline_delay_refresh_time", "500"), 500L), true);
                return;
            case 25:
                PLog.logI(com.pushsdk.a.d, "\u0005\u000759p", "0");
                S();
                return;
            case 26:
                finish();
                return;
            case ImageAction.TYPE_SERVICE_PROGRESS /* 27 */:
                if (this.cG == 0 || !i() || message0.payload == null) {
                    return;
                }
                gv(message0.payload);
                return;
            case 28:
                if (this.cG == 0 || !i() || message0.payload == null) {
                    return;
                }
                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bK(message0.payload);
                return;
            case 29:
                if (this.cG == 0 || !i() || message0.payload == null) {
                    return;
                }
                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bx(message0.payload, true);
                return;
            case SocialConsts.IUgcType.MOOD /* 30 */:
                if (!i() || this.cG == 0) {
                    return;
                }
                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).a();
                return;
            case 31:
                if (i()) {
                    Object opt2 = message0.payload.opt(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000759G\u0005\u0007%s", "0", opt2);
                    if (opt2 != null) {
                        WorkSpec workSpec = (WorkSpec) opt2;
                        HttpError httpError = (HttpError) JSONFormatUtils.fromJson(workSpec.output, HttpError.class);
                        if (httpError != null) {
                            PLog.logI("Timeline.MomentsFragment", "error code is " + httpError.getError_code(), "0");
                            if (httpError.getError_code() == 80003 || httpError.getError_code() == 100007 || this.cG == 0) {
                                return;
                            }
                            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aS(workSpec);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case TDnsSourceType.kDSourceWhite /* 32 */:
                if (i()) {
                    com.xunmeng.pinduoduo.social.common.comment.u uVar = (com.xunmeng.pinduoduo.social.common.comment.u) message0.payload.opt("comment_request");
                    if (this.cG != 0) {
                        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aT(uVar);
                        return;
                    }
                    return;
                }
                return;
            case '!':
                this.eB = true;
                return;
            case '\"':
                if (!i() || this.cG == 0) {
                    return;
                }
                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).ap(message0.payload.optString("activity_id"), true);
                return;
            case '#':
                if (i() && this.et) {
                    this.ex = true;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000759U", "0");
                    return;
                }
                return;
            case Coupon.MALL_LIKE_COUPON /* 36 */:
                if (i()) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000759V", "0");
                    O(3);
                    ge(com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.close_timeline_delay_refresh_time", "500"), 500L), true);
                    return;
                }
                return;
            case LangUtils.HASH_OFFSET /* 37 */:
                if (i()) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000759W", "0");
                    JSONObject jSONObject2 = message0.payload;
                    if (jSONObject2 != null) {
                        long optLong = jSONObject2.optLong("mall_id", -1L);
                        if (this.cG != 0) {
                            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bb(optLong);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case '&':
                if (i()) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000759X", "0");
                    JSONObject jSONObject3 = message0.payload;
                    if (jSONObject3 != null) {
                        long optLong2 = jSONObject3.optLong("mall_id", -1L);
                        if (this.cG != 0) {
                            ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).cP(optLong2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case '\'':
            case '(':
                if (i()) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075aj", "0");
                    if (this.cG != 0) {
                        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bc();
                        return;
                    }
                    return;
                }
                return;
            case ')':
                if (i()) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075ak", "0");
                    if (this.cG != 0) {
                        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bY();
                        return;
                    }
                    return;
                }
                return;
            case '*':
                if (i() && com.xunmeng.pinduoduo.timeline.manager.k.c().d()) {
                    String optString5 = message0.payload.optString("broadcast_sn", com.pushsdk.a.d);
                    PLog.logI("Timeline.MomentsFragment", "onReceive PDD_MOMENTS_RED_PACKET_OPEN, broadcastSn = " + optString5, "0");
                    com.xunmeng.pinduoduo.timeline.manager.k.c().e(optString5);
                    return;
                }
                return;
            default:
                return;
        }
        if (this.cG == 0 || !i()) {
            return;
        }
        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).bN(message0.payload);
    }

    public MomentsFragment() {
        this.pageContext = new HashMap(64);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Void aL(final com.xunmeng.pinduoduo.amui.cache.a aVar, final String str, final MomentListData momentListData, final com.xunmeng.pinduoduo.bolts.b bVar) throws Exception {
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "MomentsFragment#writeMomentCache", new Runnable(aVar, str, bVar, momentListData) { // from class: com.xunmeng.pinduoduo.timeline.ca

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.amui.cache.a f23083a;
            private final String b;
            private final com.xunmeng.pinduoduo.bolts.b c;
            private final MomentListData d;

            @Override // java.lang.Runnable
            public void run() {
                MomentsFragment.aM(this.f23083a, this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23083a = aVar;
                this.b = str;
                this.c = bVar;
                this.d = momentListData;
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Void aO(com.xunmeng.pinduoduo.amui.cache.a aVar, String str, MomentListData momentListData, com.xunmeng.pinduoduo.bolts.b bVar) throws Exception {
        boolean z;
        aVar.e(str, (String) bVar.l());
        MomentsListResponse timelineData = momentListData.getTimelineData();
        if (timelineData != null) {
            z = !timelineData.getMomentList().isEmpty();
        } else {
            z = false;
        }
        di.h(z);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aA() {
        AlertDialogHelper.showStandardDialog(getContext(), true, ImString.get(R.string.app_timeline_ugc_send_fail_dialog_title), com.pushsdk.a.d, ImString.get(R.string.app_timeline_ugc_send_fail_dialog_sure), com.pushsdk.a.d, null, null, new DialogInterface.OnDismissListener() { // from class: com.xunmeng.pinduoduo.timeline.MomentsFragment.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f22862a;

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (!com.android.efix.d.c(new Object[]{dialogInterface}, this, f22862a, false, 15592).f1422a && MomentsFragment.this.i()) {
                    MomentsFragment.this.gd(500L);
                }
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aB(final LittleFriendRecData littleFriendRecData) {
        com.xunmeng.pinduoduo.timeline.manager.q.n().g = true;
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "MomentsFragment#requestNewLittleRecFriend", new Runnable(this, littleFriendRecData) { // from class: com.xunmeng.pinduoduo.timeline.br

            /* renamed from: a  reason: collision with root package name */
            private final MomentsFragment f23019a;
            private final LittleFriendRecData b;

            @Override // java.lang.Runnable
            public void run() {
                this.f23019a.aC(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23019a = this;
                this.b = littleFriendRecData;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aC(final LittleFriendRecData littleFriendRecData) {
        if (!i()) {
            return;
        }
        final List<String> o = com.xunmeng.pinduoduo.timeline.manager.q.n().o();
        if (littleFriendRecData == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075m4", "0");
            com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(o) { // from class: com.xunmeng.pinduoduo.timeline.bs
                private final List b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) obj).bB(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = o;
                }
            });
            return;
        }
        List<LittleFriendRecInfo> friendInfoList = littleFriendRecData.getFriendInfoList();
        if (!friendInfoList.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(friendInfoList);
            while (V.hasNext()) {
                LittleFriendRecInfo littleFriendRecInfo = (LittleFriendRecInfo) V.next();
                if (littleFriendRecInfo == null) {
                    V.remove();
                } else if (o.contains(littleFriendRecInfo.getScid())) {
                    V.remove();
                    PLog.logI("Timeline.MomentsFragment", "requestNewLittleRecFriend:repeat scid=" + littleFriendRecInfo.getScid(), "0");
                }
            }
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(littleFriendRecData) { // from class: com.xunmeng.pinduoduo.timeline.bt
            private final LittleFriendRecData b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) obj).bA(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = littleFriendRecData;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aF(Editable editable, EditText editText) {
        Object tag = editText.getTag(R.id.pdd_res_0x7f0902b7);
        if (tag instanceof Moment) {
            Moment moment = (Moment) tag;
            Pair pair = (Pair) com.xunmeng.pinduoduo.aop_defensor.l.h(this.cT, moment);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075mu\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", moment.getBroadcastSn(), editable, pair);
            if (pair != null && !TextUtils.equals(editable, (CharSequence) pair.first)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.cT, moment, new Pair(String.valueOf(editable), (List) pair.second));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aG() {
        if (i()) {
            this.dN.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aH() {
        RelativeLayout relativeLayout;
        gn();
        if (this.fi != null && (relativeLayout = this.dI) != null) {
            int[] iArr = new int[2];
            relativeLayout.getLocationOnScreen(iArr);
            this.cU = (this.fi.k() - this.dI.getBottom()) - com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1);
        }
        PLog.logI("Timeline.MomentsFragment", "onTopChanged bottomPanelContainerSpareTop is " + this.cU, "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aR(long j, com.xunmeng.pinduoduo.amui.cache.a aVar) {
        aVar.h(gj(), new AnonymousClass2(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aT(boolean z) {
        if (i()) {
            if (z) {
                A(true);
            } else {
                Y();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bc(WorkSpec[] workSpecArr) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(workSpecArr).h(ce.f23086a).h(cf.f23087a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.cg
            private final MomentsFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.bd((ArrayList) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bf() {
        if (i()) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c((LinearLayoutManager) this.dG.getLayoutManager()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.ch
                private final MomentsFragment b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.bg((LinearLayoutManager) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bh(com.xunmeng.pinduoduo.timeline.g.j jVar) {
        if (!i()) {
            return;
        }
        if (jVar == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075pj", "0");
            return;
        }
        com.xunmeng.pinduoduo.social.common.apm.f.b().g();
        this.eq = jVar.b;
        O(jVar.f23242a);
        PLog.logI("Timeline.MomentsFragment", "checkTimelineState result timelineState is " + this.eC + ", socTargetUrl is " + this.eq, "0");
        if (this.eC == 0) {
            showErrorStateView(-1);
        } else {
            dismissErrorStateView();
            fJ();
        }
        fI();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bj(String str, WorkSpec workSpec) {
        HttpError httpError;
        if (i()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075px\u0005\u0007%s", "0", workSpec);
            if (workSpec != null && (httpError = (HttpError) JSONFormatUtils.fromJson(workSpec.output, HttpError.class)) != null) {
                PLog.logI("Timeline.MomentsFragment", "error code is " + httpError.getError_code(), "0");
                if (httpError.getError_code() != 80003 && httpError.getError_code() != 100007) {
                    if (this.cG != 0) {
                        ((com.xunmeng.pinduoduo.timeline.new_moments.a.g) this.cG).aS(workSpec);
                    }
                } else if (!TextUtils.isEmpty(str)) {
                    this.cP.a(str);
                }
            }
            cX();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean bl(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            fr();
        }
        return true;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.bf
    public void W(JsonObject jsonObject) {
        this.eM = jsonObject;
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    /* renamed from: J */
    public RefreshRecyclerView al() {
        return this.dG;
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public int b() {
        return R.layout.pdd_res_0x7f0c064b;
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public String c() {
        return "app_timeline_fragment_moments_v2";
    }

    @Override // com.xunmeng.pinduoduo.social.common.util.bz.a
    public void e() {
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public int p() {
        return this.cU;
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public int r() {
        return this.fc;
    }
}
