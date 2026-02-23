package com.xunmeng.pinduoduo.app_dynamic_view.e;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.lego.service.ILegoFunctionService;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    public static int a(DynamicTemplateEntity dynamicTemplateEntity) {
        if (dynamicTemplateEntity == null) {
            return 0;
        }
        return c.c(dynamicTemplateEntity.getFileInfo(), "card_height");
    }

    public static int b(DynamicViewEntity dynamicViewEntity) {
        if (dynamicViewEntity == null) {
            return 0;
        }
        return c(dynamicViewEntity.getDynamicTemplateEntity());
    }

    public static int c(DynamicTemplateEntity dynamicTemplateEntity) {
        if (dynamicTemplateEntity == null) {
            return 0;
        }
        return c.c(dynamicTemplateEntity.getFileInfo(), "card_width");
    }

    public static float d(DynamicTemplateEntity dynamicTemplateEntity) {
        if (dynamicTemplateEntity == null) {
            return 0.0f;
        }
        return c.b(dynamicTemplateEntity.getFileInfo(), "ratio_w");
    }

    public static int e(int i, DynamicViewEntity dynamicViewEntity) {
        if (dynamicViewEntity == null) {
            return 0;
        }
        return f(i, dynamicViewEntity.getDynamicTemplateEntity());
    }

    public static int f(int i, DynamicTemplateEntity dynamicTemplateEntity) {
        if (dynamicTemplateEntity == null) {
            return 0;
        }
        return ScreenUtil.dip2px(a(dynamicTemplateEntity)) + ((int) (i * d(dynamicTemplateEntity)));
    }

    public static a g(DynamicViewEntity dynamicViewEntity, a aVar, ILegoModuleService.Biz biz, String str) {
        if (dynamicViewEntity == null) {
            return aVar;
        }
        DynamicTemplateEntity dynamicTemplateEntity = dynamicViewEntity.getDynamicTemplateEntity();
        if (dynamicTemplateEntity == null) {
            return aVar;
        }
        int optInt = dynamicViewEntity.getClientExtraData().optInt("dynamic_view_size_width", -1);
        int optInt2 = dynamicViewEntity.getClientExtraData().optInt("dynamic_view_size_height", -1);
        if (optInt != -1 && optInt2 != -1) {
            int a2 = aVar.a();
            int b = aVar.b();
            if ((a2 <= 0 || optInt == a2) && (b <= 0 || optInt2 == b)) {
                return new a(optInt, optInt2);
            }
        }
        String a3 = c.a(dynamicTemplateEntity.getFileInfo(), "size_expr");
        if (!TextUtils.isEmpty(a3) && Router.hasRoute("lego.ILegoFunctionService")) {
            ILegoFunctionService iLegoFunctionService = (ILegoFunctionService) Router.build("lego.ILegoFunctionService").getModuleService(ILegoFunctionService.class);
            try {
                ArrayList arrayList = new ArrayList();
                JSONObject jSONObjectData = dynamicViewEntity.getJSONObjectData();
                if (jSONObjectData != null) {
                    jSONObjectData.put("estimated_width", aVar.a());
                    jSONObjectData.put("estimated_height", aVar.b());
                    arrayList.add(dynamicViewEntity.getJSONObjectData());
                    iLegoFunctionService.compile(NewBaseApplication.getContext(), a3, biz, str);
                    Object call = iLegoFunctionService.call(arrayList);
                    if (call instanceof JSONObject) {
                        JSONObject jSONObject = (JSONObject) call;
                        int optInt3 = jSONObject.optInt("width", aVar.a());
                        int optInt4 = jSONObject.optInt("height", aVar.b());
                        dynamicViewEntity.getClientExtraData().put("dynamic_view_size_width", optInt3);
                        dynamicViewEntity.getClientExtraData().put("dynamic_view_size_height", optInt4);
                        return new a(optInt3, optInt4);
                    }
                }
            } catch (Exception e) {
                Logger.logE("TemplateFileInfoUtils", l.s(e), "0");
            }
        }
        int b2 = b(dynamicViewEntity);
        int f = f(aVar.a(), dynamicTemplateEntity);
        if (b2 <= 0) {
            b2 = aVar.a();
        }
        if (f <= 0) {
            f = aVar.b();
        }
        try {
            dynamicViewEntity.getClientExtraData().put("dynamic_view_size_width", b2);
            dynamicViewEntity.getClientExtraData().put("dynamic_view_size_height", f);
        } catch (JSONException e2) {
            Logger.logE("TemplateFileInfoUtils", e2.getMessage(), "0");
        }
        return new a(b2, f);
    }

    public static a h(DynamicViewEntity dynamicViewEntity, a aVar, ILegoModuleService.Biz biz, String str) {
        int a2;
        int b;
        if (dynamicViewEntity == null) {
            return aVar;
        }
        DynamicTemplateEntity dynamicTemplateEntity = dynamicViewEntity.getDynamicTemplateEntity();
        if (dynamicTemplateEntity == null) {
            return aVar;
        }
        int optInt = dynamicViewEntity.getClientExtraData().optInt("dynamic_view_size_width", -1);
        int optInt2 = dynamicViewEntity.getClientExtraData().optInt("dynamic_view_size_height", -1);
        if (optInt != -1 && optInt2 != -1) {
            int a3 = aVar.a();
            int b2 = aVar.b();
            if ((a3 <= 0 || optInt == a3) && (b2 <= 0 || optInt2 == b2)) {
                return new a(optInt, optInt2);
            }
        }
        String a4 = c.a(dynamicTemplateEntity.getFileInfo(), "size_expr");
        if (!TextUtils.isEmpty(a4) && Router.hasRoute("lego.ILegoFunctionService")) {
            ILegoFunctionService iLegoFunctionService = (ILegoFunctionService) Router.build("lego.ILegoFunctionService").getModuleService(ILegoFunctionService.class);
            try {
                ArrayList arrayList = new ArrayList();
                JSONObject jSONObjectData = dynamicViewEntity.getJSONObjectData();
                if (jSONObjectData != null) {
                    jSONObjectData.put("estimated_width", aVar.a());
                    jSONObjectData.put("estimated_height", aVar.b());
                    arrayList.add(dynamicViewEntity.getJSONObjectData());
                    iLegoFunctionService.compile(NewBaseApplication.getContext(), a4, biz, str);
                    Object call = iLegoFunctionService.call(arrayList);
                    if (call instanceof JSONObject) {
                        JSONObject jSONObject = (JSONObject) call;
                        int optInt3 = jSONObject.optInt("width");
                        int optInt4 = jSONObject.optInt("height");
                        if (optInt3 > 0) {
                            a2 = ScreenUtil.dip2px(optInt3);
                        } else {
                            a2 = aVar.a();
                        }
                        if (optInt4 > 0) {
                            b = ScreenUtil.dip2px(optInt4);
                        } else {
                            b = aVar.b();
                        }
                        dynamicViewEntity.getClientExtraData().put("dynamic_view_size_width", a2);
                        dynamicViewEntity.getClientExtraData().put("dynamic_view_size_height", b);
                        return new a(a2, b);
                    }
                }
            } catch (Exception e) {
                Logger.logE("TemplateFileInfoUtils", l.s(e), "0");
            }
        }
        int b3 = b(dynamicViewEntity);
        int f = f(aVar.a(), dynamicTemplateEntity);
        if (b3 <= 0) {
            b3 = aVar.a();
        }
        if (f <= 0) {
            f = aVar.b();
        }
        try {
            dynamicViewEntity.getClientExtraData().put("dynamic_view_size_width", b3);
            dynamicViewEntity.getClientExtraData().put("dynamic_view_size_height", f);
        } catch (JSONException e2) {
            Logger.logE("TemplateFileInfoUtils", e2.getMessage(), "0");
        }
        return new a(b3, f);
    }

    public static String i(DynamicTemplateEntity dynamicTemplateEntity) {
        if (dynamicTemplateEntity == null) {
            return null;
        }
        return c.a(dynamicTemplateEntity.getFileInfo(), "price_expr");
    }

    public static void j(DynamicViewEntity dynamicViewEntity, ILegoModuleService.Biz biz, String str) {
        if (dynamicViewEntity != null && dynamicViewEntity.getDynamicTemplateEntity() != null) {
            String i = i(dynamicViewEntity.getDynamicTemplateEntity());
            if (!TextUtils.isEmpty(i) && Router.hasRoute("lego.ILegoFunctionService")) {
                ArrayList arrayList = new ArrayList();
                ILegoFunctionService iLegoFunctionService = (ILegoFunctionService) Router.build("lego.ILegoFunctionService").getModuleService(ILegoFunctionService.class);
                try {
                    ArrayList arrayList2 = new ArrayList();
                    JSONObject jSONObjectData = dynamicViewEntity.getJSONObjectData();
                    if (jSONObjectData != null) {
                        arrayList2.add(jSONObjectData);
                        iLegoFunctionService.compile(NewBaseApplication.getContext(), i, biz, str);
                        Object call = iLegoFunctionService.call(arrayList2);
                        if (call instanceof JSONObject) {
                            JSONObject jSONObject = (JSONObject) call;
                            HashMap hashMap = new HashMap();
                            Iterator<String> keys = jSONObject.keys();
                            while (keys.hasNext()) {
                                String next = keys.next();
                                if (next instanceof String) {
                                    String str2 = next;
                                    arrayList.add(str2);
                                    hashMap.put(str2, jSONObject.getJSONObject(str2));
                                }
                            }
                            dynamicViewEntity.setGoodsIdList(arrayList);
                            dynamicViewEntity.setPriceExpr(hashMap);
                        }
                    }
                } catch (Exception e) {
                    Logger.logE("TemplateFileInfoUtils", l.s(e), "0");
                }
            }
        }
    }
}
