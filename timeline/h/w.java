package com.xunmeng.pinduoduo.timeline.h;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.event.SocialFriendOperatorRecord;
import com.xunmeng.pinduoduo.timeline.entity.ExtUserInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.service.cz;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class w implements View.OnClickListener {
    private static final List<Integer> G = JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("timeline.report_chat_group_tag_list", "[7, 8, 9, 10, 11]"), Integer.class);
    private boolean A;
    private final String B;
    private final int C;
    private LinearLayout D;
    private TextView E;
    private final boolean F;

    /* renamed from: a  reason: collision with root package name */
    public final BaseSocialFragment<?, ?, ?, ?> f23380a;
    private final Activity n;
    private String o;
    private final String p;
    private ExtUserInfo q;
    private MomentsUserProfileInfo r;
    private IconSVGView s;
    private IconView t;
    private com.xunmeng.pinduoduo.amui.popupwindow.a u;
    private TextView v;
    private View w;
    private View x;
    private boolean y;
    private boolean z;

    private void I(MomentsUserProfileInfo momentsUserProfileInfo) {
        if (com.xunmeng.pinduoduo.timeline.b.bc.a(this.o, momentsUserProfileInfo) && momentsUserProfileInfo.isSelfTimelineOpened()) {
            this.t.setVisibility(0);
        } else {
            this.t.setVisibility(8);
        }
    }

    private void J(Context context) {
        int i;
        boolean a2 = com.xunmeng.pinduoduo.timeline.b.bc.a(this.o, this.r);
        ExtUserInfo extUserInfo = this.q;
        if (extUserInfo != null && extUserInfo.isFriend()) {
            i = 1;
        } else {
            i = 0;
        }
        if (a2) {
            com.xunmeng.pinduoduo.timeline.b.ar.n(this.f23380a, EventTrackSafetyUtils.with(context).pageElSn(1082605).append("relationship", 2).click().track());
            com.xunmeng.pinduoduo.amui.popupwindow.a aVar = this.u;
            if (aVar != null) {
                this.A = false;
                this.y = false;
                aVar.u();
                return;
            }
            return;
        }
        EventTrackSafetyUtils.with(context).pageElSn(1365044).append("relationship", i).click().track();
        K();
    }

    private void K() {
        Object valueOf;
        if (this.n != null) {
            Object[] objArr = new Object[1];
            MomentsUserProfileInfo momentsUserProfileInfo = this.r;
            if (momentsUserProfileInfo == null) {
                valueOf = "null";
            } else {
                valueOf = Boolean.valueOf(momentsUserProfileInfo.isBlock());
            }
            objArr[0] = valueOf;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075d9\u0005\u0007%s", "0", objArr);
            com.xunmeng.pinduoduo.timeline.b.ai.c(this.n, this.r, new cz() { // from class: com.xunmeng.pinduoduo.timeline.h.w.1
                @Override // com.xunmeng.pinduoduo.timeline.service.cz
                public void b(boolean z) {
                    w.this.e(z);
                }

                @Override // com.xunmeng.pinduoduo.timeline.service.cz
                public void c(List<MomentsUserProfileInfo.FriendSource> list) {
                    w.this.f(list);
                }
            });
        }
    }

    public void b(MomentsUserProfileInfo momentsUserProfileInfo) {
        if (momentsUserProfileInfo == null) {
            return;
        }
        this.r = momentsUserProfileInfo;
        this.o = momentsUserProfileInfo.getOtherScid();
        I(momentsUserProfileInfo);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.x, 0);
        ExtUserInfo userInfo = momentsUserProfileInfo.getUserInfo();
        this.q = userInfo;
        this.z = userInfo.isFriend();
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.v, this.q.getDisplayName());
        if (this.E != null) {
            if (!this.z && G.contains(Integer.valueOf(this.C))) {
                this.E.setVisibility(0);
                this.E.setOnClickListener(this);
            } else {
                this.E.setVisibility(8);
            }
        }
        g(this.s, momentsUserProfileInfo.isCloseAccount());
    }

    public void c(boolean z) {
        if (z) {
            l();
        } else {
            k();
        }
    }

    public void d(boolean z, boolean z2) {
        int i;
        View view = this.w;
        if (view != null && this.v != null) {
            int i2 = 0;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
            TextView textView = this.v;
            if (!z2) {
                i2 = 8;
            }
            textView.setVisibility(i2);
        }
    }

    public void e(boolean z) {
        if (this.n == null) {
            return;
        }
        final IMService iMService = (IMService) Router.build("route_app_im_service").getModuleService(IMService.class);
        if (z) {
            SocialFriendOperatorRecord.a().b(this.o, "unblock", "profile");
            iMService.unblockFriend(this.n, this.o, "HOME_PAGE", null);
            return;
        }
        com.xunmeng.pinduoduo.timeline.b.ai.b(this.n, new View.OnClickListener(this, iMService) { // from class: com.xunmeng.pinduoduo.timeline.h.ab

            /* renamed from: a  reason: collision with root package name */
            private final w f23338a;
            private final IMService b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f23338a.m(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23338a = this;
                this.b = iMService;
            }
        });
    }

    public void f(List<MomentsUserProfileInfo.FriendSource> list) {
        if (list != null && !list.isEmpty()) {
            if (com.xunmeng.pinduoduo.util.a.d(this.n)) {
                return;
            }
            com.xunmeng.pinduoduo.timeline.a.e eVar = new com.xunmeng.pinduoduo.timeline.a.e(this.n, list);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.timeline.a.b_5");
            eVar.show();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075dI", "0");
    }

    public void g(IconSVGView iconSVGView, boolean z) {
        if (!this.F && !z) {
            if (com.xunmeng.pinduoduo.timeline.b.bc.a(this.o, this.r)) {
                iconSVGView.setFontSize(ScreenUtil.dip2px(20.0f));
                iconSVGView.setText("e8b7");
                iconSVGView.setVisibility(0);
                this.D.setVisibility(8);
                TextView textView = this.E;
                if (textView != null) {
                    textView.setVisibility(8);
                    return;
                }
                return;
            } else if (this.z) {
                iconSVGView.setVisibility(8);
                this.D.setVisibility(0);
                return;
            } else {
                iconSVGView.setFontSize(ScreenUtil.dip2px(17.0f));
                iconSVGView.setText("e95e");
                iconSVGView.setVisibility(0);
                this.D.setVisibility(8);
                return;
            }
        }
        PLog.logI("MomentUserTitleHolder", "setUpIconRight from dialog do not show icon right, isCloseAccount: " + z, "0");
        iconSVGView.setVisibility(8);
        this.D.setVisibility(8);
        TextView textView2 = this.E;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public void h(String str, String str2) {
        if (TextUtils.equals(str, this.o) && this.v != null && this.f23380a.i() && !TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.v, str2);
        }
    }

    public void i() {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.h.ac
            private final w b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.j();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("MomentUserTitleHolder");
    }

    public void j() {
        if (this.s != null) {
            this.y = true;
            this.A = true;
            if (this.u == null) {
                com.xunmeng.pinduoduo.amui.popupwindow.b bVar = new com.xunmeng.pinduoduo.amui.popupwindow.b(this.s);
                com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.amui.popupwindow.SimpleTextPopupWindow");
                this.u = bVar.D(ImString.get(R.string.app_timeline_profile_edit_text)).I(10).E(-1).F(13).G(17).H(0).d("profileUpdatePersonalInfo").e(-872415232).n(0).h(4).f(855638016).i(129).g(5).j(4).l(0).m(2).o(144).p(-5).q(5).r(false).s(false);
            }
            this.u.t();
        }
    }

    public void k() {
        BaseSocialFragment<?, ?, ?, ?> baseSocialFragment;
        com.xunmeng.pinduoduo.amui.popupwindow.a aVar;
        if (this.y && !this.A && (baseSocialFragment = this.f23380a) != null && baseSocialFragment.isAdded() && !com.xunmeng.pinduoduo.util.a.d(this.f23380a.getActivity()) && (aVar = this.u) != null) {
            aVar.t();
            this.A = true;
        }
    }

    public void l() {
        com.xunmeng.pinduoduo.amui.popupwindow.a aVar;
        if (this.y && this.A && (aVar = this.u) != null) {
            aVar.u();
            this.A = false;
        }
    }

    public w(View view, BaseSocialFragment<?, ?, ?, ?> baseSocialFragment, String str, String str2, int i, boolean z) {
        this.B = str2;
        this.C = i;
        this.f23380a = baseSocialFragment;
        this.p = str;
        this.n = baseSocialFragment.getActivity();
        this.F = z;
        H(view);
    }

    private void H(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        this.v = textView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, this.p);
        this.v.setVisibility(8);
        this.w = view.findViewById(R.id.pdd_res_0x7f090c47);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f59);
        this.D = linearLayout;
        linearLayout.setOnClickListener(this);
        IconSVGView iconSVGView = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090b4a);
        this.s = iconSVGView;
        iconSVGView.setOnClickListener(this);
        IconView iconView = (IconView) view.findViewById(R.id.pdd_res_0x7f090bcf);
        this.t = iconView;
        iconView.setOnClickListener(this);
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f091797);
        this.E = textView2;
        if (textView2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.getString((int) R.string.app_timeline_stranger_report));
        }
        this.x = view.findViewById(R.id.pdd_res_0x7f091656);
        view.findViewById(R.id.pdd_res_0x7f0909d9).setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(IMService iMService, View view) {
        SocialFriendOperatorRecord.a().b(this.o, "block", "profile");
        iMService.blockFriend(this.n, this.o, "HOME_PAGE", new IMService.a() { // from class: com.xunmeng.pinduoduo.timeline.h.w.2
            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService.a
            public void a() {
                if (w.this.f23380a != null && w.this.f23380a.i()) {
                    w.this.f23380a.showLoading(com.pushsdk.a.d, LoadingType.MESSAGE.name);
                }
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService.a
            public void b(String str) {
                if (w.this.f23380a != null && w.this.f23380a.i()) {
                    w.this.f23380a.hideLoading();
                }
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService.a
            public void c() {
                if (w.this.f23380a != null && w.this.f23380a.i()) {
                    w.this.f23380a.hideLoading();
                }
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        BaseSocialFragment<?, ?, ?, ?> baseSocialFragment;
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091797) {
            StringBuilder sb = new StringBuilder("/timeline_group_chat_report.html?type=3");
            if (!TextUtils.isEmpty(this.B)) {
                sb.append("&group_id=");
                sb.append(this.B);
            }
            if (this.r != null) {
                sb.append("&be_reported_scid=");
                sb.append(this.r.getOtherScid());
            }
            PLog.logI("MomentUserTitleHolder", "onClick report text url is " + ((Object) sb), "0");
            RouterService.getInstance().builder(view.getContext(), sb.toString()).r();
        }
        if (id == R.id.pdd_res_0x7f0909d9 && (baseSocialFragment = this.f23380a) != null) {
            baseSocialFragment.S();
        }
        if (id == R.id.pdd_res_0x7f090b4a) {
            J(view.getContext());
        }
        if (id == R.id.pdd_res_0x7f090f59) {
            Map<String, String> track = EventTrackSafetyUtils.with(view.getContext()).pageElSn(4712169).click().track();
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.r).h(x.f23382a).h(y.f23383a).j(com.pushsdk.a.d);
            JsonObject jsonObject = new JsonObject();
            JsonObject jsonObject2 = (JsonObject) JSONFormatUtils.fromJson(JSONFormatUtils.toJson(this.q), JsonObject.class);
            if (jsonObject2 != null) {
                jsonObject2.addProperty("scid", this.o);
            }
            jsonObject.add("user_info", jsonObject2);
            jsonObject.addProperty("self_scid", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.r).h(z.f23384a).j(com.pushsdk.a.d));
            com.google.gson.g gVar = (com.google.gson.g) JSONFormatUtils.fromJson(JSONFormatUtils.toJson(this.r.getFriendSourceDetail()), com.google.gson.g.class);
            if (gVar != null) {
                jsonObject.add("friend_source_detail", gVar);
            }
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.addProperty("self_introduction", str);
            jsonObject.add("self_introduction_info", jsonObject3);
            jsonObject.addProperty("block", (Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.r).h(aa.f23337a).j(false));
            jsonObject.addProperty("simplify_user_info", (Boolean) true);
            jsonObject.addProperty("enable_blocking", (Boolean) true);
            RouterService.getInstance().builder(view.getContext(), (Configuration.getInstance().getConfiguration("timeline.new_profile_setting_url", "friend_home_setting.html?lego_type=v8&lego_ssr_api=/api/moments_lego/get_config/friend_home_setting&lego_minversion=5.81.0&minversion=5.81.0&title=备注与权限") + "&_lego_data_model=") + com.xunmeng.pinduoduo.aop_defensor.r.e(JSONFormatUtils.toJson(jsonObject))).t(track).r();
        }
        if (id == R.id.pdd_res_0x7f090bcf) {
            com.xunmeng.pinduoduo.timeline.b.ar.q(view.getContext(), 3, NewEventTrackerUtils.with(view.getContext()).pageElSn(1082644).click().track());
        }
    }
}
