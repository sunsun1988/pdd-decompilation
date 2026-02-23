package com.xunmeng.pinduoduo.wallet.common.ocr;

import android.app.Activity;
import android.content.ComponentCallbacks;
import android.support.v4.app.Fragment;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import com.xunmeng.pinduoduo.permission.PmmRequestPermission;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ad {
    public static boolean a(int i) {
        Logger.logI("DDPay.OcrJsApi", "[isLegal] with cardType: " + i, "0");
        if (i == 2 || i == 1) {
            return true;
        }
        return false;
    }

    public static boolean b(int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Hi", "0");
        if (a(i)) {
            o.a().f(i);
            return true;
        }
        return false;
    }

    public static void c(ComponentCallbacks componentCallbacks, int i, int i2) {
        com.xunmeng.pinduoduo.wallet.common.base.a aVar;
        if (componentCallbacks instanceof com.xunmeng.pinduoduo.wallet.common.base.a) {
            aVar = (com.xunmeng.pinduoduo.wallet.common.base.a) componentCallbacks;
        } else {
            aVar = null;
        }
        d(componentCallbacks, aVar, i, i2);
    }

    public static void d(ComponentCallbacks componentCallbacks, com.xunmeng.pinduoduo.wallet.common.base.a aVar, int i, int i2) {
        Activity activity;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Hj", "0");
        if (componentCallbacks == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075Hk", "0");
            return;
        }
        Fragment fragment = null;
        if (o.a().A()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075Hl", "0");
            if (aVar != null) {
                aVar.a(i2, 0, null);
                return;
            }
            return;
        }
        if (componentCallbacks instanceof Fragment) {
            fragment = (Fragment) componentCallbacks;
            activity = fragment.getActivity();
        } else if (componentCallbacks instanceof Activity) {
            activity = (Activity) componentCallbacks;
        } else {
            Logger.logE("DDPay.OcrJsApi", "only support Fragment and Activity to start OCR: " + componentCallbacks.getClass().getCanonicalName(), "0");
            return;
        }
        Activity activity2 = activity;
        if (activity2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075Hk", "0");
        } else if (PmmCheckPermission.needRequestPermissionPmm(activity2, "com.xunmeng.pinduoduo.wallet.common.ocr.b_0", "a", "android.permission.CAMERA")) {
            PmmRequestPermission.requestPermissionsWithScenePmm(i(componentCallbacks, aVar, i, i2), 3, activity2, "scan", "com.xunmeng.pinduoduo.wallet.common.ocr.b_0", "a", "android.permission.CAMERA");
        } else {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("CARD_BIZ_TYPE_KEY", i);
                jSONObject.put("activity_style_", 1);
                jSONObject.put("support_anim", true);
            } catch (JSONException e) {
                Logger.e("DDPay.OcrJsApi", e);
            }
            Activity activity3 = activity2;
            if (fragment != null) {
                activity3 = fragment.getContext();
            }
            RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(activity3, "transac_wallet_ocr_camera.html").x(i2, fragment).C(R.anim.pdd_res_0x7f01002e, R.anim.pdd_res_0x7f010031).s(jSONObject));
        }
    }

    public static void e(Fragment fragment, com.xunmeng.pinduoduo.wallet.common.ocr.a.a aVar, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("CARD_BIZ_TYPE_KEY", aVar.b);
            jSONObject.put("SCAN_RESULT_KEY", aVar.c);
            jSONObject.put("CARD_NO_FILE_KEY", aVar.e);
            jSONObject.put("CARD_FILE_KEY", aVar.f);
            jSONObject.put("CARD_IDENTITY_NAME_KEY", aVar.d);
        } catch (JSONException e) {
            Logger.e("DDPay.OcrJsApi", e);
        }
        j(fragment, jSONObject, i);
    }

    public static void f(Fragment fragment, int i, String str, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("CARD_BIZ_TYPE_KEY", i);
            jSONObject.put("CARD_SOURCE_FILE_PATH_KEY", str);
        } catch (JSONException e) {
            Logger.e("DDPay.OcrJsApi", e);
        }
        j(fragment, jSONObject, i2);
    }

    public static void g() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075HI", "0");
        o.a().D();
    }

    private static PermissionManager.CallBack i(ComponentCallbacks componentCallbacks, com.xunmeng.pinduoduo.wallet.common.base.a aVar, final int i, final int i2) {
        final WeakReference weakReference = new WeakReference(componentCallbacks);
        final WeakReference weakReference2 = new WeakReference(aVar);
        return new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.ad.1
            @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
            public void onFailedCallBack() {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075Hf", "0");
                com.xunmeng.pinduoduo.wallet.common.base.a aVar2 = (com.xunmeng.pinduoduo.wallet.common.base.a) weakReference2.get();
                if (aVar2 != null) {
                    aVar2.a(i2, 0, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
            public void onSuccessCallBack() {
                ad.d((ComponentCallbacks) weakReference.get(), (com.xunmeng.pinduoduo.wallet.common.base.a) weakReference2.get(), i, i2);
            }
        };
    }

    private static void j(Fragment fragment, JSONObject jSONObject, int i) {
        RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(fragment.getContext(), "transac_wallet_ocr_result.html").x(i, fragment).s(jSONObject));
    }

    public static boolean h() {
        boolean b = com.xunmeng.pinduoduo.wallet.common.util.o.b();
        Logger.logI("DDPay.OcrJsApi", "[isEnabled]: " + b, "0");
        return b;
    }
}
