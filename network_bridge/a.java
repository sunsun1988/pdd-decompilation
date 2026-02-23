package com.xunmeng.pinduoduo.network_bridge;

import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.api.TitanApiErrorCode;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.net_base.hera.exception.LongLinkException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static int b(Throwable th) {
        if (th instanceof TimeoutException) {
            return c(th, -40055);
        }
        if (th instanceof LongLinkException) {
            return c(th, 1);
        }
        if (th instanceof ProtocolException) {
            return c(th, -40051);
        }
        if (th instanceof UnknownHostException) {
            return c(th, -40053);
        }
        if (!(th instanceof SocketTimeoutException) && !(th instanceof SocketException)) {
            if (!(th instanceof SSLHandshakeException) && !(th instanceof SSLPeerUnverifiedException)) {
                if (th instanceof IOException) {
                    return c(th, -40057);
                }
                return 60000;
            }
            return c(th, -40056);
        }
        return c(th, -40054);
    }

    public static int a(Throwable th) {
        if (AbTest.instance().isFlowControl("ab_js_network_new_error_code_5240", true)) {
            int b = b(th);
            if (b == 1) {
                try {
                    int errorCode = ((LongLinkException) th).getErrorCode();
                    if (errorCode >= 50000) {
                        return -errorCode;
                    }
                    if (TitanApiErrorCode.TITAN_NOT_FOUND_API.getValue() == errorCode) {
                        return -40201;
                    }
                    if (TitanApiErrorCode.TITAN_SERVICE_NOT_READY.getValue() == errorCode) {
                        return -40204;
                    }
                    if (TitanApiErrorCode.TITAN_UNSUPPORT_HOST.getValue() == errorCode) {
                        return -40205;
                    }
                    if (TitanApiErrorCode.TITAN_API_HIT_BLACKLIST.getValue() == errorCode) {
                        return -40206;
                    }
                    if (TitanApiErrorCode.TITAN_API_HIT_FAST_REJECT.getValue() == errorCode) {
                        return -40207;
                    }
                    return -40202;
                } catch (Exception e) {
                    PLog.logI("AMNetErrorCode", "try to get error coed from titan error. e:" + Log.getStackTraceString(e), "0");
                    return -40059;
                }
            }
            return b;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074c7", "0");
        return 60000;
    }

    private static int c(Throwable th, int i) {
        int i2;
        if (th.getCause() != null) {
            i2 = b(th.getCause());
        } else {
            i2 = i;
        }
        if (i2 == 60000) {
            return i;
        }
        return i2;
    }
}
