package com.xunmeng.pinduoduo.sku;

import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.entity.GoodsDetailTransition;
import com.xunmeng.pinduoduo.entity.GroupEntity;
import com.xunmeng.pinduoduo.entity.SkuSrvItem;
import com.xunmeng.pinduoduo.entity.SpecsEntity;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.GoodsDetailTransitionExt;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.IntegrationRenderResponse;
import com.xunmeng.pinduoduo.goods.entity.PostcardExt;
import com.xunmeng.pinduoduo.goods.entity.SkuCarShop;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.sku.entity.SkuResponse;
import com.xunmeng.pinduoduo.sku.n.q;
import com.xunmeng.pinduoduo.sku.span.SkuPriceSizeSpan;
import com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN;
import com.xunmeng.pinduoduo.sku_service.entity.PayButtonContent;
import com.xunmeng.pinduoduo.sku_service.entity.SkuCouponEntity;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.entity.SkuIcon;
import com.xunmeng.pinduoduo.sku_service.entity.b;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.sku_service.util.ISkuManager;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.span.GlideCenterImageSpan;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aj implements TextWatcher, MessageReceiver, com.xunmeng.pinduoduo.sku.l.a, q.a, GoodsNumberLayoutN.a, PddHandler.e {
    public static com.android.efix.a b;
    private Map<String, String> aJ;
    private Map<String, String> aK;
    private String aL;
    private com.xunmeng.pinduoduo.goods.model.aa aM;
    private com.xunmeng.pinduoduo.interfaces.c aN;
    private String aO;
    private SkuEntity aR;
    private com.xunmeng.pinduoduo.sku.m.i aS;
    private SkuCarShop.SendType aT;
    private Runnable aV;
    private long aW;
    private String aX;
    private boolean aY;
    public Context c;
    public long d;
    public String f;
    public final k g;
    public ISkuView h;
    public com.xunmeng.pinduoduo.sku.j.a i;
    public SkuCarShop o;
    public boolean p;
    public String q;
    public String r;
    public SkuEntity s;
    public TextView t;
    private int aI = 0;
    public boolean e = false;
    private PddHandler aP = ThreadPool.getInstance().newMainHandler(ThreadBiz.Checkout, this);
    private boolean aQ = true;
    public boolean j = true;
    public boolean k = false;
    public boolean l = false;
    public boolean m = false;
    public long n = -1;
    private ISkuManager.c aU = new ISkuManager.c();
    private boolean aZ = false;
    private boolean ba = false;
    private final boolean bb = com.xunmeng.pinduoduo.sku.a.b.i();
    public float u = -1.0f;

    private String bA(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 23059);
        if (c.f1422a) {
            return (String) c.b;
        }
        return bB(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
        if (r8.ba != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
        r2 = com.pushsdk.a.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
        if (r8.p == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0097, code lost:
        if (r8.p == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String bB(boolean r9) {
        /*
            r8 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Byte r2 = new java.lang.Byte
            r2.<init>(r9)
            r3 = 0
            r1[r3] = r2
            com.android.efix.a r2 = com.xunmeng.pinduoduo.sku.aj.b
            r4 = 23061(0x5a15, float:3.2315E-41)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r8, r2, r3, r4)
            boolean r2 = r1.f1422a
            if (r2 == 0) goto L1c
            java.lang.Object r9 = r1.b
            java.lang.String r9 = (java.lang.String) r9
            return r9
        L1c:
            com.xunmeng.pinduoduo.sku.k r1 = r8.g
            r2 = 0
            if (r1 == 0) goto L26
            com.xunmeng.pinduoduo.sku_service.entity.SkuEntity r1 = r1.h()
            goto L27
        L26:
            r1 = r2
        L27:
            boolean r3 = r8.e
            java.lang.String r4 = ""
            if (r3 == 0) goto L3a
            if (r1 == 0) goto Lb3
            java.lang.String r2 = r1.getQuantityTip()
            boolean r9 = r8.ba
            if (r9 == 0) goto Lb3
        L37:
            r2 = r4
            goto Lb3
        L3a:
            if (r1 == 0) goto L9c
            r1.getGroupTipType()
            boolean r2 = r8.aY
            if (r2 == 0) goto L6e
            long r2 = r8.d
            r5 = 1
            int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r7 <= 0) goto L6e
            android.util.SparseArray r0 = r1.getCacheCoupon()
            long r1 = r8.d
            int r2 = (int) r1
            java.lang.Object r0 = r0.get(r2)
            com.xunmeng.pinduoduo.sku_service.entity.SkuCouponEntity r0 = (com.xunmeng.pinduoduo.sku_service.entity.SkuCouponEntity) r0
            if (r0 == 0) goto L61
            java.lang.String r9 = r0.getPromotionPriceDesc()
            r8.aX = r9
            return r9
        L61:
            if (r9 != 0) goto L6b
            long r0 = r8.d
            r8.bd(r0)
            java.lang.String r9 = r8.aX
            return r9
        L6b:
            r8.aX = r4
            return r4
        L6e:
            java.lang.String r9 = r1.getGroupTip()
            boolean r2 = android.text.TextUtils.isEmpty(r9)
            if (r2 == 0) goto L85
            java.lang.String r9 = r1.getQuantityTip()
            boolean r0 = r8.ba
            if (r0 == 0) goto L9a
            boolean r0 = r8.p
            if (r0 != 0) goto L9a
            goto L37
        L85:
            boolean r2 = r8.ba
            if (r2 == 0) goto L9a
            boolean r2 = android.text.TextUtils.isEmpty(r9)
            if (r2 != 0) goto L9a
            int r1 = r1.getGroupTipType()
            if (r1 != r0) goto L9a
            boolean r0 = r8.p
            if (r0 != 0) goto L9a
            goto L37
        L9a:
            r2 = r9
            goto Lb3
        L9c:
            com.xunmeng.pinduoduo.goods.model.aa r9 = r8.aM
            com.xunmeng.pinduoduo.goods.entity.SkuSection r9 = com.xunmeng.pinduoduo.sku.n.t.g(r9)
            com.xunmeng.pinduoduo.arch.foundation.b.f r9 = com.xunmeng.pinduoduo.arch.foundation.b.f.c(r9)
            com.xunmeng.pinduoduo.arch.foundation.a.c r0 = com.xunmeng.pinduoduo.sku.an.f20864a
            com.xunmeng.pinduoduo.arch.foundation.b.f r9 = r9.h(r0)
            java.lang.Object r9 = r9.j(r2)
            r2 = r9
            java.lang.String r2 = (java.lang.String) r2
        Lb3:
            r8.aX = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.sku.aj.bB(boolean):java.lang.String");
    }

    private String bC(SkuEntity skuEntity) {
        GoodsResponse d;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity}, this, b, false, 23070);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (skuEntity == null) {
            com.xunmeng.pinduoduo.goods.model.aa aaVar = this.aM;
            if (aaVar != null && (d = aaVar.d()) != null && d.getGoodsActivity() != null) {
                return d.getGoodsActivity().getActivity_sku_explain();
            }
            return com.pushsdk.a.d;
        }
        return skuEntity.getSku_explain();
    }

    private boolean bD() {
        List<com.xunmeng.pinduoduo.sku_service.entity.h> bG;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23071);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (this.e || (bG = bG()) == null || bG.isEmpty()) ? false : true;
    }

    private void bE() {
        SkuEntity skuEntity;
        if (com.android.efix.d.c(new Object[0], this, b, false, 23073).f1422a) {
            return;
        }
        if (bN() == null) {
            this.h.S(com.pushsdk.a.d, com.pushsdk.a.d, 0);
            return;
        }
        k kVar = this.g;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        if (skuEntity != null) {
            this.h.S(bF(skuEntity), skuEntity.getGroupTipColor(), skuEntity.getGroupTipFont());
            return;
        }
        SkuSection g = com.xunmeng.pinduoduo.sku.n.t.g(this.aM);
        if (g != null) {
            this.h.S(g.getSkuUnselectTip(), g.getUnselectTipColor(), g.getUnselectTipFont());
        }
    }

    private String bF(SkuEntity skuEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity}, this, b, false, 23075);
        if (c.f1422a) {
            return (String) c.b;
        }
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aM).h(ao.f20865a).h(ap.f20866a).h(aq.f20867a).h(ar.f20868a).j(null);
        if (TextUtils.isEmpty(str)) {
            str = "券前";
        }
        return str + "¥" + SourceReFormat.regularFormatPrice(skuEntity.group_price * this.d);
    }

    private List<com.xunmeng.pinduoduo.sku_service.entity.h> bG() {
        SkuEntity skuEntity;
        SkuCouponEntity skuCouponEntity;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23076);
        if (c.f1422a) {
            return (List) c.b;
        }
        k kVar = this.g;
        List<com.xunmeng.pinduoduo.sku_service.entity.h> list = null;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
        if (skuEntity != null) {
            ArrayList arrayList = new ArrayList();
            if (this.d > 1 && (skuCouponEntity = skuEntity.getCacheCoupon().get((int) this.d)) != null) {
                list = skuCouponEntity.getYellowLabelList();
            }
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    com.xunmeng.pinduoduo.sku_service.entity.h hVar = (com.xunmeng.pinduoduo.sku_service.entity.h) V.next();
                    if (hVar != null && !TextUtils.isEmpty(hVar.f21750a)) {
                        arrayList.add(hVar);
                    }
                }
            }
            List<com.xunmeng.pinduoduo.sku_service.entity.h> yellowLabelList = skuEntity.getYellowLabelList();
            if (yellowLabelList != null) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(yellowLabelList);
                while (V2.hasNext()) {
                    com.xunmeng.pinduoduo.sku_service.entity.h hVar2 = (com.xunmeng.pinduoduo.sku_service.entity.h) V2.next();
                    if (hVar2 != null && !TextUtils.isEmpty(hVar2.f21750a) && (hVar2.h <= 0 || hVar2.h * 1000 > realLocalTimeV2)) {
                        if (!bH(hVar2.b, arrayList)) {
                            arrayList.add(hVar2);
                        }
                    }
                }
            }
            return arrayList;
        }
        SkuSection g = com.xunmeng.pinduoduo.sku.n.t.g(this.aM);
        if (g != null) {
            List<com.xunmeng.pinduoduo.sku_service.entity.h> yellowLabelList2 = g.getYellowLabelList();
            list = new ArrayList<>();
            if (yellowLabelList2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(yellowLabelList2) > 0) {
                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(yellowLabelList2);
                while (V3.hasNext()) {
                    com.xunmeng.pinduoduo.sku_service.entity.h hVar3 = (com.xunmeng.pinduoduo.sku_service.entity.h) V3.next();
                    if (hVar3 != null && !TextUtils.isEmpty(hVar3.f21750a) && (hVar3.h <= 0 || hVar3.h * 1000 > realLocalTimeV2)) {
                        list.add(hVar3);
                    }
                }
            }
        }
        return list;
    }

    private boolean bH(String str, List<com.xunmeng.pinduoduo.sku_service.entity.h> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, list}, this, b, false, 23077);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                if (TextUtils.equals(str, ((com.xunmeng.pinduoduo.sku_service.entity.h) V.next()).b)) {
                    return true;
                }
            }
        }
        return false;
    }

    private long bI(boolean z) {
        SkuSrvItem skuSrvItem;
        SkuCarShop.SendType sendType;
        com.xunmeng.pinduoduo.sku.m.i iVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 23080);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        long j = 0;
        if (z && com.xunmeng.pinduoduo.sku_service.util.a.c()) {
            return 0L;
        }
        k kVar = this.g;
        if (kVar != null) {
            skuSrvItem = kVar.x();
        } else {
            skuSrvItem = null;
        }
        if (skuSrvItem != null) {
            j = skuSrvItem.getFee();
        }
        SkuCarShop skuCarShop = this.o;
        if (skuCarShop != null && skuCarShop.getActionType() == 1 && (sendType = this.aT) != null && sendType.getStatus() == 1 && this.aT.getShowShop() == 1 && (iVar = this.aS) != null) {
            return iVar.i;
        }
        return j;
    }

    private void bJ() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 23083).f1422a) {
            return;
        }
        this.h.X(ap());
    }

    private SkuEntity bK(SkuEntity skuEntity) {
        k kVar;
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity}, this, b, false, 23090);
        if (c.f1422a) {
            return (SkuEntity) c.b;
        }
        int i2 = this.aI;
        if ((i2 == 1 || i2 == 2) && skuEntity == null) {
            skuEntity = com.xunmeng.pinduoduo.sku.n.k.f(this.aM);
        }
        if (skuEntity == null) {
            k kVar2 = this.g;
            if (kVar2 != null) {
                skuEntity = kVar2.t();
            } else {
                skuEntity = null;
            }
        }
        if (skuEntity == null) {
            ActivityToastUtil.showActivityToastWithWindow(this.c, this.h.O(), X());
            ISkuView iSkuView = this.h;
            k kVar3 = this.g;
            if (kVar3 != null) {
                i = kVar3.j();
            }
            iSkuView.U(i);
            return null;
        }
        if (this.aI == 1) {
            SkuCarShop.SendType sendType = this.aT;
            if (sendType != null && sendType.getStatus() != 0) {
                if (this.aT.getShowShop() == 1 && this.aS == null) {
                    ActivityToastUtil.showActivityToastWithWindow(this.c, this.h.O(), ImString.get(R.string.app_sku_shop_final_select_error));
                    this.h.W(1);
                    return null;
                }
            } else {
                ActivityToastUtil.showActivityToastWithWindow(this.c, this.h.O(), ImString.get(R.string.app_sku_checkout_mall_service_empty_error));
                this.h.W(0);
                return null;
            }
        }
        if (this.aI == 2 && (kVar = this.g) != null && kVar.x() == null) {
            ActivityToastUtil.showActivityToastWithWindow(this.c, this.h.O(), ImString.get(R.string.app_sku_checkout_home_install_service_empty_error));
            this.h.W(2);
            return null;
        }
        return skuEntity;
    }

    private void bL(final SkuEntity skuEntity, GroupEntity groupEntity, String str, int i) {
        final String str2;
        SkuSrvItem skuSrvItem;
        SkuCarShop.SendType sendType;
        if (com.android.efix.d.c(new Object[]{skuEntity, groupEntity, str, new Integer(i)}, this, b, false, 23091).f1422a || skuEntity == null) {
            return;
        }
        if (!TextUtils.equals(skuEntity.getGoods_id(), str)) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("sku", JSONFormatUtils.toJson(skuEntity));
                com.xunmeng.pinduoduo.sku.a.d.e(this.aN, "sku_goods_id_conflict", hashMap);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        bM(groupEntity);
        com.xunmeng.pinduoduo.interfaces.c cVar = this.aN;
        GoodsDetailTransition goodsDetailTransition = null;
        if (cVar != null && !TextUtils.isEmpty(cVar.getGroupOrderId())) {
            if (com.xunmeng.pinduoduo.sku.n.k.j(this.aM)) {
                final String str3 = "order_checkout.html?sku_id=" + skuEntity.getSku_id() + "&group_id=" + groupEntity.getGroup_id() + "&goods_id=" + str + "&goods_number=" + i + "&ts=" + Calendar.getInstance().getTimeInMillis();
                com.xunmeng.pinduoduo.sku.n.k.i(this.c, new View.OnClickListener(this, str3, skuEntity) { // from class: com.xunmeng.pinduoduo.sku.as

                    /* renamed from: a  reason: collision with root package name */
                    private final aj f20869a;
                    private final String b;
                    private final SkuEntity c;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f20869a.aF(this.b, this.c, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f20869a = this;
                        this.b = str3;
                        this.c = skuEntity;
                    }
                });
                EventTrackSafetyUtils.trackEvent(this.c, EventWrapper.wrap(EventStat.Op.CLICK), NewEventTrackerUtils.getPageMap(null, "open_btn"));
                ISkuView iSkuView = this.h;
                if (iSkuView != null) {
                    iSkuView.dismiss();
                    return;
                }
                return;
            }
            str2 = "order_checkout.html?sku_id=" + skuEntity.getSku_id() + "&group_id=" + groupEntity.getGroup_id() + "&goods_id=" + str + "&goods_number=" + i + "&group_order_id=" + this.aN.getGroupOrderId() + "&ts=" + Calendar.getInstance().getTimeInMillis();
        } else {
            str2 = "order_checkout.html?sku_id=" + skuEntity.getSku_id() + "&group_id=" + groupEntity.getGroup_id() + "&goods_id=" + str + "&goods_number=" + i + "&ts=" + Calendar.getInstance().getTimeInMillis();
        }
        if (!TextUtils.isEmpty(this.aL)) {
            str2 = str2 + "&source_channel=" + this.aL;
        }
        if (com.xunmeng.pinduoduo.sku.a.a.p()) {
            String D = D("source_type");
            if (!TextUtils.isEmpty(D)) {
                str2 = str2 + "&sku_source_type=" + D;
            }
        }
        String i2 = com.xunmeng.pinduoduo.sku.n.c.i(this.aM);
        if (!TextUtils.isEmpty(i2)) {
            str2 = str2 + "&detail_id=" + i2;
        }
        com.xunmeng.pinduoduo.interfaces.c cVar2 = this.aN;
        if (cVar2 != null && cVar2.getOcMap() != null && !this.aN.getOcMap().isEmpty()) {
            str2 = str2 + "&" + com.xunmeng.pinduoduo.sku.n.k.h(this.aN.getOcMap());
        }
        Map<String, String> map = this.aJ;
        if (map != null && !map.isEmpty()) {
            str2 = str2 + "&" + com.xunmeng.pinduoduo.sku.n.k.h(this.aJ);
        }
        com.xunmeng.pinduoduo.sku.m.i iVar = this.aS;
        if (iVar != null && !TextUtils.isEmpty(iVar.b) && (sendType = this.aT) != null && sendType.getShowShop() == 1) {
            SkuCarShop skuCarShop = this.o;
            if (skuCarShop != null && skuCarShop.getActionType() == 1) {
                HashMap hashMap2 = new HashMap(2);
                String str4 = this.aS.b;
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "store_id", str4);
                JSONObject jSONObject = new JSONObject(hashMap2);
                this.aU.f21755a = str4;
                HashMap hashMap3 = new HashMap(2);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, String.valueOf(this.aS.j), this.o.getTemplateIds());
                JSONObject jSONObject2 = new JSONObject(hashMap3);
                str2 = (str2 + "&_oc_fulfillment_extend=" + Uri.encode(jSONObject.toString())) + "&_oc_svc_type_template=" + Uri.encode(jSONObject2.toString());
                Logger.logI("SkuPresenterImpl", "[CarShopPrice]: " + str2, "0");
            } else {
                String str5 = this.aS.b;
                str2 = str2 + "&_oc_store_id=" + str5;
                this.aU.f21755a = str5;
            }
        }
        SkuCarShop.SendType sendType2 = this.aT;
        if (sendType2 != null && sendType2.getElectronicVoucher() != 0) {
            str2 = str2 + "&_oc_electronic_voucher=" + this.aT.getElectronicVoucher();
        }
        k kVar = this.g;
        if (kVar == null) {
            skuSrvItem = null;
        } else {
            skuSrvItem = kVar.x();
        }
        if (skuSrvItem != null) {
            HashMap hashMap4 = new HashMap(2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap4, String.valueOf(skuSrvItem.getType()), skuSrvItem.getTemplates());
            JSONObject jSONObject3 = new JSONObject(hashMap4);
            str2 = str2 + "&_oc_svc_type_template=" + Uri.encode(jSONObject3.toString());
            Logger.logI("SkuPresenterImpl", "[HomeInstallUrl]: " + str2, "0");
        }
        String batchSn = skuEntity.getBatchSn();
        if (!TextUtils.isEmpty(batchSn)) {
            str2 = str2 + "&batch_sn=" + batchSn;
        }
        final Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(null, "open_btn");
        com.xunmeng.pinduoduo.goods.model.aa aaVar = this.aM;
        if (this.e) {
            goodsDetailTransition = new GoodsDetailTransition(true, false);
        }
        if (com.xunmeng.pinduoduo.sku.n.c.d(aaVar, skuEntity, goodsDetailTransition, i)) {
            com.xunmeng.pinduoduo.sku.n.c.h(this.aM, skuEntity, new com.xunmeng.pinduoduo.goods.sku.b() { // from class: com.xunmeng.pinduoduo.sku.aj.4

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f20860a;

                @Override // com.xunmeng.pinduoduo.goods.sku.b
                public void g(boolean z) {
                    if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f20860a, false, 22871).f1422a) {
                        return;
                    }
                    Logger.logI("SkuPresenterImpl", "[takeCouponCallback]:" + z, "0");
                    if (!com.xunmeng.pinduoduo.util.x.a(aj.this.c)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074UX", "0");
                    } else {
                        aj.this.aj(str2, pageMap, skuEntity);
                    }
                }
            }, i);
        } else {
            aj(str2, pageMap, skuEntity);
        }
        ISkuView iSkuView2 = this.h;
        if (iSkuView2 != null) {
            iSkuView2.dismiss();
        }
    }

    private void bM(GroupEntity groupEntity) {
        if (com.android.efix.d.c(new Object[]{groupEntity}, this, b, false, 23092).f1422a) {
            return;
        }
        this.aU.b = groupEntity.getGroup_id();
    }

    private com.xunmeng.pinduoduo.sku_service.entity.a bN() {
        SkuEntity skuEntity;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23177);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_service.entity.a) c.b;
        }
        k kVar = this.g;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        if (skuEntity != null) {
            if (this.d > 1) {
                SkuCouponEntity skuCouponEntity = skuEntity.getCacheCoupon().get((int) this.d);
                if (skuCouponEntity != null) {
                    return skuCouponEntity.getPriceDisplay();
                }
            } else {
                return skuEntity.getPriceDisplay();
            }
        } else {
            SkuSection g = com.xunmeng.pinduoduo.sku.n.t.g(this.aM);
            if (g != null) {
                return g.getPriceDisplay();
            }
        }
        return null;
    }

    private void bO() {
        SkuEntity skuEntity;
        if (com.android.efix.d.c(new Object[0], this, b, false, 23188).f1422a) {
            return;
        }
        k kVar = this.g;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        if (skuEntity != null && this.t != null) {
            long groupTipEndTime = skuEntity.getGroupTipEndTime() * 1000;
            long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
            if (groupTipEndTime > realLocalTimeV2) {
                int[] differenceInt = DateUtil.getDifferenceInt(realLocalTimeV2, groupTipEndTime);
                String i = com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "%02d:%02d:%02d", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(differenceInt, 0)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(differenceInt, 1)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(differenceInt, 2)));
                if (!TextUtils.isEmpty(i)) {
                    String str = skuEntity.getGroupTip() + i;
                    this.t.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.t, str);
                    if (this.u > 0.0f && this.t.getPaint().measureText(str) > this.u) {
                        this.t.setVisibility(8);
                    }
                    this.aP.sendEmptyMessageDelayed("setCountDownText", 1, 1000L);
                    return;
                }
            }
        }
        bP();
    }

    private void bP() {
        TextView textView;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 23195).f1422a && (textView = this.t) != null) {
            textView.setVisibility(8);
        }
    }

    private void bc() {
        SkuEntity skuEntity;
        if (com.android.efix.d.c(new Object[0], this, b, false, 22914).f1422a) {
            return;
        }
        long j = this.d;
        k kVar = this.g;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        if (skuEntity != null && j > 1) {
            if (this.aY) {
                if (skuEntity.getCacheCoupon().get((int) j) != null) {
                    this.h.B(Y(false));
                    ac(false);
                    return;
                }
                bd(j);
                return;
            }
            this.h.B(Y(false));
            ac(false);
            return;
        }
        this.h.B(Y(false));
        ac(false);
    }

    private void be() {
        if (!com.android.efix.d.c(new Object[0], this, b, false, 22921).f1422a && this.k && !this.m && !this.l && this.d >= this.n) {
            PLog.logI("SkuPresenterImpl", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "requestSkuQuantity[mGoodsCount:%1$d][fakeSkuLimit:%2$d]", Long.valueOf(this.d), Long.valueOf(this.n)), "0");
            this.l = true;
            bf(new CMTCallback<com.xunmeng.pinduoduo.sku.c.d>() { // from class: com.xunmeng.pinduoduo.sku.aj.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f20858a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, com.xunmeng.pinduoduo.sku.c.d dVar) {
                    SkuEntity skuEntity;
                    boolean z;
                    if (com.android.efix.d.c(new Object[]{new Integer(i), dVar}, this, f20858a, false, 22869).f1422a) {
                        return;
                    }
                    if (!com.xunmeng.pinduoduo.util.x.a(aj.this.c)) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074V6", "0");
                        return;
                    }
                    aj.this.l = false;
                    if (dVar == null) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074V7", "0");
                        return;
                    }
                    if (aj.this.g != null) {
                        skuEntity = aj.this.g.h();
                    } else {
                        skuEntity = null;
                    }
                    if (skuEntity == null) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074V8", "0");
                    } else if (!TextUtils.equals(dVar.d, skuEntity.getSku_id())) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074V9", "0");
                    } else {
                        aj ajVar = aj.this;
                        if (dVar.f20911a == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ajVar.m = z;
                        aj.this.n = dVar.b;
                        if (aj.this.d > aj.this.n) {
                            aj ajVar2 = aj.this;
                            ajVar2.d = ajVar2.n;
                        }
                        PLog.logI("SkuPresenterImpl", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "requestSkuQuantity update[mGoodsCount:%1$d][fakeSkuLimit:%2$d][skuQuantityAntiClimbEnd:%3$b]", Long.valueOf(aj.this.d), Long.valueOf(aj.this.n), Boolean.valueOf(aj.this.m)), "0");
                        if (aj.this.h != null) {
                            aj.this.h.G(false);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (com.android.efix.d.c(new Object[]{exc}, this, f20858a, false, 22878).f1422a) {
                        return;
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074Vs", "0");
                    if (!com.xunmeng.pinduoduo.util.x.a(aj.this.c)) {
                        return;
                    }
                    aj.this.l = false;
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f20858a, false, 22877).f1422a) {
                        return;
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074Vr", "0");
                    if (!com.xunmeng.pinduoduo.util.x.a(aj.this.c)) {
                        return;
                    }
                    aj.this.l = false;
                }
            });
        }
    }

    private void bf(CMTCallback<com.xunmeng.pinduoduo.sku.c.d> cMTCallback) {
        com.xunmeng.pinduoduo.goods.model.aa aaVar;
        GoodsResponse d;
        SkuEntity h;
        if (com.android.efix.d.c(new Object[]{cMTCallback}, this, b, false, 22933).f1422a || (aaVar = this.aM) == null || this.g == null || (d = aaVar.d()) == null || (h = this.g.h()) == null) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>(8);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "goods_id", d.getGoods_id());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "sku_id", h.getSku_id());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_id", d.getMall_id());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_sn", d.getMall_sn());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "detail_id", com.xunmeng.pinduoduo.sku.n.c.i(this.aM));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "select_quantity", String.valueOf(this.d));
        HttpCall.get().url(com.xunmeng.pinduoduo.sku.i.a.c()).method("POST").params(hashMap).callback(cMTCallback).build().execute();
    }

    private boolean bg() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 22942);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.aM);
        return a2 != null && a2.getCheckQuantity() == 1;
    }

    private boolean bh(SkuEntity skuEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity}, this, b, false, 22943);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (skuEntity == this.aR) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074VI", "0");
            return false;
        }
        this.aR = skuEntity;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074VJ", "0");
        return true;
    }

    private void bi() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 22947).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074VW", "0");
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = -1L;
    }

    private void bj() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 22949).f1422a) {
            return;
        }
        k kVar = this.g;
        if (kVar != null) {
            kVar.B();
        }
        com.xunmeng.pinduoduo.sku.j.a aVar = this.i;
        if (aVar != null) {
            aVar.a(U());
        }
    }

    private void bk(Map<String, String> map) {
        GoodsResponse d;
        boolean z;
        String str;
        int i;
        List list;
        boolean z2;
        boolean z3 = true;
        if (com.android.efix.d.c(new Object[]{map}, this, b, false, 22953).f1422a) {
            return;
        }
        bn();
        com.xunmeng.pinduoduo.goods.model.aa aaVar = this.aM;
        Set<String> set = null;
        if (aaVar == null) {
            d = null;
        } else {
            d = aaVar.d();
        }
        k kVar = this.g;
        if (kVar != null && kVar.a(d, map)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.aQ = true;
        }
        k kVar2 = this.g;
        if (kVar2 != null) {
            kVar2.C(this.e);
            SkuSection g = com.xunmeng.pinduoduo.sku.n.t.g(this.aM);
            ISkuView iSkuView = this.h;
            List<String> e = this.g.e();
            Map<String, List<SkuItem>> f = this.g.f();
            if (g != null && g.getSkuPriceShow() == 1 && !this.e) {
                z2 = true;
            } else {
                z2 = false;
            }
            iSkuView.z(e, f, z2);
        }
        M();
        this.h.F(!this.p);
        this.h.D(X(), I());
        ac(false);
        this.h.B(Y(false));
        this.h.E(by(), bw(), bz());
        this.h.Q(L());
        this.h.R(bo(), com.xunmeng.pinduoduo.sku.n.t.f(this.aM));
        this.h.Y();
        this.h.Z(Q(), R());
        k kVar3 = this.g;
        if (kVar3 != null && kVar3.w()) {
            this.h.G(false);
        }
        if (!TextUtils.isEmpty(this.q)) {
            this.h.N(this.q);
        }
        if (aA()) {
            bJ();
        }
        if (this.aQ) {
            com.xunmeng.pinduoduo.interfaces.c cVar = this.aN;
            if (cVar != null) {
                str = cVar.getSkuId();
            } else {
                str = null;
            }
            com.xunmeng.pinduoduo.interfaces.c cVar2 = this.aN;
            if (cVar2 != null) {
                i = (int) cVar2.getGoodsNumber();
            } else {
                i = -1;
            }
            if (com.xunmeng.pinduoduo.sku.a.b.f() && i <= 1) {
                int e2 = com.xunmeng.pinduoduo.basekit.commonutil.b.e(F("_oc_goods_number"), 0);
                Logger.logI("SkuPresenterImpl", "[defaultGoodsNumber] ocGoodsNumber:" + e2, "0");
                if (e2 > 1) {
                    i = e2;
                }
            }
            bm(i);
            if (TextUtils.isEmpty(str) && d != null && com.xunmeng.pinduoduo.sku.a.b.e()) {
                str = D("sku_id");
                if (!TextUtils.isEmpty(str) && !G(str, d)) {
                    ActivityToastUtil.showActivityToastWithWindow(this.c, O(), D("sku_not_exit_toast"));
                    z3 = false;
                }
            }
            if (TextUtils.isEmpty(str)) {
                GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.aM);
                if (a2 != null && a2.getSelectSkuId() != 0) {
                    str = String.valueOf(a2.getSelectSkuId());
                }
                k kVar4 = this.g;
                if (kVar4 != null && kVar4.s() && (list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(a2).h(ay.f20875a).j(null)) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                    str = ((SkuEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getSku_id();
                }
            }
            if (z3) {
                bl(str);
            }
        }
        this.aQ = false;
        k kVar5 = this.g;
        if (kVar5 != null) {
            set = kVar5.l();
        }
        this.h.H(set);
    }

    private void bl(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, b, false, 22960).f1422a) {
            return;
        }
        List<SkuItem> list = null;
        if (!TextUtils.isEmpty(str)) {
            k kVar = this.g;
            if (kVar != null) {
                list = kVar.p(str);
            }
            if (list != null) {
                bp(list, true);
                return;
            }
            return;
        }
        k kVar2 = this.g;
        if (kVar2 != null) {
            list = kVar2.q();
        }
        if (list != null) {
            bp(list, true);
        }
    }

    private void bm(int i) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 22963).f1422a && i > 0) {
            this.h.L(Math.min(i, A()));
        }
    }

    private void bn() {
        com.xunmeng.pinduoduo.sku.h.a.c = true;
    }

    private long bo() {
        SkuEntity skuEntity;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 22969);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        long j = 0;
        if (!this.e) {
            return 0L;
        }
        k kVar = this.g;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        if (skuEntity != null) {
            j = skuEntity.getNormalSavePrice();
        } else {
            GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.aM);
            if (a2 != null) {
                j = a2.getUnSelectSavePrice();
            }
        }
        return j * this.d;
    }

    private void bp(List<SkuItem> list, boolean z) {
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 22982).f1422a) {
            return;
        }
        k kVar = this.g;
        if (kVar != null) {
            kVar.c(list, z);
        }
        k kVar2 = this.g;
        z2 = (kVar2 == null || !bh(kVar2.h())) ? false : false;
        if (z2) {
            bi();
            bj();
        }
        if (this.h != null) {
            M();
            this.h.G(z2);
            this.h.D(X(), I());
            bc();
            this.h.Q(L());
            this.h.R(bo(), com.xunmeng.pinduoduo.sku.n.t.f(this.aM));
            this.h.E(by(), bw(), bz());
            this.h.Y();
            this.h.Z(Q(), R());
            if (list != null && !list.isEmpty()) {
                this.h.M((SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
            }
        }
    }

    private String bq(SkuEntity skuEntity) {
        List<SpecsEntity> specs;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity}, this, b, false, 22996);
        if (c.f1422a) {
            return (String) c.b;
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

    private CharSequence br(SkuEntity skuEntity, boolean z, long j) {
        long group_price;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity, new Byte(z ? (byte) 1 : (byte) 0), new Long(j)}, this, b, false, 23010);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        if (skuEntity == null) {
            return com.pushsdk.a.d;
        }
        if (this.e) {
            group_price = skuEntity.getNormal_price();
        } else if (z) {
            group_price = skuEntity.getOld_group_price();
        } else {
            group_price = skuEntity.getGroup_price();
        }
        return SourceReFormat.regularFormatPrice(group_price + j);
    }

    private CharSequence bt(GoodsEntity goodsEntity) {
        SkuEntity skuEntity;
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{goodsEntity}, this, b, false, 23033);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        k kVar = this.g;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        com.xunmeng.pinduoduo.sku_service.entity.a bN = bN();
        if (bN != null) {
            return bu(bN);
        }
        if (skuEntity == null) {
            long min_on_sale_group_price = goodsEntity.getMin_on_sale_group_price();
            long max_on_sale_group_price = goodsEntity.getMax_on_sale_group_price();
            long bI = bI(true);
            long j = min_on_sale_group_price + bI;
            long j2 = max_on_sale_group_price + bI;
            StringBuilder sb = new StringBuilder();
            sb.append(SourceReFormat.regularFormatPrice(j));
            if (j2 > j) {
                sb.append("-");
                sb.append(SourceReFormat.regularFormatPrice(j2));
            }
            return bv(null, "¥", sb.toString(), null);
        }
        long group_price = skuEntity.getGroup_price() + bI(true);
        if (this.d > 1) {
            str = this.d + "件";
        } else if (this.bb && !this.e) {
            str = skuEntity.getGroupPricePrefixForIndirectSelector();
        } else {
            str = null;
        }
        return bv(str, "¥", SourceReFormat.regularFormatPrice(this.d * group_price), null);
    }

    private CharSequence bu(com.xunmeng.pinduoduo.sku_service.entity.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, this, b, false, 23037);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        return bv(aVar.f21742a, aVar.b, aVar.c, aVar.d);
    }

    private String bw() {
        SkuEntity skuEntity;
        String str;
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23054);
        if (c.f1422a) {
            return (String) c.b;
        }
        com.xunmeng.pinduoduo.goods.model.aa aaVar = this.aM;
        if (aaVar != null && aaVar.d() != null) {
            k kVar = this.g;
            Map<String, SkuItem> map = null;
            if (kVar != null) {
                skuEntity = kVar.h();
            } else {
                skuEntity = null;
            }
            if (skuEntity != null) {
                str = skuEntity.getThumb_url();
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                k kVar2 = this.g;
                if (kVar2 != null) {
                    map = kVar2.g();
                }
                if (map != null) {
                    Iterator<Map.Entry<String, SkuItem>> it = map.entrySet().iterator();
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
                    k kVar3 = this.g;
                    SkuEntity n = kVar3.n(kVar3.g(), true);
                    if (n != null) {
                        str = n.getThumb_url();
                    }
                }
            }
            if (TextUtils.isEmpty(str)) {
                str = bx();
            }
            this.aO = str;
            return str;
        }
        return com.pushsdk.a.d;
    }

    private String bx() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23055);
        if (c.f1422a) {
            return (String) c.b;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.aM);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        String k = this.aM.k();
        if (TextUtils.isEmpty(k)) {
            k = a2.getHd_thumb_url();
        }
        if (TextUtils.isEmpty(k)) {
            return a2.getThumb_url();
        }
        return k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long A() {
        SkuEntity skuEntity;
        GroupEntity j;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 22936);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        long j2 = 100000;
        k kVar = this.g;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        if (skuEntity != null) {
            long staticLimitQuantity = skuEntity.getStaticLimitQuantity();
            if (100000 > staticLimitQuantity && staticLimitQuantity > 0) {
                j2 = staticLimitQuantity;
            }
            if (bg()) {
                long defaultQuantity = skuEntity.getDefaultQuantity();
                if (j2 > defaultQuantity && defaultQuantity > 0) {
                    this.n = Math.max(skuEntity.getDefaultQuantity(), this.n);
                    Logger.logI("SkuPresenterImpl", "[getOrderLimit fake]:" + this.n, "0");
                    this.k = true;
                    if (this.m) {
                        Logger.logI("SkuPresenterImpl", "[getOrderLimit real]:" + this.n, "0");
                        return this.n;
                    }
                }
            } else if (j2 > skuEntity.getQuantity() && skuEntity.getQuantity() > 0) {
                j2 = skuEntity.getQuantity();
            }
        } else {
            com.xunmeng.pinduoduo.goods.model.aa aaVar = this.aM;
            if (aaVar != null && (j = aaVar.j(this.e)) != null && 100000 > j.getOrder_limit()) {
                j2 = j.getOrder_limit();
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Vq\u0005\u0007%d", "0", Long.valueOf(j2));
        return j2;
    }

    boolean B() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 22939);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        k kVar = this.g;
        return kVar != null && kVar.h() == null;
    }

    public String D(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, b, false, 22951);
        if (c.f1422a) {
            return (String) c.b;
        }
        Map<String, String> map = this.aK;
        if (map != null) {
            return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void D_(String str, String str2) {
        SkuItem skuItem;
        if (com.android.efix.d.c(new Object[]{str, str2}, this, b, false, 23046).f1422a) {
            return;
        }
        k kVar = this.g;
        if (kVar != null) {
            skuItem = kVar.b(str, str2);
        } else {
            skuItem = null;
        }
        ae(true, false, skuItem);
    }

    public void E(GoodsDetailTransition goodsDetailTransition, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{goodsDetailTransition, map}, this, b, false, 22952).f1422a) {
            return;
        }
        if (goodsDetailTransition == null) {
            goodsDetailTransition = new GoodsDetailTransition(false, false);
        }
        this.e = goodsDetailTransition.isSingle();
        this.aL = goodsDetailTransition.getSourceChannel();
        if (goodsDetailTransition instanceof GoodsDetailTransitionExt) {
            GoodsDetailTransitionExt goodsDetailTransitionExt = (GoodsDetailTransitionExt) goodsDetailTransition;
            this.aJ = goodsDetailTransitionExt.getTransitionMap();
            this.aK = goodsDetailTransitionExt.getSkuPassMap();
        }
        bk(map);
    }

    public String F(String str) {
        Map<String, String> ocMap;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, b, false, 22954);
        if (c.f1422a) {
            return (String) c.b;
        }
        com.xunmeng.pinduoduo.interfaces.c cVar = this.aN;
        if (cVar == null || (ocMap = cVar.getOcMap()) == null) {
            return null;
        }
        return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(ocMap, str);
    }

    public boolean G(String str, GoodsEntity goodsEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, goodsEntity}, this, b, false, 22955);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<SkuEntity> sku = goodsEntity.getSku();
        if (!TextUtils.isEmpty(str) && sku != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(sku);
            while (V.hasNext()) {
                SkuEntity skuEntity = (SkuEntity) V.next();
                if (skuEntity != null && TextUtils.equals(str, skuEntity.getSku_id()) && H(skuEntity)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean H(SkuEntity skuEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity}, this, b, false, 22957);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return skuEntity != null && skuEntity.getIs_onsale() == 1 && skuEntity.getQuantity() > 0;
    }

    public SkuIcon I() {
        SkuEntity skuEntity;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 22958);
        if (c.f1422a) {
            return (SkuIcon) c.b;
        }
        k kVar = this.g;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        if (skuEntity == null) {
            return null;
        }
        return skuEntity.getSkuPreIcon();
    }

    public void J() {
        Map<String, SkuItem> map;
        if (com.android.efix.d.c(new Object[0], this, b, false, 22964).f1422a) {
            return;
        }
        if (this.aP.hasMessages(0)) {
            this.aP.removeMessages(0);
        }
        if (this.aP.hasMessages(1)) {
            this.aP.removeMessages(1);
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).removeCallbacks(this.aV);
        MessageCenter.getInstance().unregister(this, BotMessageConstants.PHOTO_BROWSE_PAGE_CHANGE);
        com.xunmeng.pinduoduo.goods.model.aa aaVar = this.aM;
        if (aaVar != null) {
            k kVar = this.g;
            if (kVar != null) {
                map = kVar.g();
            } else {
                map = null;
            }
            aaVar.l(map);
        }
    }

    public String L() {
        SkuEntity skuEntity;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 22971);
        if (c.f1422a) {
            return (String) c.b;
        }
        k kVar = this.g;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        if (skuEntity == null) {
            return com.pushsdk.a.d;
        }
        return skuEntity.getSkuPreSaleTip();
    }

    public void M() {
        SkuEntity skuEntity;
        if (com.android.efix.d.c(new Object[0], this, b, false, 22972).f1422a) {
            return;
        }
        k kVar = this.g;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        if (skuEntity != null && skuEntity.getSideCarLabels() != null && !this.aZ) {
            this.ba = com.xunmeng.pinduoduo.sku.a.b.h();
            this.aZ = true;
        }
    }

    public CharSequence N(TextView textView) {
        SkuEntity skuEntity;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView}, this, b, false, 22973);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        if (!this.ba) {
            return com.pushsdk.a.d;
        }
        k kVar = this.g;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        if (skuEntity == null) {
            return com.pushsdk.a.d;
        }
        try {
            return S((List) JSONFormatUtils.getGson().fromJson(skuEntity.getSideCarLabels(), new TypeToken<List<com.xunmeng.pinduoduo.sku.c.f>>() { // from class: com.xunmeng.pinduoduo.sku.i_5$4
            }.getType()), textView);
        } catch (Exception e) {
            Logger.e("SkuPresenterImpl", e);
            return com.pushsdk.a.d;
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public Window O() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23041);
        if (c.f1422a) {
            return (Window) c.b;
        }
        return this.h.O();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public View P() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23042);
        if (c.f1422a) {
            return (View) c.b;
        }
        return this.h.P();
    }

    public String Q() {
        com.xunmeng.pinduoduo.goods.model.aa aaVar;
        com.xunmeng.pinduoduo.sku_service.entity.d skuLegoTemplateInfo;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 22975);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (com.xunmeng.pinduoduo.sku.a.b.k() && (aaVar = this.aM) != null) {
            Object g = aaVar.g("require_extra_transmission");
            JsonElement jsonElement = null;
            if (g instanceof JsonElement) {
                jsonElement = (JsonElement) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.sku_service.entity.f) JSONFormatUtils.fromJson(((JsonElement) g).getAsJsonObject(), com.xunmeng.pinduoduo.sku_service.entity.f.class)).h(az.f20876a).h(ba.f20880a).h(bb.f20881a).j(null);
            }
            if (jsonElement == null) {
                IntegrationRenderResponse c2 = com.xunmeng.pinduoduo.sku.n.t.c(this.aM);
                if ((c2 instanceof SkuResponse) && (skuLegoTemplateInfo = ((SkuResponse) c2).getSkuLegoTemplateInfo()) != null && skuLegoTemplateInfo.f21746a != null) {
                    jsonElement = skuLegoTemplateInfo.f21746a.c;
                }
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("neck_bar_vo", JSONFormatUtils.jsonElementToJSONObject(jsonElement));
                return jSONObject.toString();
            } catch (Exception e) {
                Logger.logI("SkuPresenterImpl", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
        }
        return com.pushsdk.a.d;
    }

    public String R() {
        com.xunmeng.pinduoduo.goods.model.aa aaVar;
        com.xunmeng.pinduoduo.sku_service.entity.d skuLegoTemplateInfo;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 22976);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (com.xunmeng.pinduoduo.sku.a.b.k() && (aaVar = this.aM) != null) {
            Object g = aaVar.g("require_extra_transmission");
            if (g instanceof JsonElement) {
                String w = this.aM.w();
                b.a aVar = (b.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.sku_service.entity.f) JSONFormatUtils.fromJson(((JsonElement) g).getAsJsonObject(), com.xunmeng.pinduoduo.sku_service.entity.f.class)).h(bc.f20882a).h(bd.f20883a).h(am.f20863a).j(null);
                if (aVar != null && !TextUtils.isEmpty(aVar.b) && !TextUtils.isEmpty(aVar.f21744a)) {
                    return aVar.f21744a;
                }
                if (w != null && !TextUtils.isEmpty(w) && aVar != null && !TextUtils.isEmpty(aVar.b)) {
                    return com.xunmeng.pinduoduo.goods.helper.e.d(w).b(aVar.b);
                }
            }
            IntegrationRenderResponse c2 = com.xunmeng.pinduoduo.sku.n.t.c(this.aM);
            if ((c2 instanceof SkuResponse) && (skuLegoTemplateInfo = ((SkuResponse) c2).getSkuLegoTemplateInfo()) != null && skuLegoTemplateInfo.f21746a != null) {
                b.a aVar2 = skuLegoTemplateInfo.f21746a.b;
                if (aVar2 != null && !TextUtils.isEmpty(aVar2.b) && !TextUtils.isEmpty(aVar2.f21744a)) {
                    com.xunmeng.pinduoduo.sku.c.c cVar = new com.xunmeng.pinduoduo.sku.c.c();
                    cVar.f20910a = aVar2.b;
                    cVar.b = aVar2.f21744a;
                    com.xunmeng.pinduoduo.sku.n.s.b().putString("NORMAL_SKU_TOP_LEGO_TEMPLATE_ENTITY", JSONFormatUtils.toJson(cVar));
                    return aVar2.f21744a;
                }
                return com.xunmeng.pinduoduo.sku.n.s.k("NORMAL_SKU_TOP_LEGO_TEMPLATE_ENTITY", 2);
            }
        }
        return com.pushsdk.a.d;
    }

    public CharSequence S(List<com.xunmeng.pinduoduo.sku.c.f> list, TextView textView) {
        int dip2px;
        boolean z = true;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, textView}, this, b, false, 22980);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        if (list != null && !list.isEmpty() && textView != null) {
            StringBuilder sb = new StringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.sku.c.f fVar = (com.xunmeng.pinduoduo.sku.c.f) V.next();
                if (fVar != null) {
                    String str = fVar.e;
                    String str2 = fVar.b;
                    int i = fVar.c;
                    int i2 = fVar.d;
                    if (!TextUtils.isEmpty(str2) && i > 0 && i2 > 0) {
                        sb.append("#");
                    } else if (!TextUtils.isEmpty(str)) {
                        sb.append(str);
                    }
                }
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb.toString());
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            int i3 = 0;
            while (V2.hasNext()) {
                com.xunmeng.pinduoduo.sku.c.f fVar2 = (com.xunmeng.pinduoduo.sku.c.f) V2.next();
                String str3 = fVar2.b;
                int i4 = fVar2.c;
                int i5 = fVar2.d;
                if (!TextUtils.isEmpty(str3) && i4 > 0 && i5 > 0) {
                    GlideCenterImageSpan.a l = new GlideCenterImageSpan.a().n(str3).k(ScreenUtil.dip2px(i4)).l(ScreenUtil.dip2px(i5));
                    if (z) {
                        dip2px = 0;
                    } else {
                        dip2px = ScreenUtil.dip2px(4.0f);
                    }
                    GlideCenterImageSpan glideCenterImageSpan = new GlideCenterImageSpan(textView, l.q(dip2px).r(ScreenUtil.dip2px(4.0f)), null);
                    int i6 = i3 + 1;
                    spannableStringBuilder.setSpan(glideCenterImageSpan, i3, i6, 33);
                    i3 = i6;
                } else {
                    String str4 = fVar2.e;
                    if (str4 != null && !TextUtils.isEmpty(str4)) {
                        int i7 = 0;
                        while (i7 < com.xunmeng.pinduoduo.aop_defensor.l.m(str4)) {
                            int i8 = i3 + i7;
                            i7++;
                            int i9 = i3 + i7;
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.util.r.b(fVar2.f, -1)), i8, i9, 33);
                            if (fVar2.g > 0) {
                                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(fVar2.g)), i8, i9, 33);
                            }
                        }
                        i3 += com.xunmeng.pinduoduo.aop_defensor.l.m(str4);
                    }
                }
                z = false;
            }
            return spannableStringBuilder;
        }
        return com.pushsdk.a.d;
    }

    public void T(SkuSrvItem skuSrvItem) {
        if (com.android.efix.d.c(new Object[]{skuSrvItem}, this, b, false, 22984).f1422a) {
            return;
        }
        k kVar = this.g;
        if (kVar != null) {
            kVar.A(skuSrvItem);
        }
        if (this.h != null) {
            M();
            this.h.K();
            this.h.G(false);
            this.h.D(X(), I());
            if (ay()) {
                bE();
            } else {
                this.h.B(Y(false));
            }
            ac(false);
            this.h.Q(L());
            this.h.E(by(), bw(), bz());
            this.h.Y();
            this.h.Z(Q(), R());
        }
    }

    public List<SkuSrvItem> U() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 22986);
        if (c.f1422a) {
            return (List) c.b;
        }
        k kVar = this.g;
        if (kVar != null) {
            return kVar.y();
        }
        return null;
    }

    public List<SkuSrvItem> V(List<SkuSrvItem> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, b, false, 22990);
        if (c.f1422a) {
            return (List) c.b;
        }
        k kVar = this.g;
        if (kVar != null) {
            return kVar.z(list);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int W(List<com.xunmeng.pinduoduo.sku.c.b> list, String str, boolean z) {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, str, new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 22991);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        k kVar = this.g;
        if (kVar != null) {
            i = kVar.m(list, str, z);
        } else {
            i = -1;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.sku.c.b bVar = (com.xunmeng.pinduoduo.sku.c.b) V.next();
            SkuEntity skuEntity = bVar.d;
            bVar.c = br(skuEntity, false, 0L).toString();
            bVar.e = bq(skuEntity);
            if (skuEntity != null) {
                bVar.f = skuEntity.getSku_id();
            }
        }
        return i;
    }

    public String X() {
        List<String> list;
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 22997);
        if (c.f1422a) {
            return (String) c.b;
        }
        k kVar = this.g;
        if (kVar != null && kVar.i()) {
            z = true;
        }
        k kVar2 = this.g;
        List<String> list2 = null;
        if (kVar2 != null) {
            list = kVar2.k(z);
        } else {
            list = null;
        }
        if (list == null || list.isEmpty()) {
            k kVar3 = this.g;
            if (kVar3 != null) {
                list2 = kVar3.e();
            }
            list = list2;
        }
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            if (z) {
                sb.append(ImString.get(R.string.app_sku_selection_text_selected));
            } else {
                sb.append(ImString.get(R.string.app_sku_selection_text_selecting));
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                sb.append(' ');
                sb.append((String) V.next());
            }
            SkuSrvItem x = this.g.x();
            if (x != null) {
                sb.append("；");
                sb.append(x.getDesc());
            }
            return sb.toString();
        }
        return com.pushsdk.a.d;
    }

    public CharSequence Y(boolean z) {
        SkuEntity skuEntity;
        long min_on_sale_group_price;
        long max_on_sale_group_price;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 22999);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        com.xunmeng.pinduoduo.goods.model.aa aaVar = this.aM;
        if (aaVar != null && aaVar.d() != null) {
            GoodsResponse d = this.aM.d();
            if (com.xunmeng.pinduoduo.sku.n.k.m(this.aM, 25)) {
                return bs();
            }
            if (ay()) {
                return bt(d);
            }
            k kVar = this.g;
            if (kVar != null) {
                skuEntity = kVar.h();
            } else {
                skuEntity = null;
            }
            StringBuilder sb = new StringBuilder();
            if (!this.e && d.getPriceStyle() == 3) {
                sb.append(d.getPricePrefix());
                sb.append(' ');
            }
            sb.append("¥ ");
            long bI = bI(true);
            if (skuEntity == null) {
                if (this.e) {
                    min_on_sale_group_price = d.getMin_on_sale_normal_price();
                    max_on_sale_group_price = d.getMax_on_sale_normal_price();
                } else if (z) {
                    min_on_sale_group_price = d.getOld_min_on_sale_group_price();
                    max_on_sale_group_price = d.getOld_max_on_sale_group_price();
                } else {
                    min_on_sale_group_price = d.getMin_on_sale_group_price();
                    max_on_sale_group_price = d.getMax_on_sale_group_price();
                }
                long j = min_on_sale_group_price + bI;
                long j2 = max_on_sale_group_price + bI;
                sb.append(SourceReFormat.regularFormatPrice(j));
                if (j2 > j) {
                    sb.append("-");
                    sb.append(SourceReFormat.regularFormatPrice(j2));
                }
            } else {
                sb.append(br(skuEntity, z, bI));
            }
            return sb;
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.sku.n.q.a
    public boolean a(String str, String str2) {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, b, false, 23167);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        this.aU.c = str;
        this.aU.d = str2;
        ISkuView iSkuView = this.h;
        if (iSkuView != null) {
            z = iSkuView.J(this.aU);
        } else {
            z = false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wa\u0005\u0007%s\u0005\u0007%s\u0005\u0007%b", "0", str, str2, Boolean.valueOf(z));
        if (z) {
            return true;
        }
        ISkuView iSkuView2 = this.h;
        if (iSkuView2 != null) {
            iSkuView2.I();
        }
        return false;
    }

    public Map<String, List<SkuItem>> aB() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23179);
        if (c.f1422a) {
            return (Map) c.b;
        }
        k kVar = this.g;
        if (kVar == null) {
            return null;
        }
        return kVar.f();
    }

    public void aC() {
        SkuEntity skuEntity;
        if (com.android.efix.d.c(new Object[0], this, b, false, 23180).f1422a) {
            return;
        }
        if (this.aP.hasMessages(1)) {
            this.aP.removeMessages(1);
        }
        if (this.bb && !this.e && this.d <= 1) {
            k kVar = this.g;
            if (kVar != null) {
                skuEntity = kVar.h();
            } else {
                skuEntity = null;
            }
            if (skuEntity != null) {
                bO();
            } else {
                bP();
            }
        }
    }

    public boolean aD() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23196);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.bb && ab() && !this.e && this.d == 1;
    }

    public List<PayButtonContent> aE() {
        com.xunmeng.pinduoduo.sku_service.entity.e skuPayButton;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23200);
        if (c.f1422a) {
            return (List) c.b;
        }
        SkuSection g = com.xunmeng.pinduoduo.sku.n.t.g(this.aM);
        if (g != null && (skuPayButton = g.getSkuPayButton()) != null) {
            return skuPayButton.a();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aF(String str, SkuEntity skuEntity, View view) {
        aj(str, null, skuEntity);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void aG(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 23202).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.l.b.b(this, i);
    }

    @Override // com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.a
    public void aH() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 23203).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.view.a.a(this);
    }

    public boolean ab() {
        SkuEntity skuEntity;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23065);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        k kVar = this.g;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        return (!this.bb || skuEntity == null || skuEntity.getGroupTipEndTime() == 0) ? false : true;
    }

    public void ac(boolean z) {
        SkuEntity skuEntity;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 23067).f1422a) {
            return;
        }
        if (this.aP.hasMessages(0)) {
            this.aP.removeMessages(0);
        }
        k kVar = this.g;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        com.xunmeng.pinduoduo.goods.model.aa aaVar = this.aM;
        if (aaVar == null) {
            this.h.C(0, null, bA(z));
        } else if (com.xunmeng.pinduoduo.sku.n.k.m(aaVar, 25)) {
            String bC = bC(skuEntity);
            if (!TextUtils.isEmpty(bC)) {
                this.h.C(6, bC, bA(z));
            } else {
                this.h.C(0, null, bA(z));
            }
        } else if (!this.bb ? ay() : !(!ay() || bN() == null)) {
            bE();
            this.h.T(bG());
        } else if (bD()) {
            this.h.C(0, null, bA(z));
            this.h.T(bG());
        } else {
            be beVar = new be(this.h, this.aM, skuEntity, bA(z), Y(false), Y(true), this.aP);
            if (this.e || !beVar.a()) {
                this.h.C(0, null, bA(z));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void ad() {
        GoodsResponse a2;
        GroupEntity j;
        SkuEntity skuEntity;
        if (com.android.efix.d.c(new Object[0], this, b, false, 23089).f1422a || (a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.aM)) == null || (j = this.aM.j(this.e)) == null) {
            return;
        }
        String goods_id = a2.getGoods_id();
        int i = (int) this.d;
        if (i <= 0) {
            ActivityToastUtil.showActivityToastWithWindow(this.c, this.h.O(), ImString.get(R.string.app_sku_checkout_goods_empty_error));
            return;
        }
        k kVar = this.g;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        bL(bK(skuEntity), j, goods_id, i);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void ae(Boolean bool, boolean z, SkuItem... skuItemArr) {
        k kVar;
        Boolean bool2;
        boolean z2;
        if (!com.android.efix.d.c(new Object[]{bool, new Byte(z ? (byte) 1 : (byte) 0), skuItemArr}, this, b, false, 22968).f1422a && (kVar = this.g) != null && !kVar.s()) {
            if (skuItemArr != null) {
                for (SkuItem skuItem : skuItemArr) {
                    this.g.d(skuItem, bool, z);
                    if (bool == null) {
                        if (skuItem.status == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        bool2 = Boolean.valueOf(z2);
                    } else {
                        bool2 = bool;
                    }
                    if (!com.xunmeng.pinduoduo.aop_defensor.p.g(bool2)) {
                        Logger.logD("SkuPresenterImpl", "desc：" + skuItem.desc, "0");
                        EventTrackSafetyUtils.with(this.c).appendSafely("sku_content", skuItem.desc).pageElSn(3542355).click().track();
                    }
                }
            }
            boolean bh = bh(this.g.h());
            if (bh) {
                bi();
                bj();
            }
            if (this.h != null) {
                M();
                this.h.K();
                this.h.G(bh);
                this.h.D(X(), I());
                bc();
                this.h.R(bo(), com.xunmeng.pinduoduo.sku.n.t.f(this.aM));
                this.h.E(by(), bw(), bz());
                this.h.Q(L());
                this.h.Y();
                this.h.Z(Q(), R());
                if (this.aI == 1) {
                    this.h.V();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String af(SkuItem skuItem) {
        SkuEntity skuEntity;
        SkuEntity skuEntity2;
        List<SpecsEntity> specs;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuItem}, this, b, false, 23039);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (skuItem == null) {
            return null;
        }
        k kVar = this.g;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        if (skuEntity != null && (specs = skuEntity.getSpecs()) != null && !specs.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
            while (V.hasNext()) {
                SpecsEntity specsEntity = (SpecsEntity) V.next();
                if (specsEntity != null && TextUtils.equals(specsEntity.getKey(), skuItem.key) && TextUtils.equals(skuItem.desc, specsEntity.getValue())) {
                    return skuEntity.getThumb_url();
                }
            }
        }
        Map<String, SkuItem> c2 = com.xunmeng.pinduoduo.arch.config.internal.util.b.a(skuItem.key, skuItem).c();
        k kVar2 = this.g;
        if (kVar2 != null) {
            skuEntity2 = kVar2.n(c2, false);
        } else {
            skuEntity2 = null;
        }
        if (skuEntity2 == null) {
            return null;
        }
        return skuEntity2.getThumb_url();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String l;
        if (com.android.efix.d.c(new Object[]{editable}, this, b, false, 23101).f1422a) {
            return;
        }
        if (editable == null) {
            l = null;
        } else {
            l = com.xunmeng.pinduoduo.aop_defensor.l.l(editable.toString());
        }
        this.f = l;
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String ag(SkuItem skuItem) {
        Map<String, SkuItem> map;
        SkuEntity skuEntity;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuItem}, this, b, false, 23040);
        if (c.f1422a) {
            return (String) c.b;
        }
        k kVar = this.g;
        if (kVar != null) {
            map = kVar.g();
        } else {
            map = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, skuItem.key, skuItem);
        k kVar2 = this.g;
        if (kVar2 != null) {
            skuEntity = kVar2.n(linkedHashMap, false);
        } else {
            skuEntity = null;
        }
        if (skuEntity == null) {
            return null;
        }
        return skuEntity.getThumb_url();
    }

    public void aj(String str, Map<String, String> map, SkuEntity skuEntity) {
        com.xunmeng.pinduoduo.goods.model.aa aaVar;
        if (!com.android.efix.d.c(new Object[]{str, map, skuEntity}, this, b, false, 23098).f1422a && (aaVar = this.aM) != null && aaVar.d() != null) {
            com.xunmeng.pinduoduo.sku.n.q.b(false, this.c, str, this.aM, null, skuEntity, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SkuEntity ak() {
        SkuEntity skuEntity;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23102);
        if (c.f1422a) {
            return (SkuEntity) c.b;
        }
        k kVar = this.g;
        SkuEntity skuEntity2 = null;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        if (skuEntity == null) {
            k kVar2 = this.g;
            if (kVar2 != null) {
                skuEntity2 = kVar2.t();
            }
            return skuEntity2;
        }
        return skuEntity;
    }

    public void al(com.xunmeng.pinduoduo.sku.m.i iVar) {
        if (com.android.efix.d.c(new Object[]{iVar}, this, b, false, 23103).f1422a) {
            return;
        }
        this.aS = iVar;
        if (this.h != null) {
            if (ay()) {
                bE();
            } else {
                this.h.B(Y(false));
            }
        }
    }

    public void am(SkuCarShop.SendType sendType) {
        if (com.android.efix.d.c(new Object[]{sendType}, this, b, false, 23104).f1422a) {
            return;
        }
        this.aT = sendType;
        if (this.h != null) {
            if (ay()) {
                bE();
            } else {
                this.h.B(Y(false));
            }
        }
    }

    public void an(boolean z) {
        k kVar;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 23106).f1422a && (kVar = this.g) != null) {
            kVar.r(z);
        }
    }

    public void ao(List<String> list, String str) {
        k kVar;
        if (!com.android.efix.d.c(new Object[]{list, str}, this, b, false, 23110).f1422a && (kVar = this.g) != null) {
            kVar.u(list, str);
        }
    }

    public String ap() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23122);
        if (c.f1422a) {
            return (String) c.b;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.aM);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        return a2.getGoods_name();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String aq() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23124);
        if (c.f1422a) {
            return (String) c.b;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.aM);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        return a2.getGoods_id();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String ar() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23141);
        if (c.f1422a) {
            return (String) c.b;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.aM);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        return a2.getMall_id();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String as() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23144);
        if (c.f1422a) {
            return (String) c.b;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.aM);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        return a2.getMall_sn();
    }

    public String at() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23156);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.sku.n.k.g(this.aM);
    }

    public void au(LinkedList<Pair<String, String>> linkedList) {
        k kVar;
        if (!com.android.efix.d.c(new Object[]{linkedList}, this, b, false, 23157).f1422a && (kVar = this.g) != null) {
            kVar.D(linkedList);
        }
    }

    public String av() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23159);
        if (c.f1422a) {
            return (String) c.b;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.sku.n.t.a(this.aM);
        if (a2 != null) {
            return a2.getPreviewShareLink();
        }
        return com.pushsdk.a.d;
    }

    public void aw(CombineGroup combineGroup) {
        Map<String, String> map;
        if (com.android.efix.d.c(new Object[]{combineGroup}, this, b, false, 23165).f1422a) {
            return;
        }
        this.e = false;
        long j = this.d;
        if (combineGroup != null && (this.aN instanceof PostcardExt)) {
            if (this.aJ == null) {
                this.aJ = new HashMap(2);
            }
            int groupType = combineGroup.getGroupType();
            if (groupType != 0) {
                if (groupType != 1) {
                    if (groupType == 2) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(this.aJ, "group_type", "2");
                    }
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.aJ, "group_type", "1");
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.aJ, "group_order_id", combineGroup.getGroupOrderId());
                }
            } else {
                this.aL = String.valueOf(1);
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.aJ, "group_order_id", combineGroup.getGroupOrderId());
            }
        }
        k kVar = this.g;
        if (kVar != null) {
            map = kVar.E();
        } else {
            map = null;
        }
        bk(map);
        this.h.L(j);
    }

    public Map<String, SkuItem> ax() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23170);
        if (c.f1422a) {
            return (Map) c.b;
        }
        k kVar = this.g;
        if (kVar != null) {
            return kVar.g();
        }
        return new HashMap();
    }

    public boolean ay() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23172);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !this.e && com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku.n.t.a(this.aM)).h(at.f20870a).h(au.f20871a).h(av.f20872a).j(0)) == 1;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.e
    public void handleMessage(Message message) {
        if (com.android.efix.d.c(new Object[]{message}, this, b, false, 22892).f1422a) {
            return;
        }
        if (message.what == 0) {
            ac(false);
        } else if (message.what == 1) {
            aC();
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        List<SkuItem> list;
        if (com.android.efix.d.c(new Object[]{message0}, this, b, false, 22890).f1422a) {
            return;
        }
        String str = message0.name;
        char c = 65535;
        if (com.xunmeng.pinduoduo.aop_defensor.l.i(str) == -562870152 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.PHOTO_BROWSE_PAGE_CHANGE)) {
            c = 0;
        }
        if (c == 0 && message0.payload.optInt("identify", 0) == com.xunmeng.pinduoduo.aop_defensor.l.q(this)) {
            if (message0.payload.optBoolean("destroy", false)) {
                k kVar = this.g;
                if (kVar != null) {
                    kVar.v();
                    return;
                }
                return;
            }
            int optInt = message0.payload.optInt("page");
            boolean optBoolean = message0.payload.optBoolean("default_mode");
            k kVar2 = this.g;
            if (kVar2 != null) {
                list = kVar2.o(optInt, optBoolean);
            } else {
                list = null;
            }
            this.j = true;
            bp(list, false);
            PLog.logD("SkuPresenterImpl", "page:" + optInt, "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(com.xunmeng.pinduoduo.goods.model.z zVar, com.xunmeng.pinduoduo.goods.model.aa aaVar, com.xunmeng.pinduoduo.interfaces.c cVar) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{zVar, aaVar, cVar}, this, b, false, 22897).f1422a) {
            return;
        }
        this.aM = aaVar;
        this.aN = cVar;
        k kVar = this.g;
        if (kVar != null) {
            kVar.F(aaVar);
        }
        SkuSection g = com.xunmeng.pinduoduo.sku.n.t.g(aaVar);
        if (g != null) {
            if (g.getConsultPromotionPrice() == 1) {
                z = true;
            }
            this.aY = z;
        }
        MessageCenter.getInstance().register(this, BotMessageConstants.PHOTO_BROWSE_PAGE_CHANGE);
    }

    @Override // com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.a
    public void w(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, b, false, 22911).f1422a) {
            return;
        }
        this.d = j;
        Logger.logI("SkuPresenterImpl", "onChanged : " + j, "0");
        this.h.R(bo(), com.xunmeng.pinduoduo.sku.n.t.f(this.aM));
        this.h.A(j);
        be();
        bc();
    }

    public void y() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 22923).f1422a || !this.k) {
            return;
        }
        PLog.logI("SkuPresenterImpl", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "onSkuChangeAntiClimb[mGoodsCount:%1$d][fakeSkuLimit:%2$d]", Long.valueOf(this.d), Long.valueOf(this.n)), "0");
        bf(new CMTCallback<com.xunmeng.pinduoduo.sku.c.d>() { // from class: com.xunmeng.pinduoduo.sku.aj.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20859a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.sku.c.d dVar) {
                SkuEntity skuEntity;
                boolean z;
                if (com.android.efix.d.c(new Object[]{new Integer(i), dVar}, this, f20859a, false, 22872).f1422a) {
                    return;
                }
                if (!com.xunmeng.pinduoduo.util.x.a(aj.this.c)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074UZ", "0");
                } else if (dVar == null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074V0", "0");
                } else {
                    if (aj.this.g != null) {
                        skuEntity = aj.this.g.h();
                    } else {
                        skuEntity = null;
                    }
                    if (skuEntity == null) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074V1", "0");
                    } else if (!TextUtils.equals(dVar.d, skuEntity.getSku_id())) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074V2", "0");
                    } else {
                        aj ajVar = aj.this;
                        if (dVar.f20911a == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ajVar.m = z;
                        aj.this.n = dVar.b;
                        if (aj.this.d > aj.this.n) {
                            aj ajVar2 = aj.this;
                            ajVar2.d = ajVar2.n;
                        }
                        PLog.logI("SkuPresenterImpl", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "onSkuChangeAntiClimb update[mGoodsCount:%1$d][fakeSkuLimit:%2$d][skuQuantityAntiClimbEnd:%3$b]", Long.valueOf(aj.this.d), Long.valueOf(aj.this.n), Boolean.valueOf(aj.this.m)), "0");
                        if (aj.this.h != null) {
                            aj.this.h.G(false);
                        }
                    }
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.a
    public void z(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 22927).f1422a) {
            return;
        }
        if (B()) {
            ActivityToastUtil.showActivityToastWithWindow(this.c, this.h.O(), ImString.format(R.string.app_sku_order_group_limit, Long.valueOf(A())));
        } else {
            ActivityToastUtil.showActivityToastWithWindow(this.c, this.h.O(), ImString.format(R.string.app_sku_order_limit, Long.valueOf(A())));
        }
    }

    private void bd(final long j) {
        com.xunmeng.pinduoduo.goods.model.aa aaVar;
        GoodsResponse goodsResponse;
        final SkuEntity h;
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, b, false, 22915).f1422a || j <= 1 || (aaVar = this.aM) == null) {
            return;
        }
        if (this.g != null) {
            goodsResponse = aaVar.d();
        } else {
            goodsResponse = null;
        }
        if (goodsResponse == null || (h = this.g.h()) == null) {
            return;
        }
        if (h == this.s && j == this.aW) {
            return;
        }
        this.s = h;
        this.aW = j;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("goods_id", goodsResponse.getGoods_id());
            jSONObject.put("sku_id", h.getSku_id());
            jSONObject.put("normal_price", h.getNormal_price());
            jSONObject.put("mall_id", goodsResponse.getMall_id());
            jSONObject.put("mall_sn", goodsResponse.getMall_sn());
            jSONObject.put("cat_id", goodsResponse.getCat_id());
            jSONObject.put("cat_id1", goodsResponse.getCat_id_1());
            jSONObject.put("cat_id2", goodsResponse.getCat_id_2());
            jSONObject.put("cat_id3", goodsResponse.getCat_id_3());
            jSONObject.put("cat_id4", goodsResponse.getCat_id_4());
            jSONObject.put("options", com.xunmeng.pinduoduo.sku.n.c.j(goodsResponse.getOptions()));
            jSONObject.put("goods_type", goodsResponse.getGoods_type());
            jSONObject.put("event_type", goodsResponse.getEvent_type());
            jSONObject.put("oversea_type", goodsResponse.getOverseaType());
            jSONObject.put("vas_template_id", JSONFormatUtils.jsonElementToJSONObject(goodsResponse.getVasTemplateId()));
            GoodsEntity.GoodsActivity goodsActivity = goodsResponse.getGoodsActivity();
            if (goodsActivity != null) {
                jSONObject.put("activity_id", goodsActivity.getActivityId());
                jSONObject.put("activity_type", goodsActivity.getActivity_type());
                jSONObject.put("sub_activity_type", goodsActivity.getSubActivityType());
                jSONObject.put("activity_options", com.xunmeng.pinduoduo.sku.n.c.j(goodsActivity.getActivityOptions()));
                jSONObject.put("cost_type", goodsActivity.getCostType());
            }
            com.xunmeng.pinduoduo.goods.model.aa aaVar2 = this.aM;
            if (aaVar2 != null) {
                Postcard s = aaVar2.s();
                if (s != null) {
                    jSONObject.put("from_page", s.getPage_from());
                    String ocValue = s.getOcValue("_oc_mkt_domain");
                    if (!TextUtils.isEmpty(ocValue)) {
                        jSONObject.put("mkt_domain", ocValue);
                    }
                    Map<String, String> passMap = s.getPassMap();
                    if (passMap != null && passMap.containsKey("_oak_merchant_tag")) {
                        jSONObject.put("from_merchant_tag", com.xunmeng.pinduoduo.aop_defensor.l.h(passMap, "_oak_merchant_tag"));
                    }
                    Map<String, String> ocMap = s.getOcMap();
                    if (ocMap != null) {
                        for (Map.Entry<String, String> entry : ocMap.entrySet()) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                                jSONObject.put(key, value);
                            }
                        }
                    }
                }
                int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aM).h(ak.f20861a).h(al.f20862a).h(aw.f20873a).h(ax.f20874a).j(0));
                if (b2 != 0) {
                    jSONObject.put("activity_play_type", b2);
                }
            }
            jSONObject.put("sku_group_price", h.getGroup_price());
            jSONObject.put("goods_number", j);
        } catch (JSONException e) {
            Logger.e("SkuPresenterImpl", e);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Va", "0");
        HttpCall.get().requestTimeout(1500L).url(com.xunmeng.pinduoduo.sku.i.a.h()).method("POST").params(jSONObject.toString()).callback(new CMTCallback<SkuCouponEntity>() { // from class: com.xunmeng.pinduoduo.sku.aj.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20857a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: f */
            public void onResponseSuccess(int i, SkuCouponEntity skuCouponEntity) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), skuCouponEntity}, this, f20857a, false, 22868).f1422a || !com.xunmeng.pinduoduo.util.x.a(aj.this.c)) {
                    return;
                }
                aj.this.s = null;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Vb", "0");
                if (skuCouponEntity != null) {
                    if (TextUtils.equals(h.getSku_id(), skuCouponEntity.getSkuId())) {
                        h.getCacheCoupon().put((int) j, skuCouponEntity);
                        if (j == aj.this.d) {
                            aj.this.ac(true);
                            aj.this.h.B(aj.this.Y(false));
                            return;
                        }
                        return;
                    }
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074Vp\u0005\u0007%s\u0005\u0007%s", "0", h.getSku_id(), skuCouponEntity.getSkuId());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f20857a, false, 22879).f1422a) {
                    return;
                }
                aj.this.s = null;
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074VV", "0");
                if (j == aj.this.d) {
                    aj.this.ac(true);
                    aj.this.h.B(aj.this.Y(false));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f20857a, false, 22876).f1422a) {
                    return;
                }
                aj.this.s = null;
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074VK", "0");
                if (j == aj.this.d) {
                    aj.this.ac(true);
                    aj.this.h.B(aj.this.Y(false));
                }
            }
        }).build().execute();
    }

    private CharSequence bs() {
        com.xunmeng.pinduoduo.goods.model.aa aaVar;
        GoodsResponse d;
        SkuEntity skuEntity;
        long j;
        long j2;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 23017);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        if (this.e || (aaVar = this.aM) == null || !aaVar.e() || (d = this.aM.d()) == null) {
            return com.pushsdk.a.d;
        }
        k kVar = this.g;
        if (kVar != null) {
            skuEntity = kVar.h();
        } else {
            skuEntity = null;
        }
        if (skuEntity == null) {
            j = d.getMin_on_sale_group_price();
            j2 = d.getGoodsExpansionPrice();
        } else {
            long group_price = skuEntity.getGroup_price();
            long sku_expansion_price = skuEntity.getSku_expansion_price();
            j = group_price;
            j2 = sku_expansion_price;
        }
        String str = ImString.get(R.string.app_sku_earnest_price_prefix);
        SkuSection g = com.xunmeng.pinduoduo.sku.n.t.g(this.aM);
        if (g != null && !TextUtils.isEmpty(g.getPricePrefix())) {
            str = g.getPricePrefix();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(14, true), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ').append((CharSequence) "¥");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(20, true), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.e(0, ScreenUtil.dip2px(1.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) SourceReFormat.regularFormatPrice(j));
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(20, true), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.e(0, ScreenUtil.dip2px(1.0f)), length, spannableStringBuilder.length(), 33);
        if (j < j2) {
            spannableStringBuilder.append(' ');
            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            String str2 = ImString.get(R.string.app_sku_earnest_price_infix);
            spannableStringBuilder.append((CharSequence) str2);
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(18, true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(str2), spannableStringBuilder.length(), 33);
            spannableStringBuilder.append(' ');
            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) SourceReFormat.regularFormatPrice(j2));
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(20, true), length2, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.e(0, ScreenUtil.dip2px(1.0f)), length2, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    private CharSequence bv(String str, String str2, String str3, String str4) {
        int i;
        int i2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, str3, str4}, this, b, false, 23038);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append(" ");
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(str2);
            if (az()) {
                sb.append(" ");
            }
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append(" ");
            sb.append(str4);
        }
        String sb2 = sb.toString();
        SpannableString spannableString = new SpannableString(sb2);
        if (str != null && !TextUtils.isEmpty(str)) {
            int i3 = 17;
            if (com.xunmeng.pinduoduo.sku.n.c.m()) {
                if (az()) {
                    i3 = 18;
                } else {
                    i3 = 19;
                }
            }
            int indexOf = sb2.indexOf(str);
            spannableString.setSpan(new SkuPriceSizeSpan(i3, true, "prefix"), indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m(str) + indexOf, 33);
            spannableString.setSpan(new com.xunmeng.pinduoduo.widget.e(0, -ScreenUtil.dip2px(1.0f)), indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m(str) + indexOf, 33);
            int m = indexOf + com.xunmeng.pinduoduo.aop_defensor.l.m(str);
            spannableString.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), m, m + 1, 33);
        }
        int i4 = 22;
        if (str2 != null && !TextUtils.isEmpty(str2)) {
            if (com.xunmeng.pinduoduo.sku.n.c.m()) {
                if (az()) {
                    i2 = 18;
                } else {
                    i2 = 22;
                }
            } else {
                i2 = 19;
            }
            int indexOf2 = sb2.indexOf(str2);
            spannableString.setSpan(new SkuPriceSizeSpan(i2, true, "rmb"), indexOf2, com.xunmeng.pinduoduo.aop_defensor.l.m(str2) + indexOf2, 33);
            if (az()) {
                int m2 = indexOf2 + com.xunmeng.pinduoduo.aop_defensor.l.m(str2);
                spannableString.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(1.0f)), m2, m2 + 1, 33);
            }
        }
        if (str3 != null && !TextUtils.isEmpty(str3)) {
            if (az()) {
                i = 25;
            } else {
                i = 19;
            }
            if (com.xunmeng.pinduoduo.sku.n.c.m()) {
                if (az()) {
                    i4 = 25;
                }
                i = i4;
            }
            int indexOf3 = sb2.indexOf(str3);
            spannableString.setSpan(new SkuPriceSizeSpan(i, true, "price"), indexOf3, com.xunmeng.pinduoduo.aop_defensor.l.m(str3) + indexOf3, 33);
        }
        if (str4 != null && !TextUtils.isEmpty(str4)) {
            int i5 = 14;
            if (com.xunmeng.pinduoduo.sku.n.c.m()) {
                i5 = 16;
            }
            int indexOf4 = sb2.indexOf(str4);
            spannableString.setSpan(new SkuPriceSizeSpan(i5, true, "suffix"), indexOf4, com.xunmeng.pinduoduo.aop_defensor.l.m(str4) + indexOf4, 33);
            spannableString.setSpan(new com.xunmeng.pinduoduo.widget.e(0, -ScreenUtil.dip2px(2.0f)), indexOf4, com.xunmeng.pinduoduo.aop_defensor.l.m(str4) + indexOf4, 33);
            int i6 = indexOf4 - 1;
            spannableString.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(1.0f)), i6, i6 + 1, 33);
        }
        return spannableString;
    }

    public boolean aA() {
        return this.h instanceof n;
    }

    public boolean az() {
        return this.h instanceof x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public aj(Context context, ISkuView iSkuView) {
        this.c = context;
        this.g = new y(context, iSkuView.O(), this);
        this.h = iSkuView;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.a
    public void C(boolean z) {
    }

    public void x(int i) {
        this.aI = i;
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void ah(Map<String, EasyTransitionOptions.ViewAttrs> map, SkuItem skuItem) {
    }

    private SkuItem by() {
        return null;
    }

    private String bz() {
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.sku.view.GoodsNumberLayoutN.a
    public boolean K() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public com.xunmeng.pinduoduo.goods.model.aa aa() {
        return this.aM;
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public boolean ai() {
        return this.j;
    }
}
