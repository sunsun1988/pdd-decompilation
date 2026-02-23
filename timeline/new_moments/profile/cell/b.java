package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.timeline.entity.ExtUserInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.profile.a.b> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24327a;
    private MomentsUserProfileInfo P;
    private String l;
    private String m;
    private LinearLayout n;
    private TextView o;
    private TextView p;
    private ExtUserInfo q;
    private TextView r;
    private TextView s;
    private boolean t;

    private void Q(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f24327a, false, 17312).f1422a) {
            return;
        }
        this.n = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090db2);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f09037e);
        this.r = (TextView) view.findViewById(R.id.pdd_res_0x7f09038e);
        this.s = (TextView) view.findViewById(R.id.pdd_res_0x7f091775);
        this.p = (TextView) view.findViewById(R.id.pdd_res_0x7f0916b6);
        this.o.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.c
            private final b b;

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
        });
        TextView textView = this.r;
        if (textView != null) {
            textView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.d
                private final b b;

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
    }

    private void R() {
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[0], this, f24327a, false, 17314).f1422a) {
            return;
        }
        this.n.setVisibility(0);
        if (this.q.isBeApplied()) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, ImString.get(R.string.im_btn_accept_friend_request_male));
            EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(1413570).impr().track();
            this.p.setVisibility(8);
            TextView textView = this.r;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView2 = this.o;
        MomentsUserProfileInfo momentsUserProfileInfo = this.P;
        if (momentsUserProfileInfo != null && momentsUserProfileInfo.getRecFriendModuleStyle() == 2) {
            i = R.string.app_timeline_profile_add_friends_v2;
        } else {
            i = R.string.app_timeline_profile_add_friends;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.get(i));
        TextView textView3 = this.r;
        if (textView3 != null) {
            Object[] objArr = new Object[1];
            if (this.q.getGender() == 1) {
                i2 = R.string.app_timeline_male;
            } else {
                i2 = R.string.app_timeline_female;
            }
            objArr[0] = ImString.getString(i2);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, ImString.format(R.string.app_timeline_profile_finish_add_friends, objArr));
        }
        if (this.q.isApply()) {
            if (this.t) {
                this.r.setVisibility(0);
                this.o.setVisibility(8);
                this.p.setVisibility(8);
            } else {
                this.r.setVisibility(8);
                this.p.setVisibility(0);
                this.o.setVisibility(0);
            }
            EventTrackSafetyUtils.with(d()).pageElSn(1413569).append("pmkt", this.m).append("scid", this.l).impr().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.profile.a.b bVar) {
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{bVar}, this, f24327a, false, 17313).f1422a) {
            return;
        }
        this.P = bVar.b;
        this.m = bVar.f24306a;
        MomentsUserProfileInfo momentsUserProfileInfo = this.P;
        if (momentsUserProfileInfo == null) {
            return;
        }
        MomentsUserProfileInfo.RecFriendsListInfo recFriendsListInfo = momentsUserProfileInfo.getRecFriendsListInfo();
        if ((recFriendsListInfo == null || !recFriendsListInfo.isShow() || recFriendsListInfo.getRecUserList().isEmpty()) && this.P.getRecFriendModuleStyle() != 2) {
            z = false;
        }
        this.t = z;
        this.l = this.P.getOtherScid();
        this.q = this.P.getUserInfo();
        R();
        if (TextUtils.isEmpty(this.P.getStrangerBroadcastCountText())) {
            this.s.getLayoutParams().height = ScreenUtil.dip2px(20.0f);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.s, com.pushsdk.a.d);
        } else {
            this.s.getLayoutParams().height = ScreenUtil.dip2px(48.0f);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.s, this.P.getStrangerBroadcastCountText());
        }
        this.s.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        boolean z;
        if (this.x != null && this.P != null && (this.x instanceof com.xunmeng.pinduoduo.timeline.new_moments.profile.b.a)) {
            com.xunmeng.pinduoduo.timeline.new_moments.profile.b.a aVar = (com.xunmeng.pinduoduo.timeline.new_moments.profile.b.a) this.x;
            boolean isSelfTimelineClose = this.P.isSelfTimelineClose();
            if (this.P.getRecFriendModuleStyle() == 2) {
                z = true;
            } else {
                z = false;
            }
            aVar.ae(isSelfTimelineClose, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        if (this.x != null && this.P != null && (this.x instanceof com.xunmeng.pinduoduo.timeline.new_moments.profile.b.a)) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.profile.b.a) this.x).ae(this.P.isSelfTimelineClose(), false);
        }
    }

    public b(View view) {
        super(view);
        Q(view);
    }
}
