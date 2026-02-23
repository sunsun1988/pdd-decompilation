package com.xunmeng.pinduoduo.personal_center;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.android_ui.smart_list.SmartListDelegateAdapter;
import com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_badge.a;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;
import com.xunmeng.pinduoduo.home.base.entity.HomeTabList;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.personal_center.c.d;
import com.xunmeng.pinduoduo.personal_center.c.h;
import com.xunmeng.pinduoduo.personal_center.c.n;
import com.xunmeng.pinduoduo.personal_center.c.o;
import com.xunmeng.pinduoduo.personal_center.c.s;
import com.xunmeng.pinduoduo.personal_center.c.t;
import com.xunmeng.pinduoduo.personal_center.c.u;
import com.xunmeng.pinduoduo.personal_center.c.v;
import com.xunmeng.pinduoduo.personal_center.entity.BannerResult;
import com.xunmeng.pinduoduo.personal_center.entity.IconConfig;
import com.xunmeng.pinduoduo.personal_center.entity.IntroInfo;
import com.xunmeng.pinduoduo.personal_center.entity.MonthCardInfo;
import com.xunmeng.pinduoduo.personal_center.entity.OrderBannerData;
import com.xunmeng.pinduoduo.personal_center.entity.PersonalInfo;
import com.xunmeng.pinduoduo.personal_center.entity.UserBannerData;
import com.xunmeng.pinduoduo.personal_center.entity.WalletInfo;
import com.xunmeng.pinduoduo.personal_center.entity.e;
import com.xunmeng.pinduoduo.personal_center.entity.f;
import com.xunmeng.pinduoduo.personal_center.entity.j;
import com.xunmeng.pinduoduo.personal_center.util.g;
import com.xunmeng.pinduoduo.personal_center.util.k;
import com.xunmeng.pinduoduo.personal_center.util.p;
import com.xunmeng.pinduoduo.personal_center.view.OrderItemView;
import com.xunmeng.pinduoduo.personal_center.view.UserInfoItemView;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends BaseLoadingListAdapter implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f19097a;
    private static final Byte aa = (byte) 1;
    private static final Byte ab = (byte) 3;
    private static final Byte ac = (byte) 2;
    private static final Byte ad = (byte) 5;
    private f ae;
    private e af;
    private Context ag;
    private PersonalFragment ah;
    private RecyclerView ai;
    private LayoutInflater aj;
    private g ak;
    private k al;
    private com.xunmeng.pinduoduo.personal_center.c.b.b am;
    private final boolean ap;
    private a aq;
    private com.xunmeng.pinduoduo.personal_center.view.c ar;
    private com.xunmeng.pinduoduo.arch.foundation.a.e as;
    private com.xunmeng.pinduoduo.personal_center.entity.b at;
    private com.xunmeng.pinduoduo.personal_center.d.a au;
    private boolean av;
    private boolean aw;
    private HomeTabList ax;
    public BannerResult b;
    public com.xunmeng.pinduoduo.personal_center.entity.g c;
    public f d;
    public JSONObject e;
    public OrderBannerData g;
    public UserBannerData h;
    public SmartListDelegateAdapter j;
    public ItemFlex l;
    public com.xunmeng.pinduoduo.personal_center.c.b.a m;
    public com.xunmeng.pinduoduo.personal_center.c.a.a n;
    public WalletInfo f = new WalletInfo();
    public com.xunmeng.pinduoduo.personal_center.entity.k i = new com.xunmeng.pinduoduo.personal_center.entity.k();
    private List<com.xunmeng.pinduoduo.personal_center.tenIcon.e> an = new ArrayList();
    private List<com.xunmeng.pinduoduo.personal_center.f.b> ao = new ArrayList();
    public List<DynamicViewEntity> k = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(final PersonalFragment personalFragment, RecyclerView recyclerView, g gVar, k kVar, a aVar, com.xunmeng.pinduoduo.personal_center.view.c cVar, com.xunmeng.pinduoduo.arch.foundation.a.e<PDDFragment> eVar) {
        boolean S = com.aimi.android.common.auth.b.S();
        this.ap = S;
        ItemFlex itemFlex = new ItemFlex();
        this.l = itemFlex;
        if (!S) {
            itemFlex.add(8).add(19, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.16
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    if (l.u(c.this.k) == 2) {
                        return true;
                    }
                    return false;
                }
            }).add(1).add(2, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.12
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    return d.f(c.this.g);
                }
            }).add(11, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.15
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    if (c.this.c != null && c.this.c.j()) {
                        return false;
                    }
                    return v.a(c.this.f);
                }
            }).add(3, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.14
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    if (c.this.c != null && c.this.c.j()) {
                        return false;
                    }
                    return true;
                }
            }).add(17, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.13
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    if (c.this.c != null && c.this.c.k()) {
                        return true;
                    }
                    return false;
                }
            }).add(18, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.11
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    if (c.this.c != null && c.this.c.l()) {
                        return true;
                    }
                    return false;
                }
            }).add(15, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.10
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    if (c.this.c != null && c.this.c.j()) {
                        return false;
                    }
                    return t.d(c.this.h);
                }
            }).add(4, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.9
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    if (c.this.c != null && c.this.c.i()) {
                        return false;
                    }
                    return true;
                }
            }).add(16, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.8
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    if (c.this.c != null && c.this.c.i()) {
                        return true;
                    }
                    return false;
                }
            }).add(5, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.4
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    return com.xunmeng.pinduoduo.personal_center.c.a.c(c.this.b);
                }
            }).add(12, new ItemFlex.b() { // from class: com.xunmeng.pinduoduo.personal_center.c.1
                @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
                public int a() {
                    return c.this.j.getItemCount();
                }
            }).build();
        } else {
            ItemFlex itemFlex2 = new ItemFlex();
            this.l = itemFlex2;
            itemFlex2.add(8).add(14).add(1, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.3
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    return false;
                }
            }).add(2, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.2
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    return false;
                }
            }).add(11, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.22
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    return false;
                }
            }).add(3, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.21
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    return false;
                }
            }).add(4, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.20
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    return false;
                }
            }).add(5, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.19
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    return false;
                }
            }).add(12, new ItemFlex.b() { // from class: com.xunmeng.pinduoduo.personal_center.c.18
                @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
                public int a() {
                    if (com.xunmeng.pinduoduo.personal_center.util.e.h() && c.this.j != null) {
                        return c.this.j.getItemCount();
                    }
                    return 0;
                }
            }).add(9997, new ICondition() { // from class: com.xunmeng.pinduoduo.personal_center.c.17
                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    return false;
                }
            }).build();
        }
        this.av = false;
        this.aw = false;
        this.ah = personalFragment;
        this.ag = personalFragment.getActivity();
        this.ai = recyclerView;
        this.al = kVar;
        this.aq = aVar;
        this.ar = cVar;
        this.as = eVar;
        this.ak = gVar;
        this.am = new com.xunmeng.pinduoduo.personal_center.c.b.b();
        this.aj = LayoutInflater.from(this.ag);
        Logger.logI("PersonalAdapter", "is elder mode:" + S, "0");
        this.al.t();
        this.j = new com.xunmeng.android_ui.smart_list.business.bottom_recommend.a().i(this).h(recyclerView).l(2).n(true).k(new com.xunmeng.android_ui.smart_list.a() { // from class: com.xunmeng.pinduoduo.personal_center.c.5
            @Override // com.xunmeng.android_ui.smart_list.a
            public int f() {
                return c.this.l.getPositionStart(12);
            }

            @Override // com.xunmeng.android_ui.smart_list.a
            public int h() {
                return personalFragment.j();
            }

            @Override // com.xunmeng.android_ui.smart_list.a
            public BaseFragment i() {
                return personalFragment;
            }

            @Override // com.xunmeng.android_ui.smart_list.a
            public IDataLoaderStateListener r() {
                return personalFragment;
            }
        }).p();
        this.al.u();
        this.c = g.h().k();
        ay(g.h().l());
    }

    private void aA(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, f19097a, false, 10590).f1422a) {
            return;
        }
        if (viewHolder instanceof u) {
            ((u) viewHolder).c(null, this.e);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.personal_center.c.l) {
            ((com.xunmeng.pinduoduo.personal_center.c.l) viewHolder).b(null, this.e);
        } else if (viewHolder instanceof h) {
            ((h) viewHolder).c(this.e);
        }
    }

    private void aB(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, f19097a, false, 10591).f1422a) {
            return;
        }
        if (viewHolder instanceof u) {
            ((u) viewHolder).d(this.ae);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.personal_center.c.l) {
            ((com.xunmeng.pinduoduo.personal_center.c.l) viewHolder).e(this.ae);
        }
    }

    private RecyclerView.ViewHolder aC(RecyclerView.ViewHolder viewHolder) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewHolder}, this, f19097a, false, 10593);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        if (viewHolder.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) viewHolder.itemView.getLayoutParams()).c(true);
        }
        return viewHolder;
    }

    private void aD(int i, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f19097a, false, 10603).f1422a) {
            return;
        }
        int positionStart = this.l.getPositionStart(i);
        if (z && z2) {
            notifyItemChanged(positionStart);
        } else if (z) {
            notifyItemRemoved(positionStart);
        } else if (z2) {
            notifyItemInserted(positionStart);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074mW\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(positionStart), Integer.valueOf(i));
    }

    private void aE() {
        List<IconConfig> arrayList;
        boolean z;
        JSONObject jSONObject;
        int i;
        Object obj;
        if (com.android.efix.d.c(new Object[0], this, f19097a, false, 10609).f1422a || this.ap) {
            return;
        }
        f fVar = this.ae;
        if (fVar != null) {
            arrayList = fVar.p(this.e);
        } else {
            arrayList = new ArrayList<>();
        }
        f fVar2 = this.ae;
        if (fVar2 != null && fVar2.i) {
            z = true;
        } else {
            z = false;
        }
        if (l.u(arrayList) > 0) {
            for (int i2 = 0; i2 < l.u(arrayList); i2++) {
                IconConfig iconConfig = (IconConfig) l.y(arrayList, i2);
                if (iconConfig != null) {
                    JSONObject jSONObject2 = this.e;
                    if (jSONObject2 != null) {
                        jSONObject = jSONObject2.optJSONObject(iconConfig.getName());
                    } else {
                        jSONObject = null;
                    }
                    if (jSONObject != null && jSONObject.optInt("type") > 0) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    String str = "1";
                    if (com.xunmeng.pinduoduo.personal_center.util.a.c()) {
                        HashMap hashMap = new HashMap();
                        if (i != 0) {
                            obj = "1";
                        } else {
                            obj = "0";
                        }
                        l.I(hashMap, "has_reddot", obj);
                        l.I(hashMap, "page_el_sn", iconConfig.page_el_sn);
                        if (com.xunmeng.pinduoduo.personal_center.util.a.j()) {
                            if (!z) {
                                str = "0";
                            }
                            l.I(hashMap, "from_cache", str);
                        }
                        p.a(hashMap, iconConfig.trackInfo);
                        EventTrackSafetyUtils.trackEvent(this.ah, new EventWrapper(EventStat.Op.IMPR), hashMap);
                    } else {
                        IEventTrack.Builder append = ITracker.event().with(this.ah).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(iconConfig.page_el_sn)).append("has_reddot", i);
                        if (com.xunmeng.pinduoduo.personal_center.util.a.j()) {
                            if (!z) {
                                str = "0";
                            }
                            append.append("from_cache", str);
                        }
                        append.impr().track();
                    }
                }
            }
        }
    }

    private void ay(j jVar) {
        if (!com.android.efix.d.c(new Object[]{jVar}, this, f19097a, false, 10587).f1422a && jVar != null && jVar.d != null) {
            this.k.clear();
            Iterator V = l.V(jVar.d);
            while (V.hasNext()) {
                this.k.add(((com.xunmeng.pinduoduo.personal_center.entity.d) V.next()).f());
            }
            this.am.a(l.u(this.k) == 2);
        }
    }

    public void A() {
        this.aw = false;
        this.av = false;
    }

    public void B() {
        List<IconConfig> list;
        int i;
        if (!com.android.efix.d.c(new Object[0], this, f19097a, false, 10608).f1422a && !this.ap && this.aw && this.av) {
            if (!com.xunmeng.pinduoduo.personal_center.util.a.j()) {
                aE();
            }
            f fVar = this.ae;
            if (fVar != null) {
                list = fVar.j();
            } else {
                list = null;
            }
            if (list != null && !list.isEmpty()) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    IconConfig iconConfig = (IconConfig) V.next();
                    if (iconConfig != null) {
                        JSONObject optJSONObject = this.e.optJSONObject(iconConfig.getName());
                        if (optJSONObject != null) {
                            i = optJSONObject.optInt("number");
                        } else {
                            i = 0;
                        }
                        iconConfig.number = i;
                        ITracker.event().with(this.ah).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(iconConfig.page_el_sn)).append("badge_num", i).impr().track();
                    }
                }
            }
            ITracker.event().with(this.ah).pageElSn(99994).impr().track();
        }
    }

    public void C(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, f19097a, false, 10610).f1422a) {
            return;
        }
        this.e = jSONObject;
        this.aw = true;
        int az = az();
        Byte b = aa;
        notifyItemChanged(az, b);
        notifyItemChanged(this.l.getPositionStart(1), b);
        com.xunmeng.pinduoduo.personal_center.entity.g gVar = this.c;
        if (gVar != null && gVar.k()) {
            notifyItemChanged(this.l.getPositionStart(17));
        } else {
            com.xunmeng.pinduoduo.personal_center.entity.g gVar2 = this.c;
            if (gVar2 != null && gVar2.l()) {
                notifyItemChanged(this.l.getPositionStart(18));
            } else {
                notifyItemChanged(this.l.getPositionStart(3), b);
            }
        }
        com.xunmeng.pinduoduo.personal_center.entity.g gVar3 = this.c;
        if (gVar3 != null && gVar3.i()) {
            notifyItemChanged(this.l.getPositionStart(16), b);
        } else {
            notifyItemChanged(this.l.getPositionStart(4), b);
        }
    }

    public void D(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, f19097a, false, 10611).f1422a) {
            return;
        }
        Logger.logI("PersonalAdapter", "updateRedDot: " + jSONObject, "0");
        if (this.e != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    this.e.putOpt(next, jSONObject.optJSONObject(next));
                } catch (JSONException e) {
                    Logger.e("PersonalAdapter", e);
                }
            }
            C(this.e);
            return;
        }
        C(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void F() {
        if (com.android.efix.d.c(new Object[0], this, f19097a, false, 10613).f1422a) {
            return;
        }
        this.i.d();
        this.g = null;
        this.ae = null;
        this.c = null;
        this.e = null;
        this.f = null;
        this.h = null;
        com.xunmeng.pinduoduo.personal_center.c.b.a aVar = this.m;
        if (aVar != null) {
            aVar.n();
        }
        Logger.logI("PersonalAdapter", "logout cland data, mHeaderData:" + this.i + " mGroupOrderData:" + this.g + " mIconData:" + this.ae + " mRedData:" + this.e + " mWalletBannerData:" + this.f, "0");
        notifyDataSetChanged();
    }

    public void G(OrderBannerData orderBannerData) {
        List<IconConfig> list;
        if (com.android.efix.d.c(new Object[]{orderBannerData}, this, f19097a, false, 10614).f1422a) {
            return;
        }
        boolean f = d.f(this.g);
        boolean f2 = d.f(orderBannerData);
        this.g = orderBannerData;
        if (!f && f2) {
            notifyItemInserted(this.l.getPositionStart(2));
        } else if (f && f2) {
            notifyItemChanged(this.l.getPositionStart(2));
        } else if (f) {
            notifyItemRemoved(this.l.getPositionStart(2));
        }
        if (StringUtil.isEmpty(this.g.getAppName())) {
            this.g.setIndex(-1);
            return;
        }
        f fVar = this.ae;
        if (fVar != null) {
            list = fVar.j();
        } else {
            list = null;
        }
        if (list != null && l.u(list) > 0) {
            for (int i = 0; i < l.u(list); i++) {
                IconConfig iconConfig = (IconConfig) l.y(list, i);
                if (iconConfig != null && TextUtils.equals(iconConfig.name, this.g.getAppName())) {
                    this.g.setIndex(i);
                    return;
                }
            }
        }
    }

    public void H() {
        if (com.android.efix.d.c(new Object[0], this, f19097a, false, 10615).f1422a) {
            return;
        }
        notifyItemChanged(az());
    }

    public void I() {
        if (com.android.efix.d.c(new Object[0], this, f19097a, false, 10616).f1422a) {
            return;
        }
        notifyItemChanged(az(), ad);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean J() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f19097a, false, 10617);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return getItemViewType(com.xunmeng.pinduoduo.personal_center.util.e.b(this.ai)) == 45002;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f19097a, false, 10618);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.personal_center.util.e.b(this.ai) == az();
    }

    public void L(MonthCardInfo monthCardInfo) {
        if (com.android.efix.d.c(new Object[]{monthCardInfo}, this, f19097a, false, 10619).f1422a) {
            return;
        }
        this.i.f19191a = monthCardInfo;
        com.xunmeng.pinduoduo.personal_center.util.l.e(this.i.f19191a.getDisplay());
        H();
    }

    public void M(IntroInfo introInfo) {
        if (com.android.efix.d.c(new Object[]{introInfo}, this, f19097a, false, 10620).f1422a) {
            return;
        }
        this.i.b = introInfo;
        ThreadPool.getInstance().ioTask(ThreadBiz.Personal, "PersonalAdapter#setIntro", new com.xunmeng.pinduoduo.personal_center.util.c(introInfo, 1));
    }

    public void N(UserBannerData userBannerData) {
        List<IconConfig> list;
        if (com.android.efix.d.c(new Object[]{userBannerData}, this, f19097a, false, 10621).f1422a) {
            return;
        }
        boolean d = t.d(this.h);
        boolean d2 = t.d(userBannerData);
        this.h = userBannerData;
        if (!d && d2) {
            notifyItemInserted(this.l.getPositionStart(15));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074nX", "0");
        } else if (d && d2) {
            notifyItemChanged(this.l.getPositionStart(15));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074nY", "0");
        } else if (d) {
            notifyItemRemoved(this.l.getPositionStart(15));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074nZ", "0");
        }
        UserBannerData userBannerData2 = this.h;
        if (userBannerData2 == null) {
            return;
        }
        if (TextUtils.isEmpty(userBannerData2.name)) {
            this.h.index = -1;
            return;
        }
        f fVar = this.ae;
        if (fVar != null) {
            list = fVar.k();
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < l.u(list); i++) {
                IconConfig iconConfig = (IconConfig) l.y(list, i);
                if (iconConfig != null && TextUtils.equals(iconConfig.name, this.h.name)) {
                    this.h.index = i;
                    return;
                }
            }
        }
    }

    public void O(WalletInfo walletInfo) {
        if (com.android.efix.d.c(new Object[]{walletInfo}, this, f19097a, false, 10622).f1422a) {
            return;
        }
        if (walletInfo != null) {
            String title = walletInfo.getTitle();
            boolean b = com.xunmeng.pinduoduo.app_dynamic_view.a.a.b(walletInfo.getDynamicTemplateEntity());
            boolean b2 = com.xunmeng.pinduoduo.app_dynamic_view.e.e.b(walletInfo);
            walletInfo.setCacheTime(com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()));
            Logger.logI("PersonalAdapter", "walletDataValid walletInfo.getTitle():" + title + ", isLegalTemplate:" + b2 + ", isLegoV8:" + b, "0");
            Logger.logI("PersonalAdapter", walletInfo.getJsonSimpleLog(), "0");
        }
        boolean a2 = v.a(this.f);
        boolean a3 = v.a(walletInfo);
        if (!a2 && a3) {
            notifyItemInserted(this.l.getPositionStart(11));
        } else if (a2 && a3) {
            notifyItemChanged(this.l.getPositionStart(11));
        } else if (a2) {
            notifyItemRemoved(this.l.getPositionStart(11));
        }
        this.f = walletInfo;
        com.xunmeng.pinduoduo.personal_center.util.l.g(a3);
    }

    public void P(com.xunmeng.pinduoduo.personal_center.entity.b bVar) {
        List<IconConfig> list;
        if (com.android.efix.d.c(new Object[]{bVar}, this, f19097a, false, 10623).f1422a) {
            return;
        }
        this.at = bVar;
        notifyItemChanged(this.l.getPositionStart(1));
        if (TextUtils.isEmpty(this.at.c)) {
            this.at.f = -1;
            return;
        }
        f fVar = this.ae;
        if (fVar != null) {
            list = fVar.j();
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < l.u(list); i++) {
                IconConfig iconConfig = (IconConfig) l.y(list, i);
                if (iconConfig != null && TextUtils.equals(iconConfig.name, this.at.c)) {
                    this.at.f = i;
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R(HomeTabList homeTabList, boolean z) {
        if (com.android.efix.d.c(new Object[]{homeTabList, new Byte(z ? (byte) 1 : (byte) 0)}, this, f19097a, false, 10624).f1422a) {
            return;
        }
        this.ax = homeTabList;
        if (z) {
            notifyDataSetChanged();
        }
    }

    public void S() {
        if (!com.android.efix.d.c(new Object[0], this, f19097a, false, 10625).f1422a && this.ap) {
            notifyItemChanged(1);
        }
    }

    public void T(boolean z) {
        SmartListDelegateAdapter smartListDelegateAdapter;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f19097a, false, 10626).f1422a && (smartListDelegateAdapter = this.j) != null) {
            smartListDelegateAdapter.setClassicalRecTitleVisibility(z);
        }
    }

    public void U(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f19097a, false, 10627).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.personal_center.util.h.a(i);
        ThreadPool.getInstance().ioTask(ThreadBiz.Personal, "PersonalAdapter#setCompressZone", new com.xunmeng.pinduoduo.personal_center.util.c(Integer.valueOf(i), 3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void W() {
        if (com.android.efix.d.c(new Object[0], this, f19097a, false, 10628).f1422a) {
            return;
        }
        setCurrentChildRecyclerView(null);
        this.j.finish();
    }

    public void X(PersonalInfo personalInfo) {
        if (com.android.efix.d.c(new Object[]{personalInfo}, this, f19097a, false, 10629).f1422a) {
            return;
        }
        this.d = personalInfo.getIconData();
        this.i.f19191a = personalInfo.getMonthCardInfo();
        this.f = personalInfo.getWalletInfo();
        try {
            this.e = com.xunmeng.pinduoduo.aop_defensor.k.a(personalInfo.getRedDot().toString());
        } catch (JSONException e) {
            Logger.e("PersonalAdapter", e);
        }
        if (com.xunmeng.pinduoduo.personal_center.util.e.j()) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Personal, "PersonalAdapter#setElderData", new Runnable() { // from class: com.xunmeng.pinduoduo.personal_center.c.7

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f19113a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f19113a, false, 22607).f1422a) {
                        return;
                    }
                    Logger.logI("PersonalAdapter", "setElderData, iconData:" + JSONFormatUtils.toJson(c.this.d), "0");
                    Logger.logI("PersonalAdapter", "setElderData, monthCardInfo:" + JSONFormatUtils.toJson(c.this.i.f19191a) + ", walletInfo:" + JSONFormatUtils.toJson(c.this.f), "0");
                    StringBuilder sb = new StringBuilder();
                    sb.append("setElderData, redDot:");
                    sb.append(JSONFormatUtils.toJson(c.this.e));
                    Logger.logI("PersonalAdapter", sb.toString(), "0");
                }
            });
        }
        notifyItemChanged(0);
        notifyItemChanged(1);
    }

    public int[] Z(String str) {
        char c;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, f19097a, false, 10630);
        if (c2.f1422a) {
            return (int[]) c2.b;
        }
        int[] iArr = new int[2];
        int i = l.i(str);
        if (i != -1612654376) {
            if (i != 1050790300) {
                if (i == 1247844252 && l.R(str, "foot_print")) {
                    c = 2;
                }
                c = 65535;
            } else {
                if (l.R(str, "favorite")) {
                    c = 1;
                }
                c = 65535;
            }
        } else {
            if (l.R(str, "my_orders")) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c == 1 || c == 2) {
                com.xunmeng.pinduoduo.personal_center.entity.g gVar = this.c;
                if (gVar != null && gVar.j()) {
                    if (this.c.l()) {
                        iArr[0] = this.l.getPositionStart(18);
                        iArr[1] = ScreenUtil.dip2px(52.0f);
                    } else if (this.c.k()) {
                        iArr[0] = this.l.getPositionStart(17);
                    }
                } else {
                    iArr[0] = this.l.getPositionStart(3);
                }
                iArr[1] = l.b(iArr, 1) - this.ah.j();
            }
        } else {
            iArr[0] = this.l.getPositionStart(1);
            iArr[1] = -1;
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.xunmeng.pinduoduo.util.impr.Trackable> findTrackables(java.util.List<java.lang.Integer> r6) {
        /*
            r5 = this;
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r0[r1] = r6
            com.android.efix.a r2 = com.xunmeng.pinduoduo.personal_center.c.f19097a
            r3 = 10600(0x2968, float:1.4854E-41)
            com.android.efix.e r0 = com.android.efix.d.c(r0, r5, r2, r1, r3)
            boolean r1 = r0.f1422a
            if (r1 == 0) goto L17
            java.lang.Object r6 = r0.b
            java.util.List r6 = (java.util.List) r6
            return r6
        L17:
            if (r6 == 0) goto L99
            int r0 = com.xunmeng.pinduoduo.aop_defensor.l.u(r6)
            if (r0 != 0) goto L21
            goto L99
        L21:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r1 = com.xunmeng.pinduoduo.personal_center.util.a.j()
            if (r1 == 0) goto L51
            java.util.Iterator r1 = com.xunmeng.pinduoduo.aop_defensor.l.V(r6)
        L30:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L51
            java.lang.Object r2 = r1.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = com.xunmeng.pinduoduo.aop_defensor.p.b(r2)
            int r2 = r5.getItemViewType(r2)
            r3 = 4
            if (r2 != r3) goto L30
            com.xunmeng.pinduoduo.personal_center.tenIcon.e r1 = new com.xunmeng.pinduoduo.personal_center.tenIcon.e
            com.xunmeng.pinduoduo.personal_center.entity.f r2 = r5.ae
            r1.<init>(r2)
            r0.add(r1)
        L51:
            java.util.Iterator r1 = com.xunmeng.pinduoduo.aop_defensor.l.V(r6)
        L55:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L8d
            java.lang.Object r2 = r1.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = com.xunmeng.pinduoduo.aop_defensor.p.b(r2)
            int r3 = r5.getItemViewType(r2)
            r4 = 17
            if (r3 == r4) goto L71
            r4 = 18
            if (r3 != r4) goto L55
        L71:
            android.support.v7.widget.RecyclerView r1 = r5.ai
            android.support.v7.widget.RecyclerView$ViewHolder r1 = r1.findViewHolderForAdapterPosition(r2)
            boolean r2 = r1 instanceof com.xunmeng.pinduoduo.personal_center.f.a
            if (r2 == 0) goto L8d
            com.xunmeng.pinduoduo.personal_center.f.b r2 = new com.xunmeng.pinduoduo.personal_center.f.b
            com.xunmeng.pinduoduo.personal_center.entity.g r3 = r5.c
            android.content.Context r4 = r5.ag
            com.xunmeng.pinduoduo.personal_center.f.a r1 = (com.xunmeng.pinduoduo.personal_center.f.a) r1
            java.util.Map r1 = r1.j()
            r2.<init>(r3, r4, r1)
            r0.add(r2)
        L8d:
            com.xunmeng.android_ui.smart_list.SmartListDelegateAdapter r1 = r5.j
            java.util.List r6 = r1.findTrackables(r6)
            if (r6 == 0) goto L98
            r0.addAll(r6)
        L98:
            return r0
        L99:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.personal_center.c.findTrackables(java.util.List):java.util.List");
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f19097a, false, 10594);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.l.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f19097a, false, 10595);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (i == az()) {
            if (this.ap) {
                return 13;
            }
            return this.am.c();
        }
        int itemViewType = this.l.getItemViewType(i);
        if (itemViewType == 12) {
            return this.j.getItemViewType(i);
        }
        return itemViewType;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public boolean isFirstPageLoaded() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f19097a, false, 10598);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.j.getGoodsListSize() > 0;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, f19097a, false, 10599).f1422a) {
            return;
        }
        super.onBindLoadingFooter(viewHolder);
        if (viewHolder instanceof LoadingFooterHolder) {
            this.loadingFooterHolder = (LoadingFooterHolder) viewHolder;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i), list}, this, f19097a, false, 10588).f1422a) {
            return;
        }
        super.onBindViewHolder(viewHolder, i);
        if (list.isEmpty()) {
            if (viewHolder instanceof com.xunmeng.pinduoduo.personal_center.c.a) {
                ((com.xunmeng.pinduoduo.personal_center.c.a) viewHolder).d(this.b, this.ah.getListId());
                return;
            } else if (viewHolder instanceof h) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074m7", "0");
                ((h) viewHolder).b(this.ae, this.c, this.e);
                k kVar = this.al;
                if (kVar != null) {
                    kVar.p();
                    return;
                }
                return;
            } else if (viewHolder instanceof d) {
                ((d) viewHolder).g(this.g);
                return;
            } else if (viewHolder instanceof t) {
                ((t) viewHolder).e(this.h);
                return;
            } else if (viewHolder instanceof u) {
                ((u) viewHolder).c(this.ae, this.e);
                return;
            } else if (viewHolder instanceof n) {
                ((n) viewHolder).d(this.c, this.e);
                return;
            } else if (viewHolder instanceof o) {
                ((o) viewHolder).d(this.c, this.e);
                return;
            } else if (viewHolder instanceof com.xunmeng.pinduoduo.personal_center.c.l) {
                com.xunmeng.pinduoduo.personal_center.c.l lVar = (com.xunmeng.pinduoduo.personal_center.c.l) viewHolder;
                lVar.b(this.ae, this.e);
                com.xunmeng.pinduoduo.personal_center.entity.b bVar = this.at;
                if (bVar != null && bVar.f != -1) {
                    com.xunmeng.pinduoduo.personal_center.view.c cVar = this.ar;
                    com.xunmeng.pinduoduo.personal_center.entity.b bVar2 = this.at;
                    cVar.z(bVar2, lVar.c(bVar2.f), lVar.d());
                    return;
                }
                return;
            } else if (viewHolder instanceof s) {
                View a2 = ((s) viewHolder).a();
                if (a2 instanceof OrderItemView) {
                    OrderItemView orderItemView = (OrderItemView) a2;
                    orderItemView.c(this.ae, this.e);
                    com.xunmeng.pinduoduo.personal_center.entity.b bVar3 = this.at;
                    if (bVar3 != null && bVar3.f != -1) {
                        if (com.xunmeng.pinduoduo.personal_center.util.e.l()) {
                            int correctPositionY = orderItemView.getCorrectPositionY();
                            Logger.logI("PersonalAdapter", "getCorrectPositionY: " + correctPositionY, "0");
                            if (correctPositionY > 0) {
                                com.xunmeng.pinduoduo.personal_center.view.c cVar2 = this.ar;
                                com.xunmeng.pinduoduo.personal_center.entity.b bVar4 = this.at;
                                cVar2.z(bVar4, orderItemView.d(bVar4.f), correctPositionY);
                                this.at.f = -1;
                                return;
                            }
                            return;
                        }
                        com.xunmeng.pinduoduo.personal_center.view.c cVar3 = this.ar;
                        com.xunmeng.pinduoduo.personal_center.entity.b bVar5 = this.at;
                        cVar3.z(bVar5, orderItemView.d(bVar5.f), orderItemView.getPositionY());
                        return;
                    }
                    return;
                } else if (a2 instanceof UserInfoItemView) {
                    ((UserInfoItemView) a2).b(this.ae, this.e, this.af);
                    return;
                } else {
                    return;
                }
            } else if (viewHolder instanceof com.xunmeng.pinduoduo.personal_center.c.b.a) {
                com.xunmeng.pinduoduo.personal_center.entity.k kVar2 = this.i;
                if (this.m != viewHolder) {
                    z = true;
                }
                kVar2.e(z);
                com.xunmeng.pinduoduo.personal_center.d.a aVar = this.au;
                if (aVar != null) {
                    aVar.v(this.i.c);
                }
                com.xunmeng.pinduoduo.personal_center.c.b.a aVar2 = (com.xunmeng.pinduoduo.personal_center.c.b.a) viewHolder;
                this.m = aVar2;
                aVar2.x(this.i, this.e, this.ae);
                this.m.y(this.ax);
                return;
            } else if (viewHolder instanceof v) {
                ((v) viewHolder).b(this.f, this.ah.getListId());
                return;
            } else if (viewHolder instanceof com.xunmeng.pinduoduo.personal_center.c.a.a) {
                com.xunmeng.pinduoduo.personal_center.c.a.a aVar3 = (com.xunmeng.pinduoduo.personal_center.c.a.a) viewHolder;
                this.n = aVar3;
                aVar3.b(this.i);
                this.n.c(this.d);
                return;
            } else if (viewHolder instanceof com.xunmeng.pinduoduo.personal_center.c.a.c) {
                ((com.xunmeng.pinduoduo.personal_center.c.a.c) viewHolder).b(this.f, this.e, this.d);
                return;
            } else if (viewHolder instanceof com.xunmeng.pinduoduo.personal_center.c.b) {
                ((com.xunmeng.pinduoduo.personal_center.c.b) viewHolder).b(this.k);
                return;
            } else {
                this.j.onBindViewHolder(viewHolder, i);
                return;
            }
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Object next = V.next();
            if (next.equals(aa)) {
                aA(viewHolder);
            } else if (next.equals(ab)) {
                aB(viewHolder);
            } else if (next.equals(ac)) {
                NewEventTrackerUtils.with(this.ah).pageElSn(this.m.o()).append("badge", this.m.p()).impr().track();
            } else if (next.equals(ad)) {
                if (viewHolder instanceof com.xunmeng.pinduoduo.personal_center.c.b.a) {
                    ((com.xunmeng.pinduoduo.personal_center.c.b.a) viewHolder).w();
                } else if (viewHolder instanceof com.xunmeng.pinduoduo.personal_center.c.a.a) {
                    ((com.xunmeng.pinduoduo.personal_center.c.a.a) viewHolder).d();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f19097a, false, 10592);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        if (this.ap) {
            if (i == 13) {
                return aC(new com.xunmeng.pinduoduo.personal_center.c.a.a(this.aj.inflate(R.layout.pdd_res_0x7f0c03de, viewGroup, false), (ProductListView) this.ai));
            }
            if (i == 14) {
                return aC(new com.xunmeng.pinduoduo.personal_center.c.a.c(this.aj.inflate(R.layout.pdd_res_0x7f0c03df, viewGroup, false), this.ah));
            }
        } else if (i == 5) {
            return aC(new com.xunmeng.pinduoduo.personal_center.c.a(this.aj.inflate(R.layout.pdd_res_0x7f0c03dd, viewGroup, false)));
        } else {
            if (i != 4 && i != 16) {
                if (i == 3) {
                    com.xunmeng.pinduoduo.arch.foundation.a.a<String> aVar = new com.xunmeng.pinduoduo.arch.foundation.a.a<String>() { // from class: com.xunmeng.pinduoduo.personal_center.c.6
                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        /* renamed from: c */
                        public void a(String str) {
                            Logger.logI("PersonalAdapter", "click icon:" + str, "0");
                            if (com.xunmeng.pinduoduo.personal_center.util.e.p() && l.R("fav_bubble", str)) {
                                c.this.Y(null);
                                c cVar = c.this;
                                cVar.notifyItemChanged(cVar.l.getPositionStart(3));
                                return;
                            }
                            c.this.N(null);
                        }
                    };
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074mk", "0");
                    s sVar = new s((UserInfoItemView) this.ak.m(R.layout.pdd_res_0x7f0c03ee, viewGroup, false));
                    ((UserInfoItemView) sVar.a()).a(this.aq, aVar);
                    return aC(sVar);
                } else if (i == 17) {
                    n a2 = n.a(viewGroup);
                    a2.h(this.aq);
                    return aC(a2);
                } else if (i == 18) {
                    o a3 = o.a(viewGroup);
                    a3.h(this.aq);
                    return aC(a3);
                } else if (i == 15) {
                    if (com.xunmeng.pinduoduo.personal_center.util.a.b()) {
                        i2 = R.layout.pdd_res_0x7f0c03ed;
                    } else {
                        i2 = R.layout.pdd_res_0x7f0c03ec;
                    }
                    return aC(new t(this.ak.m(i2, viewGroup, false)));
                } else if (i == 1) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074mJ", "0");
                    s sVar2 = new s((OrderItemView) this.ak.m(R.layout.pdd_res_0x7f0c03eb, viewGroup, false));
                    ((OrderItemView) sVar2.a()).b(this.aq, this.ar);
                    return aC(sVar2);
                } else if (i == 2) {
                    return aC(new d(this.aj.inflate(R.layout.pdd_res_0x7f0c03e9, viewGroup, false)));
                } else {
                    if (i == this.am.c()) {
                        return aC(this.am.b(this.aj, this.ak, viewGroup, (ProductListView) this.ai, i, this.as));
                    }
                    if (i == 11) {
                        return aC(new v(this.ak.m(R.layout.pdd_res_0x7f0c03ef, viewGroup, false)));
                    }
                    if (i == 19) {
                        return aC(com.xunmeng.pinduoduo.personal_center.c.b.a(viewGroup));
                    }
                }
            } else {
                View m = this.ak.m(R.layout.pdd_res_0x7f0c03e7, viewGroup, false);
                a aVar2 = this.aq;
                k kVar = this.al;
                g gVar = this.ak;
                if (i == 16) {
                    z = true;
                } else {
                    z = false;
                }
                return aC(new h(m, aVar2, kVar, gVar, z));
            }
        }
        return this.j.onCreateHolder(viewGroup, i);
    }

    public void p(f fVar) {
        fVar.i = true;
        this.ae = fVar;
    }

    public void q(com.xunmeng.pinduoduo.personal_center.entity.g gVar) {
        gVar.f = true;
        this.c = gVar;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, f19097a, false, 10601).f1422a && list != null && l.u(list) != 0) {
            this.j.track(list);
            if (com.xunmeng.pinduoduo.personal_center.util.a.j()) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    Trackable trackable = (Trackable) V.next();
                    if ((trackable instanceof com.xunmeng.pinduoduo.personal_center.tenIcon.e) && !this.an.contains(trackable)) {
                        this.an.add((com.xunmeng.pinduoduo.personal_center.tenIcon.e) trackable);
                        aE();
                    }
                }
            }
            Iterator V2 = l.V(list);
            while (V2.hasNext()) {
                Trackable trackable2 = (Trackable) V2.next();
                if ((trackable2 instanceof com.xunmeng.pinduoduo.personal_center.f.b) && !this.ao.contains(trackable2)) {
                    this.ao.add((com.xunmeng.pinduoduo.personal_center.f.b) trackable2);
                    trackable2.track();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f19097a, false, 10631).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u() {
        if (com.android.efix.d.c(new Object[0], this, f19097a, false, 10589).f1422a) {
            return;
        }
        notifyItemChanged(az(), ac);
    }

    public boolean v(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f19097a, false, 10596);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.l.getItemViewType(i) == 12;
    }

    public int w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f19097a, false, 10597);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.l.getPositionStart(12);
    }

    public void x(BannerResult bannerResult) {
        if (com.android.efix.d.c(new Object[]{bannerResult}, this, f19097a, false, 10602).f1422a) {
            return;
        }
        boolean c = com.xunmeng.pinduoduo.personal_center.c.a.c(this.b);
        boolean c2 = com.xunmeng.pinduoduo.personal_center.c.a.c(bannerResult);
        this.b = bannerResult;
        if (!c && c2) {
            notifyItemInserted(this.l.getPositionStart(5));
        } else if (c && c2) {
            notifyItemChanged(this.l.getPositionStart(5));
        } else if (c) {
            notifyItemRemoved(this.l.getPositionStart(5));
        }
    }

    public void y(f fVar, com.xunmeng.pinduoduo.personal_center.entity.g gVar) {
        if (com.android.efix.d.c(new Object[]{fVar, gVar}, this, f19097a, false, 10605).f1422a) {
            return;
        }
        int count = this.l.getCount();
        this.av = true;
        if (fVar == null) {
            f i = com.xunmeng.pinduoduo.personal_center.util.l.i();
            if (i != null) {
                this.ae = i;
            }
        } else {
            ThreadPool.getInstance().ioTask(ThreadBiz.Personal, "PersonalAdapter#setIconCache", new com.xunmeng.pinduoduo.personal_center.util.c(fVar, 2));
            this.c = gVar;
            if (com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.personal_center.util.a.l())) {
                ThreadPool.getInstance().ioTask(ThreadBiz.Personal, "PersonalAdapter#setIconCache", new com.xunmeng.pinduoduo.personal_center.util.c(gVar, 4));
            }
            this.ae = fVar;
        }
        if (this.ae == null) {
            return;
        }
        com.xunmeng.pinduoduo.personal_center.entity.g gVar2 = this.c;
        if (gVar2 != null && (gVar2.j() || this.c.i())) {
            int count2 = this.l.getCount();
            String stringValue = AbTest.getStringValue("ab_personal_fix_revision_6910", "0");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074ng\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(count), Integer.valueOf(count2), stringValue);
            if (TextUtils.equals(stringValue, "1")) {
                notifyDataSetChanged();
                return;
            } else if (count != count2) {
                if (TextUtils.equals(stringValue, "2")) {
                    notifyItemRangeChanged(0, Math.max(count2, count));
                    return;
                } else {
                    notifyDataSetChanged();
                    return;
                }
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074nB\u0005\u0007%s", "0", Integer.valueOf(count2));
                notifyItemRangeChanged(0, count2);
                return;
            }
        }
        notifyItemChanged(this.l.getPositionStart(4));
        notifyItemChanged(this.l.getPositionStart(3), null);
        notifyItemChanged(this.l.getPositionStart(1), null);
        notifyItemChanged(az(), ab);
    }

    public void z(j jVar) {
        boolean z;
        if (com.android.efix.d.c(new Object[]{jVar}, this, f19097a, false, 10607).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.personal_center.util.a.p() && com.aimi.android.common.auth.b.K() && !com.aimi.android.common.auth.b.S()) {
            if (l.u(this.k) == 2) {
                z = true;
            } else {
                z = false;
            }
            this.k.clear();
            if (jVar != null && jVar.d != null && l.u(jVar.d) == 2) {
                Iterator V = l.V(jVar.d);
                while (V.hasNext()) {
                    this.k.add(((com.xunmeng.pinduoduo.personal_center.entity.d) V.next()).f());
                }
            }
            boolean z2 = l.u(this.k) == 2;
            this.am.a(z2);
            aD(19, z, z2);
            notifyItemChanged(8);
            ThreadPool.getInstance().ioTask(ThreadBiz.Personal, "PersonalAdapter#setTopCardDyData", new com.xunmeng.pinduoduo.personal_center.util.c(jVar, 5));
            return;
        }
        this.k.clear();
    }

    public void E() {
        String str;
        if (!com.android.efix.d.c(new Object[0], this, f19097a, false, 10612).f1422a && this.ae != null) {
            ArrayList arrayList = new ArrayList();
            List<IconConfig> k = this.ae.k();
            if (k != null) {
                arrayList.addAll(k);
            }
            List<IconConfig> j = this.ae.j();
            if (j != null) {
                arrayList.addAll(j);
            }
            Iterator V = l.V(arrayList);
            while (V.hasNext()) {
                IconConfig iconConfig = (IconConfig) V.next();
                if (iconConfig != null && (TextUtils.equals(iconConfig.name, CommentInfo.CARD_COMMENT) || TextUtils.equals(iconConfig.name, "order_un_comment"))) {
                    str = iconConfig.name;
                    break;
                }
            }
            str = com.pushsdk.a.d;
            a.C0390a g = com.xunmeng.pinduoduo.app_badge.a.g("badge_comment");
            if (g != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("type", 7);
                    jSONObject.put("number", g.g());
                    jSONObject2.put(str, jSONObject);
                    D(jSONObject2);
                    Logger.logI("PersonalAdapter", "localUpdateRedDot: " + jSONObject2.toString(), "0");
                } catch (JSONException e) {
                    Logger.e("PersonalAdapter", e);
                }
            }
        }
    }

    public boolean r() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    public com.xunmeng.pinduoduo.personal_center.widget.a t() {
        if (this.ap) {
            return this.n;
        }
        return this.m;
    }

    public void Q(com.xunmeng.pinduoduo.personal_center.d.a aVar) {
        this.au = aVar;
    }

    public void Y(e eVar) {
        this.af = eVar;
    }

    public void s(WalletInfo walletInfo) {
        this.f = walletInfo;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
    }

    private int az() {
        return 0;
    }

    public SmartListDelegateAdapter V() {
        return this.j;
    }

    public boolean o() {
        return this.ap;
    }
}
