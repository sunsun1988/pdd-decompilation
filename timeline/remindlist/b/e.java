package com.xunmeng.pinduoduo.timeline.remindlist.b;

import android.graphics.drawable.ColorDrawable;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleImageView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.rich.entity.MiddleModuleItem;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.remindlist.RemindListFragment;
import com.xunmeng.pinduoduo.timeline.remindlist.constant.RemindListConsts;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.QuickPraiseMoment;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.Remind;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.RightModuleData;
import com.xunmeng.pinduoduo.timeline.remindlist.view.RemindRecGoodsView;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e extends cs {

    /* renamed from: a  reason: collision with root package name */
    public boolean f24594a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MiddleModuleItem x(List list) {
        return (MiddleModuleItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    private void an(Remind remind) {
        com.xunmeng.pinduoduo.social.common.util.as.k(this.O);
        RemindRecGoodsView remindRecGoodsView = new RemindRecGoodsView(this.itemView.getContext());
        remindRecGoodsView.n(remind, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.aa

            /* renamed from: a  reason: collision with root package name */
            private final e f24522a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f24522a.X(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24522a = this;
            }
        });
        remindRecGoodsView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.O.addView(remindRecGoodsView);
        ViewGroup.LayoutParams layoutParams = this.O.getLayoutParams();
        layoutParams.width = ((ScreenUtil.getDisplayWidth(this.itemView.getContext()) - RemindListConsts.d) - RemindListConsts.e) - this.U;
        this.O.setLayoutParams(layoutParams);
    }

    private void ap(final Remind remind) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.z).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, remind) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.ad
            private final e b;
            private final Remind c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.q(this.c, (RemindListFragment) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = remind;
            }
        });
    }

    private void aq(final Remind remind) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.z).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, remind) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.ae
            private final e b;
            private final Remind c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.p(this.c, (RemindListFragment) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = remind;
            }
        });
    }

    private boolean as(final Remind remind, final BaseActivity baseActivity) {
        if (!com.xunmeng.pinduoduo.util.x.c(this.z) || remind.getInteractionStorageType() != 44 || !remind.isBtnOrigin()) {
            return false;
        }
        com.xunmeng.pinduoduo.timeline.remindlist.c.a.a().e(baseActivity, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getFromUser()).h(af.f24524a).j(com.pushsdk.a.d), "HOMEPAGE_RECOMMEND_FRIEND_REMIND", new ModuleServiceCallback(this, baseActivity, remind) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.ag

            /* renamed from: a  reason: collision with root package name */
            private final e f24525a;
            private final BaseActivity b;
            private final Remind c;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                this.f24525a.o(this.b, this.c, (Pair) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24525a = this;
                this.b = baseActivity;
                this.c = remind;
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
        return true;
    }

    public static e c(ViewGroup viewGroup, WeakReference<RemindListFragment> weakReference, com.xunmeng.pinduoduo.timeline.remindlist.service.a<Remind> aVar) {
        return new e(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c055a, viewGroup, false), weakReference, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JSONObject w(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return new JSONObject();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.b.cs
    protected void b() {
        if (this.f24594a) {
            com.xunmeng.pinduoduo.timeline.remindlist.d.aa.c(this.K);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.b.cs
    protected Map<String, String> e(Remind remind) {
        EventTrackSafetyUtils.Builder pageElSn = com.xunmeng.pinduoduo.timeline.remindlist.d.c.a(this.itemView.getContext(), remind.getRemindSn(), remind.getInteractionType()).pageElSn(839530);
        if (remind.getInteractionStorageType() == 7) {
            pageElSn.append("apply", 1);
        } else if (remind.getInteractionStorageType() == 6) {
            pageElSn.append("apply", 0).append("is_topic", remind.isFromTopic() ? 1 : 0).appendSafely("apply_scid", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getFromUser()).h(n.f24601a).j(com.pushsdk.a.d));
        }
        return pageElSn.click().track();
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.b.cs
    protected int g(final Remind remind) {
        if (!com.xunmeng.pinduoduo.util.x.c(this.z)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075n2", "0");
            return 0;
        } else if (remind.getIsDeletedTimeline() != 1 && (remind.getQuickCommentState() != 0 || remind.getQuickCommentStateV2() != 0)) {
            Object obj = null;
            if (com.xunmeng.pinduoduo.timeline.remindlist.d.d.m(remind, this.itemView.getContext())) {
                obj = new com.xunmeng.pinduoduo.timeline.remindlist.d.a.a(this.L, this.A);
            } else {
                int interactionStorageType = remind.getInteractionStorageType();
                if (interactionStorageType != 1) {
                    if (interactionStorageType != 4) {
                        if (interactionStorageType == 7) {
                            if (com.xunmeng.pinduoduo.timeline.remindlist.d.d.n(remind)) {
                                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.N).f(s.b);
                                this.S = 0;
                                obj = new com.xunmeng.pinduoduo.timeline.remindlist.d.a.r(this.L, this.A);
                            } else {
                                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.N).f(t.b);
                                this.S = 0;
                            }
                        }
                    } else {
                        obj = new com.xunmeng.pinduoduo.timeline.remindlist.d.a.i(this.L, this.A, 4911213);
                    }
                } else if (com.xunmeng.pinduoduo.timeline.extension.b.b.a(remind.getScid()) && !remind.isHideQuickCommentBtn()) {
                    obj = new com.xunmeng.pinduoduo.timeline.remindlist.d.a.m(this.L, this.A);
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075na", "0");
                }
            }
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(obj).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, remind) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.u
                private final e b;
                private final Remind c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj2) {
                    this.b.s(this.c, (com.xunmeng.pinduoduo.timeline.remindlist.d.a.d) obj2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = remind;
                }
            });
            return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(obj).h(v.f24606a).j(0));
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075n3", "0");
            return 0;
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.b.cs
    protected void i(Remind remind) {
        this.O.setTag(remind);
        this.O.removeAllViews();
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.O.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.topMargin = ScreenUtil.dip2px(9.0f);
        this.O.setLayoutParams(layoutParams);
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.x

            /* renamed from: a  reason: collision with root package name */
            private final e f24608a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f24608a.X(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24608a = this;
            }
        });
        if (com.xunmeng.pinduoduo.timeline.remindlist.constant.a.d(remind.getInteractionStorageType())) {
            if (!com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getNeedRecommendGoodsInfo()).h(y.f24609a).h(z.f24610a).j(true))) {
                layoutParams.topMargin = ScreenUtil.dip2px(4.0f);
                this.O.setLayoutParams(layoutParams);
                an(remind);
            }
        } else if (remind.getInteractionStorageType() == 7) {
            ao(remind);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(BaseActivity baseActivity, Remind remind, Pair pair) {
        if (pair != null) {
            if (!TextUtils.isEmpty((CharSequence) pair.second)) {
                ActivityToastUtil.showActivityToast(baseActivity, (String) pair.second);
            } else {
                ActivityToastUtil.showActivityToast(baseActivity, ImString.get(R.string.app_timeline_interaction_friends_rec_failed));
            }
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) pair.first)) {
                remind.setBtnOrigin(false);
                if (this.P != null) {
                    this.P.i(remind);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(Remind remind, RemindListFragment remindListFragment) {
        remindListFragment.H(new ArrayList(0), remind.getRemindSn(), true, true);
        ar(remind);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(Remind remind, RemindListFragment remindListFragment) {
        remindListFragment.H(new ArrayList(0), remind.getRemindSn(), true, false);
        ar(remind);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(Remind remind, com.xunmeng.pinduoduo.timeline.remindlist.d.a.d dVar) {
        dVar.t(remind, this.z, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.aj

            /* renamed from: a  reason: collision with root package name */
            private final e f24527a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f24527a.X(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24527a = this;
            }
        });
    }

    private void ao(final Remind remind) {
        List<QuickPraiseMoment> quickPraiseMomentList = remind.getQuickPraiseMomentList();
        if (quickPraiseMomentList != null && !quickPraiseMomentList.isEmpty()) {
            com.xunmeng.pinduoduo.social.common.util.as.k(this.O);
            PLog.logI("remind_list.InteractionUniversalTemplateViewHolder", "quickPraiseMomentsLl quickPraiseMomentList = " + com.xunmeng.pinduoduo.aop_defensor.l.u(quickPraiseMomentList), "0");
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(quickPraiseMomentList);
            while (V.hasNext()) {
                QuickPraiseMoment quickPraiseMoment = (QuickPraiseMoment) V.next();
                if (quickPraiseMoment != null) {
                    FrameLayout frameLayout = new FrameLayout(this.itemView.getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ScreenUtil.dip2px(48.0f), ScreenUtil.dip2px(48.0f));
                    layoutParams.rightMargin = ScreenUtil.dip2px(4.0f);
                    frameLayout.setLayoutParams(layoutParams);
                    FlexibleImageView flexibleImageView = new FlexibleImageView(this.itemView.getContext());
                    flexibleImageView.setLayoutParams(new FrameLayout.LayoutParams(ScreenUtil.dip2px(48.0f), ScreenUtil.dip2px(48.0f)));
                    flexibleImageView.c(ScreenUtil.dip2px(2.0f));
                    com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(quickPraiseMoment.getImageUrl()).centerCrop().into(flexibleImageView);
                    frameLayout.addView(flexibleImageView);
                    FlexibleImageView flexibleImageView2 = new FlexibleImageView(this.itemView.getContext());
                    flexibleImageView2.setImageDrawable(new ColorDrawable(com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a("#0A000000", 0)));
                    flexibleImageView2.c(ScreenUtil.dip2px(2.0f));
                    frameLayout.addView(flexibleImageView2);
                    final String jumpUrl = quickPraiseMoment.getJumpUrl();
                    if (!TextUtils.isEmpty(jumpUrl)) {
                        frameLayout.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this, jumpUrl, remind) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.ab
                            private final e b;
                            private final String c;
                            private final Remind d;

                            @Override // com.xunmeng.pinduoduo.social.common.view.q
                            public void a(View view) {
                                this.b.r(this.c, this.d, view);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.b = this;
                                this.c = jumpUrl;
                                this.d = remind;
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
                    this.O.addView(frameLayout);
                }
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075nD", "0");
    }

    private void ar(Remind remind) {
        String broadcastSn = remind.getBroadcastSn();
        String scid = remind.getScid();
        if (!TextUtils.isEmpty(broadcastSn) && !TextUtils.isEmpty(scid)) {
            com.xunmeng.pinduoduo.timeline.helper.n.a(broadcastSn, scid);
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075nE", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean y(List list) {
        return !list.isEmpty();
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.b.cs
    protected boolean d(View view, Remind remind) {
        boolean z;
        if (remind.getInteractionStorageType() == 62) {
            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getNeedRecommendGoodsInfo()).h(f.f24595a).h(g.f24596a).j(true));
            if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getNeedRecommendGoodsInfo()).h(r.f24605a).j(0)) == 3) {
                z = true;
            } else {
                z = false;
            }
            if (!g && z) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075mD", "0");
                String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getMidArea()).h(ac.f24523a).h(ak.f24528a).g(al.f24529a).h(am.f24530a).h(an.f24531a).j(com.pushsdk.a.d);
                List list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getNeedRecommendGoodsInfo()).h(ao.f24532a).j(new ArrayList());
                final String str2 = ImString.get(R.string.app_timeline_remind_rec_goods_detail_popup_url);
                final JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    jSONObject.put("comment_text", str);
                    jSONObject.put("display_name", com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getFromUser()).h(ap.f24533a).j(com.pushsdk.a.d));
                    jSONObject.put("avatar", com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getFromUser()).h(h.f24597a).j(com.pushsdk.a.d));
                    a.b.h(list).m(i.f24598a).m(j.f24599a).l(k.b(jSONArray));
                    jSONObject.put("goods_info", jSONArray);
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.z).h(l.f24600a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(str2, jSONObject) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.m
                    private final String b;
                    private final JSONObject c;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        com.xunmeng.pinduoduo.social.common.util.bj.f((FragmentActivity) obj, this.b, "remind_list.InteractionUniversalTemplateViewHolder", this.c.toString(), false, false, ImString.get(R.string.app_timeline_remind_rec_goods_detail_popup_name), null, null);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = str2;
                        this.c = jSONObject;
                    }
                });
                return true;
            }
        } else if (remind.getInteractionStorageType() == 94) {
            ap(remind);
            return false;
        } else if (remind.getInteractionStorageType() == 95) {
            aq(remind);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.remindlist.b.cs
    public Map<String, String> f(Remind remind) {
        if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getMidArea()).h(o.f24602a).h(p.f24603a).j(false))) {
            return com.xunmeng.pinduoduo.timeline.remindlist.d.c.a(this.itemView.getContext(), remind.getRemindSn(), remind.getInteractionStorageType()).pageElSn(2616593).append("scid", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getFromUser()).h(q.f24604a).j(com.pushsdk.a.d)).append("tl_timestamp", (Object) Long.valueOf(remind.getTimestamp())).click().track();
        }
        return super.f(remind);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    @Override // com.xunmeng.pinduoduo.timeline.remindlist.b.cs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.util.Map<java.lang.String, java.lang.String> h(com.xunmeng.pinduoduo.timeline.remindlist.entity.Remind r3, android.view.View r4, java.util.Map<java.lang.String, java.lang.String> r5) {
        /*
            r2 = this;
            com.xunmeng.pinduoduo.timeline.remindlist.entity.MiddleModuleData r0 = r3.getMidArea()
            com.xunmeng.pinduoduo.arch.foundation.b.f r0 = com.xunmeng.pinduoduo.arch.foundation.b.f.c(r0)
            com.xunmeng.pinduoduo.arch.foundation.a.c r1 = com.xunmeng.pinduoduo.timeline.remindlist.b.w.f24607a
            com.xunmeng.pinduoduo.arch.foundation.b.f r0 = r0.h(r1)
            r1 = 0
            java.lang.Object r0 = r0.j(r1)
            if (r0 == 0) goto L2e
            int r0 = r3.getInteractionStorageType()
            boolean r0 = com.xunmeng.pinduoduo.timeline.remindlist.constant.a.a(r0)
            if (r0 == 0) goto L23
            r0 = 4822971(0x4997bb, float:6.758422E-39)
            goto L2f
        L23:
            int r0 = r3.getInteractionStorageType()
            r1 = 5
            if (r0 != r1) goto L2e
            r0 = 5606642(0x558cf2, float:7.856579E-39)
            goto L2f
        L2e:
            r0 = 0
        L2f:
            if (r0 == 0) goto L50
            android.content.Context r4 = r4.getContext()
            java.lang.String r1 = r3.getRemindSn()
            int r3 = r3.getInteractionStorageType()
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r3 = com.xunmeng.pinduoduo.timeline.remindlist.d.c.a(r4, r1, r3)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r3 = r3.pageElSn(r0)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r3 = r3.click()
            java.util.Map r3 = r3.track()
            r5.putAll(r3)
        L50:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.timeline.remindlist.b.e.h(com.xunmeng.pinduoduo.timeline.remindlist.entity.Remind, android.view.View, java.util.Map):java.util.Map");
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.b.cs
    protected boolean k(BaseActivity baseActivity, Remind remind) {
        if (remind.getInteractionStorageType() == 94) {
            ap(remind);
            return false;
        } else if (remind.getInteractionStorageType() == 95) {
            aq(remind);
            return false;
        } else {
            return as(remind, baseActivity);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.b.cs
    protected Map<String, String> l(Remind remind) {
        if (remind.getInteractionStorageType() == 42) {
            if (remind.isBtnOrigin()) {
                return com.xunmeng.pinduoduo.timeline.remindlist.d.c.a(this.itemView.getContext(), remind.getRemindSn(), 42).pageElSn(6425617).click().track();
            }
        } else if (remind.getInteractionStorageType() == 44) {
            if (remind.isBtnOrigin()) {
                return com.xunmeng.pinduoduo.timeline.remindlist.d.c.a(this.itemView.getContext(), remind.getRemindSn(), 44).pageElSn(6428812).click().track();
            }
        } else if (remind.getInteractionStorageType() == 6) {
            if (remind.isBtnOrigin()) {
                com.xunmeng.pinduoduo.timeline.remindlist.d.c.a(this.itemView.getContext(), remind.getRemindSn(), remind.getInteractionType()).pageElSn(1757161).append("request_status", 1).append("is_topic", remind.isFromTopic() ? 1 : 0).click().track();
            }
        } else {
            return com.xunmeng.pinduoduo.timeline.remindlist.d.c.a(this.itemView.getContext(), remind.getRemindSn(), remind.getInteractionStorageType()).pageElSn(4695110).click().track();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.b.cs
    protected void m(Remind remind) {
        if (com.xunmeng.pinduoduo.timeline.b.ap.V()) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getMidArea()).h(ah.f24526a).f(ai.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(String str, Remind remind, View view) {
        RouterService.getInstance().builder(this.itemView.getContext(), str).t(com.xunmeng.pinduoduo.timeline.remindlist.d.c.a(this.itemView.getContext(), remind.getRemindSn(), remind.getInteractionStorageType()).pageElSn(6833501).click().track()).r();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.remindlist.b.cs
    public boolean j(Remind remind, RightModuleData rightModuleData) {
        return false;
    }

    protected e(View view, WeakReference<RemindListFragment> weakReference, com.xunmeng.pinduoduo.timeline.remindlist.service.a<Remind> aVar) {
        super(view, weakReference, aVar);
    }
}
