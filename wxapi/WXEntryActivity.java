package com.xunmeng.pinduoduo.wxapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.auth.b;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelbiz.SubscribeMessage;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.ShowMessageFromWX;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.base.activity.b;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.interfaces.o;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.share.aj;
import com.xunmeng.pinduoduo.share.utils.ae;
import com.xunmeng.pinduoduo.share.utils.d;
import com.xunmeng.pinduoduo.wxapi.a;
import com.xunmeng.router.Router;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WXEntryActivity extends Activity implements IWXAPIEventHandler, o {
    private String c;
    private String d;
    private volatile String b = "lastauthcode";
    private boolean e = AbTest.isTrue("ab_app_activity_xw_6710", true);

    private void j() {
        k(1);
    }

    private String f() {
        try {
            Field declaredField = Class.forName("android.app.Activity").getDeclaredField("mReferrer");
            declaredField.setAccessible(true);
            return (String) declaredField.get(this);
        } catch (Throwable th) {
            Logger.logE("reflectGetReferrer", l.r(th), "0");
            return null;
        }
    }

    private void g(Intent intent) {
        int b = j.b(intent, "_wxapi_command_type", 0);
        if (b != 19) {
            if (b != 26) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076cY", "0");
                return;
            } else {
                h(intent);
                return;
            }
        }
        onResp(new a.C0950a(j.n(intent)));
    }

    private void h(Intent intent) {
        Bundle n;
        if (intent != null && (n = j.n(intent)) != null && l.R("wxpayScoreEnable", n.getString("_openbusinessview_business_type"))) {
            k(3);
            finish();
        }
    }

    private void i(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076dC\u0005\u0007%s", "0", str);
        if (TextUtils.equals("from=weixin_papay", str)) {
            j();
            return;
        }
        try {
            int indexOf = str.indexOf("forward_url");
            if (indexOf > 0) {
                String c = r.c(str.substring(indexOf + 12));
                if (!c.startsWith("pinduoduo://com.xunmeng.pinduoduo/")) {
                    c = "pinduoduo://com.xunmeng.pinduoduo/" + c;
                }
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(c));
                intent.setPackage(getPackageName());
                if (AbTest.instance().isFlowControl("ab_app_activity_6340", false) && c.contains("needs_login") && !b.K()) {
                    com.xunmeng.pinduoduo.api_login.b.a.a().b().h(this, intent);
                } else {
                    com.xunmeng.pinduoduo.sa.aop.b.a(this, intent, "com.xunmeng.pinduoduo.wxapi.WXEntryActivity#a");
                }
                b.a.d(true);
            }
        } catch (Exception e) {
            Logger.logE("Pdd.WXEntryActivity", Log.getStackTraceString(e), "0");
        }
    }

    private void k(int i) {
        Bundle n;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076e2", "0");
        q(i);
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_sign_finish", true);
        Intent intent = getIntent();
        if (3 == i && intent != null && (n = j.n(intent)) != null) {
            bundle.putInt("err_code", n.getInt("_wxapi_baseresp_errcode", 0));
            bundle.putString("err_msg", n.getString("_wxapi_baseresp_errstr"));
        }
        Router.build("SignActivity").with(bundle).addFlags(872415232).go(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void l(com.xunmeng.pinduoduo.wxapi.a.C0950a r6) {
        /*
            r5 = this;
            java.lang.String r0 = "Pdd.WXEntryActivity"
            r1 = 1
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = r6.f26243a
            r3 = 0
            r1[r3] = r2
            java.lang.String r2 = ""
            java.lang.String r3 = "\u0005\u00076fo\u0005\u0007%s"
            java.lang.String r4 = "0"
            com.xunmeng.core.log.Logger.logI(r2, r3, r4, r1)
            r1 = 0
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2f
            java.lang.String r6 = r6.f26243a     // Catch: java.lang.Throwable -> L2f
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L2f
            com.xunmeng.pinduoduo.basekit.message.Message0 r6 = new com.xunmeng.pinduoduo.basekit.message.Message0     // Catch: java.lang.Throwable -> L2c
            java.lang.String r1 = "onMessageFrom3rdApp"
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L2c
            r6.payload = r2     // Catch: java.lang.Throwable -> L2c
            com.xunmeng.pinduoduo.basekit.message.MessageCenter r1 = com.xunmeng.pinduoduo.basekit.message.MessageCenter.getInstance()     // Catch: java.lang.Throwable -> L2c
            r1.send(r6)     // Catch: java.lang.Throwable -> L2c
            goto L36
        L2c:
            r6 = move-exception
            r1 = r2
            goto L30
        L2f:
            r6 = move-exception
        L30:
            java.lang.String r2 = "WXLaunchMiniProgram.Resp exception: %s"
            com.xunmeng.core.log.Logger.i(r0, r2, r6)
            r2 = r1
        L36:
            java.lang.String r6 = "launchApp exception"
            if (r2 == 0) goto La3
            java.lang.String r1 = "target_url"
            boolean r3 = r2.isNull(r1)
            if (r3 != 0) goto La3
            java.lang.String r1 = r2.optString(r1)
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 != 0) goto La3
            java.lang.String r3 = "target_query_str"
            java.lang.String r2 = r2.optString(r3)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L6d
            m(r5)     // Catch: java.lang.Throwable -> L68
            com.xunmeng.pinduoduo.ut.a r1 = com.xunmeng.pinduoduo.ut.a.b()     // Catch: java.lang.Throwable -> L68
            com.xunmeng.pinduoduo.wxapi.WXEntryActivity$1 r3 = new com.xunmeng.pinduoduo.wxapi.WXEntryActivity$1     // Catch: java.lang.Throwable -> L68
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L68
            r1.d(r3)     // Catch: java.lang.Throwable -> L68
            goto L6c
        L68:
            r1 = move-exception
            com.xunmeng.core.log.Logger.e(r0, r6, r1)
        L6c:
            return
        L6d:
            android.content.Intent r6 = new android.content.Intent
            java.lang.String r2 = "android.intent.action.VIEW"
            r6.<init>(r2)
            java.lang.String r2 = r5.getPackageName()
            r6.setPackage(r2)
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            r6.setFlags(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "pinduoduo://com.xunmeng.pinduoduo/"
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            android.net.Uri r1 = com.xunmeng.pinduoduo.aop_defensor.r.a(r1)
            r6.setData(r1)
            java.lang.String r1 = "com.xunmeng.pinduoduo.wxapi.WXEntryActivity#a"
            com.xunmeng.pinduoduo.sa.aop.b.a(r5, r6, r1)     // Catch: java.lang.Exception -> L9e
            goto Lab
        L9e:
            r6 = move-exception
            com.xunmeng.core.log.Logger.e(r0, r6)
            goto Lab
        La3:
            m(r5)     // Catch: java.lang.Throwable -> La7
            goto Lab
        La7:
            r1 = move-exception
            com.xunmeng.core.log.Logger.e(r0, r6, r1)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.wxapi.WXEntryActivity.l(com.xunmeng.pinduoduo.wxapi.a$a):void");
    }

    private void n(LoginInfo loginInfo, String str) {
        Message0 message0 = new Message0(str);
        message0.put("extra", loginInfo);
        MessageCenter.getInstance().send(message0);
    }

    private void o(LoginInfo loginInfo, String str) {
        Message0 message0 = new Message0(str);
        message0.put("extra", loginInfo);
        MessageCenter.getInstance().sendInverse(message0);
    }

    private void p() {
        MessageCenter.getInstance().send(new Message0("auth_not_succeed"));
    }

    private void q(int i) {
        Bundle n;
        Message0 message0 = new Message0("sign_message");
        message0.put("success", true);
        message0.put("sign_type", Integer.valueOf(i));
        Intent intent = getIntent();
        if (3 == i && intent != null && (n = j.n(intent)) != null) {
            message0.put("err_code", Integer.valueOf(n.getInt("_wxapi_baseresp_errcode", 0)));
            message0.put("err_msg", n.getString("_wxapi_baseresp_errstr"));
        }
        MessageCenter.getInstance().send(message0);
    }

    public void a(BaseResp baseResp) {
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076fx", "0");
            if (baseResp instanceof SendAuth.Resp) {
                LoginInfo loginInfo = new LoginInfo();
                loginInfo.loginType = LoginInfo.LoginType.WX;
                Logger.logI("Pdd.WXEntryActivity", "wx login result: " + baseResp.errCode, "0");
                if (baseResp.errCode == 0) {
                    loginInfo.result = 1;
                    this.c = ((SendAuth.Resp) baseResp).code;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("auth_code", this.c);
                    jSONObject.put("referrer", this.d);
                    loginInfo.authInfo = jSONObject;
                } else if (baseResp.errCode == -2) {
                    loginInfo.result = 3;
                } else if (baseResp.errCode == -4) {
                    loginInfo.result = 4;
                } else {
                    Logger.logI("Pdd.WXEntryActivity", "wx login failed: " + baseResp.toString(), "0");
                    loginInfo.result = 2;
                }
                if (loginInfo.authInfo == null) {
                    loginInfo.authInfo = new JSONObject();
                }
                loginInfo.authInfo.put(Consts.ERRPR_CODE, baseResp.errCode);
                loginInfo.authInfo.put("error_str", baseResp.errStr);
                String str = ((SendAuth.Resp) baseResp).state;
                if (!TextUtils.isEmpty(str) && str.equals("auth_message")) {
                    n(loginInfo, "auth_message");
                } else if (TextUtils.equals(this.b, this.c)) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("login_auth_code", this.c);
                    ITracker.error().e(30019).d(49100).c(NewBaseApplication.getContext()).g(hashMap).f("weixin auth code not changed").l();
                } else {
                    this.b = this.c;
                    o(loginInfo, "login_message");
                }
                if (loginInfo.result != 1) {
                    p();
                }
            }
        } catch (Exception e) {
            Logger.e("Pdd.WXEntryActivity", "wx login failed with exception.", e);
            if (baseResp instanceof SendAuth.Resp) {
                LoginInfo loginInfo2 = new LoginInfo();
                loginInfo2.loginType = LoginInfo.LoginType.WX;
                loginInfo2.result = 2;
                String str2 = ((SendAuth.Resp) baseResp).state;
                if (!TextUtils.isEmpty(str2) && l.R(str2, "auth_message")) {
                    n(loginInfo2, "auth_message");
                } else {
                    o(loginInfo2, "login_message");
                }
                p();
            }
        }
        finish();
    }

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public void onReq(BaseReq baseReq) {
        Logger.logI("Pdd.WXEntryActivity", "onReq", "0");
        if (baseReq instanceof ShowMessageFromWX.Req) {
            WXMediaMessage.IMediaObject iMediaObject = ((ShowMessageFromWX.Req) baseReq).message.mediaObject;
            if (iMediaObject instanceof WXAppExtendObject) {
                String str = ((WXAppExtendObject) iMediaObject).extInfo;
                Logger.logI("Pdd.WXEntryActivity", "extInfo " + str, "0");
                i(str);
                finish();
            }
        }
    }

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public void onResp(BaseResp baseResp) {
        if (baseResp instanceof SendMessageToWX.Resp) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076e3", "0");
            aj ajVar = new aj();
            if (baseResp.errCode == 0) {
                Logger.logI("Pdd.WXEntryActivity", "ok", "0");
                ajVar.b = 1;
            } else if (baseResp.errCode == -2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076ee", "0");
                ajVar.b = 3;
            } else if (baseResp.errCode == -4) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076ef", "0");
                ajVar.b = 4;
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00076eM\u0005\u0007%d", "0", Integer.valueOf(baseResp.errCode));
                ajVar.b = 2;
                ajVar.c = baseResp.errCode;
            }
            d.c(ajVar);
        } else if (baseResp instanceof a.C0950a) {
            l((a.C0950a) baseResp);
        } else if ((baseResp instanceof SubscribeMessage.Resp) && this.e) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076eZ", "0");
            ae.c(this, (SubscribeMessage.Resp) baseResp);
        }
        a(baseResp);
    }

    private static void m(Context context) {
        String str;
        Intent d = com.xunmeng.pinduoduo.sensitive_api.d.d(context.getPackageManager(), l.F(context), "com.xunmeng.pinduoduo.wxapi.WXEntryActivity");
        if (d == null) {
            d = new Intent("android.intent.action.MAIN");
            d.addCategory("android.intent.category.LAUNCHER");
            d.setPackage(l.F(context));
            List<ResolveInfo> c = com.xunmeng.pinduoduo.sensitive_api.d.c(context.getPackageManager(), d, 0, "com.xunmeng.pinduoduo.wxapi.WXEntryActivity");
            if (l.u(c) > 0 && ((ResolveInfo) l.y(c, 0)).activityInfo != null) {
                str = ((ResolveInfo) l.y(c, 0)).activityInfo.name;
            } else {
                str = "com.xunmeng.pinduoduo.ui.activity.MainFrameActivity";
            }
            d.setClassName(l.F(context), str);
        }
        com.xunmeng.pinduoduo.sa.aop.b.a(context, d, "com.xunmeng.pinduoduo.wxapi.WXEntryActivity#a");
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.d = f();
        g(getIntent());
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076cN\u0005\u0007%s", "0", this.d);
        super.onCreate(bundle);
        IWXAPI i = com.xunmeng.pinduoduo.j.a.a().i(this);
        i.registerApp(com.xunmeng.pinduoduo.j.a.a().b());
        String f = j.f(getIntent(), "_wxobject_message_ext");
        if (!TextUtils.isEmpty(f) && this.e) {
            Uri a2 = r.a(f);
            if (l.R("subscribemessage", q.a(a2, "wx_internal_resptype"))) {
                getIntent().putExtra("_wxobject_message_ext", a2.getQuery());
            }
        }
        i.handleIntent(getIntent(), this);
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        com.xunmeng.pdd_av_foundation.a.a.f();
    }
}
