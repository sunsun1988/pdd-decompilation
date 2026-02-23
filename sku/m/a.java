package com.xunmeng.pinduoduo.sku.m;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.support.v4.widget.NestedScrollView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.entity.AreaNewEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.SkuCarShop;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.goods.model.aa;
import com.xunmeng.pinduoduo.interfaces.IRegionService;
import com.xunmeng.pinduoduo.location_api.ILocationService;
import com.xunmeng.pinduoduo.location_api.LIdData;
import com.xunmeng.pinduoduo.location_api.e;
import com.xunmeng.pinduoduo.sku.aj;
import com.xunmeng.pinduoduo.sku.m.j;
import com.xunmeng.pinduoduo.sku.m.p;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements View.OnClickListener, IRegionService.b, j.a, p.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20936a;
    private aa A;
    private aj C;
    private AreaNewEntity E;
    private String F;
    private String G;
    private String H;
    private IRegionService I;
    private j J;
    private TextView K;
    private i M;
    private p N;
    private SkuCarShop O;
    public ConstraintLayout d;
    public Context f;
    public com.xunmeng.pinduoduo.sku.k g;
    public String i;
    private View r;
    private View s;
    private ConstraintLayout t;
    private TagCloudLayout u;
    private TextView v;
    private TextView w;
    private TextView x;
    private TextView y;
    public LoadingViewHolder e = new LoadingViewHolder();
    private boolean z = false;
    private List<SkuCarShop.SendType> D = new ArrayList();
    public Double[] h = new Double[2];
    private final Map<SkuEntity, i> L = new HashMap();
    private r B = new r();

    private void P() {
        if (com.android.efix.d.c(new Object[0], this, f20936a, false, 12166).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.s, 0);
        this.t.setVisibility(0);
        this.d.setVisibility(8);
        p pVar = new p(this.f, this);
        this.N = pVar;
        this.u.setAdapter(pVar);
        this.N.a(this.D);
    }

    private void Q() {
        if (com.android.efix.d.c(new Object[0], this, f20936a, false, 12168).f1422a) {
            return;
        }
        final SkuEntity h = this.g.h();
        r rVar = this.B;
        aa aaVar = this.A;
        Double[] dArr = this.h;
        rVar.b(aaVar, dArr[0], dArr[1], this.i, h, this.M, new CMTCallback<i>() { // from class: com.xunmeng.pinduoduo.sku.m.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20937a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, i iVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), iVar}, this, f20937a, false, 12151).f1422a) {
                    return;
                }
                a aVar = a.this;
                if (!aVar.o(h, aVar.g.h())) {
                    return;
                }
                if (com.xunmeng.pinduoduo.util.x.a(a.this.f) && iVar != null && !TextUtils.isEmpty(iVar.b)) {
                    a.this.n(h, iVar);
                } else {
                    a.this.m(h);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                if (com.android.efix.d.c(new Object[0], this, f20937a, false, 12155).f1422a || !com.xunmeng.pinduoduo.util.x.a(a.this.f)) {
                    return;
                }
                a.this.d.setEnabled(true);
                a.this.e.hideLoading();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f20937a, false, 12153).f1422a) {
                    return;
                }
                a aVar = a.this;
                if (!aVar.o(h, aVar.g.h())) {
                    return;
                }
                a.this.m(h);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f20937a, false, 12152).f1422a) {
                    return;
                }
                a aVar = a.this;
                if (!aVar.o(h, aVar.g.h())) {
                    return;
                }
                a.this.m(h);
            }
        });
    }

    private void R() {
        if (com.android.efix.d.c(new Object[0], this, f20936a, false, 12171).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.address.lbs.b bVar = new com.xunmeng.pinduoduo.address.lbs.b();
        Context context = this.f;
        bVar.e(context, com.xunmeng.pinduoduo.address.lbs.d.a(context), new com.xunmeng.pinduoduo.address.lbs.c() { // from class: com.xunmeng.pinduoduo.sku.m.a.2
            public static com.android.efix.a c;

            @Override // com.xunmeng.pinduoduo.address.lbs.c
            public void a(double d, double d2) {
                if (com.android.efix.d.c(new Object[]{new Double(d), new Double(d2)}, this, c, false, 12150).f1422a || !com.xunmeng.pinduoduo.util.x.a(a.this.f)) {
                    return;
                }
                a.this.h[0] = Double.valueOf(d2);
                a.this.h[1] = Double.valueOf(d);
                PLog.logD(com.pushsdk.a.d, "\u0005\u00074Vy\u0005\u0007%s\u0005\u0007%s", "0", Double.valueOf(d2), Double.valueOf(d));
            }

            @Override // com.xunmeng.pinduoduo.address.lbs.c
            public void b() {
                if (com.android.efix.d.c(new Object[0], this, c, false, 12156).f1422a || !com.xunmeng.pinduoduo.util.x.a(a.this.f)) {
                    return;
                }
                PLog.logD(com.pushsdk.a.d, "\u0005\u00074VC", "0");
            }
        }, 5000L, "install_store");
        ((ILocationService) Router.build("ILocationService").getModuleService(ILocationService.class)).getLocationId(e.a.c().i("install_store").g(5000L).f(false).j(new com.xunmeng.pinduoduo.location_api.d() { // from class: com.xunmeng.pinduoduo.sku.m.a.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20938a;

            @Override // com.xunmeng.pinduoduo.location_api.d
            public void b(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f20938a, false, 12157).f1422a) {
                    return;
                }
                super.b(exc);
            }

            @Override // com.xunmeng.pinduoduo.location_api.d
            public void c(HttpError httpError, LIdData lIdData) {
                if (com.android.efix.d.c(new Object[]{httpError, lIdData}, this, f20938a, false, 12154).f1422a) {
                    return;
                }
                Logger.logI("SkuShopServiceSection", "onResponseSuccess." + lIdData.getLocationId(), "0");
                a.this.i = lIdData.getLocationId();
            }

            @Override // com.xunmeng.pinduoduo.location_api.d
            public void d() {
                if (com.android.efix.d.c(new Object[0], this, f20938a, false, 12159).f1422a) {
                    return;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074Vv", "0");
            }

            @Override // com.xunmeng.pinduoduo.location_api.d
            public void e(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f20938a, false, 12158).f1422a) {
                    return;
                }
                super.e(i, httpError);
            }

            @Override // com.xunmeng.pinduoduo.location_api.d
            public void f() {
                if (com.android.efix.d.c(new Object[0], this, f20938a, false, 12160).f1422a) {
                    return;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074Vw", "0");
            }

            @Override // com.xunmeng.pinduoduo.location_api.d
            public void g(int i) {
                if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f20938a, false, 12163).f1422a) {
                    return;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074VE", "0");
            }

            @Override // com.xunmeng.pinduoduo.location_api.d
            public void h(int i) {
                if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f20938a, false, 12161).f1422a) {
                    return;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074Vx", "0");
            }
        }).k(), "com.xunmeng.pinduoduo.sku.mall.SkuShopServiceSection");
    }

    private void S() {
        if (com.android.efix.d.c(new Object[0], this, f20936a, false, 12174).f1422a) {
            return;
        }
        if (this.E != null) {
            U();
            return;
        }
        this.e.showLoading(this.d);
        IRegionService iRegionService = (IRegionService) Router.build("region_service").getModuleService(IRegionService.class);
        this.I = iRegionService;
        iRegionService.getRegion(this);
    }

    private void T() {
        if (com.android.efix.d.c(new Object[0], this, f20936a, false, 12175).f1422a) {
            return;
        }
        this.e.hideLoading();
        ToastUtil.showToast(this.f, ImString.get(R.string.app_sku_shop_address_data_error));
    }

    private void U() {
        List<AreaNewEntity> list;
        String goods_id;
        if (com.android.efix.d.c(new Object[0], this, f20936a, false, 12176).f1422a || !com.xunmeng.pinduoduo.util.x.a(this.f)) {
            return;
        }
        if (this.J == null) {
            j jVar = new j(this.f);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.sku.mall.g_5");
            this.J = jVar;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.A);
        j jVar2 = this.J;
        aa aaVar = this.A;
        AreaNewEntity areaNewEntity = this.E;
        if (areaNewEntity != null) {
            list = areaNewEntity.getChildren();
        } else {
            list = null;
        }
        String str = this.F;
        String str2 = this.G;
        String str3 = this.H;
        if (a2 == null) {
            goods_id = com.pushsdk.a.d;
        } else {
            goods_id = a2.getGoods_id();
        }
        String str4 = goods_id;
        Double[] dArr = this.h;
        jVar2.f(aaVar, list, str, str2, str3, str4, dArr[0], dArr[1], this.i, this.M, this.g.h());
        this.J.e = this;
        this.J.show();
    }

    private void V() {
        if (com.android.efix.d.c(new Object[0], this, f20936a, false, 12178).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.r, 0);
        View view = this.r;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationX", -view.getWidth(), 0.0f);
        ofFloat.setDuration(300L);
        ofFloat.start();
    }

    @Override // com.xunmeng.pinduoduo.interfaces.IRegionService.b
    public void b(AreaNewEntity areaNewEntity) {
        if (com.android.efix.d.c(new Object[]{areaNewEntity}, this, f20936a, false, 12179).f1422a || !com.xunmeng.pinduoduo.util.x.a(this.f)) {
            return;
        }
        this.E = areaNewEntity;
        if (areaNewEntity == null) {
            T();
            return;
        }
        this.e.hideLoading();
        U();
    }

    public void j(aa aaVar) {
        if (com.android.efix.d.c(new Object[]{aaVar}, this, f20936a, false, 12164).f1422a) {
            return;
        }
        if (aaVar != null && aaVar.d() != null) {
            SkuSection g = com.xunmeng.pinduoduo.sku.n.t.g(aaVar);
            if (g == null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.s, 8);
                return;
            }
            SkuCarShop carShop = g.getCarShop();
            this.O = carShop;
            if (carShop != null && carShop.getSendType() != null) {
                this.A = aaVar;
                this.D.clear();
                aj ajVar = this.C;
                if (ajVar != null) {
                    ajVar.o = this.O;
                }
                List<SkuCarShop.SendType> sendType = this.O.getSendType();
                if (sendType != null) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(sendType);
                    while (V.hasNext()) {
                        SkuCarShop.SendType m23clone = ((SkuCarShop.SendType) V.next()).m23clone();
                        if (m23clone != null) {
                            this.D.add(m23clone);
                        }
                    }
                }
                if (!TextUtils.isEmpty(this.O.getTitle())) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.x, this.O.getTitle());
                }
                if (!TextUtils.isEmpty(this.O.getStoreTitle())) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.y, this.O.getStoreTitle());
                }
                R();
                P();
                this.C.x(1);
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.s, 8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.s, 8);
    }

    public void k() {
        SkuCarShop skuCarShop;
        if (com.android.efix.d.c(new Object[0], this, f20936a, false, 12165).f1422a || (skuCarShop = this.O) == null || skuCarShop.getActionType() != 1 || !this.z) {
            return;
        }
        SkuEntity h = this.g.h();
        i iVar = (i) com.xunmeng.pinduoduo.aop_defensor.l.h(this.L, h);
        if (iVar != null) {
            n(h, iVar);
        } else {
            Q();
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.m.p.a
    public void l(SkuCarShop.SendType sendType) {
        if (com.android.efix.d.c(new Object[]{sendType}, this, f20936a, false, 12167).f1422a) {
            return;
        }
        if (!this.z && sendType.getStatus() == 1 && sendType.getShowShop() == 1) {
            this.d.setVisibility(0);
            this.z = true;
            SkuEntity h = this.g.h();
            i iVar = (i) com.xunmeng.pinduoduo.aop_defensor.l.h(this.L, h);
            if (iVar != null) {
                n(h, iVar);
            } else {
                this.d.setEnabled(false);
                this.e.showLoading(this.d);
                Q();
            }
        } else {
            this.d.setVisibility(8);
            this.z = false;
        }
        aj ajVar = this.C;
        if (ajVar != null) {
            ajVar.am(sendType);
        }
    }

    public void m(SkuEntity skuEntity) {
        if (com.android.efix.d.c(new Object[]{skuEntity}, this, f20936a, false, 12169).f1422a || !com.xunmeng.pinduoduo.util.x.a(this.f)) {
            return;
        }
        this.M = null;
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.L, skuEntity, null);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.w, ImString.getString((int) R.string.app_sku_mall_none_hint));
        this.v.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.K, ImString.get(R.string.app_sku_mall_address_edit_no_address));
        SkuCarShop skuCarShop = this.O;
        if (skuCarShop != null && skuCarShop.getActionType() == 1) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.D);
            while (V.hasNext()) {
                SkuCarShop.SendType sendType = (SkuCarShop.SendType) V.next();
                if (sendType != null) {
                    sendType.setTypeWithPrice(com.pushsdk.a.d);
                }
            }
            this.N.a(this.D);
        }
        this.F = com.pushsdk.a.d;
        this.G = com.pushsdk.a.d;
        this.H = com.pushsdk.a.d;
        aj ajVar = this.C;
        if (ajVar != null) {
            ajVar.al(null);
        }
    }

    public void n(SkuEntity skuEntity, i iVar) {
        if (com.android.efix.d.c(new Object[]{skuEntity, iVar}, this, f20936a, false, 12170).f1422a || iVar == null) {
            return;
        }
        this.M = iVar;
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.L, skuEntity, iVar);
        Logger.logI("SkuShopServiceSection", iVar.toString(), "0");
        StringBuilder sb = new StringBuilder();
        String str = iVar.d;
        String str2 = iVar.e;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.K, ImString.get(R.string.app_sku_mall_address_edit));
            sb.append(str);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.K, ImString.get(R.string.app_sku_mall_address_edit_no_address));
            sb.append(ImString.getString((int) R.string.app_sku_mall_none_hint));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.w, sb.toString());
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.v, str2);
            this.v.setVisibility(0);
        } else {
            this.v.setVisibility(8);
        }
        SkuCarShop skuCarShop = this.O;
        if (skuCarShop != null && skuCarShop.getActionType() == 1) {
            long j = iVar.i;
            if (j > 0) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.D);
                while (V.hasNext()) {
                    SkuCarShop.SendType sendType = (SkuCarShop.SendType) V.next();
                    if (sendType != null) {
                        StringBuilder sb2 = new StringBuilder();
                        if (sendType.getShowShop() == 1) {
                            sb2.append(sendType.getType());
                            sb2.append(ImString.getString((int) R.string.app_sku_car_shop_with_price_prefix));
                            sb2.append(SourceReFormat.regularFormatPrice(j));
                        } else {
                            sb2.append(sendType.getType());
                            sb2.append(ImString.getString((int) R.string.app_sku_car_shop_with_price_zero));
                        }
                        sendType.setTypeWithPrice(sb2.toString());
                    }
                }
                this.N.a(this.D);
            }
        }
        this.F = iVar.f;
        this.G = iVar.g;
        this.H = iVar.h;
        aj ajVar = this.C;
        if (ajVar != null) {
            ajVar.al(iVar);
        }
    }

    public boolean o(SkuEntity skuEntity, SkuEntity skuEntity2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity, skuEntity2}, this, f20936a, false, 12172);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (skuEntity != null) {
            return skuEntity.equals(skuEntity2);
        }
        if (skuEntity2 != null) {
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f20936a, false, 12173).f1422a || com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        S();
    }

    @Override // com.xunmeng.pinduoduo.sku.m.j.a
    public void p(boolean z, i iVar) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), iVar}, this, f20936a, false, 12177).f1422a && com.xunmeng.pinduoduo.util.x.a(this.f) && z) {
            n(this.g.h(), iVar);
            V();
            this.J = null;
        }
    }

    public void q(NestedScrollView nestedScrollView, int i) {
        if (com.android.efix.d.c(new Object[]{nestedScrollView, new Integer(i)}, this, f20936a, false, 12180).f1422a) {
            return;
        }
        ConstraintLayout constraintLayout = this.t;
        if (i != 0 && i == 1) {
            constraintLayout = this.d;
        }
        nestedScrollView.smoothScrollTo(0, com.xunmeng.pinduoduo.sku.n.c.n(nestedScrollView, constraintLayout));
    }

    public a(Activity activity, View view, aj ajVar) {
        this.r = view;
        this.f = activity;
        this.C = ajVar;
        this.g = ajVar.g;
        this.s = view.findViewById(R.id.pdd_res_0x7f090f66);
        this.t = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f0904c5);
        this.u = (TagCloudLayout) view.findViewById(R.id.pdd_res_0x7f091635);
        this.d = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f0904c7);
        this.w = (TextView) view.findViewById(R.id.pdd_res_0x7f091b59);
        this.v = (TextView) view.findViewById(R.id.pdd_res_0x7f091b5a);
        this.K = (TextView) view.findViewById(R.id.pdd_res_0x7f091832);
        this.x = (TextView) view.findViewById(R.id.pdd_res_0x7f091b48);
        this.y = (TextView) view.findViewById(R.id.pdd_res_0x7f091b5d);
        com.xunmeng.pinduoduo.sku.n.b.a(this.d, this);
        if (com.xunmeng.pinduoduo.sku.n.c.m()) {
            com.xunmeng.pinduoduo.sku.n.c.l(this.x, 18.0f);
            com.xunmeng.pinduoduo.sku.n.c.l(this.y, 18.0f);
            com.xunmeng.pinduoduo.sku.n.c.l(this.w, 16.0f);
            com.xunmeng.pinduoduo.sku.n.c.l(this.v, 16.0f);
            com.xunmeng.pinduoduo.sku.n.c.l(this.K, 16.0f);
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.IRegionService.b
    public void c(String str, String str2) {
    }
}
