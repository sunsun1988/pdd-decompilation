package com.xunmeng.pinduoduo.order.a;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.xunmeng.android_ui.smart_list.SmartListDelegateAdapter;
import com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.BannerEntity;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.order.OrderCategoryFragment;
import com.xunmeng.pinduoduo.order.OrderFragment;
import com.xunmeng.pinduoduo.order.c.f;
import com.xunmeng.pinduoduo.order.c.i;
import com.xunmeng.pinduoduo.order.c.j;
import com.xunmeng.pinduoduo.order.c.k;
import com.xunmeng.pinduoduo.order.entity.BannerPicture;
import com.xunmeng.pinduoduo.order.entity.OrderItem;
import com.xunmeng.pinduoduo.order.entity.OrderViewModel;
import com.xunmeng.pinduoduo.order.entity.a;
import com.xunmeng.pinduoduo.order.entity.p;
import com.xunmeng.pinduoduo.order.entity.q;
import com.xunmeng.pinduoduo.order.entity.t;
import com.xunmeng.pinduoduo.order.entity.u;
import com.xunmeng.pinduoduo.order.utils.y;
import com.xunmeng.pinduoduo.order.utils.z;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.util.page_time.f;
import com.xunmeng.pinduoduo.util.page_time.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends BaseLoadingListAdapter implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18657a;
    private boolean aa;
    private LayoutInflater ac;
    private RecyclerView.ViewHolder ad;
    private y ag;
    private String am;
    public OrderFragment g;
    public boolean h;
    public BannerEntity i;
    public q j;
    public List<com.xunmeng.pinduoduo.order.entity.b> k;
    public u l;
    public JsonElement n;
    public p p;
    public SmartListDelegateAdapter q;
    public k r;
    boolean v;
    public com.xunmeng.pinduoduo.order.d.b w;
    public com.xunmeng.pinduoduo.order.d.b x;
    public com.xunmeng.pinduoduo.order.d.b y;
    public boolean b = com.xunmeng.pinduoduo.order.utils.a.a();
    public boolean c = com.xunmeng.android_ui.util.a.E();
    public List<OrderItem> d = new ArrayList();
    public int e = -1;
    public int f = -1;
    public List<com.xunmeng.pinduoduo.order.entity.a> m = new ArrayList(4);
    public boolean o = com.xunmeng.pinduoduo.order.utils.c.F();
    private ItemFlex ab = new ItemFlex();
    private boolean ae = false;
    private int af = 0;
    public boolean s = false;
    private final boolean ah = com.xunmeng.pinduoduo.order.utils.c.g();
    private boolean ai = false;
    private boolean aj = false;
    public boolean t = false;
    public boolean u = false;
    private int ak = 0;
    private b al = new b() { // from class: com.xunmeng.pinduoduo.order.a.a.1

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f18658a;

        @Override // com.xunmeng.pinduoduo.order.a.b
        public void c(View view) {
            if (com.android.efix.d.c(new Object[]{view}, this, f18658a, false, 22538).f1422a) {
                return;
            }
            a.this.T(view);
        }
    };

    private void an() {
        if (!com.android.efix.d.c(new Object[0], this, f18657a, false, 10301).f1422a && this.v) {
            this.v = false;
            EventTrackSafetyUtils.with(this.g.getContext()).pageElSn(5335684).impr().track();
        }
    }

    private int ao(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f18657a, false, 10311);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return i - this.ab.getPositionStart(1);
    }

    private void ap(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f18657a, false, 10317).f1422a || this.loadingFooterHolder == null) {
            return;
        }
        if (!z) {
            ViewGroup.LayoutParams layoutParams = this.loadingFooterHolder.itemView.getLayoutParams();
            layoutParams.height = ScreenUtil.dip2px(111.0f);
            this.loadingFooterHolder.itemView.setLayoutParams(layoutParams);
            if (this.loadingFooterHolder.noMoreView != null) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams2.setMargins(0, ScreenUtil.dip2px(29.0f), 0, 0);
                this.loadingFooterHolder.noMoreView.setLayoutParams(layoutParams2);
                this.loadingFooterHolder.noMoreView.setGravity(49);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = this.loadingFooterHolder.itemView.getLayoutParams();
        layoutParams3.height = ScreenUtil.dip2px(48.0f);
        this.loadingFooterHolder.itemView.setLayoutParams(layoutParams3);
        if (this.loadingFooterHolder.noMoreView != null) {
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams4.setMargins(0, 0, 0, 0);
            this.loadingFooterHolder.noMoreView.setLayoutParams(layoutParams4);
            this.loadingFooterHolder.noMoreView.setGravity(17);
        }
    }

    private void aq() {
        if (com.android.efix.d.c(new Object[0], this, f18657a, false, 10326).f1422a) {
            return;
        }
        if (C()) {
            int u = l.u(this.d);
            ar();
            OrderItem orderItem = new OrderItem();
            orderItem.U = true;
            int i = this.af;
            if (u <= i) {
                this.d.add(orderItem);
            } else {
                l.C(this.d, i, orderItem);
            }
            this.ag.h(this, at(this.ab));
            return;
        }
        ar();
        this.ag.h(this, at(this.ab));
    }

    private void ar() {
        if (com.android.efix.d.c(new Object[0], this, f18657a, false, 10327).f1422a) {
            return;
        }
        int i = -1;
        for (int i2 = 0; i2 < l.u(this.d); i2++) {
            if (((OrderItem) l.y(this.d, i2)).U) {
                i = i2;
            }
        }
        if (i != -1) {
            this.d.remove(i);
        }
    }

    private void as(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, f18657a, false, 10336).f1422a && view != null && !this.ai) {
            this.ai = true;
            f.a(view, new f.a() { // from class: com.xunmeng.pinduoduo.order.a.a.6

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f18667a;

                @Override // com.xunmeng.pinduoduo.util.page_time.f.a
                public void b() {
                    if (com.android.efix.d.c(new Object[0], this, f18667a, false, 10161).f1422a) {
                        return;
                    }
                    HashMap hashMap = new HashMap(4);
                    l.I(hashMap, "no_pic_v2", "1");
                    g.d(a.this.g.getActivity()).i(hashMap);
                    g.d(a.this.g.getActivity()).p();
                    a.this.t = true;
                    a.this.U();
                }
            });
        }
    }

    private ArrayList<C0763a> at(ItemFlex itemFlex) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{itemFlex}, this, f18657a, false, 10341);
        if (c.f1422a) {
            return (ArrayList) c.b;
        }
        int count = itemFlex.getCount();
        ArrayList<C0763a> arrayList = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            int itemViewType = itemFlex.getItemViewType(i);
            if (itemViewType == 1) {
                int ao = ao(i);
                if (C() && ((OrderItem) l.y(this.d, ao)).U) {
                    arrayList.add(new C0763a(14));
                } else {
                    arrayList.add(new C0763a(itemViewType, ((OrderItem) l.y(this.d, ao)).d, ((OrderItem) l.y(this.d, ao)).V));
                }
            } else {
                arrayList.add(new C0763a(itemViewType));
            }
        }
        return arrayList;
    }

    public void A() {
        if (com.android.efix.d.c(new Object[0], this, f18657a, false, 10284).f1422a) {
            return;
        }
        this.d.clear();
        this.ag.h(this, at(this.ab));
    }

    public int B() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18657a, false, 10306);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return l.u(this.d);
    }

    public boolean C() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18657a, false, 10308);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !this.s && this.ah && this.ae && l.u(this.m) > 0 && !this.b;
    }

    public void D(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f18657a, false, 10312).f1422a || TextUtils.isEmpty(str)) {
            return;
        }
        OrderItem orderItem = null;
        int i = 0;
        while (true) {
            if (i < l.u(this.d)) {
                OrderItem orderItem2 = (OrderItem) l.y(this.d, i);
                if (orderItem2 != null && orderItem2.d != null && l.R(orderItem2.d, str)) {
                    orderItem = orderItem2;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        if (orderItem != null) {
            this.d.remove(orderItem);
            if (l.u(this.d) == 0) {
                this.g.onRetry();
                if (this.c) {
                    OrderFragment orderFragment = this.g;
                    if ((orderFragment instanceof OrderCategoryFragment) && !orderFragment.hasBecomeVisible()) {
                        ((OrderCategoryFragment) this.g).z(false);
                        ((OrderCategoryFragment) this.g).k(true);
                    }
                }
            }
            OrderFragment orderFragment2 = this.g;
            if (orderFragment2 instanceof OrderCategoryFragment) {
                OrderCategoryFragment orderCategoryFragment = (OrderCategoryFragment) orderFragment2;
                if (!this.h && l.u(this.d) < 3) {
                    orderCategoryFragment.onLoadMore();
                }
            }
        }
        aq();
    }

    public void E(OrderItem orderItem, Object obj, Object obj2) {
        int H;
        if (!com.android.efix.d.c(new Object[]{orderItem, obj, obj2}, this, f18657a, false, 10313).f1422a && (H = H(orderItem.d)) > -1 && H < l.u(this.d)) {
            OrderItem orderItem2 = (OrderItem) l.y(this.d, H);
            orderItem.Q = orderItem2.Q;
            orderItem.R = orderItem2.R;
            orderItem.S = orderItem2.S;
            orderItem.V = true;
            this.d.set(H, orderItem);
            this.ag.h(this, at(this.ab));
            orderItem.V = false;
            this.d.set(H, orderItem);
        }
    }

    public void F(List<OrderItem> list, Object obj, Object obj2) {
        OrderItem.e eVar;
        if (com.android.efix.d.c(new Object[]{list, obj, obj2}, this, f18657a, false, 10314).f1422a || list.isEmpty() || (eVar = ((OrderItem) l.y(list, 0)).J) == null) {
            return;
        }
        int H = H(eVar.b);
        D(eVar.b);
        if (H > -1 && H < l.u(this.d)) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                l.C(this.d, H, (OrderItem) V.next());
                H++;
            }
        }
        aq();
    }

    public String G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18657a, false, 10315);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!TextUtils.isEmpty(this.am)) {
            return this.am;
        }
        if (l.u(this.d) > 0) {
            List<OrderItem> list = this.d;
            OrderItem orderItem = (OrderItem) l.y(list, l.u(list) - 1);
            if (orderItem != null) {
                OrderViewModel orderViewModel = new OrderViewModel();
                FragmentActivity activity = this.g.getActivity();
                if (activity != null) {
                    orderViewModel = (OrderViewModel) ViewModelProviders.of(activity).get(OrderViewModel.class);
                }
                if (!orderViewModel.c()) {
                    return orderItem.d;
                }
                return "-1";
            }
            return "-1";
        }
        return "-1";
    }

    public int H(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f18657a, false, 10318);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        for (int i = 0; i < l.u(this.d); i++) {
            if (TextUtils.equals(((OrderItem) l.y(this.d, i)).d, str)) {
                return i;
            }
        }
        return -1;
    }

    public int I(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f18657a, false, 10319);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int H = H(str);
        if (H == -1) {
            return -1;
        }
        return H + this.ab.getPositionStart(1);
    }

    public void J(String str) {
        JSONObject jSONObject;
        if (!com.android.efix.d.c(new Object[]{str}, this, f18657a, false, 10322).f1422a && !TextUtils.isEmpty(str)) {
            EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(this.g.getContext());
            try {
                jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
            } catch (JSONException e) {
                JSONObject jSONObject2 = new JSONObject();
                Logger.e("OrderAdapter", e);
                jSONObject = jSONObject2;
            }
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                with.append(next, com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, next));
            }
            with.impr().track();
        }
    }

    public void K(List<com.xunmeng.pinduoduo.order.entity.b> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f18657a, false, 10323).f1422a) {
            return;
        }
        this.ag.g(11);
        this.k = list;
        this.ag.h(this, at(this.ab));
    }

    public void L() {
        if (com.android.efix.d.c(new Object[0], this, f18657a, false, 10324).f1422a) {
            return;
        }
        this.i = null;
        this.ag.h(this, at(this.ab));
    }

    public void M(t tVar) {
        JSONObject jSONObject;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{tVar}, this, f18657a, false, 10325).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.order.utils.c.H(this.y);
        if (tVar != null) {
            JsonElement jsonElement = tVar.i;
            this.n = jsonElement;
            if (jsonElement != null) {
                com.xunmeng.pinduoduo.order.utils.c.G(this.y);
            }
        }
        this.ag.g(15);
        com.xunmeng.pinduoduo.order.utils.c.u(this.w);
        if (com.xunmeng.pinduoduo.order.utils.c.s()) {
            if (tVar != null && tVar.h != null) {
                try {
                    com.xunmeng.pinduoduo.order.utils.c.t(this.w);
                    com.xunmeng.pinduoduo.order.utils.a.a.b(JSONFormatUtils.getGson().toJson(tVar.h));
                    this.i = tVar.h;
                    this.ag.g(5);
                } catch (Exception e) {
                    Logger.logI("OrderAdapter", "BannerEntity exception: " + e, "0");
                }
            } else {
                this.i = null;
            }
        } else {
            this.i = null;
            z.n(new HashMap(), z.i, "order banner ab change");
        }
        com.xunmeng.pinduoduo.order.utils.c.x(this.x);
        boolean z2 = !this.m.isEmpty();
        this.m.clear();
        if (tVar != null && tVar.f18784a != null && !com.xunmeng.pinduoduo.order.utils.c.v()) {
            com.xunmeng.pinduoduo.order.utils.c.w(this.x);
            this.af = tVar.d;
            if (tVar.d > 0) {
                z = true;
            }
            this.ae = z;
            Iterator V = l.V(tVar.f18784a);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.order.entity.a aVar = (com.xunmeng.pinduoduo.order.entity.a) V.next();
                if (aVar != null && aVar.j()) {
                    if (com.xunmeng.pinduoduo.order.utils.c.p() && aVar.b == 6 && System.currentTimeMillis() < com.xunmeng.pinduoduo.order.utils.a.a.p()) {
                        this.s = true;
                    } else {
                        this.m.add(aVar);
                        if (!TextUtils.isEmpty(aVar.f)) {
                            IEventTrack.Builder with = ITracker.event().with(this.g);
                            try {
                                jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(aVar.f);
                            } catch (JSONException e2) {
                                JSONObject jSONObject2 = new JSONObject();
                                Logger.e("OrderAdapter", e2);
                                jSONObject = jSONObject2;
                            }
                            Iterator<String> keys = jSONObject.keys();
                            while (keys.hasNext()) {
                                String next = keys.next();
                                with.append(next, com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, next));
                            }
                            with.impr().track();
                            this.aa = true;
                        }
                    }
                }
            }
            if (z2) {
                if (C()) {
                    this.ag.g(14);
                } else {
                    this.ag.g(7);
                }
            }
        } else {
            if (com.xunmeng.pinduoduo.order.utils.c.v()) {
                z.n(new HashMap(), z.h, "order lego ab change");
            }
            this.ae = false;
            this.af = 0;
        }
        aq();
    }

    public void N(q qVar) {
        int i;
        if (com.android.efix.d.c(new Object[]{qVar}, this, f18657a, false, 10328).f1422a) {
            return;
        }
        this.j = qVar;
        if (qVar != null) {
            if (qVar.f18775a != null) {
                ITracker.event().with(this.g).pageElSn(3719407).append("type", this.e).append("is_expert", !TextUtils.isEmpty(qVar.f18775a.c) ? 1 : 0).impr().track();
            }
            if (qVar.b != null) {
                ITracker.event().with(this.g).pageElSn(3719409).append("type", this.e).append("new_tip", qVar.b.b).impr().track();
            }
            if (qVar.c != null) {
                IEventTrack.Builder with = ITracker.event().with(this.g);
                if (qVar.c.f18776a == 0) {
                    i = 3719689;
                } else {
                    i = 3593309;
                }
                with.pageElSn(i).append("type", this.e).impr().track();
            }
            this.j.d = l.u(this.d) == 0;
        }
        this.ag.g(8);
        this.ag.h(this, at(this.ab));
    }

    public void O(p pVar) {
        if (com.android.efix.d.c(new Object[]{pVar}, this, f18657a, false, 10329).f1422a) {
            return;
        }
        this.p = pVar;
        this.ag.g(10);
        this.ag.h(this, at(this.ab));
    }

    public void P(u uVar) {
        if (com.android.efix.d.c(new Object[]{uVar}, this, f18657a, false, 10330).f1422a) {
            return;
        }
        this.l = uVar;
        this.ag.g(12);
        this.ag.h(this, at(this.ab));
    }

    public void R() {
        if (com.android.efix.d.c(new Object[0], this, f18657a, false, 10333).f1422a) {
            return;
        }
        this.ag.g(9);
    }

    public String S(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f18657a, false, 10334);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        Iterator V = l.V(this.d);
        while (V.hasNext()) {
            OrderItem orderItem = (OrderItem) V.next();
            String[] k = l.k(str, ",");
            int length = k.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    String str2 = k[i2];
                    if (TextUtils.equals(orderItem.d, str2) && orderItem.f18725a == i) {
                        sb.append(str2);
                        sb.append(',');
                        break;
                    }
                    i2++;
                }
            }
        }
        return sb.toString();
    }

    public void T(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, f18657a, false, 22546).f1422a && this.f == this.e && !this.aj) {
            this.aj = true;
            final HashMap hashMap = new HashMap();
            if (this.t) {
                l.I(hashMap, "is_pic_on_resource_ready", "1");
                g.d(this.g.getActivity()).i(hashMap);
                g.d(this.g.getActivity()).q();
                this.u = true;
                U();
            } else if (view != null) {
                f.a(view, new f.a() { // from class: com.xunmeng.pinduoduo.order.a.a.7

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f18668a;

                    @Override // com.xunmeng.pinduoduo.util.page_time.f.a
                    public void b() {
                        if (com.android.efix.d.c(new Object[0], this, f18668a, false, 22539).f1422a) {
                            return;
                        }
                        l.I(hashMap, "is_pic_on_resource_ready", "0");
                        g.d(a.this.g.getActivity()).i(hashMap);
                        g.d(a.this.g.getActivity()).q();
                        a.this.u = true;
                        a.this.U();
                    }
                });
            }
        }
    }

    public void U() {
        if (!com.android.efix.d.c(new Object[0], this, f18657a, false, 22547).f1422a && this.t && this.u) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "preload_no_null_count", String.valueOf(this.ak));
            g.d(this.g.getActivity()).i(hashMap);
            g.d(this.g.getActivity()).C();
        }
    }

    public OrderItem V(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f18657a, false, 10338);
        if (c.f1422a) {
            return (OrderItem) c.b;
        }
        Iterator V = l.V(this.d);
        while (V.hasNext()) {
            OrderItem orderItem = (OrderItem) V.next();
            if (TextUtils.equals(orderItem.d, str)) {
                return orderItem;
            }
        }
        return null;
    }

    public void W() {
        if (com.android.efix.d.c(new Object[0], this, f18657a, false, 10339).f1422a) {
            return;
        }
        this.m.clear();
        this.s = true;
        aq();
    }

    public void X() {
        if (com.android.efix.d.c(new Object[0], this, f18657a, false, 10340).f1422a) {
            return;
        }
        this.ag.h(this, at(this.ab));
    }

    public List<OrderItem> Y(int i, int i2) {
        int max;
        int min;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f18657a, false, 10342);
        if (c.f1422a) {
            return (List) c.b;
        }
        int ao = ao(i);
        int ao2 = ao(i2);
        Logger.logI("OrderAdapter", "getScreenShotShareData  startPos:" + ao + " ,endPos:" + ao2, "0");
        if (l.u(this.d) > 0 && (max = Math.max(ao, 0)) <= (min = Math.min(ao2, l.u(this.d) - 1))) {
            return this.d.subList(max, min + 1);
        }
        return null;
    }

    public void Z() {
        if (com.android.efix.d.c(new Object[0], this, f18657a, false, 10343).f1422a) {
            return;
        }
        this.n = null;
        this.ag.h(this, at(this.ab));
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void checkLoading() {
        if (com.android.efix.d.c(new Object[0], this, f18657a, false, 10331).f1422a) {
            return;
        }
        super.checkLoading();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f18657a, false, 10320);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
            if (getItemViewType(b) == 5) {
                BannerEntity bannerEntity = this.i;
                if (bannerEntity != null) {
                    arrayList.add(new com.xunmeng.pinduoduo.order.e.a(bannerEntity));
                }
            } else if (getItemViewType(b) == 1) {
                OrderItem orderItem = (OrderItem) l.y(this.d, ao(b));
                orderItem.y = ao(b);
                arrayList.add(new com.xunmeng.pinduoduo.order.e.e(orderItem));
            } else if (getItemViewType(b) == 7) {
                arrayList.add(new com.xunmeng.pinduoduo.order.e.f((com.xunmeng.pinduoduo.order.entity.a) l.y(this.m, b - this.ab.getPositionStart(7))));
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18657a, false, 10305);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.ab.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f18657a, false, 10307);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int itemViewType = this.ab.getItemViewType(i);
        if (itemViewType == 1 && C() && ((OrderItem) l.y(this.d, ao(i))).U) {
            return 14;
        }
        return itemViewType;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getPreLoadingOffset() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18657a, false, 10310);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (getItemCount() > 4) {
            return 4;
        }
        return getItemCount();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public boolean isFirstPageLoaded() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18657a, false, 10309);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return l.u(this.d) > 0;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        SpannableString spannableString;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f18657a, false, 10293).f1422a) {
            return;
        }
        if (viewHolder instanceof com.xunmeng.pinduoduo.order.c.g) {
            com.xunmeng.pinduoduo.order.c.g gVar = (com.xunmeng.pinduoduo.order.c.g) viewHolder;
            if (this.f == this.e) {
                as(gVar.itemView);
            }
            gVar.v(this.g, this.d, ao(i), this.e, this.al);
            g.d(this.g.getActivity()).o();
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.order.c.f) {
            ((com.xunmeng.pinduoduo.order.c.f) viewHolder).b(this.h, this.g, this.e);
            g.d(this.g.getActivity()).o();
        } else if (viewHolder instanceof i) {
            ((i) viewHolder).b(this.k);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.order.c.a) {
            BannerEntity bannerEntity = this.i;
            if (bannerEntity != null) {
                ((com.xunmeng.pinduoduo.order.c.a) viewHolder).b(bannerEntity);
            }
        } else if (viewHolder instanceof k) {
            if (C() && i < this.ab.getPositionStart(1)) {
                l.T(viewHolder.itemView, 8);
                return;
            }
            k kVar = (k) viewHolder;
            kVar.c(this.e);
            this.r = kVar;
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.order.c.b) {
            q qVar = this.j;
            if (qVar != null) {
                ((com.xunmeng.pinduoduo.order.c.b) viewHolder).f(qVar);
            }
        } else if (viewHolder instanceof j) {
            ((j) viewHolder).b(this.p);
        } else if (viewHolder instanceof EmptyHolder) {
            TextView textView = (TextView) viewHolder.itemView.findViewById(R.id.pdd_res_0x7f091bdc);
            Context context = this.g.getContext();
            if (!this.h && context != null) {
                if (this.e == 0) {
                    spannableString = com.xunmeng.pinduoduo.order.utils.a.al(new f.a(this.g));
                } else {
                    spannableString = com.xunmeng.pinduoduo.order.utils.a.an(new f.b(this.g), new f.a(this.g));
                }
            } else {
                spannableString = null;
            }
            if (textView != null) {
                l.O(textView, spannableString);
                if (this.b) {
                    textView.setTextSize(1, 18.0f);
                }
                textView.setHighlightColor(0);
                textView.setTextColor(-6513508);
                textView.setMovementMethod(new com.xunmeng.pinduoduo.order.utils.b());
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.order.c.l) {
            ((com.xunmeng.pinduoduo.order.c.l) viewHolder).a(this.g, this.l);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.order.c.d) {
            ((com.xunmeng.pinduoduo.order.c.d) viewHolder).b(this.n);
        } else {
            SmartListDelegateAdapter smartListDelegateAdapter = this.q;
            if (smartListDelegateAdapter != null) {
                smartListDelegateAdapter.onBindViewHolder(viewHolder, i);
                an();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, f18657a, false, 10316).f1422a) {
            return;
        }
        super.onBindLoadingFooter(viewHolder);
        if (viewHolder instanceof LoadingFooterHolder) {
            this.loadingFooterHolder = (LoadingFooterHolder) viewHolder;
        }
        ap(this.hasMorePage);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i), list}, this, f18657a, false, 10288).f1422a) {
            return;
        }
        if (list.isEmpty()) {
            super.onBindViewHolder(viewHolder, i);
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Object next = V.next();
            if ((viewHolder instanceof com.xunmeng.pinduoduo.order.c.g) && next.equals((byte) 2)) {
                ((com.xunmeng.pinduoduo.order.c.g) viewHolder).z();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        RecyclerView.ViewHolder gVar;
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f18657a, false, 10302);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        switch (i) {
            case 1:
                if (com.xunmeng.pinduoduo.order.utils.c.q() && !com.xunmeng.pinduoduo.order.f.a.c.isEmpty()) {
                    Logger.logI("OrderAdapter", "parent class" + viewGroup.getClass(), "0");
                    com.xunmeng.pinduoduo.order.f.a poll = com.xunmeng.pinduoduo.order.f.a.c.poll();
                    if (poll != null) {
                        str = poll.d;
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    View c2 = com.xunmeng.pinduoduo.order.f.b.c(viewGroup.getContext(), str, -1, -2);
                    if (c2 != null) {
                        com.xunmeng.pinduoduo.order.c.g gVar2 = new com.xunmeng.pinduoduo.order.c.g(c2);
                        this.ak++;
                        gVar = gVar2;
                        break;
                    } else {
                        gVar = new com.xunmeng.pinduoduo.order.c.g(this.ac.inflate(R.layout.pdd_res_0x7f0c03ae, viewGroup, false));
                        break;
                    }
                } else {
                    gVar = new com.xunmeng.pinduoduo.order.c.g(this.ac.inflate(R.layout.pdd_res_0x7f0c03ae, viewGroup, false));
                    break;
                }
            case 2:
                gVar = new com.xunmeng.pinduoduo.order.c.f(this.ac.inflate(R.layout.pdd_res_0x7f0c03a4, viewGroup, false));
                break;
            case 3:
            case 4:
            case 9:
            case 13:
            default:
                SmartListDelegateAdapter smartListDelegateAdapter = this.q;
                if (smartListDelegateAdapter != null) {
                    this.v = true;
                    RecyclerView.ViewHolder onCreateHolder = smartListDelegateAdapter.onCreateHolder(viewGroup, i);
                    this.ad = onCreateHolder;
                    return onCreateHolder;
                }
                throw new IllegalArgumentException("Illegal viewType");
            case 5:
                gVar = new com.xunmeng.pinduoduo.order.c.a(this.ac.inflate(R.layout.pdd_res_0x7f0c03ab, viewGroup, false));
                break;
            case 6:
                gVar = EmptyHolder.create(viewGroup, R.layout.pdd_res_0x7f0c03ba);
                break;
            case 7:
            case 14:
                gVar = new k(this.ac.inflate(R.layout.pdd_res_0x7f0c03a9, viewGroup, false), this.g);
                break;
            case 8:
                gVar = new com.xunmeng.pinduoduo.order.c.b(this.ac.inflate(R.layout.pdd_res_0x7f0c03a8, viewGroup, false), this.g);
                break;
            case 10:
                gVar = new j(this.ac.inflate(R.layout.pdd_res_0x7f0c03b0, viewGroup, false));
                break;
            case 11:
                gVar = new i(this.ac.inflate(R.layout.pdd_res_0x7f0c03b3, viewGroup, false));
                break;
            case 12:
                gVar = new com.xunmeng.pinduoduo.order.c.l(this.ac.inflate(R.layout.pdd_res_0x7f0c03b5, viewGroup, false));
                break;
            case 15:
                gVar = new com.xunmeng.pinduoduo.order.c.d(this.ac.inflate(R.layout.pdd_res_0x7f0c03a9, viewGroup, false));
                break;
        }
        if (gVar.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) gVar.itemView.getLayoutParams()).c(true);
        }
        return gVar;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        OrderItem orderItem;
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, f18657a, false, 10304).f1422a) {
            return;
        }
        super.onViewDetachedFromWindow(viewHolder);
        int adapterPosition = viewHolder.getAdapterPosition();
        if (adapterPosition >= 0 && this.ab.getItemViewType(adapterPosition) == 1 && (orderItem = (OrderItem) l.y(this.d, ao(adapterPosition))) != null && orderItem.J != null && orderItem.J.f18730a != null) {
            orderItem.J.f18730a.hasRequest = false;
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        JSONObject jSONObject;
        BannerPicture bannerPicture;
        if (!com.android.efix.d.c(new Object[]{list}, this, f18657a, false, 10321).f1422a && this.g.isAdded() && list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof com.xunmeng.pinduoduo.order.e.a) {
                    com.xunmeng.pinduoduo.order.e.a aVar = (com.xunmeng.pinduoduo.order.e.a) trackable;
                    IEventTrack.Builder with = ITracker.event().with(this.g.getContext());
                    with.pageElSn(98963).append("to_url", ((BannerEntity) aVar.t).getUrl());
                    if (!TextUtils.isEmpty(((BannerEntity) aVar.t).getExt())) {
                        try {
                            jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(((BannerEntity) aVar.t).getExt());
                        } catch (JSONException e) {
                            JSONObject jSONObject2 = new JSONObject();
                            Logger.e("OrderAdapter", e);
                            jSONObject = jSONObject2;
                        }
                        Iterator<String> keys = jSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            with.append(next, com.xunmeng.pinduoduo.order.utils.a.at(jSONObject, next));
                        }
                    }
                    with.impr().track();
                    if (com.xunmeng.pinduoduo.order.utils.c.s() && (bannerPicture = (BannerPicture) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.order.utils.a.a.a(), BannerPicture.class)) != null && l.R(BannerPicture.MONTH_CARD, bannerPicture.type)) {
                        com.xunmeng.pinduoduo.order.g.c.K(this.g, String.valueOf(bannerPicture.templateId));
                    }
                } else if (trackable instanceof com.xunmeng.pinduoduo.order.e.e) {
                    com.xunmeng.pinduoduo.order.e.e eVar = (com.xunmeng.pinduoduo.order.e.e) trackable;
                    if (eVar.t != 0) {
                        OrderItem orderItem = (OrderItem) eVar.t;
                        NewEventTrackerUtils.with(this.g).pageElSn(2187369).append("order_sn", orderItem.d).append("pay_status", orderItem.h).append("order_type", this.e).append("idx", orderItem.y).impr().track();
                        if (orderItem.O != null && orderItem.O.d != null) {
                            J(orderItem.O.d);
                        }
                    }
                } else if (trackable instanceof com.xunmeng.pinduoduo.order.e.f) {
                    com.xunmeng.pinduoduo.order.e.f fVar = (com.xunmeng.pinduoduo.order.e.f) trackable;
                    if (fVar.t != 0 && ((com.xunmeng.pinduoduo.order.entity.a) fVar.t).h != null) {
                        if (((com.xunmeng.pinduoduo.order.entity.a) fVar.t).i != null && ((com.xunmeng.pinduoduo.order.entity.a) fVar.t).i.f18747a) {
                            return;
                        }
                        Iterator V2 = l.V(((com.xunmeng.pinduoduo.order.entity.a) fVar.t).h);
                        while (V2.hasNext()) {
                            a.c cVar = (a.c) V2.next();
                            if ((cVar.f18746a == 3 && cVar.o == 1) || cVar.f18746a == 7) {
                                Logger.logI("OrderAdapter", "track:" + cVar.r, "0");
                                J(cVar.r);
                            }
                        }
                    }
                } else {
                    continue;
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f18657a, false, 10344).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public void z(com.xunmeng.pinduoduo.order.entity.k kVar, boolean z) {
        OrderItem orderItem;
        boolean z2;
        if (com.android.efix.d.c(new Object[]{kVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f18657a, false, 10275).f1422a) {
            return;
        }
        if (z) {
            this.d.clear();
            q qVar = this.j;
            if (qVar != null) {
                if (kVar != null && kVar.b != null && l.u(kVar.b) != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                qVar.d = z2;
            }
        }
        if (kVar != null && kVar.b != null) {
            OrderViewModel orderViewModel = new OrderViewModel();
            FragmentActivity activity = this.g.getActivity();
            if (activity != null) {
                orderViewModel = (OrderViewModel) ViewModelProviders.of(activity).get(OrderViewModel.class);
            }
            if (orderViewModel.c()) {
                List<OrderItem> list = kVar.b;
                if (l.u(list) > 0 && (orderItem = (OrderItem) l.y(list, l.u(list) - 1)) != null) {
                    this.am = orderItem.K;
                }
            } else {
                this.am = kVar.d;
            }
            CollectionUtils.removeDuplicate(this.d, kVar.b);
            CollectionUtils.removeNull(this.d);
            this.d.addAll(kVar.b);
            this.ag.g(6);
            if (!this.g.T() || !this.h) {
                this.ag.g(8);
            }
            this.ag.g(9998);
            if (z) {
                for (int i = 0; i < l.u(this.d); i++) {
                    ((OrderItem) l.y(this.d, i)).V = true;
                }
            }
            aq();
            if (z) {
                for (int i2 = 0; i2 < l.u(this.d); i2++) {
                    ((OrderItem) l.y(this.d, i2)).V = false;
                }
                return;
            }
            return;
        }
        aq();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.order.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0763a {

        /* renamed from: a  reason: collision with root package name */
        public int f18671a;
        public String b;
        public boolean c;

        public C0763a(int i) {
            this.f18671a = i;
        }

        public C0763a(int i, String str, boolean z) {
            this.f18671a = i;
            this.b = str;
            this.c = z;
        }
    }

    public JSONObject Q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18657a, false, 10332);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        JSONArray jSONArray = new JSONArray();
        int aq = com.xunmeng.pinduoduo.order.utils.a.aq();
        for (int i = 0; i < l.u(this.d) && jSONArray.length() < aq; i++) {
            OrderItem orderItem = (OrderItem) l.y(this.d, i);
            if (orderItem.x != null && l.u(orderItem.x) != 0 && l.y(orderItem.x, 0) != null && !TextUtils.isEmpty(((com.xunmeng.pinduoduo.order.entity.l) l.y(orderItem.x, 0)).f18765a)) {
                jSONArray.put(((com.xunmeng.pinduoduo.order.entity.l) l.y(orderItem.x, 0)).f18765a);
            }
        }
        JSONObject jSONObject = new JSONObject();
        int af = com.xunmeng.pinduoduo.order.utils.a.af(this.e);
        try {
            jSONObject.put("label_id", af);
            jSONObject.put("order_goods_ids", jSONArray);
        } catch (JSONException e) {
            Logger.e("OrderAdapter", e);
        }
        Logger.logI("OrderAdapter", "goodsIds size:" + jSONArray.length() + ", labelId:" + af, "0");
        return jSONObject;
    }

    public a(OrderFragment orderFragment, boolean z, RecyclerView recyclerView, int i) {
        int i2 = -1;
        this.ab.add(9999).add(15, new ICondition() { // from class: com.xunmeng.pinduoduo.order.a.a.4
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                if (a.this.n != null && a.this.o) {
                    return true;
                }
                return false;
            }
        }).add(5, new ICondition() { // from class: com.xunmeng.pinduoduo.order.a.a.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18665a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18665a, false, 10160);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                if (a.this.h || a.this.b || !com.xunmeng.pinduoduo.order.c.a.a(a.this.i) || l.u(a.this.d) <= 0) {
                    return false;
                }
                return a.this.j == null || (a.this.j.f18775a == null && a.this.j.b == null && a.this.j.c == null);
            }
        }).add(11, new ICondition() { // from class: com.xunmeng.pinduoduo.order.a.a.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18664a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18664a, false, 10157);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return a.this.h && i.a(a.this.k);
            }
        }).add(7, new ItemFlex.b() { // from class: com.xunmeng.pinduoduo.order.a.a.15
            public static com.android.efix.a b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 10167);
                if (c.f1422a) {
                    return ((Integer) c.b).intValue();
                }
                if (a.this.C() || a.this.s || a.this.b) {
                    return 0;
                }
                return l.u(a.this.m);
            }
        }).add(8, new ICondition() { // from class: com.xunmeng.pinduoduo.order.a.a.14

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18663a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18663a, false, 10168);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return l.u(a.this.m) == 0 && a.this.e == 4 && a.this.j != null;
            }
        }).add(1, this.d).add(12, new ICondition() { // from class: com.xunmeng.pinduoduo.order.a.a.13

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18662a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18662a, false, 10165);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return !com.aimi.android.common.auth.b.S() && !com.xunmeng.pinduoduo.order.utils.a.a() && a.this.e == 3 && com.xunmeng.pinduoduo.order.c.l.b(a.this.l);
            }
        }).add(2, new ICondition() { // from class: com.xunmeng.pinduoduo.order.a.a.12

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18661a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18661a, false, 10166);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                if (a.this.e == 4 && !a.this.b && j.a(a.this.p)) {
                    return false;
                }
                return l.u(a.this.d) == 0 || (l.u(a.this.d) == 1 && a.this.C());
            }
        }).add(10, new ICondition() { // from class: com.xunmeng.pinduoduo.order.a.a.11

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18660a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18660a, false, 10164);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return j.a(a.this.p) && a.this.e == 4 && !a.this.b;
            }
        }).add(6, new ICondition() { // from class: com.xunmeng.pinduoduo.order.a.a.10

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18659a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18659a, false, 10162);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                if (a.this.e != 4 || a.this.b || !j.a(a.this.p)) {
                    if (!a.this.g.y() || l.u(a.this.d) <= 0 || a.this.h) {
                        return false;
                    }
                    if (l.u(a.this.d) == 1 && a.this.C()) {
                        return false;
                    }
                }
                return true;
            }
        }).add(9, new ICondition() { // from class: com.xunmeng.pinduoduo.order.a.a.9

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18670a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18670a, false, 10163);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return a.this.g.y();
            }
        }).add(9998, new ICondition() { // from class: com.xunmeng.pinduoduo.order.a.a.8

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18669a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18669a, false, 10158);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return !a.this.g.y();
            }
        }).build();
        this.v = false;
        this.w = new com.xunmeng.pinduoduo.order.d.b(this, 1);
        this.x = new com.xunmeng.pinduoduo.order.d.b(this, 2);
        this.y = new com.xunmeng.pinduoduo.order.d.b(this, 3);
        this.g = orderFragment;
        this.h = z;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                i2 = 102;
                            }
                        } else {
                            i2 = ConversationInfo.CONVERSATION_SUB_TYPE_MALL;
                        }
                    } else {
                        i2 = ErrorCode.EVENT_TRANSFER_ERROR;
                    }
                } else {
                    i2 = 103;
                }
            } else {
                i2 = 101;
            }
        } else {
            i2 = 100;
        }
        this.ac = LayoutInflater.from(orderFragment.getContext());
        this.q = new com.xunmeng.android_ui.smart_list.business.bottom_recommend.a().i(this).j(recyclerView).m(i2).l(z ? 8 : 6).k(new com.xunmeng.android_ui.smart_list.a() { // from class: com.xunmeng.pinduoduo.order.a.a.5
            @Override // com.xunmeng.android_ui.smart_list.a
            public BaseFragment i() {
                return a.this.g;
            }

            @Override // com.xunmeng.android_ui.smart_list.a
            public IDataLoaderStateListener r() {
                return a.this.g;
            }

            @Override // com.xunmeng.android_ui.smart_list.a
            public int f() {
                return 0;
            }
        }).p();
        this.ag = new y(at(this.ab));
    }
}
