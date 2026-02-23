package com.xunmeng.pinduoduo.goods.model;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.entity.GroupEntity;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.GoodsDetailTransitionExt;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.PostcardExt;
import com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt;
import com.xunmeng.pinduoduo.goods.sku.StaticSkuDataProvider;
import com.xunmeng.pinduoduo.goods.util.ak;
import com.xunmeng.pinduoduo.goods.util.an;
import com.xunmeng.pinduoduo.goods.util.ap;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.util.ISkuManager;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ag implements ak.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16050a;
    public boolean c;
    public m d;
    public ISkuManagerExt e;
    public int f;
    public ISkuManager.b g;
    private WeakReference<Activity> s;
    private Runnable t = new Runnable() { // from class: com.xunmeng.pinduoduo.goods.model.ag.1
        @Override // java.lang.Runnable
        public void run() {
            ag.this.f = 0;
        }
    };
    private WeakReference<Activity> u;

    private void A(final int i, String str, GoodsDetailTransitionExt goodsDetailTransitionExt) {
        PostcardExt postcardExt;
        GoodsDetailTransitionExt goodsDetailTransitionExt2;
        if (com.android.efix.d.c(new Object[]{new Integer(i), str, goodsDetailTransitionExt}, this, f16050a, false, 22007).f1422a || ak.a(h(), this.d, this)) {
            return;
        }
        if (com.xunmeng.pinduoduo.goods.util.ag.e(this.d, this.e)) {
            z zVar = new z(i) { // from class: com.xunmeng.pinduoduo.goods.model.ah

                /* renamed from: a  reason: collision with root package name */
                private final int f16057a;

                @Override // com.xunmeng.pinduoduo.goods.model.z
                public int getHasLocalGroup() {
                    return ag.r(this.f16057a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16057a = i;
                }
            };
            m mVar = this.d;
            Map<String, String> map = null;
            if (mVar != null) {
                postcardExt = mVar.f;
            } else {
                postcardExt = null;
            }
            if (postcardExt != null) {
                map = postcardExt.getOcMap();
            }
            com.xunmeng.pinduoduo.goods.sku.c cVar = new com.xunmeng.pinduoduo.goods.sku.c(str, map);
            if (postcardExt != null) {
                cVar.setDefaultGoodsNumber(postcardExt.getGoods_number());
            }
            GoodsDetailTransitionExt goodsDetailTransitionExt3 = new GoodsDetailTransitionExt(false, false);
            if (goodsDetailTransitionExt != null) {
                goodsDetailTransitionExt2 = goodsDetailTransitionExt;
            } else {
                goodsDetailTransitionExt2 = goodsDetailTransitionExt3;
            }
            goodsDetailTransitionExt2.append("group_type_v2", GalerieService.APPID_C);
            goodsDetailTransitionExt2.setSourceChannel(1);
            this.e.setSelectedSkuMap(this.d.n());
            this.e.try2Show(h(), zVar, this.d, cVar, goodsDetailTransitionExt2);
            return;
        }
        B(str);
    }

    private void B(final String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f16050a, false, 22008).f1422a) {
            return;
        }
        final Activity h = h();
        if (!com.xunmeng.pinduoduo.util.x.b(h)) {
            return;
        }
        final SkuEntity f = com.xunmeng.pinduoduo.goods.util.ag.f(this.d);
        if (this.e.shouldAutoTakeCoupon(this.d, f, null)) {
            final com.xunmeng.pinduoduo.goods.widget.ac a2 = com.xunmeng.pinduoduo.goods.widget.ac.a(h, false);
            a2.show();
            this.e.autoTakeCoupon(this.d, f, new com.xunmeng.pinduoduo.goods.sku.b() { // from class: com.xunmeng.pinduoduo.goods.model.ag.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f16052a;

                @Override // com.xunmeng.pinduoduo.goods.sku.b
                public void g(boolean z) {
                    if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f16052a, false, 21972).f1422a) {
                        return;
                    }
                    Logger.logI("JoinGroupUtils", "[takeCouponCallback]:" + z, "0");
                    if (!com.xunmeng.pinduoduo.util.x.b(h)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073DG", "0");
                        return;
                    }
                    a2.dismiss();
                    if (ag.this.d != null) {
                        ag.k(h, ag.this.d, ag.this.d.d(), f, str);
                    }
                }
            });
            return;
        }
        m mVar = this.d;
        if (mVar != null) {
            k(h, mVar, mVar.d(), f, str);
        }
    }

    public static void k(Context context, aa aaVar, GoodsEntity goodsEntity, SkuEntity skuEntity, String str) {
        String str2;
        String str3;
        if (com.android.efix.d.c(new Object[]{context, aaVar, goodsEntity, skuEntity, str}, null, f16050a, true, 22010).f1422a) {
            return;
        }
        if (skuEntity != null) {
            String sku_id = skuEntity.getSku_id();
            String batchSn = skuEntity.getBatchSn();
            if (batchSn == null) {
                str3 = com.pushsdk.a.d;
                str2 = sku_id;
            } else {
                str2 = sku_id;
                str3 = batchSn;
            }
        } else {
            str2 = com.pushsdk.a.d;
            str3 = str2;
        }
        GroupEntity j = aaVar.j(false);
        if (j == null) {
            return;
        }
        String concat = com.xunmeng.pinduoduo.goods.util.ag.k("order_checkout.html", str2, str3, j.getGroup_id(), goodsEntity.getGoods_id(), str).concat("&source_channel=").concat(String.valueOf(1));
        Postcard s = aaVar.s();
        if (s != null && s.getOcMap() != null && !s.getOcMap().isEmpty()) {
            concat = concat + "&" + com.xunmeng.pinduoduo.goods.util.ag.D(s.getOcMap());
        }
        ap.a(context, concat, aaVar, null, skuEntity);
    }

    private void v(GoodsViewModel goodsViewModel) {
        if (com.android.efix.d.c(new Object[]{goodsViewModel}, this, f16050a, false, 21984).f1422a) {
            return;
        }
        ISkuManagerExt iSkuManagerExt = (ISkuManagerExt) Router.build("sku_manager").getModuleService(ISkuManagerExt.class);
        this.e = iSkuManagerExt;
        iSkuManagerExt.setCanPopupSingleSpec(true);
        this.e.listen(new a(this, goodsViewModel));
    }

    private void w(b bVar) {
        String str;
        if (com.android.efix.d.c(new Object[]{bVar}, this, f16050a, false, 21988).f1422a) {
            return;
        }
        ISkuManagerExt iSkuManagerExt = this.e;
        if (TextUtils.isEmpty(bVar.h)) {
            str = ImString.getString((int) R.string.goods_detail_confirm);
        } else {
            str = bVar.h;
        }
        iSkuManagerExt.setButtonCopy(str);
        this.e.setCheckoutExtendMap(bVar.i);
    }

    private void x(int i, String str, GoodsDetailTransitionExt goodsDetailTransitionExt) {
        PostcardExt postcardExt;
        long goodsNumber;
        GoodsDetailTransitionExt goodsDetailTransitionExt2;
        if (com.android.efix.d.c(new Object[]{new Integer(i), str, goodsDetailTransitionExt}, this, f16050a, false, 21991).f1422a || ak.a(h(), this.d, this)) {
            return;
        }
        if (com.xunmeng.pinduoduo.goods.util.ag.e(this.d, this.e)) {
            m mVar = this.d;
            Map<String, String> map = null;
            if (mVar != null) {
                postcardExt = mVar.f;
            } else {
                postcardExt = null;
            }
            m mVar2 = this.d;
            if (postcardExt != null) {
                map = postcardExt.getOcMap();
            }
            StaticSkuDataProvider staticSkuDataProvider = new StaticSkuDataProvider(mVar2, i, str, map);
            if (postcardExt == null) {
                goodsNumber = 1;
            } else {
                goodsNumber = postcardExt.getGoodsNumber();
            }
            staticSkuDataProvider.setDefaultGoodsNumber(goodsNumber);
            GoodsDetailTransitionExt goodsDetailTransitionExt3 = new GoodsDetailTransitionExt();
            if (goodsDetailTransitionExt != null) {
                goodsDetailTransitionExt2 = goodsDetailTransitionExt;
            } else {
                goodsDetailTransitionExt2 = goodsDetailTransitionExt3;
            }
            goodsDetailTransitionExt2.append("group_type", "2");
            this.e.try2Show(h(), staticSkuDataProvider.getHasLocalGroupProvider(), this.d, staticSkuDataProvider, goodsDetailTransitionExt2);
            return;
        }
        B(str);
    }

    private void y(int i, String str, String str2) {
        PostcardExt postcardExt;
        long goodsNumber;
        if (com.android.efix.d.c(new Object[]{new Integer(i), str, str2}, this, f16050a, false, 21994).f1422a) {
            return;
        }
        m mVar = this.d;
        Map<String, String> map = null;
        if (mVar != null) {
            postcardExt = mVar.f;
        } else {
            postcardExt = null;
        }
        if (postcardExt != null) {
            postcardExt.setSku_id(str2);
        }
        m mVar2 = this.d;
        if (postcardExt != null) {
            map = postcardExt.getOcMap();
        }
        StaticSkuDataProvider staticSkuDataProvider = new StaticSkuDataProvider(mVar2, i, str, map);
        if (postcardExt == null) {
            goodsNumber = 1;
        } else {
            goodsNumber = postcardExt.getGoodsNumber();
        }
        staticSkuDataProvider.setDefaultGoodsNumber(goodsNumber);
        staticSkuDataProvider.setDefaultSkuId(str2);
        GoodsDetailTransitionExt goodsDetailTransitionExt = new GoodsDetailTransitionExt();
        if (n.m(this.d)) {
            goodsDetailTransitionExt.append("order_extra_type", "1");
        }
        this.e.try2ShowDetain(h(), staticSkuDataProvider.getHasLocalGroupProvider(), this.d, staticSkuDataProvider, goodsDetailTransitionExt);
    }

    private void z(int i, String str, GoodsDetailTransitionExt goodsDetailTransitionExt) {
        PostcardExt postcardExt;
        long goodsNumber;
        GoodsDetailTransitionExt goodsDetailTransitionExt2;
        if (com.android.efix.d.c(new Object[]{new Integer(i), str, goodsDetailTransitionExt}, this, f16050a, false, 22001).f1422a || ak.a(h(), this.d, this)) {
            return;
        }
        if (com.xunmeng.pinduoduo.goods.util.ag.e(this.d, this.e)) {
            m mVar = this.d;
            Map<String, String> map = null;
            if (mVar != null) {
                postcardExt = mVar.f;
            } else {
                postcardExt = null;
            }
            m mVar2 = this.d;
            if (postcardExt != null) {
                map = postcardExt.getOcMap();
            }
            StaticSkuDataProvider staticSkuDataProvider = new StaticSkuDataProvider(mVar2, i, str, map);
            if (postcardExt == null) {
                goodsNumber = 1;
            } else {
                goodsNumber = postcardExt.getGoodsNumber();
            }
            staticSkuDataProvider.setDefaultGoodsNumber(goodsNumber);
            GoodsDetailTransitionExt goodsDetailTransitionExt3 = new GoodsDetailTransitionExt();
            if (goodsDetailTransitionExt != null) {
                goodsDetailTransitionExt2 = goodsDetailTransitionExt;
            } else {
                goodsDetailTransitionExt2 = goodsDetailTransitionExt3;
            }
            goodsDetailTransitionExt2.append("group_type", "1");
            this.e.try2Show(h(), staticSkuDataProvider.getHasLocalGroupProvider(), this.d, staticSkuDataProvider, goodsDetailTransitionExt2);
            return;
        }
        B(str);
    }

    @Override // com.xunmeng.pinduoduo.goods.util.ak.a
    public void b(Activity activity) {
        if (com.android.efix.d.c(new Object[]{activity}, this, f16050a, false, 22028).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ej", "0");
        if (this.f != 0) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Ek", "0");
            return;
        }
        this.f = 1;
        this.u = new WeakReference<>(activity);
        ActivityToastUtil.showActivityToast(activity, ImString.getString((int) R.string.goods_detail_go_checkout_login));
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Goods).postDelayed("SkuController#onLoginSuccess#SkuLoginSuccess", this.t, 2000L);
    }

    public Activity h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16050a, false, 21980);
        if (c.f1422a) {
            return (Activity) c.b;
        }
        return this.s.get();
    }

    public Map<String, String> i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16050a, false, 21981);
        if (c.f1422a) {
            return (Map) c.b;
        }
        SkuEntity selectedSku = this.e.getSelectedSku();
        if (selectedSku != null) {
            HashMap hashMap = new HashMap(4);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sku_id", selectedSku.getSku_id());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "amount", String.valueOf(this.e.getSelectedNumber()));
            return hashMap;
        }
        return null;
    }

    public void j(b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, f16050a, false, 21986).f1422a || bVar == null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073DH\u0005\u0007%d", "0", Integer.valueOf(bVar.b));
        w(bVar);
        switch (bVar.b) {
            case 1:
                this.e.onConfigurationChanged();
                return;
            case 2:
                C(bVar.g, bVar.c, bVar.d, bVar.e, bVar.f);
                return;
            case 3:
                A(bVar.f, bVar.c, bVar.g);
                return;
            case 4:
                z(bVar.f, bVar.c, bVar.g);
                return;
            case 5:
                x(bVar.f, bVar.c, bVar.g);
                return;
            case 6:
                y(bVar.f, bVar.c, bVar.j);
                return;
            default:
                return;
        }
    }

    public Bitmap l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16050a, false, 22020);
        if (c.f1422a) {
            return (Bitmap) c.b;
        }
        return this.e.getContentBitmap();
    }

    public String m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16050a, false, 22022);
        if (c.f1422a) {
            return (String) c.b;
        }
        SkuEntity selectedSku = this.e.getSelectedSku();
        if (selectedSku != null) {
            return selectedSku.getSku_id();
        }
        return com.pushsdk.a.d;
    }

    public void n(m mVar, SkuEntity skuEntity, GoodsDetailTransitionExt goodsDetailTransitionExt, String str, PostcardExt postcardExt) {
        String str2;
        String str3;
        if (com.android.efix.d.c(new Object[]{mVar, skuEntity, goodsDetailTransitionExt, str, postcardExt}, this, f16050a, false, 22024).f1422a || mVar == null) {
            return;
        }
        boolean isSingle = goodsDetailTransitionExt.isSingle();
        if (skuEntity != null) {
            String sku_id = skuEntity.getSku_id();
            String batchSn = skuEntity.getBatchSn();
            if (batchSn == null) {
                str3 = com.pushsdk.a.d;
                str2 = sku_id;
            } else {
                str2 = sku_id;
                str3 = batchSn;
            }
        } else {
            str2 = com.pushsdk.a.d;
            str3 = str2;
        }
        GroupEntity j = mVar.j(isSingle);
        if (j == null) {
            ActivityToastUtil.showActivityToast(h(), ImString.getString((int) R.string.goods_detail_go_order_checkout_error));
            return;
        }
        String str4 = com.xunmeng.pinduoduo.goods.util.ag.k("order_checkout.html", str2, str3, j.getGroup_id(), mVar.u(), str) + "&source_channel=" + goodsDetailTransitionExt.getSourceChannel();
        if (postcardExt != null && postcardExt.getOcMap() != null && !postcardExt.getOcMap().isEmpty()) {
            str4 = str4 + "&" + com.xunmeng.pinduoduo.goods.util.ag.D(postcardExt.getOcMap());
        }
        if (TextUtils.isEmpty(str) && postcardExt != null && postcardExt.hasHistoryGroup()) {
            str4 = str4 + "&group_order_id=" + postcardExt.getHistoryGroupOrderId() + "&group_type=1";
        }
        ap.a(h(), str4, this.d, null, skuEntity);
    }

    public boolean o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f16050a, false, 22026);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        m mVar = this.d;
        return mVar != null && this.e.isSkuToPop(mVar);
    }

    public void p(m mVar) {
        WeakReference<Activity> weakReference;
        if (com.android.efix.d.c(new Object[]{mVar}, this, f16050a, false, 22029).f1422a) {
            return;
        }
        this.d = mVar;
        this.g = null;
        int i = this.f;
        if (i != 0 && (weakReference = this.u) != null) {
            if (i == 1) {
                this.e.try2Show(weakReference.get(), null, mVar, null, null);
            }
            this.f = 0;
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Goods).removeCallbacks(this.t);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends ISkuManager.b {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f16055a;
        private WeakReference<GoodsViewModel> h;
        private WeakReference<ag> i;

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.b, com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public boolean b(ISkuManager.c cVar) {
            ISkuManager.b bVar;
            com.android.efix.e c = com.android.efix.d.c(new Object[]{cVar}, this, f16055a, false, 21979);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            ag agVar = this.i.get();
            if (agVar != null && (bVar = agVar.g) != null) {
                return bVar.b(cVar);
            }
            return super.b(cVar);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.b, com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void c() {
            ag agVar;
            if (com.android.efix.d.c(new Object[0], this, f16055a, false, 21976).f1422a || (agVar = this.i.get()) == null) {
                return;
            }
            ISkuManager.b bVar = agVar.g;
            if (bVar != null) {
                bVar.d();
            }
            m mVar = agVar.d;
            if (mVar != null) {
                mVar.l(agVar.e.getSelectedSkuList());
            }
            agVar.c = false;
            GoodsViewModel goodsViewModel = this.h.get();
            if (goodsViewModel != null) {
                goodsViewModel.getDialogControl().c(false);
            }
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.b, com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void d() {
            ag agVar;
            if (com.android.efix.d.c(new Object[0], this, f16055a, false, 21975).f1422a || (agVar = this.i.get()) == null) {
                return;
            }
            m mVar = agVar.d;
            if (mVar != null) {
                an.a(mVar.f, mVar.u());
            }
            ISkuManager.b bVar = agVar.g;
            if (bVar != null) {
                bVar.d();
            }
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.b, com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void e() {
            ag agVar;
            if (com.android.efix.d.c(new Object[0], this, f16055a, false, 21977).f1422a || (agVar = this.i.get()) == null) {
                return;
            }
            ISkuManager.b bVar = agVar.g;
            if (bVar != null) {
                bVar.e();
            }
            agVar.c = true;
            GoodsViewModel goodsViewModel = this.h.get();
            if (goodsViewModel != null) {
                goodsViewModel.getDialogControl().c(true);
            }
        }

        public a(ag agVar, GoodsViewModel goodsViewModel) {
            this.i = new WeakReference<>(agVar);
            this.h = new WeakReference<>(goodsViewModel);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f16056a;
        public int b;
        public String c;
        public PostcardExt d;
        public boolean e = true;
        public int f;
        public GoodsDetailTransitionExt g;
        public String h;
        public Map<String, String> i;
        public String j;

        public static b k(int i) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, null, f16056a, true, 21974);
            if (c.f1422a) {
                return (b) c.b;
            }
            return new b(i);
        }

        public b(int i) {
            this.b = i;
        }

        public b l(String str) {
            this.c = str;
            return this;
        }

        public b m(PostcardExt postcardExt) {
            this.d = postcardExt;
            return this;
        }

        public b n(int i) {
            this.f = i;
            return this;
        }

        public b o(GoodsDetailTransitionExt goodsDetailTransitionExt) {
            this.g = goodsDetailTransitionExt;
            return this;
        }

        public b p(Map<String, String> map) {
            this.i = map;
            return this;
        }

        public b q(String str) {
            this.j = str;
            return this;
        }
    }

    private void C(GoodsDetailTransitionExt goodsDetailTransitionExt, final String str, final PostcardExt postcardExt, boolean z, final int i) {
        GoodsDetailTransitionExt goodsDetailTransitionExt2;
        CombineGroup combineGroup;
        boolean m;
        Map<String, String> map;
        String groupOrderId;
        String str2;
        if (com.android.efix.d.c(new Object[]{goodsDetailTransitionExt, str, postcardExt, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i)}, this, f16050a, false, 22011).f1422a || this.d == null || ak.a(h(), this.d, this)) {
            return;
        }
        if (goodsDetailTransitionExt == null) {
            goodsDetailTransitionExt2 = new GoodsDetailTransitionExt(false, false);
        } else {
            goodsDetailTransitionExt2 = goodsDetailTransitionExt;
        }
        ad adVar = this.d.M;
        Map<String, String> map2 = null;
        if (adVar != null) {
            combineGroup = adVar.f16048a;
        } else {
            combineGroup = null;
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cI() && combineGroup != null) {
            goodsDetailTransitionExt2.append("group_type", String.valueOf(combineGroup.getGroupType()));
        }
        if (com.xunmeng.pinduoduo.goods.util.j.aR()) {
            m = n.l(this.d, false);
        } else {
            m = n.m(this.d);
        }
        if (m) {
            goodsDetailTransitionExt2.append("order_extra_type", "1");
        }
        if (!TextUtils.isEmpty(str)) {
            goodsDetailTransitionExt2.setSourceChannel(2);
        } else if (postcardExt != null && postcardExt.hasHistoryGroup()) {
            goodsDetailTransitionExt2.append("group_type", "1");
            goodsDetailTransitionExt2.append("group_order_id", postcardExt.getHistoryGroupOrderId());
        }
        if (!TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.goods.util.ag.s(this.d)) {
            com.xunmeng.pinduoduo.goods.util.ag.t(h(), new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.goods.model.ag.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f16053a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (com.android.efix.d.c(new Object[]{view}, this, f16053a, false, 21971).f1422a) {
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073DF", "0");
                    com.xunmeng.pinduoduo.router.e.l(ag.this.h(), ag.this.d.u());
                }
            });
            return;
        }
        final Activity h = h();
        if (o()) {
            if ((h instanceof BaseActivity) && ((BaseActivity) h).isDestroy()) {
                return;
            }
            z zVar = new z(i) { // from class: com.xunmeng.pinduoduo.goods.model.ai

                /* renamed from: a  reason: collision with root package name */
                private final int f16058a;

                @Override // com.xunmeng.pinduoduo.goods.model.z
                public int getHasLocalGroup() {
                    return ag.q(this.f16058a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16058a = i;
                }
            };
            m mVar = this.d;
            if (mVar != null) {
                map = mVar.n();
            } else {
                map = null;
            }
            this.e.setSelectedSkuMap(map);
            if (postcardExt == null) {
                groupOrderId = com.pushsdk.a.d;
            } else {
                groupOrderId = postcardExt.getGroupOrderId();
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, groupOrderId) && com.xunmeng.pinduoduo.goods.util.j.aH()) {
                if (postcardExt != null) {
                    map2 = postcardExt.getOcMap();
                }
                com.xunmeng.pinduoduo.goods.sku.c cVar = new com.xunmeng.pinduoduo.goods.sku.c(str, map2);
                if (postcardExt != null) {
                    cVar.setDefaultGoodsNumber(postcardExt.getGoods_number());
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073DO\u0005\u0007%s", "0", str);
                this.e.try2Show(h, zVar, this.d, cVar, goodsDetailTransitionExt2, z);
                return;
            }
            Object[] objArr = new Object[1];
            if (postcardExt != null) {
                str2 = postcardExt.getGroupOrderId();
            } else {
                str2 = com.pushsdk.a.d;
            }
            objArr[0] = str2;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073DP\u0005\u0007%s", "0", objArr);
            this.e.try2Show(h, zVar, this.d, postcardExt, goodsDetailTransitionExt2, z);
        } else if (!com.xunmeng.pinduoduo.util.x.b(h)) {
        } else {
            final SkuEntity f = com.xunmeng.pinduoduo.goods.util.ag.f(this.d);
            if (this.e.shouldAutoTakeCoupon(this.d, f, goodsDetailTransitionExt2)) {
                final com.xunmeng.pinduoduo.goods.widget.ac a2 = com.xunmeng.pinduoduo.goods.widget.ac.a(h, false);
                a2.show();
                final GoodsDetailTransitionExt goodsDetailTransitionExt3 = goodsDetailTransitionExt2;
                this.e.autoTakeCoupon(this.d, f, new com.xunmeng.pinduoduo.goods.sku.b() { // from class: com.xunmeng.pinduoduo.goods.model.ag.4

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f16054a;

                    @Override // com.xunmeng.pinduoduo.goods.sku.b
                    public void g(boolean z2) {
                        if (com.android.efix.d.c(new Object[]{new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f16054a, false, 21973).f1422a) {
                            return;
                        }
                        Logger.logI("NavigationViewHolder", "[takeCouponCallback]:" + z2, "0");
                        if (!com.xunmeng.pinduoduo.util.x.b(h)) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073DB", "0");
                            return;
                        }
                        a2.dismiss();
                        ag agVar = ag.this;
                        agVar.n(agVar.d, f, goodsDetailTransitionExt3, str, postcardExt);
                    }
                });
                return;
            }
            n(this.d, f, goodsDetailTransitionExt2, str, postcardExt);
        }
    }

    public ag(Context context, m mVar) {
        GoodsViewModel fromContext = GoodsViewModel.fromContext(context);
        this.s = new WeakReference<>(com.xunmeng.pinduoduo.goods.util.n.c(context));
        this.d = mVar;
        v(fromContext);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int q(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int r(int i) {
        return i;
    }
}
