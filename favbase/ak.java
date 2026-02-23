package com.xunmeng.pinduoduo.favbase;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.BottomRecPriceInfo;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener;
import com.xunmeng.android_ui.util.BottomRecPriceInfoTitan;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.favbase.apm.FavApmViewModel;
import com.xunmeng.pinduoduo.favbase.entity.DiscountInfo;
import com.xunmeng.pinduoduo.favbase.entity.FavGoodsNew;
import com.xunmeng.pinduoduo.favbase.entity.FavNewEntity;
import com.xunmeng.pinduoduo.favbase.entity.MergePayLimit;
import com.xunmeng.pinduoduo.favbase.entity.SkuInfo;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.favbase.model.FavViewModel;
import com.xunmeng.pinduoduo.favbase.same_goods.SameGoodsEntity;
import com.xunmeng.pinduoduo.favbase.same_goods.SameGoodsResponse;
import com.xunmeng.pinduoduo.favbase.same_goods.SameGoodsResultEntity;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ak extends com.xunmeng.pinduoduo.favbase.c.b<ao> implements BottomRecTitanPushListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f14979a;
    private static final Map<String, Map<String, Boolean>> be = new HashMap();
    private FavViewModel aT;
    private int aU;
    private boolean aV;
    private boolean aW;
    private String aX;
    private JSONObject aY;
    private String aZ;
    public FavListModel b;
    private List<com.xunmeng.pinduoduo.favbase.model.f> ba;
    private FavGoodsNew bb;
    private String bc;
    private BottomRecPriceInfoTitan bd;
    private final HashSet<String> bf;
    private com.xunmeng.pinduoduo.favbase.entity.j bg;
    private com.xunmeng.pinduoduo.favbase.entity.d bh;
    private boolean bi;
    private int bj;
    private String bk;
    public FavListAdapter c;
    public com.xunmeng.pinduoduo.favbase.k.a d;
    public int e;
    public String f;
    public com.xunmeng.pinduoduo.favbase.model.i g;
    public String h;
    public FragmentActivity i;
    public Bundle j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public List<FavGoodsNew> o;
    public FavNewEntity.b p;
    public Object q;
    public String r;
    public com.xunmeng.pinduoduo.favbase.g.a s;

    public static boolean ab(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f14979a, true, 6526);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ac(str) && bw(str) && bx(str);
    }

    public static boolean ac(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f14979a, true, 6527);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("fav_list", str)) {
            return com.xunmeng.pinduoduo.favbase.n.a.f();
        }
        return com.xunmeng.pinduoduo.favbase.n.a.g();
    }

    private void bl(boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f14979a, false, 6404).f1422a) {
            return;
        }
        bm(z, z2, false, this.j);
    }

    private void bm(boolean z, boolean z2, boolean z3, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0), bundle}, this, f14979a, false, 6409).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(this.r)) {
            this.r = String.valueOf(TimeStamp.getRealLocalTimeV2());
        }
        Logger.logI("FavListPresenter", "request_time=" + this.r, "0");
        if (this.aW) {
            if (!z3) {
                FragmentActivity activity = ((Fragment) this.aS).getActivity();
                this.i = activity;
                if (activity != null && ((Fragment) this.aS).isAdded() && this.e == 1) {
                    ((FavApmViewModel) ViewModelProviders.of(this.i).get(FavApmViewModel.class)).g();
                }
            }
            if (!z && z2 && this.e == 1 && this.aS != 0) {
                ((ao) this.aS).showLoading(com.pushsdk.a.d, LoadingType.TRANSPARENT.name);
            }
            com.xunmeng.pinduoduo.favbase.entity.d dVar = this.bh;
            if (!z3 && !com.xunmeng.pinduoduo.favbase.n.a.b(this.h)) {
                bn(dVar, z2, bundle);
            } else {
                bo(dVar, z2, bundle);
            }
        } else if (com.xunmeng.pinduoduo.favbase.n.a.b(this.h)) {
            if (com.xunmeng.pinduoduo.favbase.model.h.c(this.h)) {
                com.xunmeng.pinduoduo.favbase.k.a aVar = this.d;
                if (aVar != null) {
                    aVar.j(new ArrayList(), z2, this.g, bundle, false);
                    return;
                }
                return;
            }
            FavListAdapter favListAdapter = this.c;
            if (favListAdapter != null) {
                favListAdapter.setHasMorePage(false);
            }
        } else if (com.xunmeng.pinduoduo.favbase.model.h.c(this.h)) {
            com.xunmeng.pinduoduo.favbase.k.a aVar2 = this.d;
            if (aVar2 != null) {
                aVar2.h(this.g);
            }
        } else {
            FavListAdapter favListAdapter2 = this.c;
            if (favListAdapter2 != null) {
                favListAdapter2.setHasMorePage(false);
            }
        }
    }

    private boolean bp(List<Object> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f14979a, false, 6449);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.fastjs.utils.b.a(list)) {
            return false;
        }
        Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        return (y instanceof com.xunmeng.pinduoduo.favbase.entity.j) && ((com.xunmeng.pinduoduo.favbase.entity.j) y).m == 2;
    }

    private boolean bq(FavGoodsNew favGoodsNew) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{favGoodsNew}, this, f14979a, false, 6454);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.favbase.n.a.V() && !com.xunmeng.pinduoduo.fastjs.utils.b.a(favGoodsNew.getTopGoodsBanner());
    }

    private void bs() {
        if (com.android.efix.d.c(new Object[0], this, f14979a, false, 6456).f1422a) {
            return;
        }
        this.e = 1;
        this.bj = 1;
        this.bi = false;
        this.aZ = null;
        this.aV = false;
        this.aW = true;
        this.bb = null;
        this.ba = new ArrayList();
        this.bf.clear();
        this.n = false;
        this.m = false;
        this.aU = com.xunmeng.pinduoduo.favbase.f.b.b;
        this.q = null;
        this.bg = null;
        FavListAdapter favListAdapter = this.c;
        if (favListAdapter != null) {
            favListAdapter.L();
        }
    }

    private void bt() {
        com.xunmeng.pinduoduo.favbase.model.i iVar;
        if (!com.android.efix.d.c(new Object[0], this, f14979a, false, 6460).f1422a && (iVar = this.g) != null && iVar.f15184a) {
            this.e = this.g.b;
            this.aZ = this.g.c;
            this.aV = this.g.d;
            this.aW = this.g.e;
            this.bb = this.g.f;
            this.ba = this.g.g;
            com.xunmeng.pinduoduo.favbase.k.a aVar = this.d;
            if (aVar != null) {
                aVar.b = this.g.i;
                if (!TextUtils.isEmpty(this.g.j)) {
                    this.d.f15153a = this.g.j;
                }
            }
        }
    }

    private void bu() {
        if (com.android.efix.d.c(new Object[0], this, f14979a, false, 6472).f1422a) {
            return;
        }
        ((ao) this.aS).p();
        bs();
        if (com.aimi.android.common.util.j.l(((ao) this.aS).getContext())) {
            this.g = new com.xunmeng.pinduoduo.favbase.model.i();
        }
        com.xunmeng.pinduoduo.favbase.k.a aVar = this.d;
        if (aVar != null) {
            aVar.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bv */
    public void aR() {
        if (com.android.efix.d.c(new Object[0], this, f14979a, false, 6489).f1422a) {
            return;
        }
        bt();
        if (this.e == 1) {
            K();
        } else {
            bl(false, false);
        }
    }

    private static boolean bw(String str) {
        Boolean bool;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f14979a, true, 6529);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Map map = (Map) com.xunmeng.pinduoduo.aop_defensor.l.h(be, str);
        return (map == null || (bool = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "store_select")) == null || !com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) ? false : true;
    }

    private static boolean bx(String str) {
        Boolean bool;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f14979a, true, 6530);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Map map = (Map) com.xunmeng.pinduoduo.aop_defensor.l.h(be, str);
        return (map == null || (bool = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "render_cart_select_ui")) == null || !com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) ? false : true;
    }

    private void by() {
        if (com.android.efix.d.c(new Object[0], this, f14979a, false, 6532).f1422a) {
            return;
        }
        Map<String, Map<String, Boolean>> map = be;
        Map map2 = (Map) com.xunmeng.pinduoduo.aop_defensor.l.h(map, this.bc);
        if (map2 != null) {
            map2.clear();
            map.remove(this.bc);
        }
    }

    public void B(com.xunmeng.pinduoduo.favbase.entity.j jVar) {
        if (com.android.efix.d.c(new Object[]{jVar}, this, f14979a, false, 6462).f1422a) {
            return;
        }
        if (jVar != null) {
            this.aZ = jVar.o();
        } else {
            this.aZ = null;
        }
    }

    public void D(boolean z) {
        FavListAdapter favListAdapter;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f14979a, false, 6464).f1422a && (favListAdapter = this.c) != null) {
            favListAdapter.notifyDataSetChanged();
        }
    }

    public void E() {
        FavListAdapter favListAdapter;
        if (!com.android.efix.d.c(new Object[0], this, f14979a, false, 6466).f1422a && (favListAdapter = this.c) != null) {
            favListAdapter.notifyDataSetChanged();
        }
    }

    public void F(Integer num) {
        FavListAdapter favListAdapter;
        if (!com.android.efix.d.c(new Object[]{num}, this, f14979a, false, 6470).f1422a && (favListAdapter = this.c) != null) {
            favListAdapter.m(com.xunmeng.pinduoduo.aop_defensor.p.b(num));
        }
    }

    public void G(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f14979a, false, 6475).f1422a) {
            return;
        }
        bu();
        this.b.j = false;
        bl(z, true);
    }

    public void H() {
        if (com.android.efix.d.c(new Object[0], this, f14979a, false, 6478).f1422a) {
            return;
        }
        this.b.f = false;
        com.xunmeng.pinduoduo.favbase.k.b.g(this.h, this.aX, new CMTCallback<FavNewEntity>() { // from class: com.xunmeng.pinduoduo.favbase.ak.11

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14981a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, FavNewEntity favNewEntity) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), favNewEntity}, this, f14981a, false, 6255).f1422a) {
                    return;
                }
                if (favNewEntity != null) {
                    ak.this.o = favNewEntity.getList();
                    ak.this.m = true;
                    ak.this.I();
                    return;
                }
                ak.this.J();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f14981a, false, 6278).f1422a) {
                    return;
                }
                super.onFailure(exc);
                ak.this.aa("store_select", false, true);
                ak.this.J();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f14981a, false, 6262).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
                ak.this.aa("store_select", false, true);
                ak.this.J();
            }
        });
    }

    public void I() {
        List<MergePayLimit> c;
        if (!com.android.efix.d.c(new Object[0], this, f14979a, false, 6480).f1422a && this.n && this.m) {
            this.n = false;
            this.m = false;
            if (!bw(this.bc)) {
                J();
            } else if (U()) {
            } else {
                if (this.b.f) {
                    aa("store_select", false, true);
                    com.xunmeng.pinduoduo.favbase.n.w.d();
                    return;
                }
                List<FavGoodsNew> list = this.o;
                if (list != null && !list.isEmpty()) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                    while (V.hasNext()) {
                        FavGoodsNew favGoodsNew = (FavGoodsNew) V.next();
                        String goodsId = favGoodsNew.getGoodsId();
                        if (!TextUtils.isEmpty(goodsId)) {
                            com.xunmeng.pinduoduo.favbase.model.f fVar = (com.xunmeng.pinduoduo.favbase.model.f) com.xunmeng.pinduoduo.aop_defensor.l.h(this.b.ac(), goodsId);
                            if (fVar != null) {
                                if (com.xunmeng.pinduoduo.favbase.n.a.s()) {
                                    fVar.ag(favGoodsNew);
                                } else {
                                    fVar.ae(favGoodsNew, false);
                                }
                            } else {
                                fVar = this.b.Z(favGoodsNew, false);
                                com.xunmeng.pinduoduo.aop_defensor.l.I(this.b.ac(), favGoodsNew.getGoodsId(), fVar);
                            }
                            fVar.L = false;
                            fVar.U();
                            this.aT.e(goodsId, fVar);
                            FavListModel.aa(this.bc).put(goodsId, fVar);
                        }
                    }
                }
                if (list == null) {
                    list = new ArrayList<>();
                }
                Q(list, false, false);
                aa("render_cart_select_ui", true, true);
                FavListModel favListModel = this.b;
                FavNewEntity.b bVar = this.p;
                if (bVar == null) {
                    c = null;
                } else {
                    c = bVar.c();
                }
                favListModel.ad(c);
                FavNewEntity.b bVar2 = this.p;
                if (bVar2 != null && !TextUtils.isEmpty(bVar2.b)) {
                    this.b.s = this.p.b;
                }
                this.b.A().postValue(true);
            }
        }
    }

    public void J() {
        if (!com.android.efix.d.c(new Object[0], this, f14979a, false, 6485).f1422a && FavListModel.aa(this.bc).size() > 0) {
            com.xunmeng.pinduoduo.favbase.n.g.g(this.bc, this.b, (com.xunmeng.pinduoduo.favbase.c.a) this.aS, true);
        }
    }

    public void K() {
        if (com.android.efix.d.c(new Object[0], this, f14979a, false, 6486).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073tD", "0");
        Bundle bundle = this.j;
        if (bundle != null) {
            bundle.putString("pre_fav_load_param_rec_list_id", com.pushsdk.a.d);
        }
        G(true);
        this.b.N(this.c.q());
    }

    public void N() {
        if (com.android.efix.d.c(new Object[0], this, f14979a, false, 6499).f1422a) {
            return;
        }
        this.b.at();
    }

    public void O(com.xunmeng.pinduoduo.favbase.model.f fVar) {
        if (!com.android.efix.d.c(new Object[]{fVar}, this, f14979a, false, 6500).f1422a && fVar != null) {
            this.b.X(fVar);
        }
    }

    public void P() {
        if (com.android.efix.d.c(new Object[0], this, f14979a, false, 6502).f1422a || U()) {
            return;
        }
        if (FavListModel.aa(this.bc).size() <= 0) {
            this.b.w().postValue(0L);
            DiscountInfo.a.C0640a c0640a = new DiscountInfo.a.C0640a();
            c0640a.f15051a = 0;
            this.b.z().postValue(c0640a);
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (com.xunmeng.pinduoduo.favbase.model.f fVar : FavListModel.aa(this.bc).values()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("channel", fVar.i);
                jSONObject.put("goods_id", fVar.b);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
                PLog.e("FavListPresenterNew", e);
            }
            jSONArray.put(jSONObject);
        }
        com.xunmeng.pinduoduo.favbase.k.b.p(jSONArray, this.h, this.aX, new CMTCallback<FavNewEntity>() { // from class: com.xunmeng.pinduoduo.favbase.ak.16

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14988a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, FavNewEntity favNewEntity) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), favNewEntity}, this, f14988a, false, 6269).f1422a || ak.this.U()) {
                    return;
                }
                ak.this.Q(favNewEntity.getList(), true, true);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f14988a, false, 6277).f1422a) {
                    return;
                }
                super.onFailure(exc);
                if (ak.this.U()) {
                    return;
                }
                ak.this.J();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f14988a, false, 6273).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
                if (ak.this.U()) {
                    return;
                }
                ak.this.J();
            }
        });
    }

    public void Q(List<FavGoodsNew> list, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f14979a, false, 6505).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            FavGoodsNew favGoodsNew = (FavGoodsNew) V.next();
            if (favGoodsNew.canMergePay() && favGoodsNew.isGoodsOnSale()) {
                arrayList.add(favGoodsNew.getGoodsId());
            }
        }
        this.b.V(list, arrayList, z, z2);
        if (FavListModel.aa(this.bc).size() > 0) {
            com.xunmeng.pinduoduo.favbase.n.g.f(this.bc, this.b, (com.xunmeng.pinduoduo.favbase.c.a) this.aS);
            return;
        }
        this.b.w().postValue(0L);
        DiscountInfo.a.C0640a c0640a = new DiscountInfo.a.C0640a();
        c0640a.f15051a = 0;
        this.b.z().postValue(c0640a);
    }

    public void R() {
        if (com.android.efix.d.c(new Object[0], this, f14979a, false, 6507).f1422a || U()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry<String, com.xunmeng.pinduoduo.favbase.model.f> entry : FavListModel.aa(this.bc).entrySet()) {
            if (entry != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(entry.getValue().O());
                while (V.hasNext()) {
                    SkuInfo skuInfo = (SkuInfo) V.next();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("goods_id", entry.getValue().b);
                        jSONObject.put("sku_id", skuInfo.getSkuId());
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
            }
        }
        EventTrackSafetyUtils.with(((ao) this.aS).getContext()).pageElSn(2301180).append("select_count", FavListModel.aa(this.bc).size()).append("select_detail", jSONArray.toString()).impr().track();
    }

    public void S() {
        if (com.android.efix.d.c(new Object[0], this, f14979a, false, 6509).f1422a || U()) {
            return;
        }
        final ArrayList arrayList = new ArrayList(this.b.k.values());
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) <= 0) {
            ((ao) this.aS).w(ImString.getString((int) R.string.app_favorite_please_select_goods));
        } else {
            ((ao) this.aS).n(com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList), new IDialog.OnClickListener(this, arrayList) { // from class: com.xunmeng.pinduoduo.favbase.an

                /* renamed from: a  reason: collision with root package name */
                private final ak f14999a;
                private final List b;

                @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
                public void onClick(IDialog iDialog, View view) {
                    this.f14999a.al(this.b, iDialog, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14999a = this;
                    this.b = arrayList;
                }
            });
        }
    }

    public void T() {
        if (com.android.efix.d.c(new Object[0], this, f14979a, false, 6512).f1422a) {
            return;
        }
        final String str = this.h;
        if (this.b.B().getValue() == Boolean.TRUE) {
            str = "make_up_order_rec";
        }
        com.xunmeng.pinduoduo.favbase.k.b.o(null, str, new CMTCallback<DiscountInfo>() { // from class: com.xunmeng.pinduoduo.favbase.ak.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14989a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, DiscountInfo discountInfo) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), discountInfo}, this, f14989a, false, 6231).f1422a) {
                    return;
                }
                if (com.xunmeng.pinduoduo.favbase.k.b.n(str, this)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073tq\u0005\u0007%s", "0", str);
                } else if (ak.this.U()) {
                } else {
                    if (discountInfo != null && discountInfo.d != null && !discountInfo.d.f()) {
                        ((ao) ak.this.aS).m(discountInfo.d);
                    } else {
                        ((ao) ak.this.aS).m(null);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                String s;
                if (com.android.efix.d.c(new Object[]{exc}, this, f14989a, false, 6239).f1422a || com.xunmeng.pinduoduo.favbase.k.b.n(str, this)) {
                    return;
                }
                super.onFailure(exc);
                StringBuilder sb = new StringBuilder();
                sb.append("queryYellowHolder failed, errMsg:");
                if (exc == null) {
                    s = "null";
                } else {
                    s = com.xunmeng.pinduoduo.aop_defensor.l.s(exc);
                }
                sb.append(s);
                PLog.logE("FavListPresenter", sb.toString(), "0");
                if (ak.this.U()) {
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                String httpError2;
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f14989a, false, 6244).f1422a || com.xunmeng.pinduoduo.favbase.k.b.n(str, this)) {
                    return;
                }
                super.onResponseError(i, httpError);
                StringBuilder sb = new StringBuilder();
                sb.append("queryYellowHolder ResponseError, errMsg:");
                if (httpError == null) {
                    httpError2 = "null";
                } else {
                    httpError2 = httpError.toString();
                }
                sb.append(httpError2);
                PLog.logE("FavListPresenter", sb.toString(), "0");
                if (ak.this.U() || httpError == null || httpError.getError_code() == 40001) {
                }
            }
        });
    }

    public boolean U() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14979a, false, 6514);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!(this.aS instanceof Fragment)) {
            return true;
        }
        return !((Fragment) this.aS).isAdded();
    }

    public void V(boolean z) {
        FavListAdapter favListAdapter;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f14979a, false, 6516).f1422a && (favListAdapter = this.c) != null) {
            favListAdapter.D(z);
        }
    }

    public void W() {
        if (!com.android.efix.d.c(new Object[0], this, f14979a, false, 6517).f1422a && this.bd == null) {
            BottomRecPriceInfoTitan bottomRecPriceInfoTitan = new BottomRecPriceInfoTitan(new WeakReference(this));
            this.bd = bottomRecPriceInfoTitan;
            bottomRecPriceInfoTitan.d();
        }
    }

    public void X() {
        if (com.android.efix.d.c(new Object[0], this, f14979a, false, 6519).f1422a) {
            return;
        }
        FavListAdapter favListAdapter = this.c;
        if (favListAdapter != null) {
            favListAdapter.L();
        }
        by();
        this.aU = com.xunmeng.pinduoduo.favbase.f.b.b;
        BottomRecPriceInfoTitan bottomRecPriceInfoTitan = this.bd;
        if (bottomRecPriceInfoTitan != null) {
            bottomRecPriceInfoTitan.e();
            this.bd = null;
        }
    }

    public void Y(List<FavGoodsNew> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, f14979a, false, 6522).f1422a && com.xunmeng.pinduoduo.favbase.n.a.F() && list != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                FavGoodsNew favGoodsNew = (FavGoodsNew) V.next();
                if (favGoodsNew != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("goods_id", favGoodsNew.getGoodsId());
                        jSONObject.put("goods_name", favGoodsNew.getGoodsName());
                        jSONObject.put("thumb_url", favGoodsNew.getThumbUrl());
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        Logger.i("FavListPresenter", e);
                    }
                }
            }
            if (jSONArray.length() == 0) {
                return;
            }
            com.xunmeng.pinduoduo.favbase.k.b.z(jSONArray, new CMTCallback<SameGoodsResponse>() { // from class: com.xunmeng.pinduoduo.favbase.ak.5

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f14992a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, SameGoodsResponse sameGoodsResponse) {
                    SameGoodsResultEntity sameGoodsResultEntity;
                    if (com.android.efix.d.c(new Object[]{new Integer(i), sameGoodsResponse}, this, f14992a, false, 6238).f1422a || sameGoodsResponse == null || (sameGoodsResultEntity = sameGoodsResponse.getSameGoodsResultEntity()) == null) {
                        return;
                    }
                    List<SameGoodsEntity> sameGoodsEntityList = sameGoodsResultEntity.getSameGoodsEntityList();
                    if (!sameGoodsEntityList.isEmpty() && ak.this.c != null) {
                        ak.this.c.S(sameGoodsEntityList);
                    }
                }
            });
        }
    }

    public void Z() {
        com.xunmeng.pinduoduo.favbase.k.a aVar;
        if (com.android.efix.d.c(new Object[0], this, f14979a, false, 6523).f1422a) {
            return;
        }
        if (((this.aU & com.xunmeng.pinduoduo.favbase.f.b.c) != 0) && (aVar = this.d) != null) {
            aVar.g();
            this.d.k(new ArrayList(), false, this.g, this.j, false, true);
        }
    }

    public void aa(String str, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f14979a, false, 6524).f1422a) {
            return;
        }
        Map<String, Map<String, Boolean>> map = be;
        Map map2 = (Map) com.xunmeng.pinduoduo.aop_defensor.l.h(map, this.bc);
        if (map2 == null) {
            map2 = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, this.bc, map2);
        }
        if (((Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(map2, str)) == null) {
            Logger.logI("FavListPresenter", "dataKey: " + str + ", value: " + z, "0");
            com.xunmeng.pinduoduo.aop_defensor.l.I(map2, str, Boolean.valueOf(z));
        }
        if (z2) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map2, str, Boolean.valueOf(z));
        }
    }

    public void ad(JSONArray jSONArray, JSONArray jSONArray2) {
        if (!com.android.efix.d.c(new Object[]{jSONArray, jSONArray2}, this, f14979a, false, 6533).f1422a && NewAppConfig.debuggable()) {
            if (jSONArray != null) {
                Logger.logI("FavListPresenter", jSONArray.toString(), "0");
            }
            if (jSONArray2 != null) {
                Logger.logI("FavListPresenter", jSONArray2.toString(), "0");
            }
        }
    }

    public void ae() {
        if (!com.android.efix.d.c(new Object[0], this, f14979a, false, 6535).f1422a && ac(this.bc) && bw(this.bc)) {
            this.n = true;
            H();
        }
    }

    public void af() {
        if (com.android.efix.d.c(new Object[0], this, f14979a, false, 6536).f1422a) {
            return;
        }
        FavListAdapter favListAdapter = this.c;
        if (favListAdapter != null) {
            favListAdapter.stopLoadingMore(true);
        }
        if (com.xunmeng.pinduoduo.favbase.model.h.c(this.h)) {
            com.xunmeng.pinduoduo.favbase.k.a aVar = this.d;
            if (aVar != null) {
                aVar.j(new ArrayList(), false, this.g, this.j, false);
                return;
            }
            return;
        }
        FavListAdapter favListAdapter2 = this.c;
        if (favListAdapter2 != null) {
            favListAdapter2.setHasMorePage(false);
        }
    }

    public void ag() {
        FavListAdapter favListAdapter;
        if (!com.android.efix.d.c(new Object[0], this, f14979a, false, 6537).f1422a && (favListAdapter = this.c) != null) {
            favListAdapter.J();
        }
    }

    public void ah() {
        if (!com.android.efix.d.c(new Object[0], this, f14979a, false, 6538).f1422a && com.xunmeng.pinduoduo.favbase.n.a.M()) {
            com.xunmeng.pinduoduo.favbase.k.b.e();
        }
    }

    public void ai(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f14979a, false, 6539).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.favbase.k.b.A(str, new com.xunmeng.pinduoduo.router.preload.c<com.xunmeng.pinduoduo.favbase.entity.l>() { // from class: com.xunmeng.pinduoduo.favbase.ak.6

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14993a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.favbase.entity.l lVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), lVar}, this, f14993a, false, 6235).f1422a) {
                    return;
                }
                if (lVar != null && !lVar.f15071a) {
                    if (ak.this.U()) {
                        return;
                    }
                    ((ao) ak.this.aS).T(lVar);
                    return;
                }
                Logger.logI("FavListPresenter", "ServiceApi.queryMonthVipToast response null or disable" + lVar, "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f14993a, false, 6242).f1422a) {
                    return;
                }
                Logger.logI("FavListPresenter", "ServiceApi.queryMonthVipToast onFailure " + exc, "0");
            }
        });
    }

    public void aj(FavNewEntity favNewEntity) {
        if (com.android.efix.d.c(new Object[]{favNewEntity}, this, f14979a, false, 6540).f1422a || !com.xunmeng.pinduoduo.favbase.n.a.Q() || !favNewEntity.canShowCashBackCoupon()) {
            return;
        }
        com.xunmeng.pinduoduo.favbase.k.b.B(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.favbase.ak.7

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14994a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                JSONObject optJSONObject;
                JSONObject optJSONObject2;
                if (!com.android.efix.d.c(new Object[]{new Integer(i), jSONObject}, this, f14994a, false, 6236).f1422a && jSONObject != null && (optJSONObject = jSONObject.optJSONObject("result")) != null && optJSONObject.length() != 0 && (optJSONObject2 = optJSONObject.optJSONObject("missionMap")) != null && optJSONObject2.length() != 0 && ak.this.s != null) {
                    ak.this.s.b(optJSONObject);
                }
            }
        });
    }

    public void ak() {
        if (com.android.efix.d.c(new Object[0], this, f14979a, false, 6542).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.favbase.k.b.C(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.favbase.ak.8

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14995a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), jSONObject}, this, f14995a, false, 6245).f1422a || ak.this.U()) {
                    return;
                }
                if (jSONObject != null && jSONObject.optBoolean("success")) {
                    ak.this.T();
                } else {
                    com.xunmeng.pinduoduo.app_toast.utils.a.showActivityToast(((Fragment) ak.this.aS).getActivity(), ImString.getString((int) R.string.app_favorite_coupon_limit_today));
                }
            }
        });
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener
    public void priceInfoChangeListener() {
        if (!com.android.efix.d.c(new Object[0], this, f14979a, false, 6520).f1422a && this.aU != com.xunmeng.pinduoduo.favbase.f.b.b && !this.l) {
            if ((this.aU & com.xunmeng.pinduoduo.favbase.f.b.e) != 0 && this.c != null && (this.aS instanceof FavListNewFragment)) {
                ((FavListNewFragment) this.aS).k();
                return;
            }
            this.l = true;
            if ((this.aU & com.xunmeng.pinduoduo.favbase.f.b.c) != 0 && this.c != null) {
                com.xunmeng.pinduoduo.favbase.k.b.y(new JSONArray((Collection) this.c.s()), new CMTCallback<BottomRecPriceInfo>() { // from class: com.xunmeng.pinduoduo.favbase.ak.3

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f14990a;

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                    /* renamed from: c */
                    public void onResponseSuccess(int i, BottomRecPriceInfo bottomRecPriceInfo) {
                        if (com.android.efix.d.c(new Object[]{new Integer(i), bottomRecPriceInfo}, this, f14990a, false, 6233).f1422a) {
                            return;
                        }
                        ak.this.l = false;
                        if (!ak.this.U() && ak.this.c != null) {
                            if (bottomRecPriceInfo != null && bottomRecPriceInfo.isSuccess()) {
                                Map<String, PriceInfo> priceInfoMap = bottomRecPriceInfo.getPriceInfoMap();
                                if (com.xunmeng.pinduoduo.aop_defensor.l.M(priceInfoMap) > 0) {
                                    ak.this.c.F(priceInfoMap);
                                    return;
                                }
                                return;
                            }
                            ak.this.Z();
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onFailure(Exception exc) {
                        if (com.android.efix.d.c(new Object[]{exc}, this, f14990a, false, 6259).f1422a) {
                            return;
                        }
                        super.onFailure(exc);
                        ak.this.l = false;
                        if (!ak.this.U() && ak.this.c != null) {
                            ak.this.Z();
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onResponseError(int i, HttpError httpError) {
                        if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f14990a, false, 6253).f1422a) {
                            return;
                        }
                        super.onResponseError(i, httpError);
                        ak.this.l = false;
                        if (!ak.this.U() && ak.this.c != null) {
                            ak.this.Z();
                        }
                    }
                });
            }
            if ((this.aU & com.xunmeng.pinduoduo.favbase.f.b.d) != 0 && this.c != null) {
                com.xunmeng.pinduoduo.favbase.k.b.y(new JSONArray((Collection) this.c.r()), new CMTCallback<BottomRecPriceInfo>() { // from class: com.xunmeng.pinduoduo.favbase.ak.4

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f14991a;

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                    /* renamed from: c */
                    public void onResponseSuccess(int i, BottomRecPriceInfo bottomRecPriceInfo) {
                        if (com.android.efix.d.c(new Object[]{new Integer(i), bottomRecPriceInfo}, this, f14991a, false, 6243).f1422a) {
                            return;
                        }
                        ak.this.l = false;
                        if (!ak.this.U() && ak.this.c != null && bottomRecPriceInfo != null && bottomRecPriceInfo.isSuccess()) {
                            Map<String, PriceInfo> priceInfoMap = bottomRecPriceInfo.getPriceInfoMap();
                            if (com.xunmeng.pinduoduo.aop_defensor.l.M(priceInfoMap) > 0) {
                                ak.this.c.G(priceInfoMap);
                            }
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onFailure(Exception exc) {
                        if (com.android.efix.d.c(new Object[]{exc}, this, f14991a, false, 6266).f1422a) {
                            return;
                        }
                        super.onFailure(exc);
                        ak.this.l = false;
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onResponseError(int i, HttpError httpError) {
                        if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f14991a, false, 6263).f1422a) {
                            return;
                        }
                        super.onResponseError(i, httpError);
                        ak.this.l = false;
                    }
                });
            }
        }
    }

    public void t(com.xunmeng.pinduoduo.favbase.g.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f14979a, false, 6387).f1422a) {
            return;
        }
        this.s = aVar;
        this.b.aG(aVar);
    }

    public void u(com.xunmeng.pinduoduo.favbase.entity.d dVar) {
        if (com.android.efix.d.c(new Object[]{dVar}, this, f14979a, false, 6391).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.favbase.entity.d.g(dVar)) {
            this.bh = null;
        } else {
            this.bh = dVar;
        }
        this.bi = false;
        this.bj = 1;
        Logger.logI("FavListPresenter", "select category=" + dVar, "0");
    }

    @Override // com.xunmeng.pinduoduo.favbase.c.b, com.aimi.android.common.mvp.MvpBasePresenter
    /* renamed from: v */
    public void attachView(final ao aoVar) {
        if (com.android.efix.d.c(new Object[]{aoVar}, this, f14979a, false, 6395).f1422a) {
            return;
        }
        super.attachView(aoVar);
        this.b.M();
        FavListAdapter favListAdapter = new FavListAdapter(1, aoVar.getContext(), this.b.as(aoVar), this.aT, (PDDFragment) aoVar, this.bc, this.h, this.bk) { // from class: com.xunmeng.pinduoduo.favbase.ak.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.favbase.FavListAdapter
            public void A(com.xunmeng.pinduoduo.favbase.entity.j jVar) {
                ak.this.B(jVar);
            }

            @Override // com.xunmeng.pinduoduo.favbase.FavListAdapter
            public void E(int i) {
                ak.an(ak.this, i);
                ak.this.W();
            }
        };
        this.c = favListAdapter;
        favListAdapter.setOnBindListener(new BaseLoadingListAdapter.OnBindListener(aoVar) { // from class: com.xunmeng.pinduoduo.favbase.al

            /* renamed from: a  reason: collision with root package name */
            private final ao f14997a;

            @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
            public void onBind(RecyclerView.Adapter adapter, int i) {
                this.f14997a.q(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14997a = aoVar;
            }
        });
        this.c.setHasMorePage(true);
        this.c.setOnLoadMoreListener(new BaseLoadingListAdapter.OnLoadMoreListener(this) { // from class: com.xunmeng.pinduoduo.favbase.am

            /* renamed from: a  reason: collision with root package name */
            private final ak f14998a;

            @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
            public void onLoadMore() {
                this.f14998a.aR();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14998a = this;
            }

            @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
            public void tellLoadMoreScene(int i) {
                BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
            }
        });
        this.c.setPreLoading(true);
        this.d = new com.xunmeng.pinduoduo.favbase.k.a(this.c, this.b);
    }

    public void w() {
        if (com.android.efix.d.c(new Object[0], this, f14979a, false, 6398).f1422a || this.aS == 0) {
            return;
        }
        String i = com.xunmeng.pinduoduo.aj.b.i("/api/buffon/kayle/promotion/send/bank/reduction", null);
        HttpCall.get().method("POST").url(i).tag(((ao) this.aS).requestTag()).build().execute();
    }

    public void x(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f14979a, false, 6401).f1422a) {
            return;
        }
        bm(false, true, true, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y(com.xunmeng.pinduoduo.favbase.entity.d r10, com.xunmeng.pinduoduo.favbase.entity.FavNewEntity r11, java.util.List<java.lang.Object> r12, boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.favbase.ak.y(com.xunmeng.pinduoduo.favbase.entity.d, com.xunmeng.pinduoduo.favbase.entity.FavNewEntity, java.util.List, boolean, boolean):void");
    }

    public List<Object> z(FavNewEntity favNewEntity, boolean z, boolean z2, boolean z3, com.xunmeng.pinduoduo.favbase.entity.d dVar) {
        com.xunmeng.pinduoduo.favbase.model.f W;
        boolean z4;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{favNewEntity, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0), dVar}, this, f14979a, false, 6436);
        if (c.f1422a) {
            return (List) c.b;
        }
        List<Object> arrayList = new ArrayList<>();
        if (z2) {
            int i = this.bj + 1;
            this.bj = i;
            if (i == 2 && com.xunmeng.pinduoduo.aop_defensor.l.u(favNewEntity.getList()) > 0) {
                arrayList.add(20);
            }
        } else {
            this.e++;
        }
        this.c.h = false;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(favNewEntity.getList()) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(favNewEntity.getList());
            while (V.hasNext()) {
                FavGoodsNew favGoodsNew = (FavGoodsNew) V.next();
                if (favGoodsNew != null && !this.bf.contains(favGoodsNew.getGoodsId()) && (W = this.b.W(favGoodsNew)) != null) {
                    W.g = this.b.ap();
                    if (W.g) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b.k, W.b, W);
                    }
                    this.aT.e(favGoodsNew.getGoodsId(), W);
                    if (!this.aV) {
                        if (!favGoodsNew.isGoodsOnSale() && !z3) {
                            if (dVar != null && !this.bi && !favNewEntity.hasMore) {
                                if (this.aZ != null) {
                                    arrayList.add(2);
                                }
                                br();
                            } else {
                                this.aV = true;
                                if (this.aZ != null) {
                                    arrayList.add(2);
                                }
                                arrayList.add(6);
                                br();
                            }
                        } else if (favGoodsNew.isGoodsOnSale()) {
                            String mallId = favGoodsNew.getMallInfo().getMallId();
                            if (com.xunmeng.pinduoduo.favbase.model.h.b(this.h)) {
                                if (arrayList.isEmpty() && z) {
                                    com.xunmeng.pinduoduo.favbase.entity.j jVar = new com.xunmeng.pinduoduo.favbase.entity.j(favGoodsNew, this.ba);
                                    jVar.k = true;
                                    arrayList.add(jVar);
                                }
                                if (com.xunmeng.pinduoduo.aop_defensor.l.R("rec", favGoodsNew.getBizType())) {
                                    if (this.bb == null) {
                                        arrayList.add(15);
                                    }
                                    this.aV = true;
                                    arrayList.add(2);
                                    arrayList.add(14);
                                }
                            } else if (bq(favGoodsNew)) {
                                arrayList.add(new com.xunmeng.pinduoduo.favbase.entity.j(favGoodsNew));
                            } else {
                                String str = this.aZ;
                                if (str == null || !com.xunmeng.pinduoduo.aop_defensor.l.R(str, mallId)) {
                                    if (this.aZ != null || bp(arrayList)) {
                                        arrayList.add(2);
                                    }
                                    com.xunmeng.pinduoduo.favbase.entity.j jVar2 = this.bg;
                                    if (jVar2 != null) {
                                        List<com.xunmeng.pinduoduo.favbase.model.f> list = this.ba;
                                        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 1) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        jVar2.l = z4;
                                    }
                                    this.ba = new Vector();
                                    this.aZ = mallId;
                                    Object obj = null;
                                    if (!TextUtils.isEmpty(mallId)) {
                                        com.xunmeng.pinduoduo.favbase.entity.j jVar3 = new com.xunmeng.pinduoduo.favbase.entity.j(favGoodsNew, 0L);
                                        this.bg = jVar3;
                                        arrayList.add(jVar3);
                                        if (com.xunmeng.pinduoduo.favbase.n.a.p() && com.xunmeng.pinduoduo.aop_defensor.l.R("fav_list", this.bc)) {
                                            obj = new com.xunmeng.pinduoduo.favbase.entity.k(this.aZ);
                                        }
                                    }
                                    arrayList.add(new com.xunmeng.pinduoduo.favbase.entity.j(favGoodsNew, this.ba));
                                    if (obj != null) {
                                        arrayList.add(obj);
                                    }
                                }
                            }
                            this.bb = favGoodsNew;
                            List<com.xunmeng.pinduoduo.favbase.model.f> list2 = this.ba;
                            if (list2 != null) {
                                list2.add(W);
                            }
                        }
                    }
                    if (favGoodsNew.isGoodsOnSale() || !z3) {
                        this.bf.add(favGoodsNew.getGoodsId());
                        arrayList.add(favGoodsNew);
                    }
                }
            }
        } else if (dVar != null) {
            if (this.e == 2 && this.bj == 1) {
                arrayList.add(21);
            }
        } else if (com.xunmeng.pinduoduo.favbase.model.h.b(this.h)) {
            arrayList.add(17);
        } else if (com.aimi.android.common.auth.b.K()) {
            if (z) {
                arrayList.add(7);
            }
        } else {
            arrayList.add(8);
        }
        return arrayList;
    }

    static /* synthetic */ int an(ak akVar, int i) {
        int i2 = i | akVar.aU;
        akVar.aU = i2;
        return i2;
    }

    private void bn(final com.xunmeng.pinduoduo.favbase.entity.d dVar, final boolean z, final Bundle bundle) {
        boolean z2;
        int i;
        String str;
        Object obj;
        if (com.android.efix.d.c(new Object[]{dVar, new Byte(z ? (byte) 1 : (byte) 0), bundle}, this, f14979a, false, 6417).f1422a) {
            return;
        }
        if (dVar != null && this.bi) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            i = this.bj;
        } else {
            i = this.e;
        }
        int i2 = i;
        String str2 = this.f;
        int i3 = this.e;
        if (i3 == 1) {
            str2 = null;
        }
        if (z2 && this.bj == 1) {
            str = null;
        } else {
            str = str2;
        }
        Object obj2 = this.q;
        if (i3 == 1) {
            obj = null;
        } else {
            obj = obj2;
        }
        if (dVar != null) {
            Logger.logI("FavListPresenter", "req category goods page=" + i2 + ",isFirstPartEnd=" + this.bi, "0");
        } else {
            Logger.logI("FavListPresenter", "req common goods page=" + i2, "0");
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073tu", "0");
        final boolean z3 = z2;
        com.xunmeng.pinduoduo.favbase.k.b.b(i2, this.h, this.aX, str, obj, this.aY, dVar, this.bi, this.r, new CMTCallback<FavNewEntity>() { // from class: com.xunmeng.pinduoduo.favbase.ak.9
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: f */
            public void onResponseSuccess(int i4, FavNewEntity favNewEntity) {
                boolean z4;
                List<MergePayLimit> c;
                if (ak.this.U()) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073tm", "0");
                ((ao) ak.this.aS).dismissErrorStateView();
                if (ak.this.e == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (ak.this.i != null && ((Fragment) ak.this.aS).isAdded() && z4) {
                    ((FavApmViewModel) ViewModelProviders.of(ak.this.i).get(FavApmViewModel.class)).h();
                }
                if (ak.this.g != null) {
                    ak.this.g.f15184a = false;
                }
                if (favNewEntity != null) {
                    ak.this.q = favNewEntity.frontControl;
                    ak.this.aa("store_select", com.xunmeng.pinduoduo.aop_defensor.l.R("true", favNewEntity.getFavData().d), false);
                    ak.this.f = favNewEntity.getLastContext();
                    if (z4) {
                        ak.this.k = favNewEntity.getFavData().f15053a;
                        ((ao) ak.this.aS).l(favNewEntity.getListTitle());
                        if (dVar == null) {
                            ((ao) ak.this.aS).S(favNewEntity.getFavData().e());
                        }
                    }
                    boolean z5 = ak.this.k | ak.this.b.j;
                    if (ak.this.c != null) {
                        ak.this.c.i = false;
                    }
                    ak.this.p = favNewEntity.getMergePayRule();
                    FavListModel favListModel = ak.this.b;
                    if (ak.this.p == null) {
                        c = null;
                    } else {
                        c = ak.this.p.c();
                    }
                    favListModel.ad(c);
                    if (ak.this.p != null && !TextUtils.isEmpty(ak.this.p.b)) {
                        ak.this.b.s = ak.this.p.b;
                    }
                    ak.this.y(dVar, favNewEntity, ak.this.z(favNewEntity, z4, z3, z5, dVar), z, false);
                    ak.this.n = true;
                    ak.this.I();
                }
                ak.this.A();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                super.onEndCall();
                if (!ak.this.U() && ak.this.aS != null) {
                    ((ao) ak.this.aS).o();
                    ((ao) ak.this.aS).hideLoading();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                if (ak.this.U()) {
                    return;
                }
                if (ak.this.e == 1) {
                    ((ao) ak.this.aS).showErrorStateView(-1);
                } else if (ak.this.c != null) {
                    ak.this.c.stopLoadingMore(false);
                    ak.this.c.C();
                }
                PLog.logE("FavListPresenter", exc.toString(), "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i4, HttpError httpError) {
                int i5;
                super.onResponseError(i4, httpError);
                if (ak.this.U()) {
                    return;
                }
                if (httpError != null && httpError.getError_code() == 40001) {
                    ((ao) ak.this.aS).dismissErrorStateView();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(8);
                    if (ak.this.c != null && ak.this.c.getItemCount() <= 3) {
                        ak.this.c.t(arrayList, z);
                    }
                    if (com.xunmeng.pinduoduo.favbase.model.h.c(ak.this.h)) {
                        if (ak.this.d != null) {
                            ak.this.d.j(arrayList, z, ak.this.g, bundle, false);
                        }
                    } else if (ak.this.c != null) {
                        ak.this.c.setHasMorePage(false);
                    }
                } else if (ak.this.e == 1) {
                    ao aoVar = (ao) ak.this.aS;
                    if (httpError == null) {
                        i5 = -1;
                    } else {
                        i5 = -2;
                    }
                    aoVar.showErrorStateView(i5);
                } else if (ak.this.c != null) {
                    ak.this.c.stopLoadingMore(false);
                    ak.this.c.C();
                }
            }
        });
    }

    private void bo(final com.xunmeng.pinduoduo.favbase.entity.d dVar, final boolean z, final Bundle bundle) {
        boolean z2;
        int i;
        Object obj;
        Object obj2;
        if (com.android.efix.d.c(new Object[]{dVar, new Byte(z ? (byte) 1 : (byte) 0), bundle}, this, f14979a, false, 6422).f1422a) {
            return;
        }
        if (dVar != null && this.bi) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            i = this.bj;
        } else {
            i = this.e;
        }
        int i2 = i;
        Object obj3 = this.q;
        if (this.e == 1) {
            obj = null;
        } else {
            obj = obj3;
        }
        if (dVar != null) {
            Logger.logI("FavListPresenter", "req category goods page=" + i2 + ",isFirstPartEnd=" + this.bi, "0");
        } else {
            Logger.logI("FavListPresenter", "req common goods page=" + i2, "0");
        }
        if (this.aS != 0) {
            obj2 = ((ao) this.aS).requestTag();
        } else {
            obj2 = null;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073tv\u0005\u0007%s", "0", obj2);
        final boolean z3 = z2;
        com.xunmeng.pinduoduo.favbase.k.b.f(i2, this.h, this.aX, obj, this.aY, bundle, dVar, this.bi, this.r, obj2, new com.xunmeng.pinduoduo.router.preload.c<FavNewEntity>() { // from class: com.xunmeng.pinduoduo.favbase.ak.10

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14980a;

            @Override // com.xunmeng.pinduoduo.router.preload.c
            public void g(com.xunmeng.pinduoduo.basekit.http.c.a aVar) {
                if (com.android.efix.d.c(new Object[]{aVar}, this, f14980a, false, 6283).f1422a) {
                    return;
                }
                super.g(aVar);
                if (ak.this.i != null && ((Fragment) ak.this.aS).isAdded() && ak.this.e == 1) {
                    FavApmViewModel favApmViewModel = (FavApmViewModel) ViewModelProviders.of(ak.this.i).get(FavApmViewModel.class);
                    favApmViewModel.c(aVar.d());
                    favApmViewModel.d(aVar.e());
                    favApmViewModel.e(aVar.f());
                    favApmViewModel.f(this.m - this.k);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: h */
            public void onResponseSuccess(int i3, FavNewEntity favNewEntity) {
                boolean z4;
                List<MergePayLimit> c;
                if (com.android.efix.d.c(new Object[]{new Integer(i3), favNewEntity}, this, f14980a, false, 6288).f1422a) {
                    return;
                }
                if (ak.this.U() && com.xunmeng.pinduoduo.favbase.n.a.W()) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073td", "0");
                ((ao) ak.this.aS).dismissErrorStateView();
                if (ak.this.e == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (ak.this.i != null && ((Fragment) ak.this.aS).isAdded() && z4) {
                    ((FavApmViewModel) ViewModelProviders.of(ak.this.i).get(FavApmViewModel.class)).h();
                }
                if (ak.this.g != null) {
                    ak.this.g.f15184a = false;
                }
                if (favNewEntity != null) {
                    ak.this.q = favNewEntity.frontControl;
                    ak.this.aa("store_select", com.xunmeng.pinduoduo.aop_defensor.l.R("true", favNewEntity.getFavData().d), false);
                    ak.this.f = favNewEntity.getLastContext();
                    if (z4) {
                        ak.this.k = favNewEntity.getFavData().f15053a;
                        ((ao) ak.this.aS).l(favNewEntity.getListTitle());
                        if (dVar == null) {
                            ((ao) ak.this.aS).S(favNewEntity.getFavData().e());
                        }
                        ak.this.Y(favNewEntity.getList());
                        ak.this.aj(favNewEntity);
                    }
                    boolean z5 = ak.this.k | ak.this.b.j;
                    if (ak.this.c != null) {
                        ak.this.c.i = false;
                    }
                    ak.this.p = favNewEntity.getMergePayRule();
                    FavListModel favListModel = ak.this.b;
                    if (ak.this.p == null) {
                        c = null;
                    } else {
                        c = ak.this.p.c();
                    }
                    favListModel.ad(c);
                    if (ak.this.p != null && !TextUtils.isEmpty(ak.this.p.b)) {
                        ak.this.b.s = ak.this.p.b;
                    }
                    ak.this.y(dVar, favNewEntity, ak.this.z(favNewEntity, z4, z3, z5, dVar), z, true);
                    ak.this.n = true;
                    ak.this.I();
                }
                ak.this.A();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                if (com.android.efix.d.c(new Object[0], this, f14980a, false, 6313).f1422a) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073tP", "0");
                super.onEndCall();
                if (!ak.this.U() && ak.this.aS != null) {
                    ((ao) ak.this.aS).o();
                    ((ao) ak.this.aS).hideLoading();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f14980a, false, 6306).f1422a) {
                    return;
                }
                super.onFailure(exc);
                Logger.logI("FavListPresenter", "preload goods response onFailure " + exc, "0");
                if (ak.this.U()) {
                    return;
                }
                if (ak.this.e == 1) {
                    ((ao) ak.this.aS).showErrorStateView(-1);
                } else if (ak.this.c != null) {
                    ak.this.c.stopLoadingMore(false);
                    ak.this.c.C();
                }
                PLog.e("FavListPresenter", exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i3, HttpError httpError) {
                String str;
                int i4;
                if (com.android.efix.d.c(new Object[]{new Integer(i3), httpError}, this, f14980a, false, 6298).f1422a) {
                    return;
                }
                super.onResponseError(i3, httpError);
                StringBuilder sb = new StringBuilder();
                sb.append("preload goods response onResponseError ");
                if (httpError != null) {
                    str = httpError.getError_msg();
                } else {
                    str = "httpError is null";
                }
                sb.append(str);
                Logger.logI("FavListPresenter", sb.toString(), "0");
                if (ak.this.U()) {
                    return;
                }
                if (httpError != null && httpError.getError_code() == 40001) {
                    ((ao) ak.this.aS).dismissErrorStateView();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(8);
                    if (ak.this.c != null && ak.this.c.getItemCount() <= 3) {
                        ak.this.c.t(arrayList, z);
                    }
                    if (com.xunmeng.pinduoduo.favbase.model.h.c(ak.this.h)) {
                        if (ak.this.d != null) {
                            ak.this.d.j(arrayList, z, ak.this.g, bundle, false);
                        }
                    } else if (ak.this.c != null) {
                        ak.this.c.setHasMorePage(false);
                    }
                } else if (ak.this.e == 1) {
                    ao aoVar = (ao) ak.this.aS;
                    if (httpError == null) {
                        i4 = -1;
                    } else {
                        i4 = -2;
                    }
                    aoVar.showErrorStateView(i4);
                } else if (ak.this.c != null) {
                    ak.this.c.stopLoadingMore(false);
                    ak.this.c.C();
                }
            }
        });
    }

    private void br() {
        com.xunmeng.pinduoduo.favbase.entity.j jVar = this.bg;
        if (jVar != null) {
            jVar.l = false;
        }
    }

    public void A() {
        com.xunmeng.pinduoduo.favbase.model.i iVar = this.g;
        if (iVar != null) {
            iVar.f15184a = true;
            this.g.b = this.e;
            this.g.c = this.aZ;
            this.g.d = this.aV;
            this.g.e = this.aW;
            this.g.f = this.bb;
            this.g.g = this.ba;
        }
    }

    public void C(String str) {
        FavListAdapter favListAdapter = this.c;
        if (favListAdapter != null) {
            favListAdapter.e = str;
        }
    }

    public void L(final long j) {
        int i;
        int i2;
        int i3;
        long c;
        String str;
        Iterator<Map.Entry<String, com.xunmeng.pinduoduo.favbase.model.e<DiscountInfo.MallPrice>>> it;
        DiscountInfo.MallPrice value;
        Iterator<Map.Entry<String, com.xunmeng.pinduoduo.favbase.model.e<DiscountInfo.MallPrice>>> it2;
        HashSet hashSet;
        int i4;
        DiscountInfo.MallPrice value2;
        JSONArray jSONArray;
        int i5;
        Object obj;
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, f14979a, false, 6490).f1422a) {
            return;
        }
        if (FavListModel.aa(this.bc).size() <= 0) {
            ActivityToastUtil.showActivityToast(this.i, ImString.getString((int) R.string.app_favorite_please_select_goods));
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073tE", "0");
            com.xunmeng.pinduoduo.favbase.n.w.g("doMergePay", "has no select goods");
            return;
        }
        final JSONArray jSONArray2 = new JSONArray();
        final ArrayList arrayList = new ArrayList();
        HashSet hashSet2 = new HashSet();
        JSONArray jSONArray3 = new JSONArray();
        HashSet hashSet3 = new HashSet();
        boolean t = com.xunmeng.pinduoduo.favbase.n.a.t();
        Logger.logI("FavListPresenter", "take coupon=" + t, "0");
        final boolean a2 = com.xunmeng.pinduoduo.favbase.model.h.a(this.h);
        if (a2) {
            i = 101005;
        } else {
            i = 0;
        }
        for (com.xunmeng.pinduoduo.favbase.model.f fVar : FavListModel.aa(this.bc).values()) {
            if (fVar != null) {
                arrayList.add(fVar);
                if (fVar.W()) {
                    jSONArray2.put(fVar.ad());
                }
                if (!t && (value2 = this.aT.g(fVar.ah()).getValue()) != null) {
                    JsonElement jsonElement = value2.g;
                    if (jsonElement != null) {
                        if (!hashSet3.contains(fVar.ah())) {
                            hashSet3.add(fVar.ah());
                            JSONArray d = JSONFormatUtils.d(jsonElement);
                            if (d != null) {
                                hashSet = hashSet3;
                                int i6 = 0;
                                while (i6 < d.length()) {
                                    try {
                                        obj = d.get(i6);
                                        jSONArray = d;
                                        try {
                                        } catch (Exception e) {
                                            e = e;
                                            i5 = i;
                                            Logger.e("FavListPresenter", e);
                                            i6++;
                                            d = jSONArray;
                                            i = i5;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        jSONArray = d;
                                    }
                                    if (obj instanceof JSONObject) {
                                        JSONObject jSONObject = (JSONObject) obj;
                                        if (TextUtils.isEmpty(jSONObject.optString("mall_id"))) {
                                            i5 = i;
                                            try {
                                                jSONObject.put("mall_id", fVar.ah());
                                                jSONArray3.put(obj);
                                            } catch (Exception e3) {
                                                e = e3;
                                                Logger.e("FavListPresenter", e);
                                                i6++;
                                                d = jSONArray;
                                                i = i5;
                                            }
                                            i6++;
                                            d = jSONArray;
                                            i = i5;
                                        }
                                    }
                                    i5 = i;
                                    jSONArray3.put(obj);
                                    i6++;
                                    d = jSONArray;
                                    i = i5;
                                }
                                i4 = i;
                                hashSet3 = hashSet;
                                i = i4;
                            }
                        }
                    } else {
                        hashSet = hashSet3;
                        i4 = i;
                        if (value2.e != null) {
                            hashSet2.add(value2.e);
                        }
                        hashSet3 = hashSet;
                        i = i4;
                    }
                }
            }
            hashSet = hashSet3;
            i4 = i;
            hashSet3 = hashSet;
            i = i4;
        }
        int i7 = i;
        if (t) {
            Iterator<Map.Entry<String, com.xunmeng.pinduoduo.favbase.model.e<DiscountInfo.MallPrice>>> it3 = this.aT.b().entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry<String, com.xunmeng.pinduoduo.favbase.model.e<DiscountInfo.MallPrice>> next = it3.next();
                com.xunmeng.pinduoduo.favbase.model.e<DiscountInfo.MallPrice> value3 = next.getValue();
                if (value3 != null && (value = value3.getValue()) != null) {
                    JsonElement jsonElement2 = value.g;
                    if (jsonElement2 != null) {
                        JSONArray d2 = JSONFormatUtils.d(jsonElement2);
                        if (d2 != null) {
                            int i8 = 0;
                            while (i8 < d2.length()) {
                                try {
                                    Object obj2 = d2.get(i8);
                                    if (obj2 instanceof JSONObject) {
                                        JSONObject jSONObject2 = (JSONObject) obj2;
                                        String optString = jSONObject2.optString("mall_id");
                                        it2 = it3;
                                        try {
                                            String key = next.getKey();
                                            if (TextUtils.isEmpty(optString) && !TextUtils.isEmpty(key)) {
                                                jSONObject2.put("mall_id", key);
                                            }
                                        } catch (Exception e4) {
                                            e = e4;
                                            Logger.e("FavListPresenter", e);
                                            i8++;
                                            it3 = it2;
                                        }
                                    } else {
                                        it2 = it3;
                                    }
                                    jSONArray3.put(obj2);
                                } catch (Exception e5) {
                                    e = e5;
                                    it2 = it3;
                                }
                                i8++;
                                it3 = it2;
                            }
                        }
                    } else {
                        it = it3;
                        if (value.e != null) {
                            hashSet2.add(value.e);
                        }
                        it3 = it;
                    }
                }
                it = it3;
                it3 = it;
            }
        }
        boolean u = com.xunmeng.pinduoduo.favbase.n.a.u();
        Logger.logI("FavListPresenter", "tc toast=" + u, "0");
        if (u) {
            final com.xunmeng.pinduoduo.favbase.view.d dVar = new com.xunmeng.pinduoduo.favbase.view.d();
            final Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.favbase.ak.12

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f14982a;
                boolean b = false;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f14982a, false, 6249).f1422a || this.b) {
                        return;
                    }
                    this.b = true;
                    if (jSONArray2.length() > 0) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073tK", "0");
                        com.xunmeng.pinduoduo.favbase.k.b.k(jSONArray2, new CMTCallback<Void>() { // from class: com.xunmeng.pinduoduo.favbase.ak.12.1

                            /* renamed from: a  reason: collision with root package name */
                            public static com.android.efix.a f14983a;

                            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                            /* renamed from: c */
                            public void onResponseSuccess(int i9, Void r5) {
                                if (com.android.efix.d.c(new Object[]{new Integer(i9), r5}, this, f14983a, false, 6265).f1422a || ak.this.U()) {
                                    return;
                                }
                                ak.this.M(arrayList, j, dVar.f15267a);
                            }

                            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                            public void onFailure(Exception exc) {
                                if (com.android.efix.d.c(new Object[]{exc}, this, f14983a, false, 6285).f1422a) {
                                    return;
                                }
                                super.onFailure(exc);
                                if (ak.this.U()) {
                                    return;
                                }
                                if (ak.this.aS != null) {
                                    ((ao) ak.this.aS).w(ImString.get(R.string.app_favorite_no_network));
                                }
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00073tI", "0");
                            }

                            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                            public void onResponseError(int i9, HttpError httpError) {
                                String str2;
                                if (com.android.efix.d.c(new Object[]{new Integer(i9), httpError}, this, f14983a, false, 6271).f1422a) {
                                    return;
                                }
                                super.onResponseError(i9, httpError);
                                if (ak.this.U()) {
                                    return;
                                }
                                FragmentActivity fragmentActivity = ak.this.i;
                                if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
                                    str2 = httpError.getError_msg();
                                } else {
                                    str2 = ImString.get(R.string.app_favorite_no_network);
                                }
                                ActivityToastUtil.showActivityToast(fragmentActivity, str2);
                            }
                        });
                        return;
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073tZ", "0");
                    ak.this.M(arrayList, j, dVar.f15267a);
                }
            };
            if (!hashSet2.isEmpty() || jSONArray3.length() > 0) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073u3", "0");
                JSONArray jSONArray4 = new JSONArray((Collection) hashSet2);
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("chat_list", this.h)) {
                    i3 = 45;
                } else {
                    i3 = 43;
                }
                com.xunmeng.pinduoduo.favbase.k.b.q(jSONArray4, jSONArray3, i3, i7, new CMTCallback<com.xunmeng.pinduoduo.favbase.entity.p>() { // from class: com.xunmeng.pinduoduo.favbase.ak.13

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f14984a;

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                    /* renamed from: f */
                    public void onResponseSuccess(int i9, com.xunmeng.pinduoduo.favbase.entity.p pVar) {
                        if (com.android.efix.d.c(new Object[]{new Integer(i9), pVar}, this, f14984a, false, 6258).f1422a) {
                            return;
                        }
                        Logger.logI("FavListPresenter", "take coupon response " + pVar, "0");
                        if (a2 && pVar != null) {
                            dVar.f15267a = pVar.f15075a;
                        }
                        runnable.run();
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onErrorWithOriginResponse(int i9, HttpError httpError, String str2) {
                        String str3;
                        if (com.android.efix.d.c(new Object[]{new Integer(i9), httpError, str2}, this, f14984a, false, 6291).f1422a) {
                            return;
                        }
                        super.onErrorWithOriginResponse(i9, httpError, str2);
                        Object[] objArr = new Object[3];
                        objArr[0] = Integer.valueOf(i9);
                        if (httpError != null) {
                            str3 = httpError.toString();
                        } else {
                            str3 = "null";
                        }
                        objArr[1] = str3;
                        objArr[2] = str2;
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073tH\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                        runnable.run();
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onFailure(Exception exc) {
                        if (com.android.efix.d.c(new Object[]{exc}, this, f14984a, false, 6267).f1422a) {
                            return;
                        }
                        super.onFailure(exc);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073tG", "0");
                        Logger.e("FavListPresenter", exc);
                        runnable.run();
                    }
                });
            }
            PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Search);
            Runnable runnable2 = new Runnable() { // from class: com.xunmeng.pinduoduo.favbase.ak.14

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f14985a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f14985a, false, 6251).f1422a) {
                        return;
                    }
                    runnable.run();
                }
            };
            if (hashSet2.isEmpty() && jSONArray3.length() == 0) {
                str = "FavListPresenterNew#doMergePay";
                c = 0;
            } else {
                c = com.xunmeng.pinduoduo.favbase.n.c.c();
                str = "FavListPresenterNew#doMergePay";
            }
            mainHandler.postDelayed(str, runnable2, c);
            return;
        }
        if (!hashSet2.isEmpty() || jSONArray3.length() > 0) {
            JSONArray jSONArray5 = new JSONArray((Collection) hashSet2);
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("chat_list", this.h)) {
                i2 = 45;
            } else {
                i2 = 43;
            }
            com.xunmeng.pinduoduo.favbase.k.b.q(jSONArray5, jSONArray3, i2, 0, null);
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).postDelayed("FavListPresenterNew#doMergePay", new Runnable() { // from class: com.xunmeng.pinduoduo.favbase.ak.15

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14986a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f14986a, false, 6261).f1422a) {
                    return;
                }
                if (jSONArray2.length() > 0) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073tK", "0");
                    com.xunmeng.pinduoduo.favbase.k.b.k(jSONArray2, new CMTCallback<Void>() { // from class: com.xunmeng.pinduoduo.favbase.ak.15.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f14987a;

                        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                        /* renamed from: c */
                        public void onResponseSuccess(int i9, Void r5) {
                            if (com.android.efix.d.c(new Object[]{new Integer(i9), r5}, this, f14987a, false, 6275).f1422a || ak.this.U()) {
                                return;
                            }
                            ak.this.M(arrayList, j, null);
                        }

                        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                        public void onFailure(Exception exc) {
                            if (com.android.efix.d.c(new Object[]{exc}, this, f14987a, false, 6280).f1422a) {
                                return;
                            }
                            super.onFailure(exc);
                            if (ak.this.U()) {
                                return;
                            }
                            if (ak.this.aS != null) {
                                ((ao) ak.this.aS).w(ImString.get(R.string.app_favorite_no_network));
                            }
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00073tI", "0");
                        }

                        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                        public void onResponseError(int i9, HttpError httpError) {
                            String str2;
                            if (com.android.efix.d.c(new Object[]{new Integer(i9), httpError}, this, f14987a, false, 6279).f1422a) {
                                return;
                            }
                            super.onResponseError(i9, httpError);
                            if (ak.this.U()) {
                                return;
                            }
                            FragmentActivity fragmentActivity = ak.this.i;
                            if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
                                str2 = httpError.getError_msg();
                            } else {
                                str2 = ImString.get(R.string.app_favorite_no_network);
                            }
                            ActivityToastUtil.showActivityToast(fragmentActivity, str2);
                        }
                    });
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073tZ", "0");
                ak.this.M(arrayList, j, null);
            }
        }, hashSet2.isEmpty() ? 0L : com.xunmeng.pinduoduo.favbase.n.c.c());
    }

    public void M(List<com.xunmeng.pinduoduo.favbase.model.f> list, long j, String str) {
        String str2;
        String str3;
        if (com.android.efix.d.c(new Object[]{list, new Long(j), str}, this, f14979a, false, 6496).f1422a) {
            return;
        }
        try {
            if (this.aS != 0) {
                com.xunmeng.pinduoduo.favbase.i.a aVar = new com.xunmeng.pinduoduo.favbase.i.a(this.bc);
                if (com.xunmeng.pinduoduo.favbase.n.a.d() && aVar.a()) {
                    Context context = ((ao) this.aS).getContext();
                    if (com.xunmeng.pinduoduo.favbase.model.h.b(this.h)) {
                        str3 = "5";
                    } else {
                        str3 = "4";
                    }
                    aVar.b(context, j, str3, str);
                    return;
                }
                if (com.xunmeng.pinduoduo.favbase.n.a.d()) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073u8", "0");
                }
                com.xunmeng.pinduoduo.favbase.i.a aVar2 = new com.xunmeng.pinduoduo.favbase.i.a(list, this.bc);
                Context context2 = ((ao) this.aS).getContext();
                if (com.xunmeng.pinduoduo.favbase.model.h.b(this.h)) {
                    str2 = "5";
                } else {
                    str2 = "4";
                }
                aVar2.b(context2, j, str2, str);
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            PLog.logI("combinePayWay", "has exception, " + e.toString(), "0");
            com.xunmeng.pinduoduo.favbase.n.w.g("openPay", e.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void al(List list, IDialog iDialog, View view) {
        this.b.as((com.xunmeng.pinduoduo.favbase.c.a) this.aS).o(list, "NORMAL", false, false);
    }

    ak() {
        this.e = 1;
        this.f = null;
        this.aV = false;
        this.aW = true;
        this.aZ = null;
        this.bb = null;
        this.k = false;
        this.bf = new HashSet<>();
        this.bi = false;
        this.bj = 1;
        this.r = null;
        this.bk = com.pushsdk.a.d;
    }

    public ak(String str, String str2, JsonElement jsonElement, String str3) {
        this.e = 1;
        this.f = null;
        this.aV = false;
        this.aW = true;
        this.aZ = null;
        this.bb = null;
        this.k = false;
        this.bf = new HashSet<>();
        this.bi = false;
        this.bj = 1;
        this.r = null;
        this.bk = com.pushsdk.a.d;
        this.h = str;
        this.aX = str2;
        this.bc = "fav_list";
        this.aY = JSONFormatUtils.jsonElementToJSONObject(jsonElement);
        this.r = str3;
    }

    public ak(FavListModel favListModel, FavViewModel favViewModel, Bundle bundle, String str, String str2, JsonElement jsonElement, String str3, String str4) {
        this.e = 1;
        this.f = null;
        this.aV = false;
        this.aW = true;
        this.aZ = null;
        this.bb = null;
        this.k = false;
        this.bf = new HashSet<>();
        this.bi = false;
        this.bj = 1;
        this.r = null;
        this.bk = com.pushsdk.a.d;
        this.b = favListModel;
        this.aT = favViewModel;
        this.g = new com.xunmeng.pinduoduo.favbase.model.i();
        this.j = bundle;
        this.h = str;
        this.aX = str2;
        this.bc = str3;
        this.aY = JSONFormatUtils.jsonElementToJSONObject(jsonElement);
        this.bk = str4;
    }
}
