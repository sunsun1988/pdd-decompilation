package com.xunmeng.pinduoduo.sku;

import android.app.Activity;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Window;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.live_base_interface.ILiveModuleService;
import com.xunmeng.pdd_av_foundation.live_base_interface.model.FloatMoveUserInfo;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.entity.GoodsDetailTransition;
import com.xunmeng.pinduoduo.entity.GroupEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsDetailTransitionExt;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.sku_service.util.ISkuManager;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class SkuManager implements android.arch.lifecycle.f, MessageReceiver, ISkuManagerExt {
    public static com.android.efix.a efixTag;
    private Activity activity;
    private String buttonCopy;
    private String buttonCopyLeft;
    private boolean canPopupSingle;
    private boolean canPopupSingleSpec;
    private Map<String, String> extendMap;
    private FloatMoveUserInfo floatMoveUserInfo;
    private com.xunmeng.pinduoduo.goods.model.aa goodsModel;
    private boolean hideGoodsAmount;
    private ISkuManager.d innerListener;
    private List<String> limitSkuLists;
    private String limitToast;
    private ISkuManager.d listener;
    private ILiveModuleService liveService;
    private boolean loadingAndBanClickEvent;
    private Map<String, String> openBtnEvent;
    private Runnable runnable;
    private Map<String, String> selectedSkuMap;
    private SkuEntity singleSku;
    private final com.xunmeng.pinduoduo.sku.b.a skuCommonCMT;
    private String skuIdentifier;
    private a skuSelectWindow;
    private LoadingViewHolder viewHolder;
    private LoadingViewHolder wholeTimeViewHolder;
    private boolean canShowPhotoBrowse = true;
    private boolean canShowRemarks = true;
    private boolean needDismissed = false;
    private boolean showGoodsNameStyle = false;
    private int mBarHeight = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSkuCancelStatus() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 12144).f1422a) {
            return;
        }
        this.needDismissed = false;
        com.xunmeng.pinduoduo.sku.cache.a.c().f(com.pushsdk.a.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishActivity(Activity activity) {
        if (!com.android.efix.d.c(new Object[]{activity}, this, efixTag, false, 12125).f1422a && activity != null) {
            activity.finish();
        }
    }

    private int getPreviewStyleType(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, this, efixTag, false, 12134);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        SkuSection g = com.xunmeng.pinduoduo.sku.n.t.g(aaVar);
        if (g == null) {
            return 0;
        }
        return g.getPreviewStyleType();
    }

    private Bundle initBundle() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 12124);
        if (c.f1422a) {
            return (Bundle) c.b;
        }
        Bundle bundle = new Bundle();
        bundle.putString("route_preload_session_id", SystemClock.elapsedRealtime() + com.pushsdk.a.d);
        bundle.putString("route_preload_id", SystemClock.elapsedRealtime() + com.pushsdk.a.d);
        bundle.putBoolean("route_preload_pre_page", true);
        return bundle;
    }

    private boolean isGraphicStyle(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, this, efixTag, false, 12133);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        SkuSection g = com.xunmeng.pinduoduo.sku.n.t.g(aaVar);
        if (g == null) {
            return false;
        }
        return g.isGraphicStyle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean needCancelSku() {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 12143);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.sku_service.util.a.k()) {
            String str = com.xunmeng.pinduoduo.sku.cache.a.c().b;
            if (!TextUtils.isEmpty(str)) {
                z = TextUtils.equals(str, getSkuIdentifier());
            } else {
                z = false;
            }
            return z || this.needDismissed;
        }
        return false;
    }

    private boolean smallScreen2SkuNormal() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 12149);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.sku_service.util.a.q()) {
            float screenHeight = ScreenUtil.getScreenHeight();
            if (screenHeight == 0.0f) {
                com.xunmeng.pinduoduo.sku.n.r.b("SkuManager", "没拿到高度的场景 还是直接拉极速付");
                return false;
            } else if (screenHeight > ScreenUtil.dip2px(220.0f)) {
                return false;
            } else {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "screen_height", screenHeight + com.pushsdk.a.d);
                ITracker.error().e(30025).d(com.xunmeng.pinduoduo.sku.n.u.u).c(NewBaseApplication.getContext()).f("small screen to normal").g(hashMap).b(true).l();
                com.xunmeng.pinduoduo.sku.n.r.b("SkuManager", "当前屏幕是小屏手机 直接拉起普通sku面板 screenHeight:" + screenHeight);
                return true;
            }
        }
        return false;
    }

    private void try2Show(Activity activity, com.xunmeng.pinduoduo.goods.model.z zVar, com.xunmeng.pinduoduo.goods.model.aa aaVar, com.xunmeng.pinduoduo.interfaces.c cVar, GoodsDetailTransition goodsDetailTransition, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{activity, zVar, aaVar, cVar, goodsDetailTransition, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, efixTag, false, 12107).f1422a || !com.xunmeng.pinduoduo.util.x.a(activity)) {
            return;
        }
        if (needCancelSku()) {
            com.xunmeng.pinduoduo.sku.n.r.a("SkuManager", "拉起面板前调用了dismissSku方法，拦截调用");
            clearSkuCancelStatus();
            return;
        }
        a aVar = this.skuSelectWindow;
        if (aVar != null && aVar.s()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074UU", "0");
            return;
        }
        if (this.mBarHeight == 0) {
            this.mBarHeight = ScreenUtil.getStatusBarHeight(activity);
        }
        this.skuCommonCMT.d();
        if (this.liveService == null) {
            this.liveService = (ILiveModuleService) Router.build("ILiveModuleService").getModuleService(ILiveModuleService.class);
        }
        if (activity instanceof FragmentActivity) {
            ((FragmentActivity) activity).getLifecycle().a(this);
        }
        if (this.innerListener == null) {
            final WeakReference weakReference = new WeakReference(activity);
            this.innerListener = new ISkuManager.b() { // from class: com.xunmeng.pinduoduo.sku.SkuManager.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f20843a;

                @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.b, com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
                public void c() {
                    if (com.android.efix.d.c(new Object[0], this, f20843a, false, 22849).f1422a) {
                        return;
                    }
                    MessageCenter.getInstance().unregister(SkuManager.this, "msg_out_sku_dismiss");
                    Activity activity2 = (Activity) weakReference.get();
                    if (!com.xunmeng.pinduoduo.util.x.a(activity2)) {
                        return;
                    }
                    SkuManager.this.liveService.resetFloatWindowPosition("goods_sku");
                    if (activity2 instanceof FragmentActivity) {
                        ((FragmentActivity) activity2).getLifecycle().b(SkuManager.this);
                    }
                }

                @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.b, com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
                public void e() {
                    if (com.android.efix.d.c(new Object[0], this, f20843a, false, 22846).f1422a) {
                        return;
                    }
                    MessageCenter.getInstance().register(SkuManager.this, "msg_out_sku_dismiss");
                    super.e();
                }
            };
        }
        if (z2) {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuManager", "拉起mpu挽留弹窗");
            try2ShowSkuCheck(activity, zVar, aaVar, cVar, goodsDetailTransition, z2);
            return;
        }
        if (com.aimi.android.common.auth.b.S()) {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuManager", "长辈版，拉起普通sku面板");
        } else if (!smallScreen2SkuNormal() && z && com.xunmeng.pinduoduo.sku.n.k.c(aaVar)) {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuManager", "拉起极速付sku面板");
            try2ShowSkuCheck(activity, zVar, aaVar, cVar, goodsDetailTransition);
            return;
        } else {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuManager", "拉起普通sku面板");
        }
        try2ShowSkuNormal(activity, zVar, aaVar, cVar, goodsDetailTransition, this.canPopupSingle);
    }

    private void try2ShowSkuCheck(Activity activity, com.xunmeng.pinduoduo.goods.model.z zVar, com.xunmeng.pinduoduo.goods.model.aa aaVar, com.xunmeng.pinduoduo.interfaces.c cVar, GoodsDetailTransition goodsDetailTransition) {
        if (com.android.efix.d.c(new Object[]{activity, zVar, aaVar, cVar, goodsDetailTransition}, this, efixTag, false, 12116).f1422a) {
            return;
        }
        try2ShowSkuCheck(activity, zVar, aaVar, cVar, goodsDetailTransition, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void try2ShowSkuNormal(Activity activity, com.xunmeng.pinduoduo.goods.model.z zVar, com.xunmeng.pinduoduo.goods.model.aa aaVar, com.xunmeng.pinduoduo.interfaces.c cVar, GoodsDetailTransition goodsDetailTransition, boolean z) {
        LinkedList<Pair<String, String>> linkedList;
        if (com.android.efix.d.c(new Object[]{activity, zVar, aaVar, cVar, goodsDetailTransition, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 12110).f1422a) {
            return;
        }
        a aVar = this.skuSelectWindow;
        if (aVar == null || (aVar instanceof j)) {
            if (isGraphicStyle(aaVar) && !this.showGoodsNameStyle) {
                x xVar = new x(activity, R.style.pdd_res_0x7f110260);
                com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.sku.f_5");
                this.skuSelectWindow = xVar;
            } else {
                if (this.showGoodsNameStyle) {
                    n nVar = new n(activity, R.style.pdd_res_0x7f110262);
                    com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.sku.c_5");
                    this.skuSelectWindow = nVar;
                } else {
                    bg bgVar = new bg(activity, R.style.pdd_res_0x7f110262);
                    com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.sku.k_5");
                    this.skuSelectWindow = bgVar;
                }
                if (com.xunmeng.pinduoduo.sku.n.k.d(aaVar)) {
                    this.canPopupSingle = true;
                    this.skuSelectWindow.k(true);
                    ((bg) this.skuSelectWindow).bp(aaVar);
                    z = true;
                }
                if (com.xunmeng.pinduoduo.sku.n.k.e(aaVar)) {
                    ((bg) this.skuSelectWindow).bq(aaVar);
                }
            }
        }
        if (com.xunmeng.pinduoduo.sku_service.util.a.a()) {
            this.floatMoveUserInfo = new FloatMoveUserInfo("goods_sku", 0, 0);
        } else {
            this.floatMoveUserInfo = new FloatMoveUserInfo("goods_sku", 0, Integer.valueOf(this.skuSelectWindow.r() + this.mBarHeight));
        }
        ILiveModuleService iLiveModuleService = this.liveService;
        if (iLiveModuleService != null) {
            iLiveModuleService.setFloatWindowPosition(this.floatMoveUserInfo);
        }
        this.goodsModel = aaVar;
        this.skuSelectWindow.a(zVar, aaVar, cVar);
        this.skuSelectWindow.b(this.canShowPhotoBrowse);
        this.skuSelectWindow.c(this.openBtnEvent);
        this.skuSelectWindow.k(z);
        this.skuSelectWindow.o(this.limitSkuLists, this.limitToast);
        this.skuSelectWindow.l(this.hideGoodsAmount);
        this.skuSelectWindow.m(this.buttonCopy);
        this.skuSelectWindow.n(this.buttonCopyLeft);
        a aVar2 = this.skuSelectWindow;
        com.xunmeng.pinduoduo.goods.model.aa aaVar2 = this.goodsModel;
        if (aaVar2 != null) {
            linkedList = aaVar2.m();
        } else {
            linkedList = null;
        }
        aVar2.q(linkedList);
        ISkuManager.d dVar = this.listener;
        if (dVar != null) {
            this.skuSelectWindow.f(dVar, this);
        }
        this.skuSelectWindow.f(this.innerListener, this);
        this.skuSelectWindow.p(getFinalSkuItemMap(this.selectedSkuMap, this.goodsModel.n()));
        try {
            this.skuSelectWindow.d(goodsDetailTransition);
        } catch (Exception e) {
            Logger.e("SkuManager", e);
            com.xunmeng.pinduoduo.sku.a.d.c(com.xunmeng.pinduoduo.sku.a.d.b, "SkuManager", e.toString());
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt
    public void autoTakeCoupon(com.xunmeng.pinduoduo.goods.model.aa aaVar, SkuEntity skuEntity, com.xunmeng.pinduoduo.goods.sku.b bVar) {
        if (com.android.efix.d.c(new Object[]{aaVar, skuEntity, bVar}, this, efixTag, false, 12137).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.c.g(aaVar, skuEntity, bVar);
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public void dismissSku() {
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 12142).f1422a && com.xunmeng.pinduoduo.sku_service.util.a.k()) {
            a aVar = this.skuSelectWindow;
            if (aVar == null || !aVar.s()) {
                this.needDismissed = true;
            }
            a aVar2 = this.skuSelectWindow;
            if (aVar2 != null) {
                aVar2.e();
            }
            com.xunmeng.pinduoduo.sku.n.r.a("SkuManager", "dismissSku and needDismissed" + this.needDismissed);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt
    public Bitmap getContentBitmap() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 12139);
        if (c.f1422a) {
            return (Bitmap) c.b;
        }
        a aVar = this.skuSelectWindow;
        if (aVar != null) {
            return aVar.u();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public String getGroupId(boolean z) {
        GroupEntity j;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 12131);
        if (c.f1422a) {
            return (String) c.b;
        }
        com.xunmeng.pinduoduo.goods.model.aa aaVar = this.goodsModel;
        if (aaVar != null && (j = aaVar.j(z)) != null) {
            return j.getGroup_id();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public CharSequence getRawPriceText() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 12147);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        a aVar = this.skuSelectWindow;
        if (aVar != null) {
            return aVar.v();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public String getRemarks() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 12129);
        if (c.f1422a) {
            return (String) c.b;
        }
        a aVar = this.skuSelectWindow;
        if (aVar != null) {
            return aVar.h();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public long getSelectedNumber() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 12130);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        a aVar = this.skuSelectWindow;
        if (aVar != null) {
            return aVar.i();
        }
        return 1L;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public SkuEntity getSelectedSku() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 12128);
        if (c.f1422a) {
            return (SkuEntity) c.b;
        }
        a aVar = this.skuSelectWindow;
        if (aVar != null) {
            return aVar.g();
        }
        SkuEntity skuEntity = this.singleSku;
        if (skuEntity != null) {
            return skuEntity;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public Map<String, SkuItem> getSelectedSkuList() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 12140);
        if (c.f1422a) {
            return (Map) c.b;
        }
        a aVar = this.skuSelectWindow;
        if (aVar == null) {
            return null;
        }
        return aVar.t();
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public Map<String, List<SkuItem>> getSkuItemMap() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 12141);
        if (c.f1422a) {
            return (Map) c.b;
        }
        a aVar = this.skuSelectWindow;
        if (aVar == null) {
            return null;
        }
        return aVar.w();
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public long getSkuSelectLimit(SkuEntity skuEntity, boolean z) {
        GroupEntity j;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 12132);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        com.xunmeng.pinduoduo.goods.model.aa aaVar = this.goodsModel;
        if (aaVar == null || (j = aaVar.j(z)) == null) {
            return -1L;
        }
        if (skuEntity == null) {
            return j.getOrder_limit();
        }
        return Math.min(j.getOrder_limit(), skuEntity.getSelectLimit());
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public void hideLoading() {
        LoadingViewHolder loadingViewHolder;
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 12127).f1422a && this.loadingAndBanClickEvent && (loadingViewHolder = this.wholeTimeViewHolder) != null) {
            loadingViewHolder.hideLoading();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt
    public boolean isSkuToPop(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, this, efixTag, false, 12138);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.sku.n.k.b(aaVar, this);
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt
    public void onConfigurationChanged() {
        a aVar;
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 12135).f1422a && (aVar = this.skuSelectWindow) != null) {
            aVar.j();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 12146).f1422a) {
            return;
        }
        ILiveModuleService iLiveModuleService = this.liveService;
        if (iLiveModuleService != null) {
            iLiveModuleService.resetFloatWindowPosition("goods_sku");
        }
        a aVar = this.skuSelectWindow;
        if (aVar != null) {
            aVar.y();
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        char c = 0;
        if (com.android.efix.d.c(new Object[]{message0}, this, efixTag, false, 12148).f1422a) {
            return;
        }
        String str = message0.name;
        if (((com.xunmeng.pinduoduo.aop_defensor.l.i(str) == -666759879 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_out_sku_dismiss")) ? (char) 65535 : (char) 65535) == 0) {
            String optString = message0.payload.optString("cancelLoadSkuIdentifier", com.pushsdk.a.d);
            if (!TextUtils.isEmpty(optString) && TextUtils.equals(optString, getSkuIdentifier())) {
                com.xunmeng.pinduoduo.sku.n.r.a("SkuManager", "收到cancelLoadSkuIdentifier消息，关闭拉起后的sku cancel id:" + optString);
                dismissSku();
                clearSkuCancelStatus();
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        FloatMoveUserInfo floatMoveUserInfo;
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 12145).f1422a) {
            return;
        }
        ILiveModuleService iLiveModuleService = this.liveService;
        if (iLiveModuleService != null && (floatMoveUserInfo = this.floatMoveUserInfo) != null) {
            iLiveModuleService.setFloatWindowPosition(floatMoveUserInfo);
        }
        a aVar = this.skuSelectWindow;
        if (aVar != null) {
            aVar.x();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt
    public boolean shouldAutoTakeCoupon(com.xunmeng.pinduoduo.goods.model.aa aaVar, SkuEntity skuEntity, GoodsDetailTransition goodsDetailTransition) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar, skuEntity, goodsDetailTransition}, this, efixTag, false, 12136);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.sku.n.c.c(aaVar, skuEntity, goodsDetailTransition);
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public void showLoading() {
        Window window;
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 12126).f1422a && this.loadingAndBanClickEvent) {
            if (this.wholeTimeViewHolder == null) {
                this.wholeTimeViewHolder = new LoadingViewHolder();
            }
            Activity activity = this.activity;
            if (activity != null) {
                window = activity.getWindow();
            } else {
                window = null;
            }
            if (window != null) {
                this.wholeTimeViewHolder.showLoading(window.getDecorView(), com.pushsdk.a.d, LoadingType.BLACK, true);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt
    public void try2Show(Activity activity, com.xunmeng.pinduoduo.goods.model.z zVar, com.xunmeng.pinduoduo.goods.model.aa aaVar, com.xunmeng.pinduoduo.interfaces.c cVar, GoodsDetailTransition goodsDetailTransition) {
        if (com.android.efix.d.c(new Object[]{activity, zVar, aaVar, cVar, goodsDetailTransition}, this, efixTag, false, 12103).f1422a) {
            return;
        }
        try2Show(activity, zVar, aaVar, cVar, goodsDetailTransition, true);
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt
    public void try2Show(Activity activity, com.xunmeng.pinduoduo.goods.model.z zVar, com.xunmeng.pinduoduo.goods.model.aa aaVar, com.xunmeng.pinduoduo.interfaces.c cVar, GoodsDetailTransition goodsDetailTransition, boolean z) {
        if (com.android.efix.d.c(new Object[]{activity, zVar, aaVar, cVar, goodsDetailTransition, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 12105).f1422a) {
            return;
        }
        try2Show(activity, zVar, aaVar, cVar, goodsDetailTransition, z, false);
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt
    public void try2ShowDetain(Activity activity, com.xunmeng.pinduoduo.goods.model.z zVar, com.xunmeng.pinduoduo.goods.model.aa aaVar, com.xunmeng.pinduoduo.interfaces.c cVar, GoodsDetailTransition goodsDetailTransition) {
        if (com.android.efix.d.c(new Object[]{activity, zVar, aaVar, cVar, goodsDetailTransition}, this, efixTag, false, 12101).f1422a) {
            return;
        }
        try2Show(activity, zVar, aaVar, cVar, goodsDetailTransition, true, true);
    }

    private Map<String, String> getFinalSkuItemMap(Map<String, String> map, Map<String, String> map2) {
        if (map != null) {
            return map;
        }
        return map2;
    }

    private void try2ShowSkuCheck(final Activity activity, final com.xunmeng.pinduoduo.goods.model.z zVar, final com.xunmeng.pinduoduo.goods.model.aa aaVar, final com.xunmeng.pinduoduo.interfaces.c cVar, final GoodsDetailTransition goodsDetailTransition, final boolean z) {
        String str;
        Bundle bundle;
        String str2;
        String str3;
        if (com.android.efix.d.c(new Object[]{activity, zVar, aaVar, cVar, goodsDetailTransition, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 12118).f1422a) {
            return;
        }
        ISkuCheckoutManager iSkuCheckoutManager = (ISkuCheckoutManager) Router.build("ISkuCheckoutManager").getModuleService(ISkuCheckoutManager.class);
        if (cVar != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074UW\u0005\u0007%s", "0", cVar.getGroupOrderId());
        }
        a aVar = this.skuSelectWindow;
        if (aVar != null && (aVar instanceof j)) {
            str = null;
        } else {
            if (!com.xunmeng.pinduoduo.sku_service.util.a.i() || z) {
                str = null;
                bundle = null;
            } else {
                Bundle initBundle = initBundle();
                str = null;
                iSkuCheckoutManager.preloadSkuCheckoutRender(this.skuCommonCMT, this.extendMap, activity, initBundle, aaVar, cVar, goodsDetailTransition);
                bundle = initBundle;
            }
            this.skuSelectWindow = iSkuCheckoutManager.initSkuCheckoutWindow(this.skuCommonCMT, activity, isGraphicStyle(aaVar) ? 1 : 0, getPreviewStyleType(aaVar), bundle);
        }
        if (this.skuSelectWindow != null) {
            if (com.xunmeng.pinduoduo.sku_service.util.a.a()) {
                this.floatMoveUserInfo = new FloatMoveUserInfo("goods_sku", 0, 0);
            } else {
                this.floatMoveUserInfo = new FloatMoveUserInfo("goods_sku", 0, Integer.valueOf(this.skuSelectWindow.r() + this.mBarHeight));
            }
            ILiveModuleService iLiveModuleService = this.liveService;
            if (iLiveModuleService != null) {
                iLiveModuleService.setFloatWindowPosition(this.floatMoveUserInfo);
            }
            if (this.viewHolder == null) {
                this.viewHolder = new LoadingViewHolder();
            }
            if (this.runnable == null) {
                final WeakReference weakReference = new WeakReference(activity);
                this.runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.sku.SkuManager.2

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f20844a;

                    @Override // java.lang.Runnable
                    public void run() {
                        Window window;
                        if (com.android.efix.d.c(new Object[0], this, f20844a, false, 22847).f1422a) {
                            return;
                        }
                        Activity activity2 = (Activity) weakReference.get();
                        if (com.xunmeng.pinduoduo.util.x.a(activity2) && (window = activity2.getWindow()) != null) {
                            SkuManager.this.viewHolder.showLoading(window.getDecorView(), com.pushsdk.a.d, LoadingType.BLACK, true);
                        }
                    }
                };
            }
            Map<String, String> map = (Map) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aaVar).h(g.f20920a).h(h.f20921a).j(str);
            if (map != null) {
                str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "source_channel");
            } else {
                str2 = str;
            }
            if (TextUtils.isEmpty(str2)) {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).postDelayed("SkuManager#try2ShowSkuCheck", this.runnable, 300L);
                if (z) {
                    Postcard postcard = (Postcard) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aaVar).h(i.f20926a).j(str);
                    if (map == null) {
                        map = new HashMap<>(4);
                        postcard.setPassMap(map);
                    }
                    if (this.extendMap == null) {
                        this.extendMap = new HashMap();
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.extendMap, "sku_back_pop_window", "1");
                    com.xunmeng.pinduoduo.aop_defensor.l.I(map, "source_channel", "83");
                }
            }
            this.skuSelectWindow.a(zVar, aaVar, cVar);
            ISkuManager.d dVar = this.listener;
            if (dVar != null) {
                this.skuSelectWindow.f(dVar, this);
            }
            this.skuSelectWindow.f(this.innerListener, this);
            this.skuSelectWindow.q(aaVar.m());
            try {
                str3 = "SkuManager";
                try {
                    ((j) this.skuSelectWindow).z(goodsDetailTransition, new com.xunmeng.pinduoduo.sku_service.sku.a() { // from class: com.xunmeng.pinduoduo.sku.SkuManager.3

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f20845a;

                        @Override // com.xunmeng.pinduoduo.sku_service.sku.a
                        public void i(Exception exc) {
                            if (com.android.efix.d.c(new Object[]{exc}, this, f20845a, false, 12061).f1422a || !com.xunmeng.pinduoduo.util.x.a(activity)) {
                                return;
                            }
                            ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).removeCallbacks(SkuManager.this.runnable);
                            SkuManager.this.viewHolder.hideLoading();
                            if (SkuManager.this.needCancelSku()) {
                                SkuManager.this.clearSkuCancelStatus();
                                com.xunmeng.pinduoduo.sku.n.r.a("SkuManager", "降级为普通面板前调用了dismissSku方法，拦截降级调用");
                                return;
                            }
                            GoodsDetailTransition goodsDetailTransition2 = goodsDetailTransition;
                            if ((goodsDetailTransition2 instanceof GoodsDetailTransitionExt) && (exc instanceof TimeoutException)) {
                                ((GoodsDetailTransitionExt) goodsDetailTransition2).append("over_time", "1");
                            }
                            if (z) {
                                SkuManager.this.finishActivity(activity);
                            } else {
                                SkuManager.this.try2ShowSkuNormal(activity, zVar, aaVar, cVar, goodsDetailTransition, true);
                            }
                        }

                        @Override // com.xunmeng.pinduoduo.sku_service.sku.a
                        public boolean j() {
                            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20845a, false, 12065);
                            if (c.f1422a) {
                                return ((Boolean) c.b).booleanValue();
                            }
                            if (!com.xunmeng.pinduoduo.util.x.a(activity)) {
                                return true;
                            }
                            ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).removeCallbacks(SkuManager.this.runnable);
                            SkuManager.this.viewHolder.hideLoading();
                            Activity activity2 = activity;
                            if (activity2 instanceof BaseActivity) {
                                com.xunmeng.pinduoduo.sku.n.q.d((BaseActivity) activity2);
                            }
                            if (SkuManager.this.needCancelSku()) {
                                SkuManager.this.clearSkuCancelStatus();
                                com.xunmeng.pinduoduo.sku.n.r.a("SkuManager", "请求成功后前调用了dismissSku方法，拦截拉起面板");
                                return true;
                            }
                            return false;
                        }
                    }, aaVar.n(), this.extendMap, z);
                } catch (Exception e) {
                    e = e;
                    Logger.e(str3, e);
                    com.xunmeng.pinduoduo.sku.a.d.c(com.xunmeng.pinduoduo.sku.a.d.b, str3, e.toString());
                }
            } catch (Exception e2) {
                e = e2;
                str3 = "SkuManager";
            }
        } else {
            com.xunmeng.pinduoduo.sku.n.r.c("SkuManager", "极速付sku面板拉起失败，降级为普通sku面板(skuSelectWindow == null)");
            try2ShowSkuNormal(activity, zVar, aaVar, cVar, goodsDetailTransition, this.canPopupSingle);
        }
    }

    public void setLimitSkuLists(List<String> list, String str) {
        this.limitSkuLists = list;
        this.limitToast = str;
    }

    public SkuManager() {
        com.xunmeng.pinduoduo.sku.b.a aVar = new com.xunmeng.pinduoduo.sku.b.a();
        this.skuCommonCMT = aVar;
        aVar.c("app_sku");
    }

    public com.xunmeng.pinduoduo.goods.model.aa getGoodsModel() {
        return this.goodsModel;
    }

    public String getSkuIdentifier() {
        return this.skuIdentifier;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public ISkuManager.d getSkuManagerListener() {
        return this.listener;
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt
    public boolean isCanPopupSingle() {
        return this.canPopupSingle;
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt
    public boolean isCanPopupSingleSpec() {
        return this.canPopupSingleSpec;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public ISkuManager canPopupSingle(boolean z) {
        this.canPopupSingle = z;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public ISkuManager canShowPhotoBrowse(boolean z) {
        this.canShowPhotoBrowse = z;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public ISkuManager canShowRemarks(boolean z) {
        this.canShowRemarks = z;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public ISkuManager hideGoodsAmount(boolean z) {
        this.hideGoodsAmount = z;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public ISkuManager listen(ISkuManager.d dVar) {
        this.listener = dVar;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public ISkuManager openBtnEvent(Map<String, String> map) {
        this.openBtnEvent = map;
        return this;
    }

    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public ISkuManager setButtonCopy(String str) {
        this.buttonCopy = str;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public ISkuManager setButtonCopyLeft(String str) {
        this.buttonCopyLeft = str;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt
    public void setCanPopupSingleSpec(boolean z) {
        this.canPopupSingleSpec = z;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public void setCheckoutExtendMap(Map<String, String> map) {
        this.extendMap = map;
    }

    public void setGoodsModel(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        this.goodsModel = aaVar;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public void setLoadingAndBanClickEvent(boolean z) {
        this.loadingAndBanClickEvent = z;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public void setSelectedSkuMap(Map<String, String> map) {
        this.selectedSkuMap = map;
    }

    @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager
    public void setShowGoodsNameStyle(boolean z) {
        this.showGoodsNameStyle = z;
    }

    @Override // com.xunmeng.pinduoduo.goods.sku.ISkuManagerExt
    public void setSingleSkuEntity(SkuEntity skuEntity) {
        this.singleSku = skuEntity;
    }

    public void setSkuIdentifier(String str) {
        this.skuIdentifier = str;
    }
}
