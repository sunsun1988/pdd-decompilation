package com.xunmeng.pinduoduo.bd;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.d;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.bd.a.a;
import com.xunmeng.pinduoduo.sa.e.c;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private Context f;
    private String g;
    private boolean h;
    private boolean i = false;

    private static boolean m(Signature[] signatureArr, boolean z) {
        if (!z) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00076f6", "0");
            return true;
        } else if (signatureArr == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00076fe", "0");
            return false;
        } else {
            for (Signature signature : signatureArr) {
                if (signature != null) {
                    String lowerCase = signature.toCharsString().toLowerCase();
                    Logger.logD("WXApiExt", "[validateWXSignature] check signature:" + lowerCase, "0");
                    if (l.R("308202eb30820254a00302010202044d36f7a4300d06092a864886f70d01010505003081b9310b300906035504061302383631123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e31353033060355040a132c54656e63656e7420546563686e6f6c6f6779285368656e7a68656e2920436f6d70616e79204c696d69746564313a3038060355040b133154656e63656e74204775616e677a686f7520526573656172636820616e6420446576656c6f706d656e742043656e7465723110300e0603550403130754656e63656e74301e170d3131303131393134333933325a170d3431303131313134333933325a3081b9310b300906035504061302383631123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e31353033060355040a132c54656e63656e7420546563686e6f6c6f6779285368656e7a68656e2920436f6d70616e79204c696d69746564313a3038060355040b133154656e63656e74204775616e677a686f7520526573656172636820616e6420446576656c6f706d656e742043656e7465723110300e0603550403130754656e63656e7430819f300d06092a864886f70d010101050003818d0030818902818100c05f34b231b083fb1323670bfbe7bdab40c0c0a6efc87ef2072a1ff0d60cc67c8edb0d0847f210bea6cbfaa241be70c86daf56be08b723c859e52428a064555d80db448cdcacc1aea2501eba06f8bad12a4fa49d85cacd7abeb68945a5cb5e061629b52e3254c373550ee4e40cb7c8ae6f7a8151ccd8df582d446f39ae0c5e930203010001300d06092a864886f70d0101050500038181009c8d9d7f2f908c42081b4c764c377109a8b2c70582422125ce545842d5f520aea69550b6bd8bfd94e987b75a3077eb04ad341f481aac266e89d3864456e69fba13df018acdc168b9a19dfd7ad9d9cc6f6ace57c746515f71234df3a053e33ba93ece5cd0fc15f3e389a3f365588a9fcb439e069d3629cd7732a13fff7b891499", lowerCase)) {
                        Logger.logD(com.pushsdk.a.d, "\u0005\u00076ff", "0");
                        return true;
                    }
                }
            }
            return false;
        }
    }

    private boolean l(Context context, String str, boolean z) {
        if (!z) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00076eD", "0");
            return true;
        }
        try {
            return m(d.a(context.getPackageManager(), str, 64).signatures, z);
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        } catch (Exception e) {
            Logger.e("WXApiExt", e);
            return false;
        }
    }

    public boolean b(BaseReq baseReq) {
        if (baseReq == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076d4", "0");
            return false;
        } else if (!a(baseReq)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00076dd", "0");
            return false;
        } else if (!this.i && this.f != null) {
            if (!d()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00076df", "0");
                return false;
            } else if (!baseReq.checkArgs()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00076dg", "0");
                return false;
            } else if (baseReq.getType() != 26 || !(baseReq instanceof a.C0504a)) {
                return false;
            } else {
                return j(this.f, (a.C0504a) baseReq);
            }
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00076de", "0");
            return false;
        }
    }

    public void c() {
        if (Build.VERSION.SDK_INT >= 28) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076dL", "0");
            k();
        }
    }

    public boolean d() {
        Context context;
        if (!this.i && (context = this.f) != null) {
            return l(context, "com.tencent.mm", this.h);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076ev", "0");
        return false;
    }

    public final void e() {
        Logger.logD(com.pushsdk.a.d, "\u0005\u00076fg", "0");
        this.i = true;
        this.f = null;
    }

    public b(Context context, String str, boolean z) {
        this.h = false;
        this.f = context;
        this.g = str;
        this.h = z;
    }

    public static boolean a(BaseReq baseReq) {
        if (26 == baseReq.getType()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076cD", "0");
            return true;
        }
        return false;
    }

    private boolean j(Context context, a.C0504a c0504a) {
        c();
        try {
            Cursor a2 = com.xunmeng.pinduoduo.sensitive_api_impl.a.a(c.a(context, "com.xunmeng.pinduoduo.wxextend.c_0"), Uri.parse("content://com.tencent.mm.sdk.comm.provider/openBusinessView"), null, null, new String[]{this.g, c0504a.f8852a, c0504a.b, c0504a.c, c0504a.transaction}, null, "com.xunmeng.pinduoduo.wxextend.c_0");
            if (a2 != null) {
                a2.close();
            }
            return true;
        } catch (Exception e) {
            Logger.logE("WXApiExt", "[sendOpenBusinessView] error: " + l.s(e), "0");
            return false;
        }
    }

    private boolean k() {
        Context context;
        if (!d()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00076dT", "0");
            return false;
        } else if (!this.i && (context = this.f) != null) {
            try {
                com.xunmeng.pinduoduo.sa.aop.b.a(context, com.xunmeng.pinduoduo.sensitive_api.d.d(context.getPackageManager(), "com.tencent.mm", "com.xunmeng.pinduoduo.wxextend.c_0"), "com.xunmeng.pinduoduo.wxextend.c_0#d");
                return true;
            } catch (Exception e) {
                Logger.logE("WXApiExt", "[openWXApp] startActivity fail, exception = " + l.s(e), "0");
                return false;
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076dU", "0");
            return false;
        }
    }
}
