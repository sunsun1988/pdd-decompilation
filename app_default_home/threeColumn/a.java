package com.xunmeng.pinduoduo.app_default_home.threeColumn;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.android.efix.d;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.android_ui.util.DoubleHolderDefaultHelper;
import com.xunmeng.android_ui.util.m;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyData;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.p;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.s;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.t;
import com.xunmeng.pinduoduo.app_default_home.entity.HomeGoods;
import com.xunmeng.pinduoduo.app_default_home.g;
import com.xunmeng.pinduoduo.app_default_home.util.b;
import com.xunmeng.pinduoduo.app_default_home.util.f;
import com.xunmeng.pinduoduo.app_default_home.util.i;
import com.xunmeng.pinduoduo.app_default_home.util.n;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.entity.BackCommentTagEntity;
import com.xunmeng.pinduoduo.entity.DisplayedTagEntity;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.home.base.util.c;
import com.xunmeng.pinduoduo.router.e;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.GoodsTrackable;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a implements s {
    public static com.android.efix.a J;
    private static Boolean c;
    public final p K;
    public final PDDFragment L;
    public final Context M;
    public final RecyclerView N;
    protected String O;
    protected int P;
    public String R;

    /* renamed from: a  reason: collision with root package name */
    private boolean f7267a = false;
    public int Q = -1;
    private HomeGoods b = null;
    protected View.OnClickListener S = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_default_home.threeColumn.a.1

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f7268a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str;
            String str2;
            boolean z;
            ForwardProps C;
            View findViewById;
            Object obj;
            if (d.c(new Object[]{view}, this, f7268a, false, 3737).f1422a || aa.a()) {
                return;
            }
            HashMap hashMap = new HashMap();
            String str3 = "1";
            if (b.m() && (view.getTag() instanceof HomeGoods) && (findViewById = view.findViewById(R.id.pdd_res_0x7f090569)) != null) {
                if (findViewById.getVisibility() == 0) {
                    obj = "1";
                } else {
                    obj = "0";
                }
                l.I(hashMap, "coupon_show", obj);
            }
            if (view.getTag() instanceof Goods) {
                Goods goods = (Goods) view.getTag();
                f.b(goods.getBoughtCatId());
                String str4 = goods.goods_id;
                l.I(hashMap, "page_element", "goods");
                l.I(hashMap, "goods_id", str4);
                int aa = a.this.aa(goods);
                PLog.logI("BaseSubBodyAdapter", "onClickProductListener, idx = " + aa + ", product = " + goods + ", link_url = " + goods.link_url, "0");
                if (aa < 0) {
                    return;
                }
                l.I(hashMap, "page_section", "goods_list");
                l.I(hashMap, "page_el_sn", "99862");
                l.I(hashMap, "idx", aa + com.pushsdk.a.d);
                l.I(hashMap, "refer_idx", aa + com.pushsdk.a.d);
                l.I(hashMap, "event_type", goods.event_type + com.pushsdk.a.d);
                l.I(hashMap, "is_app", goods.is_app + com.pushsdk.a.d);
                String str5 = goods.lucky_bucket;
                if (!TextUtils.isEmpty(str5)) {
                    l.I(hashMap, "lucky_bucket", str5);
                }
                if (goods instanceof HomeGoods) {
                    i.m(hashMap, "label_list", "0");
                    if (!((HomeGoods) goods).fromCache) {
                        str3 = "0";
                    }
                    i.m(hashMap, "from_cache", str3);
                }
                com.xunmeng.android_ui.util.l.a(goods, hashMap);
                i.l(hashMap, m.d(a.this.N, view));
                NewEventTrackerUtils.appendTrans(hashMap, "ad", goods.ad);
                if (a.this.ac()) {
                    str = GalerieService.APPID_C;
                } else {
                    str = "2";
                }
                l.I(hashMap, "list_type", str);
                i.m(hashMap, "list_id", a.this.ae());
                i.m(hashMap, "head_list_id", a.this.af());
                n.d(goods);
                HashMap<String, String> c2 = n.c(goods.getTrackInfo());
                if (c2 != null) {
                    hashMap.putAll(c2);
                }
                NewEventTrackerUtils.appendTrans(hashMap, "p_search", goods.p_search);
                String str6 = null;
                if (com.xunmeng.android_ui.util.a.ax() && goods.getBackCommentTagEntity() != null && goods.getDisplayedTagEntity().getDisplayedTagType() == 1) {
                    str2 = goods.getBackCommentTagEntity().getLinkUrl();
                    if (!b.h() || TextUtils.isEmpty(str2)) {
                        str2 = null;
                    }
                    HashMap<String, String> b = n.b(goods.getBackCommentTagEntity().getBackTagTrackInfoEntity());
                    if (b != null) {
                        hashMap.putAll(b);
                    }
                    z = true;
                } else {
                    str2 = null;
                    z = false;
                }
                EventTrackSafetyUtils.trackEvent(a.this.L, EventStat.Event.HOMEPAGE_PRODUCT_CLICK_V2, hashMap);
                ((BaseActivity) a.this.M).updatePageStackTitle(ImString.get(R.string.app_default_home_title));
                String str7 = goods.link_url;
                if (!TextUtils.isEmpty(str7)) {
                    if (TextUtils.isEmpty(str2)) {
                        C = e.C(str7);
                    } else {
                        C = e.C(str2);
                    }
                    String props = C.getProps();
                    if (TextUtils.isEmpty(props) && c.c()) {
                        props = "{}";
                    }
                    if (!TextUtils.isEmpty(props)) {
                        try {
                            JSONObject a2 = k.a(props);
                            a2.put("thumb_url", view.getTag(R.id.pdd_res_0x7f091626));
                            a2.put("page_from", "35");
                            if (z && TextUtils.isEmpty(str2)) {
                                a2.put("show_sku_selector", 1);
                            }
                            C.setProps(a2.toString());
                        } catch (JSONException e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                    }
                    e.a(a.this.M, C, hashMap);
                } else {
                    Postcard postcard = new Postcard();
                    if (!TextUtils.isEmpty(str5)) {
                        HashMap hashMap2 = new HashMap();
                        l.I(hashMap2, "_x_lucky_bucket", str5);
                        Postcard goods_id = postcard.setGoods_id(goods.goods_id);
                        if (view.getTag(R.id.pdd_res_0x7f091626) instanceof String) {
                            str6 = (String) view.getTag(R.id.pdd_res_0x7f091626);
                        }
                        goods_id.setThumb_url(str6).setPage_from("35");
                        e.q(a.this.M, goods.goods_id, postcard, hashMap, hashMap2);
                    } else {
                        postcard.setPage_from("35");
                        e.o(a.this.M, goods, postcard, hashMap);
                    }
                }
                DoubleHolderDefaultHelper.setClickedTitleTextColor(goods, a.this.N.findContainingViewHolder(view));
                a.this.W(str4, aa);
            }
        }
    };

    public static boolean V() {
        com.android.efix.e c2 = d.c(new Object[0], null, J, true, 3749);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (c == null) {
            c = Boolean.valueOf(AbTest.isTrue("ab_home_hide_coupon_tag_6840", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(c);
    }

    private void d(HomeGoods homeGoods, PriceInfo priceInfo) {
        if (!d.c(new Object[]{homeGoods, priceInfo}, this, J, false, 3761).f1422a && b.p() && homeGoods.couponInfo != null && homeGoods.couponInfo.isValid) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000723m", "0");
            List<com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.c> couponItems = priceInfo.getCouponItems();
            if (couponItems != null && l.u(couponItems) > 0) {
                Iterator V = l.V(couponItems);
                while (V.hasNext()) {
                    com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.c cVar = (com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.c) V.next();
                    if (cVar.f2209a == 5 && cVar.c != null && homeGoods.couponInfo.couponId == cVar.c.f2210a) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000723S", "0");
                        return;
                    }
                }
            }
            PLog.logI("BaseSubBodyAdapter", "coupon unavailable, hide coupon " + homeGoods.goods_id, "0");
            homeGoods.couponInfo.isValid = false;
        }
    }

    public boolean T(Trackable trackable) {
        String str;
        com.android.efix.e c2 = d.c(new Object[]{trackable}, this, J, false, 3744);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (trackable instanceof GoodsTrackable) {
            GoodsTrackable goodsTrackable = (GoodsTrackable) trackable;
            Goods goods = (Goods) goodsTrackable.t;
            HashMap hashMap = new HashMap();
            l.I(hashMap, "page_element", "goods");
            l.I(hashMap, "goods_id", goods.goods_id);
            int i = goodsTrackable.idx;
            l.I(hashMap, "page_section", "goods_list");
            l.I(hashMap, "idx", i + com.pushsdk.a.d);
            l.I(hashMap, "page_el_sn", "99862");
            String str2 = goods.lucky_bucket;
            f.a(goods.getBoughtCatId());
            if (!TextUtils.isEmpty(str2)) {
                l.I(hashMap, "lucky_bucket", str2);
            }
            boolean z = goods instanceof HomeGoods;
            if (z) {
                String str3 = "0";
                i.m(hashMap, "label_list", "0");
                if (((HomeGoods) goods).fromCache) {
                    str3 = "1";
                }
                i.m(hashMap, "from_cache", str3);
            }
            com.xunmeng.android_ui.util.l.a(goods, hashMap);
            l.I(hashMap, "event_type", goods.event_type);
            l.I(hashMap, "is_app", goods.is_app);
            NewEventTrackerUtils.appendTrans(hashMap, "ad", goods.ad);
            if (ac()) {
                str = GalerieService.APPID_C;
            } else {
                str = "2";
            }
            l.I(hashMap, "list_type", str);
            i.m(hashMap, "list_id", ae());
            i.m(hashMap, "head_list_id", af());
            HashMap<String, String> c3 = n.c(goods.getTrackInfo());
            if (c3 != null) {
                hashMap.putAll(c3);
            }
            if (goods.p_search != null) {
                l.I(hashMap, "p_search", goods.p_search.toString());
            }
            i.l(hashMap, goodsTrackable.getGoodsViewTrackInfo());
            if (z && !ac()) {
                HomeGoods homeGoods = (HomeGoods) goods;
                if (homeGoods.hasExcellentCommentTag()) {
                    EventTrackSafetyUtils.with(this.L).impr().pageElSn(1873386).append("review_goods_id", goods.goods_id).append("review_goods_idx", String.valueOf(i)).append("list_type", g.b().e()).append(n.c(goods.getTrackInfo())).track();
                } else if (homeGoods.hasRankingInfo()) {
                    EventTrackSafetyUtils.with(this.L).impr().pageElSn(1460392).append("tag_goods_id", goods.goods_id).append("tag_goods_idx", String.valueOf(i)).append("cell_type", homeGoods.getCellType()).appendSafely("ranking_list_tag", homeGoods.getRankingListTagTrackInfo()).append("list_type", g.b().e()).append(n.c(goods.getTrackInfo())).track();
                    i.m(hashMap, "ranking_list_tag", homeGoods.getRankingListTagTrackInfo());
                }
            }
            if (goods.need_ad_logo && !ac()) {
                EventTrackSafetyUtils.trackEvent(this.L, EventWrapper.toAd(EventStat.Event.HOMEPAGE_PRODUCT_IMPR_V2), hashMap);
            } else {
                EventTrackSafetyUtils.trackEvent(this.L, EventStat.Event.HOMEPAGE_PRODUCT_IMPR_V2, hashMap);
            }
            if (this.P < i) {
                this.P = i;
            }
        } else if (trackable instanceof com.xunmeng.pinduoduo.app_dynamic_view.d.a) {
            trackable.track();
        }
        return false;
    }

    public void W(String str, int i) {
        if (d.c(new Object[]{str, new Integer(i)}, this, J, false, 3751).f1422a) {
            return;
        }
        if (com.xunmeng.android_ui.util.a.ax() || V()) {
            if (!this.f7267a) {
                this.f7267a = true;
                this.L.getLifecycle().a(new DefaultLifecycleObserver() { // from class: com.xunmeng.pinduoduo.app_default_home.threeColumn.BaseSubBodyAdapter$2
                    public static com.android.efix.a efixTag;

                    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                    public void onCreate(LifecycleOwner lifecycleOwner) {
                        if (d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 3711).f1422a) {
                            return;
                        }
                        android.arch.lifecycle.c.a(this, lifecycleOwner);
                    }

                    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                    public void onDestroy(LifecycleOwner lifecycleOwner) {
                        if (d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 3715).f1422a) {
                            return;
                        }
                        android.arch.lifecycle.c.f(this, lifecycleOwner);
                    }

                    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                    public void onPause(LifecycleOwner lifecycleOwner) {
                        if (d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 3713).f1422a) {
                            return;
                        }
                        android.arch.lifecycle.c.d(this, lifecycleOwner);
                    }

                    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                    public void onResume(LifecycleOwner lifecycleOwner) {
                        HomeBodyEntity homeBodyEntity;
                        HomeGoods homeGoods;
                        boolean z = false;
                        if (d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 3710).f1422a) {
                            return;
                        }
                        android.arch.lifecycle.c.b(this, lifecycleOwner);
                        if (a.this.R != null && a.this.Q >= 0 && a.this.Q < l.u(a.this.m()) && (homeBodyEntity = (HomeBodyEntity) l.y(a.this.m(), a.this.Q)) != null && (homeGoods = homeBodyEntity.goods) != null && TextUtils.equals(homeBodyEntity.getGoodsId(), a.this.R)) {
                            if (a.V()) {
                                z = a.this.U(homeGoods);
                            }
                            if (com.xunmeng.android_ui.util.a.ax() && homeGoods.getBackCommentTagEntity() != null && homeGoods.getDisplayedTagEntity().getDisplayedTagType() != 1 && !homeGoods.hasRankingList() && !com.xunmeng.pinduoduo.app_default_home.c.f7122a) {
                                a.this.X(homeGoods);
                                homeGoods.setDisplayedTagEntity(DisplayedTagEntity.getBuilder().setDisplayedTagType(1).setSwitchDisplayedTagTypeAnim(1).build());
                                a aVar = a.this;
                                aVar.z(aVar.Z(aVar.Q));
                            } else if (z) {
                                a aVar2 = a.this;
                                aVar2.z(aVar2.Z(aVar2.Q));
                            }
                        }
                        a.this.R = null;
                        a.this.Q = -1;
                    }

                    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                    public void onStart(LifecycleOwner lifecycleOwner) {
                        if (d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 3712).f1422a) {
                            return;
                        }
                        android.arch.lifecycle.c.b(this, lifecycleOwner);
                    }

                    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                    public void onStop(LifecycleOwner lifecycleOwner) {
                        if (d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 3714).f1422a) {
                            return;
                        }
                        android.arch.lifecycle.c.e(this, lifecycleOwner);
                    }
                });
            }
            this.R = str;
            this.Q = i;
        }
    }

    public void X(HomeGoods homeGoods) {
        int aa;
        if (d.c(new Object[]{homeGoods}, this, J, false, 3755).f1422a) {
            return;
        }
        HomeGoods homeGoods2 = this.b;
        if (homeGoods2 != null && (aa = aa(homeGoods2)) >= 0) {
            this.b.setDisplayedTagEntity(DisplayedTagEntity.getBuilder().setDisplayedTagType(0).setSwitchDisplayedTagTypeAnim(0).build());
            BackCommentTagEntity backCommentTagEntity = this.b.getBackCommentTagEntity();
            if (backCommentTagEntity != null) {
                backCommentTagEntity.setShowingBackCommentTag(false);
            }
            z(Z(aa));
        }
        this.b = homeGoods;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
        if (com.xunmeng.pinduoduo.app_dynamic_view.e.e.k(r4.dynamicViewEntity, r8) != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Y(java.util.Map<java.lang.String, com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo> r8) {
        /*
            r7 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r8
            com.android.efix.a r3 = com.xunmeng.pinduoduo.app_default_home.threeColumn.a.J
            r4 = 3757(0xead, float:5.265E-42)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r7, r3, r2, r4)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L13
            return
        L13:
            java.util.List r1 = r7.m()
            r3 = 0
        L18:
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.u(r1)
            if (r3 >= r4) goto L72
            java.lang.Object r4 = com.xunmeng.pinduoduo.aop_defensor.l.y(r1, r3)
            com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity r4 = (com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity) r4
            if (r4 == 0) goto L6f
            com.xunmeng.pinduoduo.app_default_home.entity.HomeGoods r5 = r4.goods
            if (r5 == 0) goto L57
            com.xunmeng.pinduoduo.app_default_home.entity.HomeGoods r4 = r4.goods
            java.lang.String r5 = r4.goods_id
            boolean r5 = r8.containsKey(r5)
            if (r5 == 0) goto L65
            java.lang.String r5 = r4.goods_id
            java.lang.Object r5 = com.xunmeng.pinduoduo.aop_defensor.l.h(r8, r5)
            com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo r5 = (com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo) r5
            if (r5 == 0) goto L65
            java.lang.String r6 = r5.getPricePrefix()
            r4.setPricePrefix(r6)
            int r6 = r5.getPriceType()
            r4.setPriceType(r6)
            java.lang.String r6 = r5.getPriceInfo()
            r4.setPriceInfo(r6)
            r7.d(r4, r5)
            goto L63
        L57:
            com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity r5 = r4.dynamicViewEntity
            if (r5 == 0) goto L65
            com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity r4 = r4.dynamicViewEntity
            boolean r4 = com.xunmeng.pinduoduo.app_dynamic_view.e.e.k(r4, r8)
            if (r4 == 0) goto L65
        L63:
            r4 = 1
            goto L66
        L65:
            r4 = 0
        L66:
            if (r4 == 0) goto L6f
            int r4 = r7.Z(r3)
            r7.z(r4)
        L6f:
            int r3 = r3 + 1
            goto L18
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_default_home.threeColumn.a.Y(java.util.Map):void");
    }

    public int Z(int i) {
        com.android.efix.e c2 = d.c(new Object[]{new Integer(i)}, this, J, false, 3767);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        return this.K.C(i + ab());
    }

    public int aa(Goods goods) {
        com.android.efix.e c2 = d.c(new Object[]{goods}, this, J, false, 3769);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        List<HomeBodyEntity> m = m();
        for (int i = 0; i < l.u(m); i++) {
            if (goods.equals(((HomeBodyEntity) l.y(m, i)).goods)) {
                return i;
            }
        }
        return -1;
    }

    public String ae() {
        com.android.efix.e c2 = d.c(new Object[0], this, J, false, 3772);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (!TextUtils.isEmpty(this.O)) {
            return this.O;
        }
        PDDFragment pDDFragment = this.L;
        if (pDDFragment instanceof com.xunmeng.pinduoduo.app_default_home.i) {
            return ((com.xunmeng.pinduoduo.app_default_home.i) pDDFragment).E();
        }
        return null;
    }

    public String af() {
        com.android.efix.e c2 = d.c(new Object[0], this, J, false, 3774);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        PDDFragment pDDFragment = this.L;
        if (pDDFragment instanceof com.xunmeng.pinduoduo.app_default_home.i) {
            return ((com.xunmeng.pinduoduo.app_default_home.i) pDDFragment).D();
        }
        return null;
    }

    public void ag(RecyclerView.ViewHolder viewHolder) {
        if (d.c(new Object[]{viewHolder}, this, J, false, 3776).f1422a) {
            return;
        }
        t.a(this, viewHolder);
    }

    public void ah(RecyclerView.ViewHolder viewHolder) {
        if (d.c(new Object[]{viewHolder}, this, J, false, 3778).f1422a) {
            return;
        }
        t.b(this, viewHolder);
    }

    public void ai() {
        if (d.c(new Object[0], this, J, false, 3779).f1422a) {
            return;
        }
        t.c(this);
    }

    public abstract List<HomeBodyEntity> m();

    public abstract boolean n();

    public abstract void z(int i);

    public boolean U(HomeGoods homeGoods) {
        if (homeGoods.couponInfo != null) {
            homeGoods.couponInfo = null;
            return true;
        }
        return false;
    }

    public a(Context context, PDDFragment pDDFragment, p pVar, RecyclerView recyclerView) {
        this.K = pVar;
        this.L = pDDFragment;
        this.M = context;
        this.N = recyclerView;
    }

    public void k(HomeBodyData homeBodyData, boolean z, boolean z2, String str, boolean z3, boolean z4) {
        this.O = str;
    }

    public int ab() {
        return 0;
    }

    public boolean ac() {
        return false;
    }

    public int ad() {
        return this.P;
    }
}
