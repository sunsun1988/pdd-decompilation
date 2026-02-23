package com.xunmeng.pinduoduo.order;

import android.app.Activity;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.auth.b;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.aimi.android.common.stat.ManualPV;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.android.efix.a;
import com.android.efix.d;
import com.xunmeng.android_ui.smart_list.SmartListDelegateAdapter;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView;
import com.xunmeng.pinduoduo.app_comment_api.service.ICommentService;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.cache.DiskCache;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.bolts.j;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.order.entity.OrderItem;
import com.xunmeng.pinduoduo.order.entity.OrderViewModel;
import com.xunmeng.pinduoduo.order.entity.c;
import com.xunmeng.pinduoduo.order.entity.k;
import com.xunmeng.pinduoduo.order.entity.p;
import com.xunmeng.pinduoduo.order.entity.q;
import com.xunmeng.pinduoduo.order.entity.t;
import com.xunmeng.pinduoduo.order.entity.u;
import com.xunmeng.pinduoduo.order.g.c;
import com.xunmeng.pinduoduo.order.utils.ab;
import com.xunmeng.pinduoduo.order.utils.ae;
import com.xunmeng.pinduoduo.order.utils.w;
import com.xunmeng.pinduoduo.order.view.e;
import com.xunmeng.pinduoduo.pay_core.PayResultInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.page_time.g;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@ManualPV
/* loaded from: classes5.dex */
public class OrderCategoryFragment extends OrderFragment implements BaseLoadingListAdapter.OnBindListener, BaseLoadingListAdapter.OnLoadMoreListener, ProductListView.OnRefreshListener, e {

    /* renamed from: a  reason: collision with root package name */
    public static a f18625a;
    private ProductListView V;
    private View W;
    private ImpressionTracker X;
    private c Y;
    private boolean Z;
    private int aa;
    private boolean ac;
    private boolean ad;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public int b = com.xunmeng.pinduoduo.order.utils.a.ao();
    public boolean h = false;
    private boolean ab = false;

    private void ae(View view) {
        if (d.c(new Object[]{view}, this, f18625a, false, 10182).f1422a) {
            return;
        }
        this.V = (ProductListView) view.findViewById(R.id.pdd_res_0x7f09126e);
        this.W = view.findViewById(R.id.pdd_res_0x7f090856);
        af();
    }

    private void af() {
        if (d.c(new Object[0], this, f18625a, false, 10186).f1422a) {
            return;
        }
        if (this.J == null) {
            this.J = new com.xunmeng.pinduoduo.order.a.a(this, false, this.V, this.K);
        }
        com.xunmeng.pinduoduo.order.a.a aVar = this.J;
        aVar.setCurrentChildRecyclerView(null);
        aVar.setPreLoading(true);
        aVar.setOnBindListener(this);
        aVar.setOnLoadMoreListener(this);
        aVar.e = this.K;
        aVar.f = this.aa;
        ProductListView productListView = this.V;
        if (productListView == null) {
            return;
        }
        ((ParentProductListView) productListView).initLayoutManager(getContext());
        this.V.addItemDecoration(new com.xunmeng.pinduoduo.order.b.a());
        this.V.setAdapter(aVar);
        this.V.setOnRefreshListener(this);
        this.V.setItemAnimator(null);
        this.V.setFocusableInTouchMode(false);
        this.V.requestFocus();
        this.X = new ImpressionTracker(new RecyclerViewTrackableManager(this.V, aVar, aVar));
        View view = this.W;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.OrderCategoryFragment.2

                /* renamed from: a  reason: collision with root package name */
                public static a f18627a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (!d.c(new Object[]{view2}, this, f18627a, false, 10131).f1422a && OrderCategoryFragment.this.isAdded()) {
                        OrderCategoryFragment.this.V.scrollToPosition(0);
                    }
                }
            });
        }
    }

    private void ag() {
        if (!d.c(new Object[0], this, f18625a, false, 10198).f1422a && b.K()) {
            showLoading(com.pushsdk.a.d, new String[0]);
            this.Z = false;
            this.ad = false;
            this.d = false;
            ProductListView productListView = this.V;
            if (productListView != null) {
                productListView.setPullRefreshEnabled(false);
            }
            this.ab = false;
            this.Y.J("0", this.b, this.K, R().f18724a);
            if (this.K == 4) {
                l();
            } else {
                this.Y.L(this.K, t_());
            }
        }
    }

    private void ah() {
        if (!d.c(new Object[0], this, f18625a, false, 10210).f1422a && !this.ad) {
            if ((this.ac || this.d) && !this.ab && this.J != null && this.J.q != null) {
                this.J.q.refresh();
                this.ac = false;
                this.ab = true;
                EventTrackSafetyUtils.with(getContext()).pageElSn(5335684).impr().track();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ai(k kVar) {
        boolean z;
        boolean z2 = true;
        if (d.c(new Object[]{kVar}, this, f18625a, false, 10215).f1422a || !isAdded()) {
            return;
        }
        ab.a(getContext(), ImString.get(R.string.app_order_im_err_no_network));
        p(-1, kVar, 1);
        long a2 = w.a();
        if (kVar != null && kVar.f18763a > 0 && System.currentTimeMillis() - (kVar.f18763a * 1000) > a2) {
            z = true;
        } else {
            z = false;
        }
        if (kVar != null && !z) {
            z2 = false;
        }
        if (z2) {
            showErrorStateView(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String aj(int i) {
        com.android.efix.e c = d.c(new Object[]{new Integer(i)}, this, f18625a, false, 10218);
        if (c.f1422a) {
            return (String) c.b;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && ((OrderViewModel) ViewModelProviders.of(activity).get(OrderViewModel.class)).c()) {
            return "order_cache?type=" + i + "&pdduid=" + b.g() + "&type=2";
        }
        return "order_cache?type=" + i + "&pdduid=" + b.g();
    }

    private void ak(final k kVar) {
        if (d.c(new Object[]{kVar}, this, f18625a, false, 10222).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.Order, "OrderCategoryFragment#cacheOrderFromDisk", new Callable<Void>() { // from class: com.xunmeng.pinduoduo.order.OrderCategoryFragment.4

            /* renamed from: a  reason: collision with root package name */
            public static a f18629a;

            @Override // java.util.concurrent.Callable
            /* renamed from: d */
            public Void call() {
                com.android.efix.e c = d.c(new Object[0], this, f18629a, false, 10133);
                if (c.f1422a) {
                    return (Void) c.b;
                }
                OrderCategoryFragment orderCategoryFragment = OrderCategoryFragment.this;
                com.aimi.android.common.util.c.f1119a.put(MD5Utils.digest(orderCategoryFragment.aj(orderCategoryFragment.K)), JSONFormatUtils.toJson(kVar));
                return null;
            }
        });
    }

    private void al() {
        if (d.c(new Object[0], this, f18625a, false, 10226).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.Order, "OrderCategoryFragment#loadOrderFromDisk", new Callable<k>() { // from class: com.xunmeng.pinduoduo.order.OrderCategoryFragment.6

            /* renamed from: a  reason: collision with root package name */
            public static a f18630a;

            @Override // java.util.concurrent.Callable
            /* renamed from: c */
            public k call() {
                com.android.efix.e c = d.c(new Object[0], this, f18630a, false, 10134);
                if (c.f1422a) {
                    return (k) c.b;
                }
                DiskCache diskCache = com.aimi.android.common.util.c.f1119a;
                OrderCategoryFragment orderCategoryFragment = OrderCategoryFragment.this;
                return (k) JSONFormatUtils.fromJson(diskCache.get(MD5Utils.digest(orderCategoryFragment.aj(orderCategoryFragment.K))), k.class);
            }
        }).g("OrderCategoryFragment#processCachedOrderResult", new j<k, Void>() { // from class: com.xunmeng.pinduoduo.order.OrderCategoryFragment.5
            public static a b;

            @Override // com.xunmeng.pinduoduo.bolts.j
            /* renamed from: d */
            public Void a(com.xunmeng.pinduoduo.bolts.b<k> bVar) {
                com.android.efix.e c = d.c(new Object[]{bVar}, this, b, false, 10135);
                if (c.f1422a) {
                    return (Void) c.b;
                }
                OrderCategoryFragment.this.ai(bVar.l());
                return null;
            }
        });
    }

    private void am(final String str, final int i) {
        if (!d.c(new Object[]{str, new Integer(i)}, this, f18625a, false, 10250).f1422a && !TextUtils.isEmpty(str) && isAdded()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074go", "0");
            HttpCall.get().method("get").tag(requestTag()).url(com.xunmeng.pinduoduo.order.utils.a.I(str)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<OrderItem>() { // from class: com.xunmeng.pinduoduo.order.OrderCategoryFragment.8

                /* renamed from: a  reason: collision with root package name */
                public static a f18631a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: e */
                public void onResponseSuccess(int i2, OrderItem orderItem) {
                    if (!d.c(new Object[]{new Integer(i2), orderItem}, this, f18631a, false, 10138).f1422a && orderItem != null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074f1", "0");
                        if (orderItem.h == 2 && !TextUtils.isEmpty(orderItem.k)) {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00074fi", "0");
                            OrderCategoryFragment.this.P();
                            OrderCategoryFragment.this.Y.i(str);
                            ae.c(OrderCategoryFragment.this.getActivity(), orderItem);
                            return;
                        }
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00074fD", "0");
                        OrderCategoryFragment.this.w(str, i);
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (d.c(new Object[]{exc}, this, f18631a, false, 10139).f1422a) {
                        return;
                    }
                    Logger.e("OrderCategoryFragment", "[onFailure:636]: ", exc);
                    OrderCategoryFragment.this.w(str, i);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i2, HttpError httpError) {
                    if (d.c(new Object[]{new Integer(i2), httpError}, this, f18631a, false, 10141).f1422a) {
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074fU\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i2), String.valueOf(httpError));
                    OrderCategoryFragment.this.w(str, i);
                }
            }).build().execute();
        }
    }

    public void A() {
        SmartListDelegateAdapter smartListDelegateAdapter;
        if (d.c(new Object[0], this, f18625a, false, 10280).f1422a) {
            return;
        }
        ProductListView productListView = this.V;
        int computeVerticalScrollOffset = productListView != null ? productListView.computeVerticalScrollOffset() : 0;
        Map<String, String> hashMap = new HashMap<>();
        if (this.J != null && (smartListDelegateAdapter = this.J.q) != null) {
            hashMap = smartListDelegateAdapter.getBottomRecEpvBackExtra();
        }
        if (this.K == 0) {
            NewEventTrackerUtils.with(getContext()).pageElSn(99661).appendSafely("scroll_y", (Object) Integer.valueOf(computeVerticalScrollOffset)).append(hashMap).click().track();
        } else if (this.K == 1) {
            NewEventTrackerUtils.with(getContext()).pageElSn(99660).appendSafely("scroll_y", (Object) Integer.valueOf(computeVerticalScrollOffset)).append(hashMap).click().track();
        } else if (this.K == 5) {
            NewEventTrackerUtils.with(getContext()).pageElSn(99659).appendSafely("scroll_y", (Object) Integer.valueOf(computeVerticalScrollOffset)).append(hashMap).click().track();
        } else if (this.K == 2) {
            NewEventTrackerUtils.with(getContext()).pageElSn(99658).appendSafely("scroll_y", (Object) Integer.valueOf(computeVerticalScrollOffset)).append(hashMap).click().track();
        } else if (this.K == 3) {
            NewEventTrackerUtils.with(getContext()).pageElSn(99657).appendSafely("scroll_y", (Object) Integer.valueOf(computeVerticalScrollOffset)).append(hashMap).click().track();
        } else if (this.K == 4) {
            NewEventTrackerUtils.with(getContext()).pageElSn(99656).appendSafely("scroll_y", (Object) Integer.valueOf(computeVerticalScrollOffset)).append(hashMap).click().track();
        }
    }

    public void B() {
        FragmentActivity activity;
        if (!d.c(new Object[0], this, f18625a, false, 10286).f1422a && (activity = getActivity()) != null) {
            final OrderViewModel orderViewModel = (OrderViewModel) ViewModelProviders.of(activity).get(OrderViewModel.class);
            final String e = orderViewModel.e();
            if (!TextUtils.isEmpty(e) && this.J != null && this.V != null) {
                ThreadPool.getInstance().uiTaskWithView(this.V, ThreadBiz.Order, "OrderCategoryFragment#jump2Order", new Runnable() { // from class: com.xunmeng.pinduoduo.order.OrderCategoryFragment.9

                    /* renamed from: a  reason: collision with root package name */
                    public static a f18632a;

                    @Override // java.lang.Runnable
                    public void run() {
                        int i = 0;
                        if (d.c(new Object[0], this, f18632a, false, 10137).f1422a) {
                            return;
                        }
                        if (OrderCategoryFragment.this.J != null) {
                            i = OrderCategoryFragment.this.J.I(e);
                            orderViewModel.d(com.pushsdk.a.d);
                        }
                        if (i != -1) {
                            ((ParentProductListView) OrderCategoryFragment.this.V).notifyScrollToPosition(i);
                        }
                    }
                });
            }
        }
    }

    public void D() {
        if (!d.c(new Object[0], this, f18625a, false, 10289).f1422a && this.J != null) {
            this.J.W();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public MvpBasePresenter createPresenter() {
        com.android.efix.e c = d.c(new Object[0], this, f18625a, false, 10176);
        if (c.f1422a) {
            return (MvpBasePresenter) c.b;
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        c cVar = new c(this, arguments);
        this.Y = cVar;
        return cVar;
    }

    @Override // com.xunmeng.pinduoduo.order.OrderFragment, com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener
    public JSONObject getExtraHttpParams() {
        com.android.efix.e c = d.c(new Object[0], this, f18625a, false, 10271);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        JSONObject jSONObject = new JSONObject();
        if (this.J != null) {
            return this.J.Q();
        }
        return jSONObject;
    }

    @Override // com.xunmeng.pinduoduo.order.OrderFragment, com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener
    public void goTopViewVisible(boolean z) {
        View view;
        int i = 0;
        if (!d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f18625a, false, 10264).f1422a && (view = this.W) != null) {
            if (!z) {
                i = 8;
            }
            l.T(view, i);
        }
    }

    public List<OrderItem> i() {
        int i;
        int i2;
        com.android.efix.e c = d.c(new Object[0], this, f18625a, false, 10189);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (t_() && this.V != null && this.J != null) {
            RecyclerView.LayoutManager layoutManager = this.V.getLayoutManager();
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int[] iArr = new int[staggeredGridLayoutManager.getSpanCount()];
                int[] t = staggeredGridLayoutManager.t(iArr);
                if (t.length > 0) {
                    i = l.b(t, 0);
                } else {
                    i = -1;
                }
                int[] v = staggeredGridLayoutManager.v(iArr);
                if (v.length > 0) {
                    i2 = l.b(v, 0);
                } else {
                    i2 = -1;
                }
                if (i != -1 && i2 != -1) {
                    return this.J.Y(i, i2);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate;
        String str;
        com.android.efix.e c = d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, f18625a, false, 10177);
        if (c.f1422a) {
            return (View) c.b;
        }
        if (this.rootView != null) {
            return this.rootView;
        }
        if (com.xunmeng.pinduoduo.order.utils.c.q() && !com.xunmeng.pinduoduo.order.f.a.f18787a.isEmpty()) {
            com.xunmeng.pinduoduo.order.f.a poll = com.xunmeng.pinduoduo.order.f.a.f18787a.poll();
            if (poll != null) {
                str = poll.d;
            } else {
                str = com.pushsdk.a.d;
            }
            inflate = com.xunmeng.pinduoduo.order.f.b.c(requireContext(), str, -1, -1);
            HashMap hashMap = new HashMap(4);
            if (inflate == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074fO", "0");
                l.I(hashMap, "sync_view", "0");
                g.d(getActivity()).i(hashMap);
                g.d(getActivity()).y("initViews01");
                inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c03a0, viewGroup, false);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074gl", "0");
                l.I(hashMap, "sync_view", "1");
                g.d(getActivity()).i(hashMap);
                g.d(getActivity()).y("initView02");
            }
        } else {
            inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c03a0, viewGroup, false);
        }
        ae(inflate);
        return inflate;
    }

    public void l() {
        if (!d.c(new Object[0], this, f18625a, false, 10200).f1422a && this.K == 4) {
            this.Y.N();
        }
    }

    public void m() {
        if (!d.c(new Object[0], this, f18625a, false, 10202).f1422a && this.K == 3 && !com.xunmeng.pinduoduo.order.utils.a.a()) {
            if (this.J != null && this.J.isFirstPageLoaded()) {
                this.Y.R();
            } else {
                t(null);
            }
        }
    }

    public void n() {
        if (!d.c(new Object[0], this, f18625a, false, 10204).f1422a && this.K != 4) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Order).postDelayed("OrderCategoryFragment#onReceive", new Runnable() { // from class: com.xunmeng.pinduoduo.order.OrderCategoryFragment.3

                /* renamed from: a  reason: collision with root package name */
                public static a f18628a;

                @Override // java.lang.Runnable
                public void run() {
                    if (d.c(new Object[0], this, f18628a, false, 10132).f1422a) {
                        return;
                    }
                    Logger.logI("OrderCategoryFragment", "getQueryTabElement orderType: " + OrderCategoryFragment.this.K, "0");
                    OrderCategoryFragment.this.Y.L(OrderCategoryFragment.this.K, OrderCategoryFragment.this.t_());
                }
            }, 500L);
        }
    }

    public void o() {
        if (!d.c(new Object[0], this, f18625a, false, 10207).f1422a && this.K == 4) {
            this.Y.Q();
        }
    }

    @Override // com.xunmeng.pinduoduo.order.OrderFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (d.c(new Object[]{bundle}, this, f18625a, false, 10191).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        if (this.L) {
            ag();
            S(false);
        } else if (this.Z) {
        } else {
            ag();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, f18625a, false, 10262).f1422a) {
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i == 3) {
            l();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        if (d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f18625a, false, 10208).f1422a) {
            return;
        }
        super.onBecomeVisible(z);
        if (z) {
            ah();
            A();
            if (com.xunmeng.pinduoduo.order.utils.a.n() && this.K == 4 && !this.g) {
                this.g = true;
                this.Y.S();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z, VisibleType visibleType) {
        if (d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), visibleType}, this, f18625a, false, 10255).f1422a) {
            return;
        }
        super.onBecomeVisible(z, visibleType);
        ImpressionTracker impressionTracker = this.X;
        if (impressionTracker != null) {
            if (z) {
                impressionTracker.startTracking();
            } else {
                impressionTracker.stopTracking();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
        View view;
        int i2 = 0;
        if (!d.c(new Object[]{adapter, new Integer(i)}, this, f18625a, false, 10244).f1422a && (view = this.W) != null) {
            if (i < 10) {
                i2 = 8;
            }
            l.T(view, i2);
        }
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (d.c(new Object[]{configuration}, this, f18625a, false, 10268).f1422a) {
            return;
        }
        super.onConfigurationChanged(configuration);
        if (this.J != null) {
            this.J.notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabChildFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (d.c(new Object[]{bundle}, this, f18625a, false, 10175).f1422a) {
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.K = arguments.getInt("order_type");
            this.aa = arguments.getInt("select_type");
        }
        if (com.xunmeng.pinduoduo.order.utils.c.b()) {
            registerEvent(BotMessageConstants.ORDER_STATUS_CHANGE_NOTIFICATION);
        }
        if (com.xunmeng.pinduoduo.order.utils.c.m()) {
            registerEvent("FullReductionPage");
        }
        if (com.xunmeng.pinduoduo.order.utils.c.n()) {
            registerEvent("orderListBackRefreshLego");
        }
        ((ICommentService) Router.build("route_module_comment_app_v2").getModuleService(ICommentService.class)).preload();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (d.c(new Object[0], this, f18625a, false, 10260).f1422a) {
            return;
        }
        super.onDestroy();
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof OrderListFragment) {
            ((OrderListFragment) parentFragment).d();
        }
        ImpressionTracker impressionTracker = this.X;
        if (impressionTracker != null) {
            impressionTracker.finish();
        }
        if (this.J != null) {
            com.xunmeng.pinduoduo.order.utils.c.x(this.J.x);
            com.xunmeng.pinduoduo.order.utils.c.u(this.J.w);
            com.xunmeng.pinduoduo.order.utils.c.H(this.J.y);
        }
        if (this.J != null && this.J.q != null) {
            this.J.q.finish();
        }
        if (com.xunmeng.pinduoduo.order.utils.c.q()) {
            com.xunmeng.pinduoduo.order.f.b.a();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        if (d.c(new Object[0], this, f18625a, false, 10247).f1422a || this.J == null) {
            return;
        }
        if (this.d) {
            this.J.stopLoadingMore(true);
        } else {
            this.Y.J(this.J.G(), this.b, this.K, R().f18724a);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        if (d.c(new Object[]{new Integer(i)}, this, f18625a, false, 10292).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.onPassivePullRefresh(this, i);
    }

    @Override // com.xunmeng.pinduoduo.order.OrderFragment, com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
        if (d.c(new Object[0], this, f18625a, false, 10246).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074gn", "0");
        if (this.f) {
            this.f = false;
            showLoading(com.pushsdk.a.d, new String[0]);
        }
        this.Z = false;
        this.ad = false;
        this.d = false;
        if (this.J != null) {
            this.J.s = false;
        }
        this.Y.J("0", this.b, this.K, R().f18724a);
        if (this.K == 4) {
            l();
        } else {
            this.Y.L(this.K, t_());
        }
        if (this.J != null && this.J.q != null) {
            this.J.q.refresh();
            EventTrackSafetyUtils.with(getContext()).pageElSn(5335684).impr().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.order.OrderFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (d.c(new Object[]{message0}, this, f18625a, false, 10171).f1422a) {
            return;
        }
        Logger.logI("OrderCategoryFragment", "order list receive message name:" + message0.name + " ,payload: " + message0.payload, "0");
        String str = message0.name;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        char c = 65535;
        switch (l.i(str)) {
            case -827161742:
                if (l.R(str, "OrderListRepaymentNotification")) {
                    c = 1;
                    break;
                }
                break;
            case -775575329:
                if (l.R(str, BotMessageConstants.ORDER_STATUS_CHANGE_NOTIFICATION)) {
                    c = 2;
                    break;
                }
                break;
            case 1584940937:
                if (l.R(str, "orderListBackRefreshLego")) {
                    c = 4;
                    break;
                }
                break;
            case 1744724218:
                if (l.R(str, BotMessageConstants.ORDER_PAY_STATUS)) {
                    c = 0;
                    break;
                }
                break;
            case 1958692147:
                if (l.R(str, "FullReductionPage")) {
                    c = 3;
                    break;
                }
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c == 4) {
                            this.h = true;
                        }
                    } else {
                        Logger.logI("OrderCategoryFragment", "FULL_REDUCTION_PAGE payload：" + message0.payload, "0");
                        n();
                    }
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074fM", "0");
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.Order).postDelayed("OrderCategoryFragment#onReceive", new Runnable() { // from class: com.xunmeng.pinduoduo.order.OrderCategoryFragment.1

                        /* renamed from: a  reason: collision with root package name */
                        public static a f18626a;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (!d.c(new Object[0], this, f18626a, false, 10130).f1422a && OrderCategoryFragment.this.K == 4) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074f2", "0");
                                OrderCategoryFragment.this.l();
                            }
                        }
                    }, 2000L);
                }
            } else {
                M(message0);
            }
        } else {
            Object opt = message0.payload.opt("extra");
            if (!(opt instanceof PayResultInfo)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074f9\u0005\u0007%s", "0", opt);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074fb\u0005\u0007%s", "0", String.valueOf((PayResultInfo) opt));
                if (getParentFragment() instanceof OrderListFragment) {
                    int i = this.K;
                    String at = com.xunmeng.pinduoduo.order.utils.a.at(message0.payload, "orderSn");
                    if (TextUtils.isEmpty(at)) {
                        return;
                    }
                    if (com.xunmeng.pinduoduo.order.utils.c.A()) {
                        am(at, i);
                    } else if ((i == 0 && this.K == 0) || (i == 1 && this.K == 1)) {
                        am(at, i);
                    }
                }
            }
        }
        super.onReceive(message0);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (d.c(new Object[0], this, f18625a, false, 10258).f1422a) {
            return;
        }
        super.onResume();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074h1", "0");
        if (this.h) {
            this.h = false;
            if (this.K != 4) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074h2", "0");
                this.Y.L(this.K, t_());
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        if (d.c(new Object[0], this, f18625a, false, 10248).f1422a) {
            return;
        }
        onPullRefresh();
    }

    @Override // com.xunmeng.pinduoduo.order.view.d
    public void p(int i, k kVar, int i2) {
        String str;
        if (d.c(new Object[]{new Integer(i), kVar, new Integer(i2)}, this, f18625a, false, 10213).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.order.a.a aVar = this.J;
        switch (i2) {
            case 1:
                if (!isAdded()) {
                    return;
                }
                this.Z = true;
                hideLoading();
                dismissErrorStateView();
                ProductListView productListView = this.V;
                if (productListView != null) {
                    productListView.setPullRefreshEnabled(true);
                    this.V.stopRefresh();
                }
                if (kVar != null) {
                    ak(kVar);
                    if (aVar != null) {
                        aVar.z(kVar, true);
                        aVar.setHasMorePage(true);
                        B();
                    }
                    if (kVar.b != null && l.u(kVar.b) < com.xunmeng.pinduoduo.order.utils.a.ap()) {
                        onLoadMore();
                    }
                    if (this.e) {
                        ProductListView productListView2 = this.V;
                        if (productListView2 != null) {
                            productListView2.scrollToPosition(0);
                        }
                        this.e = false;
                        return;
                    }
                    return;
                }
                return;
            case 2:
                if (!isAdded()) {
                    return;
                }
                this.Z = true;
                hideLoading();
                dismissErrorStateView();
                ProductListView productListView3 = this.V;
                if (productListView3 != null) {
                    productListView3.setPullRefreshEnabled(true);
                    this.V.stopRefresh();
                }
                if (kVar != null) {
                    ak(kVar);
                    if (aVar != null) {
                        this.d = true;
                        aVar.z(kVar, true);
                        StringBuilder sb = new StringBuilder();
                        if (kVar.b == null) {
                            str = "order.orders = null ";
                        } else {
                            str = "order.orders.size = 0 ";
                        }
                        sb.append(str);
                        sb.append(com.xunmeng.pinduoduo.order.utils.a.ag(this.K));
                        Logger.logI("OrderCategoryFragment", sb.toString(), "0");
                    }
                    o();
                    onLoadMore();
                    m();
                    return;
                }
                return;
            case 3:
                al();
                return;
            case 4:
                dismissErrorStateView();
                if (aVar != null) {
                    aVar.z(kVar, false);
                    aVar.setHasMorePage(true);
                    aVar.stopLoadingMore(true);
                }
                hideLoading();
                return;
            case 5:
                dismissErrorStateView();
                if (aVar != null) {
                    this.d = true;
                    aVar.z(kVar, false);
                    this.Z = true;
                    onLoadMore();
                    o();
                    aVar.setHasMorePage(true);
                    m();
                }
                hideLoading();
                return;
            case 6:
                ab.a(getContext(), ImString.get(R.string.app_order_im_err_no_network));
                hideLoading();
                if (aVar != null) {
                    aVar.stopLoadingMore(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // com.xunmeng.pinduoduo.order.view.e
    public void q(t tVar) {
        if (!d.c(new Object[]{tVar}, this, f18625a, false, 10228).f1422a && this.J != null) {
            Logger.logI("OrderCategoryFragment", "onTabElement" + this.K, "0");
            this.J.M(tVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.order.view.e
    public void r(q qVar) {
        if (!d.c(new Object[]{qVar}, this, f18625a, false, 10229).f1422a && this.J != null) {
            this.J.N(qVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.order.view.e
    public void s(p pVar) {
        if (!d.c(new Object[]{pVar}, this, f18625a, false, 10232).f1422a && this.J != null) {
            this.J.O(pVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        if (d.c(new Object[0], this, f18625a, false, 10294).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }

    @Override // com.xunmeng.pinduoduo.order.view.e
    public void t(u uVar) {
        if (!d.c(new Object[]{uVar}, this, f18625a, false, 10235).f1422a && this.J != null) {
            this.J.P(uVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        if (d.c(new Object[]{new Integer(i)}, this, f18625a, false, 10291).f1422a) {
            return;
        }
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    @Override // com.xunmeng.pinduoduo.order.view.e
    public void v(c.a aVar) {
        if (d.c(new Object[]{aVar}, this, f18625a, false, 10239).f1422a) {
            return;
        }
        Context context = getContext();
        if ((context instanceof Activity) && aVar != null && aVar.c != null) {
            com.xunmeng.pinduoduo.popup.j.w().b(aVar.c).c("master_community_become_expert_mission").d(JSONFormatUtils.toJson(aVar)).j().r(new com.xunmeng.pinduoduo.popup.highlayer.a.a() { // from class: com.xunmeng.pinduoduo.order.OrderCategoryFragment.7
                public static a b;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                public void a(JSONObject jSONObject) {
                    if (!d.c(new Object[]{jSONObject}, this, b, false, 10136).f1422a && jSONObject != null && jSONObject.optBoolean("need_refresh")) {
                        OrderCategoryFragment.this.onPullRefresh();
                    }
                }
            }).A((Activity) context);
        }
    }

    public void w(String str, int i) {
        if (d.c(new Object[]{str, new Integer(i)}, this, f18625a, false, 10252).f1422a) {
            return;
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof OrderListFragment) {
            OrderListFragment orderListFragment = (OrderListFragment) parentFragment;
            if (orderListFragment.f() == 0) {
                ae.a(getContext(), str, i, null);
                orderListFragment.e(-1);
                return;
            }
            Logger.logE("OrderCategoryFragment", "getOrigin " + orderListFragment.f(), "0");
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074gQ", "0");
    }

    @Override // com.xunmeng.pinduoduo.order.OrderFragment, com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener
    public void onRefreshState(boolean z) {
        if (z) {
            this.ad = true;
        }
    }

    public void k(boolean z) {
        this.ac = z;
    }

    public void z(boolean z) {
        this.ab = z;
    }

    public ProductListView C() {
        return this.V;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
    }

    @Override // com.xunmeng.pinduoduo.order.OrderFragment
    public com.xunmeng.pinduoduo.order.d.c x() {
        return this.Y;
    }

    @Override // com.xunmeng.pinduoduo.order.OrderFragment
    public boolean y() {
        return this.d;
    }
}
