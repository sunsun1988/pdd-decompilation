package com.xunmeng.pinduoduo.wallet.common.auth.passwd;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment;
import com.xunmeng.pinduoduo.wallet.common.card.j;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.util.DynamicImageRegistry;
import com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ForgetPasswordMethodFragment extends WalletBaseFragment implements View.OnClickListener {
    private View A;
    private ImageView B;
    private View C;
    private ImageView D;
    private TextView E;
    private TextView F;
    private View G;
    private ImageView H;
    private TextView I;
    private TextView J;
    private String L;
    @EventTrackInfo(key = "page_name", value = "choose_forget")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "88936")
    private String pageSn;
    private j.b u;
    private TextView v;
    private TextView w;
    private TextView x;
    private TextView y;
    private TextView z;
    private int K = 0;
    private int M = 0;

    private void T() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075CP", "0");
        U();
        loadingWithDelay(com.pushsdk.a.d);
        com.xunmeng.pinduoduo.wallet.common.util.n.h(null, new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100098).c("page_source", Integer.valueOf(this.M)), new com.xunmeng.pinduoduo.wallet.common.network.a<com.xunmeng.pinduoduo.wallet.common.auth.passwd.a.c>() { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.ForgetPasswordMethodFragment.3
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: b */
            public void onResponseErrorWithAction(int i, HttpError httpError, com.xunmeng.pinduoduo.wallet.common.auth.passwd.a.c cVar, Action action) {
                if (!ForgetPasswordMethodFragment.this.isAdded()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075C6", "0");
                    return;
                }
                ForgetPasswordMethodFragment.this.hideLoading();
                ForgetPasswordMethodFragment.this.showErrorStateView(i);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.wallet.common.auth.passwd.a.c cVar) {
                if (!ForgetPasswordMethodFragment.this.isAdded()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075C6", "0");
                    return;
                }
                ForgetPasswordMethodFragment.this.hideLoading();
                ForgetPasswordMethodFragment.this.dismissErrorStateView();
                if (cVar == null) {
                    cVar = com.xunmeng.pinduoduo.wallet.common.auth.passwd.a.c.j();
                }
                ForgetPasswordMethodFragment.this.K = cVar.b;
                ForgetPasswordMethodFragment.this.L = cVar.c;
                com.xunmeng.pinduoduo.wallet.common.auth.passwd.a.a aVar = cVar.e;
                if (aVar == null) {
                    aVar = new com.xunmeng.pinduoduo.wallet.common.auth.passwd.a.a();
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(ForgetPasswordMethodFragment.this.y, aVar.j());
                com.xunmeng.pinduoduo.aop_defensor.l.O(ForgetPasswordMethodFragment.this.w, aVar.g());
                com.xunmeng.pinduoduo.aop_defensor.l.O(ForgetPasswordMethodFragment.this.x, aVar.h());
                com.xunmeng.pinduoduo.aop_defensor.l.O(ForgetPasswordMethodFragment.this.z, aVar.i());
                com.xunmeng.pinduoduo.aop_defensor.l.O(ForgetPasswordMethodFragment.this.v, cVar.g());
                GlideUtils.with(ForgetPasswordMethodFragment.this).load(aVar.f()).into(ForgetPasswordMethodFragment.this.B);
                boolean z = false;
                if (cVar.f25426a != null) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(cVar.f25426a);
                    boolean z2 = false;
                    while (V.hasNext()) {
                        com.xunmeng.pinduoduo.wallet.common.auth.passwd.a.b bVar = (com.xunmeng.pinduoduo.wallet.common.auth.passwd.a.b) V.next();
                        if (bVar != null && bVar.e()) {
                            if (ForgetPasswordMethodFragment.this.v != null) {
                                ForgetPasswordMethodFragment.this.v.setVisibility(0);
                            }
                            if (bVar.f25425a == 1) {
                                if (ForgetPasswordMethodFragment.this.D != null) {
                                    GlideUtils.with(ForgetPasswordMethodFragment.this.getContext()).load(bVar.f()).into(ForgetPasswordMethodFragment.this.D);
                                }
                                if (ForgetPasswordMethodFragment.this.E != null) {
                                    com.xunmeng.pinduoduo.aop_defensor.l.O(ForgetPasswordMethodFragment.this.E, bVar.g());
                                }
                                if (ForgetPasswordMethodFragment.this.F != null) {
                                    com.xunmeng.pinduoduo.aop_defensor.l.O(ForgetPasswordMethodFragment.this.F, bVar.h());
                                }
                                if (ForgetPasswordMethodFragment.this.C != null) {
                                    com.xunmeng.pinduoduo.aop_defensor.l.T(ForgetPasswordMethodFragment.this.C, 0);
                                }
                            } else if (bVar.f25425a == 2) {
                                if (ForgetPasswordMethodFragment.this.H != null) {
                                    GlideUtils.with(ForgetPasswordMethodFragment.this.getContext()).load(bVar.f()).into(ForgetPasswordMethodFragment.this.H);
                                }
                                if (ForgetPasswordMethodFragment.this.I != null) {
                                    com.xunmeng.pinduoduo.aop_defensor.l.O(ForgetPasswordMethodFragment.this.I, bVar.g());
                                }
                                if (ForgetPasswordMethodFragment.this.J != null) {
                                    com.xunmeng.pinduoduo.aop_defensor.l.O(ForgetPasswordMethodFragment.this.J, bVar.h());
                                }
                                if (ForgetPasswordMethodFragment.this.G != null) {
                                    com.xunmeng.pinduoduo.aop_defensor.l.T(ForgetPasswordMethodFragment.this.G, 0);
                                }
                            }
                            z2 = true;
                        }
                    }
                    z = z2;
                }
                if (!z) {
                    ForgetPasswordMethodFragment.this.V();
                }
            }
        });
    }

    private void U() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.A, 8);
        View view = this.C;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
        View view2 = this.G;
        if (view2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 8);
        }
        TextView textView = this.v;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Cd", "0");
        P();
        finish();
        return true;
    }

    private void N(View view) {
        Bundle bundle;
        int i;
        Intent intent;
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            bundle = com.xunmeng.pinduoduo.aop_defensor.j.n(intent);
        } else {
            bundle = null;
        }
        if (bundle != null) {
            this.u = j.b.n(bundle);
        }
        JSONObject g = com.xunmeng.pinduoduo.wallet.common.util.n.g(this);
        if (g != null) {
            this.M = g.optInt("page_source");
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f091d0a);
        this.C = findViewById;
        if (findViewById != null) {
            this.D = (ImageView) findViewById.findViewById(R.id.pdd_res_0x7f090b3d);
            this.E = (TextView) this.C.findViewById(R.id.pdd_res_0x7f091997);
            this.F = (TextView) this.C.findViewById(R.id.pdd_res_0x7f091996);
            this.C.setOnClickListener(this);
        }
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f091d0b);
        this.G = findViewById2;
        if (findViewById2 != null) {
            this.H = (ImageView) findViewById2.findViewById(R.id.pdd_res_0x7f090b3d);
            this.I = (TextView) this.G.findViewById(R.id.pdd_res_0x7f091997);
            this.J = (TextView) this.G.findViewById(R.id.pdd_res_0x7f091996);
            this.G.setOnClickListener(this);
        }
        this.v = (TextView) view.findViewById(R.id.pdd_res_0x7f091a25);
        this.w = (TextView) view.findViewById(R.id.pdd_res_0x7f091855);
        this.x = (TextView) view.findViewById(R.id.pdd_res_0x7f091853);
        this.y = (TextView) view.findViewById(R.id.pdd_res_0x7f091852);
        this.z = (TextView) view.findViewById(R.id.pdd_res_0x7f091763);
        this.A = view.findViewById(R.id.pdd_res_0x7f091cdf);
        this.B = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a6e);
        if (this.M == 1) {
            i = R.string.wallet_common_forget_password_method_keyword1;
        } else {
            i = R.string.wallet_common_forget_password_method_keyword0;
        }
        com.xunmeng.pinduoduo.wallet.common.auth.passwd.a.c.f = ImString.get(i);
        view.findViewById(R.id.pdd_res_0x7f091852).setOnClickListener(this);
        initPddTitleBar((PddTitleBar) view.findViewById(R.id.pdd_res_0x7f091d4d), new PddTitleBarHelper.TitleBarListenerAdapter() { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.ForgetPasswordMethodFragment.1
            @Override // com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper.TitleBarListenerAdapter, com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
            public void onBack(View view2) {
                ForgetPasswordMethodFragment.this.onBackPressed();
            }
        });
    }

    private void O() {
        FragmentActivity activity = getActivity();
        if (this.u != null && activity != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ce", "0");
            Intent intent = this.u.g;
            if (intent != null) {
                intent.putExtra("callback", true);
            }
            activity.setResult(-1, intent);
            Intent intent2 = this.u.f;
            if (intent2 != null && intent2.getComponent() != null) {
                String className = intent2.getComponent().getClassName();
                try {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Cf", "0");
                    intent2.setClassName(activity, className);
                    intent2.putExtra("callback", true);
                    startActivity(intent2);
                } catch (Exception e) {
                    Logger.e("DDPay.ForgetPasswordMethodFragment", e);
                    HashMap hashMap = new HashMap();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "className", className);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "error_stack", Log.getStackTraceString(e));
                    WalletMarmot.d(WalletMarmot.MarmotError.ACTIVITY_NOT_FOUND).g(hashMap).l();
                }
            }
        }
    }

    private void P() {
        Intent intent;
        FragmentActivity activity = getActivity();
        j.b bVar = this.u;
        if (bVar != null && activity != null && (intent = bVar.e) != null && intent.getComponent() != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Cz", "0");
            intent.setClassName(activity, intent.getComponent().getClassName());
            startActivity(intent);
        }
    }

    private void Q() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.c.a().b(activity, com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.b.i().k("ddp_retrieve_password").n(new com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a() { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.ForgetPasswordMethodFragment.2
            @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
            public void a(int i, String str) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Cc", "0");
                ForgetPasswordMethodFragment.this.R(str);
            }

            @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
            public void b(int i, String str, boolean z) {
                Logger.logI("DDPay.ForgetPasswordMethodFragment", "i: " + i + ", s: " + str, "0");
            }
        }).q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(String str) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 2);
            jSONObject.put("verify_ticket", str);
        } catch (JSONException e) {
            Logger.logW("DDPay.ForgetPasswordMethodFragment", "json error" + e, "0");
        }
        RouterService.getInstance().builder(context, "wallet_passwd.html").s(jSONObject).x(1001, this).r();
    }

    private void S() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("extra_key_bound_card_statue", this.K);
        bundle.putString("extra_key_card_user_name", this.L);
        com.xunmeng.pinduoduo.wallet.common.card.j.i(activity, null).d(this, 1002).m(bundle).o().e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        EventTrackSafetyUtils.trackEvent(getContext(), EventWrapper.wrap(EventStat.Op.IMPR), NewEventTrackerUtils.getPageMap(4619358));
        Context context = getContext();
        if (context != null) {
            DynamicImageRegistry.buildGlide(context, DynamicImageRegistry.DynamicImage.RESET_PASSWORD_METHOD_ERROR).into(this.B);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.A, 0);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0923, viewGroup, false);
        N(inflate);
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).setBackgroundColor(R.color.pdd_res_0x7f060086);
        }
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        T();
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1002) {
            if (i2 == -1) {
                O();
                finish();
            }
        } else if (i == 1001 && intent != null && com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "is_success", false)) {
            O();
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091852) {
            EventTrackSafetyUtils.trackEvent(getContext(), EventWrapper.wrap(EventStat.Op.CLICK), NewEventTrackerUtils.getPageMap(4619358));
            onBackPressed();
        } else if (id == R.id.pdd_res_0x7f091d0a) {
            EventTrackSafetyUtils.trackEvent(getContext(), EventWrapper.wrap(EventStat.Op.CLICK), NewEventTrackerUtils.getPageMap(4613352));
            Q();
        } else if (id == R.id.pdd_res_0x7f091d0b) {
            EventTrackSafetyUtils.trackEvent(getContext(), EventWrapper.wrap(EventStat.Op.CLICK), NewEventTrackerUtils.getPageMap(4613353));
            S();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        super.onRetry();
        T();
    }
}
