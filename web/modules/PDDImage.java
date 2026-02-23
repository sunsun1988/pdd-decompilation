package com.xunmeng.pinduoduo.web.modules;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.interfaces.g;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.permission.scene_manager.PermissionRequestBuilder;
import com.xunmeng.pinduoduo.permission.scene_manager.f;
import com.xunmeng.pinduoduo.permission.scene_manager.j;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.AppWebApiImpl;
import com.xunmeng.pinduoduo.widget.CustomWebView;
import com.xunmeng.router.Router;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PDDImage implements DefaultLifecycleObserver, g {
    private boolean deleteGenerateCacheOnDestroy;
    public BaseFragment hostFragment;
    private CustomWebView mSnapView;
    public Page page;
    private com.xunmeng.pinduoduo.meepo.core.base.g pageController;
    private Fragment snapFragment;
    private FrameLayout snapFragmentContainer;
    public static final boolean ENABLE_SAVE_IMAGE_TOAST = com.xunmeng.pinduoduo.apollo.a.l().s("ab_pdd_image_save_show_toast_590", false);
    private static final boolean ENABLE_PERMISSION_ADAPTER = com.xunmeng.pinduoduo.apollo.a.l().s("ab_permission_adapter_64800", com.xunmeng.pinduoduo.operation.a.a.f18618a);
    private static final boolean ENABLE_CHANGE_PERMISSION_API = AbTest.instance().isFlowControl("ab_change_permission_api_6540", com.xunmeng.pinduoduo.operation.a.a.f18618a);
    public Map<String, ICommonCallBack> bridgeCallbackMap = new HashMap();
    private boolean mSaveAlbum = true;
    protected MessageReceiver receiver = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.web.modules.PDDImage.3
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            char c;
            String str = message0.name;
            int i = l.i(str);
            if (i != -1073989181) {
                if (i == 1764274797 && l.R(str, "onWebImageSharePageLoaded")) {
                    c = 0;
                }
                c = 65535;
            } else {
                if (l.R(str, "message_image_downloaded")) {
                    c = 1;
                }
                c = 65535;
            }
            if (c != 0) {
                if (c == 1) {
                    String optString = message0.payload.optString("path");
                    if (!TextUtils.isEmpty(optString)) {
                        if (PDDImage.ENABLE_SAVE_IMAGE_TOAST) {
                            ToastUtil.showToast(PDDImage.this.hostFragment.getContext(), (int) R.string.download_success);
                        }
                        try {
                            com.xunmeng.pinduoduo.sensitive_api.c.f(NewBaseApplication.getContext(), optString, "com.xunmeng.pinduoduo.web.modules.PDDImage");
                            com.xunmeng.pinduoduo.sensitive_api.c.g(NewBaseApplication.getContext(), optString, "com.xunmeng.pinduoduo.web.modules.PDDImage");
                        } catch (Exception e) {
                            PLog.logI("Uno.PDDImage", "Exception message:=" + Log.getStackTraceString(e), "0");
                        }
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075Y3\u0005\u0007%s", "0", PDDImage.this.page);
                        return;
                    }
                    if (PDDImage.ENABLE_SAVE_IMAGE_TOAST) {
                        ToastUtil.showToast(PDDImage.this.hostFragment.getContext(), (int) R.string.download_faild);
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075Y9\u0005\u0007%s", "0", PDDImage.this.page);
                    return;
                }
                return;
            }
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).removeCallbacksAndMessages(PDDImage.this);
            MessageCenter.getInstance().unregister(PDDImage.this.receiver, "onWebImageSharePageLoaded");
            PDDImage.this.onWebImageSharePageLoaded(message0.payload);
        }
    };
    private Runnable mGenerateTimeout = new Runnable() { // from class: com.xunmeng.pinduoduo.web.modules.PDDImage.4
        @Override // java.lang.Runnable
        public void run() {
            ICommonCallBack iCommonCallBack;
            if (PDDImage.this.hostFragment.isAdded() && (iCommonCallBack = (ICommonCallBack) l.h(PDDImage.this.bridgeCallbackMap, "pdd_image")) != null) {
                iCommonCallBack.invoke(60302, new JSONObject());
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$generate$0$PDDImage(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack, boolean z) {
        if (z) {
            try {
                generate(bridgeRequest, iCommonCallBack);
            } catch (JSONException unused) {
                iCommonCallBack.invoke(60000, null);
            }
        } else if (iCommonCallBack != null) {
            iCommonCallBack.invoke(600350, null);
        }
    }

    private void generateWithUno(String str, int i, int i2, ICommonCallBack iCommonCallBack) {
        try {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_pdd_image_change_inset_page_create", false)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075YJ", "0");
                JSONObject jSONObject = new JSONObject();
                AppWebApiImpl.getInstance().checkInsetPageArgs(jSONObject, false, false, false);
                jSONObject.put("NORMAL_UI_STYLE", "normal_transparent_ui_style");
                this.snapFragment = RouterService.getInstance().getFragment(this.page.n(), str, jSONObject);
            } else {
                ForwardProps forwardProps = new ForwardProps(str);
                forwardProps.setType("web");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("NORMAL_UI_STYLE", "normal_transparent_ui_style");
                jSONObject2.put("never_pull_refresh", true);
                forwardProps.setProps(jSONObject2.toString());
                this.snapFragment = (Fragment) Router.build("web").getFragment(this.page.n());
                Bundle bundle = new Bundle();
                bundle.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps);
                this.snapFragment.setArguments(bundle);
            }
            FrameLayout frameLayout = new FrameLayout(this.page.m());
            this.snapFragmentContainer = frameLayout;
            frameLayout.setId(R.id.pdd_res_0x7f091143);
            ((ViewGroup) this.pageController.i()).addView(this.snapFragmentContainer, 0, new ViewGroup.LayoutParams(i, i2));
            com.xunmeng.pinduoduo.base.a.a aVar = (com.xunmeng.pinduoduo.base.a.a) this.snapFragment;
            aVar.c().t().n(new com.xunmeng.pinduoduo.web.modules.a.a(aVar.c()));
            this.page.l().getChildFragmentManager().beginTransaction().add(R.id.pdd_res_0x7f091143, this.snapFragment).commitNow();
            if (aVar.c().i() instanceof CustomWebView) {
                CustomWebView customWebView = (CustomWebView) aVar.c().i();
                this.mSnapView = customWebView;
                customWebView.setAlpha(0.0f);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Zf\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", this.snapFragment, this.snapFragmentContainer, this.mSnapView);
        } catch (Throwable th) {
            Logger.i("Uno.PDDImage", "generateWithUno exception ", th);
            iCommonCallBack.invoke(60000, null);
        }
    }

    private String getCacheDir() {
        return l.E(this.hostFragment.getContext()).getAbsolutePath() + File.separator + "jsapi_pdd_image";
    }

    private boolean isSDKAfterR() {
        if (com.aimi.android.common.build.a.v >= 30 && Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        return false;
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void generate(final BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) throws JSONException {
        boolean z;
        FragmentActivity activity = this.hostFragment.getActivity();
        if (activity == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        String optString = data.optString("scene_id");
        if (ENABLE_CHANGE_PERMISSION_API) {
            int hasPermission = hasPermission(optString);
            if (hasPermission != f.a.f19056a && hasPermission != f.a.b) {
                if (hasPermission == f.a.c) {
                    j.c(PermissionRequestBuilder.build().scene(optString).readStorage().writeStorage().callback(new com.xunmeng.pinduoduo.permission.scene_manager.c(this, bridgeRequest, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.web.modules.d
                        private final PDDImage c;
                        private final BridgeRequest d;
                        private final ICommonCallBack e;

                        @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                        public void a(boolean z2) {
                            this.c.lambda$generate$0$PDDImage(this.d, this.e, z2);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.c = this;
                            this.d = bridgeRequest;
                            this.e = iCommonCallBack;
                        }

                        @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                        public void b(boolean z2, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                            com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z2, eVar);
                        }
                    }));
                    return;
                }
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Y5\u0005\u0007%s", "0", optString);
                iCommonCallBack.invoke(60003, null);
                return;
            }
        } else if (!isSDKAfterR() && !PermissionManager.hasWriteStoragePermission(activity)) {
            PermissionManager.requestReadStoragePermission(new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.web.modules.PDDImage.1
                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                public void onFailedCallBack() {
                    ICommonCallBack iCommonCallBack2 = iCommonCallBack;
                    if (iCommonCallBack2 != null) {
                        iCommonCallBack2.invoke(600350, null);
                    }
                }

                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                public void onSuccessCallBack() {
                    try {
                        PDDImage.this.generate(bridgeRequest, iCommonCallBack);
                    } catch (JSONException unused) {
                        iCommonCallBack.invoke(60000, null);
                    }
                }
            }, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO");
            return;
        }
        String optString2 = data.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
        int optInt = data.optInt("width");
        int optInt2 = data.optInt("height");
        if (data.optInt("save_album", 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.mSaveAlbum = z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Y7\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", optString2, Integer.valueOf(optInt), Integer.valueOf(optInt2));
        if (!TextUtils.isEmpty(optString2) && optInt > 0 && optInt2 > 0) {
            if (optInt > this.pageController.i().getWidth() || optInt2 > this.pageController.i().getHeight()) {
                float f = optInt;
                float width = (this.pageController.i().getWidth() * 1.0f) / f;
                float f2 = optInt2;
                float height = (this.pageController.i().getHeight() * 1.0f) / f2;
                if (width < height) {
                    optInt = this.pageController.i().getWidth();
                    optInt2 = (int) (f2 * width);
                } else {
                    optInt = (int) (f * height);
                    optInt2 = this.pageController.i().getHeight();
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075YH\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(optInt), Integer.valueOf(optInt2), Float.valueOf(width), Float.valueOf(height));
            }
            generateWithUno(optString2, optInt, optInt2, iCommonCallBack);
            MessageCenter.getInstance().register(this.receiver, "onWebImageSharePageLoaded");
            l.I(this.bridgeCallbackMap, "pdd_image", iCommonCallBack);
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).postDelayed("PDDImage#mGenerateTimeout", this.mGenerateTimeout, this, com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.apollo.a.l().y("image.group_generate_timeout", "15"), 15L) * 1000);
            return;
        }
        iCommonCallBack.invoke(60003, new JSONObject());
    }

    @Override // com.xunmeng.pinduoduo.interfaces.g
    public Context getActivityContext() {
        return this.page.m();
    }

    public String onWebImageSharePageLoaded(JSONObject jSONObject) {
        String str = null;
        if (this.mSnapView != null && this.hostFragment.isAdded() && jSONObject != null && jSONObject.optInt("status") == 1) {
            this.mSnapView.buildDrawingCache();
            Bitmap drawingCache = this.mSnapView.getDrawingCache();
            if (drawingCache != null) {
                String str2 = getCacheDir() + File.separator + l.q(this) + "_share_snap_" + (System.currentTimeMillis() / 1000) + ".png";
                try {
                    com.android.meco.base.utils.d.e(str2);
                    com.xunmeng.pinduoduo.chat.api.a.a.j(drawingCache, str2);
                    this.deleteGenerateCacheOnDestroy = true;
                    if (this.mSaveAlbum) {
                        StorageApi.l(StorageApi.Params.p().r(drawingCache).z(SceneType.SHARE).u(StorageApi.Params.FileType.IMAGE).x(true).A(), new com.xunmeng.pinduoduo.sensitive_api.storage.e() { // from class: com.xunmeng.pinduoduo.web.modules.PDDImage.5
                            @Override // com.xunmeng.pinduoduo.sensitive_api.storage.e
                            public void a(int i) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00075XY\u0005\u0007%d", "0", Integer.valueOf(i));
                            }
                        });
                    }
                    str = str2;
                } catch (IOException e) {
                    Logger.e("Uno.PDDImage", "onWebImageSharePageLoaded: save image failed", e);
                }
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075ZL", "0");
                com.xunmeng.pinduoduo.chat.api.a.d.b().i("getDrawingCache is null");
            }
        }
        ICommonCallBack iCommonCallBack = (ICommonCallBack) l.h(this.bridgeCallbackMap, "pdd_image");
        if (iCommonCallBack != null) {
            if (TextUtils.isEmpty(str)) {
                iCommonCallBack.invoke(60000, new JSONObject());
            } else {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("img_url", str);
                    iCommonCallBack.invoke(0, jSONObject2);
                } catch (JSONException e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
            }
        }
        removeSnapView();
        return str;
    }

    public PDDImage(Page page) {
        this.page = page;
        this.hostFragment = (BaseFragment) page.l();
        this.pageController = page.u();
        this.hostFragment.getLifecycle().a(this);
    }

    private int hasPermission(String str) {
        return com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a(str).d());
    }

    private void removeSnapFragment() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_fix_remove_snap_fragment_6130", false) && this.page.l() != null && this.page.l().getHost() == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075ZN", "0");
            return;
        }
        FragmentManager childFragmentManager = this.page.l().getChildFragmentManager();
        if (childFragmentManager == null) {
            Logger.logI("Uno.PDDImage", "removeSnapFragment fail, fragmentManager == null, currentFragment:%s " + this.page.l(), "0");
            return;
        }
        try {
            if (this.snapFragment != null) {
                childFragmentManager.beginTransaction().remove(this.snapFragment).commit();
                this.snapFragment = null;
            }
            if (this.snapFragmentContainer != null) {
                ((ViewGroup) this.pageController.i()).removeView(this.snapFragmentContainer);
                this.snapFragmentContainer = null;
            }
            if (this.mSnapView != null) {
                this.mSnapView = null;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000760q", "0");
        } catch (Throwable unused) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000760r\u0005\u0007%s", "0", this.page.l());
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.g
    public ICommonCallBack getCallbackFromKey(String str) {
        Map<String, ICommonCallBack> map;
        if (!TextUtils.isEmpty(str) && (map = this.bridgeCallbackMap) != null) {
            return (ICommonCallBack) l.h(map, str);
        }
        return null;
    }

    public void onFragmentDestroy() {
        MessageCenter.getInstance().unregister(this.receiver);
        if (this.deleteGenerateCacheOnDestroy) {
            String cacheDir = getCacheDir();
            if (!TextUtils.isEmpty(cacheDir)) {
                final String str = l.q(this) + "_share_snap_";
                File[] listFiles = new File(cacheDir).listFiles(new FilenameFilter() { // from class: com.xunmeng.pinduoduo.web.modules.PDDImage.2
                    @Override // java.io.FilenameFilter
                    public boolean accept(File file, String str2) {
                        return str2.startsWith(str);
                    }
                });
                if (listFiles != null) {
                    for (File file : listFiles) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Zh\u0005\u0007%s", "0", file.getAbsolutePath());
                        com.android.meco.base.utils.d.p(file);
                    }
                }
            }
        }
    }

    private void removeSnapView() {
        removeSnapFragment();
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onCreate(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.a(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        onFragmentDestroy();
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onPause(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.d(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.c(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.b(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.e(this, lifecycleOwner);
    }
}
