package com.xunmeng.pinduoduo.app_album.album.pddimage;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.arch.lifecycle.f;
import android.content.Context;
import android.graphics.Bitmap;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_album.album.a.h;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.chat.api.a.d;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.interfaces.g;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.permission.scene_manager.c;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.sensitive_api.storage.e;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.CustomWebView;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PDDSaveImage implements f, g {
    private static final boolean ENABLE_SAVE_IMAGE_TOAST = com.xunmeng.pinduoduo.apollo.a.l().s("ab_pdd_image_save_show_toast_590", false);
    private static String myScene = "album";
    private BaseFragment hostFragment;
    private CustomWebView mSnapView;
    private Page page;
    private com.xunmeng.pinduoduo.meepo.core.base.g pageController;
    private Fragment snapFragment;
    private FrameLayout snapFragmentContainer;
    private Map<String, ICommonCallBack> bridgeCallbackMap = new HashMap();
    private boolean mSaveAlbum = true;
    protected MessageReceiver receiver = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.app_album.album.pddimage.PDDSaveImage.2
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            char c;
            String str = message0.name;
            int i = l.i(str);
            if (i != -1116343476) {
                if (i == 1764274797 && l.R(str, "onWebImageSharePageLoaded")) {
                    c = 0;
                }
                c = 65535;
            } else {
                if (l.R(str, "sensitive_message_image_downloaded")) {
                    c = 1;
                }
                c = 65535;
            }
            if (c != 0) {
                if (c == 1) {
                    if (message0.payload.optBoolean("is_success")) {
                        if (PDDSaveImage.ENABLE_SAVE_IMAGE_TOAST) {
                            ToastUtil.showToast(PDDSaveImage.this.hostFragment.getContext(), ImString.get(R.string.app_album_save_success));
                        }
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00071YK\u0005\u0007%s", "0", PDDSaveImage.this.page);
                        return;
                    }
                    if (PDDSaveImage.ENABLE_SAVE_IMAGE_TOAST) {
                        ToastUtil.showToast(PDDSaveImage.this.hostFragment.getContext(), ImString.get(R.string.app_album_save_fail));
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00071YL\u0005\u0007%s", "0", PDDSaveImage.this.page);
                    return;
                }
                return;
            }
            MessageCenter.getInstance().unregister(PDDSaveImage.this.receiver, "onWebImageSharePageLoaded");
            PDDSaveImage.this.onWebImageSharePageLoaded(message0.payload);
        }
    };

    private void performSave(String str, ICommonCallBack iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00071YM\u0005\u0007%s", "0", str);
        MessageCenter.getInstance().register(this.receiver, "message_image_downloaded");
        MessageCenter.getInstance().register(this.receiver, "sensitive_message_image_downloaded");
        if (str.startsWith(h.e)) {
            performSaveBase64(iCommonCallBack, str);
            return;
        }
        new com.xunmeng.pinduoduo.av.b(ThreadBiz.Album).a(new com.xunmeng.pinduoduo.common.d.a("IMAGE_TYPE", str), new Object[0]);
        iCommonCallBack.invoke(0, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String onWebImageSharePageLoaded(JSONObject jSONObject) {
        ICommonCallBack iCommonCallBack;
        BaseFragment baseFragment;
        if (this.mSnapView != null && (baseFragment = this.hostFragment) != null && baseFragment.isAdded() && jSONObject != null && jSONObject.optInt("status") == 1) {
            this.mSnapView.buildDrawingCache();
            Bitmap drawingCache = this.mSnapView.getDrawingCache();
            if (drawingCache != null) {
                StorageApi.l(StorageApi.Params.p().r(drawingCache).z(SceneType.APP_ALBUM).x(true).w(".png").u(StorageApi.Params.FileType.IMAGE).y(false).A(), new e() { // from class: com.xunmeng.pinduoduo.app_album.album.pddimage.PDDSaveImage.3
                    @Override // com.xunmeng.pinduoduo.sensitive_api.storage.e
                    public void a(int i) {
                        PLog.logV("Uno.PDDSaveImage", "snap image save result: " + i, "0");
                    }
                });
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00071Z0", "0");
                d.b().i("getDrawingCache is null");
            }
        }
        Map<String, ICommonCallBack> map = this.bridgeCallbackMap;
        if (map != null) {
            iCommonCallBack = (ICommonCallBack) l.h(map, "pdd_image");
        } else {
            iCommonCallBack = null;
        }
        if (iCommonCallBack != null) {
            if (TextUtils.isEmpty(null)) {
                iCommonCallBack.invoke(60000, new JSONObject());
            } else {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("img_url", (Object) null);
                    iCommonCallBack.invoke(0, jSONObject2);
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }
        removeSnapView();
        return null;
    }

    private void removeSnapFragment() {
        Fragment l = this.page.l();
        if (l == null) {
            Logger.logI("Uno.PDDSaveImage", "removeSnapFragment fail, fragment == null " + this.page.o(), "0");
            return;
        }
        FragmentManager childFragmentManager = l.getChildFragmentManager();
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
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Zk", "0");
        } catch (Throwable unused) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Zx\u0005\u0007%s", "0", this.page.l());
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.g
    public Context getActivityContext() {
        return this.page.m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$save$0$PDDSaveImage(String str, ICommonCallBack iCommonCallBack, boolean z) {
        if (z) {
            performSave(str, iCommonCallBack);
        } else {
            iCommonCallBack.invoke(600350, null);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void save(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) {
        FragmentActivity fragmentActivity;
        BaseFragment baseFragment = this.hostFragment;
        if (baseFragment != null) {
            fragmentActivity = baseFragment.getActivity();
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        Logger.logI("Uno.PDDSaveImage", "album jsapi: save, data: " + data, "0");
        if (data == null) {
            if (iCommonCallBack != null) {
                iCommonCallBack.invoke(60003, null);
                return;
            }
            return;
        }
        final String optString = data.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
        data.optInt("location");
        if (!l.R(com.pushsdk.a.d, data.optString(BaseFragment.EXTRA_KEY_SCENE))) {
            myScene = data.optString(BaseFragment.EXTRA_KEY_SCENE);
        }
        if (TextUtils.isEmpty(optString)) {
            iCommonCallBack.invoke(60003, null);
        } else if (!com.xunmeng.pinduoduo.app_album.album.a.e.a(myScene, true, true)) {
            com.xunmeng.pinduoduo.app_album.album.a.e.b(myScene, new c(this, optString, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.app_album.album.pddimage.a
                private final PDDSaveImage c;
                private final String d;
                private final ICommonCallBack e;

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void a(boolean z) {
                    this.c.lambda$save$0$PDDSaveImage(this.d, this.e, z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.c = this;
                    this.d = optString;
                    this.e = iCommonCallBack;
                }

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                    com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
                }
            }, true, true);
        } else {
            performSave(optString, iCommonCallBack);
        }
    }

    public PDDSaveImage(Page page) {
        this.page = page;
        this.hostFragment = (BaseFragment) page.l();
        this.pageController = page.u();
        BaseFragment baseFragment = this.hostFragment;
        if (baseFragment != null) {
            baseFragment.getLifecycle().a(this);
        }
    }

    private void performSaveBase64(final ICommonCallBack iCommonCallBack, final String str) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Album, "PDDSaveImage#performSaveBase64", new Runnable(this, str, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.app_album.album.pddimage.b

            /* renamed from: a  reason: collision with root package name */
            private final PDDSaveImage f6889a;
            private final String b;
            private final ICommonCallBack c;

            @Override // java.lang.Runnable
            public void run() {
                this.f6889a.lambda$performSaveBase64$1$PDDSaveImage(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6889a = this;
                this.b = str;
                this.c = iCommonCallBack;
            }
        });
    }

    private void saveLocalPhotoWithSensitive(final ICommonCallBack iCommonCallBack, byte[] bArr, String str) {
        StorageApi.l(StorageApi.Params.p().p(bArr).z(SceneType.SAVE_IMAGE).x(true).w(str).u(StorageApi.Params.FileType.IMAGE).y(false).A(), new e() { // from class: com.xunmeng.pinduoduo.app_album.album.pddimage.PDDSaveImage.1
            @Override // com.xunmeng.pinduoduo.sensitive_api.storage.e
            public void a(int i) {
                boolean z;
                boolean z2 = false;
                if (i == 0) {
                    iCommonCallBack.invoke(0, null);
                } else {
                    iCommonCallBack.invoke(60000, null);
                }
                Message0 message0 = new Message0("sensitive_message_image_downloaded");
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                message0.put("is_success", Boolean.valueOf(z));
                MessageCenter.getInstance().send(message0);
                StringBuilder sb = new StringBuilder();
                sb.append("performSaveBase64 success:");
                if (i == 0) {
                    z2 = true;
                }
                sb.append(z2);
                PLog.logI("Uno.PDDSaveImage", sb.toString(), "0");
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.interfaces.g
    public ICommonCallBack getCallbackFromKey(String str) {
        Map<String, ICommonCallBack> map;
        if (!TextUtils.isEmpty(str) && (map = this.bridgeCallbackMap) != null) {
            return (ICommonCallBack) l.h(map, str);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$performSaveBase64$1$PDDSaveImage(String str, ICommonCallBack iCommonCallBack) {
        try {
            byte[] decode = Base64.decode(h.h(str), 0);
            saveLocalPhotoWithSensitive(iCommonCallBack, decode, "." + h.f(str));
        } catch (Throwable th) {
            PLog.e("Uno.PDDSaveImage", "performSaveBase64 exception", th);
            iCommonCallBack.invoke(60000, null);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onFragmentDestroy() {
        MessageCenter.getInstance().unregister(this.receiver);
    }

    private void removeSnapView() {
        removeSnapFragment();
    }
}
