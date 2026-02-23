package com.xunmeng.pinduoduo.sku;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.ActivityToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.entity.GoodsDetailTransition;
import com.xunmeng.pinduoduo.entity.GroupEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.PostcardExt;
import com.xunmeng.pinduoduo.goods.sku.ISkuDataProvider;
import com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt;
import com.xunmeng.pinduoduo.goods.util.SkuHelperExt;
import com.xunmeng.pinduoduo.interfaces.IRegionService;
import com.xunmeng.pinduoduo.sku.entity.SkuResponse;
import com.xunmeng.pinduoduo.sku.k.a;
import com.xunmeng.pinduoduo.sku.model.SkuDataProvider;
import com.xunmeng.pinduoduo.sku.n.q;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper;
import com.xunmeng.pinduoduo.sku_service.util.ISkuManager;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SkuHelper extends SkuHelperExt implements q.a {
    public Activity activity;
    private Map<String, String> eventData;
    public Map<String, String> extra;
    boolean isKeepCurrentPage;
    private Postcard postcard;
    private IRegionService regionService;
    private final SkuManager skuManager = new SkuManager();
    private ISkuManager.c skuForwardBundle = new ISkuManager.c();

    private boolean handleBuyPop(final com.xunmeng.pinduoduo.goods.model.aa aaVar, final GoodsDetailTransition goodsDetailTransition, ISkuManagerExt iSkuManagerExt, ISkuDataProvider iSkuDataProvider, Map<String, String> map) {
        Activity activity;
        final com.xunmeng.pinduoduo.interfaces.c groupOrderIdProvider;
        String groupOrderId;
        List<SkuEntity> sku;
        List<SkuEntity> sku2;
        if (aaVar == null || aaVar.d() == null || (activity = this.activity) == null || activity.isFinishing()) {
            return false;
        }
        final GoodsResponse d = aaVar.d();
        SkuEntity skuEntity = null;
        final ISkuManager.d dVar = null;
        skuEntity = null;
        skuEntity = null;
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
            if (iSkuManagerExt != null && (sku2 = d.getSku()) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(sku2) == 1) {
                iSkuManagerExt.setSingleSkuEntity((SkuEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(sku2, 0));
            }
            com.xunmeng.pinduoduo.sku.n.k.i(this.activity, new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.sku.SkuHelper.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    boolean z;
                    ISkuManager.d dVar2 = dVar;
                    if (dVar2 != null) {
                        z = dVar2.b(null);
                    } else {
                        z = false;
                    }
                    if (!z) {
                        com.xunmeng.pinduoduo.router.e.l(view.getContext(), d.getGoods_id());
                        ISkuManager.d dVar3 = dVar;
                        if (dVar3 != null) {
                            dVar3.p();
                        }
                    }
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
            if (iSkuManagerExt != null && (sku = d.getSku()) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(sku) == 1) {
                skuEntity = (SkuEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(sku, 0);
                iSkuManagerExt.setSingleSkuEntity(skuEntity);
            }
            SkuEntity skuEntity2 = skuEntity;
            if (com.xunmeng.pinduoduo.sku.n.c.c(aaVar, skuEntity2, goodsDetailTransition)) {
                final com.xunmeng.pinduoduo.goods.widget.ac a2 = com.xunmeng.pinduoduo.goods.widget.ac.a(this.activity, false);
                a2.show();
                com.xunmeng.pinduoduo.sku.n.c.g(aaVar, skuEntity2, new com.xunmeng.pinduoduo.goods.sku.b() { // from class: com.xunmeng.pinduoduo.sku.SkuHelper.2
                    @Override // com.xunmeng.pinduoduo.goods.sku.b
                    public void g(boolean z) {
                        Logger.logI("SkuHelper", "[takeCouponCallback]:" + z, "0");
                        if (!com.xunmeng.pinduoduo.util.x.a(SkuHelper.this.activity)) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Up", "0");
                            return;
                        }
                        a2.dismiss();
                        SkuHelper skuHelper = SkuHelper.this;
                        skuHelper.directlyForward(skuHelper.activity, aaVar, goodsDetailTransition, groupOrderIdProvider, SkuHelper.this.extra, null);
                    }
                });
            } else {
                directlyForward(this.activity, aaVar, goodsDetailTransition, groupOrderIdProvider, this.extra, null);
            }
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.goods.util.SkuHelperExt
    public boolean go2Buy(ISkuDataProvider iSkuDataProvider, GoodsDetailTransition goodsDetailTransition, ISkuManagerExt iSkuManagerExt) {
        GoodsResponse goodsResponse;
        int i;
        String str;
        int i2;
        ISkuManager.d dVar;
        if (iSkuDataProvider == null) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u00074Uq", "0");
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

    @Override // com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper
    public void openGroup(Object obj, String str) {
        openGroup(obj, str, (Map<String, String>) null);
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper
    public void openGroup(Object obj, String str, boolean z) {
        openGroup(obj, str, (Map<String, String>) null);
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

    private com.xunmeng.pinduoduo.goods.service.b initRequestBodyProvider(String str) {
        PostcardExt postcardExt;
        String str2;
        Postcard postcard = this.postcard;
        if (postcard == null) {
            this.postcard = new PostcardExt(str);
        } else {
            postcard.setGoods_id(str);
        }
        Postcard postcard2 = this.postcard;
        if (postcard2 instanceof PostcardExt) {
            postcardExt = (PostcardExt) postcard2;
        } else {
            postcardExt = null;
        }
        if (postcardExt == null) {
            postcardExt = PostcardExt.parseFromPostcard(postcard2, true);
        }
        Postcard postcard3 = this.postcard;
        if (postcard3 != null) {
            Map<String, String> passMap = postcard3.getPassMap();
            if (passMap == null) {
                passMap = new HashMap<>();
            }
            if (this.isKeepCurrentPage) {
                str2 = "1";
            } else {
                str2 = "0";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(passMap, "keepCurrentPage", str2);
            this.postcard.setPassMap(passMap);
        }
        com.xunmeng.pinduoduo.goods.service.b bVar = new com.xunmeng.pinduoduo.goods.service.b(postcardExt);
        if (com.aimi.android.common.auth.b.K()) {
            if (this.regionService == null) {
                this.regionService = (IRegionService) Router.build("region_service").getGlobalService(IRegionService.class);
            }
            IRegionService iRegionService = this.regionService;
            if (iRegionService != null) {
                iRegionService.readAddressCacheModel(bVar);
            }
        }
        return bVar;
    }

    private ISkuManager.e initSkuPopupBundle(SkuResponse skuResponse) {
        ISkuManager.e eVar = new ISkuManager.e();
        eVar.f21756a = skuResponse.getChatToast();
        return eVar;
    }

    @Override // com.xunmeng.pinduoduo.sku.n.q.a
    public boolean a(String str, String str2) {
        boolean z;
        ISkuManager.d skuManagerListener = this.skuManager.getSkuManagerListener();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074UT\u0005\u0007%s\u0005\u0007%s\u0005\u0007%b", "0", str, str2, false);
        if (skuManagerListener != null) {
            this.skuForwardBundle.c = str;
            this.skuForwardBundle.d = str2;
            z = skuManagerListener.b(this.skuForwardBundle);
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        if (skuManagerListener != null) {
            skuManagerListener.p();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper
    public ISkuHelper extra(Postcard postcard, Map<String, String> map) {
        this.postcard = postcard;
        this.extra = map;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper
    public boolean go2Buy(Object obj) {
        if (obj instanceof ISkuDataProvider) {
            return go2Buy((ISkuDataProvider) obj, new GoodsDetailTransition(), this.skuManager);
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper
    public ISkuHelper init(Activity activity) {
        this.activity = (Activity) new WeakReference(activity).get();
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$openGroup$0$SkuHelper(com.xunmeng.pinduoduo.sku.k.a aVar, ISkuManager.d dVar, Map map) {
        boolean z;
        Activity activity = this.activity;
        if (activity != null && !activity.isFinishing()) {
            SkuResponse skuResponse = aVar.f20931a;
            int i = 0;
            if (skuResponse != null) {
                z = true;
            } else {
                z = false;
            }
            if (skuResponse != null) {
                String redirectUrl = skuResponse.getRedirectUrl();
                if (!TextUtils.isEmpty(redirectUrl)) {
                    forwardReDirectUrl(redirectUrl, dVar);
                } else {
                    SkuDataProvider skuDataProvider = new SkuDataProvider(skuResponse, this.postcard, map);
                    if (skuDataProvider.showSku) {
                        go2Buy(skuDataProvider, new GoodsDetailTransition(), this.skuManager);
                    } else {
                        ActivityToastUtil.showActivityToast(this.activity, skuResponse.getChatToast());
                    }
                }
            } else {
                if (aVar.c != null) {
                    i = aVar.c.getError_code();
                }
                if (i == 49001) {
                    ActivityToastUtil.showActivityToast(this.activity, ImString.get(R.string.app_sku_goods_not_existing));
                }
                if (aVar.d instanceof TimeoutException) {
                    ActivityToastUtil.showActivityToast(this.activity, ImString.get(R.string.app_sku_request_sku_time_out));
                }
            }
            if (dVar != null) {
                dVar.f(z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$pullSkuData$1$SkuHelper(com.xunmeng.pinduoduo.sku.k.a aVar, ISkuManager.d dVar, ISkuManager.a aVar2) {
        boolean z;
        SkuDataProvider skuDataProvider;
        Activity activity = this.activity;
        if (activity != null && !activity.isFinishing()) {
            SkuResponse skuResponse = aVar.f20931a;
            int i = 0;
            if (skuResponse != null) {
                z = true;
            } else {
                z = false;
            }
            ISkuManager.e eVar = null;
            if (skuResponse != null) {
                eVar = initSkuPopupBundle(skuResponse);
                skuDataProvider = new SkuDataProvider(skuResponse, this.postcard, this.extra);
                z = skuDataProvider.showSku;
                if (!z) {
                    i = 8;
                }
            } else {
                if (aVar.c != null) {
                    i = aVar.c.getError_code();
                }
                if (i == 49001) {
                    ActivityToastUtil.showActivityToast(this.activity, ImString.get(R.string.app_sku_goods_not_existing));
                    i = 6;
                    skuDataProvider = null;
                } else {
                    skuDataProvider = null;
                    i = 5;
                }
            }
            if (dVar != null) {
                dVar.f(z);
            }
            if (aVar2 != null) {
                if (z) {
                    aVar2.c(skuDataProvider, eVar);
                } else {
                    aVar2.d(i, eVar);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper
    public void listen(ISkuManager.d dVar) {
        this.skuManager.listen(dVar);
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper
    public void openGroup(Object obj, String str, Map<String, String> map) {
        openGroup(obj, str, 0L, map);
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper
    public void setLimitSkuLists(List<String> list, String str) {
        this.skuManager.setLimitSkuLists(list, str);
    }

    private void forwardReDirectUrl(String str, ISkuManager.d dVar) {
        ForwardProps url2ForwardProps = RouterService.getInstance().url2ForwardProps(str);
        if (url2ForwardProps != null) {
            boolean z = false;
            if (dVar != null) {
                z = dVar.b(null);
            }
            if (!z) {
                com.xunmeng.pinduoduo.router.e.a(this.activity, url2ForwardProps, this.eventData);
                if (dVar != null) {
                    dVar.p();
                }
            }
        }
    }

    public void directlyForward(Activity activity, com.xunmeng.pinduoduo.goods.model.aa aaVar, GoodsDetailTransition goodsDetailTransition, com.xunmeng.pinduoduo.interfaces.c cVar, Map<String, String> map, Map<String, String> map2) {
        GroupEntity j = aaVar.j(goodsDetailTransition.isSingle());
        if (j != null) {
            this.skuForwardBundle.b = j.getGroup_id();
        }
        com.xunmeng.pinduoduo.sku.n.q.e(activity, aaVar, goodsDetailTransition, cVar, map, map2, this);
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper
    public List<SkuEntity> getLocalSkuData(int i) {
        com.xunmeng.pinduoduo.goods.model.aa goodsModel;
        GoodsResponse d;
        ISkuDataProvider b = com.xunmeng.pinduoduo.goods.sku.a.a().b(i);
        if (b == null || (goodsModel = b.getGoodsModel()) == null || (d = goodsModel.d()) == null) {
            return null;
        }
        return d.getSku();
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper
    public boolean go2Buy(int i, GoodsDetailTransition goodsDetailTransition) {
        ISkuDataProvider b = com.xunmeng.pinduoduo.goods.sku.a.a().b(i);
        this.skuManager.setCanPopupSingleSpec(true);
        return go2Buy(b, goodsDetailTransition, this.skuManager);
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper
    public boolean isSkuDataKeySupported(int i) {
        ISkuDataProvider b = com.xunmeng.pinduoduo.goods.sku.a.a().b(i);
        if (b != null && b.buySupport()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper
    public void openGroup(Object obj, String str, long j, final Map<String, String> map) {
        com.xunmeng.pinduoduo.goods.service.b initRequestBodyProvider = initRequestBodyProvider(str);
        final ISkuManager.d skuManagerListener = this.skuManager.getSkuManagerListener();
        if (skuManagerListener != null) {
            skuManagerListener.g();
        }
        final com.xunmeng.pinduoduo.sku.k.a aVar = new com.xunmeng.pinduoduo.sku.k.a();
        if (map == null) {
            map = new HashMap<>();
        }
        addPageSn(map);
        aVar.e(obj, initRequestBodyProvider.e(map), j, new a.InterfaceC0858a(this, aVar, skuManagerListener, map) { // from class: com.xunmeng.pinduoduo.sku.e
            private final SkuHelper b;
            private final com.xunmeng.pinduoduo.sku.k.a c;
            private final ISkuManager.d d;
            private final Map e;

            @Override // com.xunmeng.pinduoduo.sku.k.a.InterfaceC0858a
            public void a() {
                this.b.lambda$openGroup$0$SkuHelper(this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = aVar;
                this.d = skuManagerListener;
                this.e = map;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper
    public void pullSkuData(Object obj, String str, String str2, final ISkuManager.a aVar) {
        com.xunmeng.pinduoduo.goods.service.b initRequestBodyProvider = initRequestBodyProvider(str);
        final ISkuManager.d skuManagerListener = this.skuManager.getSkuManagerListener();
        if (skuManagerListener != null) {
            skuManagerListener.g();
        }
        HashMap hashMap = new HashMap(2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "_oak_stage", str2);
        final com.xunmeng.pinduoduo.sku.k.a aVar2 = new com.xunmeng.pinduoduo.sku.k.a();
        addPageSn(hashMap);
        aVar2.e(obj, initRequestBodyProvider.e(hashMap), 0L, new a.InterfaceC0858a(this, aVar2, skuManagerListener, aVar) { // from class: com.xunmeng.pinduoduo.sku.f
            private final SkuHelper b;
            private final com.xunmeng.pinduoduo.sku.k.a c;
            private final ISkuManager.d d;
            private final ISkuManager.a e;

            @Override // com.xunmeng.pinduoduo.sku.k.a.InterfaceC0858a
            public void a() {
                this.b.lambda$pullSkuData$1$SkuHelper(this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = aVar2;
                this.d = skuManagerListener;
                this.e = aVar;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper
    public void setEventData(Map<String, String> map) {
        this.eventData = map;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper
    public void setKeepCurrentPage(boolean z) {
        this.isKeepCurrentPage = z;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.helper.ISkuHelper
    public ISkuManager getSkuManager() {
        return this.skuManager;
    }
}
