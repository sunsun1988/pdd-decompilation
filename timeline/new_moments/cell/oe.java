package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.transforms.CircleAvatarTransform;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.badge.NoticeEntity;
import com.xunmeng.pinduoduo.social.common.entity.CommentWorkInfo;
import com.xunmeng.pinduoduo.social.common.ugc.UgcOutBean;
import com.xunmeng.pinduoduo.social.common.view.AvatarListLayoutV2;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.timeline.extension.badge.entity.UserBrief;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class oe extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.b.i> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24194a;
    private final int Q;
    private final int R;
    private final RelativeLayout S;
    private final RoundedImageView T;
    private final ImageView U;
    private final AvatarListLayoutV2 V;
    private final TextView W;
    private final FlexibleTextView X;
    private final View Y;
    private final LinearLayout Z;
    private final LinearLayout aa;
    private final LinearLayout ab;
    private final com.xunmeng.pinduoduo.timeline.service.ch ac;
    private List<UgcOutBean> ad;
    private boolean ae;

    private void af(NoticeEntity noticeEntity, int i, List<String> list, List<Integer> list2) {
        int i2;
        if (com.android.efix.d.c(new Object[]{noticeEntity, new Integer(i), list, list2}, this, f24194a, false, 23868).f1422a) {
            return;
        }
        this.S.setVisibility(0);
        this.T.setVisibility(0);
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(noticeEntity).h(or.f24207a).h(ox.f24211a).g(oy.f24212a).h(oz.f24213a).h(pa.f24215a).j(com.pushsdk.a.d);
        String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(noticeEntity).h(pb.f24216a).h(pc.f24217a).g(pd.f24218a).h(oh.f24197a).h(oi.f24198a).j(com.pushsdk.a.d);
        Integer num = (Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(noticeEntity).h(oj.f24199a).h(ok.f24200a).g(ol.f24201a).h(om.f24202a).j(null);
        if (num != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.p.b(num);
        } else {
            i2 = -1;
        }
        if (!TextUtils.isEmpty(str)) {
            list.add(str);
        }
        if (-1 != i2) {
            list2.add(Integer.valueOf(i2));
        }
        com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(str).centerCrop().into(this.T);
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.social.common.util.e.a(this.U.getContext()).load(str2).centerCrop().imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).transform(new CircleAvatarTransform(this.U.getContext(), 0.0f, 0, ScreenUtil.dip2px(1.0f), -1)).into(this.U);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.U, 0);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.W, ImString.format(R.string.app_timeline_interaction_entry_count, Integer.valueOf(i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ah */
    public void P(final View view) {
        List<UgcOutBean> list;
        if (!com.android.efix.d.c(new Object[]{view}, this, f24194a, false, 23876).f1422a && !com.xunmeng.pinduoduo.util.aa.a() && view != null) {
            if (view.getTag() instanceof WorkSpec) {
                final WorkSpec workSpec = (WorkSpec) view.getTag();
                JSONObject jSONObject = null;
                try {
                    jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(workSpec.input);
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
                final String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).h(os.f24208a).j(com.pushsdk.a.d);
                com.xunmeng.pinduoduo.arch.foundation.b.f.c((CommentWorkInfo) JSONFormatUtils.fromJson((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).h(oq.f24206a).j(com.pushsdk.a.d), CommentWorkInfo.class)).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, workSpec, str, view) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ot
                    private final oe b;
                    private final WorkSpec c;
                    private final String d;
                    private final View e;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        this.b.g(this.c, this.d, this.e, (CommentWorkInfo) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = workSpec;
                        this.d = str;
                        this.e = view;
                    }
                });
            } else if (view.getTag() instanceof com.xunmeng.pinduoduo.social.common.comment.u) {
                com.xunmeng.pinduoduo.social.common.comment.u uVar = (com.xunmeng.pinduoduo.social.common.comment.u) view.getTag();
                if (com.xunmeng.pinduoduo.social.common.util.ci.ae()) {
                    ai(this.itemView.getContext(), uVar);
                } else if (uVar.l == 80003) {
                    AlertDialogHelper.build(view.getContext()).title(ImString.get(R.string.app_timeline_comment_moment_not_exist)).showCloseBtn(true).confirm().confirm(ImString.get(R.string.app_timeline_comment_moment_deleted_dialog_confirm_btn_text)).cancelable(false).canceledOnTouchOutside(true).show();
                } else if (uVar instanceof com.xunmeng.pinduoduo.social.common.comment.y) {
                    com.xunmeng.pinduoduo.social.common.comment.y yVar = (com.xunmeng.pinduoduo.social.common.comment.y) uVar;
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("tl_scid", yVar.y());
                        jSONObject2.put("tl_timestamp", yVar.A());
                        jSONObject2.put(Consts.ERRPR_CODE, yVar.l);
                        jSONObject2.put("broadcast_sn", yVar.w());
                        jSONObject2.put("conversation_info", com.xunmeng.pinduoduo.aop_defensor.k.c(JSONFormatUtils.toJson(com.xunmeng.pinduoduo.arch.foundation.b.f.c(yVar.f).h(ou.f24209a).j(Collections.emptyList()))));
                    } catch (JSONException e2) {
                        ThrowableExtension.printStackTrace(e2);
                    }
                    RouterService.getInstance().builder(view.getContext(), "timeline_detail_launch.html").s(jSONObject2).r();
                }
                com.xunmeng.pinduoduo.social.common.comment.e.l(uVar);
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
                if (this.y != null) {
                    this.y.h(SectionEvent.obtain("cell_interaction_entry_module_reload", uVar));
                }
            } else if (view.getTag() instanceof UgcOutBean) {
                UgcOutBean ugcOutBean = (UgcOutBean) view.getTag();
                List<UgcOutBean> a2 = com.xunmeng.pinduoduo.social.common.ugc.a.a();
                if (ugcOutBean != null && !TextUtils.isEmpty(ugcOutBean.getOutId()) && !a2.isEmpty()) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(a2);
                    while (true) {
                        if (!V.hasNext()) {
                            break;
                        }
                        UgcOutBean ugcOutBean2 = (UgcOutBean) V.next();
                        if (ugcOutBean2 == null) {
                            V.remove();
                        } else if (!TextUtils.isEmpty(ugcOutBean.getOutId()) && TextUtils.equals(ugcOutBean.getOutId(), ugcOutBean2.getOutId())) {
                            V.remove();
                            break;
                        }
                    }
                    List<UgcOutBean> list2 = this.ad;
                    if (list2 != null) {
                        list2.remove(ugcOutBean);
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
                    com.xunmeng.pinduoduo.social.common.ugc.a.b(a2);
                    if (this.x instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.b) {
                        ((com.xunmeng.pinduoduo.timeline.new_moments.c.b) this.x).ah();
                        return;
                    }
                    return;
                }
                if (ugcOutBean != null && (list = this.ad) != null) {
                    list.remove(ugcOutBean);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
            }
        }
    }

    private void ai(Context context, com.xunmeng.pinduoduo.social.common.comment.u uVar) {
        if (com.android.efix.d.c(new Object[]{context, uVar}, this, f24194a, false, 23878).f1422a) {
            return;
        }
        if (uVar instanceof com.xunmeng.pinduoduo.social.common.comment.ab) {
            try {
                JSONObject jSONObject = new JSONObject(uVar.m);
                com.xunmeng.pinduoduo.timeline.b.ar.d(context, jSONObject.optString("tab_id"), jSONObject.optString("post_sn"), jSONObject.optString("comment_sn"), "comment_risk", true);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        } else if (uVar instanceof com.xunmeng.pinduoduo.social.common.comment.y) {
            if (uVar.l == 80003) {
                AlertDialogHelper.build(context).title(ImString.get(R.string.app_timeline_comment_moment_not_exist)).showCloseBtn(true).confirm().confirm(ImString.get(R.string.app_timeline_comment_moment_deleted_dialog_confirm_btn_text)).cancelable(false).canceledOnTouchOutside(true).show();
                return;
            }
            com.xunmeng.pinduoduo.social.common.comment.y yVar = (com.xunmeng.pinduoduo.social.common.comment.y) uVar;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("tl_scid", yVar.y());
                jSONObject2.put("tl_timestamp", yVar.A());
                jSONObject2.put(Consts.ERRPR_CODE, yVar.l);
                jSONObject2.put("broadcast_sn", yVar.w());
                jSONObject2.put("conversation_info", com.xunmeng.pinduoduo.aop_defensor.k.c(JSONFormatUtils.toJson(com.xunmeng.pinduoduo.arch.foundation.b.f.c(yVar.f).h(ov.f24210a).j(Collections.emptyList()))));
            } catch (JSONException e2) {
                ThrowableExtension.printStackTrace(e2);
            }
            RouterService.getInstance().builder(context, "timeline_detail_launch.html").s(jSONObject2).r();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Integer n(List list) {
        return (Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ UserBrief p(List list) {
        return (UserBrief) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ UserBrief r(List list) {
        return (UserBrief) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    private void ag(List<WorkSpec> list, List<com.xunmeng.pinduoduo.social.common.comment.u> list2, List<UgcOutBean> list3, boolean z) {
        int dip2px;
        if (com.android.efix.d.c(new Object[]{list, list2, list3, new Byte(z ? (byte) 1 : (byte) 0)}, this, f24194a, false, 23871).f1422a) {
            return;
        }
        this.Z.removeAllViews();
        boolean isEmpty = list.isEmpty();
        int i = R.id.pdd_res_0x7f0917bb;
        int i2 = R.layout.pdd_res_0x7f0c06a8;
        if (isEmpty) {
            this.Z.setVisibility(8);
        } else {
            this.Z.setVisibility(0);
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            int i3 = 0;
            while (i3 < u) {
                WorkSpec workSpec = (WorkSpec) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i3);
                View inflate = LayoutInflater.from(this.itemView.getContext()).inflate(R.layout.pdd_res_0x7f0c06a8, (ViewGroup) this.Z, false);
                TextView textView = (TextView) inflate.findViewById(i);
                if (textView != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_timeline_msg_entry_comment_post_failed));
                }
                this.Z.addView(inflate);
                inflate.setTag(workSpec);
                inflate.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.on

                    /* renamed from: a  reason: collision with root package name */
                    private final oe f24203a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f24203a.P(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24203a = this;
                    }
                });
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) inflate.getLayoutParams();
                if (i3 == 0) {
                    if (z) {
                        dip2px = ScreenUtil.dip2px(16.0f);
                    } else {
                        dip2px = 0;
                    }
                } else {
                    dip2px = ScreenUtil.dip2px(4.0f);
                }
                layoutParams.topMargin = dip2px;
                inflate.setLayoutParams(layoutParams);
                i3++;
                i = R.id.pdd_res_0x7f0917bb;
            }
        }
        this.ab.removeAllViews();
        if (list2.isEmpty()) {
            this.ab.setVisibility(8);
        } else {
            this.ab.setVisibility(0);
            int u2 = com.xunmeng.pinduoduo.aop_defensor.l.u(list2);
            int i4 = 0;
            while (i4 < u2) {
                com.xunmeng.pinduoduo.social.common.comment.u uVar = (com.xunmeng.pinduoduo.social.common.comment.u) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, i4);
                View inflate2 = LayoutInflater.from(this.itemView.getContext()).inflate(i2, (ViewGroup) this.ab, false);
                TextView textView2 = (TextView) inflate2.findViewById(R.id.pdd_res_0x7f0917bb);
                if (textView2 != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.get(R.string.app_timeline_msg_entry_comment_post_failed));
                }
                this.ab.addView(inflate2);
                inflate2.setTag(uVar);
                inflate2.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.oo

                    /* renamed from: a  reason: collision with root package name */
                    private final oe f24204a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f24204a.P(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24204a = this;
                    }
                });
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) inflate2.getLayoutParams();
                int dip2px2 = ScreenUtil.dip2px(4.0f);
                if (i4 == 0) {
                    if (z) {
                        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
                            dip2px2 = ScreenUtil.dip2px(16.0f);
                        }
                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
                        dip2px2 = 0;
                    }
                }
                layoutParams2.topMargin = dip2px2;
                inflate2.setLayoutParams(layoutParams2);
                i4++;
                i2 = R.layout.pdd_res_0x7f0c06a8;
            }
        }
        int u3 = com.xunmeng.pinduoduo.aop_defensor.l.u(list) + com.xunmeng.pinduoduo.aop_defensor.l.u(list2);
        this.aa.removeAllViews();
        if (list3 != null && !list3.isEmpty()) {
            this.aa.setVisibility(0);
            for (int i5 = 0; i5 < com.xunmeng.pinduoduo.aop_defensor.l.u(list3); i5++) {
                UgcOutBean ugcOutBean = (UgcOutBean) com.xunmeng.pinduoduo.aop_defensor.l.y(list3, i5);
                if (ugcOutBean != null) {
                    View inflate3 = LayoutInflater.from(this.itemView.getContext()).inflate(R.layout.pdd_res_0x7f0c06aa, (ViewGroup) this.aa, false);
                    this.aa.addView(inflate3);
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) inflate3.getLayoutParams();
                    if (i5 == 0) {
                        layoutParams3.topMargin = ScreenUtil.dip2px(12.0f) * ((z || u3 > 0) ? 1 : 0);
                    } else {
                        layoutParams3.topMargin = ScreenUtil.dip2px(4.0f);
                    }
                    inflate3.setLayoutParams(layoutParams3);
                    inflate3.setTag(ugcOutBean);
                    inflate3.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.op

                        /* renamed from: a  reason: collision with root package name */
                        private final oe f24205a;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f24205a.P(view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f24205a = this;
                        }
                    });
                }
            }
            return;
        }
        this.aa.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01cd  */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(final com.xunmeng.pinduoduo.timeline.new_moments.b.i r21) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.timeline.new_moments.cell.oe.e(com.xunmeng.pinduoduo.timeline.new_moments.b.i):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(WorkSpec workSpec, String str, final View view, final CommentWorkInfo commentWorkInfo) {
        commentWorkInfo.setId(workSpec.id);
        commentWorkInfo.setRequestNanoTime(str);
        commentWorkInfo.setState(workSpec.state);
        commentWorkInfo.setError((HttpError) JSONFormatUtils.fromJson(workSpec.output, HttpError.class));
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075lW\u0005\u0007%s", "0", commentWorkInfo);
        if (com.xunmeng.pinduoduo.social.common.h.d.a(workSpec)) {
            try {
                JSONObject jSONObject = new JSONObject(workSpec.output);
                com.xunmeng.pinduoduo.timeline.b.ar.d(view.getContext(), jSONObject.optString("tab_id"), jSONObject.optString("post_sn"), jSONObject.optString("comment_sn"), "comment_risk", true);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        } else {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(commentWorkInfo.getError()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(view, commentWorkInfo) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ow
                private final View b;
                private final CommentWorkInfo c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    oe.h(this.b, this.c, (HttpError) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = view;
                    this.c = commentWorkInfo;
                }
            });
        }
        this.ac.a(commentWorkInfo.getId());
        if (this.y instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.a) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.c.a) this.y).bL(workSpec);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
    }

    public oe(View view) {
        super(view);
        this.Q = com.xunmeng.pinduoduo.social.common.e.a.b.p();
        this.R = com.xunmeng.pinduoduo.social.common.e.a.b.q();
        this.ac = com.xunmeng.pinduoduo.timeline.service.ci.d();
        this.S = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913ac);
        this.T = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.U = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909b5);
        this.V = (AvatarListLayoutV2) view.findViewById(R.id.pdd_res_0x7f090303);
        this.W = (TextView) view.findViewById(R.id.pdd_res_0x7f091919);
        this.X = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f09171b);
        this.Y = view.findViewById(R.id.pdd_res_0x7f090eda);
        this.Z = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090edb);
        this.ab = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f99);
        this.aa = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f9d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(View view, CommentWorkInfo commentWorkInfo, HttpError httpError) {
        if (httpError.getError_code() == 80003) {
            AlertDialogHelper.build(view.getContext()).title(ImString.get(R.string.app_timeline_comment_moment_not_exist)).confirm().confirm(ImString.get(R.string.app_timeline_comment_moment_deleted_dialog_confirm_btn_text)).cancelable(false).showCloseBtn(true).canceledOnTouchOutside(true).show();
        } else {
            com.xunmeng.pinduoduo.timeline.b.ar.e(view, commentWorkInfo.getScid(), commentWorkInfo.getTimestamp(), commentWorkInfo.getBroadcastSn(), commentWorkInfo.getConversationInfos(), httpError.getError_code());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean o(List list) {
        return !list.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean q(List list) {
        return !list.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean s(List list) {
        return !list.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(com.xunmeng.pinduoduo.timeline.new_moments.b.i iVar, View view) {
        com.xunmeng.pinduoduo.timeline.manager.q.n().A(com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()));
        com.xunmeng.pinduoduo.timeline.manager.q.n().y(0);
        Map<String, String> track = EventTrackSafetyUtils.with(view.getContext()).pageElSn(544353).append("head_number", com.xunmeng.pinduoduo.timeline.manager.q.n().d).append("ui_type", this.ae ? 1 : 0).appendSafely("remind_avatar_list", com.xunmeng.pinduoduo.timeline.manager.q.n().e).appendSafely("remind_type_list", com.xunmeng.pinduoduo.timeline.manager.q.n().f).click().track();
        if (iVar.f23871a) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075mz", "0");
            Activity a2 = com.xunmeng.pinduoduo.social.common.util.au.a(view.getContext());
            String str = ImString.get(R.string.app_timeline_interaction_entry_to_popup_link_url);
            String configuration = Configuration.getInstance().getConfiguration("timeline.interaction_entry_to_popup_data", "{\"title\":\"好友正在等待你的回复\"}");
            String str2 = ImString.get(R.string.app_timeline_interaction_entry_to_popup_name);
            if (a2 != null) {
                com.xunmeng.pinduoduo.social.common.util.bj.f(a2, str, "ModuleInteractionEntranceCell", configuration, false, true, str2, null, null);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.timeline.b.ar.q(view.getContext(), 1, track);
    }
}
