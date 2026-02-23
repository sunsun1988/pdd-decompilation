package com.xunmeng.pinduoduo.web.meepo.extension;

import android.net.http.SslError;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.meepo.core.event.OnReceivedSslErrorEvent;
import com.xunmeng.pinduoduo.web.SslErrorConfig;
import java.util.List;
import mecox.webkit.SslErrorHandler;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ShowSslErrorSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnReceivedSslErrorEvent {
    public static com.android.efix.a efixTag;

    private boolean isNeedToShowSslError(SslError sslError) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{sslError}, this, efixTag, false, 18675);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_web_show_ssl_error_5240", true) && !com.xunmeng.pinduoduo.web_util.q.v(this.page);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnReceivedSslErrorEvent
    public boolean onReceivedSslError(SslErrorHandler sslErrorHandler, SslError sslError, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{sslErrorHandler, sslError, str}, this, efixTag, false, 18674);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (isNeedToShowSslError(sslError)) {
            String y = com.xunmeng.pinduoduo.apollo.a.l().y("web.ssl_error_config", com.pushsdk.a.d);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Vy\u0005\u0007%s", "0", y);
            try {
                SslErrorConfig sslErrorConfig = (SslErrorConfig) JSONFormatUtils.fromJson(new JSONObject(y), SslErrorConfig.class);
                if (sslErrorConfig == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Vz", "0");
                    return false;
                }
                List<Integer> sslErrorCodeList = sslErrorConfig.getSslErrorCodeList();
                if (sslErrorCodeList != null && !sslErrorCodeList.isEmpty()) {
                    if (Math.abs(TimeStamp.getRealLocalTimeV2() - System.currentTimeMillis()) >= sslErrorConfig.getTimeDiff() && sslErrorCodeList.contains(Integer.valueOf(sslError.getPrimaryError()))) {
                        this.page.u().v();
                        return true;
                    }
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075VA", "0");
                return false;
            } catch (Throwable th) {
                Logger.e("Web.ShowSslErrorSubscriber", "onReceivedSslError exception", th);
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }
}
