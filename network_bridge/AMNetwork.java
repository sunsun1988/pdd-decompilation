package com.xunmeng.pinduoduo.network_bridge;

import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.action.IAMNetwork;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.aimi.android.hybrid.f.c;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.a.b;
import com.xunmeng.basiccomponent.connectivity.a.f;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.PMMReportType;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.quickcall.c.a;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMNetwork extends c {
    public static int LIMIT_COUNT_MAX = 50;
    private IAMNetwork c;
    public static AtomicInteger hasInvokeCount = new AtomicInteger(0);
    public static AtomicBoolean hasReadConfig = new AtomicBoolean(false);
    public static int SCENE_REAL_1 = 1;
    public static int SCENE_FROM_SYSTEM_2 = 2;
    public static int SCENE_FROM_ESTIMATE_3 = 3;
    public static int SCENE_NON_NETWORK_4 = 4;
    public static double scaleArgs = 1.0d;

    private void a(String str) {
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074cS\u0005\u0007%s", "0", str);
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                LIMIT_COUNT_MAX = jSONObject.optInt("limit_count");
                scaleArgs = jSONObject.optDouble("scaleArgs");
            }
        } catch (Throwable th) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074cS\u0005\u0007%s", "0", l.r(th));
        }
    }

    private boolean a(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return true;
        }
        return false;
    }

    public boolean getInstance() {
        if (this.c != null) {
            return true;
        }
        Object moduleService = Router.build("AMNetWORK_INTERFACE").getModuleService(IAMNetwork.class);
        if (moduleService instanceof IAMNetwork) {
            this.c = (IAMNetwork) moduleService;
            return true;
        }
        return false;
    }

    @JsInterface(interruptWhenDestroyed = true)
    public void testNetworkSpeed(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        if (hasReadConfig.compareAndSet(false, true)) {
            a(Configuration.getInstance().getConfiguration("Network.config_for_jsTestNetworkSpeed", com.pushsdk.a.d));
        }
        if (iCommonCallBack == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074cy", "0");
        } else if (f.r(NewBaseApplication.c())) {
            if (hasInvokeCount.getAndIncrement() < LIMIT_COUNT_MAX) {
                ArrayList arrayList = new ArrayList();
                arrayList.add("video3.pddpic.com");
                com.xunmeng.pinduoduo.arch.quickcall.c.a.m().n(new a.c(arrayList, "/network.mp4", 1), new com.xunmeng.pinduoduo.network_bridge.a.a(iCommonCallBack), 1);
            } else {
                com.xunmeng.pinduoduo.network_bridge.a.a.c(iCommonCallBack);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074cP\u0005\u0007%s", "0", Integer.valueOf(hasInvokeCount.get()));
        } else {
            try {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074cQ", "0");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("speed", 0);
                jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, SCENE_NON_NETWORK_4);
                iCommonCallBack.invoke(0, jSONObject);
            } catch (Exception e) {
                iCommonCallBack.invoke(60000, null);
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074cR\u0005\u0007%s", "0", l.s(e));
            }
        }
    }

    private static void a(String str, Page page) {
        if (!TextUtils.isEmpty(str) && page != null && page.o() != null) {
            String str2 = null;
            if (str.contains(PMMReportType.CUSTOM_REPORT.getPath())) {
                str2 = PMMReportType.CUSTOM_REPORT.getPath();
            } else if (str.contains(PMMReportType.APP_PAGE_REPORT.getPath())) {
                str2 = PMMReportType.APP_PAGE_REPORT.getPath();
            } else if (str.contains(PMMReportType.WEB_PAGE_REPORT.getPath())) {
                str2 = PMMReportType.WEB_PAGE_REPORT.getPath();
            } else if (str.contains(PMMReportType.IMAGE_RESOURCE_REPORT.getPath())) {
                str2 = PMMReportType.IMAGE_RESOURCE_REPORT.getPath();
            } else if (str.contains(PMMReportType.FILE_RESOURCE_REPORT.getPath())) {
                str2 = PMMReportType.FILE_RESOURCE_REPORT.getPath();
            } else if (str.contains(PMMReportType.VIDEO_RESOURCE_REPORT.getPath())) {
                str2 = PMMReportType.VIDEO_RESOURCE_REPORT.getPath();
            } else if (str.contains(PMMReportType.API_ERROR_REPORT.getPath())) {
                str2 = PMMReportType.API_ERROR_REPORT.getPath();
            } else if (str.contains(PMMReportType.RESOURCE_ERROR_REPORT.getPath())) {
                str2 = PMMReportType.RESOURCE_ERROR_REPORT.getPath();
            } else if (str.contains(PMMReportType.CUSTOM_ERROR_REPORT.getPath())) {
                str2 = PMMReportType.CUSTOM_ERROR_REPORT.getPath();
            } else if (str.contains(PMMReportType.FRONT_LOG_REPORT.getPath())) {
                str2 = PMMReportType.FRONT_LOG_REPORT.getPath();
            }
            if (str2 != null) {
                HashMap hashMap = new HashMap();
                l.K(hashMap, "pmmPath", str2);
                HashMap hashMap2 = new HashMap();
                l.K(hashMap2, "pagePath", com.xunmeng.basiccomponent.titan.util.c.b(page.o()));
                ITracker.PMMReport().customReport(new c.a().q(90800L).n(hashMap2).l(hashMap).v());
            }
        }
    }

    @JsInterface
    public void getTimeInfo(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        long currentTimeMillis = System.currentTimeMillis();
        long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
        long currentTimeMillis2 = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("server_time", realLocalTimeV2);
        jSONObject.put("local_time", currentTimeMillis2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ch\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(realLocalTimeV2), Long.valueOf(currentTimeMillis2), Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void info(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        boolean z;
        String str;
        double d;
        long currentTimeMillis = System.currentTimeMillis();
        if (bridgeRequest != null) {
            z = bridgeRequest.optBoolean("force_refresh");
        } else {
            z = false;
        }
        JSONObject jSONObject = new JSONObject();
        if (!f.r(NewBaseApplication.getContext())) {
            str = "0";
        } else {
            str = "1";
        }
        jSONObject.put("reachable", str);
        jSONObject.put("network_type", f.w());
        b j = b.j();
        if (z) {
            d = j.l();
        } else {
            d = j.g;
        }
        jSONObject.put("speed", d);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074cg\u0005\u0007%d\u0005\u0007%s", "0", Long.valueOf(System.currentTimeMillis() - currentTimeMillis), Boolean.valueOf(z));
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface(interruptWhenDestroyed = true)
    public void request(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!getInstance()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074bL", "0");
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        this.c.request(data, iCommonCallBack);
        try {
            if (AbTest.instance().isFlowControl("ab_enable_monitor_pmm_from_jsapi_63100", true) && data != null) {
                a(data.optString(BaseFragment.EXTRA_KEY_PUSH_URL, com.pushsdk.a.d), (Page) getJsApiContext().a(Page.class));
            }
        } catch (Throwable th) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074c2\u0005\u0007%s", "0", l.r(th));
        }
    }

    @JsInterface
    @Deprecated
    public void request2(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        iCommonCallBack.invoke(60000, null);
    }
}
