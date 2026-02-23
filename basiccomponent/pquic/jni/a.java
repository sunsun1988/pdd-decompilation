package com.xunmeng.pinduoduo.basiccomponent.pquic.jni;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basiccomponent.pquic.base.ConfigStruct;
import com.xunmeng.pinduoduo.basiccomponent.pquic.base.PquicSoManager;
import com.xunmeng.pinduoduo.basiccomponent.pquic.event.NetworkEvent;
import com.xunmeng.pinduoduo.basiccomponent.pquic.jni.structure.SessionInfo;
import com.xunmeng.pinduoduo.basiccomponent.pquic.task.HttpRequest;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static void a() {
        try {
            if (!PquicSoManager.b()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072MM", "0");
            } else {
                Java2C.RegisterNativeXlog();
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072N8\u0005\u0007%s", "0", th.toString());
        }
    }

    public static int b(boolean z) {
        try {
            if (!PquicSoManager.b()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072N9", "0");
                return -1;
            }
            NetworkEvent.NetStatus GetNetStatus = NetworkEvent.GetNetStatus();
            return Java2C.PquicModuleInit(z, GetNetStatus.netEnv, GetNetStatus.netType);
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Nn\u0005\u0007%s", "0", th.toString());
            return -1;
        }
    }

    public static long c(HttpRequest httpRequest, boolean z) {
        try {
            if (!PquicSoManager.b()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072NH", "0");
                return -1L;
            }
            return Java2C.CreateTask(httpRequest, z);
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072NS\u0005\u0007%s", "0", th.toString());
            return -1L;
        }
    }

    public static void d(long j) {
        try {
            if (!PquicSoManager.b()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072NT", "0");
            } else {
                Java2C.StartTask(j, System.currentTimeMillis());
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Oh\u0005\u0007%s", "0", th.toString());
        }
    }

    public static void e(int i, int i2) {
        try {
            if (!PquicSoManager.b()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072Oi", "0");
            } else {
                Java2C.OnNetWorkChanged(i, i2);
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Op\u0005\u0007%s", "0", th.toString());
        }
    }

    public static void f(boolean z) {
        try {
            if (!PquicSoManager.b()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072Oq", "0");
            } else {
                Java2C.OnForeground(z);
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Or\u0005\u0007%s", "0", th.toString());
        }
    }

    public static int g(ConfigStruct.NetworkConfig networkConfig, boolean z) {
        try {
            if (!PquicSoManager.b()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072OT", "0");
                return -1;
            }
            return Java2C.UpdateNetworkConfig(networkConfig, z);
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072OU\u0005\u0007%s", "0", th.toString());
            return -1;
        }
    }

    public static int h(ConfigStruct.TransportConfig transportConfig, boolean z) {
        try {
            if (!PquicSoManager.b()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072OV", "0");
                return -1;
            }
            return Java2C.UpdateTransportConfig(transportConfig, z);
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072OW\u0005\u0007%s", "0", th.toString());
            return -1;
        }
    }

    public static int i(ConfigStruct.ConnectionConfig connectionConfig, boolean z) {
        try {
            if (!PquicSoManager.b()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072OX", "0");
                return -1;
            }
            return Java2C.UpdateConnectionConfig(connectionConfig, z);
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072P5\u0005\u0007%s", "0", th.toString());
            return -1;
        }
    }

    public static int j(ConfigStruct.Http3Config http3Config, boolean z) {
        try {
            if (!PquicSoManager.b()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072P6", "0");
                return -1;
            }
            return Java2C.UpdateHttp3Config(http3Config, z);
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072P7\u0005\u0007%s", "0", th.toString());
            return -1;
        }
    }

    public static int k(ConfigStruct.NovaConfig novaConfig, boolean z) {
        try {
            if (!PquicSoManager.b()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072Py", "0");
                return -1;
            }
            return Java2C.UpdateNovaConfig(novaConfig, z);
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Pz\u0005\u0007%s", "0", th.toString());
            return -1;
        }
    }

    public static int l(String str, boolean z, boolean z2) {
        try {
            if (!PquicSoManager.b()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072PA", "0");
            }
            return Java2C.UpdateABKey(str, z, z2);
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072PB\u0005\u0007%s", "0", th.toString());
            return -1;
        }
    }

    public static void m(String str) {
        try {
            if (!PquicSoManager.b()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072PH", "0");
                return;
            }
            if (str != null && !str.isEmpty()) {
                Java2C.SetTitanSoPath(str);
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072PI\u0005\u0007%s", "0", str);
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Q9\u0005\u0007%s", "0", th.toString());
        }
    }

    public static void n(String str, SessionInfo sessionInfo) {
        try {
            if (!PquicSoManager.b()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072Qa", "0");
                return;
            }
            if (!TextUtils.isEmpty(str) && sessionInfo != null) {
                Java2C.SetSessionInfo(str, sessionInfo);
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Qb", "0");
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Qj\u0005\u0007%s", "0", th.toString());
        }
    }

    public static void o(int i) {
        try {
            if (!PquicSoManager.b()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072Qk", "0");
            } else {
                Java2C.UpdateLogLevel(i);
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Ql\u0005\u0007%s", "0", th.toString());
        }
    }
}
