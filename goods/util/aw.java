package com.xunmeng.pinduoduo.goods.util;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsNameIconTag;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.GoodsUIResponse;
import com.xunmeng.pinduoduo.goods.entity.InsuranceResponse;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.qrcode.api.EccLevel;
import com.xunmeng.pinduoduo.qrcode.api.QRCodeService;
import com.xunmeng.pinduoduo.qrcode.api.c;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.Map;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aw {
    public static Bitmap h(View view, boolean z) {
        Bitmap bitmap = null;
        try {
            view.buildDrawingCache();
            Bitmap drawingCache = view.getDrawingCache();
            if (z) {
                view.destroyDrawingCache();
            }
            if (drawingCache == null || drawingCache.isRecycled()) {
                view.buildDrawingCache();
                return view.getDrawingCache();
            }
            return drawingCache;
        } catch (Exception e) {
            Logger.logE("ShareUtils", "generateViewDrawingCache(), create one, e = " + e, "0");
            com.xunmeng.pinduoduo.goods.m.a.c.a(60200, "bitmap_generate_failure", e.toString());
            if (0 == 0 || bitmap.isRecycled()) {
                try {
                    view.buildDrawingCache();
                    return view.getDrawingCache();
                } catch (Exception e2) {
                    Logger.logE("ShareUtils", "generateViewDrawingCache(), crate again, e1 = " + e2, "0");
                    com.xunmeng.pinduoduo.goods.m.a.c.a(60200, "bitmap_generate_failure", "e1 = " + e2);
                    return null;
                }
            }
            return null;
        }
    }

    public static Bitmap i(String str, int i, int i2) {
        return ((QRCodeService) Router.build("router_qrcode_service").getGlobalService(QRCodeService.class)).encodeQRImage(new c.a().a(str).c(i2).b(i).d(EccLevel.L).e());
    }

    private static Uri l(Uri uri, String str, String str2) {
        String a2;
        if (uri != null && str != null && str2 != null) {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Uri.Builder buildUpon = uri.buildUpon();
            if (queryParameterNames != null && queryParameterNames.contains(str)) {
                buildUpon.clearQuery();
                for (String str3 : queryParameterNames) {
                    if (!TextUtils.isEmpty(str3)) {
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str3, str)) {
                            a2 = str2;
                        } else {
                            a2 = com.xunmeng.pinduoduo.aop_defensor.q.a(uri, str3);
                        }
                        buildUpon.appendQueryParameter(str3, a2);
                    }
                }
            } else {
                buildUpon.appendQueryParameter(str, str2);
            }
            return buildUpon.build();
        }
        return uri;
    }

    public static String a(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        GoodsNameIconTag goodsNameIconTag;
        GoodsResponse a2 = ab.a(aaVar);
        if (a2 != null) {
            goodsNameIconTag = a2.getFirstChannelIcon();
        } else {
            goodsNameIconTag = null;
        }
        if (goodsNameIconTag != null) {
            return goodsNameIconTag.getUrl();
        }
        return com.pushsdk.a.d;
    }

    public static String b(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        GoodsResponse a2 = ab.a(aaVar);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.l(StringUtil.opt(a2.getGoods_name(), com.pushsdk.a.d));
    }

    public static String c(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        GoodsResponse a2 = ab.a(aaVar);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        String k = aaVar.k();
        if (TextUtils.isEmpty(k)) {
            k = a2.getHd_thumb_url();
        }
        if (TextUtils.isEmpty(k)) {
            return a2.getThumb_url();
        }
        return k;
    }

    public static String d(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        GoodsResponse a2 = ab.a(aaVar);
        if (a2 == null) {
            return com.pushsdk.a.d;
        }
        GoodsEntity.GoodsActivity goodsActivity = a2.getGoodsActivity();
        if (goodsActivity != null && goodsActivity.getActivity_type() == 25) {
            return SourceReFormat.regularFormatPrice(a2.getOld_max_on_sale_group_price());
        }
        return ag.n(a2, aaVar.i(), ag.p(aaVar));
    }

    public static String e(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        GoodsEntity.ServicePromise g = ab.g(aaVar);
        if (g == null) {
            return com.pushsdk.a.d;
        }
        return g.getType();
    }

    public static String f(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        InsuranceResponse insuranceSection;
        GoodsUIResponse c = ab.c(aaVar);
        if (c == null || (insuranceSection = c.getInsuranceSection()) == null) {
            return com.pushsdk.a.d;
        }
        return insuranceSection.getInsuranceDesc();
    }

    public static String g(String str, AppShareChannel appShareChannel, boolean z, String str2) {
        if (!TextUtils.isEmpty(str) && str.contains("img.yangkeduo.com")) {
            if (!TextUtils.isEmpty(str2)) {
                return str + str2;
            }
            String str3 = "!share_v2";
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                if (appShareChannel == AppShareChannel.T_WX) {
                    str3 = "!share_v3";
                }
                sb.append(str3);
                return sb.toString();
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            if (appShareChannel != AppShareChannel.T_QQ_ZONE) {
                str3 = com.pushsdk.a.d;
            }
            sb2.append(str3);
            return sb2.toString();
        }
        return str;
    }

    public static String j(AppShareChannel appShareChannel, com.xunmeng.pinduoduo.goods.model.aa aaVar, String str) {
        String str2;
        if (TextUtils.isEmpty(str) && aaVar == null) {
            return com.pushsdk.a.d;
        }
        String N = com.aimi.android.common.auth.b.N();
        GoodsResponse a2 = ab.a(aaVar);
        String str3 = null;
        if (a2 != null) {
            str2 = a2.getShareLink();
        } else {
            str2 = null;
        }
        if (aaVar != null && aaVar.s() != null) {
            str3 = aaVar.s().getPage_from();
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = ImString.get(R.string.app_base_goods_detail_share_url_path) + "?goods_id=" + str + "&ts=" + TimeStamp.getRealLocalTime();
            if (!TextUtils.isEmpty(str3)) {
                str2 = str2 + "&page_from=" + str3;
            }
        }
        if (!TextUtils.isEmpty(N)) {
            str2 = str2 + "&share_uin=" + N;
        }
        if (appShareChannel == AppShareChannel.T_QQ || appShareChannel == AppShareChannel.T_QQ_ZONE) {
            str2 = str2 + "&_wv=1";
        }
        if (!com.aimi.android.common.auth.b.K()) {
            str2 = str2 + "&install_token=" + DeviceUtil.getUUID(NewBaseApplication.getContext());
        }
        return ShareService.getInstance().handleShareUrlDomain(str2);
    }

    public static String k(JsonElement jsonElement, String str) {
        if (!TextUtils.isEmpty(str) && (jsonElement instanceof JsonObject)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Fu", "0");
            Uri a2 = com.xunmeng.pinduoduo.aop_defensor.r.a(str);
            for (Map.Entry<String, JsonElement> entry : ((JsonObject) jsonElement).entrySet()) {
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                if (value instanceof com.google.gson.l) {
                    a2 = l(a2, key, ((com.google.gson.l) value).getAsString());
                }
            }
            if (a2 != null) {
                return a2.toString();
            }
        }
        return str;
    }
}
