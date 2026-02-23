package com.xunmeng.pinduoduo.timeline.moment_list.fragment;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.EditText;
import com.aimi.android.common.stat.ManualPV;
import com.aimi.android.common.util.ActivityToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.rich.BottomBoardContainer;
import com.xunmeng.pinduoduo.social.common.comment.aa;
import com.xunmeng.pinduoduo.social.common.comment.y;
import com.xunmeng.pinduoduo.social.common.comment.z;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.internal.RegisterEvent;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.common.view.ScrollLinearLayoutManager;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.l;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.PanelStrategy;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.KeyboardMonitor;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.r;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.timeline.b.ar;
import com.xunmeng.pinduoduo.timeline.moment_list.base.BaseMomentListChildFragment;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.timeline.service.ch;
import com.xunmeng.pinduoduo.timeline.service.dd;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@ManualPV
@RegisterEvent({BotMessageConstants.MOMENTS_ADD_COMMENT, BotMessageConstants.MOMENTS_DELETE_COMMENT, BotMessageConstants.MOMENTS_ADD_LIKE, BotMessageConstants.MOMENTS_DELETE_LIKE, "moments_badge_update_like_and_comment", "PDDUpdateTimelineSingleGroupOrderStatusNotification", "moments_comment_selected_postcard_delete_changed", "im_update_user_remark_name", "im_change_profile_setting", BotMessageConstants.LOGIN_USER_INFO, BotMessageConstants.MOMENTS_PUBLISH_STATUS_CHANGED, "moments_update_work_spec_and_timeline", "app_rich_update_component_com.xunmeng.pinduoduo.emoji", "PDDMomentsCommentUpdateFromH5", "moments_normal_invite_friends_resp", BotMessageConstants.MOMENTS_DELETE_INTERACTION, "PDDTimelineRedPacketOpenedFromH5", "PDDTimelineRedPacketOpenedFromNative", "PDDTimelineRedPacketOpenedUniqueFromNative", "moments_update_trend_by_force_refresh", "MOMENTS_BATCH_ADD_LIKE", "MOMENTS_REFRESH_AT_INFO", "moments_add_local_comment", "PDDMomentsForceRefreshFromH5", "PDDMomentsRemoveFooterFromLego", "MSG_MY_OWN_AVATAR_CHANGED", "msg_timeline_ignore_single_mall_trends", "msg_timeline_ignore_all_mall_trends", "msg_timeline_follow_mall_trends", "msg_timeline_ignore_all_mall_from_lego"})
/* loaded from: classes6.dex */
public class MomentListChildFragment extends BaseMomentListChildFragment {
    public static com.android.efix.a Z;
    private boolean aA;
    private View aB;
    private int aD;
    private l<Moment> aE;
    private boolean aF;
    protected com.xunmeng.pinduoduo.social.common.view.switchpanel.k aa;
    protected com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e ab;
    private KeyboardMonitor ay;
    private ViewStub az;
    private final boolean aC = ci.as();
    private final TimelineInternalService aG = new TimelineInternalServiceImpl();

    private void aH(final View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, Z, false, 16694).f1422a) {
            return;
        }
        this.ab = (com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e) view.findViewById(R.id.pdd_res_0x7f09095a);
        com.xunmeng.pinduoduo.social.common.view.switchpanel.a.a aVar = new com.xunmeng.pinduoduo.social.common.view.switchpanel.a.a((BottomBoardContainer) view.findViewById(R.id.pdd_res_0x7f090352));
        if (this.ab == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075hU", "0");
        } else {
            this.aa = r.a(getContext()).s(this.ab).n(this.ay).w(ImString.get(R.string.app_timeline_detail_comment_hint)).t(aVar).q(new q(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_list.fragment.b
                private final MomentListChildFragment b;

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
            }).o(new q(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_list.fragment.c
                private final MomentListChildFragment b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view2) {
                    this.b.as(view2);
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
            }).m(new com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.b(this, view) { // from class: com.xunmeng.pinduoduo.timeline.moment_list.fragment.d
                private final MomentListChildFragment b;
                private final View c;

                @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.b
                public void a() {
                    this.b.ar(this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = view;
                }
            }).u(PanelStrategy.EMOTION_HOLD);
        }
    }

    private void aI(Moment moment, Comment comment) {
        if (com.android.efix.d.c(new Object[]{moment, comment}, this, Z, false, 16706).f1422a) {
            return;
        }
        if (!this.aF && this.aE == null) {
            this.aF = true;
            l<Moment> c = l.c(getContext());
            this.aE = c;
            if (c == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075is", "0");
                return;
            }
            c.h(ImString.get(R.string.app_timeline_detail_comment_hint)).e(this.ay).g(new l.a(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_list.fragment.g
                private final MomentListChildFragment b;

                @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.l.a
                public void a(List list) {
                    this.b.ae(list);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }).f(new l.b(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_list.fragment.h
                private final MomentListChildFragment b;

                @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.l.b
                public void a(String str, List list) {
                    this.b.ag(str, list);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }).d(new com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.b(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_list.fragment.i
                private final MomentListChildFragment b;

                @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.b
                public void a() {
                    this.b.ac();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
        aj(moment, comment);
    }

    private void aJ(Moment moment, Comment comment, int i) {
        ViewStub viewStub;
        if (com.android.efix.d.c(new Object[]{moment, comment, new Integer(i)}, this, Z, false, 16708).f1422a) {
            return;
        }
        if (!this.aA && (viewStub = this.az) != null) {
            aH(viewStub.inflate());
            this.aA = true;
        }
        ah(moment, comment, i);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void H(String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, Z, false, 16714).f1422a && W() && this.cG != 0 && i()) {
            dd.a(this.cG, this.cG.ai(), str, str2);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void M(Moment moment, Comment comment, String str, String str2, List<ConversationInfo> list) {
        if (com.android.efix.d.c(new Object[]{moment, comment, str, str2, list}, this, Z, false, 16697).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.ab;
        if (eVar != null && eVar.getEtInput() != null) {
            this.ab.getEtInput().setText(com.pushsdk.a.d);
            this.cO.clear();
            this.ab.n(this.cO);
        }
        super.M(moment, comment, str, str2, list);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void N() {
        if (com.android.efix.d.c(new Object[0], this, Z, false, 16699).f1422a) {
            return;
        }
        ae(this.cO);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void R(String str) {
        EditText editText;
        int e;
        int e2;
        if (com.android.efix.d.c(new Object[]{str}, this, Z, false, 16701).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.ab;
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
            if (this.aC) {
                e2 = this.aD;
            } else {
                e2 = com.xunmeng.pinduoduo.timeline.b.r.e(editText);
            }
            com.xunmeng.pinduoduo.social.common.comment.e.c(getContext(), aa.a(moment, comment, str, list, 0, e2), new z() { // from class: com.xunmeng.pinduoduo.timeline.moment_list.fragment.MomentListChildFragment.1
                public static com.android.efix.a f;

                @Override // com.xunmeng.pinduoduo.social.common.comment.z, com.xunmeng.pinduoduo.social.common.comment.v
                /* renamed from: d */
                public void a(y yVar) {
                    if (com.android.efix.d.c(new Object[]{yVar}, this, f, false, 16689).f1422a) {
                        return;
                    }
                    super.a(yVar);
                    if (MomentListChildFragment.this.ab != null && MomentListChildFragment.this.ab.getEtInput() != null) {
                        MomentListChildFragment.this.ab.getEtInput().setText(com.pushsdk.a.d);
                        MomentListChildFragment.this.ab.n(MomentListChildFragment.this.cO);
                    }
                    MomentListChildFragment.this.cO.clear();
                    MomentListChildFragment.this.j();
                    if (!ci.ar()) {
                        MomentListChildFragment momentListChildFragment = MomentListChildFragment.this;
                        momentListChildFragment.dg(momentListChildFragment.cQ, yVar.f);
                    }
                }
            });
            return;
        }
        Moment moment2 = this.cQ;
        Comment comment2 = this.cR;
        List<CommentPostcard> list2 = this.cO;
        ch chVar = this.cP;
        if (this.aC) {
            e = this.aD;
        } else {
            e = com.xunmeng.pinduoduo.timeline.b.r.e(editText);
        }
        com.xunmeng.pinduoduo.timeline.b.r.b(this, moment2, comment2, str, list2, str2, chVar, e, this.cV);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void T(CommentPostcard commentPostcard) {
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar;
        if (com.android.efix.d.c(new Object[]{commentPostcard}, this, Z, false, 16702).f1422a) {
            return;
        }
        if (this.cO.remove(commentPostcard) && (eVar = this.ab) != null) {
            eVar.n(this.cO);
        }
        l<Moment> lVar = this.aE;
        if (lVar != null) {
            lVar.m(commentPostcard);
        }
    }

    public void ac() {
        if (!com.android.efix.d.c(new Object[0], this, Z, false, 16695).f1422a && i() && al() != null && this.cK != null && this.cG != 0) {
            int optInt = this.cK.optInt("target_pos", -1);
            PLog.logI("Timeline.MomentListChildFragment", "scrollRecyclerToPosition adapter pos is " + optInt, "0");
            this.cG.ao(SectionEvent.obtain("cell_action_com_bar_comment_arouse", optInt, this.cK));
        }
    }

    public void ad() {
        if (com.android.efix.d.c(new Object[0], this, Z, false, 16696).f1422a) {
            return;
        }
        if (this.ab == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075im", "0");
        } else if (i() && al() != null) {
            if (this.cK != null && this.cG != 0) {
                int optInt = this.cK.optInt("target_pos", -1);
                PLog.logI("Timeline.MomentListChildFragment", "scrollRecyclerToPosition adapter pos is " + optInt, "0");
                this.cG.ao(SectionEvent.obtain("cell_action_com_bar_comment_arouse", optInt, this.cK));
            }
            if (this.cG != 0) {
                this.cG.a();
            }
        }
    }

    public void ae(List<CommentPostcard> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, Z, false, 16700).f1422a) {
            return;
        }
        EventTrackSafetyUtils.with(getContext()).pageElSn(3664724).click().track();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) >= this.cS) {
            ActivityToastUtil.showActivityToast(getActivity(), ImString.format(R.string.app_timeline_comment_goods_mall_selected_limit_v2, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list))));
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar = this.aa;
        if (kVar != null && kVar.s()) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).h(e.f23762a).f(f.b);
        }
        ar.a(this, list);
    }

    public void af() {
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar;
        EditText etInput;
        if (com.android.efix.d.c(new Object[0], this, Z, false, 16704).f1422a || (eVar = this.ab) == null || (etInput = eVar.getEtInput()) == null || this.cQ == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.cT, this.cQ, new Pair(com.xunmeng.pinduoduo.aop_defensor.l.l(etInput.getText().toString()), new ArrayList(this.cO)));
    }

    public void ag(String str, List<CommentPostcard> list) {
        if (com.android.efix.d.c(new Object[]{str, list}, this, Z, false, 16707).f1422a) {
            return;
        }
        this.cO.clear();
        if (list != null) {
            this.cO.addAll(list);
        }
        cZ(str);
    }

    public void ah(Moment moment, Comment comment, int i) {
        if (com.android.efix.d.c(new Object[]{moment, comment, new Integer(i)}, this, Z, false, 16709).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar = this.aa;
        if (kVar != null && kVar.r()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075it", "0");
            j();
            return;
        }
        this.cQ = moment;
        this.cR = comment;
        com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar2 = this.aa;
        if (kVar2 != null) {
            kVar2.n(ao(comment));
            this.aa.p(moment.getStorageType());
            this.aa.h();
        }
        ak(moment, i);
        EventTrackSafetyUtils.with(this).pageElSn(3664724).impr().track();
    }

    public void aj(Moment moment, Comment comment) {
        int storageType;
        if (com.android.efix.d.c(new Object[]{moment, comment}, this, Z, false, 16710).f1422a) {
            return;
        }
        this.cQ = moment;
        this.cR = comment;
        l<Moment> lVar = this.aE;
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

    public void ak(Moment moment, int i) {
        String str;
        if (com.android.efix.d.c(new Object[]{moment, new Integer(i)}, this, Z, false, 16711).f1422a) {
            return;
        }
        this.cO.clear();
        String str2 = com.pushsdk.a.d;
        if (moment == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075iX", "0");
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
        PLog.logI("Timeline.MomentListChildFragment", "setInputText draftText is " + str2 + ", postcardList is " + list, "0");
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.ab;
        if (eVar != null) {
            EditText etInput = eVar.getEtInput();
            if (etInput != null) {
                etInput.setTag(moment);
                etInput.setTag(R.id.pdd_res_0x7f0902b4, Integer.valueOf(i));
                etInput.setText(str2);
                etInput.setSelection(com.xunmeng.pinduoduo.aop_defensor.l.m(str2));
            }
            this.ab.n(list);
            if (list != null) {
                this.cO.addAll(list);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.BaseMomentListChildFragment, com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public com.xunmeng.pinduoduo.timeline.c.j am() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Z, false, 23539);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.timeline.c.j) c.b;
        }
        return new com.xunmeng.pinduoduo.timeline.moment_list.a.b(this);
    }

    public String ao(Comment comment) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{comment}, this, Z, false, 16712);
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

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public void d(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, Z, false, 16691).f1422a) {
            return;
        }
        this.x = (ProductListView) view.findViewById(R.id.pdd_res_0x7f09122b);
        this.x.setPullRefreshEnabled(false);
        this.x.setOverScrollMode(2);
        this.x.setVerticalScrollBarEnabled(false);
        this.x.setOnRefreshListener(this);
        this.x.setItemAnimator(null);
        if (this.cG != 0) {
            this.cG.setPreLoading(true);
            this.cG.setOnBindListener(this);
            this.cG.setOnLoadMoreListener(this);
        }
        this.x.setAdapter(this.cG);
        this.x.setLayoutManager(new ScrollLinearLayoutManager(getContext()));
        this.x.setLoadWhenScrollSlow(false);
        this.x.addOnScrollListener(this.cN);
        if (F() != null) {
            RecyclerViewTrackableManager recyclerViewTrackableManager = new RecyclerViewTrackableManager(this.x, this.cG, F());
            recyclerViewTrackableManager.setTrackEndEnabled(true);
            this.y = new ImpressionTracker(recyclerViewTrackableManager);
        }
        this.D.h(view);
        this.aB = view.findViewById(R.id.pdd_res_0x7f090472);
        this.x.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_list.fragment.a

            /* renamed from: a  reason: collision with root package name */
            private final MomentListChildFragment f23761a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f23761a.au(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23761a = this;
            }
        });
        this.az = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e6f);
        this.ay = new KeyboardMonitor(getContext());
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public void g(Moment moment, Comment comment, int i, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{moment, comment, new Integer(i), jSONObject}, this, Z, false, 16705).f1422a) {
            return;
        }
        this.cK = jSONObject;
        this.aD = i;
        if (this.aC) {
            aI(moment, comment);
        } else {
            aJ(moment, comment, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.d
    public void j() {
        if (com.android.efix.d.c(new Object[0], this, Z, false, 16703).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar = this.aa;
        if (kVar != null) {
            kVar.j(true);
        }
        l<Moment> lVar = this.aE;
        if (lVar != null) {
            lVar.j();
        }
        af();
        db();
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, Z, false, 16713).f1422a) {
            return;
        }
        if (i == 1083) {
            if (intent == null) {
                return;
            }
            String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "moments_comment_selected_postcard");
            if (!TextUtils.isEmpty(f)) {
                CommentPostcard commentPostcard = (CommentPostcard) JSONFormatUtils.fromJson(f, CommentPostcard.class);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075j4\u0005\u0007%s", "0", commentPostcard);
                if (!this.cO.contains(commentPostcard)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.C(this.cO, 0, commentPostcard);
                }
                com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.ab;
                if (eVar != null) {
                    eVar.n(this.cO);
                }
                l<Moment> lVar = this.aE;
                if (lVar != null) {
                    lVar.l(commentPostcard);
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075j5\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.cO)));
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075j6\u0005\u0007%s", "0", f);
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, Z, false, 16698).f1422a) {
            return;
        }
        int id = view.getId();
        if (!com.xunmeng.pinduoduo.util.aa.a() && id == R.id.pdd_res_0x7f0918c0) {
            N();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r1, "moments_update_trend_by_force_refresh") != false) goto L9;
     */
    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.BaseMomentListChildFragment, com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(com.xunmeng.pinduoduo.basekit.message.Message0 r7) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.timeline.moment_list.fragment.MomentListChildFragment.onReceive(com.xunmeng.pinduoduo.basekit.message.Message0):void");
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public int p() {
        View view;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Z, false, 16693);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.aE != null && (view = this.aB) != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            this.cU = (this.aE.k() - this.aB.getBottom()) - com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1);
        }
        return this.cU;
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.BaseMomentListChildFragment
    public com.xunmeng.pinduoduo.timeline.moment_list.a.a F() {
        return (com.xunmeng.pinduoduo.timeline.moment_list.a.a) this.cG;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void as(View view) {
        com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e eVar = this.ab;
        if (eVar != null && eVar.getEtInput() != null) {
            cZ(com.xunmeng.pinduoduo.aop_defensor.l.l(this.ab.getEtInput().getText().toString()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean au(View view, MotionEvent motionEvent) {
        com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar = this.aa;
        if (kVar != null && kVar.r()) {
            j();
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ar(View view) {
        ad();
        this.cU = view.getTop() - this.aB.getBottom();
        PLog.logI("Timeline.MomentListChildFragment", "onTopChanged bottomPanelContainerSpareTop is " + this.cU, "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void at(View view) {
        N();
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.BaseMomentListChildFragment
    public com.xunmeng.pinduoduo.timeline.c.j J() {
        return this.cG;
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public int b() {
        return R.layout.pdd_res_0x7f0c0646;
    }
}
