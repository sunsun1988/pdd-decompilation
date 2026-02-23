package com.xunmeng.pinduoduo.web;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.fastjs.main.CurrentCoreInfo;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.prerender.PreRenderBean;
import java.io.File;
import meco.logger.MecoShell;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AppWebApiImpl implements com.xunmeng.pinduoduo.bc.a {
    private static final String TAG = "Uno.AppWebApiImpl";
    private static CurrentCoreInfo sCurrCoreInfo;
    private String mCurrUA = null;
    private static final AppWebApiImpl INSTANCE = new AppWebApiImpl();
    private static String systemUserAgent = com.pushsdk.a.d;

    @Override // com.xunmeng.pinduoduo.bc.a
    public JSONObject checkInsetPageArgs(JSONObject jSONObject) {
        return checkInsetPageArgs(jSONObject, false, true, false);
    }

    private CurrentCoreInfo getCurrentCoreInfo() {
        CurrentCoreInfo currentCoreInfo = sCurrCoreInfo;
        if (currentCoreInfo != null) {
            return currentCoreInfo;
        }
        CurrentCoreInfo currentCoreInfoByMMKV = getCurrentCoreInfoByMMKV();
        if (currentCoreInfoByMMKV != null) {
            sCurrCoreInfo = currentCoreInfoByMMKV;
            return currentCoreInfoByMMKV;
        }
        sCurrCoreInfo = new CurrentCoreInfo();
        if (!FastJS.tryInit(NewBaseApplication.getContext())) {
            return sCurrCoreInfo;
        }
        try {
        } catch (Throwable th) {
            Logger.e(TAG, "getCurrentCoreInfo exception", th);
        }
        if (com.xunmeng.pinduoduo.fastjs.utils.j.a() && mecox.c.a.d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Pn", "0");
            updateCurrCoreInfo(MecoShell.getInstance().getMecoUserAgent(), "MECO", MecoShell.getInstance().getMecoCoreVersion());
            saveCoreInfoToMMKVAsync();
            return sCurrCoreInfo;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Po", "0");
        if (Build.VERSION.SDK_INT >= 17) {
            updateCurrCoreInfo(getSystemUserAgent(), "SYSTEM", com.xunmeng.pinduoduo.fastjs.utils.m.f(sCurrCoreInfo.getUa()));
            saveCoreInfoToMMKVAsync();
            return sCurrCoreInfo;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Pp", "0");
        return sCurrCoreInfo;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$registerRefreshUA$0$AppWebApiImpl(Message0 message0) {
        try {
            CurrentCoreInfo currentCoreInfo = (CurrentCoreInfo) message0.payload.get("FastJs.message_key_core_info");
            sCurrCoreInfo = currentCoreInfo;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qh\u0005\u0007%s", "0", currentCoreInfo);
        } catch (Exception e) {
            Logger.e(TAG, "registerRefreshUA", e);
        }
    }

    private void saveCoreInfoToMMKVAsync() {
        if (sCurrCoreInfo == null) {
            return;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            ThreadPool.getInstance().newWorkerHandler(ThreadBiz.Uno).post("AppWebApiImpl#saveCoreInfoToMMKVAsync", b.f25931a);
        } else {
            FastJS.saveCoreInfoToMMKV(sCurrCoreInfo.toJson());
        }
    }

    private void updateCurrCoreInfo(String str, String str2, String str3) {
        CurrentCoreInfo currentCoreInfo = sCurrCoreInfo;
        if (currentCoreInfo == null) {
            return;
        }
        currentCoreInfo.setUa(str);
        sCurrCoreInfo.setCoreName(str2);
        sCurrCoreInfo.setCoreVersion(str3);
    }

    @Override // com.xunmeng.pinduoduo.bc.a
    public void addThirdPartyWebParams(ForwardProps forwardProps, String str) {
        JSONObject jSONObject;
        if (forwardProps == null) {
            return;
        }
        try {
            String props = forwardProps.getProps();
            if (!TextUtils.isEmpty(props)) {
                jSONObject = new JSONObject(props);
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.put("third_party_biz", str);
            forwardProps.setProps(jSONObject.toString());
        } catch (Exception e) {
            Logger.e(TAG, "addThirdPartyWebParams: ", e);
        }
    }

    @Override // com.xunmeng.pinduoduo.bc.a
    public JSONObject checkInsetPageArgs(JSONObject jSONObject, boolean z, boolean z2, boolean z3) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("IS_INSET_WEBVIEW", true);
            if (z2) {
                jSONObject.put("activity_style_", 3);
            }
            if (!z) {
                jSONObject.put("never_pull_refresh", true);
            }
            if (z3) {
                jSONObject.put("IS_FAKE_ISOLATE", true);
            }
            jSONObject.put("INSET_PAGE_CREATE_TIME", SystemClock.elapsedRealtime());
        } catch (Exception e) {
            Logger.e(TAG, "checkInsetPageArgs: error is %s", e);
        }
        return jSONObject;
    }

    @Override // com.xunmeng.pinduoduo.bc.a
    public String getSystemUserAgent() {
        if (!TextUtils.isEmpty(systemUserAgent)) {
            return systemUserAgent;
        }
        Context context = NewBaseApplication.getContext();
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                if (AbTest.instance().isFlowControl("ab_use_new_read_logic_getDefaultUserAgent", true) && context != null) {
                    File filesDir = context.getFilesDir();
                    if (filesDir != null && filesDir.canWrite() && filesDir.exists()) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00075PA\u0005\u0007%s", "0", filesDir.toString());
                        systemUserAgent = com.xunmeng.pinduoduo.fastjs.utils.h.a(context);
                    }
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075PB", "0");
                    systemUserAgent = com.xunmeng.pinduoduo.fastjs.utils.h.a(context);
                }
            } catch (Throwable th) {
                Logger.e(TAG, "getSystemUserAgent", th);
            }
        }
        if (TextUtils.isEmpty(systemUserAgent)) {
            systemUserAgent = System.getProperty("http.agent");
        }
        if (TextUtils.isEmpty(systemUserAgent)) {
            systemUserAgent = "Mozilla/5.0 (Linux; Android " + Build.VERSION.RELEASE + "; " + Build.MODEL + " Build/" + Build.ID + ")";
        }
        StringBuilder sb = new StringBuilder();
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(systemUserAgent);
        for (int i = 0; i < m; i++) {
            char charAt = systemUserAgent.charAt(i);
            if (charAt > 31 && charAt < 127) {
                sb.append(charAt);
            } else {
                sb.append(com.xunmeng.pinduoduo.aop_defensor.h.h("\\u%04x", Integer.valueOf(charAt)));
            }
        }
        String sb2 = sb.toString();
        systemUserAgent = sb2;
        Logger.logD(com.pushsdk.a.d, "\u0005\u00075Qc\u0005\u0007%s", "0", sb2);
        return systemUserAgent;
    }

    private AppWebApiImpl() {
        registerRefreshUA();
    }

    private CurrentCoreInfo getCurrentCoreInfoByMMKV() {
        String coreInfoFromMMKV = FastJS.getCoreInfoFromMMKV();
        if (TextUtils.isEmpty(coreInfoFromMMKV)) {
            return null;
        }
        return CurrentCoreInfo.getFromJson(coreInfoFromMMKV);
    }

    private String getDefaultUA() {
        String b = com.xunmeng.pinduoduo.basekit.a.b.b().b();
        if (TextUtils.isEmpty(b)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075NZ", "0");
        }
        return b;
    }

    private void registerRefreshUA() {
        MessageCenter.getInstance().register(a.f25929a, "FastJs.message_center_core_info");
    }

    @Override // com.xunmeng.pinduoduo.bc.a
    public String getCurrentCoreName() {
        if (!com.android.meco.base.utils.i.a(NewBaseApplication.getContext())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075ON", "0");
            CurrentCoreInfo currentCoreInfoByMMKV = getCurrentCoreInfoByMMKV();
            if (currentCoreInfoByMMKV != null) {
                return currentCoreInfoByMMKV.getCoreName();
            }
            return EBizType.UNKNOWN_BIZCODE;
        }
        return getCurrentCoreInfo().getCoreName();
    }

    @Override // com.xunmeng.pinduoduo.bc.a
    public String getCurrentCoreVersion() {
        if (!com.android.meco.base.utils.i.a(NewBaseApplication.getContext())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075OO", "0");
            CurrentCoreInfo currentCoreInfoByMMKV = getCurrentCoreInfoByMMKV();
            if (currentCoreInfoByMMKV == null) {
                return "0";
            }
            return currentCoreInfoByMMKV.getCoreVersion();
        }
        return getCurrentCoreInfo().getCoreVersion();
    }

    @Override // com.xunmeng.pinduoduo.bc.a
    public Pair<String, String> getCurrentPreRenderStatus() {
        String str;
        Page c;
        PreRenderBean h = com.xunmeng.pinduoduo.web.prerender.l.h();
        if (h == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075OP", "0");
            return null;
        }
        String tempStatus = h.getTempStatus();
        WebFragment renderFragment = h.getRenderFragment();
        if (renderFragment != null && (c = renderFragment.c()) != null) {
            str = c.o();
        } else {
            str = com.pushsdk.a.d;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075OQ\u0005\u0007%s\u0005\u0007%s", "0", str, tempStatus);
        return Pair.create(str, tempStatus);
    }

    public String getCurrentUserAgent() {
        try {
        } catch (Throwable th) {
            Logger.e(TAG, "getCurrentUserAgent", th);
        }
        if (!com.android.meco.base.utils.i.a(NewBaseApplication.getContext())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075OJ", "0");
            return getDefaultUA();
        } else if (!TextUtils.isEmpty(this.mCurrUA)) {
            return this.mCurrUA;
        } else {
            String b = com.xunmeng.pinduoduo.web.j.x.b(getCurrentCoreInfo().getUa());
            if (!TextUtils.isEmpty(b)) {
                this.mCurrUA = b;
                return b;
            }
            return getDefaultUA();
        }
    }

    public static AppWebApiImpl getInstance() {
        return INSTANCE;
    }
}
