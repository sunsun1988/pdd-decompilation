package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.view.View;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.timeline.entity.ExtUserInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class an extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.profile.a.n> {
    private boolean h;
    private int l;
    private View m;
    private TextView n;
    private TextView o;
    private ExtUserInfo p;
    private String q;

    private void P() {
        boolean z;
        EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(633258).append("scid", this.q);
        ExtUserInfo extUserInfo = this.p;
        if (extUserInfo != null && extUserInfo.isFriend()) {
            z = true;
        } else {
            z = false;
        }
        append.append("friend_status", z).impr().track();
    }

    private void Q() {
        new TimelineInternalServiceImpl().transformUserPublish(this.itemView.getContext(), 1, 4, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.ap

            /* renamed from: a  reason: collision with root package name */
            private final an f24320a;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                this.f24320a.f((Boolean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24320a = this;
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

    private void R(String str) {
        if (this.h) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ku", "0");
            return;
        }
        this.h = true;
        TimelineInternalServiceImpl timelineInternalServiceImpl = new TimelineInternalServiceImpl();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("other_scid", str);
        timelineInternalServiceImpl.remindOpenTimeline(null, jsonObject.toString(), null);
    }

    private void S() {
        boolean z;
        EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(633258).append("scid", this.q);
        ExtUserInfo extUserInfo = this.p;
        if (extUserInfo != null && extUserInfo.isFriend()) {
            z = true;
        } else {
            z = false;
        }
        append.append("friend_status", z).click().track();
    }

    private void s() {
        PLog.logI("ProfileInviteCell", "clickAction type is " + this.l, "0");
        int i = this.l;
        if (i != 1) {
            if (i == 2) {
                Q();
                return;
            }
            return;
        }
        R(this.q);
        S();
        ActivityToastUtil.showActivityToast(com.xunmeng.pinduoduo.util.x.d(this.itemView.getContext()), ImString.get(R.string.app_timeline_success_remind_toast));
    }

    private void t() {
        boolean z;
        EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(633261).append("scid", this.q);
        ExtUserInfo extUserInfo = this.p;
        if (extUserInfo != null && extUserInfo.isFriend()) {
            z = true;
        } else {
            z = false;
        }
        append.append("friend_status", z).impr().track();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.profile.a.n nVar) {
        MomentsUserProfileInfo.InviteOpenModule inviteOpenModule;
        MomentsUserProfileInfo momentsUserProfileInfo = nVar.b;
        if (momentsUserProfileInfo == null || (inviteOpenModule = momentsUserProfileInfo.getInviteOpenModule()) == null) {
            return;
        }
        this.q = momentsUserProfileInfo.getOtherScid();
        this.p = momentsUserProfileInfo.getUserInfo();
        this.l = inviteOpenModule.getType();
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.m, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, inviteOpenModule.getDesc());
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, inviteOpenModule.getButtonText());
        if (this.l == 2) {
            t();
        } else {
            P();
        }
    }

    public an(View view) {
        super(view);
        r(view);
    }

    private void r(View view) {
        this.m = view.findViewById(R.id.pdd_res_0x7f090ea6);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091920);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091921);
        this.o = textView;
        textView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.ao
            private final an b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.g(view2);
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(Boolean bool) {
        if (!L_()) {
            return;
        }
        boolean z = true;
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf((bool == null || !com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) ? false : false);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075l2\u0005\u0007%s", "0", objArr);
        if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_open_success_text));
            com.xunmeng.pinduoduo.timeline.b.ar.o(this.itemView.getContext(), 0, 10002, EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(633261).append("scid", this.q).append("friend_status", com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.p).h(aq.f24321a).j(false)).click().track());
            return;
        }
        ActivityToastUtil.showActivityToast(com.xunmeng.pinduoduo.util.x.d(this.itemView.getContext()), ImString.get(R.string.app_timeline_welcome_failed));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        s();
    }
}
