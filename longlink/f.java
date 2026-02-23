package com.xunmeng.pinduoduo.longlink;

import android.os.Build;
import android.text.TextUtils;
import com.aimi.android.common.build.ServerEnv;
import com.aimi.android.common.http.policy.HostRouteManager;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.aidl.TitanNetworkConfig;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.HostNetConfig;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.StHeartbeatConfig;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static int f17239a = 240000;
    private static boolean f;
    private static final AtomicBoolean g = new AtomicBoolean(false);

    public static void d() {
        if (g.compareAndSet(false, true)) {
            Configuration.getInstance().registerListener("titan.ml_heartbeat_interval_config_56100", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.longlink.f.1
                @Override // com.xunmeng.core.config.d
                public void onConfigChanged(String str, String str2, String str3) {
                    if (TextUtils.equals("titan.ml_heartbeat_interval_config_56100", str)) {
                        HashMap hashMap = new HashMap();
                        f.e(hashMap, str3, false);
                        if (!hashMap.isEmpty()) {
                            com.xunmeng.basiccomponent.titan.i.H(hashMap);
                        }
                    }
                }
            });
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073SI", "0");
        }
    }

    public static void e(HashMap<Integer, StHeartbeatConfig> hashMap, String str, boolean z) {
        List<HeartBeatConfigModel> h;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        try {
            if (!TextUtils.isEmpty(str) && (h = h(str)) != null && h.size() > 0) {
                for (HeartBeatConfigModel heartBeatConfigModel : h) {
                    if (heartBeatConfigModel != null) {
                        String str2 = heartBeatConfigModel.enableUseConfigAbKey;
                        boolean z2 = false;
                        if (!TextUtils.isEmpty(str2)) {
                            z2 = AbTest.instance().isFlowControl(str2, false);
                        }
                        if (z2) {
                            if (heartBeatConfigModel.mainInterval > 0) {
                                i = heartBeatConfigModel.mainInterval;
                            } else {
                                i = f17239a;
                            }
                            if (heartBeatConfigModel.multicastInterval > 0) {
                                i2 = heartBeatConfigModel.multicastInterval;
                            } else {
                                i2 = f17239a;
                            }
                            if (heartBeatConfigModel.idcInterval > 0) {
                                i3 = heartBeatConfigModel.idcInterval;
                            } else {
                                i3 = f17239a;
                            }
                            if (heartBeatConfigModel.bg_mainHeartbeatInterval > 0) {
                                i4 = heartBeatConfigModel.bg_mainHeartbeatInterval;
                            } else {
                                i4 = f17239a;
                            }
                            if (heartBeatConfigModel.bg_multicastInterval > 0) {
                                i5 = heartBeatConfigModel.bg_multicastInterval;
                            } else {
                                i5 = f17239a;
                            }
                            if (heartBeatConfigModel.bg_idcInterval > 0) {
                                i6 = heartBeatConfigModel.bg_idcInterval;
                            } else {
                                i6 = f17239a;
                            }
                            hashMap.put(1, new StHeartbeatConfig(i, i4));
                            hashMap.put(2, new StHeartbeatConfig(i2, i5));
                            hashMap.put(3, new StHeartbeatConfig(i3, i6));
                            Logger.logI("TitanConfigProvider", "enableUseConfig:true ,enableUseConfigAbKey:" + str2 + "configHeartbeat:" + hashMap.toString(), "0");
                            return;
                        }
                    }
                }
            }
            int i7 = f17239a;
            hashMap.put(1, new StHeartbeatConfig(i7, i7));
            int i8 = f17239a;
            hashMap.put(2, new StHeartbeatConfig(i8, i8));
            int i9 = f17239a;
            hashMap.put(3, new StHeartbeatConfig(i9, i9));
        } catch (Throwable th) {
            int i10 = f17239a;
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, 1, new StHeartbeatConfig(i10, i10));
            int i11 = f17239a;
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, 2, new StHeartbeatConfig(i11, i11));
            int i12 = f17239a;
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, 3, new StHeartbeatConfig(i12, i12));
            PLog.logE("TitanConfigProvider", com.xunmeng.pinduoduo.aop_defensor.l.r(th), "0");
        }
    }

    private static List<HeartBeatConfigModel> h(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < length; i++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    if (optJSONObject != null) {
                        HeartBeatConfigModel heartBeatConfigModel = new HeartBeatConfigModel();
                        heartBeatConfigModel.enableUseConfigAbKey = optJSONObject.optString("enableUseConfigAbKey");
                        heartBeatConfigModel.mainInterval = optJSONObject.optInt("mainInterval", 240000);
                        heartBeatConfigModel.multicastInterval = optJSONObject.optInt("multicastInterval", 240000);
                        heartBeatConfigModel.idcInterval = optJSONObject.optInt("idcInterval", 240000);
                        heartBeatConfigModel.bg_mainHeartbeatInterval = optJSONObject.optInt("bg_mainHeartbeatInterval", 240000);
                        heartBeatConfigModel.bg_multicastInterval = optJSONObject.optInt("bg_idcInterval", 240000);
                        heartBeatConfigModel.bg_idcInterval = optJSONObject.optInt("bg_idcInterval", 240000);
                        arrayList.add(heartBeatConfigModel);
                    }
                }
                return arrayList;
            }
            return null;
        } catch (Throwable th) {
            Logger.logI("TitanConfigProvider", "parseHeartBeatConfigModelArray:" + com.xunmeng.pinduoduo.aop_defensor.l.r(th), "0");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static TitanNetworkConfig b() {
        boolean z;
        String[] strArr;
        String[] strArr2;
        String[] strArr3;
        String[] strArr4;
        boolean z2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        c();
        HashMap hashMap = new HashMap();
        int[] iArr = {80, 443};
        String[] strArr5 = {"49.234.252.114"};
        int[] iArr2 = {80, 443};
        if (com.aimi.android.common.build.c.a() != ServerEnv.TEST && !NewAppConfig.c()) {
            z = false;
        } else {
            z = true;
        }
        String str6 = "https://api.pinduoduo.com/api/titan-multicast/sync";
        String str7 = "titan-mt.pinduoduo.com";
        String str8 = "titan.pinduoduo.com";
        if (z) {
            str6 = "http://apiv2.hutaojie.com/api/titan-multicast/sync";
            str7 = "titan-mt.hutaojie.com";
            str8 = "titan.hutaojie.com";
            strArr3 = new String[]{"212.129.229.202"};
            strArr2 = new String[]{"172.22.47.62"};
        } else {
            if (NewAppConfig.d()) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "X-Canary-Staging", "staging");
                strArr = new String[]{"111.231.130.223", "212.129.232.162"};
                str8 = "titan-staging.pinduoduo.com";
            } else {
                String configuration = Configuration.getInstance().getConfiguration("titan.config_key_for_default_Ips", com.pushsdk.a.d);
                if (!TextUtils.isEmpty(configuration)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073S3\u0005\u0007%s", "0", configuration);
                    List fromJson2List = JSONFormatUtils.fromJson2List(configuration, String.class);
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List) > 0) {
                        strArr = (String[]) fromJson2List.toArray(new String[0]);
                        if (strArr != null || strArr.length <= 0) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Sc", "0");
                            strArr = new String[]{"81.69.104.17", "81.69.104.33", "81.69.116.17", "81.69.116.33", "81.69.204.21", "81.69.208.12", "81.69.105.47", "81.69.105.56", "81.69.208.23", "81.69.212.29"};
                        }
                    }
                }
                strArr = null;
                if (strArr != null) {
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Sc", "0");
                strArr = new String[]{"81.69.104.17", "81.69.104.33", "81.69.116.17", "81.69.116.33", "81.69.204.21", "81.69.208.12", "81.69.105.47", "81.69.105.56", "81.69.208.23", "81.69.212.29"};
            }
            strArr2 = strArr;
            strArr3 = strArr5;
        }
        String str9 = str6;
        String configuration2 = Configuration.getInstance().getConfiguration("titan.ml_heartbeat_interval_config_56100", com.pushsdk.a.d);
        HashMap hashMap2 = new HashMap();
        int i = f17239a;
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, 1, new StHeartbeatConfig(i, i));
        int i2 = f17239a;
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, 2, new StHeartbeatConfig(i2, i2));
        int i3 = f17239a;
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, 3, new StHeartbeatConfig(i3, i3));
        if (com.xunmeng.pinduoduo.bridge.a.e() && p.g(com.xunmeng.pinduoduo.bridge.a.y("LongLinkHeartBeat.heartbeatSwitch", false))) {
            z2 = z;
            long B = com.xunmeng.pinduoduo.bridge.a.B("LongLinkHeartBeat.mainInterVal", f17239a);
            long B2 = com.xunmeng.pinduoduo.bridge.a.B("LongLinkHeartBeat.multicastInterVal", f17239a);
            strArr4 = strArr3;
            long B3 = com.xunmeng.pinduoduo.bridge.a.B("LongLinkHeartBeat.idcInterVal", f17239a);
            str2 = str7;
            int i4 = (int) B;
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, 1, new StHeartbeatConfig(i4, i4));
            int i5 = (int) B2;
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, 2, new StHeartbeatConfig(i5, i5));
            int i6 = (int) B3;
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, 3, new StHeartbeatConfig(i6, i6));
            Object[] objArr = {Long.valueOf(B), Long.valueOf(B2), Long.valueOf(B3)};
            str = com.pushsdk.a.d;
            PLog.logI(str, "\u0005\u00073Su\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", objArr);
        } else {
            strArr4 = strArr3;
            z2 = z;
            str = com.pushsdk.a.d;
            str2 = str7;
            e(hashMap2, configuration2, true);
        }
        if (!NewAppConfig.d() && !z2) {
            try {
                String configuration3 = Configuration.getInstance().getConfiguration("titan.titan_switch_longlink_host_from_config", str);
                if (!TextUtils.isEmpty(configuration3)) {
                    JSONObject jSONObject = new JSONObject(configuration3);
                    str5 = jSONObject.optString("multicastHost");
                    try {
                        str8 = jSONObject.optString("longlinkHost");
                        PLog.logI("TitanConfigProvider", "configHosts:multicastHost:" + str5 + " ,longlinHost:" + str8, "0");
                    } catch (Throwable th) {
                        th = th;
                        PLog.logE("TitanConfigProvider", com.xunmeng.pinduoduo.aop_defensor.l.r(th), "0");
                        str4 = str5;
                        str3 = str8;
                        String h = HostRouteManager.e().h(str3, false);
                        String h2 = HostRouteManager.e().h(str4, false);
                        TitanNetworkConfig titanNetworkConfig = new TitanNetworkConfig(new HostNetConfig[]{new HostNetConfig(1, h, str3, strArr2, iArr2, new String[0], iArr2, true, false, com.xunmeng.basiccomponent.titan.i.L().k().c()), new HostNetConfig(2, h2, str4, strArr4, iArr, new String[0], iArr, false, false, false)}, com.aimi.android.common.http.nova.a.a(), null, true, f, str9, 1, com.xunmeng.pinduoduo.basekit.http.dns.c.b.b().c(), hashMap2);
                        PLog.logI("TitanConfigProvider", "getNetworkConfig :" + titanNetworkConfig.toString(), "0");
                        return titanNetworkConfig;
                    }
                } else {
                    str5 = str2;
                }
            } catch (Throwable th2) {
                th = th2;
                str5 = str2;
            }
            str4 = str5;
            str3 = str8;
        } else {
            str3 = str8;
            str4 = str2;
        }
        String h3 = HostRouteManager.e().h(str3, false);
        String h22 = HostRouteManager.e().h(str4, false);
        TitanNetworkConfig titanNetworkConfig2 = new TitanNetworkConfig(new HostNetConfig[]{new HostNetConfig(1, h3, str3, strArr2, iArr2, new String[0], iArr2, true, false, com.xunmeng.basiccomponent.titan.i.L().k().c()), new HostNetConfig(2, h22, str4, strArr4, iArr, new String[0], iArr, false, false, false)}, com.aimi.android.common.http.nova.a.a(), null, true, f, str9, 1, com.xunmeng.pinduoduo.basekit.http.dns.c.b.b().c(), hashMap2);
        PLog.logI("TitanConfigProvider", "getNetworkConfig :" + titanNetworkConfig2.toString(), "0");
        return titanNetworkConfig2;
    }

    public static void c() {
        if (AbTest.instance().isFlowControl("ab_enable_change_vivo_defaultInternal_5501", true) && Build.VERSION.SDK_INT >= 30 && RomOsUtil.c()) {
            f17239a = 600000;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073SH", "0");
        }
    }
}
