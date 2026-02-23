package com.xunmeng.pinduoduo.login.switch_account;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.android_ui.dialog.DialogHelper;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.android_ui.dialog.f;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_login.entity.ResultAction;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.login.LoginActivity;
import com.xunmeng.pinduoduo.login.c.a;
import com.xunmeng.pinduoduo.login.switch_account.SwitchAccountTabFragment;
import com.xunmeng.pinduoduo.login.switch_account.e;
import com.xunmeng.pinduoduo.number.api.PhoneNumberService;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SwitchAccountTabFragment extends PDDFragment implements View.OnClickListener, a.InterfaceC0707a {
    long b;
    @EventTrackInfo(key = "page_sn", value = "82580")
    private String pageSn;
    @EventTrackInfo(key = "pdd_id", value = com.pushsdk.a.d)
    private String pddId;
    private Activity q;
    private com.xunmeng.pinduoduo.login.c.d r;
    private IconView t;
    private com.xunmeng.pinduoduo.api_login.entity.b u;
    private e s = null;
    private List<com.xunmeng.pinduoduo.api_login.entity.b> v = new ArrayList();
    private long w = 0;
    private String x = com.pushsdk.a.d;
    private String y = com.pushsdk.a.d;
    private long z = 0;
    private String A = com.pushsdk.a.d;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.login.switch_account.SwitchAccountTabFragment$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 implements View.OnClickListener {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b() {
            SwitchAccountTabFragment.this.r.aF();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SwitchAccountTabFragment.this.r.W(com.pushsdk.a.d, LoadingType.BLACK.name);
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Login, "SwitchAccountTabFragment#showDefaultSwitchAccountTabListView", new Runnable(this) { // from class: com.xunmeng.pinduoduo.login.switch_account.d

                /* renamed from: a  reason: collision with root package name */
                private final SwitchAccountTabFragment.AnonymousClass2 f17191a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17191a.b();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17191a = this;
                }
            }, SwitchAccountTabFragment.this.b);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.aimi.android.common.interfaces.TagFactory
    public synchronized Object requestTag() {
        return super.requestTag();
    }

    private void B() {
        this.t = (IconView) this.rootView.findViewById(R.id.pdd_res_0x7f090bd6);
        ((TextView) this.rootView.findViewById(R.id.tv_title)).setText(R.string.app_login_switch_account);
        ((IconView) this.rootView.findViewById(R.id.pdd_res_0x7f090afc)).setVisibility(0);
        this.t.setText(R.string.app_login_management);
        this.t.setTextSize(1, 15.0f);
        this.t.setVisibility(0);
        this.t.setOnClickListener(this);
        ((LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f090dd7)).setOnClickListener(this);
    }

    private void C() {
        RelativeLayout relativeLayout = (RelativeLayout) this.rootView.findViewById(R.id.pdd_res_0x7f091dfc);
        if (relativeLayout.getVisibility() == 0) {
            ActivityToastUtil.showActivityToast(this.q, (int) R.string.app_base_net_has_problem_check_net);
            return;
        }
        relativeLayout.setVisibility(0);
        relativeLayout.findViewById(R.id.pdd_res_0x7f0908dd).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.switch_account.SwitchAccountTabFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Router.build("error_info").go(SwitchAccountTabFragment.this.q);
            }
        });
        relativeLayout.findViewById(R.id.pdd_res_0x7f0903a9).setOnClickListener(new AnonymousClass2());
    }

    private void D(String str) {
        List<com.xunmeng.pinduoduo.api_login.entity.b> fromJson2List = JSONFormatUtils.fromJson2List(str, com.xunmeng.pinduoduo.api_login.entity.b.class);
        this.v = fromJson2List;
        if (l.u(fromJson2List) == 0) {
            C();
            return;
        }
        Iterator V = l.V(this.v);
        while (V.hasNext()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Qs\u0005\u0007%s", "0", ((com.xunmeng.pinduoduo.api_login.entity.b) V.next()).e());
        }
        final String g = com.aimi.android.common.auth.b.g();
        final String f = com.aimi.android.common.auth.b.f();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073QJ\u0005\u0007%s", "0", g);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073QK\u0005\u0007%s", "0", com.aimi.android.common.util.b.e(f));
        RecyclerView recyclerView = (RecyclerView) this.rootView.findViewById(R.id.pdd_res_0x7f09148b);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.q));
        e eVar = new e(this.v);
        this.s = eVar;
        eVar.d(new e.d() { // from class: com.xunmeng.pinduoduo.login.switch_account.SwitchAccountTabFragment.3
            @Override // com.xunmeng.pinduoduo.login.switch_account.e.d
            public void d(com.xunmeng.pinduoduo.api_login.entity.b bVar, int i) {
                if (SwitchAccountTabFragment.this.J()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Qo", "0");
                } else if (com.aimi.android.common.auth.b.K() && TextUtils.equals(g, com.aimi.android.common.auth.b.g()) && TextUtils.equals(f, com.aimi.android.common.auth.b.f())) {
                    SwitchAccountTabFragment.this.u = bVar;
                    if (com.xunmeng.pinduoduo.login.login_saved_account.c.d().c != null && !TextUtils.isEmpty(com.xunmeng.pinduoduo.login.login_saved_account.c.d().c.getUid()) && TextUtils.equals(com.xunmeng.pinduoduo.login.login_saved_account.c.d().c.getUid(), SwitchAccountTabFragment.this.u.e())) {
                        SwitchAccountTabFragment.this.r.aG(com.xunmeng.pinduoduo.login.login_saved_account.c.d().c);
                    } else {
                        SwitchAccountTabFragment.this.x = bVar.r();
                        SwitchAccountTabFragment.this.y = bVar.p();
                        SwitchAccountTabFragment.this.r.aH(SwitchAccountTabFragment.this.u, com.xunmeng.pinduoduo.login.a.a.d);
                    }
                    NewEventTrackerUtils.with(SwitchAccountTabFragment.this.getContext()).append("page_el_sn", 4269462).click().track();
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073QO\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", g, com.aimi.android.common.auth.b.g(), f, com.aimi.android.common.auth.b.f());
                }
            }

            @Override // com.xunmeng.pinduoduo.login.switch_account.e.d
            public void e(final com.xunmeng.pinduoduo.api_login.entity.b bVar, final int i) {
                NewEventTrackerUtils.with(SwitchAccountTabFragment.this.getContext()).append("page_el_sn", 4269405).click().track();
                String stringForAop = ImString.getStringForAop(SwitchAccountTabFragment.this, R.string.app_login_are_you_sure_remove_this_account);
                String stringForAop2 = ImString.getStringForAop(SwitchAccountTabFragment.this, R.string.app_login_cancel);
                String stringForAop3 = ImString.getStringForAop(SwitchAccountTabFragment.this, R.string.app_login_confirm);
                IDialog.OnClickListener onClickListener = new IDialog.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.switch_account.SwitchAccountTabFragment.3.1
                    @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
                    public void onClick(IDialog iDialog, View view) {
                        if (SwitchAccountTabFragment.this.q == null) {
                            return;
                        }
                        NewEventTrackerUtils.with(SwitchAccountTabFragment.this.getContext()).append("page_el_sn", 4269409).click().track();
                        iDialog.dismiss();
                    }
                };
                IDialog.OnClickListener onClickListener2 = new IDialog.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.switch_account.SwitchAccountTabFragment.3.2
                    @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
                    public void onClick(IDialog iDialog, View view) {
                        if (!com.xunmeng.pinduoduo.login.login_saved_account.c.d().i(bVar.e())) {
                            iDialog.dismiss();
                            return;
                        }
                        SwitchAccountTabFragment.this.s.i(i);
                        SwitchAccountTabFragment.this.F();
                        HashMap<String, String> hashMap = new HashMap<>(2);
                        l.K(hashMap, "target_account", bVar.k());
                        l.K(hashMap, com.xunmeng.pinduoduo.login.a.a.c, com.xunmeng.pinduoduo.login.a.a.d);
                        HttpCall.get().method("POST").tag(SwitchAccountTabFragment.this.requestTag()).header(com.xunmeng.pinduoduo.login.a.a.g()).url(com.xunmeng.pinduoduo.login.a.a.I()).params(hashMap).build().execute();
                        NewEventTrackerUtils.with(SwitchAccountTabFragment.this.getContext()).append("page_el_sn", 4269408).click().track();
                        iDialog.dismiss();
                    }
                };
                if (!SwitchAccountTabFragment.this.q.isFinishing()) {
                    NewEventTrackerUtils.with(SwitchAccountTabFragment.this.getContext()).append("page_el_sn", 4269407).impr().track();
                    DialogHelper.showContentWithBottomTwoBtn(SwitchAccountTabFragment.this.getActivity(), true, stringForAop, stringForAop2, onClickListener, stringForAop3, onClickListener2, new IDialog.OnCreateViewListener() { // from class: com.xunmeng.pinduoduo.login.switch_account.SwitchAccountTabFragment.3.3
                        @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
                        public void onCreateView(IDialog iDialog, View view) {
                            iDialog.p(false);
                        }

                        @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
                        public void onCloseBtnClick(IDialog iDialog, View view) {
                            f.a(this, iDialog, view);
                        }
                    }, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.login.switch_account.e.d
            public void f() {
                if (SwitchAccountTabFragment.this.J()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Qo", "0");
                } else if (com.aimi.android.common.auth.b.K() && TextUtils.equals(g, com.aimi.android.common.auth.b.g()) && TextUtils.equals(f, com.aimi.android.common.auth.b.f())) {
                    SwitchAccountTabFragment.this.r.A(false);
                    SwitchAccountTabFragment.this.r.H();
                    NewEventTrackerUtils.with(SwitchAccountTabFragment.this.getContext()).append("page_el_sn", 4268862).click().track();
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073QO\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", g, com.aimi.android.common.auth.b.g(), f, com.aimi.android.common.auth.b.f());
                }
            }

            @Override // com.xunmeng.pinduoduo.login.switch_account.e.d
            public void g() {
                if (SwitchAccountTabFragment.this.J()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Qo", "0");
                } else if (com.aimi.android.common.auth.b.K() && TextUtils.equals(g, com.aimi.android.common.auth.b.g()) && TextUtils.equals(f, com.aimi.android.common.auth.b.f())) {
                    SwitchAccountTabFragment.this.r.F();
                    NewEventTrackerUtils.with(SwitchAccountTabFragment.this.getContext()).append("page_el_sn", 4268920).click().track();
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073QO\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", g, com.aimi.android.common.auth.b.g(), f, com.aimi.android.common.auth.b.f());
                }
            }

            @Override // com.xunmeng.pinduoduo.login.switch_account.e.d
            public void h() {
                if (SwitchAccountTabFragment.this.J()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Qo", "0");
                } else if (com.aimi.android.common.auth.b.K() && TextUtils.equals(g, com.aimi.android.common.auth.b.g()) && TextUtils.equals(f, com.aimi.android.common.auth.b.f())) {
                    NewEventTrackerUtils.with(SwitchAccountTabFragment.this.getContext()).append("page_el_sn", 4268921).click().track();
                    if (SwitchAccountTabFragment.this.q instanceof LoginActivity) {
                        SwitchAccountTabFragment.this.showLoading(com.pushsdk.a.d, LoadingType.BLACK.name);
                        SwitchAccountTabFragment.this.H(com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.apollo.a.l().y("auth.to_phone_page_delay_new", "600"), 600L));
                        return;
                    }
                    SwitchAccountTabFragment.this.r.aL(null);
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073QO\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", g, com.aimi.android.common.auth.b.g(), f, com.aimi.android.common.auth.b.f());
                }
            }
        });
        recyclerView.setAdapter(this.s);
        NewEventTrackerUtils.with(getContext()).append("page_el_sn", 4268921).impr().track();
        NewEventTrackerUtils.with(getContext()).append("page_el_sn", 4268920).impr().track();
        NewEventTrackerUtils.with(getContext()).append("page_el_sn", 4268862).impr().track();
    }

    private void E() {
        e eVar = this.s;
        if (eVar == null) {
            return;
        }
        if (eVar.f17192a) {
            F();
            NewEventTrackerUtils.with(getContext()).append("page_el_sn", 4269406).click().track();
            return;
        }
        G();
        NewEventTrackerUtils.with(getContext()).append("page_el_sn", 4269404).click().track();
        for (int i = 0; i < l.u(this.v); i++) {
            if (((com.xunmeng.pinduoduo.api_login.entity.b) l.y(this.v, i)).t() == 2) {
                NewEventTrackerUtils.with(getContext()).append("page_el_sn", 4269405).impr().track();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        ((IconView) this.rootView.findViewById(R.id.pdd_res_0x7f090bd6)).setText(R.string.app_login_management);
        this.s.h();
    }

    private void G() {
        ((IconView) this.rootView.findViewById(R.id.pdd_res_0x7f090bd6)).setText(R.string.app_login_finish);
        this.s.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(final long j) {
        String str;
        com.xunmeng.pinduoduo.number.api.c fuzzyNumber = ((PhoneNumberService) Router.build("PhoneNumberService").getModuleService(PhoneNumberService.class)).getFuzzyNumber(1001);
        if (j >= 100) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Login, "SwitchAccountTabFragment#goToPhonePage", new Runnable(this, j) { // from class: com.xunmeng.pinduoduo.login.switch_account.a

                /* renamed from: a  reason: collision with root package name */
                private final SwitchAccountTabFragment f17188a;
                private final long b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17188a.e(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17188a = this;
                    this.b = j;
                }
            }, 100L);
            return;
        }
        if (fuzzyNumber != null) {
            str = fuzzyNumber.f18595a;
        } else {
            str = com.pushsdk.a.d;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073R2\u0005\u0007%s\u0005\u0007%s", "0", false, str);
        hideLoading();
        I(false);
    }

    private void I(boolean z) {
        if (z) {
            ((LoginActivity) this.q).t(true);
            return;
        }
        boolean z2 = this.r.k;
        long j = this.r.l;
        Logger.logI("SwitchAccountTabFragment", "is show international fragment,service ab:" + z2, "0");
        ((LoginActivity) this.q).p(z2, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean J() {
        return K(1000L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(HttpError httpError, JSONObject jSONObject) {
        this.r.aP();
        this.r.au(httpError, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public MvpBasePresenter createPresenter() {
        com.xunmeng.pinduoduo.login.c.d dVar = new com.xunmeng.pinduoduo.login.c.d();
        this.r = dVar;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d() {
        this.r.aP();
        this.r.at();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(long j) {
        H(j - 100);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        if (!this.r.t() && isAdded()) {
            Activity activity = this.q;
            int i = 0;
            if (activity instanceof com.xunmeng.pinduoduo.api_login.interfaces.b) {
                ((com.xunmeng.pinduoduo.api_login.interfaces.b) activity).onLoginCallback(false, null, false);
            }
            if (this.r.r() instanceof ResultAction) {
                i = ((ResultAction) this.r.r()).d();
            }
            Message0 message0 = new Message0(BotMessageConstants.LOGIN_CANCEL);
            message0.put("what", Integer.valueOf(i));
            message0.put("extras", this.r.p());
            MessageCenter.getInstance().send(message0, true);
        }
        return super.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onLoadSwitchAccountInfo(String str) {
        this.r.aP();
        if (!TextUtils.isEmpty(str)) {
            l.T(this.rootView.findViewById(R.id.pdd_res_0x7f091dfc), 8);
            D(str);
            return;
        }
        C();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        this.r.ar(message0, com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onResponseSuccess(String str) {
        this.r.aP();
        if (!this.r.f) {
            RouterService.getInstance().go(this.q, "index.html?index=4", null);
        }
        if (str.contains("link_url")) {
            try {
                String optString = k.a(str).optString("link_url");
                String y = com.xunmeng.pinduoduo.apollo.a.l().y("personal.phone_binding_match", "psnl_phone_binding");
                if (!TextUtils.isEmpty(optString) && optString.contains(y)) {
                    Uri.Builder buildUpon = r.a(optString).buildUpon();
                    Uri.Builder appendQueryParameter = buildUpon.appendQueryParameter(Consts.STATUS_CODE, com.pushsdk.a.d + ((PhoneNumberService) Router.build("PhoneNumberService").getModuleService(PhoneNumberService.class)).getStatus(1001).ordinal());
                    optString = appendQueryParameter.appendQueryParameter(GestureAction.ACTION_START, com.pushsdk.a.d + this.w).toString();
                }
                RouterService.getInstance().go(getContext(), optString, null);
            } catch (JSONException e) {
                Logger.logI("SwitchAccountTabFragment", "Response JSONException:" + e, "0");
            }
        }
        try {
            JSONObject optJSONObject = k.a(str).optJSONObject("result");
            if (optJSONObject != null && !TextUtils.isEmpty(optJSONObject.optString("bind_url"))) {
                RouterService.getInstance().go(this.q, optJSONObject.optString("bind_url"), null);
            }
        } catch (JSONException e2) {
            Logger.i("SwitchAccountTabFragment", e2);
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Login, "SwitchAccountTabFragment#onResponseSuccess", new Runnable() { // from class: com.xunmeng.pinduoduo.login.switch_account.SwitchAccountTabFragment.4
            @Override // java.lang.Runnable
            public void run() {
                ActivityToastUtil.showActivityToast(SwitchAccountTabFragment.this.q, (int) R.string.app_login_exchange_success);
                SwitchAccountTabFragment.this.finish();
            }
        }, p.c(this.r.U()));
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onSendsmsCodeSuccess(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        bundle.putString("phone_number", this.x);
        bundle.putString("mobile_id", this.y);
        if (jSONObject != null && !com.xunmeng.pinduoduo.login.a.a.U()) {
            bundle.putLong("count_down_remaining_time", jSONObject.optLong("count_down_remaining_time"));
        }
        ((LoginActivity) this.q).r(bundle);
    }

    private boolean K(long j) {
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - this.z;
        if (0 < j2 && j2 < j) {
            this.z = currentTimeMillis;
            return true;
        }
        this.z = currentTimeMillis;
        return false;
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super.getActivity();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c02d0, viewGroup, false);
        this.r.P(this.rootView);
        B();
        this.r.aF();
        return this.rootView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090dd7) {
            this.q.onBackPressed();
        } else if (id == R.id.pdd_res_0x7f090bd6) {
            E();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        this.q = getActivity();
        registerEvent("login_message", "PDD_ID_CONFIRM_4540", BotMessageConstants.LOGIN_VERIFY_RES, "loginForceBindMobile");
        this.w = System.currentTimeMillis();
        this.b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(Configuration.getInstance().getConfiguration("report.switch_account_tab_bad_network_delay_time", "1000"));
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.A = arguments.getString("login_scene");
            str = arguments.getString("refer_page_sn");
        } else {
            str = com.pushsdk.a.d;
        }
        this.r.aB(this.A, str);
        this.pddId = com.xunmeng.pinduoduo.basekit.a.b.b().e();
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onFailure(Exception exc) {
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Login, "SwitchAccountTabFragment#OnFailure", new Runnable(this) { // from class: com.xunmeng.pinduoduo.login.switch_account.b

            /* renamed from: a  reason: collision with root package name */
            private final SwitchAccountTabFragment f17189a;

            @Override // java.lang.Runnable
            public void run() {
                this.f17189a.d();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17189a = this;
            }
        }, this.b);
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onPddIdChange() {
        this.pddId = com.xunmeng.pinduoduo.basekit.a.b.b().e();
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onResponseError(final HttpError httpError, final JSONObject jSONObject) {
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Login, "SwitchAccountTabFragment#OnResponseError", new Runnable(this, httpError, jSONObject) { // from class: com.xunmeng.pinduoduo.login.switch_account.c

            /* renamed from: a  reason: collision with root package name */
            private final SwitchAccountTabFragment f17190a;
            private final HttpError b;
            private final JSONObject c;

            @Override // java.lang.Runnable
            public void run() {
                this.f17190a.c(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17190a = this;
                this.b = httpError;
                this.c = jSONObject;
            }
        }, this.b);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.r.i) {
            return;
        }
        this.r.aP();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.r.aD();
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.b
    public void onLoginCallback(boolean z, String str, boolean z2) {
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void a(com.xunmeng.pinduoduo.login.entity.a aVar) {
        com.xunmeng.pinduoduo.login.c.c.a(this, aVar);
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public boolean onAcceptPhoneService(String str) {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public PDDFragment getFragment() {
        return this;
    }
}
