package com.xunmeng.pinduoduo.app_dynamic_view.e;

import android.content.Context;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.router.Router;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7277a = null;
    private static final String l = "e";
    private static Boolean m;

    public static boolean b(DynamicViewEntity dynamicViewEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{dynamicViewEntity}, null, f7277a, true, 3783);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (dynamicViewEntity == null || dynamicViewEntity.getJSONObjectData() == null) {
            return false;
        }
        return c(dynamicViewEntity.getDynamicTemplateEntity());
    }

    public static boolean c(DynamicTemplateEntity dynamicTemplateEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{dynamicTemplateEntity}, null, f7277a, true, 3785);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (dynamicTemplateEntity == null || !Router.hasRoute("LegoSDKEngine") || !i.a() || dynamicTemplateEntity.getFileInfo() == null) {
            return false;
        }
        if (com.xunmeng.pinduoduo.app_dynamic_view.a.a.a(dynamicTemplateEntity)) {
            return !TextUtils.isEmpty(dynamicTemplateEntity.getTemplateUrl());
        }
        if (com.xunmeng.pinduoduo.app_dynamic_view.a.a.b(dynamicTemplateEntity)) {
            return (TextUtils.isEmpty(dynamicTemplateEntity.getTemplateContent()) && TextUtils.isEmpty(dynamicTemplateEntity.getTemplateUrl())) ? false : true;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u0007244", "0");
        return false;
    }

    public static void f(Map<String, String> map, String str) {
        if (!com.android.efix.d.c(new Object[]{map, str}, null, f7277a, true, 3787).f1422a && h() && !com.aimi.android.common.auth.b.S()) {
            l.I(map, e(), d());
            l.I(map, "page_id", str);
        }
    }

    public static void g(JSONObject jSONObject, String str) {
        if (!com.android.efix.d.c(new Object[]{jSONObject, str}, null, f7277a, true, 3788).f1422a && h() && !com.aimi.android.common.auth.b.S()) {
            try {
                jSONObject.put(e(), d());
                jSONObject.put("page_id", str);
            } catch (JSONException e) {
                PLog.logE(l, e.getMessage(), "0");
            }
        }
    }

    public static boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7277a, true, 3789);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (m == null) {
            if (Router.hasRoute("LegoSDKEngine")) {
                m = Boolean.valueOf(((ILegoModuleService) Router.build("LegoSDKEngine").getModuleService(ILegoModuleService.class)).checkAvailable());
            } else {
                m = false;
            }
            String str = l;
            Logger.logE(str, "checkLegoLegoAvailable=" + m, "0");
        }
        return p.g(m);
    }

    public static com.xunmeng.pinduoduo.lego.service.l i(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, f7277a, true, 3790);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.lego.service.l) c.b;
        }
        if (context == null) {
            return null;
        }
        ILegoModuleService iLegoModuleService = (ILegoModuleService) Router.build("LegoSDKEngine").getModuleService(ILegoModuleService.class);
        if (!Router.hasRoute("LegoSDKEngine")) {
            return null;
        }
        return iLegoModuleService.ofBusiness(context, ILegoModuleService.Biz.HOME, "TemplateUtils#getLegoV8SDKEngineInstance");
    }

    public static JSONObject j(List<Object> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, f7277a, true, 3791);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        if (list == null || list.isEmpty() || !(l.y(list, 0) instanceof JSONObject)) {
            return null;
        }
        return (JSONObject) l.y(list, 0);
    }

    public static boolean k(DynamicViewEntity dynamicViewEntity, Map<String, PriceInfo> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{dynamicViewEntity, map}, null, f7277a, true, 3792);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (dynamicViewEntity != null && map != null) {
            List<String> goodsIdList = dynamicViewEntity.getGoodsIdList();
            Map<String, JSONObject> priceExpr = dynamicViewEntity.getPriceExpr();
            JSONObject jSONObjectData = dynamicViewEntity.getJSONObjectData();
            JSONObject jSONObject = new JSONObject();
            if (priceExpr != null && goodsIdList != null && l.u(goodsIdList) > 0 && jSONObjectData != null) {
                Iterator V = l.V(goodsIdList);
                while (V.hasNext()) {
                    String str = (String) V.next();
                    if (str != null && map.containsKey(str)) {
                        JSONObject jSONObject2 = (JSONObject) l.h(priceExpr, str);
                        PriceInfo priceInfo = (PriceInfo) l.h(map, str);
                        if (jSONObject2 != null && priceInfo != null) {
                            String optString = jSONObject2.optString("price_info");
                            String optString2 = jSONObject2.optString("price_type");
                            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                                try {
                                    jSONObject.put(optString, priceInfo.getPriceInfo());
                                    jSONObject.put(optString2, priceInfo.getPriceType());
                                } catch (JSONException e) {
                                    ThrowableExtension.printStackTrace(e);
                                }
                            }
                        }
                    }
                }
                h.a(jSONObjectData, jSONObject);
                return true;
            }
        }
        return false;
    }

    public static String d() {
        return "2.0";
    }

    public static String e() {
        return "engine_version";
    }
}
