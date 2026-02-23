package com.xunmeng.pinduoduo.sku_checkout.g;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.checkout_core.a.a.a;
import com.xunmeng.pinduoduo.checkout_core.a.b.b;
import com.xunmeng.pinduoduo.checkout_core.data.ConcentratedTransportationVo;
import com.xunmeng.pinduoduo.checkout_core.data.GoodVO;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayChannel;
import com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.LiteContractHelper;
import com.xunmeng.pinduoduo.checkout_core.startforresult.OnResultFragment;
import com.xunmeng.pinduoduo.checkout_core.startforresult.a;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.entity.AddressEntity;
import com.xunmeng.pinduoduo.entity.GoodsDetailTransition;
import com.xunmeng.pinduoduo.entity.GroupEntity;
import com.xunmeng.pinduoduo.entity.SkuSrvItem;
import com.xunmeng.pinduoduo.entity.SpecsEntity;
import com.xunmeng.pinduoduo.entity.order.OrderResponse;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.GoodsDetailTransitionExt;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.PostcardExt;
import com.xunmeng.pinduoduo.goods.entity.SkuCarShop;
import com.xunmeng.pinduoduo.interfaces.IContactsService;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sku.n.q;
import com.xunmeng.pinduoduo.sku.oldForNew.a;
import com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN;
import com.xunmeng.pinduoduo.sku_checkout.checkout.b.co;
import com.xunmeng.pinduoduo.sku_checkout.checkout.b.cy;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.repay.RepayWindow;
import com.xunmeng.pinduoduo.sku_checkout.d.br;
import com.xunmeng.pinduoduo.sku_checkout.d.u;
import com.xunmeng.pinduoduo.sku_checkout.e.a;
import com.xunmeng.pinduoduo.sku_checkout.entity.FavMallResponse;
import com.xunmeng.pinduoduo.sku_checkout.view.SkuCheckoutWebDialogFragment;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.entity.SkuIcon;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.sku_service.util.ISkuManager;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements TextWatcher, MessageReceiver, a.InterfaceC0568a, IContactsService.a, q.a, GoodsNumberLayoutN.a, com.xunmeng.pinduoduo.sku_checkout.view.a.c, PddHandler.e {
    public static com.android.efix.a c;
    private Map<String, String> cE;
    private Map<String, String> cF;
    private String cG;
    private SkuEntity cI;
    private SkuCarShop.SendType cJ;
    private com.xunmeng.pinduoduo.sku_checkout.d.c cL;
    private com.xunmeng.pinduoduo.checkout_core.a.b.b cN;
    public Context d;
    public com.xunmeng.pinduoduo.goods.model.aa e;
    public com.xunmeng.pinduoduo.interfaces.c f;
    public String g;
    public a.InterfaceC0876a i;
    public com.xunmeng.pinduoduo.sku.b.a j;
    public boolean l;
    public final com.xunmeng.pinduoduo.sku_checkout.d.u m;
    private PddHandler cH = ThreadPool.getInstance().newMainHandler(ThreadBiz.Checkout, this);
    public boolean k = true;
    private ISkuManager.c cK = new ISkuManager.c();
    private MessageReceiver cM = null;
    public boolean o = false;
    public int p = 0;
    public com.xunmeng.pinduoduo.sku_checkout.d.d h = new com.xunmeng.pinduoduo.sku_checkout.d.d(this);
    public boolean n = true;

    private com.xunmeng.pinduoduo.sku.oldForNew.a cO() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13550);
        if (c2.f1422a) {
            return (com.xunmeng.pinduoduo.sku.oldForNew.a) c2.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar = aZ().B;
        if (aVar == null) {
            return null;
        }
        return aVar.f21405a;
    }

    private void cP() {
        com.xunmeng.pinduoduo.sku_checkout.a.e.e = true;
    }

    private void cQ() {
        a.InterfaceC0876a interfaceC0876a;
        if (!com.android.efix.d.c(new Object[0], this, c, false, 13557).f1422a && (interfaceC0876a = this.i) != null) {
            interfaceC0876a.bg();
            this.i.aC();
            this.i.ax(T(), A());
            this.i.az(de(), dc(), df());
            this.i.bn(Q());
            if (this.h.y() == null) {
                this.i.aZ(false);
            }
            this.i.aY(cT(), com.xunmeng.pinduoduo.sku.n.t.f(this.e));
            this.i.cv(false);
        }
    }

    private void cR() {
        if (!com.android.efix.d.c(new Object[0], this, c, false, 13558).f1422a && this.h.y() == null) {
            this.i.aE(100000L, 1L);
        }
    }

    private void cS(Boolean bool, SkuItem[] skuItemArr) {
        boolean z;
        if (!com.android.efix.d.c(new Object[]{bool, skuItemArr}, this, c, false, 13559).f1422a && skuItemArr != null) {
            for (SkuItem skuItem : skuItemArr) {
                this.h.m(skuItem, bool);
                if (skuItem != null) {
                    if (bool != null) {
                        z = com.xunmeng.pinduoduo.aop_defensor.p.g(bool);
                    } else if (skuItem.status == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        Logger.logD("CheckoutSkuPresenterImpl", "desc：" + skuItem.desc, "0");
                        EventTrackSafetyUtils.with(this.d).appendSafely("sku_content", skuItem.desc).pageElSn(3542355).click().track();
                    }
                }
            }
        }
    }

    private long cT() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13560);
        if (c2.f1422a) {
            return ((Long) c2.b).longValue();
        }
        long j = 0;
        if (!this.h.d) {
            return 0L;
        }
        SkuEntity y = this.h.y();
        if (y != null) {
            j = y.getNormalSavePrice();
        } else {
            GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e);
            if (a2 != null) {
                j = a2.getUnSelectSavePrice();
            }
        }
        return j * this.h.c;
    }

    private void cU(List<SkuItem> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, c, false, 13571).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "通过sku放映模式选中:" + cV(list));
        this.h.r(list);
        x(this.h.y());
        a.InterfaceC0876a interfaceC0876a = this.i;
        if (interfaceC0876a != null) {
            interfaceC0876a.aC();
            this.i.ax(T(), A());
            this.i.aw(W(false, false), W(false, true));
            this.i.bn(Q());
            this.i.az(de(), dc(), df());
            this.i.aY(cT(), com.xunmeng.pinduoduo.sku.n.t.f(this.e));
            if (list != null && !list.isEmpty()) {
                this.i.bh((SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
            }
            dg();
        }
    }

    private String cV(List<SkuItem> list) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{list}, this, c, false, 13572);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (list == null) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            SkuItem skuItem = (SkuItem) V.next();
            if (skuItem != null) {
                sb.append("(");
                sb.append(skuItem.key);
                sb.append(",");
                sb.append(skuItem.desc);
                sb.append(") ");
            }
        }
        return sb.toString();
    }

    private String cW(SkuEntity skuEntity) {
        List<SpecsEntity> specs;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{skuEntity}, this, c, false, 13576);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (skuEntity == null || (specs = skuEntity.getSpecs()) == null || specs.isEmpty()) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
        while (V.hasNext()) {
            SpecsEntity specsEntity = (SpecsEntity) V.next();
            if (specsEntity != null) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append(specsEntity.getSpec_key());
                sb.append(":");
                sb.append(specsEntity.getSpec_value());
            }
        }
        return sb.toString();
    }

    private CharSequence cX(GoodsResponse goodsResponse, boolean z) {
        long min_on_sale_group_price;
        long max_on_sale_group_price;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{goodsResponse, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13583);
        if (c2.f1422a) {
            return (CharSequence) c2.b;
        }
        StringBuilder sb = new StringBuilder();
        if (!this.h.d && goodsResponse.getPriceStyle() == 3) {
            sb.append(goodsResponse.getPricePrefix());
        }
        sb.append("¥");
        if (this.h.d) {
            min_on_sale_group_price = goodsResponse.getMin_on_sale_normal_price();
            max_on_sale_group_price = goodsResponse.getMax_on_sale_normal_price();
        } else if (z) {
            min_on_sale_group_price = goodsResponse.getOld_min_on_sale_group_price();
            max_on_sale_group_price = goodsResponse.getOld_max_on_sale_group_price();
        } else {
            min_on_sale_group_price = goodsResponse.getMin_on_sale_group_price();
            max_on_sale_group_price = goodsResponse.getMax_on_sale_group_price();
        }
        sb.append(SourceReFormat.regularFormatPrice(min_on_sale_group_price));
        if (max_on_sale_group_price > min_on_sale_group_price) {
            sb.append("-");
            sb.append(SourceReFormat.regularFormatPrice(max_on_sale_group_price));
        }
        return sb;
    }

    private CharSequence cY() {
        long j;
        long j2;
        long j3;
        long j4;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13584);
        if (c2.f1422a) {
            return (CharSequence) c2.b;
        }
        com.xunmeng.pinduoduo.sku_service.entity.c n = com.xunmeng.pinduoduo.sku.n.t.n(this.e);
        if (n == null) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("¥");
        if (this.h.d) {
            j3 = n.j;
            j4 = n.k;
        } else {
            if (n.d != null) {
                j = com.xunmeng.pinduoduo.aop_defensor.p.b(n.d);
            } else {
                j = 0;
            }
            if (n.e != null) {
                j2 = com.xunmeng.pinduoduo.aop_defensor.p.b(n.e);
            } else {
                j2 = 0;
            }
            long j5 = j2;
            j3 = j;
            j4 = j5;
        }
        sb.append(SourceReFormat.regularFormatPrice(j3));
        if (j4 > j3) {
            sb.append("-");
            sb.append(SourceReFormat.regularFormatPrice(j4));
        }
        return sb;
    }

    private CharSequence cZ(SkuEntity skuEntity, boolean z, boolean z2) {
        long group_price;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{skuEntity, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, c, false, 13585);
        if (c2.f1422a) {
            return (CharSequence) c2.b;
        }
        if (skuEntity == null) {
            return com.pushsdk.a.d;
        }
        if (this.h.d) {
            group_price = skuEntity.getNormal_price();
        } else if (z) {
            group_price = skuEntity.getOld_group_price();
        } else {
            group_price = skuEntity.getGroup_price();
        }
        if (z2) {
            group_price *= al();
        }
        return SourceReFormat.regularFormatPrice(group_price);
    }

    private void dA() {
        if (!com.android.efix.d.c(new Object[0], this, c, false, 13766).f1422a && com.xunmeng.pinduoduo.sku_checkout.i.a.cf()) {
            aZ().i = 2L;
            aZ().aO(1025);
            I(false);
        }
    }

    private void dB(com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar, final com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar2) {
        String str;
        String str2;
        if (com.android.efix.d.c(new Object[]{bVar, bVar2}, this, c, false, 13767).f1422a) {
            return;
        }
        if (aZ().aT()) {
            this.i.bU(bVar, null, false);
            dC(bVar, bVar2);
            return;
        }
        String al = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.al(bVar.b);
        if (!TextUtils.isEmpty(al)) {
            this.cM = new MessageReceiver(this, bVar2) { // from class: com.xunmeng.pinduoduo.sku_checkout.g.ah

                /* renamed from: a  reason: collision with root package name */
                private final a f21664a;
                private final com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b b;

                @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
                public void onReceive(Message0 message0) {
                    this.f21664a.cx(this.b, message0);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21664a = this;
                    this.b = bVar2;
                }
            };
            MessageCenter.getInstance().register(this.cM, "legoOnJoinMemberResult");
            Activity b = com.xunmeng.pinduoduo.sku.n.o.b(bq());
            if (b != null) {
                String str3 = bVar.e;
                if (str3 == null) {
                    str = com.pushsdk.a.d;
                } else {
                    str = str3;
                }
                if (al == null) {
                    str2 = com.pushsdk.a.d;
                } else {
                    str2 = al;
                }
                com.xunmeng.pinduoduo.checkout_core.a.a.a.b(b, str, 1004, str2, null, 52, new a.InterfaceC0566a() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.14
                    public static com.android.efix.a b;

                    @Override // com.xunmeng.pinduoduo.checkout_core.a.a.a.InterfaceC0566a
                    public void a(boolean z, String str4) {
                        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str4}, this, b, false, 13496).f1422a) {
                            return;
                        }
                        if (!z) {
                            a.this.ce(null, bVar2);
                            Logger.logI("CheckoutSkuPresenterImpl", "[showBranchVipTakenWindows] msg:" + str4, "0");
                            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "优惠面板打开会员弹窗失败，进入券弹窗");
                            return;
                        }
                        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "优惠面板打开会员弹窗");
                    }
                });
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u000758a", "0");
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u000758b", "0");
    }

    private void dC(com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar, final com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar2) {
        if (com.android.efix.d.c(new Object[]{bVar, bVar2}, this, c, false, 13769).f1422a) {
            return;
        }
        String am = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.am(bVar.b, "manual_take_info");
        Activity bK = this.i.bK();
        if (!TextUtils.isEmpty(am) && bK != null) {
            this.cM = new MessageReceiver(this, bVar2) { // from class: com.xunmeng.pinduoduo.sku_checkout.g.ai

                /* renamed from: a  reason: collision with root package name */
                private final a f21665a;
                private final com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b b;

                @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
                public void onReceive(Message0 message0) {
                    this.f21665a.cw(this.b, message0);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21665a = this;
                    this.b = bVar2;
                }
            };
            String str = bVar.e;
            MessageCenter.getInstance().register(this.cM, "legoOnJoinMemberResult");
            if (str == null) {
                str = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.checkout_core.a.a.a.b(bK, str, 1004, null, am, 52, new a.InterfaceC0566a() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.15
                public static com.android.efix.a b;

                @Override // com.xunmeng.pinduoduo.checkout_core.a.a.a.InterfaceC0566a
                public void a(boolean z, String str2) {
                    if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str2}, this, b, false, 13502).f1422a) {
                        return;
                    }
                    if (!z) {
                        a.this.ce(null, bVar2);
                        Logger.logI("CheckoutSkuPresenterImpl", "[showBranchVipTakenWindows] msg:" + str2, "0");
                        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "优惠面板打开会员弹窗失败，进入券弹窗");
                        return;
                    }
                    com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "优惠面板打开会员弹窗");
                }
            });
            return;
        }
        Logger.logE("CheckoutSkuPresenterImpl", "[newClickShowMemberCoupon] manualTakeInfo:" + am + " activity:" + bK, "0");
    }

    private void dD(com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar, final com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar2) {
        if (com.android.efix.d.c(new Object[]{bVar, bVar2}, this, c, false, 13772).f1422a) {
            return;
        }
        if (aZ().aT()) {
            if (bVar2 != null) {
                this.i.bU(bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.al(bVar2.b), false);
            } else {
                this.i.bU(bVar, null, false);
            }
        }
        Activity bK = this.i.bK();
        if (bK != null) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.g.a.e(1, this, bVar.e, aZ().C, bVar.g(), bK, true, new LiteContractHelper.a() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.16
                public static com.android.efix.a c;

                @Override // com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.LiteContractHelper.a
                public void a(String str, int i) {
                    if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, c, false, 13504).f1422a) {
                        return;
                    }
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                return;
                            }
                        } else {
                            com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar = a.this.aZ().C;
                            if (aVar != null) {
                                aVar.b = str;
                            }
                            a.this.H();
                            return;
                        }
                    }
                    a.this.ce(null, bVar2);
                }

                @Override // com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.LiteContractHelper.a
                public void b() {
                }
            });
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000758c", "0");
        }
    }

    private void dE(com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar, String str, boolean z) {
        if (com.android.efix.d.c(new Object[]{bVar, str, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13774).f1422a) {
            return;
        }
        if (z) {
            this.i.bU(bVar, str, false);
            JsonElement jsonElement = bVar.b;
            if (jsonElement instanceof JsonObject) {
                try {
                    dF(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.am(jsonElement, "retrievable_promotion_jump_url"));
                    return;
                } catch (Exception e) {
                    Logger.e("CheckoutSkuPresenterImpl", e);
                    return;
                }
            }
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "用户在sku面板上领取跳转页面券" + com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.al(bVar.b));
        JsonElement jsonElement2 = bVar.b;
        if (jsonElement2 instanceof JsonObject) {
            try {
                dF(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.au(jsonElement2));
            } catch (Exception e2) {
                Logger.e("CheckoutSkuPresenterImpl", e2);
            }
        }
    }

    private void dF(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, c, false, 13777).f1422a) {
            return;
        }
        try {
            String str2 = com.pushsdk.a.d;
            SkuEntity bJ = bJ();
            if (bJ != null) {
                str2 = bJ.getSku_id();
            }
            Uri.Builder appendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("sku_id", str2);
            if (!TextUtils.isEmpty(aZ().h)) {
                appendQueryParameter.appendQueryParameter("group_order_id", aZ().h);
            }
            RouterService.getInstance().builder(bq(), appendQueryParameter.build().toString()).r();
            bF();
        } catch (Exception e) {
            Logger.e("CheckoutSkuPresenterImpl", e);
        }
    }

    private void dG(com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar, String str) {
        if (com.android.efix.d.c(new Object[]{bVar, str}, this, c, false, 13779).f1422a) {
            return;
        }
        JsonElement jsonElement = null;
        if (bVar != null) {
            jsonElement = bVar.b;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "用户打开了优惠券弹窗,mallBatchSn:" + com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.al(jsonElement) + " platformBatchSn:" + str);
        this.i.bU(bVar, str, true);
        EventTrackSafetyUtils.with(bq()).pageElSn(5197359).click().track();
    }

    private void da() {
        boolean z = false;
        if (com.android.efix.d.c(new Object[0], this, c, false, 13590).f1422a) {
            return;
        }
        String at = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.at(aZ().m);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.aD() && db()) {
            z = true;
        }
        if (!z && !TextUtils.isEmpty(at)) {
            this.i.bv(at);
        }
    }

    private boolean db() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13591);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a aVar = aZ().D;
        if (aVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074ZE", "0");
            return false;
        }
        final com.xunmeng.pinduoduo.checkout_core.data.c cVar = aVar.c;
        if (cVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074ZI", "0");
            return false;
        }
        Logger.logI("CheckoutSkuPresenterImpl", "[popProtocolCheckDialog] cellBarKey:" + cVar.e, "0");
        JsonElement jsonElement = cVar.f;
        if (jsonElement != null && !jsonElement.isJsonNull()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("dialog_vo", JSONFormatUtils.jsonElementToJSONObject(jsonElement));
                jSONObject.put("channel_name", com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.B(aZ()));
                jSONObject.put("price", SourceReFormat.regularFormatPrice(com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.L(aZ())));
            } catch (JSONException e) {
                Logger.e("CheckoutSkuPresenterImpl", e);
            }
            com.xunmeng.pinduoduo.popup.j.w().b(com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.y()).c("txpopup_order_agreement").e(jSONObject).s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21650a;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar2, int i, String str) {
                    if (com.android.efix.d.c(new Object[]{aVar2, new Integer(i), str}, this, f21650a, false, 13478).f1422a) {
                        return;
                    }
                    super.b(aVar2, i, str);
                    com.xunmeng.pinduoduo.sku.n.u.F("txpopup_order_agreement", i, str);
                }

                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void c(com.xunmeng.pinduoduo.popup.highlayer.a aVar2, int i, String str) {
                    if (com.android.efix.d.c(new Object[]{aVar2, new Integer(i), str}, this, f21650a, false, 13477).f1422a) {
                        return;
                    }
                    super.c(aVar2, i, str);
                    com.xunmeng.pinduoduo.sku.n.u.F("txpopup_order_agreement", i, str);
                }

                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar2, PopupState popupState, PopupState popupState2) {
                    int i = 0;
                    if (com.android.efix.d.c(new Object[]{aVar2, popupState, popupState2}, this, f21650a, false, 13473).f1422a) {
                        return;
                    }
                    super.e(aVar2, popupState, popupState2);
                    try {
                        if (popupState2 != PopupState.DISMISSED) {
                            return;
                        }
                        JSONObject jSONObject2 = (JSONObject) aVar2.getCompleteResult();
                        if (jSONObject2 != null) {
                            i = jSONObject2.optInt("type");
                        }
                        if (i == 1) {
                            a.this.i.bA(true);
                            a.this.i.aC();
                            if (com.xunmeng.pinduoduo.sku_checkout.i.a.aX()) {
                                com.xunmeng.pinduoduo.mmkv.a a2 = com.xunmeng.pinduoduo.base_pinbridge.b.a("goods_sku");
                                a2.putString("privacy_sku_key_" + cVar.e + "_" + com.aimi.android.common.auth.b.g(), "1").apply();
                            } else {
                                com.xunmeng.pinduoduo.sku.n.s.e(cVar.e);
                            }
                            a.this.i.aO();
                        }
                    } catch (Exception e2) {
                        Logger.e("CheckoutSkuPresenterImpl", "[popProtocolCheckDialog] get type failed", e2);
                    }
                }
            }).r(e.b).l().k(true).A(this.i.bK());
            return true;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074ZJ", "0");
        return false;
    }

    private String dc() {
        boolean z = false;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13592);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        com.xunmeng.pinduoduo.goods.model.aa aaVar = this.e;
        if (aaVar != null && aaVar.d() != null) {
            String str = null;
            SkuEntity y = this.h.y();
            if (y != null) {
                str = y.getThumb_url();
            }
            if (TextUtils.isEmpty(str)) {
                Map<String, SkuItem> x = this.h.x();
                if (x != null) {
                    Iterator<Map.Entry<String, SkuItem>> it = x.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (it.next().getValue() != null) {
                            z = true;
                            break;
                        }
                    }
                }
                if (z) {
                    com.xunmeng.pinduoduo.sku_checkout.d.d dVar = this.h;
                    SkuEntity C = dVar.C(dVar.x(), true);
                    if (C != null) {
                        str = C.getThumb_url();
                    }
                }
            }
            if (TextUtils.isEmpty(str)) {
                return dd();
            }
            return str;
        }
        return com.pushsdk.a.d;
    }

    private String dd() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13594);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        String k = this.e.k();
        if (TextUtils.isEmpty(k)) {
            k = a2.getHd_thumb_url();
        }
        if (TextUtils.isEmpty(k)) {
            return a2.getThumb_url();
        }
        return k;
    }

    private void dg() {
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, c, false, 13595).f1422a) {
            return;
        }
        if (this.cH.hasMessages(0)) {
            this.cH.removeMessages(0);
        }
        SkuEntity y = this.h.y();
        if (this.e == null) {
            this.i.ay(0, null);
            return;
        }
        bb bbVar = new bb(this, this.i, this.e, y, this.cH);
        if (com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku.n.t.g(this.e)).h(i.f21691a).j(null) == null && com.xunmeng.pinduoduo.arch.foundation.b.f.c(aZ()).h(j.f21692a).h(k.f21693a).h(l.f21694a).h(m.f21695a).h(o.f21697a).j(null) == null) {
            z = false;
        } else {
            z = true;
        }
        if (this.h.d || !bbVar.b(z)) {
            this.i.ay(0, null);
        }
    }

    private SkuEntity dh(SkuEntity skuEntity) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{skuEntity}, this, c, false, 13598);
        if (c2.f1422a) {
            return (SkuEntity) c2.b;
        }
        if (skuEntity == null) {
            return this.h.I();
        }
        return skuEntity;
    }

    private void dj(String str, Map<String, String> map, SkuEntity skuEntity) {
        com.xunmeng.pinduoduo.goods.model.aa aaVar;
        if (!com.android.efix.d.c(new Object[]{str, map, skuEntity}, this, c, false, 13600).f1422a && (aaVar = this.e) != null && aaVar.d() != null) {
            com.xunmeng.pinduoduo.sku.n.q.b(aZ().k, this.d, str, this.e, null, skuEntity, this);
        }
    }

    private void dk() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13613).f1422a) {
            return;
        }
        if (!aC()) {
            dl();
        } else {
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "创单后不允许更新地址为送礼");
        }
    }

    private void dl() {
        int i;
        if (com.android.efix.d.c(new Object[0], this, c, false, 13614).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b m = com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.m(aZ(), this.h);
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar = this.h.e;
        if (this.h.y() == null) {
            i = 1007;
        } else {
            i = 1006;
        }
        bVar.aO(i);
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "创单前更新地址为送礼刷新");
        this.m.Q(m, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void dm(android.content.Intent r12) {
        /*
            r11 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r12
            com.android.efix.a r3 = com.xunmeng.pinduoduo.sku_checkout.g.a.c
            r4 = 13615(0x352f, float:1.9079E-41)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r11, r3, r2, r4)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L13
            return
        L13:
            android.content.Context r1 = r11.d
            java.lang.String r3 = "com.xunmeng.pinduoduo.sku_checkout.g.a_6"
            android.content.ContentResolver r4 = com.xunmeng.pinduoduo.sa.e.c.a(r1, r3)
            r1 = 0
            if (r12 != 0) goto L20
            r5 = r1
            goto L25
        L20:
            android.net.Uri r12 = r12.getData()
            r5 = r12
        L25:
            java.lang.String r12 = ""
            if (r4 == 0) goto L6d
            if (r5 == 0) goto L6d
            r3 = 2
            java.lang.String[] r6 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L55
            java.lang.String r3 = "data1"
            r6[r2] = r3     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L55
            java.lang.String r3 = "display_name"
            r6[r0] = r3     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L55
            r7 = 0
            r8 = 0
            r9 = 0
            java.lang.String r10 = "com.xunmeng.pinduoduo.sku_checkout.g.a_6"
            android.database.Cursor r1 = com.xunmeng.pinduoduo.sensitive_api_impl.a.a(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L55
            if (r1 == 0) goto L4c
            boolean r0 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L55
            if (r0 == 0) goto L4c
            java.lang.String r0 = r1.getString(r2)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L55
            goto L4d
        L4c:
            r0 = r12
        L4d:
            if (r1 == 0) goto L6e
            r1.close()
            goto L6e
        L53:
            r12 = move-exception
            goto L67
        L55:
            r0 = move-exception
            java.lang.String r2 = "CheckoutSkuPresenterImpl"
            java.lang.String r0 = com.xunmeng.pinduoduo.aop_defensor.l.s(r0)     // Catch: java.lang.Throwable -> L53
            java.lang.String r3 = "0"
            com.xunmeng.core.log.Logger.logE(r2, r0, r3)     // Catch: java.lang.Throwable -> L53
            if (r1 == 0) goto L6d
            r1.close()
            goto L6d
        L67:
            if (r1 == 0) goto L6c
            r1.close()
        L6c:
            throw r12
        L6d:
            r0 = r12
        L6e:
            com.xunmeng.pinduoduo.sku_checkout.d.d r1 = r11.h
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.b r1 = r1.e
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.a r1 = r1.z
            if (r1 == 0) goto L83
            java.lang.String r2 = " "
            java.lang.String r12 = r0.replace(r2, r12)
            r1.d = r12
            com.xunmeng.pinduoduo.sku_checkout.e.a$a r12 = r11.i
            r12.bp(r1)
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.sku_checkout.g.a.dm(android.content.Intent):void");
    }

    private boolean dn() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13622);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aZ().au("order_non_address", 0) == 1 || com.xunmeng.pinduoduo.sku_checkout.checkout.b.a.g(this.h.e);
    }

    /* renamed from: do  reason: not valid java name */
    private void m27do(final AddressEntity addressEntity) {
        if (com.android.efix.d.c(new Object[]{addressEntity}, this, c, false, 13623).f1422a) {
            return;
        }
        if (addressEntity != null && !TextUtils.isEmpty(addressEntity.getAddress_id())) {
            bi(com.pushsdk.a.d);
            this.h.ad(addressEntity, new com.xunmeng.pinduoduo.pay_core.error.h<com.xunmeng.pinduoduo.checkout_core.data.address.c>() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21651a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i, com.xunmeng.pinduoduo.checkout_core.data.address.c cVar) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), cVar}, this, f21651a, false, 13480).f1422a) {
                        return;
                    }
                    a.this.bk();
                    if (!com.xunmeng.pinduoduo.sku_checkout.checkout.b.a.f(addressEntity, a.this.aZ().p)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Y9", "0");
                        ActivityToastUtil.showActivityToastWithWindow(a.this.bq(), a.this.i.bk(), ImString.getString((int) R.string.app_sku_checkout_update_address_sucess));
                    }
                    a.this.i.bo(com.xunmeng.pinduoduo.sku_checkout.checkout.b.a.d(a.this.h.e, addressEntity), a.this.h.e, true);
                }

                @Override // com.xunmeng.pinduoduo.pay_core.error.h
                public void e(int i, HttpError httpError, ErrorPayload errorPayload) {
                    String httpError2;
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, errorPayload}, this, f21651a, false, 13484).f1422a) {
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("创单后更新地址失败（只处理errorPayload）,httpError:");
                    if (httpError == null) {
                        httpError2 = com.pushsdk.a.d;
                    } else {
                        httpError2 = httpError.toString();
                    }
                    sb.append(httpError2);
                    com.xunmeng.pinduoduo.sku.n.r.c("CheckoutSkuPresenterImpl", sb.toString());
                    a.this.m.m(httpError, a.this.bq(), errorPayload);
                    a.this.bk();
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    String str;
                    if (com.android.efix.d.c(new Object[]{exc}, this, f21651a, false, 13483).f1422a) {
                        return;
                    }
                    super.onFailure(exc);
                    StringBuilder sb = new StringBuilder();
                    sb.append("创单后更新地址失败,Exception:");
                    if (exc != null) {
                        str = exc.toString();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    sb.append(str);
                    com.xunmeng.pinduoduo.sku.n.r.c("CheckoutSkuPresenterImpl", sb.toString());
                    ActivityToastUtil.showActivityToastWithWindow(a.this.bq(), a.this.i.bk(), ImString.getString((int) R.string.app_sku_checkout_update_address_failed));
                    a.this.bk();
                }
            });
        } else if (dn()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000751w", "0");
        } else {
            ActivityToastUtil.showActivityToastWithWindow(bq(), this.i.bk(), ImString.getString((int) R.string.app_sku_checkout_update_address_failed));
        }
    }

    private void dp(boolean z) {
        int i;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13637).f1422a) {
            return;
        }
        if (z) {
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.an() && bH()) {
                this.h.e.aO(1022);
                return;
            }
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar = this.h.e;
            if (this.h.y() == null) {
                i = 1017;
            } else {
                i = 1016;
            }
            bVar.aO(i);
        } else if (this.h.y() == null) {
            this.h.e.aO(1001);
        } else {
            this.h.e.aO(1002);
        }
    }

    private void dq(GoodsDetailTransition goodsDetailTransition, CombineGroup combineGroup, boolean z) {
        if (com.android.efix.d.c(new Object[]{goodsDetailTransition, combineGroup, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13691).f1422a) {
            return;
        }
        if (goodsDetailTransition != null) {
            goodsDetailTransition.setSingle(z);
        }
        if (z) {
            this.cG = "0";
            Map<String, String> map = this.cE;
            if (map != null) {
                map.remove("group_order_id");
            }
        } else if (combineGroup != null && (this.f instanceof PostcardExt)) {
            if (this.cE == null) {
                this.cE = new HashMap(2);
            }
            int groupType = combineGroup.getGroupType();
            if (groupType != 0) {
                if (groupType != 1) {
                    if (groupType == 2) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(this.cE, "group_type", "2");
                    }
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.cE, "group_type", "1");
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.cE, "group_order_id", combineGroup.getGroupOrderId());
                }
            } else {
                this.cG = String.valueOf(1);
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.cE, "group_order_id", combineGroup.getGroupOrderId());
            }
        }
        com.xunmeng.pinduoduo.sku_checkout.d.d dVar = this.h;
        dVar.w(dVar.ab());
    }

    private GoodsDetailTransition dr(GoodsDetailTransition goodsDetailTransition) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{goodsDetailTransition}, this, c, false, 13693);
        if (c2.f1422a) {
            return (GoodsDetailTransition) c2.b;
        }
        if (goodsDetailTransition == null) {
            goodsDetailTransition = new GoodsDetailTransition(false, false);
        }
        this.cG = goodsDetailTransition.getSourceChannel();
        if (goodsDetailTransition instanceof GoodsDetailTransitionExt) {
            GoodsDetailTransitionExt goodsDetailTransitionExt = (GoodsDetailTransitionExt) goodsDetailTransition;
            this.cE = goodsDetailTransitionExt.getTransitionMap();
            this.cF = goodsDetailTransitionExt.getSkuPassMap();
        }
        return goodsDetailTransition;
    }

    private void ds(com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar, SkuEntity skuEntity, boolean z) {
        if (com.android.efix.d.c(new Object[]{aVar, skuEntity, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13720).f1422a) {
            return;
        }
        String str = aVar.c;
        Activity b = com.xunmeng.pinduoduo.sku.n.o.b(bq());
        if (b != null) {
            if (TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a aVar2 = aZ().q;
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar2).h(u.f21703a).j(null);
                com.xunmeng.pinduoduo.sku_checkout.entity.a aVar3 = (com.xunmeng.pinduoduo.sku_checkout.entity.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(v.f21704a).j(null);
                com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b W = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.W(aZ().m);
                if (W != null && W.f == 36 && bO() && z) {
                    dv(W);
                    return;
                } else if (!aZ().aT() && bVar != null && aVar3 != null && !TextUtils.isEmpty(aVar3.f) && aVar2 != null) {
                    du(aVar, bVar, aVar3, aVar2, skuEntity, b);
                    return;
                } else if (aZ().aT() && aVar3 != null && dt(aVar3)) {
                    du(aVar, bVar, aVar3, aVar2, skuEntity, b);
                    return;
                } else {
                    bQ(b, skuEntity, aVar);
                    return;
                }
            }
            bQ(b, skuEntity, aVar);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u000755g", "0");
    }

    private boolean dt(com.xunmeng.pinduoduo.sku_checkout.entity.a aVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{aVar}, this, c, false, 13721);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        JsonElement av = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.av(aVar.e);
        return (av instanceof com.google.gson.g) && ((com.google.gson.g) av).f() > 0;
    }

    private void dv(com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, c, false, 13724).f1422a) {
            return;
        }
        Activity b = com.xunmeng.pinduoduo.sku.n.o.b(bq());
        if (b == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000755Q", "0");
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.g.a.e(3, this, bVar.e, aZ().C, bVar.g(), b, false, new LiteContractHelper.a() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.9
            public static com.android.efix.a c;

            @Override // com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.LiteContractHelper.a
            public void a(String str, int i) {
                if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, c, false, 13489).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar = a.this.aZ().C;
                if (i != 1) {
                    if (i == 2) {
                        if (aVar != null) {
                            aVar.f13210a = 0;
                            aVar.c = true;
                        }
                        a.this.H();
                        a.this.bP(false);
                        return;
                    }
                    return;
                }
                if (aVar != null) {
                    aVar.b = str;
                }
                a.this.H();
                a.this.bP(false);
            }

            @Override // com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.LiteContractHelper.a
            public void b() {
            }
        });
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "点击以旧换新立即支付:唤起移动轻合约");
    }

    private String dw() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13758);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aZ().ax()).h(z.f21708a).h(aa.f21657a).j(com.pushsdk.a.d);
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    private boolean dx(com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{bVar}, this, c, false, 13761);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(ab.f21658a).j(0));
        final String B = com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.B(aZ());
        final String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aZ().r).h(ac.f21659a).j(null);
        if (33 != b || B == null || TextUtils.equals(B, str)) {
            return false;
        }
        dy(str);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.I()) {
            this.i.L();
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.b.a.c(co.f(aZ()), new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.13

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21648a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: e */
                public void onResponseSuccess(int i, JSONObject jSONObject) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), jSONObject}, this, f21648a, false, 13495).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "多多支付券领取/曝光成功");
                    a.this.cd(B, str, true, true);
                    a.this.i.N();
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onErrorWithOriginResponse(int i, HttpError httpError, String str2) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str2}, this, f21648a, false, 13500).f1422a) {
                        return;
                    }
                    super.onErrorWithOriginResponse(i, httpError, str2);
                    com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "多多支付券领取/曝光失败");
                    a.this.cd(B, str, true, false);
                    a.this.i.N();
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    String str2;
                    if (com.android.efix.d.c(new Object[]{exc}, this, f21648a, false, 13498).f1422a) {
                        return;
                    }
                    super.onFailure(exc);
                    if (("多多支付券领取/曝光失败，exception:" + exc) != null) {
                        str2 = com.xunmeng.pinduoduo.aop_defensor.l.s(exc);
                    } else {
                        str2 = com.pushsdk.a.d;
                    }
                    com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", str2);
                    a.this.cd(B, str, true, false);
                    a.this.i.N();
                }
            });
        } else {
            cd(B, str, true, true);
        }
        return true;
    }

    private void dy(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, c, false, 13762).f1422a && com.xunmeng.pinduoduo.aop_defensor.l.R("DUODUOPAY", str)) {
            EventTrackSafetyUtils.with(q().getContext()).pageElSn(6127854).click().track();
        }
    }

    private void dz(PayChannel payChannel, String str, boolean z) {
        String str2;
        if (com.android.efix.d.c(new Object[]{payChannel, str, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13764).f1422a) {
            return;
        }
        List<DisplayItem> e = co.e(aZ());
        if (e != null && !e.isEmpty()) {
            str2 = ((DisplayItem) com.xunmeng.pinduoduo.aop_defensor.l.y(e, 0)).getText();
        } else {
            str2 = null;
        }
        if (z) {
            if (TextUtils.isEmpty(str2)) {
                str2 = com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.get(R.string.app_sku_checkout_pay_channel_promotion_click_toast), str);
            }
            aD(str2);
        } else {
            aD(ImString.getString((int) R.string.app_sku_checkout_take_pay_coupon_failed_toast));
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.E(aZ(), "SKU_PANEL", "CLICK_PROMOTION_CELL", payChannel.getChannel());
    }

    public SkuIcon A() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13551);
        if (c2.f1422a) {
            return (SkuIcon) c2.b;
        }
        SkuEntity y = this.h.y();
        if (y == null) {
            return null;
        }
        if (cn()) {
            return (SkuIcon) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aZ().m).h(c.f21686a).h(n.f21696a).j(null);
        }
        return y.getSkuPreIcon();
    }

    public void B(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13552).f1422a) {
            return;
        }
        ((com.xunmeng.pinduoduo.sku_checkout.a) this.i).setCancelable(z);
    }

    @Override // com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.a
    public void C(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13544).f1422a && this.i.aH() > 1) {
            aD(ImString.format(R.string.app_sku_checkout_order_group_min_limit, Long.valueOf(this.i.aH())));
        }
    }

    public void D() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13553).f1422a) {
            return;
        }
        if (this.cH.hasMessages(0)) {
            this.cH.removeMessages(0);
        }
        MessageCenter.getInstance().unregister(this, Arrays.asList(BotMessageConstants.PHOTO_BROWSE_PAGE_CHANGE, "onWalletBankCardBindSuccess", "onWalletPayPasswordSetCompleted", "onWebDialogFragmentShow"));
        this.e.l(this.h.x());
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void D_(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, c, false, 13540).f1422a) {
            return;
        }
        this.h.l(str, str2);
    }

    public String E() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13561);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (cn()) {
            return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.e.v()).h(y.f21707a).j(com.pushsdk.a.d);
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku.n.t.g(this.e)).h(aj.f21666a).j(com.pushsdk.a.d);
    }

    public com.xunmeng.pinduoduo.sku_service.entity.a F() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13562);
        if (c2.f1422a) {
            return (com.xunmeng.pinduoduo.sku_service.entity.a) c2.b;
        }
        if (cn()) {
            com.xunmeng.pinduoduo.sku_service.entity.c v = this.e.v();
            if (v == null || v.c == null) {
                return null;
            }
            return (com.xunmeng.pinduoduo.sku_service.entity.a) JSONFormatUtils.getGson().fromJson(v.c, (Class<Object>) com.xunmeng.pinduoduo.sku_service.entity.a.class);
        }
        return (com.xunmeng.pinduoduo.sku_service.entity.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku.n.t.g(this.e)).h(au.f21675a).j(null);
    }

    public String G() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13563);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku.n.t.a(this.e)).h(av.f21676a).h(aw.f21677a).h(ax.f21678a).j(null);
    }

    public void H() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13564).f1422a) {
            return;
        }
        N(false, false);
    }

    public void I(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13565).f1422a) {
            return;
        }
        N(z, false);
    }

    public void J(final boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13566).f1422a) {
            return;
        }
        aZ().aO(1002);
        aZ().K = "41";
        this.i.L();
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "以旧换新 morgan render开始请求");
        this.m.o(new CommonCallback<com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a>() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21646a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), aVar}, this, f21646a, false, 13474).f1422a || !com.xunmeng.pinduoduo.util.x.a(a.this.d)) {
                    return;
                }
                if (a.this.aU(aVar)) {
                    com.xunmeng.pinduoduo.sku.n.r.c("CheckoutSkuPresenterImpl", "以旧换新morgan接口成功，数据合法性校验失败");
                    a.this.bV(z);
                    return;
                }
                com.xunmeng.pinduoduo.sku.n.r.c("CheckoutSkuPresenterImpl", "以旧换新morgan接口成功 isFromPinGroup" + z);
                if (z) {
                    com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.d(a.this.h, a.this.h.e, aVar);
                    a.this.ba(true);
                } else {
                    com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.e(a.this.h, a.this.h.e, aVar, a.this.m.ae());
                    a.this.ba(false);
                }
                a.this.aY(aVar);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a parseResponseString(String str) throws Throwable {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, f21646a, false, 13479);
                if (c2.f1422a) {
                    return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a) c2.b;
                }
                Logger.logD("CheckoutSkuPresenterImpl", "[renderOldForNewCheck] " + str, "0");
                a.this.L(str);
                return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a) super.parseResponseString(str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                if (com.android.efix.d.c(new Object[0], this, f21646a, false, 13482).f1422a) {
                    return;
                }
                a.this.i.N();
                super.onEndCall();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                String httpError2;
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str}, this, f21646a, false, 13472).f1422a) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("以旧换新morgan接口失败,httpError:");
                if (httpError == null) {
                    httpError2 = com.pushsdk.a.d;
                } else {
                    httpError2 = httpError.toString();
                }
                sb.append(httpError2);
                com.xunmeng.pinduoduo.sku.n.r.c("CheckoutSkuPresenterImpl", sb.toString());
                a.this.bV(z);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                String str;
                if (com.android.efix.d.c(new Object[]{exc}, this, f21646a, false, 13476).f1422a) {
                    return;
                }
                super.onFailure(exc);
                StringBuilder sb = new StringBuilder();
                sb.append("以旧换新morgan接口失败,Exception:");
                if (exc != null) {
                    str = exc.toString();
                } else {
                    str = com.pushsdk.a.d;
                }
                sb.append(str);
                com.xunmeng.pinduoduo.sku.n.r.c("CheckoutSkuPresenterImpl", sb.toString());
                a.this.bV(z);
            }
        });
    }

    public void L(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, c, false, 13567).f1422a) {
            return;
        }
        aZ().L = str;
        try {
            JsonObject jsonObject = (JsonObject) JSONFormatUtils.fromJson(str, JsonObject.class);
            if (jsonObject != null) {
                aZ().n = jsonObject.get("pay_vo");
            }
        } catch (Exception e) {
            Logger.e("initOriginPayVo", e);
        }
    }

    public void M(boolean z, boolean z2, boolean z3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, c, false, 13568).f1422a) {
            return;
        }
        if (this.h.y() == null && !z2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Z8", "0");
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "刷新morgan接口,remainOrder:" + z + ",refreshIfNoSkuSelected:" + z2 + ",forceRefresh:" + z3 + ",skuId:" + aZ().e);
        this.m.P(com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.j(this.h.e, this.h), z, z3);
    }

    public void N(boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, c, false, 13569).f1422a) {
            return;
        }
        M(z, z2, false);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public Window O() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13538);
        if (c2.f1422a) {
            return (Window) c2.b;
        }
        return this.i.O();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public View P() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13539);
        if (c2.f1422a) {
            return (View) c2.b;
        }
        return this.i.P();
    }

    public String Q() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13570);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        SkuEntity y = this.h.y();
        if (y == null) {
            return com.pushsdk.a.d;
        }
        return y.getSkuPreSaleTip();
    }

    public int R(List<com.xunmeng.pinduoduo.sku_checkout.entity.r> list, String str, boolean z) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{list, str, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13575);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        int B = this.h.B(list, str, z);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.sku_checkout.entity.r rVar = (com.xunmeng.pinduoduo.sku_checkout.entity.r) V.next();
            SkuEntity skuEntity = rVar.d;
            rVar.c = cZ(skuEntity, false, false).toString();
            rVar.e = cW(skuEntity);
            if (skuEntity != null) {
                rVar.f = skuEntity.getSku_id();
            }
        }
        return B;
    }

    public String S(boolean z) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13577);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        boolean E = this.h.E();
        List<String> z2 = this.h.z(E);
        if (z2 != null && !z2.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            if (z) {
                if (E) {
                    sb.append(ImString.get(R.string.app_sku_checkout_selection_text_selected));
                } else {
                    sb.append(ImString.get(R.string.app_sku_checkout_selection_text_selecting));
                }
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(z2);
            while (V.hasNext()) {
                sb.append(' ');
                sb.append((String) V.next());
            }
            return sb.toString();
        }
        return com.pushsdk.a.d;
    }

    public String T() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13578);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return S(false);
    }

    public String U() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13579);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        List<String> z = this.h.z(this.h.E());
        if (z != null && !z.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(z);
            while (V.hasNext()) {
                sb.append((String) V.next());
                sb.append(';');
            }
            return sb.toString();
        }
        return null;
    }

    public int V() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13580);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        return this.h.F();
    }

    public CharSequence W(boolean z, boolean z2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, c, false, 13582);
        if (c2.f1422a) {
            return (CharSequence) c2.b;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        SkuEntity y = this.h.y();
        if (y == null) {
            if (cn()) {
                return cY();
            }
            return cX(a2, z);
        } else if (!TextUtils.equals(y.getSku_id(), this.h.e.e)) {
            return com.pushsdk.a.d;
        } else {
            StringBuilder sb = new StringBuilder("¥");
            long j = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.j(this.h.e.m);
            if (j >= 0) {
                if (z2) {
                    j *= al();
                }
                sb.append(SourceReFormat.regularFormatPrice(j));
                return sb;
            }
            sb.append(cZ(y, z, z2));
            return sb;
        }
    }

    public void X(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13588).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a aVar = aZ().D;
        if (aVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Zc", "0");
        } else {
            aVar.f21343a = z;
        }
    }

    public boolean Y() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13589);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a aVar = aZ().D;
        if (aVar == null || !aVar.e()) {
            return true;
        }
        com.xunmeng.pinduoduo.checkout_core.data.c cVar = aVar.c;
        if (cVar != null && cVar.h) {
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aZ().ax()).h(ay.f21679a).h(d.f21687a).j(null);
            List<String> j = cVar.j();
            if (!TextUtils.isEmpty(str) && j != null && com.xunmeng.pinduoduo.aop_defensor.l.u(j) != 0 && !cVar.d && j.contains(str)) {
                com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "渠道包含当前支付方式：" + str);
                int i = aVar.b;
                if (i != 1 && i != 2) {
                    da();
                    return false;
                }
            }
            return true;
        } else if (aVar.f21343a) {
            if (cVar != null) {
                if (com.xunmeng.pinduoduo.sku_checkout.i.a.aX()) {
                    com.xunmeng.pinduoduo.mmkv.a a2 = com.xunmeng.pinduoduo.base_pinbridge.b.a("goods_sku");
                    a2.putString("privacy_sku_key_" + cVar.e + "_" + com.aimi.android.common.auth.b.g(), "1").apply();
                } else {
                    com.xunmeng.pinduoduo.sku.n.s.e(cVar.e);
                }
            }
            return true;
        } else {
            da();
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.n.q.a
    public boolean a(String str, String str2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, str2}, this, c, false, 13696);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        this.cK.c = str;
        this.cK.d = str2;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000752B\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        a.InterfaceC0876a interfaceC0876a = this.i;
        if (interfaceC0876a != null) {
            interfaceC0876a.aU();
        }
        aj();
        return false;
    }

    public void aA(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, List<String> list, String str) {
        int i;
        if (!com.android.efix.d.c(new Object[]{bVar, list, str}, this, c, false, 13620).f1422a && list != null && !list.isEmpty()) {
            cy.e(bVar, list, str);
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "更新商品服务（新服务）,选中的服务id为:" + list);
            this.i.bs(bVar.v);
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar2 = this.h.e;
            if (this.h.y() == null) {
                i = BotMessageConstants.LOGIN_CODE_GOODS_CODE;
            } else {
                i = BotMessageConstants.LOGIN_CODE_FAVORITE;
            }
            bVar2.aO(i);
            this.m.Q(com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.j(this.h.e, this.h), false);
        }
    }

    public void aB(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, ConcentratedTransportationVo.ConsoServiceProviderInfo consoServiceProviderInfo) {
        int i;
        if (!com.android.efix.d.c(new Object[]{bVar, consoServiceProviderInfo}, this, c, false, 13621).f1422a && consoServiceProviderInfo != null) {
            cy.f(bVar, consoServiceProviderInfo);
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "更新港澳台集运服务，选择的集运服务商为：" + consoServiceProviderInfo.getConsoProviderName());
            this.i.bt(bVar.w);
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar2 = this.h.e;
            if (this.h.y() == null) {
                i = BotMessageConstants.LOGIN_CODE_GOODS_CODE;
            } else {
                i = BotMessageConstants.LOGIN_CODE_FAVORITE;
            }
            bVar2.aO(i);
            this.m.Q(com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.j(this.h.e, this.h), false);
        }
    }

    public boolean aC() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13624);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        OrderResponse orderResponse = this.h.e.o;
        return (orderResponse == null || TextUtils.isEmpty(orderResponse.order_sn)) ? false : true;
    }

    public void aD(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, c, false, 13625).f1422a) {
            return;
        }
        this.i.bv(str);
    }

    public void aE(String str, int i) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, c, false, 13626).f1422a) {
            return;
        }
        this.i.bw(str, i);
    }

    public void aF() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13627).f1422a) {
            return;
        }
        this.i.aC();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void aG(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, c, false, 13804).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.l.b.b(this, i);
    }

    @Override // com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.a
    public void aH() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13805).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.view.a.a(this);
    }

    public void aI() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13628).f1422a || !com.xunmeng.pinduoduo.sku_checkout.i.a.bh()) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "handleSkuSoldOut");
        if (bJ() == null) {
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "current sku null");
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.d.d dVar = this.h;
        if (dVar == null) {
            return;
        }
        List<String> s = dVar.s();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(s) == 0) {
            return;
        }
        String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(s, com.xunmeng.pinduoduo.aop_defensor.l.u(s) - 1);
        bJ().setIs_onsale(0);
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "移除的key名称是：" + str);
            ae(false, false, this.h.ah().get(str));
            this.o = true;
        }
    }

    public void aJ(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, c, false, 13629).f1422a) {
            return;
        }
        this.i.aD(i);
    }

    public void aK(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, c, false, 13630).f1422a) {
            return;
        }
        Bundle bundle = new Bundle();
        JSONArray e = com.xunmeng.pinduoduo.sku_checkout.checkout.b.a.e(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.P(this.h.e.m));
        if (e != null) {
            bundle.putString("no_address_tip", e.toString());
        }
        OnResultFragment a2 = com.xunmeng.pinduoduo.checkout_core.startforresult.a.a(this.d);
        if (a2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000750U", "0");
            return;
        }
        a2.a(1010, this);
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "打开新增地址弹窗");
        bundle.putInt("fromFlag", 0);
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("address_toast", str);
        }
        String n = this.h.n();
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.bA() && !TextUtils.isEmpty(n)) {
            bundle.putString("oc_locationId", n);
        }
        Router.build("create_address").requestCode(1010).with(bundle).go(a2);
    }

    public void aL(JSONObject jSONObject, String str) {
        if (com.android.efix.d.c(new Object[]{jSONObject, str}, this, c, false, 13631).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.app_address.b.a.a(this.i.bK(), true, null, jSONObject, null, null, str, new com.xunmeng.pinduoduo.app_address.b.c() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.4
            public static com.android.efix.a b;

            @Override // com.xunmeng.pinduoduo.app_address.b.c
            public void a(JSONObject jSONObject2, boolean z, boolean z2) {
                if (!com.android.efix.d.c(new Object[]{jSONObject2, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, b, false, 13475).f1422a && z) {
                    a.this.ay((AddressEntity) JSONFormatUtils.fromJson(jSONObject2, AddressEntity.class));
                }
            }
        });
    }

    public void aM(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13632).f1422a) {
            return;
        }
        this.i.bu(z);
    }

    public void aN(GoodsDetailTransition goodsDetailTransition, com.xunmeng.pinduoduo.sku_service.sku.a aVar, Map<String, String> map, Map<String, String> map2, boolean z) {
        if (com.android.efix.d.c(new Object[]{goodsDetailTransition, aVar, map, map2, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13633).f1422a) {
            return;
        }
        aO(goodsDetailTransition, aVar, map, map2, z, false);
    }

    public void aO(GoodsDetailTransition goodsDetailTransition, final com.xunmeng.pinduoduo.sku_service.sku.a aVar, Map<String, String> map, Map<String, String> map2, final boolean z, final boolean z2) {
        if (com.android.efix.d.c(new Object[]{goodsDetailTransition, aVar, map, map2, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, c, false, 13634).f1422a) {
            return;
        }
        aP(goodsDetailTransition, map, map2, z, z2);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.U() && aZ().aK() == null) {
            com.xunmeng.pinduoduo.sku.n.r.c("CheckoutSkuPresenterImpl", "极速付sku面板（降级为拉起普通sku面板）, errorMsgforwardProps is null");
            com.xunmeng.pinduoduo.sku.n.u.y(com.xunmeng.pinduoduo.sku.n.u.d, "forwardProps is null");
            aQ(aVar, new RuntimeException("forwardProps is null"));
            com.xunmeng.pinduoduo.sku.n.u.y(com.xunmeng.pinduoduo.sku.n.u.d, Log.getStackTraceString(new Throwable()));
        } else if (aV()) {
            J(z);
        } else {
            this.m.n(new CommonCallback<com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a>() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.5

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21652a;
                long b = 0;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: g */
                public void onResponseSuccess(int i, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar2, com.xunmeng.pinduoduo.basekit.http.c.a aVar3) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), aVar2, aVar3}, this, f21652a, false, 23219).f1422a) {
                        return;
                    }
                    if (aVar3 != null && a.this.j != null) {
                        a.this.j.m(aVar3.d());
                    }
                    super.onResponseSuccess(i, (int) aVar2, aVar3);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: h */
                public void onResponseSuccess(int i, final com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar2) {
                    String str;
                    if (com.android.efix.d.c(new Object[]{new Integer(i), aVar2}, this, f21652a, false, 13509).f1422a || !com.xunmeng.pinduoduo.util.x.a(a.this.d)) {
                        return;
                    }
                    if (z2 && !a.this.aT(aVar2)) {
                        a.this.aQ(aVar, new RuntimeException("detain data is invalid"));
                        return;
                    }
                    if (z) {
                        str = "极速付sku面板单买转团买请求morgan接口成功";
                    } else {
                        str = "极速付sku面板渲染请求morgan接口成功";
                    }
                    com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", str);
                    final boolean co = com.xunmeng.pinduoduo.sku_checkout.i.a.co();
                    if (!co) {
                        a.this.m.V(aVar2);
                        com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.d(a.this.h, a.this.h.e, aVar2);
                        com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.g(aVar2);
                        a.this.ba(true);
                    }
                    com.xunmeng.pinduoduo.sku_service.sku.a aVar3 = aVar;
                    if (aVar3 != null && aVar3.j()) {
                        return;
                    }
                    try {
                        if (z2) {
                            a.this.i.R();
                        } else {
                            a.this.i.Q();
                        }
                        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).post("CheckoutSkuPresenterImpl#singleBuyToast", new Runnable() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.5.1

                            /* renamed from: a  reason: collision with root package name */
                            public static com.android.efix.a f21653a;

                            @Override // java.lang.Runnable
                            public void run() {
                                int f;
                                int i2;
                                if (com.android.efix.d.c(new Object[0], this, f21653a, false, 13485).f1422a) {
                                    return;
                                }
                                if (co) {
                                    a.this.m.V(aVar2);
                                    com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.d(a.this.h, a.this.h.e, aVar2);
                                    com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.g(aVar2);
                                    a.this.ba(true);
                                }
                                if (com.xunmeng.pinduoduo.sku_checkout.i.a.an() && a.this.bH() && (f = com.xunmeng.pinduoduo.sku.n.s.f()) < 3) {
                                    com.xunmeng.pinduoduo.sku.n.s.g(f + 1);
                                    a aVar4 = a.this;
                                    if (com.xunmeng.pinduoduo.sku.n.t.f(a.this.e) != null) {
                                        i2 = R.string.app_sku_checkout_auto_single_buy_2_group_buy_toast;
                                    } else {
                                        i2 = R.string.app_sku_checkout_auto_single_buy_2_group_buy_toast_no_group;
                                    }
                                    aVar4.aD(ImString.getString(i2));
                                }
                            }
                        });
                        a.this.aY(aVar2);
                        a.this.aW();
                        a.this.aS();
                        a.this.aR(true);
                    } catch (Exception e) {
                        com.xunmeng.pinduoduo.sku.n.r.c("CheckoutSkuPresenterImpl", "极速付面板show失败,尝试降级到普通sku面板 Exception:" + e);
                        onFailure(e);
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: i */
                public com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a parseResponseString(String str) throws Throwable {
                    com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, f21652a, false, 13510);
                    if (c2.f1422a) {
                        return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a) c2.b;
                    }
                    Logger.logD("CheckoutSkuPresenterImpl", "[renderCheckout] " + str, "0");
                    if (a.this.j != null) {
                        a.this.j.i();
                    }
                    a.this.L(str);
                    return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a) super.parseResponseString(str);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onEndCall() {
                    if (com.android.efix.d.c(new Object[0], this, f21652a, false, 13513).f1422a) {
                        return;
                    }
                    super.onEndCall();
                    if (com.xunmeng.pinduoduo.sku_checkout.i.a.b()) {
                        com.xunmeng.pinduoduo.sku.n.u.B(a.this.p, true, System.currentTimeMillis() - this.b);
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                    String httpError2;
                    String httpError3;
                    int error_code;
                    String httpError4;
                    int error_code2;
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str}, this, f21652a, false, 13506).f1422a) {
                        return;
                    }
                    boolean z3 = z;
                    String str2 = com.pushsdk.a.d;
                    if (z3) {
                        if (!com.xunmeng.pinduoduo.util.x.a(a.this.d)) {
                            return;
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append("极速付sku面板单买转团买请求morgan接口失败（降级为采用商详数据）,httpError:");
                        if (httpError == null) {
                            httpError4 = com.pushsdk.a.d;
                        } else {
                            httpError4 = httpError.toString();
                        }
                        sb.append(httpError4);
                        com.xunmeng.pinduoduo.sku.n.r.c("CheckoutSkuPresenterImpl", sb.toString());
                        a.this.aX();
                        if (httpError == null) {
                            error_code2 = com.xunmeng.pinduoduo.sku.n.u.h;
                        } else {
                            error_code2 = httpError.getError_code();
                        }
                        if (httpError != null) {
                            str2 = httpError.toString();
                        }
                        com.xunmeng.pinduoduo.sku.n.u.z(error_code2, str2);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("极速付sku面板渲染请求morgan接口失败（降级为拉起普通sku面板）,httpError:");
                        if (httpError == null) {
                            httpError2 = com.pushsdk.a.d;
                        } else {
                            httpError2 = httpError.toString();
                        }
                        sb2.append(httpError2);
                        com.xunmeng.pinduoduo.sku.n.r.c("CheckoutSkuPresenterImpl", sb2.toString());
                        a aVar2 = a.this;
                        com.xunmeng.pinduoduo.sku_service.sku.a aVar3 = aVar;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("httpError:");
                        if (httpError == null) {
                            httpError3 = com.pushsdk.a.d;
                        } else {
                            httpError3 = httpError.toString();
                        }
                        sb3.append(httpError3);
                        aVar2.aQ(aVar3, new RuntimeException(sb3.toString()));
                        if (httpError == null) {
                            error_code = com.xunmeng.pinduoduo.sku.n.u.d;
                        } else {
                            error_code = httpError.getError_code();
                        }
                        if (httpError != null) {
                            str2 = httpError.toString();
                        }
                        com.xunmeng.pinduoduo.sku.n.u.y(error_code, str2);
                    }
                    a.this.aR(false);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    String str;
                    String str2;
                    if (com.android.efix.d.c(new Object[]{exc}, this, f21652a, false, 13511).f1422a) {
                        return;
                    }
                    super.onFailure(exc);
                    boolean z3 = z;
                    String str3 = com.pushsdk.a.d;
                    if (z3) {
                        if (!com.xunmeng.pinduoduo.util.x.a(a.this.d)) {
                            return;
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append("极速付sku面板单买转团买请求morgan接口失败（降级为采用商详数据）,Exception:");
                        if (exc != null) {
                            str2 = exc.toString();
                        } else {
                            str2 = com.pushsdk.a.d;
                        }
                        sb.append(str2);
                        com.xunmeng.pinduoduo.sku.n.r.c("CheckoutSkuPresenterImpl", sb.toString());
                        a.this.aX();
                        int i = com.xunmeng.pinduoduo.sku.n.u.h;
                        if (exc != null) {
                            str3 = exc.toString();
                        }
                        com.xunmeng.pinduoduo.sku.n.u.z(i, str3);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("极速付sku面板渲染请求morgan接口失败（降级为拉起普通sku面板）,Exception:");
                        if (exc != null) {
                            str = exc.toString();
                        } else {
                            str = com.pushsdk.a.d;
                        }
                        sb2.append(str);
                        com.xunmeng.pinduoduo.sku.n.r.c("CheckoutSkuPresenterImpl", sb2.toString());
                        a.this.aQ(aVar, exc);
                        int i2 = com.xunmeng.pinduoduo.sku.n.u.d;
                        if (exc != null) {
                            str3 = exc.toString();
                        }
                        com.xunmeng.pinduoduo.sku.n.u.y(i2, str3);
                    }
                    a.this.aR(false);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onPreCall() {
                    if (com.android.efix.d.c(new Object[0], this, f21652a, false, 13512).f1422a) {
                        return;
                    }
                    super.onPreCall();
                    a.cD(a.this);
                    this.b = System.currentTimeMillis();
                }
            });
        }
    }

    public void aP(GoodsDetailTransition goodsDetailTransition, Map<String, String> map, Map<String, String> map2, boolean z, boolean z2) {
        int i;
        if (com.android.efix.d.c(new Object[]{goodsDetailTransition, map, map2, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, c, false, 13635).f1422a) {
            return;
        }
        if (!z) {
            goodsDetailTransition = dr(goodsDetailTransition);
        }
        cP();
        if (z) {
            bI(false);
        } else if (com.xunmeng.pinduoduo.sku_checkout.i.a.an()) {
            if (goodsDetailTransition.isSingle()) {
                com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "单买自动转拼团");
                dq(goodsDetailTransition, com.xunmeng.pinduoduo.sku.n.t.f(this.e), false);
                bI(true);
            } else {
                bI(false);
            }
        } else {
            bI(false);
        }
        this.h.b = true;
        this.h.j(this.e, goodsDetailTransition, map);
        dp(z);
        if (com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.c(this.h.e, ad(z), map2, com.xunmeng.pinduoduo.sku.n.t.d(this.e), z)) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.a(this.h.e.aN());
        }
        if (z) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar = this.h.e;
            if (this.h.y() == null) {
                i = 1017;
            } else {
                i = 1016;
            }
            bVar.aO(i);
        }
    }

    public void aQ(com.xunmeng.pinduoduo.sku_service.sku.a aVar, Exception exc) {
        if (com.android.efix.d.c(new Object[]{aVar, exc}, this, c, false, 13636).f1422a) {
            return;
        }
        if (bH()) {
            dq(this.h.g, com.xunmeng.pinduoduo.sku.n.t.f(this.e), true);
            bI(false);
        }
        if (aVar != null) {
            aVar.i(exc);
        }
    }

    public void aR(boolean z) {
        int i;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13638).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b aZ = aZ();
        if (z) {
            i = -1;
        } else {
            i = aZ().R;
        }
        aZ.Q = i;
    }

    public void aS() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar;
        if (!com.android.efix.d.c(new Object[0], this, c, false, 13639).f1422a && (aVar = aZ().B) != null && aVar.g) {
            aVar.g = false;
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Checkout, "CheckoutSkuPresenterImpl#autoClickOldForNew", new Runnable() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.6

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21654a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f21654a, false, 13481).f1422a) {
                        return;
                    }
                    a.this.i.aO();
                }
            }, 200L);
        }
    }

    public boolean aT(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{aVar}, this, c, false, 13640);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        JsonElement jsonElement = (JsonElement) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(q.f21699a).j(null);
        return (jsonElement == null || jsonElement.isJsonNull()) ? false : true;
    }

    public boolean aU(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{aVar}, this, c, false, 13642);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aV() && com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ao(aVar) == null;
    }

    public boolean aV() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13643);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aZ()).h(r.f21700a).j(null);
        if (aVar != null && aVar.h()) {
            return aVar.h();
        }
        return false;
    }

    public void aW() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13645).f1422a || !com.xunmeng.pinduoduo.sku_checkout.i.a.f()) {
            return;
        }
        long j = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.j(aZ().m);
        if (j <= 0 || com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.n(aZ().m) == 7) {
            Map<String, String> C = com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.C(aZ());
            com.xunmeng.pinduoduo.aop_defensor.l.I(C, "goods_price", String.valueOf(j));
            com.xunmeng.pinduoduo.aop_defensor.l.I(C, "from", "sku_checkout");
            ITracker.error().e(30025).d(80000).f("免费商品或0元商品").c(bq()).g(C).l();
        }
    }

    public void aX() {
        com.xunmeng.pinduoduo.checkout_core.data.e eVar;
        if (com.android.efix.d.c(new Object[0], this, c, false, 13647).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar = this.h.e;
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = bVar.m;
        if (aVar != null && (eVar = aVar.m) != null) {
            eVar.f13182a = this.h.ak();
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.f(this.h, true);
        this.m.V(aVar);
        if (aVar != null) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.d(this.h, bVar, aVar);
        }
        ba(false);
        this.i.Q();
    }

    public void aY(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        if (!com.android.efix.d.c(new Object[]{aVar}, this, c, false, 13650).f1422a && aVar != null && !TextUtils.isEmpty(aVar.j)) {
            aD(aVar.j);
            Logger.logW(com.pushsdk.a.d, "\u0005\u000752b\u0005\u0007%s", "0", aVar.j);
        }
    }

    public String ab() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13593);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku.n.t.k(this.e)).h(f.f21688a).h(g.f21689a).h(h.f21690a).j(null);
    }

    public void ac() {
        GoodsResponse a2;
        GroupEntity j;
        String goods_id;
        if (com.android.efix.d.c(new Object[0], this, c, false, 13596).f1422a || (a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e)) == null || (j = this.e.j(this.h.d)) == null) {
            return;
        }
        if (cn()) {
            goods_id = aZ().d;
        } else {
            goods_id = a2.getGoods_id();
        }
        int i = (int) this.h.c;
        if (i <= 0) {
            aD(ImString.get(R.string.app_sku_checkout_goods_empty_error));
        } else {
            di(dh(this.h.y()), j, goods_id, i);
        }
    }

    public ForwardProps ad(boolean z) {
        GroupEntity j;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13597);
        if (c2.f1422a) {
            return (ForwardProps) c2.b;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e);
        String str = null;
        if (a2 == null || (j = this.e.j(this.h.d)) == null) {
            return null;
        }
        int i = (int) this.h.c;
        if (i <= 0) {
            aD(ImString.get(R.string.app_sku_checkout_goods_empty_error));
            return null;
        }
        SkuEntity y = this.h.y();
        x(y);
        if (y == null) {
            y = this.h.G();
        }
        if (y == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000750g", "0");
            return null;
        }
        Uri.Builder appendQueryParameter = new Uri.Builder().path("order_checkout.html").appendQueryParameter("sku_id", y.getSku_id()).appendQueryParameter("group_id", j.getGroup_id()).appendQueryParameter("goods_id", a2.getGoods_id()).appendQueryParameter("goods_number", String.valueOf(i)).appendQueryParameter("ts", String.valueOf(Calendar.getInstance().getTimeInMillis()));
        com.xunmeng.pinduoduo.interfaces.c cVar = this.f;
        if (cVar != null && !TextUtils.isEmpty(cVar.getGroupOrderId())) {
            appendQueryParameter.appendQueryParameter("group_order_id", this.f.getGroupOrderId());
        }
        if (!TextUtils.isEmpty(this.cG)) {
            appendQueryParameter.appendQueryParameter("source_channel", this.cG);
            str = this.cG;
        }
        Postcard s = this.e.s();
        if (s != null) {
            Map<String, String> passMap = s.getPassMap();
            if (passMap != null && passMap.containsKey("source_channel")) {
                str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(passMap, "source_channel");
            }
            String page_from = s.getPage_from();
            if (!TextUtils.isEmpty(page_from)) {
                appendQueryParameter.appendQueryParameter("page_from", page_from);
            }
        }
        appendQueryParameter.appendQueryParameter("sku_checkout_source_channel", str);
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar = aZ().B;
        if (z && aVar != null && aVar.h()) {
            appendQueryParameter.appendQueryParameter("sku_checkout_source_channel", "41");
        }
        boolean cd = com.xunmeng.pinduoduo.sku_checkout.i.a.cd();
        if (cd) {
            String detailToOrderUrl = a2.getDetailToOrderUrl();
            if (!TextUtils.isEmpty(detailToOrderUrl)) {
                Uri a3 = com.xunmeng.pinduoduo.aop_defensor.r.a(detailToOrderUrl);
                if (!TextUtils.isEmpty(a3.getQuery())) {
                    for (String str2 : a3.getQueryParameterNames()) {
                        if (!TextUtils.isEmpty(str2)) {
                            appendQueryParameter.appendQueryParameter(str2, com.xunmeng.pinduoduo.aop_defensor.q.a(a3, str2));
                        }
                    }
                }
            }
        }
        com.xunmeng.pinduoduo.interfaces.c cVar2 = this.f;
        if (cVar2 != null && cVar2.getOcMap() != null && !this.f.getOcMap().isEmpty()) {
            for (Map.Entry<String, String> entry : this.f.getOcMap().entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    appendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
                }
            }
        }
        Map<String, String> map = this.cE;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry2 : this.cE.entrySet()) {
                if (!TextUtils.isEmpty(entry2.getKey()) && !TextUtils.isEmpty(entry2.getValue())) {
                    appendQueryParameter.appendQueryParameter(entry2.getKey(), entry2.getValue());
                }
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.h(this.cE, "group_type_v2") != null) {
                appendQueryParameter.appendQueryParameter("group_type", GalerieService.APPID_C);
            }
        }
        if (!cd) {
            String detailToOrderUrl2 = a2.getDetailToOrderUrl();
            if (!TextUtils.isEmpty(detailToOrderUrl2)) {
                Uri a4 = com.xunmeng.pinduoduo.aop_defensor.r.a(detailToOrderUrl2);
                if (!TextUtils.isEmpty(a4.getQuery())) {
                    for (String str3 : a4.getQueryParameterNames()) {
                        if (!TextUtils.isEmpty(str3)) {
                            appendQueryParameter.appendQueryParameter(str3, com.xunmeng.pinduoduo.aop_defensor.q.a(a4, str3));
                        }
                    }
                }
            }
        }
        return new ForwardProps(appendQueryParameter.toString());
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void ae(Boolean bool, boolean z, SkuItem... skuItemArr) {
        String str;
        if (com.android.efix.d.c(new Object[]{bool, new Byte(z ? (byte) 1 : (byte) 0), skuItemArr}, this, c, false, 13556).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.ak() && bD()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074YH", "0");
            return;
        }
        cS(bool, skuItemArr);
        cR();
        SkuEntity y = this.h.y();
        if (this.i != null) {
            dg();
        }
        boolean x = x(y);
        if (x) {
            str = "用户更新了选中的sku";
        } else {
            str = "用户未更新选中的sku";
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", str);
        if (x) {
            this.h.Z();
        }
        cQ();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String af(SkuItem skuItem) {
        List<SpecsEntity> specs;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{skuItem}, this, c, false, 13586);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (skuItem == null) {
            return null;
        }
        SkuEntity y = this.h.y();
        if (y != null && (specs = y.getSpecs()) != null && !specs.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
            while (V.hasNext()) {
                SpecsEntity specsEntity = (SpecsEntity) V.next();
                if (specsEntity != null && TextUtils.equals(specsEntity.getKey(), skuItem.key) && TextUtils.equals(skuItem.desc, specsEntity.getValue())) {
                    return y.getThumb_url();
                }
            }
        }
        SkuEntity C = this.h.C(com.xunmeng.pinduoduo.arch.config.internal.util.b.a(skuItem.key, skuItem).c(), false);
        if (C == null) {
            return null;
        }
        return C.getThumb_url();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String l;
        if (com.android.efix.d.c(new Object[]{editable}, this, c, false, 13602).f1422a) {
            return;
        }
        if (editable == null) {
            l = null;
        } else {
            l = com.xunmeng.pinduoduo.aop_defensor.l.l(editable.toString());
        }
        this.g = l;
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String ag(SkuItem skuItem) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{skuItem}, this, c, false, 13587);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.h.x());
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, skuItem.key, skuItem);
        SkuEntity C = this.h.C(linkedHashMap, false);
        if (C != null) {
            return C.getThumb_url();
        }
        return null;
    }

    public void aj() {
        a.InterfaceC0876a interfaceC0876a;
        if (!com.android.efix.d.c(new Object[0], this, c, false, 13601).f1422a && (interfaceC0876a = this.i) != null) {
            interfaceC0876a.aV();
        }
    }

    public SkuEntity ak() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13603);
        if (c2.f1422a) {
            return (SkuEntity) c2.b;
        }
        SkuEntity y = this.h.y();
        if (y == null) {
            return this.h.I();
        }
        return y;
    }

    public String an() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13604);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        return a2.getGoods_name();
    }

    public String ao() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13607);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return com.xunmeng.pinduoduo.sku.n.k.g(this.e);
    }

    public void ap(LinkedList<Pair<String, String>> linkedList) {
        if (com.android.efix.d.c(new Object[]{linkedList}, this, c, false, 13608).f1422a) {
            return;
        }
        this.h.w(linkedList);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String aq() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13605);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (cn()) {
            return aZ().d;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        return a2.getGoods_id();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String ar() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13606);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.at()) {
            return com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.q(aZ().m);
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        return a2.getMall_id();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String as() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13803);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return com.xunmeng.pinduoduo.sku.l.b.a(this);
    }

    public void au() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13610).f1422a) {
            return;
        }
        OnResultFragment a2 = com.xunmeng.pinduoduo.checkout_core.startforresult.a.a(this.d);
        if (a2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000750U", "0");
            return;
        }
        a2.a(10021, this);
        ((IContactsService) Router.build("contacts_service").getModuleService(IContactsService.class)).selectContact(a2, this);
    }

    public boolean av() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13611);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return this.m.p();
    }

    public void aw(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, c, false, 13616).f1422a) {
            return;
        }
        AddressEntity addressEntity = new AddressEntity();
        addressEntity.setAddress_id(str);
        addressEntity.setAddressSnapshotId(str2);
        ay(addressEntity);
    }

    public void ax() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13617).f1422a) {
            return;
        }
        aZ().aO(1030);
        this.m.Q(com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.j(this.h.e, this.h), false);
    }

    public void ay(AddressEntity addressEntity) {
        String str;
        int i;
        if (com.android.efix.d.c(new Object[]{addressEntity}, this, c, false, 13618).f1422a) {
            return;
        }
        String h = com.xunmeng.pinduoduo.sku_checkout.checkout.b.a.h(this.h.e);
        if (addressEntity != null) {
            str = addressEntity.getAddressSnapshotId();
        } else {
            str = null;
        }
        boolean isEmpty = TextUtils.isEmpty(h);
        String str2 = com.pushsdk.a.d;
        if (!isEmpty && !TextUtils.isEmpty(str) && TextUtils.equals(h, str)) {
            StringBuilder sb = new StringBuilder();
            sb.append("地址未变化，不用刷新,当前address_id:");
            if (addressEntity != null) {
                str2 = addressEntity.getAddress_id();
            }
            sb.append(str2);
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", sb.toString());
        } else if (aC()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("创单后更新地址刷新,当前address_id:");
            if (addressEntity != null) {
                str2 = addressEntity.getAddress_id();
            }
            sb2.append(str2);
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", sb2.toString());
            m27do(addressEntity);
        } else {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar = this.h.e;
            if (this.h.y() == null) {
                i = 1007;
            } else {
                i = 1006;
            }
            bVar.aO(i);
            com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b l = com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.l(this.h.e, addressEntity, this.h);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("创单前更新地址刷新,当前address_id:");
            if (addressEntity != null) {
                str2 = addressEntity.getAddress_id();
            }
            sb3.append(str2);
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", sb3.toString());
            this.m.Q(l, false);
        }
    }

    public void az(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.checkout_core.data.f.a aVar) {
        int i;
        if (!com.android.efix.d.c(new Object[]{bVar, aVar}, this, c, false, 13619).f1422a && aVar != null) {
            Object obj = aVar.c;
            String str = aVar.f13184a;
            if (obj != null && !TextUtils.isEmpty(str)) {
                cy.j(bVar, obj);
                cy.i(bVar, str);
                cy.k(bVar, str);
                com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "更新商品服务,选中的服务为:" + str);
                this.i.bq(bVar.u);
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar2 = this.h.e;
                if (this.h.y() == null) {
                    i = BotMessageConstants.LOGIN_CODE_GOODS_CODE;
                } else {
                    i = BotMessageConstants.LOGIN_CODE_FAVORITE;
                }
                bVar2.aO(i);
                this.m.Q(com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.j(this.h.e, this.h), false);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.startforresult.a.InterfaceC0568a
    public void b(int i, int i2, Intent intent) {
        String str;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, c, false, 13612).f1422a) {
            return;
        }
        AddressEntity addressEntity = null;
        if (i != 1) {
            if (i != 1010) {
                if (i == 10021 && i2 == -1 && intent != null) {
                    dm(intent);
                }
            } else if (i2 == -1 && intent != null && 1 == com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "address_gift_status", 0)) {
                dk();
            } else if (i2 == -1 && intent != null) {
                int b = com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "fromFlag", -1);
                if (b != 0) {
                    if (b == 1) {
                        if (com.xunmeng.pinduoduo.aop_defensor.j.n(intent) != null) {
                            addressEntity = (AddressEntity) com.xunmeng.pinduoduo.aop_defensor.j.n(intent).get("result");
                        }
                        if (com.xunmeng.pinduoduo.aop_defensor.j.n(intent) != null) {
                            str = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "address_snapshot_id");
                        } else {
                            str = com.pushsdk.a.d;
                        }
                        if (!TextUtils.isEmpty(str) && addressEntity != null) {
                            addressEntity.setAddressSnapshotId(str);
                        }
                        ay(addressEntity);
                        return;
                    }
                    return;
                }
                if (com.xunmeng.pinduoduo.aop_defensor.j.n(intent) != null) {
                    addressEntity = (AddressEntity) com.xunmeng.pinduoduo.aop_defensor.j.n(intent).get("result");
                }
                ay(addressEntity);
            }
        } else if (i2 == -1 && intent != null && 1 == com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "address_gift_status", 0)) {
            dk();
        } else if (i2 == -1 && intent != null) {
            String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "select_address");
            if (!TextUtils.isEmpty(f) && com.xunmeng.pinduoduo.aop_defensor.l.R("select_address", f)) {
                Serializable i3 = com.xunmeng.pinduoduo.aop_defensor.j.i(intent, "result");
                if (i3 instanceof AddressEntity) {
                    ay((AddressEntity) i3);
                }
            }
        } else if (i2 == 0 && intent != null) {
            Serializable i4 = com.xunmeng.pinduoduo.aop_defensor.j.i(intent, "result");
            if (i4 == null) {
                ay(null);
            } else if (i4 instanceof AddressEntity) {
                ay((AddressEntity) i4);
            }
        }
    }

    public void bA() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13701).f1422a) {
            return;
        }
        this.i.bV();
    }

    public boolean bB() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13702);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        PayMethod g = com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.g(aZ());
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.a aVar = aZ().A;
        if (g != null && g.type == 14) {
            com.xunmeng.pinduoduo.checkout_core.data.pay.d dVar = (com.xunmeng.pinduoduo.checkout_core.data.pay.d) g.getExtra("pay_method_credit_card");
            if (dVar != null && dVar.c != null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u000753e", "0");
                return aVar != null && TextUtils.isEmpty(aVar.f13213a);
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u000753I", "0");
        }
        return false;
    }

    public boolean bC() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13703);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("1", cg("keepCurrentPage"));
    }

    public boolean bD() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13704);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return this.m.ar();
    }

    public Map<String, SkuItem> bE() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13705);
        if (c2.f1422a) {
            return (Map) c2.b;
        }
        return this.h.x();
    }

    public void bF() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13706).f1422a) {
            return;
        }
        this.i.dismiss();
    }

    public boolean bH() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13707);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aZ().P;
    }

    public void bI(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13708).f1422a) {
            return;
        }
        aZ().P = z;
    }

    public SkuEntity bJ() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13709);
        if (c2.f1422a) {
            return (SkuEntity) c2.b;
        }
        return this.h.y();
    }

    public void bK(String str) {
        a.InterfaceC0876a interfaceC0876a;
        if (!com.android.efix.d.c(new Object[]{str}, this, c, false, 13710).f1422a && (interfaceC0876a = this.i) != null) {
            interfaceC0876a.bi(str);
        }
    }

    public void bL(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        a.InterfaceC0876a interfaceC0876a;
        if (!com.android.efix.d.c(new Object[]{bVar}, this, c, false, 13712).f1422a && (interfaceC0876a = this.i) != null) {
            interfaceC0876a.bj(bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aC(aZ()), com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aD(aZ()));
        }
    }

    public String bM() {
        a.C0860a c0860a;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13714);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar = aZ().B;
        if (aVar == null || aVar.h() || (c0860a = aVar.b) == null) {
            return null;
        }
        return c0860a.c;
    }

    public boolean bN() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13716);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar = aZ().B;
        if (aVar == null) {
            return false;
        }
        a.C0860a c0860a = aVar.b;
        if (c0860a == null) {
            a.InterfaceC0876a interfaceC0876a = this.i;
            interfaceC0876a.bv(ImString.get(R.string.app_sku_checkout_selection_text_selecting) + aVar.f21405a.f20982a);
            this.i.be();
            return true;
        }
        String str = c0860a.d;
        if (this.h.y() != null && str != null && !TextUtils.isEmpty(str)) {
            aVar.f = str;
            if (!aVar.h()) {
                EventTrackSafetyUtils.with(bq()).pageElSn(4259117).click().append("type", 2).track();
                bP(true);
                return true;
            }
        }
        return false;
    }

    public boolean bO() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13718);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar = aZ().C;
        if (aVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000754d", "0");
            return false;
        }
        Logger.logI("CheckoutSkuPresenterImpl", "[isChooseLiteContract] promotionPurchaseType:" + aVar.f13210a + " liteContractCode:" + aVar.b, "0");
        return aVar.f13210a > 0 && TextUtils.isEmpty(aVar.b);
    }

    public void bP(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13719).f1422a) {
            return;
        }
        SkuEntity y = this.h.y();
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar = aZ().B;
        if (y != null && aVar != null) {
            ds(aVar, y, z);
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000754I", "0");
        }
    }

    public void bQ(Activity activity, SkuEntity skuEntity, com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar) {
        if (com.android.efix.d.c(new Object[]{activity, skuEntity, aVar}, this, c, false, 13726).f1422a) {
            return;
        }
        String str = aVar.f;
        JSONObject jSONObject = new JSONObject();
        GoodVO goodVO = (GoodVO) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.c(this.h.e.m)).j(null);
        com.xunmeng.pinduoduo.checkout_core.data.b bVar = (com.xunmeng.pinduoduo.checkout_core.data.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.d(this.h.e.m)).j(null);
        String ar = ar();
        String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(goodVO).h(x.f21706a).j(null);
        try {
            jSONObject.put("mall_id", ar);
            jSONObject.put("goods_id", str2);
            jSONObject.put("sku_id", skuEntity.getSku_id());
            jSONObject.put("record_id", aVar.c);
            jSONObject.put("height", String.valueOf(ScreenUtil.px2dip(this.i.bF())));
            if (bVar != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("province_id", bVar.l);
                jSONObject2.put("city_id", bVar.m);
                jSONObject2.put("district_id", bVar.n);
                jSONObject2.put("address_id", bVar.f13174a);
                jSONObject.put("address_info", jSONObject2);
            }
            if (goodVO != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("cat_id", goodVO.getCategoryId());
                jSONObject3.put("cat_id1", goodVO.getCategoryId1());
                jSONObject3.put("cat_id2", goodVO.getCategoryId2());
                jSONObject3.put("cat_id3", goodVO.getCategoryId3());
                jSONObject3.put("cat_id4", goodVO.getCategoryId4());
                jSONObject.put("cat_info", jSONObject3);
            }
        } catch (JSONException e) {
            Logger.e("CheckoutSkuPresenterImpl", e);
        }
        com.xunmeng.pinduoduo.popup.j.w().b(str).c("old_device_evaluate_popup").e(jSONObject).k(false).l().r(new com.xunmeng.pinduoduo.popup.highlayer.a.a() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.11
            public static com.android.efix.a b;

            @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
            public void a(JSONObject jSONObject4) {
                if (com.android.efix.d.c(new Object[]{jSONObject4}, this, b, false, 13493).f1422a) {
                    return;
                }
                if (jSONObject4 == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074Y5", "0");
                    return;
                }
                Logger.logI("CheckoutSkuPresenterImpl", jSONObject4.toString(), "0");
                String optString = jSONObject4.optString("record_id", com.pushsdk.a.d);
                if (!TextUtils.isEmpty(optString)) {
                    a.this.bR(optString);
                }
            }
        }).s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.10

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21647a;

            @Override // com.xunmeng.pinduoduo.popup.highlayer.e
            public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar2, int i, String str3) {
                if (com.android.efix.d.c(new Object[]{aVar2, new Integer(i), str3}, this, f21647a, false, 13488).f1422a) {
                    return;
                }
                super.b(aVar2, i, str3);
            }

            @Override // com.xunmeng.pinduoduo.popup.highlayer.e
            public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar2, PopupState popupState, PopupState popupState2) {
                if (com.android.efix.d.c(new Object[]{aVar2, popupState, popupState2}, this, f21647a, false, 13492).f1422a) {
                    return;
                }
                super.e(aVar2, popupState, popupState2);
            }
        }).z(activity.getApplication());
    }

    public void bR(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, c, false, 13730).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar = aZ().B;
        if (aVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000756s", "0");
            return;
        }
        if (!aVar.h()) {
            EventTrackSafetyUtils.with(bq()).pageElSn(5960463).impr().track();
        }
        aVar.c = str;
        this.i.bH();
        J(false);
    }

    public void bS(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, c, false, 13741).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.d.d dVar = this.h;
        if (dVar != null && dVar.y() != null) {
            this.i.bj(bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aC(aZ()), com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aD(aZ()));
        } else {
            this.i.bi(com.xunmeng.pinduoduo.sku_checkout.i.d.a(aZ()));
        }
    }

    public void bT(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        com.xunmeng.pinduoduo.sku_checkout.d.d dVar;
        if (com.android.efix.d.c(new Object[]{bVar}, this, c, false, 13744).f1422a || (dVar = this.h) == null) {
            return;
        }
        if (dVar.y() != null) {
            this.i.bj(bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aC(aZ()), com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aD(aZ()));
        } else {
            this.i.bi(com.xunmeng.pinduoduo.sku_checkout.i.d.a(aZ()));
        }
    }

    public void bU(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, c, false, 13747).f1422a) {
            return;
        }
        this.i.bi(str);
    }

    public void bV(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13749).f1422a) {
            return;
        }
        this.i.cr(z);
    }

    public void bW() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13750).f1422a) {
            return;
        }
        this.i.cs();
    }

    public void bX(com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, c, false, 13752).f1422a) {
            return;
        }
        this.i.bG(aVar);
    }

    public void bY(long j, SkuItem[] skuItemArr) {
        if (com.android.efix.d.c(new Object[]{new Long(j), skuItemArr}, this, c, false, 13754).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "sku面板选择后刷新");
        this.h.L(j);
        aZ().aO(1009);
        cR();
        cS(true, skuItemArr);
        cQ();
        SkuEntity y = this.h.y();
        if (y == null) {
            bn();
            return;
        }
        aZ().e = y.getSku_id();
        aZ().d = y.getGoods_id();
        H();
    }

    public void bZ(RepayWindow repayWindow) {
        if (com.android.efix.d.c(new Object[]{repayWindow}, this, c, false, 13756).f1422a) {
            return;
        }
        if (this.cN == null) {
            this.cN = new com.xunmeng.pinduoduo.checkout_core.a.b.b();
        }
        String al = aZ().al();
        if (al == null) {
            return;
        }
        this.cN.a(dw(), al, new b.a() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.12
            public static com.android.efix.a f;

            @Override // com.xunmeng.pinduoduo.checkout_core.a.b.b.a
            public boolean a() {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13494);
                if (c2.f1422a) {
                    return ((Boolean) c2.b).booleanValue();
                }
                return a.this.i.bL();
            }

            @Override // com.xunmeng.pinduoduo.checkout_core.a.b.b.a
            public long b() {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13497);
                if (c2.f1422a) {
                    return ((Long) c2.b).longValue();
                }
                return a.this.i.bI();
            }

            @Override // com.xunmeng.pinduoduo.checkout_core.a.b.b.a
            public void c(int i, com.xunmeng.pinduoduo.checkout_core.data.pay.j jVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), jVar}, this, f, false, 23218).f1422a) {
                    return;
                }
                if (i > 0) {
                    a.this.ca(i, jVar);
                } else {
                    a.this.av();
                }
            }

            @Override // com.xunmeng.pinduoduo.checkout_core.a.b.b.a
            public void d() {
                if (com.android.efix.d.c(new Object[0], this, f, false, 13501).f1422a) {
                    return;
                }
                a.this.i.bJ();
            }

            @Override // com.xunmeng.pinduoduo.checkout_core.a.b.b.a
            public Activity e() {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13503);
                if (c2.f1422a) {
                    return (Activity) c2.b;
                }
                return a.this.i.bK();
            }
        });
    }

    public void ba(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13653).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "更新极速付sku面板界面（成sku）,是否为首次渲染：" + z);
        this.i.cs();
        this.i.ab(this.h.e);
        this.i.U(this.h.e, this.h.y(), z);
        this.i.aw(W(false, false), W(false, true));
        this.i.av(aZ().R);
        this.i.at();
        this.i.aC();
        this.i.V(aZ());
        this.i.bl(aZ());
        this.i.aK();
        this.i.aL();
        if (cn()) {
            this.i.ax(T(), A());
            if (this.h.y() == null) {
                this.i.aZ(false);
            }
        }
        this.i.cv(false);
    }

    public void bb(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, c, false, 13656).f1422a) {
            return;
        }
        this.i.au(i);
        this.i.aC();
    }

    public void bc() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13658).f1422a) {
            return;
        }
        this.i.dismiss();
        this.i.cd();
    }

    public void bd(com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a aVar, com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar, String str) {
        if (com.android.efix.d.c(new Object[]{aVar, bVar, str}, this, c, false, 13660).f1422a) {
            return;
        }
        if (aVar != null) {
            aVar.b = true;
        }
        if (aZ().aT()) {
            br.c(null, aq(), str, com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.av(bVar.b), null, bVar.e, br.a(), this.m.X(), new com.xunmeng.pinduoduo.sku_checkout.entity.t(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.g.s

                /* renamed from: a  reason: collision with root package name */
                private final a f21701a;

                @Override // com.xunmeng.pinduoduo.sku_checkout.entity.t
                public void e(boolean z, JsonElement jsonElement, JsonElement jsonElement2, String str2, int i, String str3) {
                    this.f21701a.cA(z, jsonElement, jsonElement2, str2, i, str3);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21701a = this;
                }
            }, aZ().aI(), true);
        } else {
            this.cL.f(bVar);
        }
    }

    public void be(com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar, com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar2) {
        String str;
        JsonElement jsonElement;
        if (com.android.efix.d.c(new Object[]{bVar, bVar2}, this, c, false, 13662).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.util.aa.b(1000L)) {
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "自动领取月卡券 快速点击 返回");
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "自动领取月卡券");
        String str2 = null;
        if (bVar != null) {
            JsonElement av = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.av(bVar.b);
            str = bVar.e;
            jsonElement = av;
        } else {
            str = null;
            jsonElement = null;
        }
        if (bVar2 != null) {
            str2 = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.al(bVar2.b);
            if (TextUtils.isEmpty(str)) {
                str = bVar2.e;
            }
        }
        br.c(bVar2, aq(), str2, jsonElement, null, str, br.a(), this.m.X(), new com.xunmeng.pinduoduo.sku_checkout.entity.t(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.g.t

            /* renamed from: a  reason: collision with root package name */
            private final a f21702a;

            @Override // com.xunmeng.pinduoduo.sku_checkout.entity.t
            public void e(boolean z, JsonElement jsonElement2, JsonElement jsonElement3, String str3, int i, String str4) {
                this.f21702a.cz(z, jsonElement2, jsonElement3, str3, i, str4);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21702a = this;
            }
        }, aZ().aI(), true);
    }

    public void bf() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13665).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "成功领取店铺关注券刷新");
        N(false, true);
    }

    public void bg() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13667).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "领取最佳优惠刷新");
        N(false, true);
    }

    public PageStack bh() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13669);
        if (c2.f1422a) {
            return (PageStack) c2.b;
        }
        return this.i.T();
    }

    public void bi(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, c, false, 13671).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.i.L();
        } else {
            this.i.M(str);
        }
    }

    public void bj(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13673).f1422a) {
            return;
        }
        this.i.N();
    }

    public void bk() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13675).f1422a) {
            return;
        }
        bj(true);
    }

    public boolean bm() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13681);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (this.h.y() == null) {
            this.i.bv(S(true));
            return true;
        }
        return false;
    }

    public void bn() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13683).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "更新极速付sku面板界面(未成sku)");
        this.i.aw(W(false, false), W(false, true));
        this.i.aW(bG());
        this.i.bo(this.h.e.p, this.h.e, false);
        this.i.bq(this.h.e.u);
        this.i.bs(this.h.e.v);
        this.i.bt(this.h.e.w);
        this.i.aZ(false);
        this.i.bi(com.xunmeng.pinduoduo.sku_checkout.i.d.a(aZ()));
        this.i.at();
        this.i.ba();
        this.i.Y();
        this.i.X();
        this.i.V(this.h.e);
        this.i.aK();
        this.i.aL();
        this.i.cv(false);
    }

    public void bo(String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, c, false, 13684).f1422a) {
            return;
        }
        if (z3) {
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "关闭海外实名验证弹框刷新");
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.g gVar = aZ().y;
            if (gVar == null) {
                return;
            }
            gVar.f21272a = str;
            gVar.c = str3;
            gVar.b = str2;
            ba(false);
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.b bVar = aZ().x;
        if (bVar == null) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.e eVar = bVar.f21267a;
        eVar.f21270a = str;
        eVar.b = str2;
        eVar.j = str3;
        eVar.k = z;
        eVar.c = eVar.f21270a + "，" + eVar.b;
        if (!z2 && com.xunmeng.pinduoduo.sku_checkout.i.a.bw()) {
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "关闭实名验证弹框刷新");
            aZ().aO(1028);
            I(false);
            return;
        }
        ba(false);
    }

    public String bp() {
        String str;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13686);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (cn()) {
            if (bJ() != null) {
                str = bJ().getPreviewShareLink();
            } else {
                str = com.pushsdk.a.d;
            }
            if (TextUtils.isEmpty(str)) {
                return com.pushsdk.a.d;
            }
            return str;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.e);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        return a2.getPreviewShareLink();
    }

    public Context bq() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13688);
        if (c2.f1422a) {
            return (Context) c2.b;
        }
        return this.i.aX();
    }

    public void br(CombineGroup combineGroup, boolean z) {
        if (com.android.efix.d.c(new Object[]{combineGroup, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13690).f1422a) {
            return;
        }
        dq(this.h.g, combineGroup, z);
        aN(this.h.g, null, null, null, true);
    }

    public void bs(PayResult payResult) {
        if (com.android.efix.d.c(new Object[]{payResult}, this, c, false, 13694).f1422a) {
            return;
        }
        this.i.cc(payResult);
    }

    public void bt() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13695).f1422a) {
            return;
        }
        this.m.D();
    }

    public void bu(boolean z, String str) {
        int i;
        int i2;
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str}, this, c, false, 13697).f1422a) {
            return;
        }
        if (bJ() != null) {
            z2 = true;
        }
        if (z) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.b aZ = aZ();
            if (z2) {
                i2 = 1014;
            } else {
                i2 = 1015;
            }
            aZ.aO(i2);
        } else {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.b aZ2 = aZ();
            if (z2) {
                i = 1010;
            } else {
                i = BotMessageConstants.LOGIN_CODE_COUPON;
            }
            aZ2.aO(i);
        }
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.a aVar = aZ().A;
        if (aVar == null) {
            aVar = new com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.a();
            aZ().A = aVar;
        }
        if (z) {
            aVar.b = str;
        } else {
            aVar.f13213a = str;
        }
        if (aC()) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.z(aVar, true);
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "更新信用卡分期刷新");
        N(true, true);
    }

    public void bv(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar) {
        if (com.android.efix.d.c(new Object[]{cVar}, this, c, false, 13698).f1422a) {
            return;
        }
        this.i.cg(cVar);
    }

    public void bw(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar) {
        if (com.android.efix.d.c(new Object[]{cVar}, this, c, false, 13699).f1422a) {
            return;
        }
        this.i.cf(cVar);
    }

    public void bx(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar) {
        if (com.android.efix.d.c(new Object[]{cVar}, this, c, false, 13700).f1422a) {
            return;
        }
        this.i.ce(cVar);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.a.b
    public void by(boolean z, a.C0860a c0860a) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), c0860a}, this, c, false, 13554).f1422a) {
            return;
        }
        this.h.k(z, c0860a);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.a.a
    public void bz(boolean z, com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.a aVar) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), aVar}, this, c, false, 13555).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar2 = aZ().C;
        if (z && aVar2 != null && aVar != null) {
            aVar2.f13210a = aVar.b;
        }
        aZ().aO(1019);
        H();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cB(String str, SkuEntity skuEntity, View view) {
        dj(str, null, skuEntity);
    }

    public void ca(int i, com.xunmeng.pinduoduo.checkout_core.data.pay.j jVar) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), jVar}, this, c, false, 23281).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b D = com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.D(aZ(), i);
        String str = com.pushsdk.a.d;
        if (D != null && !D.b.isBanned) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.x(aZ(), D, false);
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u0007570", "0");
        }
        OrderResponse orderResponse = aZ().o;
        if (orderResponse != null) {
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b C = com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.C(com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.s(jVar, null), i);
            HashMap hashMap = new HashMap(2);
            if (jVar != null) {
                str = jVar.b;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "payTicket", str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sign_scene", "32");
            this.i.cb();
            this.m.F(orderResponse, hashMap, C);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u0007571", "0");
    }

    public void cb() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13759).f1422a) {
            return;
        }
        this.m.aq();
    }

    public void cc() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13760).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.a aVar = aZ().r;
        if (aVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000757z", "0");
            return;
        }
        com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar = aVar.e;
        com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar2 = aVar.f;
        if (!dx(bVar)) {
            ce(bVar, bVar2);
        }
    }

    public void cd(String str, String str2, boolean z, boolean z2) {
        List list;
        if (!com.android.efix.d.c(new Object[]{str, str2, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, c, false, 13763).f1422a && (list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aZ().s).h(ad.f21660a).j(null)) != null && !list.isEmpty()) {
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b t = com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.t(aZ(), str2);
            PayChannel payChannel = (PayChannel) com.xunmeng.pinduoduo.arch.foundation.b.f.c(t).h(ae.f21661a).j(null);
            String str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(payChannel).h(af.f21662a).h(ag.f21663a).j(null);
            if (!TextUtils.isEmpty(str3)) {
                if (z) {
                    dz(payChannel, str3, z2);
                }
                com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.f(aZ(), t);
                aZ().ay(t);
                com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.y(aZ(), t, z, null, false);
                if (z) {
                    com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "用户在sku面板上领取了支付优惠但不打开优惠券弹窗，支付方式切换为:" + str3);
                    return;
                }
                com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "用户在券面板上领取了支付优惠，支付方式切换为:" + str3);
            }
        }
    }

    public void ce(com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar, com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar2) {
        String str;
        if (com.android.efix.d.c(new Object[]{bVar, bVar2}, this, c, false, 13765).f1422a) {
            return;
        }
        if (bVar2 != null && bVar2.f == 3) {
            str = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.al(bVar2.b);
        } else {
            str = null;
        }
        if (bVar != null && bVar.f == 33) {
            com.xunmeng.pinduoduo.sku.n.u.G(aZ().ad());
        }
        if (bVar != null && bVar2 != null) {
            if (bVar.f == 3) {
                if (bVar2.f == 3) {
                    dG(bVar, str);
                } else if (bVar2.f == 34) {
                    this.i.bU(bVar, null, false);
                    dE(bVar2, null, false);
                } else if (bVar2.f == 37) {
                    if (com.xunmeng.pinduoduo.sku_checkout.i.a.aO()) {
                        be(bVar, bVar2);
                    } else {
                        dG(bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.al(bVar2.b));
                    }
                }
            } else if (bVar.f == 31) {
                if (bVar2.f == 3) {
                    this.i.bU(bVar, str, false);
                } else if (bVar2.f == 34) {
                    this.i.bU(bVar, null, false);
                    if (aZ().aT()) {
                        dE(bVar, str, true);
                    } else {
                        dE(bVar, str, false);
                    }
                } else if (bVar2.f == 37) {
                    this.i.bU(bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.al(bVar2.b), false);
                }
            } else if (bVar.f == 34) {
                if (bVar2.f != 3 && bVar2.f != 37) {
                    if (bVar2.f == 34) {
                        dE(bVar, str, aZ().aT());
                    }
                } else {
                    String al = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.al(bVar2.b);
                    if (aZ().aT()) {
                        dE(bVar, al, true);
                    } else {
                        dE(bVar, al, false);
                        this.i.bU(bVar, al, false);
                    }
                }
            } else if (bVar.f == 36) {
                dD(bVar, bVar2);
            } else if (bVar.f == 32) {
                dB(bVar, bVar2);
            } else if (bVar.f == 61) {
                dA();
            } else if (com.xunmeng.pinduoduo.sku_checkout.i.a.u()) {
                com.xunmeng.pinduoduo.sku.n.u.H(aZ().ad());
                dG(null, str);
            }
        } else if (bVar != null) {
            if (bVar.f == 31) {
                bd(aZ().q, bVar, str);
                com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "用户在sku面板上领取并选择了店铺关注券，但不打开优惠券弹窗,batch_sn:" + com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.al(bVar.b));
                EventTrackSafetyUtils.with(bq()).pageElSn(5197364).click().track();
            } else if (bVar.f == 3) {
                dG(bVar, str);
            } else if (bVar.f == 34) {
                dE(bVar, str, aZ().aT());
            } else if (bVar.f == 36) {
                dD(bVar, null);
            } else if (bVar.f == 32) {
                dB(bVar, null);
            } else if (bVar.f == 61) {
                dA();
            } else {
                if (com.xunmeng.pinduoduo.sku_checkout.i.a.u()) {
                    com.xunmeng.pinduoduo.sku.n.u.H(aZ().ad());
                    dG(null, null);
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u000757B", "0");
            }
        } else if (bVar2 != null) {
            if (bVar2.f == 3) {
                dG(null, com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.al(bVar2.b));
            } else if (bVar2.f == 34) {
                dE(bVar2, null, false);
            } else if (bVar2.f == 37) {
                if (com.xunmeng.pinduoduo.sku_checkout.i.a.aO()) {
                    be(null, bVar2);
                } else {
                    dG(null, com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.al(bVar2.b));
                }
            }
        } else {
            dG(null, null);
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.n ae = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ae(aZ().m);
        if (ae != null && ae.b() != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(ae.b());
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.o oVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.o) V.next();
                if (!TextUtils.isEmpty(oVar.f21521a)) {
                    EventTrackSafetyUtils.with(bq()).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(oVar.f21521a)).click().track();
                }
            }
        }
    }

    public void cf(FavMallResponse favMallResponse) {
        if (!com.android.efix.d.c(new Object[]{favMallResponse}, this, c, false, 13781).f1422a && favMallResponse != null) {
            if (favMallResponse.b != 0 && !TextUtils.isEmpty(favMallResponse.c)) {
                aD(favMallResponse.c);
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074Y8\u0005\u0007%d", "0", Integer.valueOf(favMallResponse.b));
                return;
            }
            FavMallResponse.FavResult favResult = favMallResponse.f21621a;
            if (favResult != null && favResult.isFavSuccess() && favResult.isReceivedCoupon()) {
                String ae = this.h.ae();
                if (TextUtils.isEmpty(ae)) {
                    aE(ImString.getString((int) R.string.app_sku_checkout_fav_coupon_success), com.pushsdk.a.e);
                } else {
                    aE(com.xunmeng.pinduoduo.aop_defensor.h.h("%s\n%s", ImString.getString((int) R.string.app_sku_checkout_fav_coupon_success_new), ae), com.pushsdk.a.e);
                }
                aZ().aO(1005);
                bf();
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Ya", "0");
        }
    }

    public String cg(String str) {
        Map<String, String> passMap;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, c, false, 13784);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        com.xunmeng.pinduoduo.interfaces.c cVar = this.f;
        if ((cVar instanceof Postcard) && (passMap = ((Postcard) cVar).getPassMap()) != null) {
            String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(passMap, str);
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
        }
        Map<String, String> map = this.cF;
        if (map != null) {
            return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
        }
        return null;
    }

    public List<com.xunmeng.pinduoduo.checkout_core.data.a.b> ch(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{bVar}, this, c, false, 13786);
        if (c2.f1422a) {
            return (List) c2.b;
        }
        com.xunmeng.pinduoduo.checkout_core.data.a.a ci = ci(bVar);
        if (ci == null) {
            return null;
        }
        return ci.b();
    }

    public com.xunmeng.pinduoduo.checkout_core.data.a.a ci(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{bVar}, this, c, false, 13788);
        if (c2.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.data.a.a) c2.b;
        }
        return com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ar(bVar.m);
    }

    public boolean cj(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{bVar}, this, c, false, 13790);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        com.xunmeng.pinduoduo.checkout_core.data.a.a ci = ci(bVar);
        return ci != null && ci.f13167a == 1;
    }

    public void ck() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13791).f1422a) {
            return;
        }
        this.h.ac(new CommonCallback<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.d.c>() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.17

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21649a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.d.c cVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), cVar}, this, f21649a, false, 13505).f1422a) {
                    return;
                }
                String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(cVar).h(az.f21680a).h(ba.f21682a).j(null);
                if (!TextUtils.isEmpty(str)) {
                    a.this.aD(str);
                }
                a.this.I(false);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str}, this, f21649a, false, 13508).f1422a) {
                    return;
                }
                super.onErrorWithOriginResponse(i, httpError, str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f21649a, false, 13507).f1422a) {
                    return;
                }
                super.onFailure(exc);
            }
        });
    }

    public Map<String, List<SkuItem>> cl() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13793);
        if (c2.f1422a) {
            return (Map) c2.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.d.d dVar = this.h;
        if (dVar == null) {
            return null;
        }
        return dVar.t();
    }

    public void cm(Message0 message0) {
        String str;
        List<SkuEntity> list;
        if (com.android.efix.d.c(new Object[]{message0}, this, c, false, 13795).f1422a) {
            return;
        }
        message0.put("sku_data", com.xunmeng.pinduoduo.app_search_common.g.l.a(this.h.y(), this.h.x(), this.h.t()).toString());
        message0.put("selected_number", Long.valueOf(al()));
        if (bJ() != null) {
            str = bJ().getThumb_url();
        } else {
            str = com.pushsdk.a.d;
        }
        message0.put("thumb_url", str);
        message0.put("price_text", com.xunmeng.pinduoduo.sku_service.util.b.a(this.i.aJ()));
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.bs()) {
            try {
                JSONArray jSONArray = new JSONArray();
                com.xunmeng.pinduoduo.sku_checkout.d.d dVar = this.h;
                if (dVar != null) {
                    list = dVar.af();
                } else {
                    list = null;
                }
                if (list != null) {
                    for (SkuEntity skuEntity : list) {
                        if (skuEntity != null && !TextUtils.isEmpty(skuEntity.getSku_id())) {
                            jSONArray.put(skuEntity.getSku_id());
                        }
                    }
                }
                message0.put("all_sku_ids", jSONArray.toString());
            } catch (Exception e) {
                Logger.logE("CheckoutSkuPresenterImpl", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
        }
    }

    public boolean cn() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13796);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return aZ().k;
    }

    public boolean co() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13797);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return TextUtils.equals(aZ().d, aZ().c);
    }

    public void cp(boolean z, com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.a aVar) {
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), aVar}, this, c, false, 13798).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.arch.foundation.b.f.c(aZ()).h(ak.f21667a).h(al.f21668a).j(null) != null) {
            z2 = true;
        }
        if (z2) {
            cr(z, aVar);
        } else {
            cq(z, aVar);
        }
    }

    public void cq(final boolean z, final com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.a aVar) {
        String json;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), aVar}, this, c, false, 13799).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "开始实名信息认证");
        if (!com.xunmeng.pinduoduo.util.x.a(this.i.bK())) {
            return;
        }
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aZ()).h(am.f21669a).j(null);
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000759f", "0");
            return;
        }
        try {
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.bv()) {
                json = com.xunmeng.pinduoduo.aop_defensor.k.a(str).optString("id_card_vo");
            } else {
                com.xunmeng.pinduoduo.sku_checkout.checkout.data.a.a aVar2 = (com.xunmeng.pinduoduo.sku_checkout.checkout.data.a.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aZ()).h(an.f21670a).h(ao.f21671a).j(null);
                if (aVar2 == null) {
                    return;
                }
                json = JSONFormatUtils.toJson(aVar2);
            }
            com.xunmeng.pinduoduo.popup.j.w().b("id_card_fill_in.html?lego_minversion=5.75.0&lego_ssr_api=%2Fapi%2Fpdd_order%2Fget_config%2Fid_card_fill_in&lego_type=v8&rp=0").c("id_card_fill_in").d(json).k(false).l().r(new com.xunmeng.pinduoduo.popup.highlayer.a.a(aVar, z) { // from class: com.xunmeng.pinduoduo.sku_checkout.g.ap
                private final com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.a b;
                private final boolean c;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                public void a(JSONObject jSONObject) {
                    a.cv(this.b, this.c, jSONObject);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = aVar;
                    this.c = z;
                }
            }).A(this.i.bK());
        } catch (JSONException e) {
            Logger.logE("CheckoutSkuPresenterImpl", e.getMessage(), "0");
        }
    }

    public void cr(final boolean z, final com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.a aVar) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), aVar}, this, c, false, 13800).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "开始海外实名信息认证");
        if (!com.xunmeng.pinduoduo.util.x.a(this.i.bK())) {
            return;
        }
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aZ()).h(aq.f21672a).j(null);
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000759f", "0");
            return;
        }
        try {
            String optString = com.xunmeng.pinduoduo.aop_defensor.k.a(str).optString("overseas_id_card_vo");
            com.xunmeng.pinduoduo.popup.highlayer.a.b w = com.xunmeng.pinduoduo.popup.j.w();
            w.b("oversea_id_card_fill_in.html?lego_minversion=5.75.0&lego_ssr_api=" + Uri.encode("/api/pdd_order_v2/get_config/oversea_id_card_fill_in") + "&lego_type=v8&rp=0").c("oversea_id_card_fill_in").d(optString).k(false).l().r(new com.xunmeng.pinduoduo.popup.highlayer.a.a(aVar, z) { // from class: com.xunmeng.pinduoduo.sku_checkout.g.ar
                private final com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.a b;
                private final boolean c;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                public void a(JSONObject jSONObject) {
                    a.cu(this.b, this.c, jSONObject);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = aVar;
                    this.c = z;
                }
            }).A(this.i.bK());
        } catch (JSONException e) {
            Logger.logE("CheckoutSkuPresenterImpl", e.getMessage(), "0");
        }
    }

    public void cs(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, c, false, 13801).f1422a) {
            return;
        }
        this.i.cu(i);
    }

    public void ct() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13802).f1422a) {
            return;
        }
        this.i.cv(true);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.e
    public void handleMessage(Message message) {
        if (!com.android.efix.d.c(new Object[]{message}, this, c, false, 13534).f1422a && message.what == 0) {
            dg();
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{message0}, this, c, false, 13533).f1422a) {
            return;
        }
        String str = message0.name;
        char c2 = 65535;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -1956494028:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "onWalletPayPasswordSetCompleted")) {
                    c2 = 3;
                    break;
                }
                break;
            case -1622414302:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "onWalletBankCardBindSuccess")) {
                    c2 = 2;
                    break;
                }
                break;
            case -1572233749:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "sku_checkout_payment_selected")) {
                    c2 = 1;
                    break;
                }
                break;
            case -562870152:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.PHOTO_BROWSE_PAGE_CHANGE)) {
                    c2 = 0;
                    break;
                }
                break;
            case 1843788970:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "onWebDialogFragmentShow")) {
                    c2 = 4;
                    break;
                }
                break;
        }
        if (c2 != 0) {
            if (c2 != 1) {
                if (c2 != 2 && c2 != 3) {
                    if (c2 == 4) {
                        SkuCheckoutWebDialogFragment.b(this.d, message0.payload.optString(BaseFragment.EXTRA_KEY_PUSH_URL, com.pushsdk.a.d), message0.payload.optString("title", com.pushsdk.a.d));
                        return;
                    }
                    return;
                }
                PayMethod g = com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.g(aZ());
                if (message0.payload != null && message0.payload.optBoolean("need_set_pwd")) {
                    z = true;
                }
                if (!z && g != null && 10 == g.type) {
                    com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "多多支付绑卡刷新");
                    M(true, true, true);
                }
            } else if (message0.payload == null) {
            } else {
                if (!TextUtils.equals(message0.payload.optString("goods_id"), this.h.e.d)) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074Y7", "0");
                    return;
                }
                com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar = (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) message0.payload.opt("payChannel");
                if (bVar != null) {
                    com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.f(this.h.e, bVar);
                    this.h.e.ay(bVar);
                    String optString = message0.payload.optString("bank_code");
                    if (this.h.e.ax() != null && !TextUtils.isEmpty(optString)) {
                        this.h.e.ax().o = !TextUtils.isEmpty(optString);
                        this.h.e.ax().p = optString;
                    }
                    this.i.bx(this.h.e, this.h.e.ax());
                    this.i.bf();
                    this.i.W();
                }
                boolean optBoolean = message0.payload.optBoolean("ignore_update_promotion_cell", false);
                if (!com.xunmeng.pinduoduo.sku_checkout.i.a.J() || !optBoolean) {
                    if (com.xunmeng.pinduoduo.sku_checkout.i.a.J()) {
                        this.i.aZ(this.h.y() != null);
                    } else if (((List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.h.e.r).h(b.f21681a).j(null)) != null) {
                        this.i.aZ(this.h.y() != null);
                    }
                }
                if (aZ().D != null && aZ().D.c != null) {
                    this.i.at();
                    this.i.aC();
                }
                if (message0.payload.optBoolean("need_refresh", false)) {
                    this.i.ca(this.h.e);
                }
            }
        } else if (message0.payload.optInt("identify", 0) == com.xunmeng.pinduoduo.aop_defensor.l.q(this)) {
            if (message0.payload.optBoolean("destroy", false)) {
                com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "用户退出放映模式刷新");
                this.h.Z();
                return;
            }
            int optInt = message0.payload.optInt("page");
            List<SkuItem> D = this.h.D(optInt, message0.payload.optBoolean("default_mode"));
            this.k = true;
            cU(D);
            PLog.logD("CheckoutSkuPresenterImpl", "page:" + optInt, "0");
        }
    }

    public View q() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13535);
        if (c2.f1422a) {
            return (View) c2.b;
        }
        return this.i.bm();
    }

    public void r(com.xunmeng.pinduoduo.goods.model.aa aaVar, com.xunmeng.pinduoduo.interfaces.c cVar) {
        if (com.android.efix.d.c(new Object[]{aaVar, cVar}, this, c, false, 13541).f1422a) {
            return;
        }
        this.e = aaVar;
        this.f = cVar;
        MessageCenter.getInstance().register(this, Arrays.asList(BotMessageConstants.PHOTO_BROWSE_PAGE_CHANGE, "sku_checkout_payment_selected", "onWalletBankCardBindSuccess", "onWalletPayPasswordSetCompleted", "onWebDialogFragmentShow"));
    }

    public long t() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13545);
        if (c2.f1422a) {
            return ((Long) c2.b).longValue();
        }
        long f = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.f(this.h.e.m);
        if (f < 0) {
            f = 0;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "商品数量根据morgan数据进行重置，当前数量为:" + f);
        return f;
    }

    public long u() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13546);
        if (c2.f1422a) {
            return ((Long) c2.b).longValue();
        }
        long j = 999999;
        long g = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.g(this.h.e.m);
        if (999999 > g && g > 0) {
            j = g;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Yb\u0005\u0007%d", "0", Long.valueOf(j));
        return j;
    }

    public long v() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 13547);
        if (c2.f1422a) {
            return ((Long) c2.b).longValue();
        }
        long j = 1;
        long h = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.h(this.h.e.m);
        if (h > 0 && h > 1) {
            j = h;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074YB\u0005\u0007%d", "0", Long.valueOf(j));
        return j;
    }

    @Override // com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.a
    public void w(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, c, false, 13542).f1422a) {
            return;
        }
        this.h.K(j);
        this.i.aY(cT(), com.xunmeng.pinduoduo.sku.n.t.f(this.e));
        Logger.logI("CheckoutSkuPresenterImpl", "onChanged : " + j, "0");
        if (this.h.y() == null) {
            dg();
        }
        EventTrackSafetyUtils.with(this.i.bK()).pageElSn(4259118).click().track();
    }

    @Deprecated
    public boolean x(SkuEntity skuEntity) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{skuEntity}, this, c, false, 13548);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (skuEntity == this.cI) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074YC", "0");
            return false;
        }
        this.cI = skuEntity;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074YD", "0");
        return true;
    }

    public void y() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 13549).f1422a) {
            return;
        }
        this.i.cs();
        com.xunmeng.pinduoduo.sku_checkout.d.d dVar = this.h;
        dVar.u(dVar.d);
        this.i.ap(this.h.s(), this.h.t(), this.h.af(), this.h.e.m, cO());
        this.i.aB(true);
        this.i.ax(T(), A());
        this.i.aw(W(false, false), W(false, true));
        this.i.az(de(), dc(), df());
        this.i.aA(ab());
        this.i.bn(Q());
        this.i.aY(cT(), com.xunmeng.pinduoduo.sku.n.t.f(this.e));
        this.i.aC();
        dg();
        this.i.aT(this.h.A());
        if (this.n) {
            this.n = false;
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.a
    public void z(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13543).f1422a) {
            return;
        }
        long aF = this.i.aF();
        if (this.h.E()) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = this.h.e.m;
            String o = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.o(aVar);
            if (!TextUtils.isEmpty(o)) {
                aD(o);
                return;
            } else if (com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.i(aVar) && aF >= 1000) {
                aD(ImString.get(R.string.app_sku_checkout_order_group_max_at_limit));
                return;
            } else {
                aD(ImString.format(R.string.app_sku_checkout_order_group_max_limit, Long.valueOf(aF)));
                return;
            }
        }
        aD(ImString.format(R.string.app_sku_checkout_order_group_max_limit, Long.valueOf(aF)));
    }

    static /* synthetic */ int cD(a aVar) {
        int i = aVar.p;
        aVar.p = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void cu(com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.a aVar, boolean z, JSONObject jSONObject) {
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "开始海外实名信息认证返回 ");
        if (jSONObject.optInt("operate") == 2) {
            try {
                String optString = jSONObject.optString("id_card_name");
                String optString2 = jSONObject.optString("card_snapshot_id");
                boolean optBoolean = jSONObject.optBoolean("is_face_cert");
                String optString3 = jSONObject.optString("id_card_no");
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString3)) {
                    aVar.bY(optString, optString3, optString2, optBoolean, z, true);
                } else {
                    ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(com.xunmeng.pinduoduo.sku.n.u.t).c(NewBaseApplication.getContext()).f("海外实名信息返回数据信息缺失").b(true).l();
                }
            } catch (Exception e) {
                Logger.logE("CheckoutSkuPresenterImpl", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void cv(com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.a aVar, boolean z, JSONObject jSONObject) {
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "实名信息认证结果返回 ");
        if (jSONObject.optInt("operate") == 2) {
            try {
                String optString = jSONObject.optString("id_card_name");
                String optString2 = jSONObject.optString("card_snapshot_id");
                boolean optBoolean = jSONObject.optBoolean("is_face_cert");
                String optString3 = jSONObject.optString("id_card_no");
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString3)) {
                    aVar.bY(optString, optString3, optString2, optBoolean, z, false);
                } else {
                    ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(com.xunmeng.pinduoduo.sku.n.u.t).c(NewBaseApplication.getContext()).f("实名信息返回数据信息缺失").b(true).l();
                }
            } catch (Exception e) {
                Logger.logE("CheckoutSkuPresenterImpl", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
        }
    }

    private void di(final SkuEntity skuEntity, GroupEntity groupEntity, String str, int i) {
        String str2;
        String str3;
        String i2;
        com.xunmeng.pinduoduo.interfaces.c cVar;
        boolean z = false;
        int i3 = 1;
        if (com.android.efix.d.c(new Object[]{skuEntity, groupEntity, str, new Integer(i)}, this, c, false, 13599).f1422a) {
            return;
        }
        if (skuEntity == null) {
            ActivityToastUtil.showActivityToastWithWindow(this.d, this.i.O(), S(true));
            return;
        }
        if (!TextUtils.equals(skuEntity.getGoods_id(), str)) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("sku", JSONFormatUtils.toJson(skuEntity));
                com.xunmeng.pinduoduo.sku.a.d.e(this.f, "sku_goods_id_conflict", hashMap);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        if (cn() && !co()) {
            z = true;
        }
        String str4 = com.pushsdk.a.d;
        if (!z) {
            str2 = groupEntity.getGroup_id();
        } else {
            List<com.xunmeng.pinduoduo.sku_service.entity.m> skuGroupEntity = skuEntity.getSkuGroupEntity();
            if (skuGroupEntity != null) {
                if (!bG()) {
                    i3 = 2;
                }
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(skuGroupEntity);
                String str5 = com.pushsdk.a.d;
                while (V.hasNext()) {
                    com.xunmeng.pinduoduo.sku_service.entity.m mVar = (com.xunmeng.pinduoduo.sku_service.entity.m) V.next();
                    if (mVar != null && i3 == mVar.b) {
                        str5 = String.valueOf(mVar.f21753a);
                    }
                }
                str2 = str5;
            } else {
                str2 = com.pushsdk.a.d;
            }
            if (TextUtils.isEmpty(str2) || com.xunmeng.pinduoduo.aop_defensor.l.R("0", str2)) {
                str2 = groupEntity.getGroup_id();
            }
        }
        com.xunmeng.pinduoduo.interfaces.c cVar2 = this.f;
        if (cVar2 != null && !TextUtils.isEmpty(cVar2.getGroupOrderId())) {
            if (aZ().aU()) {
                str4 = this.f.getGroupOrderId();
            }
            if (com.xunmeng.pinduoduo.sku.n.k.j(this.e)) {
                final String str6 = "order_checkout.html?sku_id=" + skuEntity.getSku_id() + "&group_id=" + str2 + "&goods_id=" + str + "&goods_number=" + i + "&ts=" + Calendar.getInstance().getTimeInMillis();
                com.xunmeng.pinduoduo.sku.n.k.i(this.d, new View.OnClickListener(this, str6, skuEntity) { // from class: com.xunmeng.pinduoduo.sku_checkout.g.p

                    /* renamed from: a  reason: collision with root package name */
                    private final a f21698a;
                    private final String b;
                    private final SkuEntity c;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f21698a.cB(this.b, this.c, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f21698a = this;
                        this.b = str6;
                        this.c = skuEntity;
                    }
                });
                EventTrackSafetyUtils.trackEvent(this.d, EventWrapper.wrap(EventStat.Op.CLICK), NewEventTrackerUtils.getPageMap(null, "open_btn"));
                a.InterfaceC0876a interfaceC0876a = this.i;
                if (interfaceC0876a != null) {
                    interfaceC0876a.dismiss();
                    return;
                }
                return;
            }
            str3 = "order_checkout.html?sku_id=" + skuEntity.getSku_id() + "&group_id=" + str2 + "&goods_id=" + str + "&goods_number=" + i + "&group_order_id=" + str4 + "&ts=" + Calendar.getInstance().getTimeInMillis();
        } else {
            str3 = "order_checkout.html?sku_id=" + skuEntity.getSku_id() + "&group_id=" + str2 + "&goods_id=" + str + "&goods_number=" + i + "&ts=" + Calendar.getInstance().getTimeInMillis();
        }
        if (cn()) {
            i2 = com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.N(skuEntity);
        } else {
            i2 = com.xunmeng.pinduoduo.sku.n.c.i(this.e);
        }
        if (!TextUtils.isEmpty(i2)) {
            str3 = str3 + "&detail_id=" + i2;
        }
        if (!TextUtils.isEmpty(this.cG)) {
            str3 = str3 + "&source_channel=" + this.cG;
        }
        if (!z && (cVar = this.f) != null && cVar.getOcMap() != null && !this.f.getOcMap().isEmpty()) {
            str3 = str3 + "&" + com.xunmeng.pinduoduo.sku.n.k.h(this.f.getOcMap());
        }
        Map<String, String> map = this.cE;
        if (map != null && !map.isEmpty()) {
            str3 = str3 + "&" + com.xunmeng.pinduoduo.sku.n.k.h(this.cE);
        }
        SkuCarShop.SendType sendType = this.cJ;
        if (sendType != null && sendType.getElectronicVoucher() != 0) {
            str3 = str3 + "&_oc_electronic_voucher=" + this.cJ.getElectronicVoucher();
        }
        if (com.xunmeng.pinduoduo.sku.a.a.p()) {
            String Y = this.h.Y("source_type");
            if (!TextUtils.isEmpty(Y)) {
                str3 = str3 + "&sku_source_type=" + Y;
            }
        }
        SkuSrvItem J = this.h.J();
        if (J != null) {
            HashMap hashMap2 = new HashMap(2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, String.valueOf(J.getType()), J.getTemplates());
            JSONObject jSONObject = new JSONObject(hashMap2);
            str3 = str3 + "&_oc_svc_type_template=" + Uri.encode(jSONObject.toString());
            Logger.logI("CheckoutSkuPresenterImpl", "[HomeInstallUrl]: " + str3, "0");
        }
        String batchSn = skuEntity.getBatchSn();
        if (!TextUtils.isEmpty(batchSn)) {
            str3 = str3 + "&batch_sn=" + batchSn;
        }
        dj(str3, NewEventTrackerUtils.getPageMap(null, "open_btn"), skuEntity);
        a.InterfaceC0876a interfaceC0876a2 = this.i;
        if (interfaceC0876a2 != null) {
            interfaceC0876a2.dismiss();
        }
    }

    private void du(final com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar, final com.xunmeng.pinduoduo.sku_checkout.entity.a aVar2, final com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a aVar3, final SkuEntity skuEntity, final Activity activity) {
        if (com.android.efix.d.c(new Object[]{aVar, bVar, aVar2, aVar3, skuEntity, activity}, this, c, false, 13722).f1422a) {
            return;
        }
        if (aZ().aT()) {
            if (dt(aVar2)) {
                bi(null);
                br.c(null, aq(), null, com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.av(aVar2.e), null, bVar.t(), br.a(), this.m.X(), new com.xunmeng.pinduoduo.sku_checkout.entity.t(this, aVar2, aVar3, activity, skuEntity, aVar) { // from class: com.xunmeng.pinduoduo.sku_checkout.g.w

                    /* renamed from: a  reason: collision with root package name */
                    private final a f21705a;
                    private final com.xunmeng.pinduoduo.sku_checkout.entity.a b;
                    private final com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a c;
                    private final Activity d;
                    private final SkuEntity f;
                    private final com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a g;

                    @Override // com.xunmeng.pinduoduo.sku_checkout.entity.t
                    public void e(boolean z, JsonElement jsonElement, JsonElement jsonElement2, String str, int i, String str2) {
                        this.f21705a.cy(this.b, this.c, this.d, this.f, this.g, z, jsonElement, jsonElement2, str, i, str2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f21705a = this;
                        this.b = aVar2;
                        this.c = aVar3;
                        this.d = activity;
                        this.f = skuEntity;
                        this.g = aVar;
                    }
                }, aZ().aI(), true);
                return;
            }
            bQ(activity, skuEntity, aVar);
        } else if (aVar2.g) {
            bi(null);
            this.m.Y(null, aVar2.f, bVar.t(), new u.b() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.7

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21655a;

                @Override // com.xunmeng.pinduoduo.sku_checkout.d.u.b
                public void e(JsonElement jsonElement, JsonElement jsonElement2, String str, int i, String str2) {
                    if (com.android.efix.d.c(new Object[]{jsonElement, jsonElement2, str, new Integer(i), str2}, this, f21655a, false, 13486).f1422a) {
                        return;
                    }
                    aVar2.d = true;
                    aVar2.g = false;
                    aVar2.e = jsonElement;
                    aVar3.b = true;
                    a.this.aZ().aO(1005);
                    a.this.H();
                    a.this.bQ(activity, skuEntity, aVar);
                    a.this.bk();
                }

                @Override // com.xunmeng.pinduoduo.sku_checkout.d.u.b
                public void f() {
                    if (com.android.efix.d.c(new Object[0], this, f21655a, false, 13490).f1422a) {
                        return;
                    }
                    a.this.aZ().aO(1005);
                    a.this.H();
                    a.this.bQ(activity, skuEntity, aVar);
                    a.this.bk();
                }
            });
        } else if (aVar2.c) {
            bi(null);
            this.m.W(new CMTCallback<FavMallResponse>() { // from class: com.xunmeng.pinduoduo.sku_checkout.g.a.8

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21656a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: f */
                public void onResponseSuccess(int i, FavMallResponse favMallResponse) {
                    if (!com.android.efix.d.c(new Object[]{new Integer(i), favMallResponse}, this, f21656a, false, 13487).f1422a && com.xunmeng.pinduoduo.util.x.a(a.this.d) && favMallResponse != null) {
                        if (favMallResponse.b != 0 && !TextUtils.isEmpty(favMallResponse.c)) {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Y8\u0005\u0007%d", "0", Integer.valueOf(favMallResponse.b));
                            return;
                        }
                        FavMallResponse.FavResult favResult = favMallResponse.f21621a;
                        if (favResult != null && favResult.isFavSuccess() && favResult.isReceivedCoupon()) {
                            a.this.aZ().aO(1005);
                            a.this.bf();
                            return;
                        }
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00074Ya", "0");
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onEndCall() {
                    if (com.android.efix.d.c(new Object[0], this, f21656a, false, 13491).f1422a) {
                        return;
                    }
                    super.onEndCall();
                    a.this.bk();
                    a.this.bQ(activity, skuEntity, aVar);
                }
            }, bVar.t(), "101003", aVar2.f, "50");
        } else {
            bQ(activity, skuEntity, aVar);
        }
    }

    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.b aZ() {
        return this.h.e;
    }

    public long al() {
        return this.h.c;
    }

    public void am(boolean z) {
        this.h.b = z;
    }

    public void at() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar;
        String str;
        if (com.android.efix.d.c(new Object[0], this, c, false, 13609).f1422a || !com.xunmeng.pinduoduo.util.x.a(this.d)) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar2 = this.h.e.p;
        if (aVar2 != null && (aVar = this.h.e.m) != null) {
            String str2 = aVar2.f;
            List<String> G = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.G(aVar);
            if (G != null) {
                str = TextUtils.join(",", G);
            } else {
                str = com.pushsdk.a.d;
            }
            String address = PageUrlJoint.address("address", str2, str);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("select", "1");
                jSONObject.put("sale_provinces", new JSONArray((Collection) G));
                jSONObject.put("address_id", str2);
                jSONObject.put("unreachable_rec", "1");
                jSONObject.put("cost_template_id", com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.p(aVar));
                jSONObject.put("mall_id", com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.q(aVar));
                jSONObject.put("goods_id", com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.e(aVar));
                if (this.h.e.ak() != null) {
                    jSONObject.put("address_render_extend_map", this.h.e.ak());
                }
                if (!aC()) {
                    jSONObject.put("addr_list_show_gift_entry_status", this.h.e.aw("addr_list_show_gift_entry_status", "0"));
                }
                if (this.h.e.al() != null) {
                    jSONObject.put("order_sn", this.h.e.al());
                }
                com.google.gson.g gVar = new com.google.gson.g();
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("goods_id", aq());
                jsonObject.addProperty("goods_number", Long.valueOf(al()));
                jsonObject.addProperty("sku_id", this.h.e.e);
                jsonObject.addProperty("group_id", this.h.e.e);
                gVar.d(jsonObject);
                jSONObject.put("goods_list", gVar);
                jSONObject.put("back_page", "order_checkout");
                jSONObject.put("not_support_slide", "true");
                if (com.xunmeng.pinduoduo.sku_checkout.i.a.e()) {
                    jSONObject.put("activity_style_", 1);
                }
            } catch (JSONException e) {
                Logger.e("CheckoutSkuPresenterImpl", e);
            }
            OnResultFragment a2 = com.xunmeng.pinduoduo.checkout_core.startforresult.a.a(this.d);
            if (a2 == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u000750U", "0");
                return;
            }
            a2.a(1, this);
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuPresenterImpl", "打开地址页");
            RouterService.getInstance().builder(this.d, address).x(1, a2).s(jSONObject).r();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000750k", "0");
    }

    public boolean bG() {
        return this.h.d;
    }

    public void bl(com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.i iVar) {
        String str;
        com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar;
        if (com.android.efix.d.c(new Object[]{iVar}, this, c, false, 13677).f1422a) {
            return;
        }
        aZ().aO(1005);
        if (iVar.c != null && (aVar = aZ().C) != null) {
            aVar.b = iVar.c;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b j = com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.j(this.h.e, this.h);
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.q qVar = j.f;
        if (qVar == null) {
            qVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.q();
        }
        qVar.c = Integer.valueOf(iVar.b);
        qVar.f21522a = iVar.f21514a;
        qVar.b(iVar.e());
        j.f = qVar;
        JsonElement jsonElement = iVar.d;
        if (jsonElement != null && !jsonElement.isJsonNull()) {
            String str2 = null;
            try {
                str = ((JsonObject) jsonElement).getAsJsonPrimitive("promotion_id").getAsString();
            } catch (Exception e) {
                Logger.e("CheckoutSkuPresenterImpl", e);
                str = null;
            }
            try {
                str2 = ((JsonObject) jsonElement).getAsJsonPrimitive("channel").getAsString();
            } catch (Exception e2) {
                Logger.e("CheckoutSkuPresenterImpl", e2);
            }
            try {
                str2 = ((JsonObject) jsonElement).getAsJsonPrimitive("channel").getAsString();
            } catch (Exception e3) {
                Logger.e("CheckoutSkuPresenterImpl", e3);
            }
            JsonElement jsonElement2 = j.j;
            if (jsonElement2 == null) {
                jsonElement2 = new JsonObject();
            }
            ((JsonObject) jsonElement2).addProperty("duoduo_promotion_id", str);
            j.j = jsonElement2;
            if (!TextUtils.isEmpty(str2)) {
                this.i.bZ(str2);
            }
        }
        this.m.Q(j, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cA(boolean z, JsonElement jsonElement, JsonElement jsonElement2, String str, int i, String str2) {
        Logger.logI("CheckoutSkuPresenterImpl", "[followMallCouponByPromotionBar]:" + z, "0");
        if (!com.xunmeng.pinduoduo.util.x.a(this.d)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075au", "0");
            return;
        }
        H();
        aD(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cz(boolean z, JsonElement jsonElement, JsonElement jsonElement2, String str, int i, String str2) {
        Logger.logI("CheckoutSkuPresenterImpl", "[followMonthCouponByPromotionBar]:" + z, "0");
        if (!com.xunmeng.pinduoduo.util.x.a(this.d)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000759O", "0");
            return;
        }
        H();
        aD(str);
    }

    public void s(com.xunmeng.pinduoduo.goods.model.z zVar) {
        this.h.i = zVar;
    }

    public a(com.xunmeng.pinduoduo.sku.b.a aVar, Context context, a.InterfaceC0876a interfaceC0876a) {
        this.d = context;
        this.i = interfaceC0876a;
        this.j = aVar;
        this.m = new com.xunmeng.pinduoduo.sku_checkout.d.u(this.h, this, this.d);
        this.cL = new com.xunmeng.pinduoduo.sku_checkout.d.c(this.h, this, this.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cw(com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar, Message0 message0) {
        MessageCenter.getInstance().unregister(this.cM, "legoOnJoinMemberResult");
        boolean optBoolean = message0.payload.optBoolean("success");
        com.xunmeng.pinduoduo.sku_checkout.d.a aVar = (com.xunmeng.pinduoduo.sku_checkout.d.a) JSONFormatUtils.fromJson(message0.payload, com.xunmeng.pinduoduo.sku_checkout.d.a.class);
        if (optBoolean && aVar != null && aVar.f21529a) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar2 = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aZ().q).h(as.f21673a).j(null);
            bVar2.y(true);
            bVar2.x(false);
            if (aVar.b != null) {
                bVar2.m(aVar.b.f21530a);
            }
            H();
            return;
        }
        ce(null, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cx(com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar, Message0 message0) {
        MessageCenter.getInstance().unregister(this.cM, "legoOnJoinMemberResult");
        boolean optBoolean = message0.payload.optBoolean("success");
        com.xunmeng.pinduoduo.sku_checkout.d.a aVar = (com.xunmeng.pinduoduo.sku_checkout.d.a) JSONFormatUtils.fromJson(message0.payload, com.xunmeng.pinduoduo.sku_checkout.d.a.class);
        if (optBoolean && aVar != null && aVar.f21529a) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar2 = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aZ().q).h(at.f21674a).j(null);
            bVar2.y(true);
            bVar2.x(false);
            if (aVar.b != null) {
                bVar2.m(aVar.b.f21530a);
            }
            H();
            return;
        }
        ce(null, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cy(com.xunmeng.pinduoduo.sku_checkout.entity.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a aVar2, Activity activity, SkuEntity skuEntity, com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar3, boolean z, JsonElement jsonElement, JsonElement jsonElement2, String str, int i, String str2) {
        Logger.logI("CheckoutSkuPresenterImpl", "[autoTakeCouponForOldForNew]:" + z, "0");
        if (!com.xunmeng.pinduoduo.util.x.a(this.d)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000759N", "0");
            return;
        }
        if (z) {
            aVar.d = true;
            aVar.g = false;
            aVar.e = jsonElement;
            aVar2.b = true;
        }
        H();
        bk();
        bQ(activity, skuEntity, aVar3);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void cC(JSONObject jSONObject) {
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void ah(Map<String, EasyTransitionOptions.ViewAttrs> map, SkuItem skuItem) {
    }

    @Override // com.xunmeng.pinduoduo.interfaces.IContactsService.a
    public void invoke(int i, JSONObject jSONObject) {
    }

    private SkuItem de() {
        return null;
    }

    private String df() {
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.a
    public boolean K() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public com.xunmeng.pinduoduo.goods.model.aa aa() {
        return this.e;
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public boolean ai() {
        return this.k;
    }
}
