package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.airbnb.lottie.LottieAnimationView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.FriendSelectAtFriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.view.FlexiblePxqIconView;
import com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.MomentUserProfileFragmentNew;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.guidance.PXQPageTipMediatorV2;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.MedalInteractiveTipManager;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.MomentsUgcLikeEnterTLTipManager;
import com.xunmeng.pinduoduo.timeline.helper.j;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.new_moments.cell.dy;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.timeline.view.b.a;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class dy extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.ay> implements com.xunmeng.pinduoduo.timeline.guidance.a.d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23979a;
    public static final String f = com.xunmeng.pinduoduo.social.common.util.aj.b(ImString.get(R.string.app_timeline_thumb_up_json));
    public static final boolean g = com.xunmeng.pinduoduo.timeline.b.ap.C();
    private final TimelineInternalService al;
    private final TextWrapperView am;
    private final TextView an;
    private final FlexiblePxqIconView ao;
    private final TextView ap;
    private final View aq;
    private final FrameLayout ar;
    private final TextView as;
    private final ImageView at;
    private com.xunmeng.pinduoduo.amui.popupwindow.a au;
    public final LottieAnimationView h;
    public final ImageView l;
    public Moment m;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.new_moments.cell.dy$3  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass3 implements ModuleServiceCallback<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f23981a;
        final /* synthetic */ Moment b;
        final /* synthetic */ boolean c;

        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
        /* renamed from: e */
        public void onAction(Boolean bool) {
            if (!com.android.efix.d.c(new Object[]{bool}, this, f23981a, false, 23674).f1422a && dy.this.L_()) {
                if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                    if (dy.this.y != null) {
                        dy.this.y.e(this.b);
                    }
                    if (this.c) {
                        dy.this.S();
                    }
                } else if (dy.this.itemView.getContext() instanceof Activity) {
                    ActivityToastUtil.showActivityToast((Activity) dy.this.itemView.getContext(), ImString.get(R.string.moment_delete_feed_fail));
                } else if (com.xunmeng.pinduoduo.timeline.b.ap.ad()) {
                    ActivityToastUtil.showActivityToast(com.xunmeng.pinduoduo.social.common.util.au.a(dy.this.itemView.getContext()), ImString.get(R.string.moment_delete_feed_fail));
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
        public void onError(final int i, String str) {
            Activity activity;
            if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f23981a, false, 23675).f1422a) {
                return;
            }
            String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.social.common.e.b.a()).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(i) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ez

                /* renamed from: a  reason: collision with root package name */
                private final int f24007a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    String optString;
                    optString = ((JSONObject) obj).optString(this.f24007a + com.pushsdk.a.d);
                    return optString;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24007a = i;
                }
            }).j(com.pushsdk.a.d);
            if (com.xunmeng.pinduoduo.timeline.b.ap.ad()) {
                activity = com.xunmeng.pinduoduo.social.common.util.au.a(dy.this.itemView.getContext());
            } else {
                activity = (Activity) dy.this.itemView.getContext();
            }
            if (!TextUtils.isEmpty(str2)) {
                ActivityToastUtil.showActivityToast(activity, str2);
            } else {
                ActivityToastUtil.showActivityToast(activity, ImString.get(R.string.moment_delete_feed_fail));
            }
        }

        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
        public void onError(int i, String str, String str2) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), str, str2}, this, f23981a, false, 23678).f1422a) {
                return;
            }
            com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
        }

        AnonymousClass3(Moment moment, boolean z) {
            this.b = moment;
            this.c = z;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.new_moments.cell.dy$4  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass4 implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f23982a;
        final /* synthetic */ Moment b;

        @Override // java.lang.Runnable
        public void run() {
            if (com.android.efix.d.c(new Object[0], this, f23982a, false, 23673).f1422a) {
                return;
            }
            if (com.xunmeng.pinduoduo.util.x.a(dy.this.itemView.getContext()) && (dy.this.x instanceof MomentUserProfileFragmentNew) && ((MomentUserProfileFragmentNew) dy.this.x).z) {
                com.xunmeng.pinduoduo.timeline.helper.j.a().b(dy.this.itemView.getContext(), this.b, new j.a(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.fa
                    private final dy.AnonymousClass4 b;

                    @Override // com.xunmeng.pinduoduo.timeline.helper.j.a
                    public void a(JSONObject jSONObject) {
                        this.b.d(jSONObject);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075i6", "0");
            }
        }

        AnonymousClass4(Moment moment) {
            this.b = moment;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(JSONObject jSONObject) {
            if (jSONObject != null && jSONObject.optBoolean("qualified") && com.xunmeng.pinduoduo.util.x.a(dy.this.itemView.getContext())) {
                PLog.logI("TrendsInteractionActionCell", "onResponseSuccess : " + jSONObject.toString(), "0");
                ((MomentUserProfileFragmentNew) dy.this.x).z = false;
                com.xunmeng.pinduoduo.timeline.helper.j.a().c(dy.this.itemView.getContext(), jSONObject.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f23983a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!com.android.efix.d.c(new Object[]{view}, this, f23983a, false, 23677).f1422a && !com.xunmeng.pinduoduo.util.aa.a() && dy.this.m != null) {
                PXQPageTipMediatorV2 pXQPageTipMediatorV2 = (PXQPageTipMediatorV2) com.xunmeng.pinduoduo.arch.foundation.b.f.c(dy.this.v).g(fb.f24009a).h(fc.f24010a).j(null);
                MomentsUgcLikeEnterTLTipManager momentsUgcLikeEnterTLTipManager = (MomentsUgcLikeEnterTLTipManager) com.xunmeng.pinduoduo.arch.foundation.b.f.c(pXQPageTipMediatorV2).h(fd.f24011a).j(null);
                if (momentsUgcLikeEnterTLTipManager != null) {
                    momentsUgcLikeEnterTLTipManager.hidePopup(dy.this.m.getBroadcastSn());
                }
                if (dy.this.m.isQuoted()) {
                    com.xunmeng.pinduoduo.timeline.manager.q.n().q(dy.this.m.getBroadcastSn());
                }
                if (dy.this.m.isQuoted()) {
                    dy.this.h.cancelAnimation();
                    dy dyVar = dy.this;
                    dyVar.Q(dyVar.m);
                } else {
                    com.xunmeng.pinduoduo.social.common.g.b bVar = dy.this.y;
                    if (bVar != null) {
                        bVar.h(SectionEvent.obtain("cell_action_show_star_friend_add_guide_tip", dy.this.m));
                    }
                    if (dy.g) {
                        if (com.airbnb.lottie.model.f.f1251a.b(dy.f) != null) {
                            dy.this.h.setVisibility(0);
                            com.xunmeng.pinduoduo.aop_defensor.l.U(dy.this.l, 4);
                            dy.this.h.setMinProgress(0.46f);
                            dy.this.h.playAnimation();
                        } else {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00075iH", "0");
                            dy.this.l.setImageResource(R.drawable.pdd_res_0x7f070574);
                            com.xunmeng.pinduoduo.aop_defensor.l.U(dy.this.l, 0);
                            dy.this.h.setVisibility(8);
                        }
                    } else {
                        dy.this.h.setVisibility(0);
                        com.xunmeng.pinduoduo.aop_defensor.l.U(dy.this.l, 4);
                        dy.this.h.setMinProgress(0.46f);
                        dy.this.h.playAnimation();
                    }
                    dy dyVar2 = dy.this;
                    dyVar2.R(dyVar2.m);
                }
                if (com.xunmeng.pinduoduo.social.common.util.ap.b(dy.this.m) && 502 == dy.this.m.getType()) {
                    com.xunmeng.pinduoduo.social.common.util.h.g(view.getContext(), dy.this.m).pageElSn(3717198).click().track();
                    return;
                }
                EventTrackSafetyUtils.Builder append = com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), dy.this.m).pageElSn(97369).append("status", dy.this.m.isQuoted());
                if (TextUtils.equals((CharSequence) com.xunmeng.pinduoduo.arch.foundation.b.f.c(pXQPageTipMediatorV2).h(fe.f24012a).h(ff.f24013a).j(com.pushsdk.a.d), dy.this.m.getBroadcastSn())) {
                    append.append("leading_like_word", dy.this.m.getTipCode());
                }
                append.click().track();
            }
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ MomentsUgcLikeEnterTLTipManager c(PXQPageTipMediatorV2 pXQPageTipMediatorV2) {
            return (MomentsUgcLikeEnterTLTipManager) pXQPageTipMediatorV2.getTipManager(MomentsUgcLikeEnterTLTipManager.class.getCanonicalName());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ boolean f(PDDFragment pDDFragment) {
            return pDDFragment instanceof BaseSocialFragment;
        }
    }

    private void aA(Moment moment) {
        int i;
        if (com.android.efix.d.c(new Object[]{moment}, this, f23979a, false, 23683).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(moment.getQuoters()) > 0) {
            if (moment.isQuoted()) {
                i = 4;
            } else {
                i = 2;
            }
        } else if (moment.isQuoted()) {
            i = 3;
        } else {
            i = 1;
        }
        moment.setQuoter_status(i);
        int quoter_status = moment.getQuoter_status();
        if (quoter_status != 1 && quoter_status != 2) {
            if (quoter_status == 4) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.as, ImString.get(R.string.moment_liked_text));
                this.as.setTextColor(-2085340);
                this.l.setImageResource(R.drawable.pdd_res_0x7f070574);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.as, ImString.get(R.string.moment_like_text));
        this.h.setVisibility(8);
        this.as.setTextColor(this.itemView.getResources().getColorStateList(R.drawable.pdd_res_0x7f070438));
        this.l.setImageResource(R.drawable.pdd_res_0x7f070455);
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.l, 0);
    }

    private void aB(final View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, f23979a, false, 23719).f1422a && this.al != null) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("10004");
            this.al.querySetting(this.itemView.getContext(), jSONArray, new ModuleServiceCallback(this, view) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.em

                /* renamed from: a  reason: collision with root package name */
                private final dy f23997a;
                private final View b;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f23997a.U(this.b, (JSONObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23997a = this;
                    this.b = view;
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

    private void av() {
        if (com.android.efix.d.c(new Object[0], this, f23979a, false, 17055).f1422a) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) this.aq.getLayoutParams()).rightMargin = 0;
        this.ao.setVisibility(8);
        this.an.setVisibility(8);
        this.ap.setVisibility(8);
        this.am.setVisibility(8);
    }

    private void aw(final Moment moment, View view) {
        if (!com.android.efix.d.c(new Object[]{moment, view}, this, f23979a, false, 23666).f1422a && view.getContext() != null) {
            com.xunmeng.pinduoduo.timeline.view.b.a aVar = new com.xunmeng.pinduoduo.timeline.view.b.a(view.getContext(), moment, new a.InterfaceC0919a(this, moment) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ev
                private final dy b;
                private final Moment c;

                @Override // com.xunmeng.pinduoduo.timeline.view.b.a.InterfaceC0919a
                public void a(boolean z) {
                    this.b.W(this.c, z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = moment;
                }
            });
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.timeline.view.b.a_5");
            aVar.show();
        }
    }

    private void ax(final Moment moment, View view) {
        if (!com.android.efix.d.c(new Object[]{moment, view}, this, f23979a, false, 23668).f1422a && view.getContext() != null) {
            String str = ImString.get(R.string.app_timeline_moment_delete_feed);
            String str2 = ImString.get(R.string.app_timeline_moment_delete_feed_ok_btn);
            String str3 = ImString.get(R.string.app_timeline_moment_delete_feed_cancel_btn);
            String str4 = (String) a.C0881a.a(moment.getDeleteConfirmWindow()).g(eb.f23987a).b();
            AlertDialogHelper.Builder onConfirm = AlertDialogHelper.build(view.getContext()).title(str).showCloseBtn(true).confirm(str2).cancel(str3).onConfirm(new View.OnClickListener(this, moment) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ec

                /* renamed from: a  reason: collision with root package name */
                private final dy f23988a;
                private final Moment b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f23988a.V(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23988a = this;
                    this.b = moment;
                }
            });
            if (!TextUtils.isEmpty(str4)) {
                onConfirm.content(str4);
            }
            onConfirm.show();
        }
    }

    private void ay(Moment moment) {
        if (com.android.efix.d.c(new Object[]{moment}, this, f23979a, false, 23669).f1422a) {
            return;
        }
        W(moment, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: az */
    public void W(Moment moment, boolean z) {
        TimelineInternalService timelineInternalService;
        if (!com.android.efix.d.c(new Object[]{moment, new Byte(z ? (byte) 1 : (byte) 0)}, this, f23979a, false, 23670).f1422a && (timelineInternalService = this.al) != null) {
            timelineInternalService.deleteMoment(this.itemView.getContext(), moment.getTimestamp(), moment.getBroadcastSn(), new AnonymousClass3(moment, z));
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: P */
    public void e(final com.xunmeng.pinduoduo.social.new_moments.a.ay ayVar) {
        int i;
        String str;
        int i2;
        int i3;
        int i4 = 0;
        if (com.android.efix.d.c(new Object[]{ayVar}, this, f23979a, false, 23665).f1422a) {
            return;
        }
        this.m = ayVar.f22316a;
        com.xunmeng.pinduoduo.amui.popupwindow.a aVar = this.au;
        if (aVar != null && aVar.isShowing()) {
            this.au.dismiss();
        }
        if (this.m == null) {
            return;
        }
        av();
        if (this.x != null && this.x.u()) {
            ((ViewGroup.MarginLayoutParams) this.aq.getLayoutParams()).rightMargin = ScreenUtil.dip2px(-6.0f);
            if (this.m.getBroadcastDescription() != null) {
                this.am.d(this.m.getBroadcastDescription(), com.xunmeng.pinduoduo.social.common.util.h.c(this.itemView.getContext(), ayVar.f22316a), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(ayVar.f22316a).h(ea.f23986a).j(null));
                this.am.setTextWrapperCallback(new TextWrapperView.a() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.dy.2
                    public static com.android.efix.a f;

                    @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
                    public void a(int i5) {
                        JsonElement jsonElement;
                        FriendSelectAtFriendInfo friendSelectAtFriendInfo;
                        if (com.android.efix.d.c(new Object[]{new Integer(i5)}, this, f, false, 23671).f1422a) {
                            return;
                        }
                        if (9 == i5) {
                            Moment moment = (Moment) com.xunmeng.pinduoduo.arch.foundation.b.f.c(ayVar).h(ew.f24004a).j(null);
                            if (dy.this.x != null) {
                                dy.this.x.l(moment, 2);
                            }
                        } else if (11 == i5 && (jsonElement = (JsonElement) com.xunmeng.pinduoduo.arch.foundation.b.f.c(dy.this.m).h(ex.f24005a).h(ey.f24006a).j(null)) != null && (friendSelectAtFriendInfo = (FriendSelectAtFriendInfo) JSONFormatUtils.fromJson(jsonElement, FriendSelectAtFriendInfo.class)) != null) {
                            com.xunmeng.pinduoduo.timeline.b.k.d(dy.this.itemView.getContext(), friendSelectAtFriendInfo);
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
                    public void b(Object obj, boolean z) {
                        if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 23682).f1422a) {
                            return;
                        }
                        com.xunmeng.pinduoduo.social.common.view.template.w.b(this, obj, z);
                    }

                    @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
                    public void c(Object obj, boolean z) {
                        if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 23694).f1422a) {
                            return;
                        }
                        com.xunmeng.pinduoduo.social.common.view.template.w.c(this, obj, z);
                    }

                    @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
                    public void d(TextView textView, String str2) {
                        if (com.android.efix.d.c(new Object[]{textView, str2}, this, f, false, 23698).f1422a) {
                            return;
                        }
                        com.xunmeng.pinduoduo.social.common.view.template.w.d(this, textView, str2);
                    }

                    @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
                    public boolean e(String str2, int i5, Map map) {
                        com.android.efix.e c = com.android.efix.d.c(new Object[]{str2, new Integer(i5), map}, this, f, false, 23725);
                        if (c.f1422a) {
                            return ((Boolean) c.b).booleanValue();
                        }
                        return com.xunmeng.pinduoduo.social.common.view.template.w.e(this, str2, i5, map);
                    }
                });
                TextWrapperView textWrapperView = this.am;
                if (textWrapperView.f()) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                textWrapperView.setVisibility(i3);
            }
        } else {
            this.an.setVisibility(0);
            boolean b = com.xunmeng.pinduoduo.timeline.d.a.b(this.m.getType());
            if (this.x != null) {
                i = this.x.t();
            } else {
                i = 1;
            }
            if (this.m.getModuleType() != 64 && this.m.getModuleType() != 48 && !this.m.isShowModuleMomentRecentIcon()) {
                if (b) {
                    int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.m.getMallUpdateInfo()).h(ep.f23999a).j(1));
                    long c = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.m.getMallUpdateInfo()).h(eq.f24000a).j(-1L));
                    if (b2 != 2 && i != 2 && i != 3) {
                        int b3 = com.xunmeng.pinduoduo.social.topic.b.a.b(c, com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000);
                        if (b3 < 0) {
                            str = com.pushsdk.a.d;
                        } else if (b3 >= 0 && b3 <= 14) {
                            str = ImString.get(R.string.app_timeline_recent_tip);
                        } else {
                            str = ImString.get(R.string.app_timeline_earlier_tip);
                        }
                        this.ao.setVisibility(0);
                        this.ao.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.er
                            private final dy b;

                            @Override // com.xunmeng.pinduoduo.social.common.view.q
                            public void a(View view) {
                                this.b.Z(view);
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
                    } else {
                        str = com.xunmeng.pinduoduo.social.topic.b.a.a(c, com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000);
                    }
                } else {
                    str = com.xunmeng.pinduoduo.social.topic.b.a.a(this.m.getTimestamp(), com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000);
                }
            } else {
                str = ImString.get(R.string.app_timeline_recent_tip);
                this.ao.setVisibility(0);
                this.ao.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.el
                    private final dy b;

                    @Override // com.xunmeng.pinduoduo.social.common.view.q
                    public void a(View view) {
                        this.b.aa(view);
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
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.an, str);
            if (com.xunmeng.pinduoduo.timeline.extension.b.b.a((String) a.C0881a.a(this.m.getUser()).g(es.f24001a).b())) {
                this.ap.setVisibility(0);
                this.ap.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.et

                    /* renamed from: a  reason: collision with root package name */
                    private final dy f24002a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f24002a.Y(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24002a = this;
                    }
                });
            }
        }
        if (com.xunmeng.pinduoduo.social.common.util.ap.b(this.m) && this.m.getAdsConfig() != null) {
            View view = this.aq;
            if (this.m.getAdsConfig().isShowComments()) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i2);
            FrameLayout frameLayout = this.ar;
            if (!this.m.getAdsConfig().isShowLikes()) {
                i4 = 8;
            }
            frameLayout.setVisibility(i4);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.aq, 0);
        }
        this.aq.setOnClickListener(new View.OnClickListener(this, ayVar) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.eu

            /* renamed from: a  reason: collision with root package name */
            private final dy f24003a;
            private final com.xunmeng.pinduoduo.social.new_moments.a.ay b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f24003a.X(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24003a = this;
                this.b = ayVar;
            }
        });
        aA(this.m);
    }

    public void Q(Moment moment) {
        if (com.android.efix.d.c(new Object[]{moment}, this, f23979a, false, 23672).f1422a || moment == null) {
            return;
        }
        moment.setQuoted(false);
        moment.setShowQuoter(false);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(moment.getQuoters());
        while (true) {
            if (!V.hasNext()) {
                break;
            }
            User user = (User) V.next();
            if (user != null && com.xunmeng.pinduoduo.timeline.extension.b.b.a(user.getScid())) {
                V.remove();
                break;
            }
        }
        aA(moment);
        com.xunmeng.pinduoduo.timeline.b.aw.h(moment.getBroadcastSn());
        com.xunmeng.pinduoduo.timeline.l.j.a(moment).b(this.itemView.getContext(), moment);
    }

    public void R(Moment moment) {
        int i;
        if (com.android.efix.d.c(new Object[]{moment}, this, f23979a, false, 23680).f1422a || moment == null) {
            return;
        }
        moment.setQuoted(true);
        moment.setShowQuoter(true);
        List<User> quoters = moment.getQuoters();
        User user = new User();
        user.setDisplayName(com.xunmeng.pinduoduo.timeline.extension.b.a.b());
        user.setScid(com.xunmeng.pinduoduo.timeline.extension.b.b.b());
        user.setQuoteTime(com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000);
        user.setAvatar(com.aimi.android.common.auth.b.p());
        quoters.add(user);
        aA(moment);
        com.xunmeng.pinduoduo.timeline.b.aw.k(moment.getBroadcastSn());
        com.xunmeng.pinduoduo.timeline.l.c a2 = com.xunmeng.pinduoduo.timeline.l.j.a(moment);
        Context context = this.itemView.getContext();
        if (this.x != null) {
            i = this.x.n();
        } else {
            i = 10;
        }
        a2.a(context, moment, i);
        if (F()) {
            com.xunmeng.pinduoduo.timeline.helper.e.c().d(this.itemView.getContext(), moment);
        }
        if (H()) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "MomentProfileNeedLikeHelper#tryToShowNeedLikeSuccessBanner", new AnonymousClass4(moment), com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.profile_page_need_like_delay", "2000"), 2000L));
        }
    }

    public void S() {
        Moment moment;
        TimelineInternalService timelineInternalService;
        if (!com.android.efix.d.c(new Object[0], this, f23979a, false, 23720).f1422a && (moment = this.m) != null && moment.getType() == 501 && this.m.getStorageType() == 203 && (timelineInternalService = this.al) != null) {
            timelineInternalService.setSetting(this.itemView.getContext(), "10004", false, 17, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.en

                /* renamed from: a  reason: collision with root package name */
                private final dy f23998a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f23998a.T((JSONObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23998a = this;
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

    public View n(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return this.at;
        }
        return this.l;
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Set<String> o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f23979a, false, 23696);
        if (c.f1422a) {
            return (Set) c.b;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(MedalInteractiveTipManager.class.getCanonicalName());
        hashSet.add(MomentsUgcLikeEnterTLTipManager.class.getCanonicalName());
        return hashSet;
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public View p(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f23979a, false, 23697);
        if (c.f1422a) {
            return (View) c.b;
        }
        if (TextUtils.equals(str, MedalInteractiveTipManager.class.getCanonicalName())) {
            if (this.x != null) {
                return n(this.x.r());
            }
        } else if (TextUtils.equals(str, MomentsUgcLikeEnterTLTipManager.class.getCanonicalName())) {
            return this.l;
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.a(this, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public boolean q(String str) {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f23979a, false, 23702);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.equals(str, MedalInteractiveTipManager.class.getCanonicalName())) {
            Moment moment = (Moment) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.social.new_moments.a.ay) this.i).h(ed.f23989a).j(null);
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.x).h(ee.f23990a).j(0));
            String b2 = com.xunmeng.pinduoduo.timeline.extension.b.b.b();
            if (TextUtils.equals((CharSequence) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment.getUser()).h(ef.f23991a).j(com.pushsdk.a.d), b2)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075i7", "0");
                return false;
            } else if (b == 1 && moment.isQuoted()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075iG", "0");
                return false;
            } else {
                if (b == 2) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(moment.getComments());
                    while (V.hasNext()) {
                        Comment comment = (Comment) V.next();
                        if (comment != null && comment.getFromUser() != null && TextUtils.equals((CharSequence) com.xunmeng.pinduoduo.arch.foundation.b.f.c(comment.getFromUser()).h(eg.f23992a).j(com.pushsdk.a.d), b2)) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00075iL", "0");
                            return false;
                        }
                    }
                }
                return true;
            }
        } else if (TextUtils.equals(str, MomentsUgcLikeEnterTLTipManager.class.getCanonicalName())) {
            Moment moment2 = this.m;
            if (moment2 != null && !moment2.isQuoted() && !com.xunmeng.pinduoduo.timeline.extension.b.b.a((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.m.getUser()).h(eh.f23993a).j(com.pushsdk.a.d))) {
                if (com.xunmeng.pinduoduo.timeline.manager.q.n().r(this.m.getBroadcastSn())) {
                    PLog.logD(com.pushsdk.a.d, "\u0005\u00075jm", "0");
                    return false;
                }
                int b3 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.m).h(ei.f23994a).j(0));
                String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.m).h(ej.f23995a).j(null);
                if (b3 == 3) {
                    z = true;
                } else {
                    z = false;
                }
                return z && !TextUtils.isEmpty(str2);
            }
            PLog.logD(com.pushsdk.a.d, "\u0005\u00075jg", "0");
            return false;
        } else {
            return com.xunmeng.pinduoduo.timeline.guidance.a.e.b(this, str);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object r(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f23979a, false, 23703);
        if (c.f1422a) {
            return c.b;
        }
        if (TextUtils.equals(str, MedalInteractiveTipManager.class.getCanonicalName())) {
            return this.m;
        }
        if (TextUtils.equals(str, MomentsUgcLikeEnterTLTipManager.class.getCanonicalName())) {
            return this.m;
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.c(this, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public String s(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f23979a, false, 23704);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (TextUtils.equals(str, MomentsUgcLikeEnterTLTipManager.class.getCanonicalName())) {
            return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.m).h(ek.f23996a).j(null);
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.d(this, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object t(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f23979a, false, 23705);
        if (c.f1422a) {
            return c.b;
        }
        if (TextUtils.equals(str, MedalInteractiveTipManager.class.getCanonicalName())) {
            return this.m;
        }
        if (TextUtils.equals(str, MomentsUgcLikeEnterTLTipManager.class.getCanonicalName())) {
            return this.m;
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.e(this, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void T(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (this.itemView.getContext() instanceof Activity) {
                ActivityToastUtil.showActivityToast((Activity) this.itemView.getContext(), ImString.get(R.string.app_timeline_del_dialog_close_confirm_receipt_sync_toast));
            } else if (com.xunmeng.pinduoduo.timeline.b.ap.ad()) {
                ActivityToastUtil.showActivityToast(com.xunmeng.pinduoduo.social.common.util.au.a(this.itemView.getContext()), ImString.get(R.string.app_timeline_del_dialog_close_confirm_receipt_sync_toast));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void U(View view, JSONObject jSONObject) {
        boolean z;
        JSONObject optJSONObject;
        if (jSONObject != null && jSONObject.has("switch_map") && (optJSONObject = jSONObject.optJSONObject("switch_map")) != null && optJSONObject.has("10004")) {
            z = optJSONObject.optBoolean("10004");
        } else {
            z = false;
        }
        Moment moment = this.m;
        if (moment != null) {
            if (z) {
                aw(moment, view);
            } else {
                ax(moment, view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Z(View view) {
        Moment moment;
        TextView textView = this.an;
        if (textView != null && (moment = this.m) != null) {
            com.xunmeng.pinduoduo.amui.popupwindow.a k = com.xunmeng.pinduoduo.timeline.b.ai.k(textView, moment, 2);
            this.au = k;
            if (k != null) {
                k.t();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aa(View view) {
        Moment moment;
        TextView textView = this.an;
        if (textView != null && (moment = this.m) != null) {
            com.xunmeng.pinduoduo.amui.popupwindow.a k = com.xunmeng.pinduoduo.timeline.b.ai.k(textView, moment, 1);
            this.au = k;
            if (k != null) {
                k.t();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ab(View view) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.x).f(eo.b);
    }

    public dy(View view) {
        super(view);
        this.al = new TimelineInternalServiceImpl();
        this.am = (TextWrapperView) view.findViewById(R.id.pdd_res_0x7f090757);
        this.an = (TextView) view.findViewById(R.id.pdd_res_0x7f0919a3);
        this.ao = (FlexiblePxqIconView) view.findViewById(R.id.pdd_res_0x7f0907bf);
        this.ap = (TextView) view.findViewById(R.id.pdd_res_0x7f09180b);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f0913ed);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.dz

                /* renamed from: a  reason: collision with root package name */
                private final dy f23984a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f23984a.ab(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23984a = this;
                }
            });
        }
        this.aq = view.findViewById(R.id.pdd_res_0x7f090e26);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09073a);
        this.ar = frameLayout;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new a());
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(R.id.pdd_res_0x7f090bcd);
        this.h = lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimationFromUrl(f);
            lottieAnimationView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.dy.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f23980a;

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                    if (!com.android.efix.d.c(new Object[]{view2}, this, f23980a, false, 23667).f1422a && dy.this.l != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.U(dy.this.l, 0);
                        if (dy.this.h.isAnimating()) {
                            dy.this.h.setFrame((int) dy.this.h.getMaxFrame());
                            dy.this.h.cancelAnimation();
                        }
                        dy.this.h.setVisibility(8);
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                }
            });
        }
        this.at = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a17);
        this.l = (ImageView) view.findViewById(R.id.pdd_res_0x7f090bce);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0919a4);
        this.as = textView;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.moment_like_text));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void X(com.xunmeng.pinduoduo.social.new_moments.a.ay ayVar, View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && this.m != null) {
            String str = com.pushsdk.a.d;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075jU", "0");
            JSONObject jSONObject = new JSONObject();
            try {
                Moment moment = this.m;
                if (moment != null) {
                    str = moment.getBroadcastSn();
                }
                jSONObject.put("tag", str);
                jSONObject.put("target_pos", getAdapterPosition());
                jSONObject.put("scroll_section_bottom", true);
                jSONObject.put("cell_model_identifier", ayVar.r);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            if (this.x != null) {
                this.x.g(this.m, null, O(), jSONObject);
            }
            if (com.xunmeng.pinduoduo.social.common.util.ap.b(this.m)) {
                if (502 == this.m.getType()) {
                    com.xunmeng.pinduoduo.social.common.util.h.g(view.getContext(), this.m).pageElSn(3717199).click().track();
                    return;
                }
                return;
            }
            com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.m).pageElSn(99002).click().track();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Y(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && this.m != null) {
            com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.m).pageElSn(1365222).click().track();
            Moment moment = this.m;
            if (moment != null) {
                if (moment.getType() == 501 && this.m.getStorageType() == 203) {
                    aB(view);
                } else if (this.m.getType() == 403) {
                    aw(this.m, view);
                } else {
                    ax(this.m, view);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void V(Moment moment, View view) {
        ay(moment);
    }
}
