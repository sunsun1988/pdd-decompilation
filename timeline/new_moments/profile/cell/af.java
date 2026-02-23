package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.timeline.b.bo;
import com.xunmeng.pinduoduo.timeline.entity.ExtUserInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentsProfileMessage;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.service.dh;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class af extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.profile.a.k> {

    /* renamed from: a  reason: collision with root package name */
    public MomentsUserProfileInfo f24312a;
    public ExtUserInfo f;
    private final RelativeLayout l;
    private final TextView m;
    private final TextView n;
    private final com.xunmeng.pinduoduo.social.common.view.q o;
    private final View.OnClickListener p;

    private void q() {
        MomentsUserProfileInfo momentsUserProfileInfo = this.f24312a;
        if (momentsUserProfileInfo == null) {
            return;
        }
        if (momentsUserProfileInfo.getRemainingTimes() <= 0) {
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_profile_ask_who_limited_v2));
            return;
        }
        A(com.pushsdk.a.d, LoadingType.TRANSPARENT);
        dh.a().b(this.itemView.getContext(), this.f24312a.getOtherScid(), true, "user_profile", new CMTCallback<MomentsProfileMessage>() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.af.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, MomentsProfileMessage momentsProfileMessage) {
                if (af.this.L_() && af.this.f24312a != null && momentsProfileMessage != null && momentsProfileMessage.isSuccess()) {
                    af.this.f24312a.setRemainingTimes(momentsProfileMessage.getRemainingTimes());
                    af.this.f24312a.setMessages(momentsProfileMessage.getMessages());
                }
                bo.a(momentsProfileMessage, ImString.getString((int) R.string.app_timeline_profile_ask_who_success), ImString.getString((int) R.string.app_timeline_profile_ask_who_failed));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                af.this.B();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
                    ToastUtil.showCustomToast(httpError.getError_msg());
                } else {
                    ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_profile_ask_who_failed));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_profile_ask_who_failed));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: g */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.profile.a.k kVar) {
        boolean z;
        String str;
        String str2;
        MomentsUserProfileInfo momentsUserProfileInfo = kVar.b;
        this.f24312a = momentsUserProfileInfo;
        if (momentsUserProfileInfo == null) {
            return;
        }
        ExtUserInfo userInfo = momentsUserProfileInfo.getUserInfo();
        this.f = userInfo;
        int gender = userInfo.getGender();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.f24312a.getMessages()) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!this.f.isFriend() && !z) {
            TextView textView = this.m;
            Object[] objArr = new Object[1];
            if (gender == 1) {
                str2 = ImString.get(R.string.app_timeline_male);
            } else {
                str2 = ImString.get(R.string.app_timeline_female);
            }
            objArr[0] = str2;
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString(R.string.app_timeline_user_ask_title, objArr));
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, ImString.get(R.string.app_timeline_user_ask));
            this.l.setOnClickListener(this.o);
            return;
        }
        TextView textView2 = this.m;
        Object[] objArr2 = new Object[1];
        if (gender == 1) {
            str = ImString.get(R.string.app_timeline_male);
        } else {
            str = ImString.get(R.string.app_timeline_female);
        }
        objArr2[0] = str;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.getString(R.string.app_timeline_user_chat_title, objArr2));
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, ImString.get(R.string.app_timeline_user_chat_btn));
        this.l.setOnClickListener(this.p);
    }

    public af(View view) {
        super(view);
        this.o = new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.ag
            private final af b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.h(view2);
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
        };
        this.p = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.af.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String otherScid;
                Context context = af.this.itemView.getContext();
                if (af.this.f24312a == null) {
                    otherScid = com.pushsdk.a.d;
                } else {
                    otherScid = af.this.f24312a.getOtherScid();
                }
                com.xunmeng.pinduoduo.timeline.b.ar.j(context, otherScid, af.this.f.getAvatarNew(), af.this.f.getDisplayName(), false);
                EventTrackSafetyUtils.with(view2.getContext()).pageElSn(2299841).click().track();
            }
        };
        this.l = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913d6);
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f0918d8);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f0918d7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        q();
        EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(2099849).click().track();
    }
}
