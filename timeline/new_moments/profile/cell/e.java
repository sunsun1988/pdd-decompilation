package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.timeline.entity.ExtUserInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.guidance.PXQPageTipMediatorV2;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.StarFriendTipManager;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.HashSet;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.profile.a.e> implements com.xunmeng.pinduoduo.social.common.view.q, com.xunmeng.pinduoduo.timeline.guidance.a.c, com.xunmeng.pinduoduo.timeline.guidance.a.d {
    public static com.android.efix.a f;
    private MomentsUserProfileInfo P;
    private View Q;
    private TextView R;
    private LinearLayout S;
    private IconSVGView T;
    private LinearLayout U;
    private IconSVGView V;
    private TextView W;
    private ExtUserInfo X;
    private String Y;

    private void Z(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f, false, 17315).f1422a) {
            return;
        }
        this.Q = view.findViewById(R.id.pdd_res_0x7f0913d1);
        this.U = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e4f);
        this.V = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090a81);
        this.W = (TextView) view.findViewById(R.id.pdd_res_0x7f09186f);
        LinearLayout linearLayout = this.U;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(this);
        }
        this.S = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090df7);
        this.R = (TextView) view.findViewById(R.id.pdd_res_0x7f091796);
        this.T = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090a09);
        LinearLayout linearLayout2 = this.S;
        if (linearLayout2 != null) {
            linearLayout2.setOnClickListener(this);
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090422);
        if (findViewById != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
        }
    }

    private void aa() {
        LinearLayout linearLayout;
        String str;
        if (com.android.efix.d.c(new Object[0], this, f, false, 17318).f1422a || (linearLayout = this.U) == null) {
            return;
        }
        linearLayout.setTag(this.P);
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.P).h(f.f24339a).h(g.f24340a).j(false));
        boolean g2 = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.P).h(i.f24342a).h(j.f24343a).j(false));
        PLog.logI("ProfileChatCell", "setFavorFriend isStarFriend is " + g + ", showStarFriend is " + g2, "0");
        if (!g2) {
            this.U.setVisibility(8);
            return;
        }
        this.U.setVisibility(0);
        if (g) {
            str = ImString.get(R.string.app_timeline_profile_star_friend);
            this.V.setVisibility(8);
        } else {
            str = ImString.get(R.string.app_timeline_moment_star_friend_add_label);
            this.V.setVisibility(0);
        }
        this.W.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.W, str);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        String str;
        if (com.android.efix.d.c(new Object[]{view}, this, f, false, 17320).f1422a) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090df7) {
            Context context = this.itemView.getContext();
            String str2 = this.Y;
            ExtUserInfo extUserInfo = this.X;
            String str3 = com.pushsdk.a.d;
            if (extUserInfo != null) {
                str = extUserInfo.getAvatarNew();
            } else {
                str = com.pushsdk.a.d;
            }
            ExtUserInfo extUserInfo2 = this.X;
            if (extUserInfo2 != null) {
                str3 = extUserInfo2.getDisplayName();
            }
            com.xunmeng.pinduoduo.timeline.b.ar.j(context, str2, str, str3, false);
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(2299841).click().track();
        } else if (id == R.id.pdd_res_0x7f090e4f && this.X != null) {
            FriendInfo friendInfo = new FriendInfo();
            friendInfo.setScid(this.Y);
            friendInfo.setDisplayName(this.X.getDisplayName());
            friendInfo.setGender(this.X.getGender());
            friendInfo.setAvatar(this.X.getAvatar());
            if (this.x != null && (this.x instanceof com.xunmeng.pinduoduo.timeline.new_moments.profile.b.a)) {
                ((com.xunmeng.pinduoduo.timeline.new_moments.profile.b.a) this.x).ag(friendInfo);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: g */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.profile.a.e eVar) {
        String str;
        if (com.android.efix.d.c(new Object[]{eVar}, this, f, false, 17317).f1422a) {
            return;
        }
        MomentsUserProfileInfo momentsUserProfileInfo = eVar.b;
        this.P = momentsUserProfileInfo;
        if (momentsUserProfileInfo == null) {
            return;
        }
        this.Y = momentsUserProfileInfo.getOtherScid();
        ExtUserInfo userInfo = this.P.getUserInfo();
        this.X = userInfo;
        TextView textView = this.R;
        Object[] objArr = new Object[1];
        if (userInfo.getGender() == 1) {
            str = ImString.get(R.string.app_timeline_male);
        } else {
            str = ImString.get(R.string.app_timeline_female);
        }
        objArr[0] = str;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString(R.string.app_timeline_user_chat_title, objArr));
        aa();
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 17333);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return com.xunmeng.pinduoduo.social.common.view.r.b(this);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Set<String> o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 17322);
        if (c.f1422a) {
            return (Set) c.b;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(StarFriendTipManager.class.getCanonicalName());
        return hashSet;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f, false, 17332).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public View p(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f, false, 17323);
        if (c.f1422a) {
            return (View) c.b;
        }
        if (TextUtils.equals(str, StarFriendTipManager.class.getCanonicalName())) {
            return this.U;
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.a(this, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public boolean q(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f, false, 17325);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.equals(str, StarFriendTipManager.class.getCanonicalName())) {
            MomentsUserProfileInfo momentsUserProfileInfo = this.P;
            if (momentsUserProfileInfo == null) {
                return false;
            }
            MomentsUserProfileInfo.StarFriendInfo starFriendVo = momentsUserProfileInfo.getStarFriendVo();
            if (starFriendVo != null && !starFriendVo.isStarFriend() && !starFriendVo.isHistorySubscribeFriend()) {
                if (com.xunmeng.pinduoduo.timeline.b.bj.k(this.P.getOtherScid(), 1)) {
                    return true;
                }
                PLog.logD(com.pushsdk.a.d, "\u0005\u00075kK", "0");
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.x).h(n.f24346a).h(o.f24347a).f(p.b);
                return false;
            }
            PLog.logD(com.pushsdk.a.d, "\u0005\u00075kc", "0");
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.x).h(k.f24344a).h(l.f24345a).f(m.b);
            return false;
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.b(this, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object r(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f, false, 17327);
        if (c.f1422a) {
            return c.b;
        }
        if (TextUtils.equals(str, StarFriendTipManager.class.getCanonicalName())) {
            return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.P).h(h.f24341a).j(null);
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.c(this, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public String s(String str) {
        MomentsUserProfileInfo momentsUserProfileInfo;
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f, false, 17328);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (TextUtils.equals(str, StarFriendTipManager.class.getCanonicalName()) && (momentsUserProfileInfo = this.P) != null) {
            Object[] objArr = new Object[1];
            if (momentsUserProfileInfo.getUserInfo().getGender() == 1) {
                i = R.string.app_timeline_male;
            } else {
                i = R.string.app_timeline_female;
            }
            objArr[0] = ImString.get(i);
            return ImString.getString(R.string.app_timeline_star_friends_add_friends_add_tip_text_profile, objArr);
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.d(this, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object t(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f, false, 17330);
        if (c.f1422a) {
            return c.b;
        }
        if (TextUtils.equals(str, StarFriendTipManager.class.getCanonicalName())) {
            return this.P;
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.e(this, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ StarFriendTipManager l(PXQPageTipMediatorV2 pXQPageTipMediatorV2) {
        return (StarFriendTipManager) pXQPageTipMediatorV2.getTipManager(StarFriendTipManager.class.getCanonicalName());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ StarFriendTipManager n(PXQPageTipMediatorV2 pXQPageTipMediatorV2) {
        return (StarFriendTipManager) pXQPageTipMediatorV2.getTipManager(StarFriendTipManager.class.getCanonicalName());
    }

    @Override // com.xunmeng.pinduoduo.timeline.h.be, com.xunmeng.pinduoduo.timeline.guidance.a.c
    public ViewGroup J_() {
        if (this.itemView instanceof ViewGroup) {
            return (ViewGroup) this.itemView;
        }
        return null;
    }

    public e(View view) {
        super(view);
        Z(view);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.c
    public View b() {
        return this.U;
    }
}
