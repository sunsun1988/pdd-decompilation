package com.xunmeng.pinduoduo.personal_center.e;

import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.aimi.android.common.auth.b;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.http.downgrade.NetworkDowngradeManager;
import com.android.efix.e;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_badge.a;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.entity.UserProfileEntity;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.personal_center.PersonalFragment;
import com.xunmeng.pinduoduo.personal_center.PersonalMsgDispatchHandler;
import com.xunmeng.pinduoduo.personal_center.a.d;
import com.xunmeng.pinduoduo.personal_center.c;
import com.xunmeng.pinduoduo.personal_center.couponBar.PersonalCouponTipPresenter;
import com.xunmeng.pinduoduo.personal_center.entity.IconConfig;
import com.xunmeng.pinduoduo.personal_center.entity.PersonalInfo;
import com.xunmeng.pinduoduo.personal_center.entity.WalletInfo;
import com.xunmeng.pinduoduo.personal_center.entity.g;
import com.xunmeng.pinduoduo.personal_center.entity.j;
import com.xunmeng.pinduoduo.personal_center.util.PersonalConstant;
import com.xunmeng.pinduoduo.personal_center.util.f;
import com.xunmeng.pinduoduo.personal_center.util.h;
import com.xunmeng.pinduoduo.personal_center.util.l;
import com.xunmeng.pinduoduo.personal_center.util.m;
import com.xunmeng.pinduoduo.personal_center.util.q;
import com.xunmeng.pinduoduo.personal_center.util.s;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f19165a;
    protected static final List<String> d = new ArrayList(Arrays.asList(PayChannel.IconContentVO.TYPE_ICON, "banner", "order", "red_dot", "monthly_card", "wallet", "intro"));
    private c D;
    private ProductListView E;
    private a.C0390a F;
    private f G;
    private boolean H;
    private final com.xunmeng.pinduoduo.personal_center.b.a I;
    private PersonalCouponTipPresenter J;
    private boolean K;
    private final MessageReceiver M;
    private List<Object> N;
    private List<Object> O;
    private boolean P;
    private d Q;
    public PersonalFragment b;
    public q c;
    public q f;
    public Runnable g;
    public boolean h;
    public String i;
    public s.a j;
    public Runnable k;
    public boolean e = b.S();
    private boolean L = true;

    private void R(com.xunmeng.pinduoduo.personal_center.util.b bVar) {
        String configuration;
        g b;
        if (!com.android.efix.d.c(new Object[]{bVar}, this, f19165a, false, 22631).f1422a && this.G != null) {
            h.d();
            com.xunmeng.pinduoduo.personal_center.entity.f a2 = bVar.a();
            boolean c = this.G.c(bVar);
            Logger.logI("PersonalPresenter", "initAdapterCache, isElder:" + this.e, "0");
            if (!this.e && c) {
                if (a2 != null) {
                    this.D.p(a2);
                }
                if (p.g(com.xunmeng.pinduoduo.personal_center.util.a.l()) && !this.D.r() && b.K() && !b.S() && (b = bVar.b()) != null) {
                    this.D.q(b);
                }
            }
            WalletInfo walletInfo = null;
            l.b();
            if (bVar.c()) {
                String configuration2 = Configuration.getInstance().getConfiguration("personal.app_personal_wallet_default_title_text", ImString.get(R.string.app_personal_wallet_default_title_text));
                String configuration3 = Configuration.getInstance().getConfiguration("personal.app_personal_wallet_default_entrance_text", ImString.get(R.string.app_personal_wallet_default_entrance_text));
                String configuration4 = Configuration.getInstance().getConfiguration("personal.app_personal_wallet_default_text_color", ImString.get(R.string.app_personal_wallet_default_text_color));
                if (NewAppConfig.e()) {
                    configuration = Configuration.getInstance().getConfiguration("personal.app_personal_wallet_default_lite_link_url", "sub_wallet.html");
                } else {
                    configuration = Configuration.getInstance().getConfiguration("personal.app_personal_wallet_default_main_link_url", "sub_ddpay_real_name_cert.html");
                }
                walletInfo = new WalletInfo(configuration2, configuration3, configuration4, configuration);
            }
            this.D.s(walletInfo);
        }
    }

    private void S(final boolean z) {
        String urlUserInfoSimple;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f19165a, false, 22638).f1422a) {
            return;
        }
        this.h = false;
        if (z) {
            urlUserInfoSimple = PersonalConstant.getUrlUserProfileMe();
        } else {
            urlUserInfoSimple = PersonalConstant.getUrlUserInfoSimple();
        }
        if (!this.K) {
            this.i = b.f();
        }
        HttpCall.get().method("GET").tag(V()).url(urlUserInfoSimple).header(PersonalConstant.getRequestHeader()).callback(new s<UserProfileEntity>(this.j) { // from class: com.xunmeng.pinduoduo.personal_center.e.a.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f19167a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public UserProfileEntity parseResponseString(String str) throws Throwable {
                e c = com.android.efix.d.c(new Object[]{str}, this, f19167a, false, 22618);
                if (c.f1422a) {
                    return (UserProfileEntity) c.b;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074lZ\u0005\u0007%s", "0", str);
                return (UserProfileEntity) super.parseResponseString(str);
            }

            @Override // com.xunmeng.pinduoduo.personal_center.util.s
            /* renamed from: e */
            public void f(int i, final UserProfileEntity userProfileEntity) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), userProfileEntity}, this, f19167a, false, 22619).f1422a || !a.this.b.isAdded()) {
                    return;
                }
                a.this.g = new Runnable() { // from class: com.xunmeng.pinduoduo.personal_center.e.a.2.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f19168a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.android.efix.d.c(new Object[0], this, f19168a, false, 22609).f1422a) {
                            return;
                        }
                        a.this.r(userProfileEntity, a.this.i, z);
                    }
                };
                if (a.this.f != null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074mr", "0");
                    a.this.f.c(true);
                    return;
                }
                a.this.q();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f19167a, false, 22611).f1422a) {
                    return;
                }
                a.this.b.hideLoading();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f19167a, false, 22614).f1422a) {
                    return;
                }
                a.this.b.hideLoading();
            }
        }).build().execute();
    }

    private void T(UserProfileEntity userProfileEntity) {
        int i;
        String str;
        if (!com.android.efix.d.c(new Object[]{userProfileEntity}, this, f19165a, false, 22640).f1422a && userProfileEntity != null && b.K() && !TextUtils.isEmpty(userProfileEntity.uid) && !TextUtils.isEmpty(userProfileEntity.uin)) {
            String g = b.g();
            String N = b.N();
            boolean equals = TextUtils.equals(userProfileEntity.uid, g);
            boolean equals2 = TextUtils.equals(userProfileEntity.uin, N);
            if (!equals || !equals2) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "old_uid_uin", g + "_uin_" + N);
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "entity_uid_uin", userProfileEntity.uid + "_uin_" + userProfileEntity.uin);
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "version_changed", com.xunmeng.pinduoduo.f.a.c.b(com.aimi.android.common.build.a.n));
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "app_version", com.aimi.android.common.build.a.h);
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "market_model", com.xunmeng.pinduoduo.basekit.commonutil.c.b());
                if (!equals && !equals2) {
                    i = 46900;
                    str = "uid and uin neither match";
                } else if (!equals) {
                    i = 46901;
                    str = "uid not match";
                } else if (TextUtils.isEmpty(N)) {
                    i = 46903;
                    str = "uin is empty";
                } else {
                    i = 46902;
                    str = "uin not match";
                }
                m.a(i, str, hashMap);
                b.k(userProfileEntity.uid, userProfileEntity.uin);
            }
        }
    }

    private void U(UserProfileEntity userProfileEntity) {
        String avatar;
        if (com.android.efix.d.c(new Object[]{userProfileEntity}, this, f19165a, false, 22641).f1422a || userProfileEntity == null) {
            return;
        }
        String nickname = userProfileEntity.getNickname();
        if (!TextUtils.isEmpty(nickname)) {
            Logger.logI("PersonalPresenter", "username = " + nickname, "0");
            if (b.K()) {
                if (TextUtils.isEmpty(userProfileEntity.getAvatar())) {
                    avatar = com.xunmeng.pinduoduo.util.l.a();
                } else {
                    avatar = userProfileEntity.getAvatar();
                }
                if (!TextUtils.isEmpty(avatar)) {
                    b.q(avatar);
                }
                if (!TextUtils.isEmpty(nickname)) {
                    b.w(nickname);
                }
                if (!TextUtils.isEmpty(userProfileEntity.getGender())) {
                    b.z(userProfileEntity.getGender());
                }
                b.s(userProfileEntity.getUia());
                b.u(userProfileEntity.getSuh());
            }
            this.D.I();
        }
    }

    private Object V() {
        e c = com.android.efix.d.c(new Object[0], this, f19165a, false, 22644);
        if (c.f1422a) {
            return c.b;
        }
        String str = StringUtil.get32UUID();
        this.N.add(str);
        return str;
    }

    private boolean W(com.xunmeng.pinduoduo.personal_center.entity.f fVar) {
        String str;
        e c = com.android.efix.d.c(new Object[]{fVar}, this, f19165a, false, 22650);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<IconConfig> j = fVar.j();
        List<IconConfig> k = fVar.k();
        List<IconConfig> l = fVar.l();
        if (j != null && com.xunmeng.pinduoduo.aop_defensor.l.u(j) > 0) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(j) != 5) {
                m.a(47708, "order size error " + com.xunmeng.pinduoduo.aop_defensor.l.u(j), null);
            }
            str = com.pushsdk.a.d;
        } else {
            str = "personal order info is null";
            m.a(47702, "personal order info is null", null);
        }
        if (k != null && com.xunmeng.pinduoduo.aop_defensor.l.u(k) > 0) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) != 5) {
                m.a(47710, "user info size error " + com.xunmeng.pinduoduo.aop_defensor.l.u(k), null);
            }
        } else {
            str = "personal user info is null";
            m.a(47701, "personal user info is null", null);
        }
        if (l != null && com.xunmeng.pinduoduo.aop_defensor.l.u(l) > 0) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(l) != 3) {
                m.a(47706, "fixed icon size error " + com.xunmeng.pinduoduo.aop_defensor.l.u(l), null);
            }
        } else {
            str = "personal fixed info is null";
            m.a(47703, "personal fixed info is null", null);
        }
        return StringUtil.isEmpty(str);
    }

    private List<String> X(List<String> list) {
        boolean z;
        List<String> list2;
        boolean z2 = true;
        e c = com.android.efix.d.c(new Object[]{list}, this, f19165a, false, 22652);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (!this.e && !this.H && !NewAppConfig.e() && b.K() && Y()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            list2 = new ArrayList<>(d);
        } else {
            list2 = d;
        }
        if (z) {
            list2.add("comment_tip");
        }
        if (((this.e || NewAppConfig.e() || !b.K()) ? false : false) && !list2.contains("fav_promotion")) {
            list2.add("fav_promotion");
        }
        if (list == null) {
            return list2;
        }
        return list;
    }

    private boolean Y() {
        e c = com.android.efix.d.c(new Object[0], this, f19165a, false, 22653);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!this.P) {
            return !DateUtil.isToday(l.r() - (this.P ? 10800000 : 0));
        }
        long r = l.r();
        long zeroClockTime = DateUtil.getZeroClockTime(r) + 10800000;
        if (r > zeroClockTime) {
            zeroClockTime += 86400000;
        }
        return zeroClockTime < TimeStamp.getRealLocalTimeV2();
    }

    private StringBuilder Z(List<String> list) {
        String newPersonal;
        e c = com.android.efix.d.c(new Object[]{list}, this, f19165a, false, 22654);
        if (c.f1422a) {
            return (StringBuilder) c.b;
        }
        if (this.e) {
            newPersonal = PersonalConstant.getElderPersonalUrl();
        } else {
            newPersonal = PersonalConstant.getNewPersonal();
        }
        String str = newPersonal + "&modules=" + TextUtils.join(",", list);
        Logger.logI("PersonalPresenter", "requestNewPersonalService " + str, "0");
        if (TextUtils.isEmpty(this.b.getListId())) {
            this.b.generateListId();
        }
        StringBuilder sb = new StringBuilder(str);
        if (!NewAppConfig.e()) {
            sb.append("&page_id=");
            sb.append("personal.html");
            sb.append("&");
            sb.append(com.xunmeng.pinduoduo.app_dynamic_view.e.e.e());
            sb.append("=");
            sb.append(com.xunmeng.pinduoduo.app_dynamic_view.e.e.d());
            sb.append("&list_id=");
            sb.append(this.b.getListId());
        }
        if (AbTest.instance().isFlowControl("ab_personal_add_internal_no_6590", false)) {
            sb.append("&internal_no=");
            sb.append(com.aimi.android.common.build.a.S);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074mp\u0005\u0007%s", "0", Long.valueOf(com.aimi.android.common.build.a.S));
        }
        return sb;
    }

    private void aa() {
        PersonalFragment personalFragment;
        c cVar;
        if (!com.android.efix.d.c(new Object[0], this, f19165a, false, 22659).f1422a && AbTest.isTrue("ab_personal_click_back_stick_top_6900", false) && this.Q == null && (personalFragment = this.b) != null && (cVar = this.D) != null) {
            d dVar = new d(personalFragment, cVar);
            this.Q = dVar;
            dVar.a();
        }
    }

    private void ab(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f19165a, false, 22666).f1422a) {
            return;
        }
        a.C0390a c0390a = this.F;
        if (c0390a != null) {
            c0390a.c(i);
        } else {
            a.C0390a g = com.xunmeng.pinduoduo.app_badge.a.g("badge_comment");
            this.F = g;
            if (g != null) {
                g.c(i);
            }
        }
        Logger.logI("PersonalPresenter", "setBadgeCommentNumber:" + i, "0");
    }

    public void A() {
        if (com.android.efix.d.c(new Object[0], this, f19165a, false, 22660).f1422a) {
            return;
        }
        d dVar = this.Q;
        if (dVar != null) {
            dVar.b();
        }
        if (this.K) {
            MessageCenter.getInstance().unregister(this.M);
        }
    }

    public void B(boolean z, VisibleType visibleType) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), visibleType}, this, f19165a, false, 22661).f1422a && this.J != null && z && visibleType == VisibleType.onHiddenChange) {
            this.J.checkCouponTipStatusFromRemote();
        }
    }

    public void C() {
        if (com.android.efix.d.c(new Object[0], this, f19165a, false, 22662).f1422a) {
            return;
        }
        f fVar = this.G;
        if (fVar != null) {
            fVar.a();
        }
        this.H = false;
    }

    public void n(c cVar, com.xunmeng.pinduoduo.personal_center.util.b bVar) {
        if (com.android.efix.d.c(new Object[]{cVar, bVar}, this, f19165a, false, 22633).f1422a) {
            return;
        }
        this.D = cVar;
        R(bVar);
    }

    public void p() {
        if (com.android.efix.d.c(new Object[0], this, f19165a, false, 22634).f1422a) {
            return;
        }
        S(this.L);
        this.L = false;
    }

    public void q() {
        Runnable runnable;
        if (!com.android.efix.d.c(new Object[0], this, f19165a, false, 22635).f1422a && (runnable = this.g) != null) {
            runnable.run();
        }
    }

    public void r(UserProfileEntity userProfileEntity, String str, boolean z) {
        boolean equals;
        if (com.android.efix.d.c(new Object[]{userProfileEntity, str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f19165a, false, 22639).f1422a) {
            return;
        }
        U(userProfileEntity);
        this.b.hideLoading();
        if (this.K) {
            equals = !this.h;
        } else {
            equals = TextUtils.equals(str, b.f());
        }
        if (equals) {
            T(userProfileEntity);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074m1", "0");
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "isLogin", b.K() + com.pushsdk.a.d);
            if (userProfileEntity != null && b.K() && !TextUtils.isEmpty(userProfileEntity.uid) && !TextUtils.isEmpty(userProfileEntity.uin)) {
                String g = b.g();
                String N = b.N();
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "isUidMatch", TextUtils.equals(userProfileEntity.uid, g) + com.pushsdk.a.d);
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "isUinMatch", TextUtils.equals(userProfileEntity.uin, N) + com.pushsdk.a.d);
            }
            m.a(47800, "token changed", hashMap);
        }
        if (z && userProfileEntity != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074m2", "0");
            b.D(userProfileEntity.getBirthday());
            b.E(userProfileEntity.getPersonalized_signature());
            UserProfileEntity.Address address = userProfileEntity.getAddress();
            if (address != null) {
                b.H(address.getCountry(), address.getProvince(), address.getCity(), address.getDistrict(), userProfileEntity.isUse_open_address());
            }
        }
    }

    public void s() {
        if (com.android.efix.d.c(new Object[0], this, f19165a, false, 22646).f1422a) {
            return;
        }
        HttpCall.cancel(this.N);
        this.b.requestTags.removeAll(this.N);
        this.N.clear();
    }

    public void t() {
        if (com.android.efix.d.c(new Object[0], this, f19165a, false, 22647).f1422a) {
            return;
        }
        HttpCall.cancel(this.O);
        this.b.requestTags.removeAll(this.O);
        this.O.clear();
    }

    public void u() {
        if (com.android.efix.d.c(new Object[0], this, f19165a, false, 22649).f1422a) {
            return;
        }
        ab(0);
    }

    public void v(List<String> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f19165a, false, 22651).f1422a) {
            return;
        }
        final List<String> X = X(list);
        StringBuilder Z = Z(X);
        PersonalFragment personalFragment = this.b;
        if (personalFragment != null) {
            personalFragment.l();
        }
        HttpCall.get().method("GET").url(Z.toString()).tag(V()).callbackOnMain(false).header(PersonalConstant.getRequestHeader()).callback(new com.xunmeng.pinduoduo.router.preload.c<PersonalInfo>() { // from class: com.xunmeng.pinduoduo.personal_center.e.a.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f19170a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public PersonalInfo parseResponseStringWrapper(String str) throws Throwable {
                e c = com.android.efix.d.c(new Object[]{str}, this, f19170a, false, 22613);
                if (c.f1422a) {
                    return (PersonalInfo) c.b;
                }
                a.this.b.m();
                PersonalInfo personalInfo = (PersonalInfo) super.parseResponseStringWrapper(str);
                a.this.b.n();
                return personalInfo;
            }

            @Override // com.xunmeng.pinduoduo.router.preload.c
            public boolean e(long j) {
                e c = com.android.efix.d.c(new Object[]{new Long(j)}, this, f19170a, false, 22615);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return ((long) com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("personal.expire_time", "60000"))) > j;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: f */
            public void onResponseSuccess(int i, PersonalInfo personalInfo, com.xunmeng.pinduoduo.basekit.http.c.a aVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), personalInfo, aVar}, this, f19170a, false, 22616).f1422a) {
                    return;
                }
                if (a.this.b != null && aVar != null) {
                    a.this.b.H(aVar.d());
                }
                super.onResponseSuccess(i, (int) personalInfo, aVar);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: h */
            public void onResponseSuccess(int i, final PersonalInfo personalInfo) {
                FragmentActivity activity;
                if (!com.android.efix.d.c(new Object[]{new Integer(i), personalInfo}, this, f19170a, false, 22620).f1422a && (activity = a.this.b.getActivity()) != null && !activity.isFinishing() && personalInfo != null) {
                    a.this.k = new Runnable() { // from class: com.xunmeng.pinduoduo.personal_center.e.a.4.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f19171a;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (com.android.efix.d.c(new Object[0], this, f19171a, false, 22612).f1422a) {
                                return;
                            }
                            if (a.this.e) {
                                a.this.y(personalInfo);
                            } else {
                                a.this.z(X, personalInfo);
                            }
                        }
                    };
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074lT", "0");
                    a.this.c.e(true);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(final Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f19170a, false, 22622).f1422a) {
                    return;
                }
                a.this.k = new Runnable() { // from class: com.xunmeng.pinduoduo.personal_center.e.a.4.2

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f19172a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!com.android.efix.d.c(new Object[0], this, f19172a, false, 22610).f1422a && !a.this.e) {
                            a.this.w(exc);
                        }
                    }
                };
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074lU", "0");
                a.this.c.d(true);
                super.onFailure(exc);
            }
        }).build().execute();
    }

    public void w(Exception exc) {
        if (com.android.efix.d.c(new Object[]{exc}, this, f19165a, false, 22655).f1422a) {
            return;
        }
        boolean h = NetworkDowngradeManager.e().h();
        Logger.logI("PersonalPresenter", "requestNewPersonalService fail, is isDowngrading: " + h + " Exception:" + exc, "0");
        this.D.E();
    }

    public void x() {
        if (com.android.efix.d.c(new Object[0], this, f19165a, false, 22656).f1422a) {
            return;
        }
        this.k.run();
    }

    public void y(PersonalInfo personalInfo) {
        if (com.android.efix.d.c(new Object[]{personalInfo}, this, f19165a, false, 22657).f1422a) {
            return;
        }
        this.D.X(personalInfo);
    }

    public void z(List<String> list, PersonalInfo personalInfo) {
        com.xunmeng.pinduoduo.personal_center.couponBar.b e;
        ProductListView productListView;
        c cVar;
        PersonalFragment personalFragment;
        com.xunmeng.pinduoduo.personal_center.entity.e eVar;
        com.xunmeng.pinduoduo.personal_center.entity.d dVar;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{list, personalInfo}, this, f19165a, false, 22658).f1422a) {
            return;
        }
        if (this.I.a() && (personalInfo = this.I.b()) == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074mE", "0");
            return;
        }
        this.b.o();
        this.D.A();
        if (!p.g(com.xunmeng.pinduoduo.personal_center.util.a.l()) || b.S() || !b.K()) {
            personalInfo.iconDataV2 = null;
        }
        WalletInfo walletInfo = personalInfo.getWalletInfo();
        Logger.logI("PersonalPresenter", "response.updateModules:" + personalInfo.updateModules + ", walletInfo:" + walletInfo.getJsonSimpleLog(), "0");
        if (personalInfo.titleBarItem != null && com.xunmeng.pinduoduo.aop_defensor.l.u(personalInfo.titleBarItem) > 0) {
            this.b.d((com.xunmeng.pinduoduo.personal_center.entity.m) com.xunmeng.pinduoduo.aop_defensor.l.y(personalInfo.titleBarItem, 0));
        }
        if (list.contains(PayChannel.IconContentVO.TYPE_ICON)) {
            com.xunmeng.pinduoduo.personal_center.entity.f iconData = personalInfo.getIconData();
            if (W(iconData)) {
                this.D.y(iconData, personalInfo.iconDataV2);
            }
            f fVar = this.G;
            if (fVar != null) {
                fVar.b(iconData.o());
            }
        }
        if (list.contains("red_dot")) {
            try {
                JSONObject a2 = k.a(personalInfo.getRedDot().toString());
                Logger.logI("PersonalPresenter", "hub red dot: " + personalInfo.getRedDot(), "0");
                PersonalMsgDispatchHandler.a(a2);
                this.D.C(a2);
            } catch (JSONException e2) {
                Logger.logI("PersonalPresenter", "requestNewPersonalService parse redDot JSONException :redDot " + personalInfo.getRedDot().toString() + " Exception:" + e2, "0");
            }
        }
        if (this.b.hasBecomeVisible()) {
            this.D.B();
        }
        if (list.contains("banner")) {
            this.D.x(personalInfo.getBannerResult());
        }
        if (list.contains("order")) {
            this.D.G(personalInfo.getOrders());
        }
        if (list.contains("monthly_card")) {
            this.D.L(personalInfo.getMonthCardInfo());
        }
        if (list.contains("wallet")) {
            this.D.O(personalInfo.getWalletInfo());
        }
        if (list.contains("intro")) {
            if (p.g(com.xunmeng.pinduoduo.personal_center.util.a.l()) && personalInfo.iconDataV2 != null && personalInfo.iconDataV2.e != null) {
                this.D.M(personalInfo.iconDataV2.e);
            } else {
                this.D.M(personalInfo.getIntroInfo());
            }
        }
        if (list.contains("comment_tip")) {
            l.q(TimeStamp.getRealLocalTimeV2());
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074mZ", "0");
            if (!this.H && com.xunmeng.pinduoduo.personal_center.view.b.a(personalInfo.commentTipData) && ((!list.contains("order") || !com.xunmeng.pinduoduo.personal_center.c.d.f(personalInfo.getOrders())) && (!com.xunmeng.pinduoduo.personal_center.util.a.k() || !this.b.g()))) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074ne", "0");
                this.D.P(personalInfo.commentTipData);
                this.H = true;
            }
        }
        if (list.contains("fav_promotion") && (!AbTest.isTrue("ab_personal_fix_user_banner_revision_conflict_7010", true) || personalInfo.iconDataV2 == null || !personalInfo.iconDataV2.j())) {
            if (com.xunmeng.pinduoduo.personal_center.util.e.r() && personalInfo.moduleInfoList != null && personalInfo.moduleInfoList.b != null && com.xunmeng.pinduoduo.aop_defensor.l.u(personalInfo.moduleInfoList.b) > 0 && (dVar = (com.xunmeng.pinduoduo.personal_center.entity.d) com.xunmeng.pinduoduo.aop_defensor.l.y(personalInfo.moduleInfoList.b, 0)) != null) {
                this.D.N(dVar.e());
            } else {
                this.D.N(personalInfo.userBannerData);
            }
        }
        j jVar = personalInfo.moduleInfoList;
        if (jVar != null && com.xunmeng.pinduoduo.personal_center.util.e.p()) {
            if (jVar.f19190a != null && com.xunmeng.pinduoduo.aop_defensor.l.u(jVar.f19190a) > 0) {
                eVar = (com.xunmeng.pinduoduo.personal_center.entity.e) com.xunmeng.pinduoduo.aop_defensor.l.y(jVar.f19190a, 0);
                if (eVar != null && (com.xunmeng.pinduoduo.aop_defensor.l.R("goods_collect", eVar.b) || com.xunmeng.pinduoduo.aop_defensor.l.R("coupon", eVar.b))) {
                    this.D.Y(eVar);
                    Logger.logI("PersonalPresenter", "FavBubble: " + eVar, "0");
                }
            } else {
                eVar = null;
            }
            this.D.Y(null);
            Logger.logI("PersonalPresenter", "FavBubble: " + eVar, "0");
        } else {
            this.D.Y(null);
        }
        this.D.z(jVar);
        this.D.S();
        if (com.xunmeng.pinduoduo.personal_center.util.a.g()) {
            this.D.T(personalInfo.showRecommendFeedBanner);
        }
        if (com.xunmeng.pinduoduo.personal_center.util.a.h()) {
            if (personalInfo.iconDataV2 != null) {
                personalInfo.compressZone = Math.min(1, personalInfo.compressZone);
            }
            this.D.U(personalInfo.compressZone);
        } else {
            h.a(0);
        }
        if (this.J == null && com.xunmeng.pinduoduo.personal_center.util.a.i() && (productListView = this.E) != null && (cVar = this.D) != null && (personalFragment = this.b) != null) {
            this.J = new PersonalCouponTipPresenter(personalFragment, productListView, cVar);
        }
        if (this.J != null) {
            if (personalInfo.moduleInfoList != null && (e = personalInfo.moduleInfoList.e("remind_coupon")) != null) {
                this.J.setData(e);
                z = true;
            }
            if (!z) {
                this.J.setData(null);
            }
        }
        aa();
    }

    public a(PersonalFragment personalFragment) {
        MessageReceiver messageReceiver = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.personal_center.e.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f19166a;

            @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
            public void onReceive(Message0 message0) {
                if (!com.android.efix.d.c(new Object[]{message0}, this, f19166a, false, 22608).f1422a && TextUtils.equals(message0.name, BotMessageConstants.USER_TOKEN_CHANGED)) {
                    a.this.h = true;
                }
            }
        };
        this.M = messageReceiver;
        this.i = null;
        this.N = new CopyOnWriteArrayList();
        this.O = new ArrayList();
        this.j = new s.a(new com.xunmeng.pinduoduo.personal_center.util.d() { // from class: com.xunmeng.pinduoduo.personal_center.e.a.3
            @Override // com.xunmeng.pinduoduo.personal_center.util.d
            public boolean b() {
                return a.this.b.f19083a;
            }
        });
        this.P = com.xunmeng.pinduoduo.personal_center.util.e.k();
        this.b = personalFragment;
        this.G = new f();
        this.I = new com.xunmeng.pinduoduo.personal_center.b.a();
        boolean r = com.xunmeng.pinduoduo.personal_center.util.a.r();
        this.K = r;
        if (r) {
            MessageCenter.getInstance().register(messageReceiver, BotMessageConstants.USER_TOKEN_CHANGED);
        }
    }

    public void l(q qVar) {
        this.c = qVar;
    }

    public void m(q qVar) {
        this.f = qVar;
    }

    public void o(ProductListView productListView) {
        this.E = productListView;
    }
}
