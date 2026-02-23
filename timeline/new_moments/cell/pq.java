package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.LinearLayoutManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.amui.flexibleview.a.a;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.view.AvatarCombineLayout2;
import com.xunmeng.pinduoduo.social.common.view.OverHorizontalScrollView;
import com.xunmeng.pinduoduo.timeline.entity.Friend;
import com.xunmeng.pinduoduo.timeline.entity.FriendOpRedEnvelopeModuleData;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class pq extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.b.m> implements com.xunmeng.pinduoduo.social.common.view.q {
    private final RoundedImageView P;
    private final TextView Q;
    private final TextView R;
    private final FlexibleTextView S;
    private final TextView T;
    private final FlexibleConstraintLayout U;
    private final RoundedImageView V;
    private final TextView W;
    private final IconSVGView X;
    private final AvatarCombineLayout2 Y;
    private final ViewStub Z;
    private AvatarCombineLayout2 aa;
    private ProductListView ab;
    private View ac;
    private TextView ad;
    private OverHorizontalScrollView ae;
    private ImageView af;
    private com.xunmeng.pinduoduo.timeline.new_moments.a.a ag;
    private List<String> ah;
    private FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo ai;
    private int aj;
    public final View f;
    public View g;
    public FriendOpRedEnvelopeModuleData h;
    private final String s;
    private final String t;

    private void ak() {
        View view = this.g;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
        View view2 = this.f;
        if (view2 != null) {
            view2.setAlpha(1.0f);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 0);
        }
        List list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.h).h(pr.f24229a).j(new ArrayList(0));
        CollectionUtils.removeNull(list);
        if (list.isEmpty()) {
            z(false);
            return;
        }
        z(true);
        au((FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
        this.ai = (FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        if (!TextUtils.isEmpty(this.h.getOpenedBroadcastSn())) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo redEnvelopeItemInfo = (FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo) V.next();
                if (TextUtils.equals(this.h.getOpenedBroadcastSn(), redEnvelopeItemInfo.getBroadcastSn())) {
                    this.ai = redEnvelopeItemInfo;
                }
            }
        }
        at(this.ai);
    }

    private void al() {
        View view = this.g;
        if (view != null && this.f != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = ScreenUtil.dip2px(255.0f);
            this.g.setLayoutParams(layoutParams);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.g, 0);
            this.g.setAlpha(1.0f);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 4);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ko", "0");
    }

    private void am() {
        if (this.g != null && this.f != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setInterpolator(new DecelerateInterpolator());
            ofFloat.setDuration(300L);
            final int height = this.f.getHeight();
            final ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
            final int dip2px = ScreenUtil.dip2px(255.0f);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this, layoutParams, height, dip2px) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ps

                /* renamed from: a  reason: collision with root package name */
                private final pq f24230a;
                private final ViewGroup.LayoutParams b;
                private final int c;
                private final int d;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f24230a.r(this.b, this.c, this.d, valueAnimator);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24230a = this;
                    this.b = layoutParams;
                    this.c = height;
                    this.d = dip2px;
                }
            });
            ofFloat.addListener(new com.xunmeng.pinduoduo.social.common.k.a() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.pq.1
                @Override // com.xunmeng.pinduoduo.social.common.k.a, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (!com.xunmeng.pinduoduo.util.a.c(pq.this.itemView.getContext())) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(pq.this.f, 4);
                        layoutParams.height = dip2px;
                        pq.this.g.setLayoutParams(layoutParams);
                    }
                }
            });
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.g, 0);
            ofFloat.start();
            FriendOpRedEnvelopeModuleData friendOpRedEnvelopeModuleData = this.h;
            if (friendOpRedEnvelopeModuleData != null) {
                friendOpRedEnvelopeModuleData.setShowAnimator(false);
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(as());
                while (V.hasNext()) {
                    this.ah.add(((Friend) V.next()).getScid());
                }
                EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(7513289).append("impr_scid_list", (Object) this.ah).append("impr_scid_num", com.xunmeng.pinduoduo.aop_defensor.l.u(this.ah)).impr().track();
                EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(7513291).append("impr_scid_list", (Object) this.ah).append("impr_scid_num", com.xunmeng.pinduoduo.aop_defensor.l.u(this.ah)).append("scid_list", (Object) this.ah).append("scid_num", com.xunmeng.pinduoduo.aop_defensor.l.u(this.ah)).impr().track();
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075kz", "0");
    }

    private void an() {
        if (this.h == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kZ", "0");
            return;
        }
        if (this.g == null) {
            this.g = this.itemView.findViewById(R.id.pdd_res_0x7f0907d2);
            this.aa = (AvatarCombineLayout2) this.itemView.findViewById(R.id.pdd_res_0x7f0902ff);
            com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091bf2), ImString.getString((int) R.string.app_timeline_friend_red_envelope_sub_module_title));
            com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.itemView.findViewById(R.id.pdd_res_0x7f09169b), ImString.getString((int) R.string.app_timeline_friend_red_envelope_sub_module_sub_title));
            this.itemView.findViewById(R.id.pdd_res_0x7f090a16).setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.pt
                private final pq b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view) {
                    this.b.q(view);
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
                public void onClick(View view) {
                    com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
                }
            });
            ProductListView productListView = (ProductListView) this.itemView.findViewById(R.id.pdd_res_0x7f09145d);
            this.ab = productListView;
            productListView.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
            com.xunmeng.pinduoduo.timeline.new_moments.a.a aVar = new com.xunmeng.pinduoduo.timeline.new_moments.a.a();
            this.ag = aVar;
            this.ab.setAdapter(aVar);
            this.ac = this.itemView.findViewById(R.id.pdd_res_0x7f090756);
            this.ad = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091ab3);
            this.ae = (OverHorizontalScrollView) this.itemView.findViewById(R.id.pdd_res_0x7f091411);
            this.af = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090a00);
        }
        if (this.aa != null) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.h.getFriendList());
            while (V.hasNext()) {
                arrayList.add(((Friend) V.next()).getAvatar());
            }
            this.aa.a(arrayList);
        }
        View view = this.ac;
        if (view != null) {
            view.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.pu
                private final pq b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view2) {
                    this.b.p(view2);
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
            });
        }
        n(false);
    }

    private void ao() {
        int i;
        if (this.h == null) {
            return;
        }
        List<Friend> as = as();
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(as);
        while (V.hasNext()) {
            arrayList.add(((Friend) V.next()).getScid());
        }
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(this.itemView.getContext());
        if (this.h.isStretch()) {
            i = 7514671;
        } else {
            i = 7513291;
        }
        with.pageElSn(i).append("impr_scid_list", (Object) this.ah).append("impr_scid_num", com.xunmeng.pinduoduo.aop_defensor.l.u(this.ah)).append("scid_list", (Object) arrayList).append("scid_num", com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList)).click().track();
    }

    private void ap() {
        boolean z;
        com.xunmeng.pinduoduo.timeline.new_moments.a.a aVar = this.ag;
        if (aVar != null) {
            List<Friend> b = aVar.b();
            JSONArray jSONArray = new JSONArray();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(b);
            while (V.hasNext()) {
                Friend friend = (Friend) V.next();
                if (friend.getFriendShipStatus() == 5) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    jSONArray.put(friend.getScid());
                }
            }
            aq(jSONArray, null, null, null);
        }
    }

    private void aq(JSONArray jSONArray, JSONArray jSONArray2, JSONArray jSONArray3, CMTCallback<JSONObject> cMTCallback) {
        TimelineInternalServiceImpl timelineInternalServiceImpl = new TimelineInternalServiceImpl();
        JSONObject jSONObject = new JSONObject();
        if (jSONArray2 != null) {
            try {
                jSONObject.put("accept_scid_list", jSONArray2);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        jSONObject.put("mark_read_scid_list", jSONArray);
        if (jSONArray3 != null) {
            jSONObject.put("add_scid_list", jSONArray3);
        }
        jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, "TL_ACCEPT_FRIEND_RED_ENV_MODULE");
        timelineInternalServiceImpl.requestFriendApplicationBatchOperate(null, jSONObject.toString(), cMTCallback);
    }

    private String ar() {
        boolean z;
        FriendOpRedEnvelopeModuleData friendOpRedEnvelopeModuleData = this.h;
        if (friendOpRedEnvelopeModuleData != null && friendOpRedEnvelopeModuleData.isStretch()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return ImString.getString((int) R.string.app_timeline_friend_red_envelope_sub_module_add_btn_text_v4);
        }
        return ImString.getString((int) R.string.app_timeline_friend_red_envelope_sub_module_add_btn_text_v3);
    }

    private List<Friend> as() {
        ArrayList arrayList = new ArrayList();
        FriendOpRedEnvelopeModuleData friendOpRedEnvelopeModuleData = this.h;
        if (friendOpRedEnvelopeModuleData == null) {
            return arrayList;
        }
        List<Friend> friendList = friendOpRedEnvelopeModuleData.getFriendList();
        return friendList.subList(0, Math.min(3, com.xunmeng.pinduoduo.aop_defensor.l.u(friendList)));
    }

    private String av() {
        int i;
        FriendOpRedEnvelopeModuleData friendOpRedEnvelopeModuleData = this.h;
        if (friendOpRedEnvelopeModuleData != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.u(friendOpRedEnvelopeModuleData.getItemInfoList());
        } else {
            i = 0;
        }
        if (i > 1) {
            return ImString.getString(R.string.app_timeline_friend_op_envelope_post_text, Integer.valueOf(i));
        }
        return com.pushsdk.a.d;
    }

    private void aw() {
        JSONObject jSONObject = new JSONObject();
        try {
            int i = 1;
            jSONObject.put("activity_style_", 1);
            jSONObject.put("support_anim", true);
            jSONObject.put("from", String.valueOf(2));
            jSONObject.put("red_envelope_owner_scid", com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ai).h(pv.f24231a).h(pw.f24232a).j(com.pushsdk.a.d));
            jSONObject.put("broadcast_sn", com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ai).h(px.f24233a).j(com.pushsdk.a.d));
            jSONObject.put("tl_timestamp", com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ai).h(py.f24234a).j(0L));
            if (!ax()) {
                i = 0;
            }
            jSONObject.put("mask_type", i);
            jSONObject.put("origin_module_data", com.xunmeng.pinduoduo.aop_defensor.k.a(JSONFormatUtils.toJson(this.h)));
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        RouterService.getInstance().builder(this.itemView.getContext(), "timeline_interaction_red_envelope.html").C(0, 0).s(jSONObject).r();
    }

    private boolean ax() {
        if (this.ai == null) {
            return false;
        }
        return TextUtils.isEmpty(this.h.getOpenedBroadcastSn());
    }

    private void ay() {
        if (51 == this.aj) {
            com.xunmeng.pinduoduo.social.common.util.aj.a(51, 3);
        }
        if (this.y != null) {
            this.y.i(this.aj);
        }
    }

    private void az() {
        FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo redEnvelopeItemInfo = this.ai;
        if (redEnvelopeItemInfo != null && !TextUtils.isEmpty(redEnvelopeItemInfo.getUser().getScid())) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("other_scid", this.ai.getUser().getScid());
                jSONObject.put("display_name", this.ai.getUser().getDisplayName());
                jSONObject.put("avatar", this.ai.getUser().getAvatar());
                com.xunmeng.pinduoduo.social.common.b.g(this.itemView.getContext(), jSONObject, null);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        int i;
        FriendOpRedEnvelopeModuleData friendOpRedEnvelopeModuleData;
        if (this.ai == null) {
            return;
        }
        int id = view.getId();
        if (id != R.id.pdd_res_0x7f0909c6 && id != R.id.pdd_res_0x7f091c4c) {
            if (id == R.id.pdd_res_0x7f090e7d) {
                int i2 = this.aj;
                if (51 == i2) {
                    EventTrackSafetyUtils.with(view.getContext()).pageElSn(6472481).click().track();
                } else if (70 == i2) {
                    FriendOpRedEnvelopeModuleData friendOpRedEnvelopeModuleData2 = this.h;
                    if (friendOpRedEnvelopeModuleData2 != null) {
                        i = com.xunmeng.pinduoduo.aop_defensor.l.u(friendOpRedEnvelopeModuleData2.getItemInfoList());
                    } else {
                        i = 0;
                    }
                    EventTrackSafetyUtils.with(view.getContext()).pageElSn(7603152).append("friend_num", i).click().track();
                }
                if (ax() && (friendOpRedEnvelopeModuleData = this.h) != null && friendOpRedEnvelopeModuleData.getShowStyle() == 2) {
                    com.xunmeng.pinduoduo.timeline.redenvelope.c.j.c(this.itemView.getContext(), JSONFormatUtils.toJson(this.h), this.aj);
                    return;
                } else {
                    aw();
                    return;
                }
            } else if (id == R.id.pdd_res_0x7f090032) {
                int i3 = this.aj;
                if (51 == i3) {
                    EventTrackSafetyUtils.with(view.getContext()).pageElSn(6684375).click().track();
                } else if (70 == i3) {
                    EventTrackSafetyUtils.with(view.getContext()).pageElSn(7603153).click().track();
                }
                ay();
                return;
            } else {
                return;
            }
        }
        az();
        EventTrackSafetyUtils.with(view.getContext()).pageElSn(6472483).click().track();
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: l */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.b.m mVar) {
        this.aj = mVar.f23875a;
        FriendOpRedEnvelopeModuleData friendOpRedEnvelopeModuleData = mVar.b;
        this.h = friendOpRedEnvelopeModuleData;
        if (friendOpRedEnvelopeModuleData == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075k1", "0");
            z(false);
        } else if (!friendOpRedEnvelopeModuleData.getFriendList().isEmpty() && this.h.isShowFriendModule()) {
            this.Z.setVisibility(0);
            an();
            if (this.h.isShowAnimator()) {
                am();
            } else {
                al();
            }
        } else {
            ak();
        }
    }

    public void m() {
        BaseActivity baseActivity;
        if (this.itemView.getContext() instanceof BaseActivity) {
            baseActivity = (BaseActivity) this.itemView.getContext();
        } else {
            baseActivity = null;
        }
        ActivityToastUtil.showActivityToast(baseActivity, ImString.getString((int) R.string.app_timeline_friend_red_envelope_sub_module_network_failed));
    }

    public void n(boolean z) {
        ProductListView productListView;
        if (this.h != null) {
            TextView textView = this.ad;
            if (textView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ar());
            }
            OverHorizontalScrollView overHorizontalScrollView = this.ae;
            if (overHorizontalScrollView != null) {
                overHorizontalScrollView.setOverScroll(false);
            }
            ImageView imageView = this.af;
            if (imageView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
            }
            List<Friend> as = as();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(as) > 0) {
                com.xunmeng.pinduoduo.timeline.new_moments.a.a aVar = this.ag;
                if (aVar != null && (productListView = this.ab) != null) {
                    productListView.setAdapter(aVar);
                    this.ag.a(as);
                    this.ab.scrollToPosition(0);
                    if (z) {
                        ArrayList arrayList = new ArrayList();
                        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(as);
                        while (V.hasNext()) {
                            arrayList.add(((Friend) V.next()).getScid());
                        }
                        EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(7514671).append("impr_scid_list", (Object) this.ah).append("impr_scid_num", com.xunmeng.pinduoduo.aop_defensor.l.u(this.ah)).append("scid_list", (Object) arrayList).append("scid_num", com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList)).impr().track();
                    }
                }
            } else if (this.y != null) {
                this.y.i(this.aj);
            }
        }
    }

    public boolean o() {
        if (this.P != null && this.Q != null && this.S != null && this.X != null && this.R != null && this.T != null && this.U != null && this.V != null && this.W != null && this.Y != null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(View view) {
        EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(7513290).append("impr_scid_list", (Object) this.ah).append("impr_scid_num", com.xunmeng.pinduoduo.aop_defensor.l.u(this.ah)).click().track();
        ap();
        ay();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public pq(View view) {
        super(view);
        this.s = ImString.get(R.string.app_timeline_friend_op_envelope_pic_url);
        this.t = ImString.get(R.string.app_timeline_friend_op_envelope_inactive_pic_url);
        this.ah = new ArrayList();
        this.Y = (AvatarCombineLayout2) view.findViewById(R.id.pdd_res_0x7f0902fe);
        RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.P = roundedImageView;
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091c4c);
        this.Q = textView;
        this.S = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091c4d);
        this.R = (TextView) view.findViewById(R.id.pdd_res_0x7f091a5f);
        this.T = (TextView) view.findViewById(R.id.pdd_res_0x7f09169a);
        FlexibleConstraintLayout flexibleConstraintLayout = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090e7d);
        this.U = flexibleConstraintLayout;
        RoundedImageView roundedImageView2 = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090b03);
        this.V = roundedImageView2;
        this.W = (TextView) view.findViewById(R.id.pdd_res_0x7f091acd);
        IconSVGView iconSVGView = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090032);
        this.X = iconSVGView;
        this.Z = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e45);
        this.f = view.findViewById(R.id.pdd_res_0x7f091338);
        if (o()) {
            return;
        }
        roundedImageView.setOnClickListener(this);
        textView.setOnClickListener(this);
        flexibleConstraintLayout.setOnClickListener(this);
        iconSVGView.setOnClickListener(this);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) roundedImageView2.getLayoutParams();
        layoutParams.rightMargin = ScreenUtil.dip2px(16.0f);
        layoutParams.leftMargin = ScreenUtil.dip2px(16.0f);
    }

    private void at(FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo redEnvelopeItemInfo) {
        String str;
        boolean z;
        int i;
        if (o()) {
            return;
        }
        FlexibleConstraintLayout flexibleConstraintLayout = this.U;
        if (flexibleConstraintLayout != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) flexibleConstraintLayout.getLayoutParams();
            if (ScreenUtil.getDisplayWidth(this.itemView.getContext()) <= ScreenUtil.dip2px(375.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                layoutParams.width = 0;
                layoutParams.rightToRight = 0;
                layoutParams.rightMargin = ScreenUtil.dip2px(12.0f);
            } else {
                layoutParams.width = ScreenUtil.dip2px(301.0f);
                layoutParams.rightToRight = -1;
                layoutParams.rightMargin = 0;
            }
            this.U.setLayoutParams(layoutParams);
            a.C0344a as = this.U.getRender().as();
            if (redEnvelopeItemInfo.isEnvelopeOpened()) {
                i = -269887;
            } else {
                i = -24260;
            }
            as.f(i).o();
        }
        if (redEnvelopeItemInfo.isEnvelopeOpened()) {
            str = this.t;
        } else {
            str = this.s;
        }
        com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(str).centerCrop().into(this.V);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!ax()) {
            spannableStringBuilder.append((CharSequence) ImString.get(R.string.app_timeline_friend_op_envelope_opened_desc));
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(16, true), 0, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) ImString.get(R.string.app_timeline_friend_op_envelope_accept_desc_v2));
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(16, true), 0, spannableStringBuilder.length(), 33);
        }
        TextView textView = this.W;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, spannableStringBuilder);
        }
    }

    private void au(FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo redEnvelopeItemInfo) {
        if (o()) {
            return;
        }
        FriendOpRedEnvelopeModuleData friendOpRedEnvelopeModuleData = this.h;
        if (friendOpRedEnvelopeModuleData != null && com.xunmeng.pinduoduo.aop_defensor.l.u(friendOpRedEnvelopeModuleData.getItemInfoList()) > 1) {
            this.P.setVisibility(4);
            this.Y.setVisibility(0);
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.h.getItemInfoList());
            while (V.hasNext()) {
                arrayList.add(((FriendOpRedEnvelopeModuleData.RedEnvelopeItemInfo) V.next()).getUser().getAvatar());
            }
            this.Y.a(arrayList);
        } else {
            this.P.setVisibility(0);
            this.Y.setVisibility(8);
            com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(redEnvelopeItemInfo.getUser().getAvatar()).centerCrop().into(this.P);
        }
        String displayName = redEnvelopeItemInfo.getUser().getDisplayName();
        if (TextUtils.isEmpty(displayName)) {
            redEnvelopeItemInfo.getUser().setDisplayName(ImString.get(R.string.im_default_nickname));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.Q, displayName);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.Q.getLayoutParams();
        this.S.setVisibility(8);
        String av = av();
        layoutParams.rightToLeft = this.R.getId();
        if (TextUtils.isEmpty(av)) {
            this.R.setVisibility(8);
            layoutParams.rightMargin = ScreenUtil.dip2px(12.0f);
        } else {
            this.R.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.R, av);
            layoutParams.rightMargin = ScreenUtil.dip2px(0.0f);
        }
        TextView textView = this.T;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_timeline_friend_op_envelope_sub_title_v2));
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        return com.xunmeng.pinduoduo.social.common.view.r.b(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(View view) {
        boolean z;
        ao();
        com.xunmeng.pinduoduo.timeline.new_moments.a.a aVar = this.ag;
        if (aVar != null) {
            final List<Friend> b = aVar.b();
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = new JSONArray();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(b);
            while (V.hasNext()) {
                Friend friend = (Friend) V.next();
                if (friend.getFriendShipStatus() == 5) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    jSONArray.put(friend.getScid());
                    if (friend.isSelected()) {
                        jSONArray2.put(friend.getScid());
                    }
                } else if (friend.isSelected()) {
                    jSONArray3.put(friend.getScid());
                }
            }
            if (jSONArray2.length() == 0 && jSONArray3.length() == 0) {
                ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_friend_red_envelope_sub_module_select_none));
            } else {
                aq(jSONArray, jSONArray2, jSONArray3, new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.pq.2
                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                    /* renamed from: c */
                    public void onResponseSuccess(int i, JSONObject jSONObject) {
                        boolean z2;
                        if (com.xunmeng.pinduoduo.util.a.c(pq.this.itemView.getContext())) {
                            return;
                        }
                        if (jSONObject != null && jSONObject.optBoolean("success")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_friend_red_envelope_sub_module_add_success_text));
                            pq.this.h.setStretch(true);
                            pq.this.h.getFriendList().removeAll(b);
                            pq.this.n(!pq.this.h.isStretch());
                            return;
                        }
                        pq.this.m();
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                        pq.this.m();
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onFailure(Exception exc) {
                        pq.this.m();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(ViewGroup.LayoutParams layoutParams, int i, int i2, ValueAnimator valueAnimator) {
        float d = com.xunmeng.pinduoduo.aop_defensor.p.d((Float) valueAnimator.getAnimatedValue());
        this.g.setAlpha(d);
        this.f.setAlpha(1.0f - d);
        layoutParams.height = (int) (i + (d * (i2 - i)));
        this.g.setLayoutParams(layoutParams);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
    }
}
