package com.xunmeng.pinduoduo.c_pnet;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.pnet.jni.struct.StConnectProfile;
import com.xunmeng.basiccomponent.pnet.jni.struct.TDnsType;
import com.xunmeng.basiccomponent.pnet.jni.struct.TProxyType;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.basekit.http.dns.IpControlLogic;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.dynamic_so.aa;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l implements com.xunmeng.basiccomponent.pnet.g {
    public static com.android.efix.a f;
    private static volatile l h;

    public static l g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f, true, 4827);
        if (c.f1422a) {
            return (l) c.b;
        }
        if (h == null) {
            synchronized (l.class) {
                if (h == null) {
                    h = new l();
                }
            }
        }
        return h;
    }

    @Override // com.xunmeng.basiccomponent.pnet.g
    public boolean a(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f, false, 4829);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        try {
            aa.a(str);
            return true;
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Pq\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.r(th));
            return false;
        }
    }

    @Override // com.xunmeng.basiccomponent.pnet.g
    public void b(int i, int i2, String str, HashMap<String, String> hashMap) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), str, hashMap}, this, f, false, 4831).f1422a) {
            return;
        }
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(100048).j(ErrorReportParams.ErrorType.CUSTOM_ERROR).o(i2).p(str).B(hashMap).F());
        Logger.logV(com.pushsdk.a.d, "\u0005\u00072PT\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i2), str);
    }

    @Override // com.xunmeng.basiccomponent.pnet.g
    public void c(StConnectProfile stConnectProfile) {
        if (!com.android.efix.d.c(new Object[]{stConnectProfile}, this, f, false, 4832).f1422a && stConnectProfile != null) {
            com.xunmeng.pinduoduo.net_base.hera.model.a aVar = new com.xunmeng.pinduoduo.net_base.hera.model.a();
            aVar.b = stConnectProfile.vip;
            aVar.f18286a = stConnectProfile.responseCip;
            aVar.f = stConnectProfile.foreground;
            aVar.g = String.valueOf(stConnectProfile.errcode);
            aVar.h = stConnectProfile.novaExtraData;
            aVar.d = stConnectProfile.host;
            if (stConnectProfile.proxyType == TProxyType.kProxyDirect.getValue()) {
                aVar.e = "0";
            } else if (stConnectProfile.proxyType == TProxyType.kProxyHttp.getValue()) {
                aVar.e = "1";
            } else if (stConnectProfile.proxyType == TProxyType.kProxySocks.getValue()) {
                aVar.e = "2";
            } else {
                aVar.e = GalerieService.APPID_C;
            }
            if (stConnectProfile.ipType == TDnsType.kDnsType_gslb.getValue()) {
                aVar.c = "1";
            } else if (stConnectProfile.ipType == TDnsType.kDnsType_httpdns.getValue()) {
                aVar.c = "2";
            } else if (stConnectProfile.ipType == TDnsType.kDnsType_localdns.getValue()) {
                aVar.c = GalerieService.APPID_C;
            } else {
                aVar.c = "4";
            }
            if (!TextUtils.isEmpty(stConnectProfile.host) && com.xunmeng.pinduoduo.net_base.hera.a.d.d(stConnectProfile.vip) && com.aimi.android.common.util.j.l(NewBaseApplication.getContext())) {
                if (stConnectProfile.errcode == 0) {
                    IpControlLogic.j().p(stConnectProfile.host, stConnectProfile.vip);
                } else {
                    IpControlLogic.j().o(stConnectProfile.host, stConnectProfile.vip);
                }
            }
            com.xunmeng.pinduoduo.net_interface.hera.a.a.e(aVar, com.xunmeng.pinduoduo.net_interface.hera.a.a.c);
        }
    }

    @Override // com.xunmeng.basiccomponent.pnet.g
    public void d(String str, String str2, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, str2, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 4834).f1422a) {
            return;
        }
        PnetProtocolManager.e().f(str, str2, z);
    }

    @Override // com.xunmeng.basiccomponent.pnet.g
    public void e(int i, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, HashMap<String, Long> hashMap3) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), hashMap, hashMap2, hashMap3}, this, f, false, 4835).f1422a) {
            return;
        }
        int i2 = -1;
        if (i == 1) {
            i2 = 91015;
        } else if (i == 2) {
            i2 = 91324;
        } else if (i == 3) {
            i2 = 91358;
        } else if (i == 4) {
            i2 = 91524;
        }
        if (i2 > 0) {
            ITracker.PMMReport().customReport(new c.a().q(i2).l(hashMap).o(hashMap3).n(hashMap2).v());
        }
        if (hashMap2 != null) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00072Q1\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), hashMap2.toString());
        }
        if (hashMap3 != null) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00072Qt\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), hashMap3.toString());
        }
    }

    private l() {
    }
}
