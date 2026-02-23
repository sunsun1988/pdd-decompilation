package com.xunmeng.pinduoduo.order;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.android.efix.a;
import com.android.efix.d;
import com.android.efix.e;
import com.bumptech.glide.load.resource.bitmap.j;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.android_ui.smart_list.SmartListDelegateAdapter;
import com.xunmeng.android_ui.tablayout.TabLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_album_resource.IScreenShotService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.config.GoodsConfig;
import com.xunmeng.pinduoduo.fragment.PDDTabChildFragment;
import com.xunmeng.pinduoduo.fragment.PDDTabFragment;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.order.a.c;
import com.xunmeng.pinduoduo.order.e.b;
import com.xunmeng.pinduoduo.order.entity.OrderItem;
import com.xunmeng.pinduoduo.order.entity.OrderViewModel;
import com.xunmeng.pinduoduo.order.entity.f;
import com.xunmeng.pinduoduo.order.utils.OrderMsgDispatchHandler;
import com.xunmeng.pinduoduo.order.utils.aa;
import com.xunmeng.pinduoduo.order.utils.v;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.secure_interface.IMetaInfoInterface;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.gnl.ViewPressedStateTintUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.page_time.g;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OrderListFragment extends PDDTabFragment implements PddTitleBar.OnTitleBarListener {

    /* renamed from: a  reason: collision with root package name */
    public static a f18634a;
    private OrderMsgDispatchHandler B;
    private IconSVGView C;
    private int D;
    private IScreenShotService G;
    private String J;
    @EventTrackInfo(key = "page_name", value = "my_order")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "10032")
    private String pageSn;
    private String t;
    private View u;
    private int w;
    @EventTrackInfo(key = "type")
    private int currentType = 0;
    private List<String> v = new ArrayList();
    private int x = 0;
    private int y = -1;
    private boolean z = true;
    private boolean A = false;
    public b b = new b();
    public boolean c = com.xunmeng.android_ui.util.a.E();
    private boolean E = false;
    private v F = new v();
    private aa H = new aa();
    private int I = -1;

    private void K() {
        if (d.c(new Object[0], this, f18634a, false, 10217).f1422a || this.ae == null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074g0", "0");
        int count = this.ae.getCount();
        int r = com.xunmeng.pinduoduo.order.utils.a.a.r() + 1;
        if (r >= 3) {
            com.xunmeng.pinduoduo.order.utils.a.a.s(0);
            com.xunmeng.pinduoduo.order.utils.a.a.q(System.currentTimeMillis() + 604800000);
        } else {
            com.xunmeng.pinduoduo.order.utils.a.a.s(r);
            com.xunmeng.pinduoduo.order.utils.a.a.q(System.currentTimeMillis() + 86400000);
        }
        for (int i = 0; i < count; i++) {
            OrderFragment b = ((c) this.ae).b(i);
            if ((b instanceof OrderCategoryFragment) && b.isAdded()) {
                ((OrderCategoryFragment) b).D();
            }
        }
    }

    private void L(String str) {
        if (d.c(new Object[]{str}, this, f18634a, false, 10233).f1422a) {
            return;
        }
        AlertDialogHelper.build(getContext()).title(str).showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.OrderListFragment.9

            /* renamed from: a  reason: collision with root package name */
            public static a f18646a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (d.c(new Object[]{view}, this, f18646a, false, 10151).f1422a) {
                    return;
                }
                NewEventTrackerUtils.with(OrderListFragment.this).pageElSn(1919604).click().track();
            }
        }).confirm(ImString.get(R.string.app_order_re_login_text)).onConfirm(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.OrderListFragment.8

            /* renamed from: a  reason: collision with root package name */
            public static a f18645a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (d.c(new Object[]{view}, this, f18645a, false, 10145).f1422a) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074eT", "0");
                RouterService.getInstance().go(OrderListFragment.this.getContext(), "login.html", null);
                NewEventTrackerUtils.with(OrderListFragment.this).pageElSn(1919605).click().track();
            }
        }).cancel().onCancel(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.OrderListFragment.7

            /* renamed from: a  reason: collision with root package name */
            public static a f18644a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (d.c(new Object[]{view}, this, f18644a, false, 10143).f1422a) {
                    return;
                }
                NewEventTrackerUtils.with(OrderListFragment.this).pageElSn(1919604).click().track();
            }
        }).cancelable(false).show();
        NewEventTrackerUtils.with(this).pageElSn(1919396).impr().track();
    }

    private void M(View view) {
        if (d.c(new Object[]{view}, this, f18634a, false, 10251).f1422a) {
            return;
        }
        this.ad = (ViewPager) view.findViewById(R.id.pdd_res_0x7f091127);
        this.u = view.findViewById(R.id.pdd_res_0x7f091cd9);
        N(view);
        this.ae = new c(getChildFragmentManager(), this.ad, this.I);
        this.ad.setAdapter(this.ae);
        this.ad.addOnPageChangeListener(this);
        this.ad.setOffscreenPageLimit(1);
        this.v.clear();
        this.v.addAll(com.xunmeng.pinduoduo.order.utils.a.ai());
        TabLayout tabLayout = (TabLayout) view.findViewById(R.id.pdd_res_0x7f09160b);
        if (com.xunmeng.pinduoduo.order.utils.a.a()) {
            tabLayout.setTabTextSize(ScreenUtil.dip2px(18.0f));
        }
        tabLayout.setVisibility(0);
        tabLayout.setupWithViewPager(this.ad);
        for (int i = 0; i < l.u(this.v); i++) {
            TabLayout.d tabAt = tabLayout.getTabAt(i);
            if (tabAt != null) {
                tabAt.o((CharSequence) l.y(this.v, i));
            }
        }
        tabLayout.setIndicatorWidthWrapContent(true);
        tabLayout.setTabFakeBold(true);
        TabLayout.d tabAt2 = tabLayout.getTabAt(this.w);
        if (tabAt2 != null) {
            tabAt2.p();
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).updatePageStackTitle(ImString.getStringForAop(this, R.string.app_order_title));
        }
    }

    private void N(View view) {
        if (d.c(new Object[]{view}, this, f18634a, false, 10256).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074gG", "0");
        IconSVGView iconSVGView = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090bd6);
        this.C = iconSVGView;
        Q(iconSVGView);
        IconSVGView iconSVGView2 = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090c02);
        iconSVGView2.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.OrderListFragment.11

            /* renamed from: a  reason: collision with root package name */
            public static a f18637a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (d.c(new Object[]{view2}, this, f18637a, false, 10148).f1422a) {
                    return;
                }
                OrderListFragment.this.onShare(view2);
            }
        });
        iconSVGView2.edit().b("e7c2").g();
        iconSVGView2.setContentDescription(ImString.get(R.string.app_order_iv_forward_search));
        iconSVGView2.setVisibility(0);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074gH", "0");
        IconSVGView iconSVGView3 = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090afc);
        iconSVGView3.setVisibility(0);
        iconSVGView3.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.OrderListFragment.12

            /* renamed from: a  reason: collision with root package name */
            public static a f18638a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (d.c(new Object[]{view2}, this, f18638a, false, 10149).f1422a) {
                    return;
                }
                OrderListFragment.this.onBack(view2);
            }
        });
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        textView.setText(R.string.app_order_toolbar_title);
        if (com.xunmeng.pinduoduo.order.utils.a.a()) {
            textView.setTextSize(1, 20.0f);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074h8", "0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(final IconSVGView iconSVGView, boolean z) {
        if (d.c(new Object[]{iconSVGView, new Byte(z ? (byte) 1 : (byte) 0)}, this, f18634a, false, 10257).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("have_invoice", z);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.get().url(com.xunmeng.pinduoduo.order.utils.a.Z()).tag(requestTag()).method("POST").header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<f>() { // from class: com.xunmeng.pinduoduo.order.OrderListFragment.13

            /* renamed from: a  reason: collision with root package name */
            public static a f18639a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, f fVar) {
                if (!d.c(new Object[]{new Integer(i), fVar}, this, f18639a, false, 10153).f1422a && fVar != null && fVar.f18754a != null && fVar.f18754a.f18755a) {
                    f.a aVar = fVar.f18754a;
                    OrderListFragment.this.P(iconSVGView, aVar.b);
                    OrderListFragment.this.R(aVar.b);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (d.c(new Object[]{exc}, this, f18639a, false, 10154).f1422a) {
                    return;
                }
                Logger.e("Pdd.OrderFragment", "request invoice: ", exc);
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(final IconSVGView iconSVGView, final f.b bVar) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String str;
        if (d.c(new Object[]{iconSVGView, bVar}, this, f18634a, false, 10261).f1422a || bVar == null) {
            return;
        }
        NewEventTrackerUtils.with(getContext()).pageElSn(5975161).impr().track();
        ViewGroup.LayoutParams layoutParams = iconSVGView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        }
        if (com.xunmeng.pinduoduo.order.utils.a.j()) {
            layoutParams.width = ScreenUtil.dip2px(24.0f);
            layoutParams.height = ScreenUtil.dip2px(24.0f);
        }
        marginLayoutParams.setMargins(ScreenUtil.dip2px(10.0f), 0, ScreenUtil.dip2px(17.0f), 0);
        iconSVGView.setPadding(0, 0, 0, 0);
        iconSVGView.setLayoutParams(layoutParams);
        GlideUtils.with(getContext()).load(bVar.b).into(new com.xunmeng.pinduoduo.glide.target.b<View, Drawable>(iconSVGView) { // from class: com.xunmeng.pinduoduo.order.OrderListFragment.14
            public static a b;

            @Override // com.xunmeng.pinduoduo.glide.target.b
            /* renamed from: e */
            public void k(Drawable drawable) {
                if (!d.c(new Object[]{drawable}, this, b, false, 10155).f1422a && drawable != null && (drawable instanceof j)) {
                    Bitmap c = ((j) drawable).c();
                    Bitmap bitmap = null;
                    if (c != null) {
                        bitmap = c.copy(c.getConfig(), c.isMutable());
                    }
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(iconSVGView.getResources(), bitmap);
                    IconSVGView iconSVGView2 = iconSVGView;
                    iconSVGView2.setImageDrawable(ViewPressedStateTintUtil.getPressedStateTintDrawable(iconSVGView2.getContext(), bitmapDrawable, (int) R.color.pdd_res_0x7f0600b4, (int) R.color.pdd_res_0x7f0600b5));
                    if (com.xunmeng.pinduoduo.order.utils.a.j()) {
                        iconSVGView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    }
                }
            }
        });
        if (TextUtils.isEmpty(bVar.c)) {
            str = ImString.get(R.string.app_order_iv_forward_invoice);
        } else {
            str = bVar.c;
        }
        iconSVGView.setContentDescription(str);
        iconSVGView.setVisibility(0);
        iconSVGView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.order.OrderListFragment.2

            /* renamed from: a  reason: collision with root package name */
            public static a f18640a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (d.c(new Object[]{view}, this, f18640a, false, 10140).f1422a) {
                    return;
                }
                RouterService.getInstance().go(OrderListFragment.this.getContext(), bVar.d, null);
                NewEventTrackerUtils.with(OrderListFragment.this.getContext()).pageElSn(5975161).click().track();
            }
        });
    }

    private void Q(final IconSVGView iconSVGView) {
        if (d.c(new Object[]{iconSVGView}, this, f18634a, false, 10265).f1422a) {
            return;
        }
        if (iconSVGView == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074hh", "0");
            return;
        }
        iconSVGView.setVisibility(8);
        com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.Order, "OrderListFragment#loadInvoice", new Callable<JSONObject>() { // from class: com.xunmeng.pinduoduo.order.OrderListFragment.4

            /* renamed from: a  reason: collision with root package name */
            public static a f18641a;

            @Override // java.util.concurrent.Callable
            /* renamed from: c */
            public JSONObject call() {
                e c = d.c(new Object[0], this, f18641a, false, 10147);
                if (c.f1422a) {
                    return (JSONObject) c.b;
                }
                JSONObject jSONObject = new JSONObject();
                String str = com.aimi.android.common.util.c.f1119a.get(MD5Utils.digest(com.aimi.android.common.auth.b.g()));
                try {
                    if (str == null) {
                        str = com.pushsdk.a.d;
                    }
                    return new JSONObject(str);
                } catch (Exception e) {
                    Logger.e("Pdd.OrderFragment", e);
                    return jSONObject;
                }
            }
        }).g("OrderListFragment#initInvoice", new com.xunmeng.pinduoduo.bolts.j<JSONObject, Void>() { // from class: com.xunmeng.pinduoduo.order.OrderListFragment.3
            public static a b;

            @Override // com.xunmeng.pinduoduo.bolts.j
            /* renamed from: e */
            public Void a(com.xunmeng.pinduoduo.bolts.b<JSONObject> bVar) {
                JSONObject l;
                e c = d.c(new Object[]{bVar}, this, b, false, 10150);
                if (c.f1422a) {
                    return (Void) c.b;
                }
                if (bVar != null && (l = bVar.l()) != null && !l.isNull("invoiceEntry")) {
                    new f.b();
                    f.b bVar2 = (f.b) JSONFormatUtils.fromJson((String) l.opt("invoiceEntry"), f.b.class);
                    if (com.xunmeng.pinduoduo.order.utils.a.ay(l.optLong("time"))) {
                        OrderListFragment.this.P(iconSVGView, bVar2);
                        return null;
                    }
                    OrderListFragment.this.O(iconSVGView, true);
                    return null;
                }
                OrderListFragment.this.O(iconSVGView, false);
                return null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(final f.b bVar) {
        if (d.c(new Object[]{bVar}, this, f18634a, false, 10269).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.Order, "OrderListFragment#cacheInvoice", new Callable<Void>() { // from class: com.xunmeng.pinduoduo.order.OrderListFragment.5

            /* renamed from: a  reason: collision with root package name */
            public static a f18642a;

            @Override // java.util.concurrent.Callable
            /* renamed from: d */
            public Void call() throws Exception {
                e c = d.c(new Object[0], this, f18642a, false, 10146);
                if (c.f1422a) {
                    return (Void) c.b;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("invoiceEntry", JSONFormatUtils.toJson(bVar));
                    jSONObject.put("time", System.currentTimeMillis());
                } catch (JSONException e) {
                    Logger.e("Pdd.OrderFragment", e);
                }
                com.aimi.android.common.util.c.f1119a.put(MD5Utils.digest(com.aimi.android.common.auth.b.g()), jSONObject.toString());
                return null;
            }
        });
    }

    private void S() {
        ForwardProps forwardProps;
        if (!d.c(new Object[0], this, f18634a, false, 10273).f1422a && (forwardProps = getForwardProps()) != null) {
            String props = forwardProps.getProps();
            if (!TextUtils.isEmpty(props)) {
                JSONObject jSONObject = null;
                try {
                    jSONObject = k.a(props);
                } catch (JSONException e) {
                    Logger.e("Pdd.OrderFragment", e);
                }
                if (jSONObject != null) {
                    this.J = com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, "channel");
                }
            }
        }
    }

    public void d() {
        if (d.c(new Object[0], this, f18634a, false, 10295).f1422a) {
            return;
        }
        com.aimi.android.common.util.c.f1119a.remove(MD5Utils.digest(com.xunmeng.pinduoduo.order.utils.a.H(0, GoodsConfig.getPageSize())));
    }

    public void g(final int i) {
        if (d.c(new Object[]{new Integer(i)}, this, f18634a, false, 10297).f1422a) {
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Order).post("OrderListFragment#showTabFragment", new Runnable() { // from class: com.xunmeng.pinduoduo.order.OrderListFragment.6

            /* renamed from: a  reason: collision with root package name */
            public static a f18643a;

            @Override // java.lang.Runnable
            public void run() {
                if (d.c(new Object[0], this, f18643a, false, 10142).f1422a) {
                    return;
                }
                OrderListFragment.this.ad.setCurrentItem(i);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public Map<String, String> getEpvBackExtra() {
        SmartListDelegateAdapter smartListDelegateAdapter;
        e c = d.c(new Object[0], this, f18634a, false, 10303);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap();
        if (com.xunmeng.pinduoduo.order.utils.c.l() && this.ae != null) {
            PDDTabChildFragment A = this.ae.A();
            if ((A instanceof OrderCategoryFragment) && A.isAdded()) {
                OrderCategoryFragment orderCategoryFragment = (OrderCategoryFragment) A;
                ProductListView C = orderCategoryFragment.C();
                if (C != null) {
                    int computeVerticalScrollOffset = C.computeVerticalScrollOffset();
                    Logger.logI("Pdd.OrderFragment", "scroll_y: " + computeVerticalScrollOffset, "0");
                    l.I(hashMap, "scroll_y", String.valueOf(computeVerticalScrollOffset));
                }
                com.xunmeng.pinduoduo.order.a.a aVar = orderCategoryFragment.J;
                if (aVar != null && (smartListDelegateAdapter = aVar.q) != null) {
                    hashMap.putAll(smartListDelegateAdapter.getBottomRecEpvBackExtra());
                }
            }
        }
        return hashMap;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.aimi.android.common.interfaces.c
    public Map<String, String> getPageContext() {
        e c = d.c(new Object[0], this, f18634a, false, 10290);
        if (c.f1422a) {
            return (Map) c.b;
        }
        Map<String, String> pageContext = super.getPageContext();
        if (this.ae != null) {
            try {
                PDDTabChildFragment A = this.ae.A();
                if (A instanceof OrderCategoryFragment) {
                    pageContext.put("type", ((OrderCategoryFragment) A).K + com.pushsdk.a.d);
                }
            } catch (Exception e) {
                Logger.e("Pdd.OrderFragment", e);
            }
        }
        return pageContext;
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabFragment, com.xunmeng.pinduoduo.widget.TextTabBar.b
    public void h(int i, TextView textView) {
        if (d.c(new Object[]{new Integer(i), textView}, this, f18634a, false, 10277).f1422a) {
            return;
        }
        super.h(i, textView);
        this.currentType = com.xunmeng.pinduoduo.order.utils.a.ae(i);
        if (this.z) {
            this.z = false;
            return;
        }
        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(com.xunmeng.pinduoduo.order.utils.a.ak(i));
        l.I(pageMap, "page_element", com.xunmeng.pinduoduo.order.utils.a.ah(this.currentType));
        l.I(pageMap, "page_section", "tab_list");
        EventTrackSafetyUtils.trackEvent(getActivity(), EventStat.Event.ORDERS_TAB, pageMap);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate;
        e c = d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, f18634a, false, 10237);
        if (c.f1422a) {
            return (View) c.b;
        }
        g.d(getActivity()).g();
        HashMap hashMap = new HashMap();
        if (com.xunmeng.pinduoduo.order.utils.c.q()) {
            l.I(hashMap, "has_preload", "yes");
            inflate = com.xunmeng.pinduoduo.order.f.b.c(requireContext(), com.xunmeng.pinduoduo.order.f.a.b.d, -1, -1);
            HashMap hashMap2 = new HashMap(4);
            if (inflate == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074g9", "0");
                l.I(hashMap2, "sync_order_view", "0");
                g.d(getActivity()).i(hashMap2);
                g.d(getActivity()).y("initOrderViews01");
                inflate = layoutInflater.inflate(com.xunmeng.pinduoduo.order.f.a.b.e, viewGroup, false);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074ga", "0");
                l.I(hashMap2, "sync_order_view", "1");
                g.d(getActivity()).i(hashMap2);
                g.d(getActivity()).y("initOrderView02");
            }
        } else {
            l.I(hashMap, "has_preload", "no");
            inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c039f, viewGroup, false);
        }
        g.d(getActivity()).i(hashMap);
        M(inflate);
        FragmentActivity activity = getActivity();
        if (activity != null && com.xunmeng.pinduoduo.order.utils.c.C()) {
            this.G = this.H.d(activity);
        }
        g.d(getActivity()).h();
        return inflate;
    }

    public void k(boolean z) {
        View view;
        int i = 0;
        if (!d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f18634a, false, 10298).f1422a && (view = this.u) != null) {
            if (z) {
                i = 4;
            }
            l.T(view, i);
        }
    }

    public boolean l(OrderFragment orderFragment, String str) {
        int i;
        e c = d.c(new Object[]{orderFragment, str}, this, f18634a, false, 10300);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (orderFragment.J != null) {
            i = orderFragment.J.B();
        } else {
            i = 0;
        }
        if (i == 0) {
            return true;
        }
        if (i != 1 || orderFragment.J == null || orderFragment.J.H(str) < 0) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (d.c(new Object[]{bundle}, this, f18634a, false, 10274).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        S();
        if (com.aimi.android.common.auth.b.K()) {
            if (com.xunmeng.pinduoduo.order.utils.c.j()) {
                com.xunmeng.pinduoduo.order.g.c.T(this);
                return;
            }
            return;
        }
        Context context = getContext();
        if (context != null) {
            com.xunmeng.pinduoduo.api_login.b.a.a().b().a(context);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
    public void onBack(View view) {
        FragmentActivity activity;
        if (!d.c(new Object[]{view}, this, f18634a, false, 10285).f1422a && (activity = getActivity()) != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (d.c(new Object[0], this, f18634a, false, 10230).f1422a) {
            return;
        }
        super.onDestroy();
        this.F.f();
        OrderMsgDispatchHandler orderMsgDispatchHandler = this.B;
        if (orderMsgDispatchHandler != null) {
            orderMsgDispatchHandler.b();
        }
        if (com.xunmeng.pinduoduo.order.utils.c.q()) {
            com.xunmeng.pinduoduo.order.f.b.a();
        }
        IScreenShotService iScreenShotService = this.G;
        if (iScreenShotService != null) {
            iScreenShotService.destroy();
            this.G = null;
        }
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabFragment, android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
        View view;
        if (d.c(new Object[]{new Integer(i)}, this, f18634a, false, 10282).f1422a) {
            return;
        }
        super.onPageScrollStateChanged(i);
        if (i == 0 && (view = this.u) != null && view.getVisibility() != 4) {
            l.T(this.u, 4);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (d.c(new Object[0], this, f18634a, false, 10249).f1422a) {
            return;
        }
        super.onPause();
        IScreenShotService iScreenShotService = this.G;
        if (iScreenShotService != null && iScreenShotService.isStarted()) {
            this.G.stop();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074gx", "0");
        this.F.f();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0143 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0144  */
    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(com.xunmeng.pinduoduo.basekit.message.Message0 r12) {
        /*
            Method dump skipped, instructions count: 1132
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.order.OrderListFragment.onReceive(com.xunmeng.pinduoduo.basekit.message.Message0):void");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        IScreenShotService iScreenShotService;
        if (d.c(new Object[0], this, f18634a, false, 10245).f1422a) {
            return;
        }
        g.d(getActivity()).l();
        super.onResume();
        if (this.E && com.xunmeng.pinduoduo.order.utils.c.o()) {
            this.E = false;
            this.F.e();
        }
        if (com.xunmeng.pinduoduo.order.utils.c.C() && (iScreenShotService = this.G) != null && !iScreenShotService.isStarted()) {
            this.G.start();
            this.G.setListener(new IScreenShotService.c() { // from class: com.xunmeng.pinduoduo.order.OrderListFragment.10

                /* renamed from: a  reason: collision with root package name */
                public static a f18636a;

                @Override // com.xunmeng.pinduoduo.app_album_resource.IScreenShotService.c
                public void h(String str, Map<String, Object> map) {
                    if (!d.c(new Object[]{str, map}, this, f18636a, false, 10152).f1422a && OrderListFragment.this.ae != null) {
                        PDDTabChildFragment A = OrderListFragment.this.ae.A();
                        if (A instanceof OrderCategoryFragment) {
                            OrderCategoryFragment orderCategoryFragment = (OrderCategoryFragment) A;
                            List<OrderItem> i = orderCategoryFragment.i();
                            if (i != null && !i.isEmpty()) {
                                com.xunmeng.pinduoduo.order.g.c.U(orderCategoryFragment, i, OrderListFragment.this.H);
                            } else {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074fq", "0");
                            }
                        }
                    }
                }
            });
        }
        g.d(getActivity()).m();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
    public void onShare(View view) {
        if (d.c(new Object[]{view}, this, f18634a, false, 10287).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074hi", "0");
        RouterService.getInstance().go(view.getContext(), "transac_orders_search_results.html?main_orders=" + this.x, null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.overridePendingTransition(0, 0);
        }
        EventTrackSafetyUtils.trackEvent(view.getContext(), EventWrapper.wrap(EventStat.Op.CLICK), NewEventTrackerUtils.getPageMap("99436"));
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        if (d.c(new Object[0], this, f18634a, false, 10242).f1422a) {
            return;
        }
        g.d(getActivity()).j();
        super.onStart();
        g.d(getActivity()).k();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void statPV() {
        if (d.c(new Object[0], this, f18634a, false, 10270).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(32);
        if (!TextUtils.isEmpty(this.J)) {
            l.I(hashMap, "channel", this.J);
        }
        statPV(hashMap);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (d.c(new Object[]{bundle}, this, f18634a, false, 10221).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.order.utils.c.f()) {
            ((IMetaInfoInterface) Router.build("IMetaInfoInterface").getModuleService(IMetaInfoInterface.class)).requestMetaInfo(NewBaseApplication.getContext(), false, 13);
        }
        BaseActivity baseActivity = (BaseActivity) getActivity();
        if (baseActivity != null) {
            this.D = baseActivity.getPageStack().page_hash;
        }
        g.d(getActivity()).e();
        super.onCreate(bundle);
        String str = "0";
        Logger.logI("Pdd.OrderFragment", this + ":" + bundle, "0");
        Bundle arguments = getArguments();
        if (arguments != null) {
            ForwardProps forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
            if (forwardProps != null && forwardProps.getProps() != null) {
                try {
                    JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                    if (jSONObject.has("type")) {
                        int optInt = jSONObject.optInt("type");
                        this.currentType = optInt;
                        this.w = com.xunmeng.pinduoduo.order.utils.a.af(optInt);
                    } else {
                        int optInt2 = jSONObject.optInt("order_index");
                        this.w = optInt2;
                        this.currentType = com.xunmeng.pinduoduo.order.utils.a.ae(optInt2);
                    }
                    this.I = this.currentType;
                    this.x = jSONObject.optInt("main_orders");
                    this.b.f18724a = jSONObject.optInt("page_from");
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        OrderViewModel orderViewModel = (OrderViewModel) ViewModelProviders.of(activity).get(OrderViewModel.class);
                        orderViewModel.a(this.x);
                        if (jSONObject.has("jump_order_sn")) {
                            String optString = jSONObject.optString("jump_order_sn");
                            this.t = optString;
                            orderViewModel.d(optString);
                        }
                    }
                    if (this.w == 0) {
                        this.z = false;
                    }
                    String at = com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, GroupMemberFTSPO.UID);
                    String g = com.aimi.android.common.auth.b.g();
                    if (!TextUtils.isEmpty(at) && !TextUtils.isEmpty(g) && !TextUtils.equals(g, at)) {
                        this.A = true;
                        String at2 = com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, "from");
                        JSONObject jSONObject2 = new JSONObject(com.xunmeng.pinduoduo.order.utils.a.y());
                        if (jSONObject2.has(at2)) {
                            str = at2;
                        }
                        L(com.xunmeng.pinduoduo.order.utils.a.at(jSONObject2, str));
                    }
                } catch (Exception e) {
                    Logger.e("Pdd.OrderFragment", e);
                }
            } else {
                this.w = 0;
            }
        }
        registerEvent(BotMessageConstants.AFTER_SALES_STATUS_CHANGED_NOTIFICATION, "onOrderInvoiceStatusChanged", BotMessageConstants.ORDER_STATUS_CHANGE_NOTIFICATION, "BatchOrderStatusChangedNotification", BotMessageConstants.ORDER_PAY_STATUS, BotMessageConstants.LOGIN_STATUS_CHANGED, BotMessageConstants.LOGIN_CANCEL, "OrderReviewExpertAcceptedNotification", "QuickCommentSaveCache", "message_constant_order_titan_update_my_order", "onWalletPayPasswordSetCompleted", "message_update_unreceived_tab", "OrderListRepaymentNotification", "exit_comment_notify");
        if (com.xunmeng.pinduoduo.order.utils.c.p()) {
            registerEvent("orderListCloseComponentLego");
        }
        if (com.xunmeng.pinduoduo.order.utils.c.e()) {
            registerEvent("pdd_comment_exit_pay_after_use");
        }
        if (com.xunmeng.pinduoduo.order.utils.c.o()) {
            registerEvent("express_back_message");
            this.F.b = getActivity();
        }
        OrderMsgDispatchHandler orderMsgDispatchHandler = new OrderMsgDispatchHandler("my_order", getContext());
        this.B = orderMsgDispatchHandler;
        orderMsgDispatchHandler.a();
        g.d(getActivity()).f();
    }

    public void e(int i) {
        this.y = i;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
    public void onClickRightIcon(View view) {
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
    public void onClickTitle(View view) {
    }

    public int f() {
        return this.y;
    }
}
