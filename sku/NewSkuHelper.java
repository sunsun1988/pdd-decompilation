package com.xunmeng.pinduoduo.sku;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.entity.GoodsDetailTransition;
import com.xunmeng.pinduoduo.entity.GroupEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.PostcardExt;
import com.xunmeng.pinduoduo.goods.sku.ISkuDataProvider;
import com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt;
import com.xunmeng.pinduoduo.interfaces.IRegionService;
import com.xunmeng.pinduoduo.sku.entity.SkuResponse;
import com.xunmeng.pinduoduo.sku.k.a;
import com.xunmeng.pinduoduo.sku.model.SkuDataProvider;
import com.xunmeng.pinduoduo.sku.n.q;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.helper.INewSkuHelper;
import com.xunmeng.pinduoduo.sku_service.util.ISkuManager;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NewSkuHelper implements q.a, INewSkuHelper {
    public Activity activity;
    private boolean canPopupSingle;
    private boolean canPopupSingleSpec;
    private String defaultSkuId;
    private Map<String, String> eventData;
    public Map<String, String> extra;
    private String goodsId;
    private String groupOrderId;
    private boolean hideGoodsAmount;
    private ISkuManager.a iSkuDataListener;
    private List<String> limitSkuLists;
    private String limitToast;
    private ISkuManager.d listener;
    private boolean loadingAndBanClickEvent;
    private String oakStage;
    private Map<String, String> ocMap;
    private String pageFrom;
    private Map<String, String> passMap;
    private long requestTimeout;
    private String sourceChannel;
    private Object tag;
    String skuIdentifier = com.pushsdk.a.d;
    private long defaultGoodsNumber = 1;
    private boolean showGoodsNameStyle = false;
    private boolean forceUseDefSku = false;
    private boolean forbiddenMultiChoose = false;
    private final IRegionService regionService = (IRegionService) Router.build("region_service").getGlobalService(IRegionService.class);
    private final ISkuManager.c skuForwardBundle = new ISkuManager.c();
    private final SkuManager skuManager = new SkuManager();
    private final com.xunmeng.pinduoduo.sku.k.a requestService = new com.xunmeng.pinduoduo.sku.k.a();
    private final Postcard postcard = new Postcard();

    private boolean go2Buy(ISkuDataProvider iSkuDataProvider, GoodsDetailTransition goodsDetailTransition, ISkuManagerExt iSkuManagerExt) {
        GoodsResponse goodsResponse;
        int i;
        String str;
        int i2;
        ISkuManager.d dVar;
        if (iSkuDataProvider == null) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00074Us", "0");
            return false;
        }
        com.xunmeng.pinduoduo.goods.model.aa goodsModel = iSkuDataProvider.getGoodsModel();
        if (goodsModel != null) {
            goodsResponse = goodsModel.d();
        } else {
            goodsResponse = null;
        }
        if (goodsResponse != null) {
            i = goodsResponse.getEvent_type();
        } else {
            i = 0;
        }
        com.xunmeng.pinduoduo.interfaces.c groupOrderIdProvider = iSkuDataProvider.getGroupOrderIdProvider();
        int i3 = -1;
        if (groupOrderIdProvider != null) {
            int groupRole = groupOrderIdProvider.getGroupRole();
            int status = groupOrderIdProvider.getStatus();
            str = groupOrderIdProvider.getGroupOrderId();
            i2 = groupRole;
            i3 = status;
        } else {
            str = null;
            i2 = -1;
        }
        if (iSkuManagerExt != null) {
            dVar = iSkuManagerExt.getSkuManagerListener();
        } else {
            dVar = null;
        }
        if (i3 == 0) {
            if (!com.xunmeng.pinduoduo.sku.n.k.b(goodsModel, iSkuManagerExt)) {
                if (i2 != 2 && i2 != 1) {
                    return handleBuyPop(goodsModel, goodsDetailTransition, iSkuManagerExt, iSkuDataProvider, null);
                }
                if (!(dVar != null ? dVar.b(null) : false)) {
                    com.xunmeng.pinduoduo.router.e.j(this.activity, com.xunmeng.pinduoduo.sku.n.k.u(str, i));
                    if (dVar != null) {
                        dVar.p();
                    }
                }
                return true;
            }
            return handleBuyPop(goodsModel, goodsDetailTransition, iSkuManagerExt, iSkuDataProvider, null);
        }
        return handleBuyPop(goodsModel, goodsDetailTransition, iSkuManagerExt, iSkuDataProvider, null);
    }

    private boolean handleBuyPop(final com.xunmeng.pinduoduo.goods.model.aa aaVar, final GoodsDetailTransition goodsDetailTransition, ISkuManagerExt iSkuManagerExt, ISkuDataProvider iSkuDataProvider, Map<String, String> map) {
        final GoodsResponse goodsResponse;
        Activity activity;
        final com.xunmeng.pinduoduo.interfaces.c groupOrderIdProvider;
        String groupOrderId;
        List<SkuEntity> sku;
        List<SkuEntity> sku2;
        SkuEntity skuEntity = null;
        final ISkuManager.d dVar = null;
        skuEntity = null;
        skuEntity = null;
        if (aaVar != null) {
            goodsResponse = aaVar.d();
        } else {
            goodsResponse = null;
        }
        if (goodsResponse == null || (activity = this.activity) == null || activity.isFinishing()) {
            return false;
        }
        if (iSkuDataProvider == null) {
            groupOrderIdProvider = null;
        } else {
            groupOrderIdProvider = iSkuDataProvider.getGroupOrderIdProvider();
        }
        if (groupOrderIdProvider == null) {
            groupOrderId = null;
        } else {
            groupOrderId = groupOrderIdProvider.getGroupOrderId();
        }
        if (!TextUtils.isEmpty(groupOrderId) && com.xunmeng.pinduoduo.sku.n.k.j(aaVar)) {
            if (iSkuManagerExt != null) {
                dVar = iSkuManagerExt.getSkuManagerListener();
            }
            if (iSkuManagerExt != null && (sku2 = goodsResponse.getSku()) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(sku2) == 1) {
                iSkuManagerExt.setSingleSkuEntity((SkuEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(sku2, 0));
            }
            com.xunmeng.pinduoduo.sku.n.k.i(this.activity, new View.OnClickListener(dVar, goodsResponse) { // from class: com.xunmeng.pinduoduo.sku.d

                /* renamed from: a  reason: collision with root package name */
                private final ISkuManager.d f20916a;
                private final GoodsEntity b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NewSkuHelper.lambda$handleBuyPop$1$NewSkuHelper(this.f20916a, this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20916a = dVar;
                    this.b = goodsResponse;
                }
            });
        } else if (com.xunmeng.pinduoduo.sku.n.k.b(aaVar, iSkuManagerExt)) {
            if (this.activity.isFinishing() || iSkuManagerExt == null) {
                return false;
            }
            if (iSkuDataProvider == null) {
                iSkuManagerExt.try2Show(this.activity, null, aaVar, null, goodsDetailTransition);
            } else {
                iSkuManagerExt.try2Show(this.activity, iSkuDataProvider.getHasLocalGroupProvider(), aaVar, iSkuDataProvider.getGroupOrderIdProvider(), goodsDetailTransition);
            }
        } else {
            if (iSkuManagerExt != null && (sku = goodsResponse.getSku()) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(sku) == 1) {
                skuEntity = (SkuEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(sku, 0);
                iSkuManagerExt.setSingleSkuEntity(skuEntity);
            }
            SkuEntity skuEntity2 = skuEntity;
            if (com.xunmeng.pinduoduo.sku.n.c.c(aaVar, skuEntity2, goodsDetailTransition)) {
                final com.xunmeng.pinduoduo.goods.widget.ac a2 = com.xunmeng.pinduoduo.goods.widget.ac.a(this.activity, false);
                a2.show();
                com.xunmeng.pinduoduo.sku.n.c.g(aaVar, skuEntity2, new com.xunmeng.pinduoduo.goods.sku.b() { // from class: com.xunmeng.pinduoduo.sku.NewSkuHelper.1
                    @Override // com.xunmeng.pinduoduo.goods.sku.b
                    public void g(boolean z) {
                        Logger.logI("NewSkuHelper", "[takeCouponCallback]:" + z, "0");
                        if (!com.xunmeng.pinduoduo.util.x.a(NewSkuHelper.this.activity)) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ur", "0");
                            return;
                        }
                        a2.dismiss();
                        NewSkuHelper newSkuHelper = NewSkuHelper.this;
                        newSkuHelper.directlyForward(newSkuHelper.activity, aaVar, goodsDetailTransition, groupOrderIdProvider, NewSkuHelper.this.extra, null);
                    }
                });
            } else {
                directlyForward(this.activity, aaVar, goodsDetailTransition, groupOrderIdProvider, this.extra, null);
            }
        }
        return true;
    }

    private void addPageSn(Map<String, String> map) {
        Activity activity = this.activity;
        if (activity instanceof com.aimi.android.common.interfaces.c) {
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(((com.aimi.android.common.interfaces.c) activity).getPageContext(), "page_sn");
            if (!TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "page_sn", str);
            }
            String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(((com.aimi.android.common.interfaces.c) this.activity).getReferPageContext(), "refer_page_sn");
            if (!TextUtils.isEmpty(str2)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "refer_page_sn", str2);
            }
        }
    }

    private void forwardReDirectUrl(String str, ISkuManager.d dVar) {
        ForwardProps url2ForwardProps;
        if (dVar != null && !dVar.s(str) && (url2ForwardProps = RouterService.getInstance().url2ForwardProps(str)) != null && !dVar.b(null)) {
            com.xunmeng.pinduoduo.router.e.a(this.activity, url2ForwardProps, this.eventData);
            dVar.p();
        }
    }

    private com.xunmeng.pinduoduo.goods.service.b initRequestBodyProvider() {
        com.xunmeng.pinduoduo.goods.service.b bVar = new com.xunmeng.pinduoduo.goods.service.b(PostcardExt.parseFromPostcard(this.postcard, true));
        if (com.aimi.android.common.auth.b.K()) {
            this.regionService.readAddressCacheModel(bVar);
        }
        return bVar;
    }

    private ISkuManager.e initSkuPopupBundle(SkuResponse skuResponse) {
        ISkuManager.e eVar = new ISkuManager.e();
        eVar.f21756a = skuResponse.getChatToast();
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$handleBuyPop$1$NewSkuHelper(ISkuManager.d dVar, GoodsEntity goodsEntity, View view) {
        boolean z;
        if (dVar != null) {
            z = dVar.b(null);
        } else {
            z = false;
        }
        if (!z) {
            com.xunmeng.pinduoduo.router.e.l(view.getContext(), goodsEntity.getGoods_id());
            if (dVar != null) {
                dVar.p();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.n.q.a
    public boolean a(String str, String str2) {
        ISkuManager.d skuManagerListener = this.skuManager.getSkuManagerListener();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074US\u0005\u0007%s\u0005\u0007%s\u0005\u0007%b", "0", str, str2, false);
        this.skuForwardBundle.c = str;
        this.skuForwardBundle.d = str2;
        if (skuManagerListener.b(this.skuForwardBundle)) {
            return true;
        }
        skuManagerListener.p();
        return false;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.INewSkuHelper
    public void exec(final boolean z) {
        if (z) {
            this.skuManager.showLoading();
        }
        ISkuManager.d dVar = this.listener;
        if (dVar != null) {
            dVar.g();
        }
        if (this.extra == null) {
            this.extra = new HashMap(2);
        }
        addPageSn(this.extra);
        this.requestService.e(this.tag, initRequestBodyProvider().e(this.extra), this.requestTimeout, new a.InterfaceC0858a(this, z) { // from class: com.xunmeng.pinduoduo.sku.c
            private final NewSkuHelper b;
            private final boolean c;

            @Override // com.xunmeng.pinduoduo.sku.k.a.InterfaceC0858a
            public void a() {
                this.b.lambda$exec$0$NewSkuHelper(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = z;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.INewSkuHelper
    public boolean go2Buy(Object obj) {
        if (obj instanceof ISkuDataProvider) {
            return go2Buy((ISkuDataProvider) obj, new GoodsDetailTransition(), this.skuManager);
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.INewSkuHelper
    public INewSkuHelper init(com.xunmeng.pinduoduo.sku_service.helper.a aVar) {
        Object obj;
        Object obj2;
        Activity activity = aVar.b;
        this.activity = activity;
        this.skuManager.setActivity(activity);
        String str = aVar.c;
        this.goodsId = str;
        if (!TextUtils.isEmpty(str)) {
            this.postcard.setGoods_id(this.goodsId);
        }
        this.oakStage = aVar.d;
        this.sourceChannel = aVar.f;
        this.forceUseDefSku = aVar.B;
        this.forbiddenMultiChoose = aVar.D;
        Map<String, String> G = aVar.G();
        this.passMap = G;
        if (G == null) {
            this.passMap = new HashMap();
        }
        String str2 = "1";
        if (com.xunmeng.pinduoduo.sku.a.a.i()) {
            Map<String, String> map = this.passMap;
            if (this.forceUseDefSku) {
                obj = "1";
            } else {
                obj = "0";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "forceUseDefSku", obj);
            Map<String, String> map2 = this.passMap;
            if (this.forbiddenMultiChoose) {
                obj2 = "1";
            } else {
                obj2 = "0";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(map2, "forbiddenMultiChoose", obj2);
        }
        Map<String, String> map3 = this.passMap;
        if (!aVar.v) {
            str2 = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map3, "keepCurrentPage", str2);
        if (!TextUtils.isEmpty(this.sourceChannel)) {
            this.passMap.putAll(com.xunmeng.pinduoduo.arch.config.internal.util.b.a("source_channel", this.sourceChannel).c());
            this.postcard.setPassMap(this.passMap);
        }
        this.tag = aVar.g;
        this.requestTimeout = aVar.t;
        Map<String, String> E = aVar.E();
        this.extra = E;
        if (E == null) {
            this.extra = new HashMap(2);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.extra, "_oak_stage", this.oakStage);
        this.eventData = aVar.H();
        this.limitSkuLists = aVar.I();
        String str3 = aVar.q;
        this.limitToast = str3;
        this.skuManager.setLimitSkuLists(this.limitSkuLists, str3);
        String str4 = aVar.u;
        this.skuIdentifier = str4;
        this.skuManager.setSkuIdentifier(str4);
        this.defaultSkuId = aVar.r;
        this.defaultGoodsNumber = aVar.s;
        if (!TextUtils.isEmpty(this.defaultSkuId)) {
            this.postcard.setSku_id(this.defaultSkuId);
        }
        long j = this.defaultGoodsNumber;
        if (j >= 1) {
            this.postcard.setGoods_number(j);
        }
        Map<String, String> F = aVar.F();
        this.ocMap = F;
        if (F != null) {
            for (Map.Entry<String, String> entry : F.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    this.postcard.putOc(entry.getKey(), entry.getValue());
                }
            }
        }
        String str5 = aVar.k;
        this.groupOrderId = str5;
        if (!TextUtils.isEmpty(str5)) {
            this.postcard.setGroup_order_id(this.groupOrderId);
        }
        String str6 = aVar.l;
        this.pageFrom = str6;
        if (!TextUtils.isEmpty(str6)) {
            this.postcard.setPage_from(this.pageFrom);
        }
        boolean z = aVar.w;
        this.canPopupSingle = z;
        this.skuManager.canPopupSingle(z);
        boolean z2 = aVar.x;
        this.canPopupSingleSpec = z2;
        this.skuManager.setCanPopupSingleSpec(z2);
        boolean z3 = aVar.y;
        this.loadingAndBanClickEvent = z3;
        this.skuManager.setLoadingAndBanClickEvent(z3);
        boolean z4 = aVar.z;
        this.hideGoodsAmount = z4;
        this.skuManager.hideGoodsAmount(z4);
        boolean z5 = aVar.A;
        this.showGoodsNameStyle = z5;
        this.skuManager.setShowGoodsNameStyle(z5);
        ISkuManager.b bVar = aVar.n;
        this.listener = bVar;
        this.skuManager.listen(bVar);
        this.iSkuDataListener = aVar.o;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void lambda$exec$0$NewSkuHelper(boolean z) {
        boolean z2;
        boolean z3;
        SkuDataProvider skuDataProvider;
        boolean z4;
        List<SkuEntity> skuList;
        Activity activity = this.activity;
        if (activity != null && activity.isFinishing()) {
            return;
        }
        SkuResponse skuResponse = this.requestService.f20931a;
        int i = 0;
        if (com.xunmeng.pinduoduo.sku.a.a.i() && this.forceUseDefSku) {
            if (!TextUtils.isEmpty(this.defaultSkuId)) {
                if (skuResponse != null && (skuList = skuResponse.getSkuList()) != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(skuList);
                    while (V.hasNext()) {
                        SkuEntity skuEntity = (SkuEntity) V.next();
                        if (!TextUtils.equals(skuEntity.getSku_id(), this.defaultSkuId)) {
                            arrayList.add(skuEntity);
                        } else {
                            skuEntity.setPreviewPriority(0);
                        }
                    }
                    skuList.removeAll(arrayList);
                }
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074UY", "0");
            }
        }
        if (skuResponse != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            com.xunmeng.pinduoduo.sku.n.r.b("NewSkuHelper", "需要拉起面板");
            if (skuResponse != null) {
                String redirectUrl = skuResponse.getRedirectUrl();
                if (redirectUrl != null && !TextUtils.isEmpty(redirectUrl)) {
                    com.xunmeng.pinduoduo.sku.n.r.b("NewSkuHelper", "拉起面板失败，重定向跳转，url:" + redirectUrl);
                    forwardReDirectUrl(redirectUrl, this.listener);
                } else {
                    SkuDataProvider skuDataProvider2 = new SkuDataProvider(skuResponse, this.postcard, this.extra, this.skuManager);
                    this.skuManager.setGoodsModel(skuDataProvider2.getGoodsModel());
                    if (skuDataProvider2.showSku) {
                        com.xunmeng.pinduoduo.sku.n.r.b("NewSkuHelper", "允许拉起快捷下单面板");
                        go2Buy(skuDataProvider2, new GoodsDetailTransition(), this.skuManager);
                    } else {
                        com.xunmeng.pinduoduo.sku.n.r.b("NewSkuHelper", "不允许拉起快捷下单面板：" + skuResponse.getChatToast());
                        com.xunmeng.pinduoduo.sku.n.k.A(this.activity, skuResponse.getChatToast());
                        z4 = i;
                    }
                }
                i = z2;
                z4 = i;
            } else {
                if (this.requestService.c != null) {
                    i = this.requestService.c.getError_code();
                }
                com.xunmeng.pinduoduo.sku.n.r.b("NewSkuHelper", "拉起面板失败，sku数据为空，httpErrorCode：" + i);
                if (i == 49001) {
                    com.xunmeng.pinduoduo.sku.n.k.A(this.activity, ImString.get(R.string.app_sku_goods_not_existing));
                }
                z4 = z2;
                if (this.requestService.d instanceof TimeoutException) {
                    com.xunmeng.pinduoduo.sku.n.k.A(this.activity, ImString.get(R.string.app_sku_request_sku_time_out));
                    z4 = z2;
                }
            }
            ISkuManager.d dVar = this.listener;
            if (dVar != null) {
                dVar.f(z4);
            }
            this.skuManager.hideLoading();
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("NewSkuHelper", "不需要拉起面板");
        ISkuManager.e eVar = null;
        if (skuResponse != null) {
            eVar = initSkuPopupBundle(skuResponse);
            skuDataProvider = new SkuDataProvider(skuResponse, this.postcard, this.extra);
            z3 = skuDataProvider.showSku;
            if (!z3) {
                i = 8;
            }
        } else {
            if (this.requestService.c != null) {
                i = this.requestService.c.getError_code();
            }
            if (i == 49001) {
                i = 6;
                z3 = z2;
            } else {
                z3 = z2;
                i = 5;
            }
            skuDataProvider = null;
        }
        ISkuManager.d dVar2 = this.listener;
        if (dVar2 != null) {
            dVar2.f(z3);
        }
        this.skuManager.hideLoading();
        ISkuManager.a aVar = this.iSkuDataListener;
        if (aVar != null) {
            if (z3) {
                aVar.c(skuDataProvider, eVar);
            } else {
                aVar.d(i, eVar);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.INewSkuHelper
    public void setListener(ISkuManager.b bVar) {
        this.listener = bVar;
        this.skuManager.listen(bVar);
    }

    public void directlyForward(Activity activity, com.xunmeng.pinduoduo.goods.model.aa aaVar, GoodsDetailTransition goodsDetailTransition, com.xunmeng.pinduoduo.interfaces.c cVar, Map<String, String> map, Map<String, String> map2) {
        GroupEntity j = aaVar.j(goodsDetailTransition.isSingle());
        if (j != null) {
            this.skuForwardBundle.b = j.getGroup_id();
        }
        com.xunmeng.pinduoduo.sku.n.q.e(activity, aaVar, goodsDetailTransition, cVar, map, map2, this);
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.INewSkuHelper
    public ISkuManager getSkuManager() {
        return this.skuManager;
    }
}
