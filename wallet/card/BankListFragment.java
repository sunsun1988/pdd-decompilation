package com.xunmeng.pinduoduo.wallet.card;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.EventTrackInfo;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ai;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment;
import com.xunmeng.pinduoduo.wallet.common.card.n;
import com.xunmeng.pinduoduo.wallet.common.fastbind.FastBindHandler;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.util.n;
import com.xunmeng.pinduoduo.wallet.common.widget.k;
import com.xunmeng.pinduoduo.wallet.s;
import com.xunmeng.pinduoduo.wallet.u;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class BankListFragment extends WalletBaseFragment implements com.xunmeng.pinduoduo.wallet.common.fastbind.d {
    private ImpressionTracker n;
    private RecyclerView o;
    private b p;
    @EventTrackInfo(key = "page_name", value = "cards_list")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "78114")
    private String pageSn;
    private ai q;
    private Object t;
    private String v;
    private final s r = new s();
    private final u s = new u(this);
    private final FastBindHandler u = new FastBindHandler();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e() {
        x(false);
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean z = false;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075BJ\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2));
        if (this.u.onActivityResult(i, i2, intent)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Cr", "0");
            return;
        }
        if (i2 == -1 && intent != null && i == 2) {
            z = true;
        }
        x(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(final boolean z) {
        Logger.logI("DDPay.BankListFragment", "[requestListInfo] from bind card: " + z, "0");
        loadingWithDelay(com.pushsdk.a.d);
        HttpCall.cancel(this.t);
        final String str = StringUtil.get36UUID();
        this.t = str;
        this.s.a(str, this.v, new com.xunmeng.pinduoduo.wallet.common.network.a<com.xunmeng.pinduoduo.wallet.a.c>() { // from class: com.xunmeng.pinduoduo.wallet.card.BankListFragment.1
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: d */
            public void onResponseErrorWithAction(int i, HttpError httpError, com.xunmeng.pinduoduo.wallet.a.c cVar, Action action) {
                Context context = BankListFragment.this.getContext();
                if (context != null && BankListFragment.this.isAdded()) {
                    if (!q.a(str, BankListFragment.this.t)) {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00075Av", "0");
                        return;
                    }
                    BankListFragment.this.hideLoading();
                    BankListFragment.this.showErrorStateView(i);
                    n.d(context, i, httpError);
                    return;
                }
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075Au", "0");
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: e */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.wallet.a.c cVar) {
                String str2;
                if (!BankListFragment.this.isAdded()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075Au", "0");
                } else if (!q.a(str, BankListFragment.this.t)) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075Av", "0");
                } else if (cVar == null) {
                    onResponseErrorWithAction(0, null, null, null);
                } else {
                    int i2 = BankListFragment.this.r.c;
                    BankListFragment.this.r.d(cVar);
                    BankListFragment.this.hideLoading();
                    BankListFragment.this.dismissErrorStateView();
                    BankListFragment.this.setPayPasswordStatus(cVar.e);
                    if (BankListFragment.this.o != null) {
                        BankListFragment.this.o.setVisibility(0);
                    }
                    IEventTrack.Builder pageElSn = ITracker.event().with(BankListFragment.this).impr().pageElSn(4016924);
                    if (!BankListFragment.this.hasSetPassword()) {
                        str2 = "0";
                    } else {
                        str2 = "1";
                    }
                    pageElSn.append("password_set", str2).track();
                    if (BankListFragment.this.p != null) {
                        BankListFragment.this.p.b(cVar);
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075B4\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i2), Boolean.valueOf(z));
                    if (z) {
                        k.a(BankListFragment.this.getActivity(), R.string.wallet_common_addcard_suc);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.a, com.xunmeng.pinduoduo.wallet.common.network.i
            public void onFailure(Exception exc) {
                if (!BankListFragment.this.isAdded()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075Au", "0");
                } else if (!q.a(str, BankListFragment.this.t)) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075Av", "0");
                } else {
                    BankListFragment.this.hideLoading();
                    BankListFragment.this.showErrorStateView(-1);
                }
            }
        });
    }

    private void y(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075B6", "0");
        loadingWithDelay(com.pushsdk.a.d);
        this.s.j(str, new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.card.BankListFragment.2
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: b */
            public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ap", "0");
                BankListFragment.this.hideLoading();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                String str2;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075AC", "0");
                BankListFragment.this.hideLoading();
                if (jSONObject != null) {
                    str2 = jSONObject.optString("bind_id");
                } else {
                    str2 = null;
                }
                if (!TextUtils.isEmpty(str2)) {
                    BankListFragment.this.x(true);
                }
            }
        });
    }

    public void a(com.xunmeng.pinduoduo.wallet.common.card.entity.c cVar) {
        if (f.c(this, this.r)) {
            return;
        }
        n.a A = com.xunmeng.pinduoduo.wallet.common.fastbind.a.l(com.xunmeng.pinduoduo.wallet.common.util.n.a()).h(1001).j(cVar.l).k(cVar.m).w(true).p(this.r.b).z(false).A(this);
        if (cVar instanceof com.xunmeng.pinduoduo.wallet.a.a) {
            A.v(((com.xunmeng.pinduoduo.wallet.a.a) cVar).d);
        }
        this.u.registerAndForward(getContext(), A.B(), this);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.fastbind.d
    public void b(String str, int i) {
        if (i == 0) {
            y(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.fastbind.d
    public void c(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar) {
        if (!TextUtils.isEmpty(eVar.bindId)) {
            x(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075CY", "0");
        super.onRetry();
        x(false);
    }

    private void w(View view) {
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).setBackgroundColor(R.color.pdd_res_0x7f060086);
        }
        initPddTitleBar((PddTitleBar) view.findViewById(R.id.pdd_res_0x7f091656), ImString.get(R.string.app_wallet_mine_bank_card));
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09132f);
        this.o = recyclerView;
        if (recyclerView != null) {
            b bVar = new b(this);
            this.p = bVar;
            this.o.setAdapter(bVar);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
            gridLayoutManager.setSpanSizeLookup(this.p.c());
            this.o.setLayoutManager(gridLayoutManager);
            this.o.setItemAnimator(null);
            this.o.addItemDecoration(this.p.d());
        }
        RecyclerView recyclerView2 = this.o;
        b bVar2 = this.p;
        this.n = new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView2, bVar2, bVar2));
        JSONObject g = com.xunmeng.pinduoduo.wallet.common.util.n.g(this);
        if (g != null) {
            this.v = g.optString("wormhole_ext_map");
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00075Ax", "0");
        finish();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c06e8, viewGroup, false);
        w(inflate);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ai aiVar = new ai(this, new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.card.a

            /* renamed from: a  reason: collision with root package name */
            private final BankListFragment f25307a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25307a.e();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25307a = this;
            }
        });
        this.q = aiVar;
        aiVar.b();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        getLifecycle().a(this.u);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        super.onBecomeVisible(z);
        ImpressionTracker impressionTracker = this.n;
        if (impressionTracker != null) {
            if (z) {
                impressionTracker.startTracking();
            } else {
                impressionTracker.stopTracking();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        HttpCall.cancel(this.t);
        ImpressionTracker impressionTracker = this.n;
        if (impressionTracker != null) {
            impressionTracker.finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        super.onReceive(message0);
        ai aiVar = this.q;
        if (aiVar != null) {
            aiVar.a(message0);
        }
    }

    public s d() {
        return this.r;
    }
}
