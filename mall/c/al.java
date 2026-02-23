package com.xunmeng.pinduoduo.mall.c;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.mall.entity.MallDiscountActInfo;
import com.xunmeng.pinduoduo.mall.entity.MallFullbackActInfo;
import com.xunmeng.pinduoduo.mall.entity.MallRecommendMallInfo;
import com.xunmeng.pinduoduo.mall.entity.MallRecommendProductBoard;
import com.xunmeng.pinduoduo.mall.entity.PromotionDialogCouponInfo;
import com.xunmeng.pinduoduo.mall.recommend.MallRecommendGoods;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class al {
    private final List<MallRecommendGoods> k = new ArrayList();
    private final List<MallRecommendProductBoard> l = new ArrayList();
    private final List<com.xunmeng.pinduoduo.mall.entity.i> m = new ArrayList();
    private int n = 0;

    public static String f(int i) {
        if (i != 1) {
            if (i != 2) {
                return "TYPE_PRODUCT_NORMAL";
            }
            return "TYPE_PRODUCT_SINGLE";
        }
        return "TYPE_PRODUCT_BIG";
    }

    public static PromotionDialogCouponInfo.RegionPromotion i(PromotionDialogCouponInfo promotionDialogCouponInfo) {
        if (promotionDialogCouponInfo == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073TX", "0");
            return null;
        }
        List<PromotionDialogCouponInfo.RegionPromotion> specialTypeRegionPromotionList = promotionDialogCouponInfo.getSpecialTypeRegionPromotionList(1);
        if (specialTypeRegionPromotionList != null) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(specialTypeRegionPromotionList); i++) {
                PromotionDialogCouponInfo.RegionPromotion regionPromotion = (PromotionDialogCouponInfo.RegionPromotion) com.xunmeng.pinduoduo.aop_defensor.l.y(specialTypeRegionPromotionList, i);
                if (regionPromotion != null && regionPromotion.detailType == 36) {
                    return regionPromotion;
                }
            }
        }
        return null;
    }

    private <T> void o(List<Object> list, JSONObject jSONObject, Class<T> cls) {
        Object fromJson;
        JSONArray optJSONArray = jSONObject.optJSONArray("items");
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null && (fromJson = JSONFormatUtils.fromJson(optJSONObject.toString(), cls)) != null) {
                    list.add(fromJson);
                }
            }
        }
    }

    public com.xunmeng.pinduoduo.mall.entity.j d(JSONObject jSONObject, int i, ao aoVar, com.xunmeng.pinduoduo.app_dynamic_view.c.a aVar) {
        MallRecommendProductBoard mallRecommendProductBoard;
        JSONObject optJSONObject;
        if (jSONObject == null) {
            return null;
        }
        if (i == 1) {
            this.n = 0;
        }
        com.xunmeng.pinduoduo.mall.entity.j jVar = new com.xunmeng.pinduoduo.mall.entity.j();
        if (s.av() && (optJSONObject = jSONObject.optJSONObject("ext")) != null) {
            jVar.f17602a = optJSONObject.optString("title");
        }
        JSONArray optJSONArray = jSONObject.optJSONArray(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
        if (optJSONArray != null) {
            int i2 = 0;
            for (int i3 = 0; i3 < optJSONArray.length(); i3++) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i3);
                if (optJSONObject2 != null) {
                    if (!TextUtils.isEmpty(optJSONObject2.optString("dy_template"))) {
                        DynamicViewEntity dynamicViewEntity = (DynamicViewEntity) JSONFormatUtils.fromJson(optJSONObject2.toString(), DynamicViewEntity.class);
                        if (com.xunmeng.pinduoduo.app_dynamic_view.e.e.b(dynamicViewEntity) && com.xunmeng.pinduoduo.app_dynamic_view.a.a.b(dynamicViewEntity.getDynamicTemplateEntity())) {
                            try {
                                jVar.m(this.n + i2, dynamicViewEntity);
                                jVar.c(aVar.b(dynamicViewEntity));
                                if (3 == optJSONObject2.optInt("rec_item_type") && (mallRecommendProductBoard = (MallRecommendProductBoard) JSONFormatUtils.fromJson(optJSONObject2.getString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA), MallRecommendProductBoard.class)) != null && aoVar != null) {
                                    aoVar.a(i3 + 1);
                                    aoVar.c(mallRecommendProductBoard.getBoardId());
                                }
                            } catch (Exception e) {
                                PLog.e("MallParseHelper", e);
                            }
                        } else {
                            Logger.logE("MallParseHelper", "it is illegal DynamicViewEntity" + dynamicViewEntity.toString(), "0");
                        }
                    } else {
                        int optInt = optJSONObject2.optInt("rec_item_type");
                        if (optInt != 0) {
                            if (optInt != 2) {
                                if (optInt != 3) {
                                    if (optInt == 4) {
                                        com.xunmeng.pinduoduo.mall.entity.i iVar = (com.xunmeng.pinduoduo.mall.entity.i) JSONFormatUtils.fromJson(optJSONObject2.toString(), com.xunmeng.pinduoduo.mall.entity.i.class);
                                        if (!this.m.contains(iVar)) {
                                            iVar.b(this.n + i2);
                                            jVar.k(iVar);
                                            jVar.c(22);
                                            this.m.add(iVar);
                                        }
                                    }
                                } else {
                                    MallRecommendProductBoard mallRecommendProductBoard2 = (MallRecommendProductBoard) JSONFormatUtils.fromJson(optJSONObject2.toString(), MallRecommendProductBoard.class);
                                    if (!this.l.contains(mallRecommendProductBoard2)) {
                                        mallRecommendProductBoard2.setIndex(this.n + i2);
                                        aoVar.a(i3 + 1);
                                        aoVar.c(mallRecommendProductBoard2.getBoardId());
                                        jVar.i(mallRecommendProductBoard2);
                                        jVar.c(21);
                                        this.l.add(mallRecommendProductBoard2);
                                    }
                                }
                            } else {
                                MallRecommendMallInfo mallRecommendMallInfo = (MallRecommendMallInfo) JSONFormatUtils.fromJson(optJSONObject2.toString(), MallRecommendMallInfo.class);
                                if (mallRecommendMallInfo != null) {
                                    mallRecommendMallInfo.setIndex(this.n + i2);
                                    jVar.g(mallRecommendMallInfo);
                                    jVar.c(19);
                                }
                            }
                        } else {
                            MallRecommendGoods mallRecommendGoods = (MallRecommendGoods) JSONFormatUtils.fromJson(optJSONObject2.toString(), MallRecommendGoods.class);
                            if (!this.k.contains(mallRecommendGoods)) {
                                jVar.e(mallRecommendGoods);
                                jVar.c(5);
                                this.k.add(mallRecommendGoods);
                            }
                        }
                    }
                    i2++;
                }
            }
            this.n += com.xunmeng.pinduoduo.aop_defensor.l.u(jVar.b());
        }
        return jVar;
    }

    public static String e(List<Integer> list) {
        if (list.isEmpty()) {
            return com.pushsdk.a.d;
        }
        return f(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String g(String str) {
        char c;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case 48:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "0")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 49:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "1")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "2")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c != 1) {
                return "TYPE_PRODUCT_NORMAL";
            }
            return "TYPE_PRODUCT_SINGLE";
        }
        return "TYPE_PRODUCT_BIG";
    }

    public static String h(String str) {
        if (TextUtils.isEmpty(str)) {
            return "0";
        }
        char c = 65535;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != 573532139) {
            if (i != 1065544188) {
                if (i == 1203024221 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_SINGLE")) {
                    c = 1;
                }
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_NORMAL")) {
                c = 2;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_BIG")) {
            c = 0;
        }
        if (c != 0) {
            if (c != 1) {
                return "0";
            }
            return "2";
        }
        return "1";
    }

    public static PromotionDialogCouponInfo.RegionPromotion j(String str, PromotionDialogCouponInfo promotionDialogCouponInfo) {
        if (!TextUtils.isEmpty(str) && promotionDialogCouponInfo != null) {
            List<PromotionDialogCouponInfo.RegionPromotion> specialTypeRegionPromotionList = promotionDialogCouponInfo.getSpecialTypeRegionPromotionList(1);
            if (specialTypeRegionPromotionList != null) {
                for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(specialTypeRegionPromotionList); i++) {
                    PromotionDialogCouponInfo.RegionPromotion regionPromotion = (PromotionDialogCouponInfo.RegionPromotion) com.xunmeng.pinduoduo.aop_defensor.l.y(specialTypeRegionPromotionList, i);
                    if (regionPromotion.detailType == 8 && TextUtils.equals(str, regionPromotion.batchSn)) {
                        return regionPromotion;
                    }
                }
            }
            return null;
        }
        PLog.logD(com.pushsdk.a.d, "\u0005\u00073U7", "0");
        return null;
    }

    public void a(String str, com.xunmeng.pinduoduo.mall.entity.ag agVar) {
        try {
            JSONObject optJSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(str).optJSONObject("result");
            if (optJSONObject != null) {
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("mall_coupon_info");
                if (optJSONObject2 != null) {
                    String optString = optJSONObject2.optString("promotion_cell_info");
                    agVar.b = (PromotionDialogCouponInfo) JSONFormatUtils.fromJson(optJSONObject2.optString("promotion_dialog_info"), PromotionDialogCouponInfo.class);
                    agVar.f17561a = (com.xunmeng.pinduoduo.mall.entity.q) JSONFormatUtils.fromJson(optString, com.xunmeng.pinduoduo.mall.entity.q.class);
                }
                JSONArray optJSONArray = optJSONObject.optJSONArray("mall_activities");
                if (optJSONArray != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        JSONObject optJSONObject3 = optJSONArray.optJSONObject(i);
                        if (optJSONObject3 != null) {
                            int optInt = optJSONObject3.optInt("type");
                            if (optInt != 1001) {
                                if (optInt == 1002) {
                                    o(arrayList, optJSONObject3, MallDiscountActInfo.class);
                                }
                            } else {
                                o(arrayList, optJSONObject3, MallFullbackActInfo.class);
                            }
                        }
                    }
                    agVar.q(arrayList);
                }
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        try {
            JSONObject optJSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(str).optJSONObject("error_payload");
            if (optJSONObject == null) {
                return com.pushsdk.a.d;
            }
            return optJSONObject.optString("error_toast");
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return com.pushsdk.a.d;
        }
    }

    public String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        try {
            return com.xunmeng.pinduoduo.aop_defensor.k.a(str).optString("time_display_name");
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return com.pushsdk.a.d;
        }
    }
}
