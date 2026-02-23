package com.xunmeng.pinduoduo.permission;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.permission.scene_manager.t;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.util.ImString;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSPermission extends com.aimi.android.hybrid.f.c implements com.xunmeng.pinduoduo.web.o.a {
    public com.xunmeng.pinduoduo.mmkv.a immkv = com.xunmeng.pinduoduo.ag.a.f("WEB_JS_PERMISSION_MODULE", "HX");
    private ICommonCallBack requireCameraCallback;
    private ICommonCallBack requireStorageCallback;

    @JsInterface
    public void checkCameraPermission(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        checkPermission(iCommonCallBack, "android.permission.CAMERA");
    }

    @JsInterface
    public void checkScenePermission(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (bridgeRequest == null) {
            callback(iCommonCallBack, false, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        if (data == null) {
            callback(iCommonCallBack, false, null);
            return;
        }
        String optString = data.optString("permissionId");
        String optString2 = data.optString(BaseFragment.EXTRA_KEY_SCENE);
        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
            t.d(optString, optString2, iCommonCallBack);
        } else {
            callback(iCommonCallBack, false, null);
        }
    }

    @JsInterface
    public void checkStoragePermission(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        checkPermission(iCommonCallBack, "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    @Override // com.xunmeng.pinduoduo.web.o.a
    public void onResult(int i, int i2, Intent intent) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074n0\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2));
        if (i == 10025) {
            callbackStorageRequirePermission();
        } else if (i == 999999) {
            callbackCameraRequestPermission();
        }
    }

    public static void callback(ICommonCallBack iCommonCallBack, boolean z, JSONObject jSONObject) {
        int i;
        if (iCommonCallBack != null) {
            if (z) {
                i = 0;
            } else {
                i = 60000;
            }
            iCommonCallBack.invoke(i, jSONObject);
        }
    }

    private void callbackCameraRequestPermission() {
        if (this.requireCameraCallback == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074nd", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074nF", "0");
        checkCameraPermission(null, this.requireCameraCallback);
    }

    private void callbackStorageRequirePermission() {
        if (this.requireStorageCallback == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074nG", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074nH", "0");
        checkStoragePermission(null, this.requireStorageCallback);
    }

    private boolean check(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return true;
        }
        return false;
    }

    private void startSetPermissionActivity(Fragment fragment, boolean z, ICommonCallBack iCommonCallBack, int i) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074mC", "0");
            invokeCallback(2, iCommonCallBack);
            return;
        }
        String packageName = activity.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074mD", "0");
            invokeCallback(2, iCommonCallBack);
            return;
        }
        intent.setData(Uri.fromParts("package", packageName, null));
        try {
            if (!z) {
                fragment.startActivity(intent);
            } else {
                fragment.startActivityForResult(intent, i);
            }
        } catch (Throwable th) {
            Logger.i("Uno.JSPermission", "startSetPermissionActivity fail", th);
            invokeCallback(2, iCommonCallBack);
        }
    }

    @JsInterface
    public void getManagedScenes(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (bridgeRequest == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074jW", "0");
            callback(iCommonCallBack, false, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        if (data == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074jW", "0");
            callback(iCommonCallBack, false, null);
            return;
        }
        String optString = data.optString("permissionId");
        if (TextUtils.isEmpty(optString)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074jX", "0");
            callback(iCommonCallBack, false, null);
            return;
        }
        t.b(optString, iCommonCallBack);
    }

    public void invokeCallback(int i, ICommonCallBack iCommonCallBack) {
        com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
        aVar.c("status", i);
        iCommonCallBack.invoke(0, aVar.f());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showGuideDialog$0$JSPermission(ICommonCallBack iCommonCallBack, View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074nJ", "0");
        invokeCallback(2, iCommonCallBack);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showGuideDialog$1$JSPermission(Fragment fragment, ICommonCallBack iCommonCallBack, int i, View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074nI", "0");
        startSetPermissionActivity(fragment, true, iCommonCallBack, i);
    }

    @JsInterface
    public void switchScenePermission(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (bridgeRequest == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074ku", "0");
            callback(iCommonCallBack, false, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        if (data == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074ku", "0");
            callback(iCommonCallBack, false, null);
            return;
        }
        String optString = data.optString("permissionId");
        String optString2 = data.optString(BaseFragment.EXTRA_KEY_SCENE);
        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
            t.c(data.optBoolean("enable"), optString, optString2, iCommonCallBack);
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00074kU", "0");
        callback(iCommonCallBack, false, null);
    }

    private void checkPermission(ICommonCallBack iCommonCallBack, String... strArr) {
        int i;
        if (!check(getFragment())) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074l2", "0");
            iCommonCallBack.invoke(60000, null);
            return;
        }
        boolean needRequestPermission = PermissionManager.needRequestPermission(getActivity(), strArr);
        Logger.logI("Uno.JSPermission", "checkPermission needRequestPermission: " + needRequestPermission, "0");
        com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
        if (needRequestPermission) {
            i = 2;
        } else {
            i = 1;
        }
        aVar.c("status", i);
        iCommonCallBack.invoke(0, aVar.f());
    }

    private void showGuideDialog(final ICommonCallBack iCommonCallBack, final int i, String str) {
        final Fragment fragment = getFragment();
        if (!check(fragment)) {
            if (iCommonCallBack != null) {
                iCommonCallBack.invoke(60000, null);
                return;
            }
            return;
        }
        AlertDialogHelper.build(fragment.getActivity()).title(str).cancel(ImString.get(R.string.app_js_api_permission_cancel_open)).onCancel(new View.OnClickListener(this, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.permission.a

            /* renamed from: a  reason: collision with root package name */
            private final JSPermission f19040a;
            private final ICommonCallBack b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19040a.lambda$showGuideDialog$0$JSPermission(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19040a = this;
                this.b = iCommonCallBack;
            }
        }).confirm(ImString.get(R.string.app_js_api_permission_open)).onConfirm(new View.OnClickListener(this, fragment, iCommonCallBack, i) { // from class: com.xunmeng.pinduoduo.permission.b

            /* renamed from: a  reason: collision with root package name */
            private final JSPermission f19043a;
            private final Fragment b;
            private final ICommonCallBack c;
            private final int d;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19043a.lambda$showGuideDialog$1$JSPermission(this.b, this.c, this.d, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19043a = this;
                this.b = fragment;
                this.c = iCommonCallBack;
                this.d = i;
            }
        }).show();
    }

    @JsInterface
    public void checkStorageWritePermission(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (!check(getFragment())) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074lP", "0");
            iCommonCallBack.invoke(60000, null);
            return;
        }
        Activity activity = getActivity();
        if (activity == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074m0", "0");
            iCommonCallBack.invoke(60000, null);
            return;
        }
        int i = 1;
        boolean z = !PermissionManager.hasWriteStoragePermission(activity);
        Logger.logI("Uno.JSPermission", "checkStorageWritePermission needRequestPermission: " + z, "0");
        com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
        if (z) {
            i = 2;
        }
        aVar.c("status", i);
        iCommonCallBack.invoke(0, aVar.f());
    }

    @JsInterface
    public void goSettingPermission(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        Fragment fragment = getFragment();
        if (!check(fragment)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074kn", "0");
            callback(iCommonCallBack, false, null);
            return;
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && !com.xunmeng.pinduoduo.util.a.d(activity)) {
            try {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", activity.getPackageName(), null));
                intent.addFlags(268435456);
                com.xunmeng.pinduoduo.sa.aop.b.a(activity, intent, "com.xunmeng.pinduoduo.permission.JSPermission#goSettingPermission");
                callback(iCommonCallBack, true, null);
                return;
            } catch (Exception unused) {
                callback(iCommonCallBack, false, null);
                return;
            }
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00074kt", "0");
        callback(iCommonCallBack, false, null);
    }

    @JsInterface
    public void requireCameraPermission(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) {
        if (!check(getFragment())) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074mq", "0");
            iCommonCallBack.invoke(60000, null);
            return;
        }
        boolean needRequestPermission = PermissionManager.needRequestPermission(getActivity(), "android.permission.CAMERA");
        Logger.logI("Uno.JSPermission", "requireCameraPermission needRequestPermission: " + needRequestPermission, "0");
        if (!needRequestPermission) {
            invokeCallback(1, iCommonCallBack);
        } else if (this.immkv.getBoolean("IS_REQUIRE_CAMERA_PERMISSION_DENY", false)) {
            this.requireCameraCallback = iCommonCallBack;
            showGuideDialog(iCommonCallBack, MomentsUserProfileInfo.MAX_FLOWER_COUNT, ImString.get(R.string.permission_camera_go_settings));
        } else {
            PermissionManager.requestPermissions(new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.permission.JSPermission.2
                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                public void onFailedCallBack() {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074jV", "0");
                    JSPermission.this.immkv.putBoolean("IS_REQUIRE_CAMERA_PERMISSION_DENY", true);
                    JSPermission.this.invokeCallback(2, iCommonCallBack);
                }

                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                public void onSuccessCallBack() {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074jU", "0");
                    JSPermission.this.immkv.putBoolean("IS_REQUIRE_CAMERA_PERMISSION_DENY", false);
                    JSPermission.this.invokeCallback(1, iCommonCallBack);
                }
            }, 3, "android.permission.CAMERA");
        }
    }

    @JsInterface
    public void requireStorageWritePermission(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) {
        if (!check(getFragment())) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074lq", "0");
            iCommonCallBack.invoke(60000, null);
            return;
        }
        Activity activity = getActivity();
        if (activity == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074lx", "0");
            iCommonCallBack.invoke(60000, null);
            return;
        }
        boolean z = !PermissionManager.hasWriteStoragePermission(activity);
        Logger.logI("Uno.JSPermission", "requireStorageWritePermission needRequestPermission: " + z, "0");
        if (!z) {
            invokeCallback(1, iCommonCallBack);
        } else if (this.immkv.getBoolean("IS_REQUIRE_STORAGE_PERMISSION_DENY", false)) {
            this.requireStorageCallback = iCommonCallBack;
            showGuideDialog(iCommonCallBack, 10025, ImString.get(R.string.app_js_api_msg_open_permission));
        } else {
            PermissionManager.requestWriteStoragePermission(new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.permission.JSPermission.1
                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                public void onFailedCallBack() {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074jV", "0");
                    JSPermission.this.immkv.putBoolean("IS_REQUIRE_STORAGE_PERMISSION_DENY", true);
                    JSPermission.this.invokeCallback(2, iCommonCallBack);
                }

                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                public void onSuccessCallBack() {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074jU", "0");
                    JSPermission.this.immkv.putBoolean("IS_REQUIRE_STORAGE_PERMISSION_DENY", false);
                    JSPermission.this.invokeCallback(1, iCommonCallBack);
                }
            });
        }
    }

    @JsInterface
    public void getManagedPermissions(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        t.a(iCommonCallBack);
    }
}
