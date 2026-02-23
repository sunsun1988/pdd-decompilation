package com.xunmeng.pinduoduo.mall.apm;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.android.efix.d;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.apm.common.utils.g;
import com.xunmeng.pinduoduo.arch.vita.IFetcherListener;
import com.xunmeng.pinduoduo.arch.vita.c;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.mall.c.ae;
import com.xunmeng.pinduoduo.mall.c.s;
import com.xunmeng.pinduoduo.mall.comment.u;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import com.xunmeng.pinduoduo.mall.entity.am;
import com.xunmeng.pinduoduo.mall.entity.ao;
import com.xunmeng.pinduoduo.mall.entity.az;
import com.xunmeng.pinduoduo.mall.filter.h;
import com.xunmeng.pinduoduo.mall.l.b;
import com.xunmeng.pinduoduo.mall.l.e;
import com.xunmeng.pinduoduo.router.preload.IPreloadListener;
import com.xunmeng.pinduoduo.util.ImString;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class AppMallPreloadListener implements IPreloadListener {
    public static com.android.efix.a efixTag = null;
    public static long preloadStartSystemTime = -1;
    private final List<String> encodeKeyList;
    private int focusContentOrigin;
    private String goodsId;
    private String hasPlayedCyclePhoto;
    private String hasPlayedVideo;
    private String has_decoration;
    private GoodsCategoryEntity mCategoryEntity;
    private String mPriorityCondition;
    private int mPriorityType;
    private String mallCommentLabelId;
    private h mallFilterModel;
    private String mallId;
    private String mallSn;
    private String mergePayCollectOrderAmount;
    private String ocPromotionTag;
    private b presenter;
    private e presenterParamCol;
    private int priorityType;
    private String queryInfo;
    private String referPageSign;
    private int referPddType;
    private String refer_page_sn;
    private String showCondition;
    private int showPriorityType;
    private String sortType;
    private String sourceFrom;
    private String storeGoods;
    private String tabKey;
    private String xQuery;

    private void initDefaultCategory() {
        if (d.c(new Object[0], this, efixTag, false, 9167).f1422a) {
            return;
        }
        GoodsCategoryEntity goodsCategoryEntity = new GoodsCategoryEntity();
        this.mCategoryEntity = goodsCategoryEntity;
        goodsCategoryEntity.setCategory_id("0");
        this.mCategoryEntity.setType(0);
        this.mCategoryEntity.setName(ImString.get(R.string.mall_category_default_name));
    }

    private void initPriorityParam(String str, int i) {
        if (d.c(new Object[]{str, new Integer(i)}, this, efixTag, false, 9187).f1422a) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            this.mPriorityCondition = r.e(str);
        }
        this.mPriorityType = i;
    }

    private void parseRefer(Bundle bundle) {
        if (d.c(new Object[]{bundle}, this, efixTag, false, 9143).f1422a) {
            return;
        }
        Serializable serializable = bundle.getSerializable(BaseFragment.EXTRA_KEY_REFERER);
        if (serializable instanceof Map) {
            this.refer_page_sn = a.a((Map) serializable, "page_sn");
        }
    }

    private void parseSortType(JSONObject jSONObject) {
        if (d.c(new Object[]{jSONObject}, this, efixTag, false, 9198).f1422a) {
            return;
        }
        int optInt = jSONObject.optInt("sort_type", -1);
        if (optInt != -1) {
            if (optInt != 0) {
                if (optInt != 1) {
                    if (optInt != 2) {
                        if (optInt != 3) {
                            if (optInt != 4) {
                                if (optInt == 5) {
                                    this.sortType = "discount";
                                }
                            } else {
                                this.sortType = "price";
                            }
                        } else {
                            this.sortType = "_price";
                        }
                    } else {
                        this.sortType = "id";
                    }
                } else {
                    this.sortType = "_sales";
                }
            } else {
                this.sortType = "default";
            }
        }
        String optString = jSONObject.optString("sort_type_key");
        if (!TextUtils.isEmpty(optString)) {
            this.sortType = optString;
        }
    }

    private void preloadCommentTab(Bundle bundle) {
        if (!d.c(new Object[]{bundle}, this, efixTag, false, 9192).f1422a && s.aA() && l.R("mall_review", this.tabKey)) {
            bundle.putBoolean("preload_comment_enable", true);
            String r = ae.r();
            bundle.putString("preload_comment_list_id", r);
            ao d = new ao.a().a(this.mallId).b(this.mallSn).c(this.goodsId).d();
            u uVar = new u();
            uVar.f(d);
            am.a b = new am.a().b(1);
            String str = this.mallCommentLabelId;
            if (str == null) {
                str = "0";
            }
            uVar.h(b.c(str).h(r).j(), bundle);
        }
    }

    private void preloadComp() {
        if (!d.c(new Object[0], this, efixTag, false, 9203).f1422a && s.I()) {
            k.a().m(Collections.singletonList("com.xunmeng.pinduoduo.androidMallResource"), new IFetcherListener() { // from class: com.xunmeng.pinduoduo.mall.apm.AppMallPreloadListener.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f17351a;

                @Override // com.xunmeng.pinduoduo.arch.vita.IFetcherListener
                public void d(String str, IFetcherListener.UpdateResult updateResult, String str2) {
                    if (d.c(new Object[]{str, updateResult, str2}, this, f17351a, false, 9081).f1422a) {
                        return;
                    }
                    if (updateResult == IFetcherListener.UpdateResult.FAIL) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Tl", "0");
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Tz", "0");
                    }
                }

                @Override // com.xunmeng.pinduoduo.arch.vita.IFetcherListener
                public void e(IFetcherListener.a aVar) {
                    if (d.c(new Object[]{aVar}, this, f17351a, false, 9085).f1422a) {
                        return;
                    }
                    c.a(this, aVar);
                }
            }, true);
        }
    }

    private void preloadGoodsTab(Bundle bundle) {
        if (!d.c(new Object[]{bundle}, this, efixTag, false, 9161).f1422a && s.ba()) {
            bundle.putBoolean("preload_goods_enable", true);
            String r = ae.r();
            bundle.putString("preload_goods_list_id", r);
            initDefaultCategory();
            initPriorityParam(this.showCondition, this.showPriorityType);
            this.presenter.z(bundle, new az.a().b(r).e(this.sortType).f(this.mPriorityCondition).g(this.showPriorityType).d(this.mCategoryEntity).h(this.goodsId).i(this.queryInfo).k(this.refer_page_sn).l(this.storeGoods).t(this.mallFilterModel.d()).u(this.mallFilterModel.k()).m(new ArrayList()).a(this.mallId).c(1).y(), this.xQuery, this.ocPromotionTag, null, this.hasPlayedVideo, this.hasPlayedCyclePhoto, this.goodsId, this.refer_page_sn);
        }
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean csEnable() {
        com.android.efix.e c = d.c(new Object[0], this, efixTag, false, 9213);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.router.preload.a.c(this);
    }

    private void particleEncode(Bundle bundle) {
        ForwardProps forwardProps;
        if (!d.c(new Object[]{bundle}, this, efixTag, false, 9134).f1422a && bundle != null && s.ab() && (forwardProps = (ForwardProps) bundle.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null && forwardProps.getProps() != null) {
            try {
                JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                HashMap hashMap = new HashMap();
                for (String str : this.encodeKeyList) {
                    String optString = jSONObject.optString(str);
                    if (optString.contains(":")) {
                        String d = r.d(optString, "UTF-8");
                        hashMap.put(str + "=" + optString, str + "=" + d);
                    }
                }
                if (!hashMap.isEmpty()) {
                    String string = bundle.getString("track_boot_url");
                    String url = forwardProps.getUrl();
                    for (Map.Entry entry : hashMap.entrySet()) {
                        String str2 = (String) entry.getKey();
                        String str3 = (String) entry.getValue();
                        if (!TextUtils.isEmpty(string)) {
                            string = string.replace(str2, str3);
                        }
                        if (!TextUtils.isEmpty(url)) {
                            url = url.replace(str2, str3);
                        }
                    }
                    if (!TextUtils.isEmpty(string) && s.aa()) {
                        bundle.putString("track_boot_url", string);
                    }
                    if (!TextUtils.isEmpty(url)) {
                        forwardProps.setUrl(url);
                    }
                }
            } catch (Exception e) {
                Logger.i("AppMallPreloadListener", e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public void preload(Bundle bundle) {
        ForwardProps forwardProps;
        boolean z = false;
        if (d.c(new Object[]{bundle}, this, efixTag, false, 9154).f1422a) {
            return;
        }
        preloadStartSystemTime = System.currentTimeMillis();
        particleEncode(bundle);
        if (bundle != null && bundle.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) bundle.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            try {
                JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                this.referPageSign = jSONObject.optString("refer_page_sign");
                this.goodsId = jSONObject.optString("goods_id");
                this.sourceFrom = jSONObject.optString("source_from");
                this.mallId = jSONObject.optString("mall_id");
                this.focusContentOrigin = jSONObject.optInt("focus_content", -1);
                this.tabKey = jSONObject.optString("mall_tab_key");
                this.mallCommentLabelId = jSONObject.optString("mall_comment_label_id");
                this.has_decoration = jSONObject.optString("has_decoration");
                this.ocPromotionTag = jSONObject.optString("_oc_promotion_tag");
                this.hasPlayedVideo = jSONObject.optString("has_played_video");
                this.hasPlayedCyclePhoto = jSONObject.optString("has_played_cycle_photo");
                this.queryInfo = jSONObject.optString("query");
                this.storeGoods = jSONObject.optString("new_store");
                this.showCondition = jSONObject.optString("show_condition");
                this.showPriorityType = jSONObject.optInt("show_priority_type", 0);
                this.referPddType = jSONObject.optInt("refer_pdd_type");
                this.presenterParamCol.a(jSONObject);
                this.mergePayCollectOrderAmount = jSONObject.optString("merge_pay_collect_order_amount");
                parseSortType(jSONObject);
                String url = forwardProps.getUrl();
                Uri parse = Uri.parse(url);
                if (TextUtils.isEmpty(this.mallId) && !TextUtils.isEmpty(url)) {
                    this.mallId = parse.getQueryParameter("mall_id");
                }
                String optString = jSONObject.optString("msn");
                this.mallSn = optString;
                if (TextUtils.isEmpty(optString) && !TextUtils.isEmpty(url)) {
                    this.mallSn = parse.getQueryParameter("msn");
                }
                this.xQuery = parse.getQueryParameter("_x_query");
                this.priorityType = jSONObject.optInt("show_priority_type");
                z = TextUtils.equals(jSONObject.optString("pr_page_from"), "scheme");
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
            parseRefer(bundle);
            bundle.putBoolean("app_mall_key_preload", true);
            b bVar = new b(null, null, this.mallId, this.mallSn, bundle);
            this.presenter = bVar;
            bVar.u(this.referPddType);
            this.presenter.v(this.presenterParamCol);
            this.presenter.m = this.mergePayCollectOrderAmount;
            this.presenter.l = z;
            this.presenter.H(forwardProps.getProps());
            this.presenter.I(false, this.refer_page_sn, this.referPageSign, this.priorityType, this.xQuery, this.goodsId, this.sourceFrom, this.focusContentOrigin, this.has_decoration);
            this.presenter.J();
            preloadCommentTab(bundle);
            preloadGoodsTab(bundle);
            PLog.logV(com.pushsdk.a.d, "\u0005\u00073Tk", "0");
        }
        preloadComp();
    }

    public AppMallPreloadListener() {
        List g;
        ArrayList arrayList = new ArrayList();
        this.encodeKeyList = arrayList;
        this.mallId = null;
        this.mallSn = null;
        this.referPageSign = null;
        this.xQuery = null;
        this.goodsId = null;
        this.sourceFrom = null;
        this.tabKey = null;
        this.mallCommentLabelId = null;
        this.refer_page_sn = null;
        this.focusContentOrigin = -1;
        this.priorityType = 0;
        this.has_decoration = null;
        this.ocPromotionTag = null;
        this.hasPlayedVideo = null;
        this.hasPlayedCyclePhoto = null;
        this.sortType = "default";
        this.queryInfo = null;
        this.storeGoods = null;
        this.showCondition = null;
        this.mergePayCollectOrderAmount = null;
        this.presenterParamCol = new e();
        this.mallFilterModel = new h();
        if (s.ab()) {
            arrayList.add("refer_page_param");
            String y = com.xunmeng.pinduoduo.apollo.a.l().y("app_mall.app_mall_url_particle_encode", com.pushsdk.a.d);
            if (!TextUtils.isEmpty(y) && (g = g.g(y, String.class)) != null && !g.isEmpty()) {
                arrayList.addAll(g);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean enable() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public String owner() {
        return "pdd_mall";
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean radical() {
        return true;
    }
}
