package com.xunmeng.pinduoduo.timeline;

import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.popup.entity.PopupInfoModel;
import com.xunmeng.pinduoduo.popup.page.PopupLoadResult;
import com.xunmeng.pinduoduo.rich.BottomBoardContainer;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.event.SocialFriendOperatorRecord;
import com.xunmeng.pinduoduo.social.common.event.observer.SocialOneForAllObserver;
import com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService;
import com.xunmeng.pinduoduo.social.common.internal.RegisterEvent;
import com.xunmeng.pinduoduo.social.common.view.ScrollLinearLayoutManager;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.l;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.PanelStrategy;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.KeyboardMonitor;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.entity.ExtUserInfo;
import com.xunmeng.pinduoduo.timeline.entity.MarkInteractionReadSourceInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentResp;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.entity.PublishBroadcastModuleData;
import com.xunmeng.pinduoduo.timeline.entity.UserNameResponse;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.ClickGuideTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.MomentsRedEnvelopeTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.MomentsUgcLikeEnterTLTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.StarFriendAttachAvatarTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.StarFriendTipManager;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.manager.ProfileStarFriendManagerGuideController;
import com.xunmeng.pinduoduo.timeline.presenter.MomentsProfilePresenter;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.timeline.service.dd;
import com.xunmeng.pinduoduo.timeline.service.dk;
import com.xunmeng.pinduoduo.timeline.view.ProfileRefreshTipView;
import com.xunmeng.pinduoduo.ui.widget.IconFontUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@RegisterEvent({BotMessageConstants.MOMENTS_ADD_COMMENT, BotMessageConstants.MOMENTS_DELETE_COMMENT, BotMessageConstants.MOMENTS_ADD_LIKE, BotMessageConstants.MOMENTS_DELETE_LIKE, BotMessageConstants.MOMENTS_DELETE_INTERACTION, "moments_badge_update_like_and_comment", "PDDUpdateTimelineSingleGroupOrderStatusNotification", "moments_comment_selected_postcard_delete_changed", "im_update_user_remark_name", BotMessageConstants.LOGIN_USER_INFO, BotMessageConstants.MOMENTS_PUBLISH_STATUS_CHANGED, "moments_update_work_spec_and_timeline", "app_rich_update_component_com.xunmeng.pinduoduo.emoji", "PDDTimelineRedPacketOpenedFromH5", "PDDTimelineRedPacketOpenedFromNative", "PDDMomentsCommentUpdateFromH5", "moments_normal_invite_friends_resp", "moments_update_trend_by_normal_invite_friends", "PDDMomentsDelayRefreshOnShareSucc", "PDDMomentsDelayRefreshOnShareSuccFromH5", "PDDTimelineRedPacketOpenedUniqueFromNative", "PDD_MOMENT_PROFILE_UPDATE_CHATBLOCK", "MOMENTS_PROFILE_STAR_FRIEND_MANAGE_TIP_SHOW", "moments_template_invite_friends_resp", "moments_update_trend_by_force_refresh", "PDDMomentsForceScrollAndRefreshOnShareSucc", "kPDDFriendBeenBlockedNotficationFromH5", "kPDDFriendBeenUnblockedNotficationFromH5", "PDDFriendBeenDeletedNotficationFromH5", "MOMENTS_REFRESH_AT_INFO", "im_change_profile_setting", "MOMENTS_BATCH_ADD_LIKE", "moments_add_local_comment", "PDDMomentsForceRefreshFromH5", "PDDMomentsRemoveFooterFromLego", "PDDMomentsChangeInterestHiddenStatusFromLego"})
/* loaded from: classes6.dex */
public class MomentUserProfileFragmentNew extends BaseSocialFragment<TimelineInternalServiceImpl, com.xunmeng.pinduoduo.timeline.presenter.be, MomentsProfilePresenter, com.xunmeng.pinduoduo.timeline.new_moments.profile.a> implements View.OnClickListener, BaseLoadingListAdapter.OnLoadMoreListener, ProductListView.OnRefreshListener, com.xunmeng.pinduoduo.popup.page.a, com.xunmeng.pinduoduo.timeline.new_moments.profile.b.a, com.xunmeng.pinduoduo.timeline.presenter.be {
    private static final int aQ = ScreenUtil.dip2px(45.0f);
    private static final int aR = ScreenUtil.dip2px(38.0f);
    private static final int aS = ScreenUtil.dip2px(48.0f);
    private static final long aT = com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.send_rec_to_timeline_util_refresh_time", "500"), 500);
    private static final int bF = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("timeline.profile_auto_load_limit", GalerieService.APPID_OTHERS));
    private static final boolean bH = com.xunmeng.pinduoduo.social.common.util.ci.X();
    public static com.android.efix.a w;
    public boolean A;
    public String B;
    protected JSONObject C;
    protected com.xunmeng.pinduoduo.social.common.view.switchpanel.k D;
    protected com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e E;
    private String aU;
    private ProductListView aV;
    private View aW;
    private ProfileRefreshTipView aX;
    private com.xunmeng.pinduoduo.timeline.b.bd aY;
    private int aZ;
    private int bA;
    private ProfileStarFriendManagerGuideController bB;
    private ViewStub bC;
    private boolean bD;
    private int bG;
    private com.xunmeng.pinduoduo.social.common.view.switchpanel.l<Moment> bJ;
    private boolean bK;
    private int bL;
    private com.xunmeng.pinduoduo.timeline.redenvelope.b.a.a bM;
    private KeyboardMonitor ba;
    private ImpressionTracker bb;
    private IMService bc;
    private TimelineInternalService bd;
    private ExtUserInfo be;
    private MomentsUserProfileInfo bf;
    private long bh;
    private String bi;
    private String bj;
    private String bl;
    private String bm;
    private int bn;
    private String bo;
    private boolean bp;
    private int bq;
    private boolean br;
    private String bs;
    private View bu;
    private int bv;
    private boolean bw;
    private boolean bx;
    private int by;
    private boolean bz;
    @EventTrackInfo(key = "page_sn", value = "29446")
    private String pageSn;
    @EventTrackInfo(key = "profile_scene")
    private int profile_scene;
    @EventTrackInfo(key = "friend_scid")
    private String scid;
    @EventTrackInfo(key = "soc_from")
    private int sourceFrom;
    com.xunmeng.pinduoduo.timeline.h.w x;
    public boolean y;
    public boolean z;
    private final int bg = com.xunmeng.pinduoduo.social.common.e.a.b.d();
    private String bk = com.pushsdk.a.d;
    private final int bt = ScreenUtil.dip2px(80.0f);
    private int bE = 0;
    private final boolean bI = com.xunmeng.pinduoduo.social.common.util.ci.as();

    private void bN() {
        Bundle arguments;
        ForwardProps forwardProps;
        boolean z;
        int i;
        boolean z2;
        if (!com.android.efix.d.c(new Object[0], this, w, false, 15509).f1422a && (arguments = getArguments()) != null && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            String props = forwardProps.getProps();
            PLog.logI("Timeline.MomentUserProfileFragmentNew", "parseUserInfo: " + props, "0");
            cn(forwardProps);
            try {
                JSONObject jSONObject = new JSONObject(props);
                this.scid = jSONObject.optString("other_scid");
                this.aU = jSONObject.optString("broadcast_sn");
                if (TextUtils.isEmpty(this.scid)) {
                    this.bj = jSONObject.optString("uin");
                }
                this.bl = jSONObject.optString("chat_group_name");
                this.bm = jSONObject.optString("chat_group_id");
                this.bn = jSONObject.optInt("chat_group_tag");
                this.bk = jSONObject.optString("secret_key");
                this.sourceFrom = jSONObject.optInt("soc_from");
                if (Double.compare(jSONObject.optDouble("scale_ratio", 0.0d), 0.0d) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.br = z;
                this.B = jSONObject.optString("pmkt");
                if (com.xunmeng.pinduoduo.timeline.extension.b.b.a(this.scid)) {
                    i = 0;
                } else {
                    i = 1;
                }
                this.profile_scene = i;
                this.bs = jSONObject.optString("share_from_scid");
                this.bo = jSONObject.optString(BaseFragment.EXTRA_KEY_SCENE);
                this.bv = jSONObject.optInt("scroll_to_first_moment_scene", -1);
                if (jSONObject.optBoolean("need_like") && AbTest.instance().isFlowControl("ab_timeline_profile_need_like_6630", true)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.z = z2;
                this.by = jSONObject.optInt("unread_moments_number", 0);
                boolean optBoolean = jSONObject.optBoolean("need_unread_broadcast_num", false);
                this.bx = optBoolean;
                if (optBoolean) {
                    this.bv = 1;
                }
                cl(jSONObject.optInt("is_self") == 1);
                PLog.logI("Timeline.MomentUserProfileFragmentNew", "onCreate profile page isFromFirstPageDialog is " + this.br + ", profile_scene is " + this.profile_scene + ", scrollTopFirstMomentScene is " + this.bv + ", chatGroupId is " + this.bm, "0");
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                PLog.logI("Timeline.MomentUserProfileFragmentNew", "onCreate exception is " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
        }
    }

    private void bO(Message0 message0) {
        UserNameResponse userNameResponse;
        if (com.android.efix.d.c(new Object[]{message0}, this, w, false, 15513).f1422a) {
            return;
        }
        if (message0 != null && message0.payload != null) {
            if (TextUtils.equals(this.scid, message0.payload.optString("scid")) && (userNameResponse = (UserNameResponse) message0.payload.opt("user_name_entity")) != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007590\u0005\u0007%s", "0", userNameResponse.getDisplayName());
                ExtUserInfo extUserInfo = this.be;
                if (extUserInfo != null) {
                    extUserInfo.setRemarkName(userNameResponse.getRemarkName());
                    this.be.setDisplayName(userNameResponse.getDisplayName());
                }
                if (this.cG != 0) {
                    ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).notifyItemChanged(0);
                    return;
                }
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000758S", "0");
    }

    private void bP(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15517).f1422a) {
            return;
        }
        if (!bH) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000759t", "0");
            bQ();
            return;
        }
        PLog.logI("Timeline.MomentUserProfileFragmentNew", "refreshProfilePage with silent forceRefresh is " + z, "0");
        if (z) {
            bQ();
        } else if (this.cF != 0) {
            ((MomentsProfilePresenter) this.cF).requestFirstPageSilent(getContext(), this.scid, this.y, this.bj, this.bo, this.sourceFrom);
        }
    }

    private void bQ() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15518).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000759B", "0");
        showLoading(com.pushsdk.a.d, LoadingType.BLACK);
        ((MomentsProfilePresenter) this.cF).loadProfileCache(getContext(), this.scid);
        bY(true);
        ci(this);
    }

    private void bR() {
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, w, false, 15519).f1422a) {
            return;
        }
        PLog.logI("Timeline.MomentUserProfileFragmentNew", "requestUnReadMoments=" + this.bx, "0");
        MomentsUserProfileInfo momentsUserProfileInfo = this.bf;
        if (momentsUserProfileInfo != null && momentsUserProfileInfo.getBottomEmptyModule() != null) {
            z = true;
        } else {
            z = false;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075a2\u0005\u0007%s", "0", Boolean.valueOf(z));
        if (z) {
            return;
        }
        final int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.bf).h(b.f22949a).h(m.f23474a).j(0));
        if (this.bw) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075a3", "0");
            return;
        }
        boolean z2 = this.bx;
        if (z2 && b <= 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075a4", "0");
            return;
        }
        if (!z2) {
            b = this.by;
        }
        if (b > 0 && this.aV != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075a5", "0");
            this.bx = false;
            this.aV.post(new Runnable(this, b) { // from class: com.xunmeng.pinduoduo.timeline.w

                /* renamed from: a  reason: collision with root package name */
                private final MomentUserProfileFragmentNew f25048a;
                private final int b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25048a.aB(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25048a = this;
                    this.b = b;
                }
            });
        }
    }

    private void bS() {
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, w, false, 15520).f1422a) {
            return;
        }
        MomentsUserProfileInfo momentsUserProfileInfo = this.bf;
        if (momentsUserProfileInfo != null && momentsUserProfileInfo.getBottomEmptyModule() != null) {
            z = true;
        } else {
            z = false;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075a6\u0005\u0007%s", "0", Boolean.valueOf(z));
        if (z) {
            return;
        }
        if (this.bw) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075a7", "0");
        } else if (this.aV != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075a8", "0");
            this.aV.post(new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.x

                /* renamed from: a  reason: collision with root package name */
                private final MomentUserProfileFragmentNew f25081a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25081a.aA();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25081a = this;
                }
            });
        }
    }

    private void bT(MomentsUserProfileInfo momentsUserProfileInfo, boolean z) {
        if (com.android.efix.d.c(new Object[]{momentsUserProfileInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15521).f1422a) {
            return;
        }
        if (momentsUserProfileInfo == null && !z) {
            if (this.bf != null) {
                showNetworkErrorToast();
                return;
            } else {
                showErrorStateView(-1);
                return;
            }
        }
        if (!z) {
            ((MomentsProfilePresenter) this.cF).requestEditPopup(this, this.scid, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.y

                /* renamed from: a  reason: collision with root package name */
                private final MomentUserProfileFragmentNew f25082a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f25082a.az((JSONObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25082a = this;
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
        this.bf = momentsUserProfileInfo;
        com.xunmeng.pinduoduo.timeline.h.w wVar = this.x;
        if (wVar != null) {
            wVar.b(momentsUserProfileInfo);
        }
        if (this.bf != null) {
            this.be = momentsUserProfileInfo.getUserInfo();
        }
        if (this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).aA(momentsUserProfileInfo);
        }
    }

    private void bU() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15539).f1422a) {
            return;
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "Timeline.MomentUserProfileFragmentNew#visibleRunnable", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.ac

            /* renamed from: a  reason: collision with root package name */
            private final MomentUserProfileFragmentNew f22930a;

            @Override // java.lang.Runnable
            public void run() {
                this.f22930a.ax();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22930a = this;
            }
        }, 200L);
    }

    private void bV() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15541).f1422a) {
            return;
        }
        List<MarkInteractionReadSourceInfo> h = com.xunmeng.pinduoduo.timeline.b.bn.h();
        if (h != null && !h.isEmpty()) {
            MarkInteractionReadSourceInfo markInteractionReadSourceInfo = null;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(h);
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                MarkInteractionReadSourceInfo markInteractionReadSourceInfo2 = (MarkInteractionReadSourceInfo) V.next();
                if (this.sourceFrom == markInteractionReadSourceInfo2.getSocFrom()) {
                    markInteractionReadSourceInfo = markInteractionReadSourceInfo2;
                    break;
                }
            }
            if (markInteractionReadSourceInfo != null) {
                PLog.logI("Timeline.MomentUserProfileFragmentNew", "tryMarkTimelineInteractionRead:findConfigInfo=" + markInteractionReadSourceInfo.toString(), "0");
                bW(Integer.valueOf(markInteractionReadSourceInfo.getSource()));
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075aF", "0");
    }

    private void bW(Integer num) {
        if (!com.android.efix.d.c(new Object[]{num}, this, w, false, 15542).f1422a && !TextUtils.isEmpty(this.scid) && !TextUtils.isEmpty(this.aU)) {
            new TimelineInternalServiceImpl().markTimelineInteractionRead(requestTag(), this.aU, this.scid, 0L, num, c.f23024a);
        }
    }

    private void bX() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15545).f1422a) {
            return;
        }
        dc();
        ProductListView productListView = this.aV;
        if (productListView != null) {
            productListView.scrollToPosition(8);
            this.aV.smoothScrollToPosition(0);
        }
        j();
    }

    private void bY(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15546).f1422a) {
            return;
        }
        ((MomentsProfilePresenter) this.cF).requestUserMomentFirstPageInfo(getActivity(), this.scid, this.y, this.bj, this.bg, z, this.bk, this.sourceFrom, this.bx);
        PLog.logI("Timeline.MomentUserProfileFragmentNew", "check is mySelf socialSceneManager isMyScid is " + com.xunmeng.pinduoduo.timeline.extension.b.b.a(this.scid) + ", scid is " + this.scid, "0");
    }

    private void bZ(MomentsUserProfileInfo momentsUserProfileInfo) {
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{momentsUserProfileInfo}, this, w, false, 15547).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.timeline.extension.b.b.a(this.scid) && !com.aimi.android.common.auth.b.O(this.bj)) {
            z = false;
        }
        if (!z) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ba", "0");
            com.xunmeng.pinduoduo.social.common.star_friend.d.d(requestTag(), this.scid, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.d

                /* renamed from: a  reason: collision with root package name */
                private final MomentUserProfileFragmentNew f23097a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f23097a.av((JSONObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23097a = this;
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
            ca(momentsUserProfileInfo);
        }
    }

    private void ca(MomentsUserProfileInfo momentsUserProfileInfo) {
        if (com.android.efix.d.c(new Object[]{momentsUserProfileInfo}, this, w, false, 15548).f1422a) {
            return;
        }
        if (momentsUserProfileInfo.getOtherScid() == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075bb", "0");
            return;
        }
        MomentsUserProfileInfo.StarFriendInfo starFriendVo = momentsUserProfileInfo.getStarFriendVo();
        if (starFriendVo != null && !starFriendVo.isStarFriend() && !starFriendVo.isHistorySubscribeFriend()) {
            com.xunmeng.pinduoduo.timeline.b.bj.p(momentsUserProfileInfo.getOtherScid(), 1);
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075bc", "0");
        }
    }

    private void cb(com.xunmeng.pinduoduo.timeline.new_moments.profile.a aVar, List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> list, boolean z) {
        boolean z2;
        if (com.android.efix.d.c(new Object[]{aVar, list, new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15550).f1422a) {
            return;
        }
        if (aVar == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075bi", "0");
            return;
        }
        aVar.stopLoadingMore(true);
        if (list != null && !list.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        PLog.logI("Timeline.MomentUserProfileFragmentNew", "processLoadMoreData hasMoments is " + z2, "0");
        if (z2) {
            aVar.setHasMorePage(z);
            aVar.at(list, false);
            return;
        }
        PLog.logI("Timeline.MomentUserProfileFragmentNew", "processLoadMoreData  autoLoadCount is " + this.bG, "0");
        if (z) {
            int i = this.bG - 1;
            this.bG = i;
            if (i > 0) {
                onLoadMore();
                return;
            }
        }
        aVar.setHasMorePage(false);
        aVar.at(list, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean cc() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15551);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.aV != null && this.cG != 0) {
            int aC = ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).aC();
            ProductListView productListView = this.aV;
            int childLayoutPosition = productListView.getChildLayoutPosition(productListView.getChildAt(0));
            ProductListView productListView2 = this.aV;
            int childLayoutPosition2 = productListView2.getChildLayoutPosition(productListView2.getChildAt(productListView2.getChildCount() - 1));
            if (aC >= childLayoutPosition && aC <= childLayoutPosition2) {
                int i = aC - childLayoutPosition;
                if (i < 0 || i >= this.aV.getChildCount()) {
                    return false;
                }
                int top = this.aV.getChildAt(i).getTop();
                PLog.logI("Timeline.MomentUserProfileFragmentNew", "top=" + top + ",extraScrollHeight=" + this.bA, "0");
                return top == this.bA;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075bE", "0");
        }
        return false;
    }

    private void cd(Moment moment, Comment comment, int i) {
        ViewStub viewStub;
        if (com.android.efix.d.c(new Object[]{moment, comment, new Integer(i)}, this, w, false, 15559).f1422a) {
            return;
        }
        if (!this.bD && (viewStub = this.bC) != null) {
            ce(viewStub.inflate());
            this.bD = true;
        }
        aa(moment, comment, i);
    }

    private void ce(final View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, w, false, 15560).f1422a) {
            return;
        }
        this.E = (com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e) view.findViewById(R.id.pdd_res_0x7f09095a);
        com.xunmeng.pinduoduo.social.common.view.switchpanel.a.a aVar = new com.xunmeng.pinduoduo.social.common.view.switchpanel.a.a((BottomBoardContainer) view.findViewById(R.id.pdd_res_0x7f090352));
        if (this.E == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ca", "0");
        } else {
            this.D = com.xunmeng.pinduoduo.social.common.view.switchpanel.r.a(getContext()).s(this.E).n(this.ba).w(ImString.get(R.string.app_timeline_detail_comment_hint)).t(aVar).q(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.e
                private final MomentUserProfileFragmentNew b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view2) {
                    this.b.au(view2);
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
            }).o(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.f
                private final MomentUserProfileFragmentNew b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view2) {
                    this.b.at(view2);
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
            }).m(new com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.b(this, view) { // from class: com.xunmeng.pinduoduo.timeline.g
                private final MomentUserProfileFragmentNew b;
                private final View c;

                @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.b
                public void a() {
                    this.b.as(this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = view;
                }
            }).u(PanelStrategy.EMOTION_HOLD);
        }
    }

    private void cf(Moment moment, Comment comment) {
        if (com.android.efix.d.c(new Object[]{moment, comment}, this, w, false, 15561).f1422a) {
            return;
        }
        if (!this.bK && this.bJ == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ci", "0");
            this.bK = true;
            com.xunmeng.pinduoduo.social.common.view.switchpanel.l<Moment> c = com.xunmeng.pinduoduo.social.common.view.switchpanel.l.c(getContext());
            this.bJ = c;
            if (c == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075cj", "0");
                return;
            }
            c.h(ImString.get(R.string.app_timeline_detail_comment_hint)).e(this.ba).g(new l.a(this) { // from class: com.xunmeng.pinduoduo.timeline.h
                private final MomentUserProfileFragmentNew b;

                @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.l.a
                public void a(List list) {
                    this.b.O(list);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }).f(new l.b(this) { // from class: com.xunmeng.pinduoduo.timeline.i
                private final MomentUserProfileFragmentNew b;

                @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.l.b
                public void a(String str, List list) {
                    this.b.P(str, list);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }).d(new com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.b(this) { // from class: com.xunmeng.pinduoduo.timeline.j
                private final MomentUserProfileFragmentNew b;

                @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.b
                public void a() {
                    this.b.L();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
        cg(moment, comment);
    }

    private void cg(Moment moment, Comment comment) {
        int storageType;
        if (com.android.efix.d.c(new Object[]{moment, comment}, this, w, false, 15563).f1422a) {
            return;
        }
        if (moment != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cH\u0005\u0007%s", "0", moment.getBroadcastSn());
        }
        this.cQ = moment;
        this.cR = comment;
        com.xunmeng.pinduoduo.social.common.view.switchpanel.l<Moment> lVar = this.bJ;
        if (lVar != null) {
            if (moment == null) {
                storageType = 107;
            } else {
                storageType = moment.getStorageType();
            }
            lVar.n(storageType).i(com.xunmeng.pinduoduo.timeline.b.r.f(comment), moment);
        }
        View view = this.aW;
        if (view != null && view.getVisibility() == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.aW, 4);
        }
        EventTrackSafetyUtils.with(this).pageElSn(3664724).impr().track();
    }

    private void ch(final Context context, String str) {
        if (com.android.efix.d.c(new Object[]{context, str}, this, w, false, 15566).f1422a) {
            return;
        }
        if (context == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075di", "0");
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.amui.toast.a.e(str).v(IconFontUtils.getCommonIconFontDrawable(34.0f, ImString.get(R.string.app_timeline_toast_success_icon), ImString.getString((int) R.color.pdd_res_0x7f060086))).x(getContext());
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "MomentUserProfileFragment#openRunnable", new Runnable(this, context) { // from class: com.xunmeng.pinduoduo.timeline.k

            /* renamed from: a  reason: collision with root package name */
            private final MomentUserProfileFragmentNew f23463a;
            private final Context b;

            @Override // java.lang.Runnable
            public void run() {
                this.f23463a.ar(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23463a = this;
                this.b = context;
            }
        }, 2000L);
    }

    private void ci(LifecycleOwner lifecycleOwner) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, w, false, 15567).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.event.c.a().b(lifecycleOwner, new SocialOneForAllObserver() { // from class: com.xunmeng.pinduoduo.timeline.MomentUserProfileFragmentNew.5
            public static com.android.efix.a efixTag;

            @Override // com.xunmeng.pinduoduo.social.common.event.observer.SocialOneForAllObserver
            public void onDataSetChanged(List<com.xunmeng.pinduoduo.social.common.event.b> list) {
                if (com.android.efix.d.c(new Object[]{list}, this, efixTag, false, 15495).f1422a) {
                    return;
                }
                MomentUserProfileFragmentNew.this.cj(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cj(List<com.xunmeng.pinduoduo.social.common.event.b> list) {
        long g;
        boolean z = true;
        if (!com.android.efix.d.c(new Object[]{list}, this, w, false, 15568).f1422a && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            boolean z2 = false;
            boolean z3 = false;
            while (true) {
                if (V.hasNext()) {
                    com.xunmeng.pinduoduo.social.common.event.b bVar = (com.xunmeng.pinduoduo.social.common.event.b) V.next();
                    String f = bVar.f();
                    int d = bVar.d();
                    if (TextUtils.equals(this.scid, f)) {
                        if (d == 4) {
                            this.bk = com.pushsdk.a.d;
                            hideLoading();
                            break;
                        }
                        if (d == 8) {
                            this.bk = com.pushsdk.a.d;
                        } else if (d != 1 && d != 2) {
                            if (d == 10 || d == 11) {
                                hideLoading();
                            }
                        } else {
                            MomentsUserProfileInfo momentsUserProfileInfo = this.bf;
                            if (momentsUserProfileInfo != null && momentsUserProfileInfo.isSelfTimelineClose()) {
                                this.A = true;
                            } else if (!z3 && d != 2) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                        }
                        z2 = true;
                    }
                } else {
                    z = z2;
                    break;
                }
            }
            if (z) {
                showLoading(com.pushsdk.a.d, LoadingType.BLACK);
                ThreadPool threadPool = ThreadPool.getInstance();
                ThreadBiz threadBiz = ThreadBiz.PXQ;
                Runnable runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.l

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentUserProfileFragmentNew f23466a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f23466a.aq();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f23466a = this;
                    }
                };
                if (z3) {
                    g = com.xunmeng.pinduoduo.timeline.b.bn.f();
                } else {
                    g = com.xunmeng.pinduoduo.timeline.b.bn.g();
                }
                threadPool.uiTaskDelay(threadBiz, "Timeline.MomentUserProfileFragmentNew#checkRefreshDelay", runnable, g);
            }
        }
    }

    private void ck(Pair<Boolean, String> pair, boolean z, String str, boolean z2) {
        String str2;
        if (com.android.efix.d.c(new Object[]{pair, new Byte(z ? (byte) 1 : (byte) 0), str, new Byte(z2 ? (byte) 1 : (byte) 0)}, this, w, false, 15570).f1422a) {
            return;
        }
        if (pair != null && i()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075eD\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", pair.first, pair.second, Boolean.valueOf(z), str);
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) pair.first)) {
                if (z) {
                    ch(getContext(), str);
                    return;
                }
                if (z2) {
                    str2 = ImString.getString((int) R.string.app_timeline_profile_send_again_succ);
                } else {
                    str2 = (String) pair.second;
                }
                ToastUtil.showCustomToast(str2);
                return;
            }
            ToastUtil.showCustomToast((String) pair.second);
            if (z && AbTest.instance().isFlowControl("ab_timeline_direct_open_4850", true)) {
                ch(getContext(), null);
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075e4", "0");
    }

    private void cl(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15579).f1422a && TextUtils.isEmpty(this.scid) && TextUtils.isEmpty(this.bj) && z) {
            this.scid = com.xunmeng.pinduoduo.timeline.extension.b.b.b();
            PLog.logI("Timeline.MomentUserProfileFragmentNew", "scid is empty and is mySelf scid is " + this.scid, "0");
            if (TextUtils.isEmpty(this.scid)) {
                this.bj = com.aimi.android.common.auth.b.N();
                PLog.logI("Timeline.MomentUserProfileFragmentNew", "updateScidMySelf getScid is empty get uin is " + this.bj, "0");
            }
        }
    }

    private void cm() {
        if (!com.android.efix.d.c(new Object[0], this, w, false, 15580).f1422a && TextUtils.isEmpty(this.scid) && TextUtils.isEmpty(this.bj)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ff", "0");
            finish();
        }
    }

    private void cn(ForwardProps forwardProps) {
        if (!com.android.efix.d.c(new Object[]{forwardProps}, this, w, false, 15581).f1422a && !com.aimi.android.common.auth.b.K()) {
            if (forwardProps != null) {
                com.xunmeng.pinduoduo.api_login.b.a.a().b().i(getActivity(), forwardProps);
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075fq", "0");
            }
            finish();
        }
    }

    private void co(MomentsUserProfileInfo momentsUserProfileInfo) {
        if (com.android.efix.d.c(new Object[]{momentsUserProfileInfo}, this, w, false, 15582).f1422a || momentsUserProfileInfo == null) {
            return;
        }
        PLog.logI("Timeline.MomentUserProfileFragmentNew", "syncScid scid is " + this.scid + ", info.getOtherScid is " + momentsUserProfileInfo.getOtherScid(), "0");
        if (TextUtils.isEmpty(this.scid)) {
            this.scid = momentsUserProfileInfo.getOtherScid();
        } else {
            momentsUserProfileInfo.setOtherScid(this.scid);
        }
    }

    public void F(final boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15506).f1422a) {
            return;
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "MomentUserProfileFragment#continueRunnable", new Runnable(this, z) { // from class: com.xunmeng.pinduoduo.timeline.a

            /* renamed from: a  reason: collision with root package name */
            private final MomentUserProfileFragmentNew f22870a;
            private final boolean b;

            @Override // java.lang.Runnable
            public void run() {
                this.f22870a.aC(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22870a = this;
                this.b = z;
            }
        }, aT);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void G(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, w, false, 15512).f1422a) {
            return;
        }
        bO(message0);
        super.G(message0);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void H(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, w, false, 15514).f1422a || !TextUtils.equals(this.scid, str)) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.h.w wVar = this.x;
        if (wVar != null) {
            wVar.h(str, str2);
        }
        if (this.cG != 0) {
            dd.a(this.cG, ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).ai(), str, str2);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void I(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, this, w, false, 15515).f1422a) {
            return;
        }
        super.I(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        View view = null;
        if (layoutManager != null) {
            view = layoutManager.findViewByPosition(0);
        }
        if (view != null) {
            this.bq = -view.getTop();
            if (this.bE != 0) {
                this.bE = view.getHeight();
            }
        }
        if (this.x != null && !af()) {
            if (this.bq <= this.bt && view != null) {
                z = false;
            } else {
                z = true;
            }
            this.x.d(recyclerView.canScrollVertically(-1), z);
            this.x.c((this.bq > this.bt || view == null) ? true : true);
        }
        com.xunmeng.pinduoduo.timeline.redenvelope.b.a.a aVar = this.bM;
        if (aVar != null && aVar.b) {
            this.bM.f(recyclerView.canScrollVertically(-1));
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    /* renamed from: J */
    public MomentsProfilePresenter an() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15522);
        if (c.f1422a) {
            return (MomentsProfilePresenter) c.b;
        }
        return new MomentsProfilePresenter();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    /* renamed from: K */
    public com.xunmeng.pinduoduo.timeline.new_moments.profile.a am() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15523);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.timeline.new_moments.profile.a) c.b;
        }
        return new com.xunmeng.pinduoduo.timeline.new_moments.profile.a(this, this.br, this.B);
    }

    public void L() {
        if (!com.android.efix.d.c(new Object[0], this, w, false, 15526).f1422a && i() && al() != null && this.C != null && this.cG != 0) {
            int optInt = this.C.optInt("target_pos", -1);
            PLog.logI("Timeline.MomentUserProfileFragmentNew", "scrollRecyclerToPosition adapter pos is " + optInt, "0");
            ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).ao(SectionEvent.obtain("cell_action_com_bar_comment_arouse", optInt, this.C));
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void M(Moment moment, Comment comment, String str, String str2, List<ConversationInfo> list) {
        if (com.android.efix.d.c(new Object[]{moment, comment, str, str2, list}, this, w, false, 15527).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.E;
        if (eVar != null && eVar.getEtInput() != null) {
            this.E.getEtInput().setText(com.pushsdk.a.d);
            this.cO.clear();
            this.E.n(this.cO);
        }
        super.M(moment, comment, str, str2, list);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void N() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15529).f1422a) {
            return;
        }
        O(this.cO);
    }

    public void O(List<CommentPostcard> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, w, false, 15530).f1422a) {
            return;
        }
        EventTrackSafetyUtils.with(getContext()).pageElSn(3664724).click().track();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) >= this.cS) {
            ToastUtil.showCustomToast(ImString.format(R.string.app_timeline_comment_goods_mall_selected_limit_v2, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list))));
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar = this.D;
        if (kVar != null && kVar.s()) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).h(z.f25083a).f(aa.b);
        }
        com.xunmeng.pinduoduo.timeline.b.ar.a(this, list);
    }

    public void P(String str, List<CommentPostcard> list) {
        if (com.android.efix.d.c(new Object[]{str, list}, this, w, false, 15531).f1422a) {
            return;
        }
        this.cO.clear();
        if (list != null) {
            this.cO.addAll(list);
        }
        cZ(str);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void Q(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, w, false, 15571).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "scid", this.scid);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void R(String str) {
        EditText editText;
        int e;
        int e2;
        if (com.android.efix.d.c(new Object[]{str}, this, w, false, 15532).f1422a) {
            return;
        }
        aq(this.cQ);
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.E;
        if (eVar != null) {
            editText = eVar.getEtInput();
        } else {
            editText = null;
        }
        String str2 = StringUtil.get32UUID();
        if (com.xunmeng.pinduoduo.social.common.comment.e.a()) {
            Moment moment = this.cQ;
            Comment comment = this.cR;
            List<CommentPostcard> list = this.cO;
            if (this.bI) {
                e2 = this.bL;
            } else {
                e2 = com.xunmeng.pinduoduo.timeline.b.r.e(editText);
            }
            com.xunmeng.pinduoduo.social.common.comment.e.c(getContext(), com.xunmeng.pinduoduo.social.common.comment.aa.a(moment, comment, str, list, 0, e2), new com.xunmeng.pinduoduo.social.common.comment.z() { // from class: com.xunmeng.pinduoduo.timeline.MomentUserProfileFragmentNew.4
                public static com.android.efix.a f;

                @Override // com.xunmeng.pinduoduo.social.common.comment.z, com.xunmeng.pinduoduo.social.common.comment.v
                /* renamed from: d */
                public void a(com.xunmeng.pinduoduo.social.common.comment.y yVar) {
                    if (com.android.efix.d.c(new Object[]{yVar}, this, f, false, 15498).f1422a) {
                        return;
                    }
                    super.a(yVar);
                    if (MomentUserProfileFragmentNew.this.E != null && MomentUserProfileFragmentNew.this.E.getEtInput() != null) {
                        MomentUserProfileFragmentNew.this.E.getEtInput().setText(com.pushsdk.a.d);
                    }
                    MomentUserProfileFragmentNew.this.cO.clear();
                    MomentUserProfileFragmentNew.this.j();
                    if (!com.xunmeng.pinduoduo.social.common.util.ci.ar()) {
                        MomentUserProfileFragmentNew momentUserProfileFragmentNew = MomentUserProfileFragmentNew.this;
                        momentUserProfileFragmentNew.dg(momentUserProfileFragmentNew.cQ, yVar.f);
                    }
                }
            });
            return;
        }
        Moment moment2 = this.cQ;
        Comment comment2 = this.cR;
        List<CommentPostcard> list2 = this.cO;
        com.xunmeng.pinduoduo.timeline.service.ch chVar = this.cP;
        if (this.bI) {
            e = this.bL;
        } else {
            e = com.xunmeng.pinduoduo.timeline.b.r.e(editText);
        }
        com.xunmeng.pinduoduo.timeline.b.r.b(this, moment2, comment2, str, list2, str2, chVar, e, this.cV);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void S() {
        if (!com.android.efix.d.c(new Object[0], this, w, false, 15534).f1422a && isAdded()) {
            if (this.br && this.cH != null) {
                this.cH.onBackClick();
            } else {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).f(ab.b);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void T(CommentPostcard commentPostcard) {
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar;
        if (com.android.efix.d.c(new Object[]{commentPostcard}, this, w, false, 15536).f1422a) {
            return;
        }
        if (this.cO.remove(commentPostcard) && (eVar = this.E) != null) {
            eVar.n(this.cO);
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.l<Moment> lVar = this.bJ;
        if (lVar != null) {
            lVar.m(commentPostcard);
        }
    }

    public void U() {
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar;
        EditText etInput;
        if (com.android.efix.d.c(new Object[0], this, w, false, 15538).f1422a || (eVar = this.E) == null || (etInput = eVar.getEtInput()) == null || this.cQ == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.cT, this.cQ, new Pair(com.xunmeng.pinduoduo.aop_defensor.l.l(etInput.getText().toString()), new ArrayList(this.cO)));
    }

    public void V(MomentsUserProfileInfo momentsUserProfileInfo, boolean z) {
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{momentsUserProfileInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15540).f1422a) {
            return;
        }
        hideLoading();
        dismissErrorStateView();
        co(momentsUserProfileInfo);
        StringBuilder sb = new StringBuilder();
        sb.append("showMomentsUserProfileInfo cache is ");
        sb.append(z);
        sb.append(",pageInfo is null ");
        if (momentsUserProfileInfo != null) {
            z2 = false;
        }
        sb.append(z2);
        PLog.logI("Timeline.MomentUserProfileFragmentNew", sb.toString(), "0");
        bT(momentsUserProfileInfo, z);
        if (momentsUserProfileInfo != null && !z) {
            bZ(momentsUserProfileInfo);
            bV();
            com.xunmeng.pinduoduo.timeline.b.bl.c(getContext(), momentsUserProfileInfo, com.xunmeng.pinduoduo.timeline.b.bl.a(this.scid));
            if (!momentsUserProfileInfo.isCloseAccount()) {
                if (momentsUserProfileInfo.getUserInfo().isFriend()) {
                    ((ITimelineFriendsInternalService) Router.build("app_timeline_ITimelineFriendOperate").getGlobalService(ITimelineFriendsInternalService.class)).addFriend(com.xunmeng.pinduoduo.timeline.friends_manager.n.a(this.scid, momentsUserProfileInfo.getUserInfo()));
                } else {
                    ((ITimelineFriendsInternalService) Router.build("app_timeline_ITimelineFriendOperate").getGlobalService(ITimelineFriendsInternalService.class)).update(com.xunmeng.pinduoduo.timeline.friends_manager.n.a(this.scid, momentsUserProfileInfo.getUserInfo()), false);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.be
    public void W(MomentsUserProfileInfo momentsUserProfileInfo, boolean z) {
        if (com.android.efix.d.c(new Object[]{momentsUserProfileInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15543).f1422a || !i()) {
            return;
        }
        V(momentsUserProfileInfo, z);
        Y(momentsUserProfileInfo, z, momentsUserProfileInfo != null ? 1 : 2);
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.be
    public void X(MomentsUserProfileInfo momentsUserProfileInfo) {
        if (!com.android.efix.d.c(new Object[]{momentsUserProfileInfo}, this, w, false, 15544).f1422a && i() && momentsUserProfileInfo != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075aM", "0");
            V(momentsUserProfileInfo, false);
            if (this.cG != 0) {
                ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).au(momentsUserProfileInfo.getMomentSectionModels());
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.be
    public void Y(MomentResp momentResp, boolean z, int i) {
        boolean z2;
        boolean z3 = false;
        if (com.android.efix.d.c(new Object[]{momentResp, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i)}, this, w, false, 15549).f1422a) {
            return;
        }
        if (!i()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075bd", "0");
        } else if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        hideLoading();
                        dismissErrorStateView();
                        if (this.cG != 0) {
                            ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).stopLoadingMore(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> momentSectionModels = momentResp.getMomentSectionModels();
                this.bh = momentResp.getLast_timestamp();
                String cursor = momentResp.getCursor();
                this.bi = cursor;
                if (this.bh > 0 && !TextUtils.isEmpty(cursor)) {
                    z3 = true;
                }
                dismissErrorStateView();
                hideLoading();
                cb((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG, momentSectionModels, z3);
                PLog.logI("Timeline.MomentUserProfileFragmentNew", "onMomentsShow TYPE_LOAD_MORE_SUCCESS size is " + com.xunmeng.pinduoduo.aop_defensor.l.u(momentSectionModels) + ", hasMore is " + z3, "0");
                return;
            }
            if (this.cG != 0) {
                ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).stopLoadingMore(false);
            }
            hideLoading();
        } else {
            List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> momentSectionModels2 = momentResp.getMomentSectionModels();
            this.bh = momentResp.getLast_timestamp();
            String cursor2 = momentResp.getCursor();
            this.bi = cursor2;
            if (this.bh > 0 && !TextUtils.isEmpty(cursor2)) {
                z2 = true;
            } else {
                z2 = false;
            }
            dismissErrorStateView();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(momentSectionModels2) > 0) {
                z3 = true;
            }
            hideLoading();
            if (this.cG != 0) {
                ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).setHasMorePage(z2);
                ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).at(momentSectionModels2, true);
            }
            if (!z) {
                if (1 == this.bv) {
                    bR();
                } else if (this.z) {
                    bS();
                }
            }
            PLog.logI("Timeline.MomentUserProfileFragmentNew", "onMomentsShow TYPE_REFRESH_SUCCESS success is " + z3 + ", hasMore is " + z2, "0");
            if (!z && z2 && com.xunmeng.pinduoduo.aop_defensor.l.u(momentSectionModels2) < this.bg) {
                onLoadMore();
            }
            this.bG = bF;
        }
    }

    public void Z() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15555).f1422a) {
            return;
        }
        PLog.logI("Timeline.MomentUserProfileFragmentNew", "checkOnLoadMore lastTimestamp is " + this.bh + ", lastCursor is " + this.bi, "0");
        if (this.bh > 0 && !TextUtils.isEmpty(this.bi)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075bM", "0");
            onLoadMore();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public void a() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15508).f1422a || af()) {
            return;
        }
        this.cL.start(getLifecycle(), this.aV, this.cM).addTipManager(new ClickGuideTipManager(new com.xunmeng.pinduoduo.timeline.guidance.b.d())).addTipManager(new MomentsRedEnvelopeTipManager(new com.xunmeng.pinduoduo.timeline.guidance.b.c())).addTipManager(new StarFriendAttachAvatarTipManager(new com.xunmeng.pinduoduo.timeline.guidance.b.g())).addTipManager(new com.xunmeng.pinduoduo.timeline.guidance.base.r() { // from class: com.xunmeng.pinduoduo.timeline.MomentUserProfileFragmentNew.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f22857a;

            @Override // com.xunmeng.pinduoduo.timeline.guidance.base.r
            public AbstractTipManager<?> b() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f22857a, false, 15494);
                if (c.f1422a) {
                    return (AbstractTipManager) c.b;
                }
                return new MomentsUgcLikeEnterTLTipManager(new com.xunmeng.pinduoduo.timeline.guidance.b.a());
            }

            @Override // com.xunmeng.pinduoduo.timeline.guidance.base.r
            public boolean c() {
                return true;
            }
        }).addTipManager(new StarFriendTipManager(new com.xunmeng.pinduoduo.timeline.guidance.b.i())).end();
    }

    public void aa(Moment moment, Comment comment, int i) {
        if (com.android.efix.d.c(new Object[]{moment, comment, new Integer(i)}, this, w, false, 15562).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar = this.D;
        if (kVar != null && kVar.r()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ck", "0");
            j();
            return;
        }
        this.cQ = moment;
        this.cR = comment;
        com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar2 = this.D;
        if (kVar2 != null) {
            kVar2.n(ac(comment));
            this.D.p(moment.getStorageType());
            this.D.h();
        }
        ab(moment, i);
        View view = this.aW;
        if (view != null && view.getVisibility() == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.aW, 4);
        }
        EventTrackSafetyUtils.with(this).pageElSn(3664724).impr().track();
    }

    public void ab(Moment moment, int i) {
        String str;
        if (com.android.efix.d.c(new Object[]{moment, new Integer(i)}, this, w, false, 15564).f1422a) {
            return;
        }
        this.cO.clear();
        String str2 = com.pushsdk.a.d;
        if (moment == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cR", "0");
            return;
        }
        Pair pair = (Pair) com.xunmeng.pinduoduo.aop_defensor.l.h(this.cT, moment);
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
        PLog.logI("Timeline.MomentUserProfileFragmentNew", "setInputText draftText is " + str2 + ", postcardList is " + list, "0");
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.E;
        if (eVar != null) {
            EditText etInput = eVar.getEtInput();
            if (etInput != null) {
                etInput.setTag(moment);
                etInput.setTag(R.id.pdd_res_0x7f0902b4, Integer.valueOf(i));
                etInput.setText(str2);
                etInput.setSelection(com.xunmeng.pinduoduo.aop_defensor.l.m(str2));
            }
            this.E.n(list);
            if (list != null) {
                this.cO.addAll(list);
            }
        }
    }

    public String ac(Comment comment) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{comment}, this, w, false, 15565);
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

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.profile.b.a
    public void ag(FriendInfo friendInfo) {
        if (com.android.efix.d.c(new Object[]{friendInfo}, this, w, false, 15574).f1422a) {
            return;
        }
        ProfileStarFriendManagerGuideController profileStarFriendManagerGuideController = this.bB;
        if (profileStarFriendManagerGuideController != null) {
            profileStarFriendManagerGuideController.hide();
        }
        final boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.bf).h(p.f24377a).h(q.f24437a).j(false));
        EventTrackSafetyUtils.with(this).pageElSn(4561156).append("button_status", g).append("close_frds_manage_tip", ah()).click().track();
        final Context context = getContext();
        com.xunmeng.pinduoduo.social.common.star_friend.d.f(requestTag(), 10002, !g, friendInfo, new com.xunmeng.pinduoduo.social.common.service.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.MomentUserProfileFragmentNew.6
            public static com.android.efix.a c;

            @Override // com.xunmeng.pinduoduo.social.common.service.a
            public void a(int i, JSONObject jSONObject) {
                int i2;
                if (com.android.efix.d.c(new Object[]{new Integer(i), jSONObject}, this, c, false, 15503).f1422a || !com.xunmeng.pinduoduo.util.x.a(context)) {
                    return;
                }
                FragmentActivity activity = MomentUserProfileFragmentNew.this.getActivity();
                if (!g) {
                    i2 = R.string.app_timeline_star_friends_add_friends_setting_closed;
                } else if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(MomentUserProfileFragmentNew.this.bf).h(ad.f22931a).h(ae.f22932a).j(false))) {
                    i2 = R.string.app_timeline_star_friends_close_and_setting_opened;
                } else {
                    i2 = R.string.app_timeline_star_friends_close_and_setting_closed;
                }
                ActivityToastUtil.showActivityToast(activity, i2);
            }

            @Override // com.xunmeng.pinduoduo.social.common.service.a
            public void b(String str) {
                if (com.android.efix.d.c(new Object[]{str}, this, c, false, 15504).f1422a || !com.xunmeng.pinduoduo.util.x.a(context)) {
                    return;
                }
                FragmentActivity activity = MomentUserProfileFragmentNew.this.getActivity();
                if (TextUtils.isEmpty(str)) {
                    str = ImString.get(R.string.app_timeline_star_friends_push_setting_fail);
                }
                ActivityToastUtil.showActivityToast(activity, str);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void ai(com.xunmeng.pinduoduo.social.common.star_friend.a.b bVar) {
        MomentsUserProfileInfo.StarFriendInfo starFriendInfo;
        if (com.android.efix.d.c(new Object[]{bVar}, this, w, false, 15577).f1422a) {
            return;
        }
        super.ai(bVar);
        if (i() && this.cG != 0) {
            int d = bVar.d();
            if (d != 1) {
                if (d != 2) {
                    if (d != 3) {
                        if (d == 5) {
                            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g(bVar.i);
                            MomentsUserProfileInfo momentsUserProfileInfo = this.bf;
                            if (momentsUserProfileInfo != null) {
                                starFriendInfo = momentsUserProfileInfo.getStarFriendVo();
                            } else {
                                starFriendInfo = null;
                            }
                            if (starFriendInfo != null) {
                                starFriendInfo.setStarFriendPushEnable(g);
                            }
                            ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).a();
                            return;
                        }
                        return;
                    }
                    ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).aF(bVar.h, "manager");
                    return;
                }
                ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).aF(bVar.h, "REMOVE");
                return;
            }
            ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).aF(bVar.h, "add");
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.profile.b.a
    public void aj(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15578).f1422a) {
            return;
        }
        this.y = z;
        onPullRefresh();
    }

    @Override // com.xunmeng.pinduoduo.timeline.presenter.be
    public void ak(PublishBroadcastModuleData publishBroadcastModuleData) {
        if (com.android.efix.d.c(new Object[]{publishBroadcastModuleData}, this, w, false, 15583).f1422a || this.bM == null) {
            return;
        }
        if (publishBroadcastModuleData != null && com.xunmeng.pinduoduo.timeline.b.bc.a(this.scid, this.bf)) {
            this.bM.i(publishBroadcastModuleData);
            this.bM.e();
            this.bM.k();
            return;
        }
        this.bM.d();
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cA() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15587);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.popup.page.b.c(this);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void cB(Map map) {
        if (com.android.efix.d.c(new Object[]{map}, this, w, false, 15588).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.popup.page.b.d(this, map);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public PopupLoadResult cC(PopupInfoModel popupInfoModel) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{popupInfoModel}, this, w, false, 15589);
        if (c.f1422a) {
            return (PopupLoadResult) c.b;
        }
        return com.xunmeng.pinduoduo.popup.page.b.e(this, popupInfoModel);
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public void d(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, w, false, 15524).f1422a) {
            return;
        }
        this.bc = (IMService) Router.build("route_app_im_service").getModuleService(IMService.class);
        this.bd = new TimelineInternalServiceImpl();
        this.aX = (ProfileRefreshTipView) view.findViewById(R.id.pdd_res_0x7f090f39);
        this.bu = view.findViewById(R.id.pdd_res_0x7f091656);
        this.x = new com.xunmeng.pinduoduo.timeline.h.w(view, this, null, this.bm, this.bn, this.br);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090856);
        this.aW = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        if (this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).setPreLoading(true);
            ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).setOnBindListener(this);
            ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).setOnLoadMoreListener(this);
        }
        ProductListView productListView = (ProductListView) view.findViewById(R.id.pdd_res_0x7f09122e);
        this.aV = productListView;
        if (productListView != null) {
            this.cM = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09077e);
            this.aV.setTag(R.id.pdd_res_0x7f0902b8, this.cM);
            this.aV.setItemViewCacheSize(5);
            this.aV.setPullRefreshEnabled(false);
            this.aV.setOverScrollMode(2);
            this.aV.setAdapter(this.cG);
            this.aV.setLayoutManager(new ScrollLinearLayoutManager(getContext()));
            this.aV.setLoadWhenScrollSlow(false);
            this.aV.addOnScrollListener(this.cN);
            this.aV.setItemAnimator(null);
        }
        this.bb = new ImpressionTracker(new RecyclerViewTrackableManager(this.aV, this.cG, (ITrack) this.cG));
        this.bB = new ProfileStarFriendManagerGuideController(this);
        this.bC = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e6f);
        this.ba = new KeyboardMonitor(getContext());
        this.bM = new com.xunmeng.pinduoduo.timeline.redenvelope.b.a.a(this, view);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public void g(Moment moment, Comment comment, int i, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{moment, comment, new Integer(i), jSONObject}, this, w, false, 15558).f1422a) {
            return;
        }
        this.C = jSONObject;
        this.bL = i;
        if (this.bI) {
            cf(moment, comment);
        } else {
            cd(moment, comment, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.d
    public void j() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15537).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar = this.D;
        if (kVar != null) {
            kVar.j(true);
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.l<Moment> lVar = this.bJ;
        if (lVar != null) {
            lVar.j();
        }
        U();
        db();
        bU();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public void k(Moment moment, String str, int i, int i2) {
        if (com.android.efix.d.c(new Object[]{moment, str, new Integer(i), new Integer(i2)}, this, w, false, 15576).f1422a || moment == null) {
            return;
        }
        if (com.xunmeng.pinduoduo.social.common.comment.e.a()) {
            com.xunmeng.pinduoduo.social.common.comment.e.c(getContext(), com.xunmeng.pinduoduo.social.common.comment.aa.a(moment, null, str, null, i, i2), new com.xunmeng.pinduoduo.social.common.comment.z());
            return;
        }
        cX();
        com.xunmeng.pinduoduo.timeline.b.r.c(this, moment, null, str, Collections.emptyList(), cW(), this.cP, i, i2, this.cV);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public void m(Object obj) {
        Pair<Integer, Moment> aE;
        if (!com.android.efix.d.c(new Object[]{obj}, this, w, false, 15575).f1422a && (obj instanceof String)) {
            String str = (String) obj;
            if (!TextUtils.isEmpty(str) && this.cG != 0 && this.aV != null && (aE = ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).aE(str)) != null && com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) aE.first) >= 0) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) aE.first);
                if (this.aY == null) {
                    this.aY = new com.xunmeng.pinduoduo.timeline.b.bd();
                }
                this.aY.f(this.aV, b, true);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment, com.xunmeng.pinduoduo.social.common.apm.TimelineLifecycleFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, w, false, 15516).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        bQ();
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, w, false, 15510).f1422a) {
            return;
        }
        if (i != 888) {
            if (i != 999) {
                if (i != 1083) {
                    super.onActivityResult(i, i2, intent);
                } else if (intent == null) {
                } else {
                    String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "moments_comment_selected_postcard");
                    if (!TextUtils.isEmpty(f)) {
                        CommentPostcard commentPostcard = (CommentPostcard) JSONFormatUtils.fromJson(f, CommentPostcard.class);
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000757Y\u0005\u0007%s", "0", commentPostcard);
                        if (!this.cO.contains(commentPostcard)) {
                            com.xunmeng.pinduoduo.aop_defensor.l.C(this.cO, 0, commentPostcard);
                        }
                        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.E;
                        if (eVar != null) {
                            eVar.n(this.cO);
                        }
                        com.xunmeng.pinduoduo.social.common.view.switchpanel.l<Moment> lVar = this.bJ;
                        if (lVar != null) {
                            lVar.l(commentPostcard);
                        }
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000758o\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.cO)));
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000758v\u0005\u0007%s", "0", f);
                }
            } else if (this.bp && com.xunmeng.pinduoduo.timeline.b.bc.a(this.scid, this.bf) && i()) {
                if (this.cG != 0) {
                    ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).D();
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u000758w", "0");
                bY(false);
            }
        } else if (i2 == -1) {
            bY(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15535);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        j();
        EventTrackSafetyUtils.with(getContext()).pageElSn(5271235).click().track();
        return super.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 15533).f1422a) {
            return;
        }
        super.onBecomeVisible(z);
        if (z) {
            this.bb.startTracking();
        } else {
            this.bb.stopTracking();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
        View view;
        com.xunmeng.pinduoduo.timeline.redenvelope.b.a.a aVar;
        int i2 = 0;
        if (!com.android.efix.d.c(new Object[]{adapter, new Integer(i)}, this, w, false, 15553).f1422a && (view = this.aW) != null && view.getVisibility() != 4) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.aW, (i <= 80 || (aVar = this.bM) == null || aVar.b) ? 8 : 8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, w, false, 15528).f1422a) {
            return;
        }
        int id = view.getId();
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        if (id == R.id.pdd_res_0x7f090dd7) {
            S();
        } else if (id == R.id.pdd_res_0x7f090856) {
            bX();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, w, false, 15507).f1422a) {
            return;
        }
        super.onCreate(bundle);
        bN();
        cm();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.BaseTimelineFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15573).f1422a) {
            return;
        }
        super.onDestroy();
        if (this.bf != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075eO", "0");
            com.xunmeng.pinduoduo.timeline.b.bl.c(getContext(), this.bf, com.xunmeng.pinduoduo.timeline.b.bl.a(this.scid));
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15556).f1422a) {
            return;
        }
        PLog.logI("Timeline.MomentUserProfileFragmentNew", "onLoadMore lastTimestamp is " + this.bh + ", lastCursor is " + this.bi, "0");
        if (this.cF != 0) {
            if (!com.xunmeng.pinduoduo.timeline.b.bc.a(this.scid, this.bf) && !com.aimi.android.common.auth.b.O(this.bj)) {
                ((MomentsProfilePresenter) this.cF).requestOtherMomentList(getActivity(), this.bh, this.bi, this.scid, this.y, this.bg, false);
            } else {
                ((MomentsProfilePresenter) this.cF).requestMomentList(getActivity(), this.bh, this.bi, this.scid, this.y, this.bg, false);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, w, false, 15585).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.onPassivePullRefresh(this, i);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15557).f1422a) {
            return;
        }
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null && activity.isFinishing()) {
            if (this.cG != 0) {
                com.xunmeng.pinduoduo.social.common.util.ak.a(getContext(), ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).c());
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075bN", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15554).f1422a) {
            return;
        }
        bY(true);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        IMService iMService;
        if (com.android.efix.d.c(new Object[]{message0}, this, w, false, 15505).f1422a) {
            return;
        }
        super.onReceive(message0);
        String str = message0.name;
        char c = 65535;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -1938298211:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_badge_update_like_and_comment")) {
                    c = 1;
                    break;
                }
                break;
            case -1690542062:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineRedPacketOpenedFromNative")) {
                    c = 5;
                    break;
                }
                break;
            case -1687167045:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "kPDDFriendBeenUnblockedNotficationFromH5")) {
                    c = '\r';
                    break;
                }
                break;
            case -1447588347:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDD_MOMENT_PROFILE_UPDATE_CHATBLOCK")) {
                    c = 17;
                    break;
                }
                break;
            case -1408412852:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_USER_INFO)) {
                    c = 3;
                    break;
                }
                break;
            case -1222267389:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineRedPacketOpenedUniqueFromNative")) {
                    c = 6;
                    break;
                }
                break;
            case -1057282336:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDFriendBeenDeletedNotficationFromH5")) {
                    c = 15;
                    break;
                }
                break;
            case -745968670:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "kPDDFriendBeenBlockedNotficationFromH5")) {
                    c = '\f';
                    break;
                }
                break;
            case -304137570:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDMomentsDelayRefreshOnShareSuccFromH5")) {
                    c = '\b';
                    break;
                }
                break;
            case -164767578:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "im_change_profile_setting")) {
                    c = 14;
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
            case 1314869832:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTimelineRedPacketOpenedFromH5")) {
                    c = 4;
                    break;
                }
                break;
            case 1403006185:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDMomentsForceScrollAndRefreshOnShareSucc")) {
                    c = '\n';
                    break;
                }
                break;
            case 1548454311:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDMomentsDelayRefreshOnShareSucc")) {
                    c = '\t';
                    break;
                }
                break;
            case 1633017125:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "MOMENTS_PROFILE_STAR_FRIEND_MANAGE_TIP_SHOW")) {
                    c = 11;
                    break;
                }
                break;
            case 1762391620:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDMomentsChangeInterestHiddenStatusFromLego")) {
                    c = 16;
                    break;
                }
                break;
            case 1764264299:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "moments_update_trend_by_force_refresh")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (this.cG != 0) {
                    ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).aB(message0.payload);
                    return;
                }
                return;
            case 1:
            case 2:
                if (i()) {
                    MomentResp momentResp = (MomentResp) message0.payload.opt("timeline");
                    if (this.cG != 0 && momentResp != null && dk.a(this, ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).ai(), momentResp.getList())) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000757M", "0");
                        return;
                    }
                    return;
                }
                return;
            case 3:
                if (this.cG != 0) {
                    dd.a(this.cG, ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).ai(), com.xunmeng.pinduoduo.timeline.extension.b.b.b(), com.xunmeng.pinduoduo.timeline.extension.b.a.b());
                }
                this.bp = true;
                return;
            case 4:
            case 5:
                if (this.cG != 0) {
                    ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).H(message0.payload);
                    return;
                }
                return;
            case 6:
                if (message0.payload != null) {
                    String optString = message0.payload.optString("broadcast_sn");
                    String optString2 = message0.payload.optString("owner_scid");
                    if (!TextUtils.isEmpty(optString)) {
                        dd(this.bd, optString, optString2);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                if (TextUtils.equals(message0.payload.optString("signature"), this.cJ)) {
                    return;
                }
                bP(true);
                return;
            case '\b':
                String optString3 = message0.payload.optString("scid");
                PLog.logI("Timeline.MomentUserProfileFragmentNew", "receive message is " + message0.name + ", refresh scid is " + optString3, "0");
                if (!bH) {
                    F(true);
                    return;
                } else if (TextUtils.isEmpty(optString3)) {
                    F(true);
                    return;
                } else if (TextUtils.equals(optString3, this.scid)) {
                    F(false);
                    return;
                } else {
                    return;
                }
            case '\t':
                if (!bH) {
                    F(true);
                    return;
                } else {
                    F(false);
                    return;
                }
            case '\n':
                PLog.logI(com.pushsdk.a.d, "\u0005\u000757N", "0");
                F(true);
                return;
            case 11:
                if (i() && this.bB != null) {
                    String optString4 = message0.payload.optString("tip_text");
                    PLog.logI("Timeline.MomentUserProfileFragmentNew", "receive MOMENTS_PROFILE_STAR_FRIEND_MANAGE_TIP_SHOW,tipText=" + optString4, "0");
                    this.bB.tipText = optString4;
                    this.bB.findTargetView(this.aV);
                    return;
                }
                return;
            case '\f':
            case '\r':
            case 14:
            default:
                return;
            case 15:
                String optString5 = message0.payload.optString("scid");
                if (i() && TextUtils.equals(optString5, this.scid) && (iMService = this.bc) != null) {
                    iMService.postDeleteFriendMsg(optString5);
                    return;
                }
                return;
            case 16:
                if (i()) {
                    PLog.logI("Timeline.MomentUserProfileFragmentNew", "receive message is " + message0.name, "0");
                    F(true);
                    return;
                }
                return;
            case 17:
                boolean optBoolean = message0.payload.optBoolean("in_chat_block");
                PLog.logI("Timeline.MomentUserProfileFragmentNew", "update profile in chat block inChatBlock is " + optBoolean, "0");
                MomentsUserProfileInfo momentsUserProfileInfo = this.bf;
                if (momentsUserProfileInfo != null) {
                    momentsUserProfileInfo.setBlock(optBoolean);
                    com.xunmeng.pinduoduo.timeline.h.w wVar = this.x;
                    if (wVar != null) {
                        wVar.b(this.bf);
                    }
                    if (this.cG != 0) {
                        ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).aA(this.bf);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15552).f1422a) {
            return;
        }
        bY(true);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onSlide(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, w, false, 15572).f1422a) {
            return;
        }
        int dip2px = ScreenUtil.dip2px(5.0f);
        com.xunmeng.pinduoduo.timeline.h.w wVar = this.x;
        if (wVar != null) {
            wVar.c(i > dip2px);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15511).f1422a) {
            return;
        }
        super.onStart();
        if (this.A) {
            onRetry();
            this.A = false;
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public int p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 15525);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.bJ != null && this.bu != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075af", "0");
            int[] iArr = new int[2];
            this.bu.getLocationOnScreen(iArr);
            return (this.bJ.k() - this.bu.getBottom()) - com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1);
        }
        return this.cU;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 15586).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, w, false, 15584).f1422a) {
            return;
        }
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    static /* synthetic */ int aL(MomentUserProfileFragmentNew momentUserProfileFragmentNew, int i) {
        int i2 = momentUserProfileFragmentNew.aZ + i;
        momentUserProfileFragmentNew.aZ = i2;
        return i2;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.profile.b.a
    public void ae(final boolean z, final boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, w, false, 15569).f1422a) {
            return;
        }
        ExtUserInfo extUserInfo = this.be;
        String str = com.pushsdk.a.d;
        if (extUserInfo != null && this.bc != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075dS\u0005\u0007%s\u0005\u0007%s", "0", this.bk, Boolean.valueOf(extUserInfo.isBeApplied()));
            if (this.be.isBeApplied()) {
                SocialFriendOperatorRecord.a().b(this.scid, "accept", "profile");
                this.bc.acceptFriend(getContext(), this.scid, this.be.getAvatarNew(), this.be.getNickname(), this.be.getDisplayName(), "HOME_PAGE", new ModuleServiceCallback(this, z) { // from class: com.xunmeng.pinduoduo.timeline.n

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentUserProfileFragmentNew f23820a;
                    private final boolean b;

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onAction(Object obj) {
                        this.f23820a.ap(this.b, (Pair) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f23820a = this;
                        this.b = z;
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onError(int i, String str2) {
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str2);
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onError(int i, String str2, String str3) {
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str2, str3);
                    }
                });
                EventTrackSafetyUtils.with(getContext()).pageElSn(1413570).click().track();
                return;
            } else if (this.sourceFrom == 3 && TextUtils.isEmpty(this.scid) && !TextUtils.isEmpty(this.bj)) {
                ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_qr_code_out_time_text));
                return;
            } else {
                SocialFriendOperatorRecord.a().b(this.scid, "add", "profile");
                IMService iMService = this.bc;
                Context context = getContext();
                String str2 = this.scid;
                if (com.xunmeng.pinduoduo.timeline.b.g.b(this.bs, this.sourceFrom)) {
                    str = this.bs;
                }
                iMService.showAddFriendDialog(context, str2, str, com.xunmeng.pinduoduo.timeline.b.g.a(this.bo, this.sourceFrom, this.bs), this.bl, this.bm, new ModuleServiceCallback(this, z, z2) { // from class: com.xunmeng.pinduoduo.timeline.o

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentUserProfileFragmentNew f24376a;
                    private final boolean b;
                    private final boolean c;

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onAction(Object obj) {
                        this.f24376a.ao(this.b, this.c, (Pair) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24376a = this;
                        this.b = z;
                        this.c = z2;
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
                EventTrackSafetyUtils.with(getContext()).pageElSn(1413569).append("pmkt", this.B).append("scid", this.scid).click().track();
                return;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075du\u0005\u0007%s\u0005\u0007%s", "0", extUserInfo, this.bc);
    }

    public boolean ah() {
        ProfileStarFriendManagerGuideController profileStarFriendManagerGuideController = this.bB;
        if (profileStarFriendManagerGuideController != null && profileStarFriendManagerGuideController.isShowing) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void at(View view) {
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.E;
        if (eVar != null && eVar.getEtInput() != null) {
            cZ(com.xunmeng.pinduoduo.aop_defensor.l.l(this.E.getEtInput().getText().toString()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void az(JSONObject jSONObject) {
        com.xunmeng.pinduoduo.timeline.h.w wVar;
        if (jSONObject != null) {
            if (com.xunmeng.pinduoduo.timeline.b.ax.a(jSONObject) && isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity()) && (wVar = this.x) != null) {
                wVar.i();
            }
            com.xunmeng.pinduoduo.timeline.b.ax.b(this.scid);
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cz() {
        return !this.br;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aA() {
        int i;
        int i2;
        if (i() && this.cG != 0 && this.aV != null) {
            int aC = ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).aC();
            PLog.logI("Timeline.MomentUserProfileFragmentNew", "targetPos=" + aC, "0");
            dc();
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.bf).h(r.f24438a).j(false))) {
                i = aQ;
            } else {
                i = 0;
            }
            this.bA = i;
            if (this.aX != null) {
                this.aX.d((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.bf).h(s.f24686a).h(t.f24885a).j(com.pushsdk.a.d));
                this.aX.setOnRefreshAnimListener(new ProfileRefreshTipView.a() { // from class: com.xunmeng.pinduoduo.timeline.MomentUserProfileFragmentNew.3

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f22859a;

                    @Override // com.xunmeng.pinduoduo.timeline.view.ProfileRefreshTipView.a
                    public void c() {
                        if (!com.android.efix.d.c(new Object[0], this, f22859a, false, 15496).f1422a && MomentUserProfileFragmentNew.this.i()) {
                            MomentUserProfileFragmentNew momentUserProfileFragmentNew = MomentUserProfileFragmentNew.this;
                            momentUserProfileFragmentNew.bz = momentUserProfileFragmentNew.cc();
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.view.ProfileRefreshTipView.a
                    public void d(int i3, float f) {
                        if (!com.android.efix.d.c(new Object[]{new Integer(i3), new Float(f)}, this, f22859a, false, 15497).f1422a && MomentUserProfileFragmentNew.this.i() && MomentUserProfileFragmentNew.this.bz && MomentUserProfileFragmentNew.this.aV != null) {
                            MomentUserProfileFragmentNew.this.aV.scrollBy(0, i3);
                            MomentUserProfileFragmentNew.aL(MomentUserProfileFragmentNew.this, i3);
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.view.ProfileRefreshTipView.a
                    public void e() {
                        if (!com.android.efix.d.c(new Object[0], this, f22859a, false, 15500).f1422a && MomentUserProfileFragmentNew.this.i() && MomentUserProfileFragmentNew.this.bz && MomentUserProfileFragmentNew.this.aV != null) {
                            PLog.logI("Timeline.MomentUserProfileFragmentNew", "onHideAnimComplete:totalScrollByHeight=" + MomentUserProfileFragmentNew.this.aZ, "0");
                            MomentUserProfileFragmentNew.this.aV.scrollBy(0, MomentUserProfileFragmentNew.aS - MomentUserProfileFragmentNew.this.aZ);
                            MomentUserProfileFragmentNew.this.aZ = 0;
                        }
                    }
                });
                if (this.aX.c()) {
                    this.aX.a();
                    this.bA += aS;
                }
            }
            ProductListView productListView = this.aV;
            int childLayoutPosition = productListView.getChildLayoutPosition(productListView.getChildAt(0));
            ProductListView productListView2 = this.aV;
            if (aC <= productListView2.getChildLayoutPosition(productListView2.getChildAt(productListView2.getChildCount() - 1)) && (i2 = aC - childLayoutPosition) >= 0 && i2 < this.aV.getChildCount()) {
                this.aV.smoothScrollBy(0, this.aV.getChildAt(i2).getTop() - this.bA);
            }
            this.bw = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aB(int i) {
        int i2;
        int i3;
        int i4;
        if (i() && this.cG != 0 && this.aV != null) {
            int aC = ((com.xunmeng.pinduoduo.timeline.new_moments.profile.a) this.cG).aC();
            PLog.logI("Timeline.MomentUserProfileFragmentNew", "targetPos=" + aC, "0");
            dc();
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.bf).h(u.f24915a).j(false))) {
                i2 = aQ;
            } else {
                i2 = 0;
            }
            this.bA = i2;
            if (this.aX != null) {
                if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.be).h(v.f24916a).j(0)) == 1) {
                    i4 = R.string.app_timeline_male;
                } else {
                    i4 = R.string.app_timeline_female;
                }
                this.aX.b(ImString.getString(R.string.app_timeline_star_friend_unread_refresh_tip_text, ImString.get(i4), Integer.valueOf(i)));
                this.aX.setOnRefreshAnimListener(new ProfileRefreshTipView.a() { // from class: com.xunmeng.pinduoduo.timeline.MomentUserProfileFragmentNew.2

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f22858a;

                    @Override // com.xunmeng.pinduoduo.timeline.view.ProfileRefreshTipView.a
                    public void c() {
                        if (!com.android.efix.d.c(new Object[0], this, f22858a, false, 15499).f1422a && MomentUserProfileFragmentNew.this.i()) {
                            MomentUserProfileFragmentNew momentUserProfileFragmentNew = MomentUserProfileFragmentNew.this;
                            momentUserProfileFragmentNew.bz = momentUserProfileFragmentNew.cc();
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.view.ProfileRefreshTipView.a
                    public void d(int i5, float f) {
                        if (!com.android.efix.d.c(new Object[]{new Integer(i5), new Float(f)}, this, f22858a, false, 15501).f1422a && MomentUserProfileFragmentNew.this.i() && MomentUserProfileFragmentNew.this.bz && MomentUserProfileFragmentNew.this.aV != null) {
                            MomentUserProfileFragmentNew.this.aV.scrollBy(0, i5);
                            MomentUserProfileFragmentNew.aL(MomentUserProfileFragmentNew.this, i5);
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.view.ProfileRefreshTipView.a
                    public void e() {
                        if (!com.android.efix.d.c(new Object[0], this, f22858a, false, 15502).f1422a && MomentUserProfileFragmentNew.this.i() && MomentUserProfileFragmentNew.this.bz && MomentUserProfileFragmentNew.this.aV != null) {
                            PLog.logI("Timeline.MomentUserProfileFragmentNew", "onHideAnimComplete:totalScrollByHeight=" + MomentUserProfileFragmentNew.this.aZ, "0");
                            MomentUserProfileFragmentNew.this.aV.scrollBy(0, MomentUserProfileFragmentNew.aR - MomentUserProfileFragmentNew.this.aZ);
                            MomentUserProfileFragmentNew.this.aZ = 0;
                        }
                    }
                });
                if (this.aX.c()) {
                    this.aX.a();
                    this.bA += aR;
                }
            }
            ProductListView productListView = this.aV;
            int childLayoutPosition = productListView.getChildLayoutPosition(productListView.getChildAt(0));
            ProductListView productListView2 = this.aV;
            if (aC <= productListView2.getChildLayoutPosition(productListView2.getChildAt(productListView2.getChildCount() - 1)) && (i3 = aC - childLayoutPosition) >= 0 && i3 < this.aV.getChildCount()) {
                this.aV.smoothScrollBy(0, this.aV.getChildAt(i3).getTop() - this.bA);
            }
            this.bw = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aC(boolean z) {
        if (i()) {
            bP(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ao(boolean z, boolean z2, Pair pair) {
        ck(pair, z, ImString.getString((int) R.string.app_timeline_add_friend_ok_timeline), z2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ap(boolean z, Pair pair) {
        ck(pair, z, ImString.getString((int) R.string.app_timeline_accept_friend_ok_timeline), false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aq() {
        if (i()) {
            onRetry();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ar(Context context) {
        if (i()) {
            com.xunmeng.pinduoduo.timeline.b.ar.o(context, 0, 10002, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void as(View view) {
        L();
        this.cU = view.getTop() - this.bu.getBottom();
        PLog.logI("Timeline.MomentUserProfileFragmentNew", "onTopChanged bottomPanelContainerSpareTop is " + this.cU, "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void av(JSONObject jSONObject) {
        if (i()) {
            com.xunmeng.pinduoduo.timeline.b.aw.e(this.scid);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ax() {
        View view;
        if (i() && (view = this.aW) != null && view.getVisibility() == 4) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.aW, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void au(View view) {
        N();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    /* renamed from: ad */
    public ProductListView al() {
        return this.aV;
    }

    public boolean af() {
        return this.br;
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public int b() {
        return R.layout.pdd_res_0x7f0c06d1;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
    }
}
