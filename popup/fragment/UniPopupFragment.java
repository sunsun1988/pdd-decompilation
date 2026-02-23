package com.xunmeng.pinduoduo.popup.fragment;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.arch.lifecycle.f;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.ManualPV;
import com.aimi.android.common.util.n;
import com.aimi.android.hybrid.module.AMNotification;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.base.e;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.popup.template.base.h;
import com.xunmeng.pinduoduo.popup.template.base.l;
import com.xunmeng.pinduoduo.popup.template.base.m;
import com.xunmeng.pinduoduo.safemode.o;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@ManualPV
/* loaded from: classes5.dex */
public class UniPopupFragment extends BaseFragment implements h {
    private e h = null;
    private BaseFragment i = null;
    private com.xunmeng.pinduoduo.popup.base.c j = null;
    private PopupEntity k = null;
    private View l = null;
    private View m = null;
    private LoadingViewHolder n = new LoadingViewHolder();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class a implements com.xunmeng.pinduoduo.popup.base.h {
        private final UniPopupFragment f;
        private final com.xunmeng.pinduoduo.popup.base.c g;
        private final LoadingViewHolder h;

        @Override // com.xunmeng.pinduoduo.popup.base.h
        public void a(int i) {
            View view = this.f.getView();
            if (view != null) {
                view.setBackgroundColor(i);
            }
        }

        @Override // com.xunmeng.pinduoduo.popup.base.h
        public void b() {
            this.h.showLoading(this.f.getView(), com.pushsdk.a.d, LoadingType.BLACK, true);
        }

        @Override // com.xunmeng.pinduoduo.popup.base.h
        public void c() {
            this.h.hideLoading();
        }

        @Override // com.xunmeng.pinduoduo.popup.base.h
        public boolean d() {
            BaseFragment baseFragment = this.f.i;
            if (baseFragment != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074sD", "0");
                return baseFragment.onBackPressed();
            }
            return false;
        }

        @Override // com.xunmeng.pinduoduo.popup.base.h
        public void e(String str, JSONObject jSONObject) {
            if (com.xunmeng.pinduoduo.popup.constant.a.f(this.g.getPopupEntity())) {
                this.f.b(str, jSONObject);
            }
        }

        private a(com.xunmeng.pinduoduo.popup.base.c cVar, UniPopupFragment uniPopupFragment, LoadingViewHolder loadingViewHolder) {
            this.f = uniPopupFragment;
            this.g = cVar;
            this.h = loadingViewHolder;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        p(false);
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.popup.fragment.UniPopupFragment$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19419a;

        static {
            int[] iArr = new int[PopupState.values().length];
            f19419a = iArr;
            try {
                iArr[PopupState.IMPRN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private void p(boolean z) {
        FragmentManager fragmentManager;
        e eVar = this.h;
        if (eVar == null) {
            if (j.o().a(getActivity())) {
                finish();
                return;
            }
            FragmentManager fragmentManager2 = getFragmentManager();
            if (fragmentManager2 != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074uf", "0");
                fragmentManager2.beginTransaction().remove(this).commitAllowingStateLoss();
                return;
            }
            return;
        }
        int i = eVar.i();
        if (i != 0) {
            if ((i == 4 || i == 8 || i == 10) && z && (fragmentManager = getFragmentManager()) != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074uf", "0");
                fragmentManager.beginTransaction().remove(this).commitAllowingStateLoss();
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074ug", "0");
            finish();
        }
        if (j.o().a(getActivity())) {
            finish();
        }
    }

    private boolean q(Bundle bundle, Bundle bundle2) {
        if (bundle != null) {
            return true;
        }
        return false;
    }

    private void r(final Fragment fragment) {
        if (fragment != null) {
            final Lifecycle lifecycle = fragment.getLifecycle();
            lifecycle.a(new f() { // from class: com.xunmeng.pinduoduo.popup.fragment.UniPopupFragment.2
                @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                void onCreate() {
                    UniPopupFragment.this.k.getPopupSession().c().a("RENDER_CONTAINER_CREATE");
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_START)
                void onStart() {
                    View view;
                    Fragment fragment2 = fragment;
                    if (!(fragment2 instanceof com.xunmeng.pinduoduo.popup.highlayer.c) && (view = fragment2.getView()) != null) {
                        view.setBackgroundColor(0);
                    }
                    lifecycle.b(this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(String str, JSONObject jSONObject) {
        ((com.xunmeng.pinduoduo.popup.highlayer.c) this.i).b(str, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.h
    public void b(final String str, final JSONObject jSONObject) {
        BaseFragment baseFragment = this.i;
        if (baseFragment instanceof com.xunmeng.pinduoduo.base.a.a) {
            AMNotification.get().sendNotification(((com.xunmeng.pinduoduo.base.a.a) this.i).c().p(), str, jSONObject);
        } else if (baseFragment instanceof com.xunmeng.pinduoduo.lego.service.a.a) {
            ((com.xunmeng.pinduoduo.lego.service.a.a) baseFragment).M(str, jSONObject);
        } else if (baseFragment instanceof com.xunmeng.pinduoduo.popup.highlayer.c) {
            com.xunmeng.pinduoduo.operation.a.b.a().post("UniPopupFragment#sendNotification", new Runnable(this, str, jSONObject) { // from class: com.xunmeng.pinduoduo.popup.fragment.b

                /* renamed from: a  reason: collision with root package name */
                private final UniPopupFragment f19421a;
                private final String b;
                private final JSONObject c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19421a.a(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19421a = this;
                    this.b = str;
                    this.c = jSONObject;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.h
    public Page c() {
        BaseFragment baseFragment = this.i;
        if (baseFragment instanceof com.xunmeng.pinduoduo.base.a.a) {
            return ((com.xunmeng.pinduoduo.base.a.a) baseFragment).c();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        if (this.h == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074tv", "0");
            return false;
        } else if (j.o().b(this.k)) {
            return this.j.onBackPressed();
        } else {
            return this.i.onBackPressed();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (bundle != null) {
            bundle.remove("android:support:fragments");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074sE", "0");
        }
        super.onCreate(bundle);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074sF", "0");
        if (o.e.k() > 0) {
            return;
        }
        Bundle arguments = getArguments();
        e h = e.h(getArguments());
        this.h = h;
        if (h != null) {
            this.j = j.c().k(this.h.u());
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074sP\u0005\u0007%s", "0", this.j);
        if (q(bundle, arguments)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074sQ", "0");
            p(true);
            return;
        }
        com.xunmeng.pinduoduo.popup.base.c cVar = this.j;
        if (cVar != null && cVar.getPopupState() == PopupState.LOADING) {
            PopupEntity popupEntity = this.j.getPopupEntity();
            this.k = popupEntity;
            popupEntity.getPopupSession().c().a("TEMPLATE_CONTAINER_CREATE");
            this.j.addTemplateListener(new l() { // from class: com.xunmeng.pinduoduo.popup.fragment.UniPopupFragment.1
                @Override // com.xunmeng.pinduoduo.popup.template.base.l
                public void d(com.xunmeng.pinduoduo.popup.base.c cVar2, boolean z, int i) {
                    FragmentActivity activity;
                    UniPopupFragment.this.o();
                    if (i == 3 && com.xunmeng.pinduoduo.popup.constant.a.f(cVar2.getPopupEntity()) && (activity = UniPopupFragment.this.getActivity()) != null) {
                        activity.overridePendingTransition(R.anim.pdd_res_0x7f010008, R.anim.pdd_res_0x7f010009);
                    }
                }

                @Override // com.xunmeng.pinduoduo.popup.template.base.l
                public void g(com.xunmeng.pinduoduo.popup.base.c cVar2, PopupState popupState, PopupState popupState2) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass3.f19419a, popupState2.ordinal()) == 1 && UniPopupFragment.this.m != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(UniPopupFragment.this.m, 0);
                    }
                }

                @Override // com.xunmeng.pinduoduo.popup.template.base.l
                public void f(com.xunmeng.pinduoduo.popup.base.c cVar2, int i, String str) {
                    m.d(this, cVar2, i, str);
                }

                @Override // com.xunmeng.pinduoduo.popup.template.base.l
                public void i(com.xunmeng.pinduoduo.popup.base.c cVar2, String str, String str2) {
                    m.h(this, cVar2, str, str2);
                }

                @Override // com.xunmeng.pinduoduo.popup.template.base.l
                public void h(com.xunmeng.pinduoduo.popup.base.c cVar2) {
                    m.f(this, cVar2);
                }

                @Override // com.xunmeng.pinduoduo.popup.template.base.l
                public void b(com.xunmeng.pinduoduo.popup.base.c cVar2, ForwardModel forwardModel) {
                    m.a(this, cVar2, forwardModel);
                }

                @Override // com.xunmeng.pinduoduo.popup.template.base.l
                public void c(com.xunmeng.pinduoduo.popup.base.c cVar2, int i) {
                    m.b(this, cVar2, i);
                }

                @Override // com.xunmeng.pinduoduo.popup.template.base.l
                public void e(com.xunmeng.pinduoduo.popup.base.c cVar2, boolean z) {
                    m.c(this, cVar2, z);
                }
            });
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074sR", "0");
        o();
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074sS", "0");
        if (this.j == null) {
            return new View(getContext());
        }
        View view = this.l;
        if (view != null) {
            return view;
        }
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c08e3, (ViewGroup) null);
        this.l = inflate;
        View findViewById = inflate.findViewById(R.id.pdd_res_0x7f091c8c);
        this.m = findViewById;
        if (this.j.getPopupState() == PopupState.IMPRN) {
            i = 0;
        } else {
            i = 4;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, i);
        return this.l;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.aimi.android.common.interfaces.c
    public Map<String, String> getPageContext() {
        FragmentActivity activity = getActivity();
        com.xunmeng.pinduoduo.popup.base.c cVar = this.j;
        if (cVar != null) {
            return cVar.getHostPageContext();
        }
        if (!j.o().a(activity) && getParentFragment() == null && (activity instanceof com.aimi.android.common.interfaces.c)) {
            return ((com.aimi.android.common.interfaces.c) activity).getPageContext();
        }
        return super.getPageContext();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean isReusePageContext() {
        return j.o().a(getActivity());
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074tE", "0");
        com.xunmeng.pinduoduo.popup.base.c cVar = this.j;
        if (cVar != null && cVar.getPopupState() != PopupState.DISMISSED && this.j.getParentTemplate() == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074tF", "0");
            this.j.dismiss(-12);
        }
        com.xunmeng.pinduoduo.popup.base.c cVar2 = this.j;
        if (cVar2 != null && cVar2.getPopupState() != PopupState.DISMISSED && this.j.getParentTemplate() != null && com.xunmeng.pinduoduo.popup.constant.a.f(this.j.getPopupEntity())) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074tF", "0");
            this.j.dismiss(-12);
        }
        this.j = null;
        if (this.i != null) {
            getChildFragmentManager().beginTransaction().remove(this.i).commitAllowingStateLoss();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074tw", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074tt", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ts", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        int h = n.h(getContext(), com.aimi.android.common.build.a.b);
        if (bundle != null) {
            bundle.putInt("create_pid", h);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074u3\u0005\u0007%s", "0", Integer.valueOf(h));
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074tr", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074tu", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074sT", "0");
        com.xunmeng.pinduoduo.popup.base.c cVar = this.j;
        if (cVar == null) {
            return;
        }
        BaseFragment baseFragment = this.i;
        if (baseFragment != null) {
            r(baseFragment);
            return;
        }
        BaseFragment a2 = c.a(this.h, cVar, this);
        this.i = a2;
        if (a2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074sU", "0");
            this.j.dismissWithError(630603, "the given url might be by error, or not in route list");
            o();
            return;
        }
        if (j.o().b(this.j.getPopupEntity())) {
            a aVar = new a(this.j, this, this.n);
            this.j.setTemplateDelegate(aVar);
            if (this.j.isShowingLoadingUi()) {
                aVar.b();
            }
        }
        r(this.i);
        try {
            getChildFragmentManager().beginTransaction().add(R.id.pdd_res_0x7f091c8c, this.i).commitNowAllowingStateLoss();
        } catch (Exception e) {
            com.xunmeng.pinduoduo.popup.base.f.b("UniPopup.UniPopupFragment", e, this.j.getPopupEntity());
        }
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ue\u0005\u0007%s", "0", Boolean.valueOf(z));
        BaseFragment baseFragment = this.i;
        if (baseFragment != null) {
            baseFragment.setUserVisibleHint(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean supportPopup() {
        return false;
    }
}
