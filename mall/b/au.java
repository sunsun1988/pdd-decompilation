package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.IEvent;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.VideoShootType;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.mall.MallFragment;
import com.xunmeng.pinduoduo.mall.entity.CustomMallInfo;
import com.xunmeng.pinduoduo.mall.entity.MallBrandAuthInfo;
import com.xunmeng.pinduoduo.mall.entity.MallCertificatedInfo;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.MallDecorationResponse;
import com.xunmeng.pinduoduo.mall.entity.PromotionDialogCouponInfo;
import com.xunmeng.pinduoduo.mall.entity.aw;
import com.xunmeng.pinduoduo.mall.holder.bx;
import com.xunmeng.pinduoduo.mall.holder.cz;
import com.xunmeng.pinduoduo.mall.holder.dg;
import com.xunmeng.pinduoduo.mall.holder.di;
import com.xunmeng.pinduoduo.mall.holder.new_star_head.CustomNestedScrollContainer;
import com.xunmeng.pinduoduo.mall.model.CouponInfoViewModel;
import com.xunmeng.pinduoduo.social.common.SocialConsts;
import com.xunmeng.pinduoduo.util.page_time.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class au extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17381a;
    private com.xunmeng.pinduoduo.mall.a.f N;
    private MallFragment O;
    private LayoutInflater P;
    private List<Object> Q;
    private final Map<Integer, Integer> R;
    private CustomMallInfo S;
    private String T;
    private final List<MallCombinationInfo.g> U;
    private com.xunmeng.pinduoduo.mall.entity.au V;
    private CustomNestedScrollContainer W;
    private MallBrandAuthInfo X;
    private MallCertificatedInfo Y;
    private MallDecorationResponse.FavoriteInfo Z;
    private MallCombinationInfo.k aa;
    private MallCombinationInfo.MallLivePreInfo ab;
    private com.xunmeng.pinduoduo.mall.holder.f ac;
    private com.xunmeng.pinduoduo.mall.holder.o ad;
    private com.xunmeng.pinduoduo.mall.holder.new_star_head.b ae;
    private di af;
    private boolean ag;
    private boolean ah;
    private boolean ai;
    private boolean aj;
    private boolean ak;
    private int al;
    private final List<Object> am;
    private final List<com.xunmeng.pinduoduo.mall.entity.ax> an;
    private final List<com.xunmeng.pinduoduo.mall.entity.ax> ao;
    private CouponInfoViewModel ap;
    private com.xunmeng.pinduoduo.mall.entity.aa aq;
    private boolean ar;
    private boolean as;
    private final View.OnClickListener at;
    private MallCombinationInfo au;
    private aw.a av;
    private aw.b aw;
    private aw.e ax;
    public Context b;
    public com.xunmeng.pinduoduo.mall.f.b c;
    public com.xunmeng.pinduoduo.mall.a.f d;
    public boolean e;

    private void aA() {
        if (!com.android.efix.d.c(new Object[0], this, f17381a, false, 9131).f1422a && this.S != null) {
            this.Q.add(com.xunmeng.pinduoduo.mall.holder.f.class);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.R, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1), 21);
        }
    }

    private void aB() {
        MallCombinationInfo mallCombinationInfo;
        List<com.xunmeng.pinduoduo.mall.entity.ba> notificationContents;
        boolean z = false;
        if (com.android.efix.d.c(new Object[0], this, f17381a, false, 9132).f1422a) {
            return;
        }
        this.Q.add(com.xunmeng.pinduoduo.mall.holder.f.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.R, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1), 21);
        if (this.ai) {
            return;
        }
        if (!this.U.isEmpty()) {
            this.Q.add(bx.class);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.R, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1), 20);
        }
        CustomMallInfo customMallInfo = this.S;
        if (customMallInfo != null && (notificationContents = customMallInfo.getNotificationContents()) != null && !notificationContents.isEmpty()) {
            this.Q.add(com.xunmeng.pinduoduo.mall.holder.bc.class);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.R, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1), 16);
        }
        if (this.ab != null && com.xunmeng.pinduoduo.mall.c.s.aq()) {
            this.Q.add(com.xunmeng.pinduoduo.mall.holder.k.class);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.R, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1), 23);
        }
        MallCombinationInfo mallCombinationInfo2 = this.au;
        if (mallCombinationInfo2 != null && mallCombinationInfo2.getMallBasicInfo() != null && this.au.getMallBasicInfo().f17543a != null && com.xunmeng.pinduoduo.mall.c.ag.g()) {
            z = true;
        }
        if (z) {
            JsonElement jsonElement = this.au.getMallBasicInfo().f17543a.c;
            if (jsonElement instanceof com.google.gson.g) {
                Iterator<JsonElement> it = jsonElement.getAsJsonArray().iterator();
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    if ((next instanceof JsonObject) && ((JsonObject) next).has("type")) {
                        int r = com.xunmeng.pinduoduo.basekit.util.l.r(next, "type");
                        if (r == 0) {
                            aw.a aVar = (aw.a) JSONFormatUtils.fromJson(next, aw.a.class);
                            this.av = aVar;
                            if (aVar != null) {
                                this.Q.add(29);
                                com.xunmeng.pinduoduo.aop_defensor.l.I(this.R, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1), 29);
                            }
                        } else if (r == 1) {
                            aw.b bVar = (aw.b) JSONFormatUtils.fromJson(next, aw.b.class);
                            this.aw = bVar;
                            if (bVar != null) {
                                this.Q.add(31);
                                com.xunmeng.pinduoduo.aop_defensor.l.I(this.R, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1), 31);
                            }
                        } else if (r == 2) {
                            aw.e eVar = (aw.e) JSONFormatUtils.fromJson(next, aw.e.class);
                            this.ax = eVar;
                            if (eVar != null) {
                                this.Q.add(30);
                                com.xunmeng.pinduoduo.aop_defensor.l.I(this.R, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1), 30);
                            }
                        } else {
                            Logger.logE("MallHeadAdapter", "[generateNonEmptyMallList] invalid type " + r, "0");
                        }
                    }
                }
            }
        }
        MallCombinationInfo.k kVar = this.aa;
        if (kVar != null && kVar.b()) {
            this.Q.add(com.xunmeng.pinduoduo.mall.holder.e.class);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.R, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1), 18);
        }
        if (this.ap != null && ((mallCombinationInfo = this.au) == null || mallCombinationInfo.bizExt == null || !this.au.bizExt.b())) {
            if (this.ap.c()) {
                this.Q.add(com.xunmeng.pinduoduo.mall.holder.o.class);
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.R, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1), 27);
            }
            if (this.ap.b()) {
                this.Q.add(com.xunmeng.pinduoduo.mall.holder.o.class);
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.R, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1), 24);
            }
        }
        MallCombinationInfo mallCombinationInfo3 = this.au;
        if (mallCombinationInfo3 != null && mallCombinationInfo3.serviceLabelCellInfo != null && this.au.serviceLabelCellInfo.isValid()) {
            this.Q.add(com.xunmeng.pinduoduo.mall.holder.c.a.class);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.R, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1), 28);
        }
        if (!this.am.isEmpty() && com.xunmeng.pinduoduo.mall.c.s.af()) {
            this.Q.add(dg.class);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.R, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1), 22);
        }
        MallCombinationInfo mallCombinationInfo4 = this.au;
        if (mallCombinationInfo4 != null && mallCombinationInfo4.platformDiscountCell != null && this.au.platformDiscountCell.e() && com.xunmeng.pinduoduo.mall.c.s.an()) {
            this.Q.add("MallHeadAdapter");
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.R, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1), 10001);
        }
    }

    private void aC(com.xunmeng.pinduoduo.mall.holder.f fVar) {
        if (com.android.efix.d.c(new Object[]{fVar}, this, f17381a, false, 9176).f1422a) {
            return;
        }
        fVar.h(this.au, this.S, this.ag, this.ah, this.al, this.X, this.an, this.ao, com.xunmeng.pinduoduo.aop_defensor.l.M(this.R));
        HashMap hashMap = new HashMap();
        if (this.ar) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "no_pic_v2", "1");
            com.xunmeng.pinduoduo.mall.entity.au auVar = this.V;
            if (auVar != null) {
                com.xunmeng.pinduoduo.util.page_time.g.d(auVar.m()).i(hashMap);
            }
            com.xunmeng.pinduoduo.util.page_time.f.a(fVar.itemView, new f.a(this) { // from class: com.xunmeng.pinduoduo.mall.b.aw

                /* renamed from: a  reason: collision with root package name */
                private final au f17384a;

                @Override // com.xunmeng.pinduoduo.util.page_time.f.a
                public void b() {
                    this.f17384a.s();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17384a = this;
                }
            });
        }
        com.xunmeng.pinduoduo.mall.entity.au auVar2 = this.V;
        if (auVar2 != null) {
            com.xunmeng.pinduoduo.util.page_time.g.d(auVar2.m()).o();
            com.xunmeng.pinduoduo.util.page_time.g.d(this.V.m()).y("app_mall_preload");
        }
        if (this.aj) {
            fVar.d(true);
        }
    }

    private void aD(com.xunmeng.pinduoduo.mall.holder.bc bcVar) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{bcVar}, this, f17381a, false, 9185).f1422a) {
            return;
        }
        bcVar.a(this.S.getNotificationContents(), (this.R.containsValue(18) || this.R.containsValue(24) || this.R.containsValue(27)) ? true : true);
        if (this.aj) {
            bcVar.d(true);
        }
    }

    private boolean aE() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17381a, false, 9190);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        CouponInfoViewModel couponInfoViewModel = this.ap;
        return couponInfoViewModel != null && couponInfoViewModel.c();
    }

    private void aF(com.xunmeng.pinduoduo.mall.holder.e eVar) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{eVar}, this, f17381a, false, 9200).f1422a) {
            return;
        }
        eVar.a(this.aa, (this.R.containsValue(24) || this.R.containsValue(27)) ? true : true);
        if (this.aj) {
            eVar.d(true);
        }
    }

    private void aG(RecyclerView.ViewHolder viewHolder) {
        boolean z = false;
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, f17381a, false, 9204).f1422a && (viewHolder instanceof bx)) {
            bx bxVar = (bx) viewHolder;
            bxVar.f(this.U, (this.R.containsValue(18) || this.R.containsValue(24) || this.R.containsValue(27) || this.R.containsValue(16)) ? true : true);
            if (this.aj) {
                bxVar.d(true);
            }
        }
    }

    private void aH(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, f17381a, false, 9206).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.mall.holder.k)) {
            com.xunmeng.pinduoduo.mall.holder.k kVar = (com.xunmeng.pinduoduo.mall.holder.k) viewHolder;
            kVar.a(this.ab);
            if (this.aj) {
                kVar.d(true);
            }
        }
    }

    private void aI(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, f17381a, false, 9208).f1422a && (viewHolder instanceof dg)) {
            dg dgVar = (dg) viewHolder;
            dgVar.a(this.am);
            com.xunmeng.pinduoduo.mall.a.f fVar = this.d;
            if (fVar != null) {
                fVar.c();
            }
            if (this.aj) {
                dgVar.d(true);
            }
        }
    }

    private void aJ(RecyclerView.ViewHolder viewHolder, int i) {
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f17381a, false, 9211).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.mall.holder.c.a)) {
            com.xunmeng.pinduoduo.mall.holder.c.a aVar = (com.xunmeng.pinduoduo.mall.holder.c.a) viewHolder;
            com.xunmeng.pinduoduo.mall.entity.au auVar = this.V;
            if (auVar != null) {
                aVar.b(this.au, auVar.l());
            }
            if (i == 1) {
                aVar.c();
            }
            if (this.aj) {
                aVar.d(true);
            }
        }
    }

    private void aK(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, f17381a, false, 9218).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.mall.holder.o)) {
            com.xunmeng.pinduoduo.mall.holder.o oVar = (com.xunmeng.pinduoduo.mall.holder.o) viewHolder;
            oVar.b(this.ap);
            if (this.aj || this.ak) {
                oVar.d(true);
            }
        }
    }

    private void aL() {
        com.xunmeng.pinduoduo.mall.holder.f fVar;
        if (!com.android.efix.d.c(new Object[0], this, f17381a, false, 9232).f1422a && (fVar = this.ac) != null) {
            fVar.k();
        }
    }

    private void ay() {
        if (com.android.efix.d.c(new Object[0], this, f17381a, false, 9126).f1422a) {
            return;
        }
        this.Q.clear();
        this.R.clear();
        if (this.e) {
            az();
        } else if (this.ai) {
            aA();
        } else {
            aB();
        }
    }

    private void az() {
        if (!com.android.efix.d.c(new Object[0], this, f17381a, false, 9129).f1422a && this.S != null) {
            this.Q.add(com.xunmeng.pinduoduo.mall.holder.new_star_head.b.class);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.R, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1), 25);
        }
    }

    public void A(int i, int i2, Object obj) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), obj}, this, f17381a, false, 9229).f1422a && i == 0 && i2 == 1111 && (obj instanceof Bundle)) {
            String string = ((Bundle) obj).getString("mall_id");
            if (!TextUtils.isEmpty(string) && com.xunmeng.pinduoduo.aop_defensor.l.R(string, this.V.l())) {
                aL();
            }
        }
    }

    public void C(String str) {
        String str2;
        if (com.android.efix.d.c(new Object[]{str}, this, f17381a, false, 9235).f1422a) {
            return;
        }
        if (this.c == null) {
            if (com.xunmeng.pinduoduo.mall.c.s.bb()) {
                this.c = new com.xunmeng.pinduoduo.mall.f.a(this.S.mall_id);
            } else {
                MallFragment mallFragment = this.O;
                if (mallFragment == null) {
                    str2 = null;
                } else {
                    str2 = mallFragment.bR;
                }
                this.c = new com.xunmeng.pinduoduo.mall.f.c(str, str2);
            }
        }
        this.c.a(this.b);
    }

    public void D(String str, MallDecorationResponse.FavoriteInfo favoriteInfo) {
        if (com.android.efix.d.c(new Object[]{str, favoriteInfo}, this, f17381a, false, 9238).f1422a) {
            return;
        }
        this.Z = favoriteInfo;
        com.xunmeng.pinduoduo.mall.holder.f fVar = this.ac;
        if (fVar != null) {
            fVar.j(str, favoriteInfo);
        }
        com.xunmeng.pinduoduo.mall.holder.new_star_head.b bVar = this.ae;
        if (bVar != null) {
            bVar.j(str, favoriteInfo);
        }
    }

    public void E(List<com.xunmeng.pinduoduo.mall.entity.ax> list, List<com.xunmeng.pinduoduo.mall.entity.ax> list2) {
        if (com.android.efix.d.c(new Object[]{list, list2}, this, f17381a, false, 9241).f1422a) {
            return;
        }
        if (list != null) {
            CollectionUtils.removeNull(list);
            this.an.addAll(list);
        }
        if (list2 != null) {
            CollectionUtils.removeNull(list2);
            this.ao.addAll(list2);
        }
    }

    public void H(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17381a, false, 9246).f1422a) {
            return;
        }
        this.ak = z;
        this.af.b(z);
    }

    public void I(int i, boolean z) {
        com.xunmeng.pinduoduo.mall.holder.f fVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0)}, this, f17381a, false, 9249).f1422a && (fVar = this.ac) != null && this.ah) {
            fVar.l(i, z);
        }
    }

    public void J(JSONObject jSONObject) {
        String str;
        CouponInfoViewModel couponInfoViewModel;
        PromotionDialogCouponInfo j;
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, f17381a, false, 9251).f1422a || jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("mall_id");
        String optString2 = jSONObject.optString("batch_sn");
        if (TextUtils.isEmpty(optString2)) {
            return;
        }
        com.xunmeng.pinduoduo.mall.entity.au auVar = this.V;
        if (auVar != null) {
            str = auVar.l();
        } else {
            str = com.pushsdk.a.d;
        }
        if (TextUtils.isEmpty(str) || !com.xunmeng.pinduoduo.aop_defensor.l.R(str, optString) || (couponInfoViewModel = this.ap) == null || (j = couponInfoViewModel.j()) == null) {
            return;
        }
        List<PromotionDialogCouponInfo.RegionPromotion> specialTypeRegionPromotionList = j.getSpecialTypeRegionPromotionList(2);
        List<PromotionDialogCouponInfo.RegionPromotion> specialTypeRegionPromotionList2 = j.getSpecialTypeRegionPromotionList(3);
        if (specialTypeRegionPromotionList == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(specialTypeRegionPromotionList);
        while (V.hasNext()) {
            PromotionDialogCouponInfo.RegionPromotion regionPromotion = (PromotionDialogCouponInfo.RegionPromotion) V.next();
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString2, regionPromotion.batchSn)) {
                this.d.r(regionPromotion);
            }
        }
        if (specialTypeRegionPromotionList2 == null) {
            return;
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(specialTypeRegionPromotionList2);
        while (V2.hasNext()) {
            PromotionDialogCouponInfo.RegionPromotion regionPromotion2 = (PromotionDialogCouponInfo.RegionPromotion) V2.next();
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString2, regionPromotion2.batchSn)) {
                this.d.r(regionPromotion2);
            }
        }
    }

    public void K() {
        if (com.android.efix.d.c(new Object[0], this, f17381a, false, 9261).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.mall.holder.o oVar = this.ad;
        if (oVar != null) {
            oVar.b(this.ap);
        }
        if (this.ae != null && com.xunmeng.pinduoduo.mall.c.s.v()) {
            this.ae.l();
        }
    }

    public void L() {
        if (com.android.efix.d.c(new Object[0], this, f17381a, false, 9270).f1422a) {
            return;
        }
        this.af.c();
    }

    public void M(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17381a, false, 9271).f1422a) {
            return;
        }
        this.as = z;
        com.xunmeng.pinduoduo.mall.holder.f fVar = this.ac;
        if (fVar != null) {
            fVar.m(z);
        }
        com.xunmeng.pinduoduo.mall.holder.new_star_head.b bVar = this.ae;
        if (bVar != null) {
            bVar.k(z);
        }
    }

    public void g(com.xunmeng.pinduoduo.mall.entity.au auVar, com.xunmeng.pinduoduo.mall.a.f fVar, CustomNestedScrollContainer customNestedScrollContainer, MallFragment mallFragment) {
        if (com.android.efix.d.c(new Object[]{auVar, fVar, customNestedScrollContainer, mallFragment}, this, f17381a, false, 9115).f1422a) {
            return;
        }
        this.V = auVar;
        this.W = customNestedScrollContainer;
        this.N = fVar;
        this.d = auVar.n();
        this.O = mallFragment;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17381a, false, 9169);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17381a, false, 9164);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(this.R, Integer.valueOf(i));
        if (num == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(num);
    }

    public void h(boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f17381a, false, 9120).f1422a) {
            return;
        }
        this.ag = z;
        if (z2) {
            com.xunmeng.pinduoduo.mall.holder.f fVar = this.ac;
            if (fVar != null) {
                fVar.i(z);
            }
            com.xunmeng.pinduoduo.mall.holder.new_star_head.b bVar = this.ae;
            if (bVar != null) {
                bVar.i(z);
            }
        }
    }

    public void o() {
        if (com.android.efix.d.c(new Object[0], this, f17381a, false, 9124).f1422a) {
            return;
        }
        ay();
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        aw.e eVar;
        MallCombinationInfo mallCombinationInfo;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f17381a, false, 9158).f1422a) {
            return;
        }
        int itemViewType = getItemViewType(i);
        switch (itemViewType) {
            case 16:
                aD((com.xunmeng.pinduoduo.mall.holder.bc) viewHolder);
                return;
            case 17:
            case 19:
            case 26:
            default:
                if (itemViewType > 10000 && (viewHolder instanceof com.xunmeng.pinduoduo.mall.widget.g)) {
                    com.xunmeng.pinduoduo.mall.widget.g gVar = (com.xunmeng.pinduoduo.mall.widget.g) viewHolder;
                    if (this.O != null && (mallCombinationInfo = this.au) != null && mallCombinationInfo.platformDiscountCell != null) {
                        DynamicTemplateEntity dynamicTemplateEntity = this.au.platformDiscountCell.c;
                        DynamicViewEntity dynamicViewEntity = new DynamicViewEntity();
                        dynamicViewEntity.setData(this.au.platformDiscountCell.d);
                        dynamicViewEntity.setDynamicTemplateEntity(dynamicTemplateEntity);
                        gVar.bindData(dynamicViewEntity);
                        if (this.ak) {
                            gVar.d(true);
                        }
                        gVar.u(ScreenUtil.getDisplayWidth(this.O.getContext()), com.xunmeng.pinduoduo.app_dynamic_view.e.d.h(dynamicViewEntity, new com.xunmeng.pinduoduo.app_dynamic_view.e.a(ScreenUtil.px2dip(cz.b), -1), ILegoModuleService.Biz.MALL, "MallHeadAdapter").b());
                        return;
                    }
                    return;
                }
                return;
            case 18:
                aF((com.xunmeng.pinduoduo.mall.holder.e) viewHolder);
                return;
            case 20:
                aG(viewHolder);
                return;
            case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                aC((com.xunmeng.pinduoduo.mall.holder.f) viewHolder);
                return;
            case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                aI(viewHolder);
                return;
            case VideoShootType.VideoRecordMealByLego /* 23 */:
                aH(viewHolder);
                return;
            case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
            case ImageAction.TYPE_SERVICE_PROGRESS /* 27 */:
                aK(viewHolder);
                return;
            case 25:
                ((com.xunmeng.pinduoduo.mall.holder.new_star_head.b) viewHolder).h(new com.xunmeng.pinduoduo.mall.k.b().b(this.S).f(this.X).h(this.ap).j(this.aq).d(this.ag).l(this.Z), new com.xunmeng.pinduoduo.mall.k.a().b(this.d), this.au);
                com.xunmeng.pinduoduo.util.page_time.f.a(viewHolder.itemView, new f.a(this) { // from class: com.xunmeng.pinduoduo.mall.b.av

                    /* renamed from: a  reason: collision with root package name */
                    private final au f17383a;

                    @Override // com.xunmeng.pinduoduo.util.page_time.f.a
                    public void b() {
                        this.f17383a.s();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17383a = this;
                    }
                });
                return;
            case 28:
                aJ(viewHolder, i);
                return;
            case 29:
                if (viewHolder instanceof com.xunmeng.pinduoduo.mall.b.b.c) {
                    ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.leftMargin = ScreenUtil.dip2px(12.0f);
                        marginLayoutParams.rightMargin = ScreenUtil.dip2px(12.0f);
                        marginLayoutParams.bottomMargin = ScreenUtil.dip2px(8.0f);
                    }
                    aw.a aVar = this.av;
                    if (aVar != null) {
                        ((com.xunmeng.pinduoduo.mall.b.b.c) viewHolder).e(aVar, this.e);
                        return;
                    }
                    return;
                }
                return;
            case SocialConsts.IUgcType.MOOD /* 30 */:
                if ((viewHolder instanceof com.xunmeng.pinduoduo.mall.b.b.d) && (eVar = this.ax) != null) {
                    ((com.xunmeng.pinduoduo.mall.b.b.d) viewHolder).e(eVar);
                    return;
                }
                return;
            case 31:
                if (viewHolder instanceof com.xunmeng.pinduoduo.mall.b.b.a) {
                    ViewGroup.LayoutParams layoutParams2 = viewHolder.itemView.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams2.leftMargin = ScreenUtil.dip2px(12.0f);
                        marginLayoutParams2.rightMargin = ScreenUtil.dip2px(12.0f);
                        marginLayoutParams2.bottomMargin = ScreenUtil.dip2px(10.0f);
                    }
                    aw.b bVar = this.aw;
                    if (bVar != null) {
                        ((com.xunmeng.pinduoduo.mall.b.b.a) viewHolder).c(bVar, this.e);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f17381a, false, 9137);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        com.xunmeng.pinduoduo.mall.holder.f fVar = null;
        com.xunmeng.pinduoduo.mall.holder.new_star_head.b bVar = null;
        fVar = null;
        switch (i) {
            case 16:
                com.xunmeng.pinduoduo.mall.holder.bc bcVar = new com.xunmeng.pinduoduo.mall.holder.bc(this.b, this.P.inflate(R.layout.pdd_res_0x7f0c0312, viewGroup, false));
                this.af.a(16, bcVar);
                return bcVar;
            case 17:
            case 19:
            case 26:
            default:
                if (i > 10000) {
                    com.xunmeng.pinduoduo.mall.widget.g b = com.xunmeng.pinduoduo.mall.widget.g.b(this.P, viewGroup);
                    this.af.a(i, b);
                    return b;
                }
                return new EmptyHolder(this.P.inflate(R.layout.pdd_res_0x7f0c00ad, viewGroup, false));
            case 18:
                com.xunmeng.pinduoduo.mall.holder.e eVar = new com.xunmeng.pinduoduo.mall.holder.e(this.b, this.P.inflate(R.layout.pdd_res_0x7f0c030d, viewGroup, false), this.d);
                this.af.a(18, eVar);
                return eVar;
            case 20:
                bx bxVar = new bx(this.P.inflate(R.layout.pdd_res_0x7f0c02e6, viewGroup, false), this.d);
                this.af.a(20, bxVar);
                return bxVar;
            case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                View inflate = this.P.inflate(R.layout.pdd_res_0x7f0c0305, viewGroup, false);
                if (inflate != null && this.V != null) {
                    fVar = new com.xunmeng.pinduoduo.mall.holder.f(inflate, this.b, this.at, this.V, this);
                }
                this.af.a(21, fVar);
                H(this.ak);
                this.ac = fVar;
                M(this.as);
                if (fVar != null) {
                    return fVar;
                }
                return new EmptyHolder(this.P.inflate(R.layout.pdd_res_0x7f0c00ad, viewGroup, false));
            case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                dg dgVar = new dg(this.P.inflate(R.layout.pdd_res_0x7f0c0304, viewGroup, false), this.b, this.d);
                this.af.a(22, dgVar);
                H(this.ak);
                return dgVar;
            case VideoShootType.VideoRecordMealByLego /* 23 */:
                com.xunmeng.pinduoduo.mall.holder.k kVar = new com.xunmeng.pinduoduo.mall.holder.k(this.P.inflate(R.layout.pdd_res_0x7f0c0306, viewGroup, false), this.b);
                this.af.a(23, kVar);
                return kVar;
            case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                com.xunmeng.pinduoduo.mall.holder.o oVar = new com.xunmeng.pinduoduo.mall.holder.o(aE(), false, true, this.P.inflate(R.layout.pdd_res_0x7f0c0307, viewGroup, false), this.d);
                this.ad = oVar;
                this.af.a(24, oVar);
                return this.ad;
            case 25:
                View inflate2 = this.P.inflate(R.layout.pdd_res_0x7f0c0308, viewGroup, false);
                if (inflate2 != null) {
                    bVar = new com.xunmeng.pinduoduo.mall.holder.new_star_head.b(inflate2, this.d, this.N, this.W);
                }
                this.ae = bVar;
                this.af.a(25, bVar);
                H(this.ak);
                M(this.as);
                if (bVar != null) {
                    return bVar;
                }
                return new EmptyHolder(this.P.inflate(R.layout.pdd_res_0x7f0c00ad, viewGroup, false));
            case ImageAction.TYPE_SERVICE_PROGRESS /* 27 */:
                com.xunmeng.pinduoduo.mall.holder.o oVar2 = new com.xunmeng.pinduoduo.mall.holder.o(aE(), true, true, this.P.inflate(R.layout.pdd_res_0x7f0c0307, viewGroup, false), this.d);
                this.af.a(27, oVar2);
                return oVar2;
            case 28:
                com.xunmeng.pinduoduo.mall.holder.c.a a2 = com.xunmeng.pinduoduo.mall.holder.c.a.a(this.P, viewGroup);
                this.af.a(28, a2);
                return a2;
            case 29:
                com.xunmeng.pinduoduo.mall.b.b.c c2 = com.xunmeng.pinduoduo.mall.b.b.c.c(viewGroup, this.at);
                this.af.a(29, c2);
                return c2;
            case SocialConsts.IUgcType.MOOD /* 30 */:
                com.xunmeng.pinduoduo.mall.b.b.d c3 = com.xunmeng.pinduoduo.mall.b.b.d.c(viewGroup, this.at);
                this.af.a(30, c3);
                return c3;
            case 31:
                com.xunmeng.pinduoduo.mall.b.b.a b2 = com.xunmeng.pinduoduo.mall.b.b.a.b(viewGroup);
                this.af.a(31, b2);
                return b2;
        }
    }

    public void q(int i) {
        com.xunmeng.pinduoduo.mall.holder.new_star_head.b bVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17381a, false, 9148).f1422a && (bVar = this.ae) != null) {
            bVar.g(i);
        }
    }

    public void r(boolean z) {
        com.xunmeng.pinduoduo.mall.holder.new_star_head.b bVar;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17381a, false, 9156).f1422a && (bVar = this.ae) != null) {
            bVar.f(z);
        }
    }

    public void s() {
        if (!com.android.efix.d.c(new Object[0], this, f17381a, false, 9179).f1422a && this.V != null && !com.xunmeng.pinduoduo.mall.c.s.aV()) {
            com.xunmeng.pinduoduo.util.page_time.g.d(this.V.m()).p();
            if (NewAppConfig.debuggable()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073T0", "0");
            }
        }
    }

    public void t() {
        if (!com.android.efix.d.c(new Object[0], this, f17381a, false, 9181).f1422a && com.xunmeng.pinduoduo.mall.c.s.L()) {
            this.Q.add(com.xunmeng.pinduoduo.mall.holder.f.class);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.R, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1), 21);
            notifyDataSetChanged();
        }
    }

    public void x(List<Object> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, f17381a, false, 9221).f1422a && list != null && !list.isEmpty()) {
            this.am.clear();
            this.am.addAll(list);
        }
    }

    public void y(List<MallCombinationInfo.g> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, f17381a, false, 9225).f1422a && list != null && !list.isEmpty()) {
            this.U.clear();
            this.U.addAll(list);
        }
    }

    public void j(CustomMallInfo customMallInfo, String str, com.xunmeng.pinduoduo.mall.entity.aa aaVar) {
        this.S = customMallInfo;
        this.T = str;
        this.aq = aaVar;
    }

    public void p(boolean z, int i) {
        this.ai = z;
        this.al = i;
    }

    public au(Context context) {
        this.Q = new ArrayList();
        this.R = new HashMap();
        this.U = new ArrayList();
        this.ai = false;
        this.aj = false;
        this.ak = false;
        this.al = -1;
        this.am = new ArrayList();
        this.an = new ArrayList();
        this.ao = new ArrayList();
        this.e = false;
        this.ar = true;
        this.as = false;
        this.at = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.mall.b.au.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17382a;

            private void c() {
                if (!com.android.efix.d.c(new Object[0], this, f17382a, false, 9066).f1422a && !au.this.e) {
                    if (au.this.c == null) {
                        if (au.this.d != null) {
                            au.this.d.f();
                            return;
                        }
                        return;
                    }
                    au.this.c.a(au.this.b);
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (com.android.efix.d.c(new Object[]{view}, this, f17382a, false, 9064).f1422a) {
                    return;
                }
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "99171");
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_section", "header");
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "op", EventStat.Op.CLICK.value());
                EventTrackSafetyUtils.trackEvent(view.getContext(), (IEvent) null, hashMap);
                c();
            }
        };
        this.b = context;
        this.P = LayoutInflater.from(context);
        this.af = new di();
    }

    public au(com.xunmeng.pinduoduo.mall.entity.au auVar, com.xunmeng.pinduoduo.mall.a.f fVar, CustomNestedScrollContainer customNestedScrollContainer, MallFragment mallFragment) {
        this.Q = new ArrayList();
        this.R = new HashMap();
        this.U = new ArrayList();
        this.ai = false;
        this.aj = false;
        this.ak = false;
        this.al = -1;
        this.am = new ArrayList();
        this.an = new ArrayList();
        this.ao = new ArrayList();
        this.e = false;
        this.ar = true;
        this.as = false;
        this.at = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.mall.b.au.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17382a;

            private void c() {
                if (!com.android.efix.d.c(new Object[0], this, f17382a, false, 9066).f1422a && !au.this.e) {
                    if (au.this.c == null) {
                        if (au.this.d != null) {
                            au.this.d.f();
                            return;
                        }
                        return;
                    }
                    au.this.c.a(au.this.b);
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (com.android.efix.d.c(new Object[]{view}, this, f17382a, false, 9064).f1422a) {
                    return;
                }
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "99171");
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_section", "header");
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "op", EventStat.Op.CLICK.value());
                EventTrackSafetyUtils.trackEvent(view.getContext(), (IEvent) null, hashMap);
                c();
            }
        };
        this.V = auVar;
        this.W = customNestedScrollContainer;
        Context k = auVar.k();
        this.b = k;
        this.N = fVar;
        this.P = LayoutInflater.from(k);
        this.d = this.V.n();
        this.O = mallFragment;
        this.af = new di();
    }

    public void B(MallCertificatedInfo mallCertificatedInfo) {
        this.Y = mallCertificatedInfo;
    }

    public void F(boolean z) {
        this.aj = z;
    }

    public void i(boolean z) {
        this.e = z;
    }

    public void k(MallDecorationResponse.FavoriteInfo favoriteInfo) {
        this.Z = favoriteInfo;
    }

    public void m(CouponInfoViewModel couponInfoViewModel) {
        this.ap = couponInfoViewModel;
    }

    public void n(boolean z) {
        this.ah = z;
    }

    public void u(MallCombinationInfo mallCombinationInfo) {
        this.au = mallCombinationInfo;
    }

    public void v(MallBrandAuthInfo mallBrandAuthInfo) {
        this.X = mallBrandAuthInfo;
    }

    public void w(MallCombinationInfo.k kVar) {
        this.aa = kVar;
    }

    public void z(MallCombinationInfo.MallLivePreInfo mallLivePreInfo) {
        this.ab = mallLivePreInfo;
    }

    public boolean G() {
        return this.aj;
    }

    public View.OnClickListener f() {
        return this.at;
    }

    public MallDecorationResponse.FavoriteInfo l() {
        return this.Z;
    }
}
