package com.xunmeng.pinduoduo.login.c;

import android.app.Activity;
import android.app.PddActivityThread;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.http.downgrade.NetworkDowngradeManager;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.tencent.mm.opensdk.utils.ILog;
import com.xunmeng.android_ui.dialog.DialogHelper;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.api_login.entity.ResultAction;
import com.xunmeng.pinduoduo.api_login.interfaces.ILoginAction;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.login.DirectLoginFragment;
import com.xunmeng.pinduoduo.login.LoginActivity;
import com.xunmeng.pinduoduo.login.NewLoginFragment;
import com.xunmeng.pinduoduo.login.QQAuthActivity;
import com.xunmeng.pinduoduo.login.VerificationCodePicture;
import com.xunmeng.pinduoduo.login.c.a;
import com.xunmeng.pinduoduo.login.c.d;
import com.xunmeng.pinduoduo.login.entity.LoginChannel;
import com.xunmeng.pinduoduo.login.entity.a;
import com.xunmeng.pinduoduo.login.j;
import com.xunmeng.pinduoduo.login.switch_account.SwitchAccountTabItem;
import com.xunmeng.pinduoduo.number.api.PhoneNumberService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements com.xunmeng.pinduoduo.login.c.b {
    public static boolean b = false;
    private static long bh = -999;
    private static long bi = -999;
    public static String j = "";

    /* renamed from: a  reason: collision with root package name */
    public a.InterfaceC0707a f17047a;
    private Bitmap bH;
    private String bQ;
    private VerificationCodePicture bT;
    private final String bU;
    private final String bV;
    private final String bW;
    private final String bX;
    private List<String> bY;
    private String bZ;
    private View ba;
    private ILoginAction bc;
    private String be;
    private long bf;
    private String bm;
    private String bn;
    private String bo;
    private Bundle bt;
    private int bu;
    private String ca;
    private com.xunmeng.pinduoduo.arch.foundation.a.e<Boolean> cb;
    public SwitchAccountTabItem g;
    public boolean k;
    public long l;
    public String m;
    public boolean n;
    public com.xunmeng.pinduoduo.login.e.a o;
    private boolean aZ = com.xunmeng.pinduoduo.login.a.a.ar();
    private LoadingViewHolder bb = new LoadingViewHolder();
    private boolean bd = false;
    private int bg = -1;
    public boolean c = false;
    public boolean d = false;
    private String bj = "0";
    private String bk = "login_finish_delay_time_4540";
    private String bl = com.xunmeng.pinduoduo.apollo.a.l().y(this.bk, this.bj);
    private String bp = com.xunmeng.pinduoduo.login.a.a.i();
    private boolean bq = com.xunmeng.pinduoduo.login.a.a.x();
    public boolean e = false;
    public boolean f = false;
    private final String br = "com.xunmeng.pinduoduo.login.mvp.LoginPresenter";
    private boolean bs = false;
    PhoneNumberService h = (PhoneNumberService) Router.build("PhoneNumberService").getModuleService(PhoneNumberService.class);
    public boolean i = false;
    private final int bv = 1;
    private final int bw = 2;
    private final int bx = 3;
    private boolean by = false;
    private boolean bz = false;
    private final PddHandler bA = ThreadPool.getInstance().newWorkerHandler(ThreadBiz.Login);
    private boolean bB = com.xunmeng.pinduoduo.login.a.a.ac();
    private long bC = -1;
    private long bD = -1;
    private int[] bE = {0, 0, 0};
    private ArrayList<Long> bF = new ArrayList<>();
    private String bG = com.pushsdk.a.d;
    private long bI = -1;
    private long bJ = -1;
    private long bK = -1;
    private int[] bL = {0, 0, 0};
    private ArrayList<Long> bM = new ArrayList<>();
    private String bN = com.pushsdk.a.d;
    private long bO = -1;
    private long bP = 0;
    private boolean bR = false;
    private String bS = "key_saved_send_yzm_successfully_mobile";

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.login.c.d$6  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass6 extends CMTCallback<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pinduoduo.api_login.entity.b f17073a;

        AnonymousClass6(com.xunmeng.pinduoduo.api_login.entity.b bVar) {
            this.f17073a = bVar;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: c */
        public void onResponseSuccess(int i, final JSONObject jSONObject) {
            if (jSONObject == null) {
                d.this.aK(this.f17073a);
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073OU\u0005\u0007%s", "0", jSONObject);
            if (!jSONObject.optBoolean("success")) {
                d.this.aK(this.f17073a);
                return;
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("result");
            if (optJSONObject == null) {
                d.this.aK(this.f17073a);
            } else if (!optJSONObject.optBoolean("valid")) {
                d.this.aK(this.f17073a);
                com.xunmeng.pinduoduo.login.login_saved_account.c.d().i(this.f17073a.e());
                d.this.f17047a.onLoadSwitchAccountInfo(JSONFormatUtils.toJson(com.xunmeng.pinduoduo.login.login_saved_account.c.d().f(d.this.m)));
            } else {
                com.xunmeng.pinduoduo.api_login.b.a.a().b().c(false);
                com.xunmeng.pinduoduo.login.util.a.o(this.f17073a.m());
                d.this.u(true);
                final String json = JSONFormatUtils.toJson(this.f17073a);
                ThreadPool.getInstance().uiTask(ThreadBiz.Login, "LoginPresenter#loginSavedAccount", new Runnable(this, json, jSONObject) { // from class: com.xunmeng.pinduoduo.login.c.o

                    /* renamed from: a  reason: collision with root package name */
                    private final d.AnonymousClass6 f17088a;
                    private final String b;
                    private final JSONObject c;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f17088a.d(this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17088a = this;
                        this.b = json;
                        this.c = jSONObject;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(String str, JSONObject jSONObject) {
            d.this.C(str);
            d.this.f17047a.onResponseSuccess(jSONObject.toString());
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            super.onFailure(exc);
            Logger.i("Pdd.LoginPresenter", "onFailure:%s", exc);
            d.this.aK(this.f17073a);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            super.onResponseError(i, httpError);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073P3\u0005\u0007%s", "0", Integer.valueOf(i));
            d.this.aK(this.f17073a);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<d> f17077a;
        private int b;
        private boolean c;

        @Override // java.lang.Runnable
        public void run() {
            d dVar = this.f17077a.get();
            if (dVar != null) {
                dVar.J(this.b + 1, this.c);
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Pk", "0");
            }
        }

        a(d dVar, int i, boolean z) {
            this.f17077a = new WeakReference<>(dVar);
            this.b = i;
            this.c = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b implements ILog {
        @Override // com.tencent.mm.opensdk.utils.ILog
        public void d(String str, String str2) {
            Logger.logI(str, str2, "0");
        }

        @Override // com.tencent.mm.opensdk.utils.ILog
        public void e(String str, String str2) {
            Logger.logE(str, str2, "0");
        }

        @Override // com.tencent.mm.opensdk.utils.ILog
        public void i(String str, String str2) {
            Logger.logI(str, str2, "0");
        }

        @Override // com.tencent.mm.opensdk.utils.ILog
        public void v(String str, String str2) {
            Logger.logI(str, str2, "0");
        }

        @Override // com.tencent.mm.opensdk.utils.ILog
        public void w(String str, String str2) {
            Logger.logW(str, str2, "0");
        }

        private b() {
        }
    }

    private boolean cc(int i) {
        return i == 1 || i == 2;
    }

    private void cf(boolean z) {
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073Sk\u0005\u0007%s", "0", Boolean.valueOf(z));
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "send_req_result", com.pushsdk.a.d + z);
        com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(4).c(NewBaseApplication.getContext()).f("wx login not response").g(hashMap).l();
    }

    private void cr() {
        this.bn = null;
        this.bo = null;
        this.bm = null;
    }

    private void cu() {
        this.d = false;
        this.c = false;
    }

    private void cz() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Yr\u0005\u0007%s", "0", com.xunmeng.pinduoduo.login.a.a.k());
        HttpCall.get().method("get").tag(this.f17047a.requestTag()).url(com.xunmeng.pinduoduo.login.a.a.k()).header(com.xunmeng.pinduoduo.login.a.a.g()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.login.c.d.24
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, String str) {
                if (d.this.f17047a.isAdded() && !TextUtils.isEmpty(str)) {
                    d.this.aP();
                }
            }
        }).build().execute();
    }

    public void D(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073PE\u0005\u0007%s", "0", str);
        if (com.xunmeng.pinduoduo.login.util.b.e()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073PF", "0");
            RouterService.getInstance().go(this.f17047a.getActivity(), "index.html?index=0", null);
            com.xunmeng.pinduoduo.login.util.b.d(false);
            return;
        }
        String c = com.xunmeng.pinduoduo.login.util.b.c();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073PJ\u0005\u0007%s\u0005\u0007%s", "0", str, c);
        if (TextUtils.isEmpty(c)) {
            return;
        }
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(str, c)) {
            RouterService.getInstance().go(this.f17047a.getActivity(), "index.html?index=0", null);
        }
        com.xunmeng.pinduoduo.login.util.b.b(com.pushsdk.a.d);
    }

    public void R() {
        this.bo = null;
        final List<String> localNumber = this.h.getLocalNumber(1001);
        if (localNumber != null && !localNumber.isEmpty()) {
            ThreadPool.getInstance().uiTask(ThreadBiz.Login, "LoginPresenter#TrickLoginService", new Runnable(this, localNumber) { // from class: com.xunmeng.pinduoduo.login.c.f

                /* renamed from: a  reason: collision with root package name */
                private final d f17079a;
                private final List b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17079a.aX(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17079a = this;
                    this.b = localNumber;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aU(final Activity activity, String str, final FragmentActivity fragmentActivity, final IDialog iDialog, View view) {
        iDialog.p(false);
        GlideUtils.with(activity).load("https://funimg.pddpic.com/pdd_app_login/0df351b9-0e48-48f5-9347-ac0ff822fd1c.png").into((ImageView) view.findViewById(R.id.pdd_res_0x7f090c2b));
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091205);
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_login_phone_suggest_title));
        }
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f091204);
        if (TextUtils.isEmpty(str)) {
            str = ImString.getString((int) R.string.app_login_phone_suggest_text);
        }
        if (textView2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, str);
        }
        TextView textView3 = (TextView) view.findViewById(R.id.pdd_res_0x7f091203);
        if (textView3 != null) {
            textView3.setOnClickListener(new View.OnClickListener(this, activity, iDialog, fragmentActivity) { // from class: com.xunmeng.pinduoduo.login.c.n

                /* renamed from: a  reason: collision with root package name */
                private final d f17087a;
                private final Activity b;
                private final IDialog c;
                private final FragmentActivity d;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f17087a.aV(this.b, this.c, this.d, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17087a = this;
                    this.b = activity;
                    this.c = iDialog;
                    this.d = fragmentActivity;
                }
            });
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f0906ad);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.c.d.21
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    iDialog.dismiss();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aX(List list) {
        S((String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0), com.pushsdk.a.d);
    }

    public void ae(int i) {
        if (i == 61) {
            this.bL[0] = 1;
        } else if (i != 113 && i != 114) {
            if (i == 50) {
                this.bL[2] = 1;
            }
        } else {
            this.bL[1] = 1;
        }
        this.bM.add(Long.valueOf(System.currentTimeMillis()));
    }

    public void ak(String str, String str2, String str3, String str4, long j2) {
        List fromJson2List = JSONFormatUtils.fromJson2List(com.xunmeng.pinduoduo.ag.a.f("login", "Login").getString(this.bS, com.pushsdk.a.d), com.xunmeng.pinduoduo.login.entity.d.class);
        fromJson2List.add(new com.xunmeng.pinduoduo.login.entity.d(str, str2, str3, str4, j2));
        com.xunmeng.pinduoduo.ag.a.f("login", "Login").putString(this.bS, JSONFormatUtils.toJson(fromJson2List));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean an(String str) {
        String string;
        String string2;
        boolean z = false;
        try {
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
            String optString = a2.optString(Consts.ERRPR_CODE);
            if (TextUtils.isEmpty(optString)) {
                return false;
            }
            final Activity activity = this.f17047a.getActivity();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073WF\u0005\u0007%s", "0", optString);
            String optString2 = a2.optString("verify_auth_token");
            char c = 65535;
            switch (com.xunmeng.pinduoduo.aop_defensor.l.i(optString)) {
                case 50543411:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "54002")) {
                        c = 0;
                        break;
                    }
                    break;
                case 50543412:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "54003")) {
                        c = 1;
                        break;
                    }
                    break;
                case 50543413:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "54004")) {
                        c = 2;
                        break;
                    }
                    break;
                case 50543415:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "54006")) {
                        c = 3;
                        break;
                    }
                    break;
                case 50543417:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "54008")) {
                        c = 4;
                        break;
                    }
                    break;
                case 50543418:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "54009")) {
                        c = 5;
                        break;
                    }
                    break;
                case 50543440:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "54010")) {
                        c = 6;
                        break;
                    }
                    break;
                case 50543445:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "54015")) {
                        c = 7;
                        break;
                    }
                    break;
                case 50543446:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "54016")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 52450034:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "76001")) {
                        c = '\b';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    RouterService.getInstance().go(activity, com.xunmeng.pinduoduo.aop_defensor.h.h("psnl_verification.html?VerifyAuthToken=%s", optString2), null);
                    z = true;
                    break;
                case 1:
                    int optInt = a2.optInt("verify_ttl");
                    if (optInt == 0) {
                        string2 = ImString.getString((int) R.string.app_login_warn_default);
                    } else {
                        if (optInt < 60) {
                            string = ImString.getString(R.string.app_login_seconds, Integer.valueOf(optInt));
                        } else {
                            string = ImString.getString(R.string.app_login_minutes, Integer.valueOf(optInt / 60));
                        }
                        string2 = ImString.getString(R.string.app_login_warn_tips, string);
                    }
                    if (!com.xunmeng.pinduoduo.util.a.d(activity)) {
                        AlertDialogHelper.build(this.f17047a.getContext()).content(string2).confirm(ImString.getString((int) R.string.app_login_i_see)).onConfirm(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.login.c.k

                            /* renamed from: a  reason: collision with root package name */
                            private final d f17084a;

                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                this.f17084a.aR(view);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f17084a = this;
                            }
                        }).showCloseBtn(true).show();
                    }
                    z = true;
                    break;
                case 2:
                    String optString3 = a2.optString("message");
                    if (TextUtils.isEmpty(optString3)) {
                        optString3 = ImString.getString((int) R.string.app_login_warn_default);
                    }
                    if (!com.xunmeng.pinduoduo.util.a.d(activity)) {
                        AlertDialogHelper.build(activity).content(optString3).confirm(ImString.getString((int) R.string.app_login_i_see)).onConfirm(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.login.c.l

                            /* renamed from: a  reason: collision with root package name */
                            private final d f17085a;

                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                this.f17085a.aQ(view);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f17085a = this;
                            }
                        }).showCloseBtn(true).show();
                    }
                    z = true;
                    break;
                case 3:
                    RouterService.getInstance().go(activity, com.xunmeng.pinduoduo.aop_defensor.h.h("login_verification.html?VerifyAuthToken=%s", optString2), null);
                    z = true;
                    break;
                case 4:
                    if (!com.xunmeng.pinduoduo.util.a.d(this.f17047a.getActivity())) {
                        String optString4 = a2.optString(Consts.ERROR_MSG);
                        if (TextUtils.isEmpty(optString4)) {
                            optString4 = StringUtil.getString(R.string.app_login_recover_title);
                        }
                        AlertDialogHelper.build(this.f17047a.getActivity()).title(optString4).confirm(StringUtil.getString(R.string.app_login_recover)).cancel().onConfirm(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.c.d.23
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                RouterService.getInstance().go(activity, "psnl_account_recover_entry.html?target=login", null);
                            }
                        }).showCloseBtn(true).show();
                    }
                    z = true;
                    break;
                case 5:
                    ao(a2);
                    break;
                case 6:
                    ap(a2);
                    break;
                case 7:
                    RouterService.getInstance().go(activity, com.xunmeng.pinduoduo.aop_defensor.h.h("login_verification_owner.html?avatar=%s&nick_name=%s&mobile_des=%s&verify_auth_token=%s&_pdd_fs=1&_pdd_tc=ffffff", a2.optString("avatar"), a2.optString("nick_name"), a2.optString("mobile_des"), optString2), null);
                    z = true;
                    break;
                case '\b':
                    aq(a2);
                    break;
                case '\t':
                    if (this.aZ) {
                        RouterService.getInstance().go(activity, a2.optString("link_url"), null);
                    }
                    z = true;
                    break;
                default:
                    z = true;
                    break;
            }
            if (z) {
                aP();
            }
            return true;
        } catch (JSONException e) {
            PLog.e("Pdd.LoginPresenter", "dealWithError %s", e);
            return false;
        }
    }

    public void au(HttpError httpError, JSONObject jSONObject) {
        av(httpError, jSONObject, null);
    }

    public void z(int i) {
        String str;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str = com.pushsdk.a.d;
                } else {
                    str = "onFailure";
                }
            } else {
                str = "onResponseError";
            }
        } else {
            str = "onResponseSuccess";
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "android_id", com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.login.mvp.LoginPresenter"));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "login_result", str);
        ITracker.error().e(30074).d(-2).f("login_without_pddid").c(NewBaseApplication.getContext()).g(hashMap).l();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.login.c.d$10  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass10 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f17052a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[LoginInfo.LoginType.values().length];
            b = iArr;
            try {
                iArr[LoginInfo.LoginType.WX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[LoginInfo.LoginType.QQ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[LoginInfo.LoginType.SINA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[LoginChannel.values().length];
            f17052a = iArr2;
            try {
                iArr2[LoginChannel.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17052a[LoginChannel.QQ.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17052a[LoginChannel.WEIBO.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f17052a[LoginChannel.WX.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private void cd(String str, final Activity activity) {
        if (activity == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Pa", "0");
        } else if (com.xunmeng.pinduoduo.util.a.d(this.f17047a.getActivity())) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Pb", "0");
        } else {
            final com.xunmeng.pinduoduo.login.k kVar = new com.xunmeng.pinduoduo.login.k(this.f17047a.getActivity());
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.login.e_3");
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.c.d.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(r.a("market://details?id=" + activity.getPackageName()));
                    try {
                        com.xunmeng.pinduoduo.sa.aop.b.a(activity, intent, "com.xunmeng.pinduoduo.login.c.b_3$12#onClick");
                    } catch (Exception e) {
                        Logger.i("Pdd.LoginPresenter", e);
                    }
                    kVar.dismiss();
                }
            };
            View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.c.d.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    kVar.dismiss();
                }
            };
            kVar.setCanceledOnTouchOutside(false);
            kVar.d(onClickListener, onClickListener2);
            kVar.show();
            kVar.e();
        }
    }

    private void ce() {
        try {
            PackageInfo a2 = com.xunmeng.pinduoduo.aop_defensor.d.a(NewBaseApplication.getContext().getPackageManager(), "com.tencent.mm", 64);
            if (a2 == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ro", "0");
                com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(55200).c(NewBaseApplication.getContext()).f("wx packageInfo null").l();
                return;
            }
            for (Signature signature : a2.signatures) {
                String lowerCase = signature.toCharsString().toLowerCase();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Rs\u0005\u0007%s", "0", lowerCase);
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(lowerCase, "308202eb30820254a00302010202044d36f7a4300d06092a864886f70d01010505003081b9310b300906035504061302383631123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e31353033060355040a132c54656e63656e7420546563686e6f6c6f6779285368656e7a68656e2920436f6d70616e79204c696d69746564313a3038060355040b133154656e63656e74204775616e677a686f7520526573656172636820616e6420446576656c6f706d656e742043656e7465723110300e0603550403130754656e63656e74301e170d3131303131393134333933325a170d3431303131313134333933325a3081b9310b300906035504061302383631123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e31353033060355040a132c54656e63656e7420546563686e6f6c6f6779285368656e7a68656e2920436f6d70616e79204c696d69746564313a3038060355040b133154656e63656e74204775616e677a686f7520526573656172636820616e6420446576656c6f706d656e742043656e7465723110300e0603550403130754656e63656e7430819f300d06092a864886f70d010101050003818d0030818902818100c05f34b231b083fb1323670bfbe7bdab40c0c0a6efc87ef2072a1ff0d60cc67c8edb0d0847f210bea6cbfaa241be70c86daf56be08b723c859e52428a064555d80db448cdcacc1aea2501eba06f8bad12a4fa49d85cacd7abeb68945a5cb5e061629b52e3254c373550ee4e40cb7c8ae6f7a8151ccd8df582d446f39ae0c5e930203010001300d06092a864886f70d0101050500038181009c8d9d7f2f908c42081b4c764c377109a8b2c70582422125ce545842d5f520aea69550b6bd8bfd94e987b75a3077eb04ad341f481aac266e89d3864456e69fba13df018acdc168b9a19dfd7ad9d9cc6f6ace57c746515f71234df3a053e33ba93ece5cd0fc15f3e389a3f365588a9fcb439e069d3629cd7732a13fff7b891499")) {
                    Logger.logI("Pdd.LoginPresenter", "pass", "0");
                    return;
                }
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073RS", "0");
            com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(55200).c(NewBaseApplication.getContext()).f("wx signature is wrong").l();
        } catch (PackageManager.NameNotFoundException e) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073RW", "0");
            Logger.i("Pdd.LoginPresenter", e);
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exception", e.toString());
            com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(55200).c(NewBaseApplication.getContext()).f("wx packageInfo NameNotFoundException").g(hashMap).l();
        }
    }

    private void ch(String str, String str2, final int i) {
        if (com.xunmeng.pinduoduo.util.a.d(this.f17047a.getActivity())) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Tx", "0");
            return;
        }
        if (i > 0) {
            NewEventTrackerUtils.with(this.f17047a.getActivity()).append("page_el_sn", i).impr().track();
        }
        AlertDialogHelper.build(this.f17047a.getActivity()).title(str).confirm(str2).onConfirm(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.c.d.19
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (i > 0) {
                    NewEventTrackerUtils.with(d.this.f17047a.getActivity()).append("page_el_sn", i).click().track();
                }
            }
        }).showCloseBtn(true).show();
    }

    private boolean cj(final LoginInfo loginInfo) {
        if (!this.f17047a.isAdded()) {
            return false;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.Login, "LoginPresenter#requestLogin", new Runnable(this, loginInfo) { // from class: com.xunmeng.pinduoduo.login.c.g

            /* renamed from: a  reason: collision with root package name */
            private final d f17080a;
            private final LoginInfo b;

            @Override // java.lang.Runnable
            public void run() {
                this.f17080a.aW(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17080a = this;
                this.b = loginInfo;
            }
        });
        return true;
    }

    private boolean cl(LoginInfo loginInfo) {
        boolean z;
        boolean z2 = true;
        this.bz = true;
        if (!this.f17047a.isAdded()) {
            return false;
        }
        int i = loginInfo.result;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073TZ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(loginInfo.result), com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.login.mvp.LoginPresenter"), loginInfo.authInfo);
        if (loginInfo.loginType == LoginInfo.LoginType.WX) {
            PLog.logI("Pdd.LoginPresenter", "wx version:" + cp(), "0");
        }
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("auth.show_wx_alert_type", com.pushsdk.a.d);
        if (loginInfo.loginType == LoginInfo.LoginType.WX && loginInfo.result != 1) {
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObject = loginInfo.authInfo;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int optInt = jSONObject.optInt(Consts.ERRPR_CODE);
        String optString = jSONObject.optString("error_str");
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("1", y)) {
            String y2 = com.xunmeng.pinduoduo.apollo.a.l().y("auth.not_show_error_code_list", "[-2,-4]");
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073U5\u0005\u0007%s", "0", y2);
            List fromJson2List = JSONFormatUtils.fromJson2List(y2, Integer.class);
            if (z && !fromJson2List.contains(Integer.valueOf(optInt))) {
                co(null);
                return true;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("2", y)) {
            String y3 = com.xunmeng.pinduoduo.apollo.a.l().y("auth.ban_error_code_list", com.pushsdk.a.d);
            List fromJson2List2 = JSONFormatUtils.fromJson2List(y3, Integer.class);
            String y4 = com.xunmeng.pinduoduo.apollo.a.l().y("auth.ban_error_str_list", com.pushsdk.a.d);
            List fromJson2List3 = JSONFormatUtils.fromJson2List(y4, String.class);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Us\u0005\u0007%s\u0005\u0007%s", "0", y3, y4);
            if (z && fromJson2List2.contains(Integer.valueOf(optInt)) && (fromJson2List3.contains("all") || fromJson2List3.contains(optString))) {
                co(null);
                return true;
            }
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        z2 = false;
                    } else {
                        aP();
                        cn(loginInfo, 60005, optString, true);
                    }
                } else {
                    aP();
                    cn(loginInfo, 60006, optString, true);
                }
            } else {
                cn(loginInfo, optInt, optString, false);
                cm(loginInfo, optInt, optString);
            }
        } else {
            z2 = cj(loginInfo);
        }
        if (com.xunmeng.pinduoduo.login.a.a.T() && loginInfo.loginType == LoginInfo.LoginType.SINA) {
            HashMap hashMap = new HashMap(4);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "result", i + com.pushsdk.a.d);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "errCode", optInt + com.pushsdk.a.d);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "errStr", optString);
            ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30019).o(62800).p("weibo login").B(hashMap).F());
        }
        return z2;
    }

    private void cm(LoginInfo loginInfo, int i, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String string = ImString.getString((int) R.string.app_login_login_request_fail_toast_text_60109);
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "name", string);
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "loginType", loginInfo.loginType.toString());
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "result", loginInfo.result + com.pushsdk.a.d);
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "android_id", com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.login.mvp.LoginPresenter") + com.pushsdk.a.d);
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "sdk_err_code", i + com.pushsdk.a.d);
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "sdk_err_msg", str + com.pushsdk.a.d);
        if (loginInfo.loginType == LoginInfo.LoginType.WX) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, "wx_version", cp());
        }
        com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(60109).c(NewBaseApplication.getContext()).g(linkedHashMap).f(string).l();
    }

    private String cp() {
        try {
            return com.xunmeng.pinduoduo.aop_defensor.d.a(this.f17047a.getActivity().getPackageManager(), "com.tencent.mm", TDnsSourceType.kDSourceProxy).versionName;
        } catch (Exception e) {
            PLog.logI("Pdd.LoginPresenter", "get WX Version Exception:" + e, "0");
            return com.pushsdk.a.d;
        }
    }

    private void cq(String str, EditText editText) {
        if (!str.contains("*")) {
            this.bQ = str;
            cr();
        } else if (TextUtils.isEmpty(this.bn)) {
        } else {
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R(str, this.bm)) {
                if (!this.bR) {
                    NewEventTrackerUtils.with(NewBaseApplication.getContext()).pageElSn(819338).click().track();
                    this.bR = true;
                }
                cr();
                editText.setText(com.pushsdk.a.d);
                this.bQ = com.pushsdk.a.d;
                return;
            }
            this.bQ = this.bn;
        }
    }

    private boolean ct(String str, String str2, String str3, String str4, int i) {
        String str5;
        if (com.xunmeng.pinduoduo.login.a.a.U()) {
            return false;
        }
        com.xunmeng.pinduoduo.mmkv.a f = com.xunmeng.pinduoduo.ag.a.f("login", "Login");
        String str6 = this.bS;
        String str7 = com.pushsdk.a.d;
        List fromJson2List = JSONFormatUtils.fromJson2List(f.getString(str6, com.pushsdk.a.d), com.xunmeng.pinduoduo.login.entity.d.class);
        long currentTimeMillis = System.currentTimeMillis();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Wb\u0005\u0007%s", "0", Long.valueOf(currentTimeMillis));
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List) - 1;
        boolean z = false;
        while (u >= 0) {
            com.xunmeng.pinduoduo.login.entity.d dVar = (com.xunmeng.pinduoduo.login.entity.d) com.xunmeng.pinduoduo.aop_defensor.l.y(fromJson2List, u);
            long a2 = 60000 - (currentTimeMillis - dVar.a());
            if (a2 > 0 && a2 < 60000) {
                String str8 = str7;
                if (dVar.b(str, str2, str3, str4, i)) {
                    if (z) {
                        com.xunmeng.pinduoduo.ag.a.f("login", "Login").putString(this.bS, JSONFormatUtils.toJson(fromJson2List));
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("count_down_remaining_time", a2);
                    } catch (JSONException e) {
                        Logger.i("Pdd.LoginPresenter", e);
                    }
                    Logger.logI(str8, "\u0005\u00073Wc\u0005\u0007%s", "0", Long.valueOf(a2));
                    this.f17047a.onSendsmsCodeSuccess(jSONObject);
                    return true;
                }
                str5 = str8;
            } else {
                str5 = str7;
                fromJson2List.remove(u);
                z = true;
            }
            u--;
            str7 = str5;
        }
        if (z) {
            com.xunmeng.pinduoduo.ag.a.d("login", true, "Login").putString(this.bS, JSONFormatUtils.toJson(fromJson2List));
        }
        return false;
    }

    private void cv(String str) {
        if (this.c && this.d) {
            ag(str, 0);
        }
    }

    private void cw(String str, String str2, String str3) {
        if (this.c && this.d) {
            ai(str2, str3, str, 0);
        }
    }

    private void cx(String str) {
        try {
            String encode = Uri.encode(new StringBuilder(com.xunmeng.pinduoduo.basekit.commonutil.a.a(("662453" + str).getBytes())).reverse().toString());
            RouterService.getInstance().go(this.f17047a.getContext(), "verification.html?bnp=" + encode + "&scene_type=1", null);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    private void cy() {
        if (this.bT != null) {
            this.bT = null;
        }
        cz();
    }

    public void A(boolean z) {
        int i;
        if (z) {
            i = 1736758;
        } else {
            i = 1736757;
        }
        if (com.xunmeng.pinduoduo.api_login.b.a.a().b().l() == LoginInfo.LoginType.WX.app_id && com.xunmeng.pinduoduo.util.f.a()) {
            NewEventTrackerUtils.with(NewBaseApplication.getContext()).pageElSn(i).impr().track();
        }
    }

    public void C(String str) {
        int i;
        Bundle bundle;
        a.InterfaceC0707a interfaceC0707a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            com.xunmeng.pinduoduo.api_login.b.a.a().b().d(NewBaseApplication.getContext(), jSONObject.toString());
            if (AbTest.instance().isFlowControl("ab_login_activity_set_result", true)) {
                Activity activity = this.f17047a.getActivity();
                if (!com.xunmeng.pinduoduo.util.a.d(activity) && (activity instanceof LoginActivity)) {
                    activity.setResult(-1);
                }
            }
            Message0 message0 = new Message0(BotMessageConstants.USER_TOKEN_CHANGED);
            message0.put("status", 0);
            MessageCenter.getInstance().send(message0, true);
            String optString = jSONObject.optString("access_token");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("access_token", optString);
            if (!this.by && (interfaceC0707a = this.f17047a) != null && interfaceC0707a.isAdded()) {
                ILoginAction iLoginAction = this.bc;
                if (iLoginAction != null) {
                    iLoginAction.c(this.f17047a.getActivity(), true, optString);
                } else if (this.f17047a.getActivity() instanceof com.xunmeng.pinduoduo.api_login.interfaces.b) {
                    ((com.xunmeng.pinduoduo.api_login.interfaces.b) this.f17047a.getActivity()).onLoginCallback(true, jSONObject2.toString(), false);
                }
            }
            Message0 message02 = new Message0(BotMessageConstants.LOGIN_STATUS_CHANGED);
            ILoginAction iLoginAction2 = this.bc;
            if (iLoginAction2 instanceof ResultAction) {
                i = ((ResultAction) iLoginAction2).d();
            } else {
                i = 0;
            }
            ILoginAction iLoginAction3 = this.bc;
            if (iLoginAction3 instanceof ResultAction) {
                bundle = ((ResultAction) iLoginAction3).e();
            } else {
                bundle = null;
            }
            message02.put("type", 0);
            message02.put("what", Integer.valueOf(i));
            message02.put("extra", bundle);
            message02.put("login_info", jSONObject2);
            message02.put("extras", this.bt);
            MessageCenter.getInstance().send(message02, true);
            com.xunmeng.pinduoduo.login.h.a();
            D(jSONObject.optString(GroupMemberFTSPO.UID));
        } catch (Exception e) {
            PLog.logE("Pdd.LoginPresenter", "handle Success Response Exception:" + e, "0");
        }
    }

    public void E() {
        com.xunmeng.pinduoduo.arch.foundation.a.e<Boolean> eVar;
        if (this.n && ((eVar = this.cb) == null || !p.g(eVar.get()))) {
            com.xunmeng.pinduoduo.login.e.a aVar = new com.xunmeng.pinduoduo.login.e.a(this.f17047a.getContext(), new Runnable() { // from class: com.xunmeng.pinduoduo.login.c.d.13
                @Override // java.lang.Runnable
                public void run() {
                    d.this.F();
                }
            }, new Runnable() { // from class: com.xunmeng.pinduoduo.login.c.d.14
                @Override // java.lang.Runnable
                public void run() {
                    d dVar = d.this;
                    dVar.aO(dVar.f17047a.getContext(), false, false);
                }
            });
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.login.e.a_3");
            this.o = aVar;
            aVar.show();
            return;
        }
        F();
    }

    public void G() {
        com.xunmeng.pinduoduo.arch.foundation.a.e<Boolean> eVar;
        if (this.n && ((eVar = this.cb) == null || !p.g(eVar.get()))) {
            com.xunmeng.pinduoduo.login.e.a aVar = new com.xunmeng.pinduoduo.login.e.a(this.f17047a.getContext(), new Runnable() { // from class: com.xunmeng.pinduoduo.login.c.d.15
                @Override // java.lang.Runnable
                public void run() {
                    d.this.H();
                }
            }, new Runnable() { // from class: com.xunmeng.pinduoduo.login.c.d.16
                @Override // java.lang.Runnable
                public void run() {
                    d dVar = d.this;
                    dVar.aO(dVar.f17047a.getContext(), false, false);
                }
            });
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.login.e.a_3");
            this.o = aVar;
            aVar.show();
            return;
        }
        H();
    }

    public void J(int i, boolean z) {
        if (this.bz) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    NewEventTrackerUtils.with(NewBaseApplication.getContext()).pageElSn(1662190).impr().track();
                    cf(z);
                }
            } else {
                NewEventTrackerUtils.with(NewBaseApplication.getContext()).pageElSn(1662189).impr().track();
            }
        } else {
            NewEventTrackerUtils.with(NewBaseApplication.getContext()).pageElSn(1662188).impr().track();
        }
        if (i >= 0 && i <= 3) {
            this.bA.postDelayed("LoginPresenter#reportWXLoginNoReturn", new a(this, i, z), VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
        }
    }

    public void K() {
        com.xunmeng.pinduoduo.arch.foundation.a.e<Boolean> eVar;
        if (this.n && ((eVar = this.cb) == null || !p.g(eVar.get()))) {
            com.xunmeng.pinduoduo.login.e.a aVar = new com.xunmeng.pinduoduo.login.e.a(this.f17047a.getContext(), new Runnable() { // from class: com.xunmeng.pinduoduo.login.c.d.17
                @Override // java.lang.Runnable
                public void run() {
                    d.this.L();
                }
            }, new Runnable() { // from class: com.xunmeng.pinduoduo.login.c.d.18
                @Override // java.lang.Runnable
                public void run() {
                    d dVar = d.this;
                    dVar.aO(dVar.f17047a.getContext(), false, false);
                }
            });
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.login.e.a_3");
            this.o = aVar;
            aVar.show();
            return;
        }
        L();
    }

    public boolean M(Context context) {
        Intent intent = new Intent("com.sina.weibo.action.sdkidentity");
        intent.addCategory("android.intent.category.DEFAULT");
        return !context.getPackageManager().queryIntentServices(intent, 0).isEmpty();
    }

    public boolean N() {
        Activity activity = this.f17047a.getActivity();
        if (activity instanceof LoginActivity) {
            ((LoginActivity) activity).s();
            return true;
        }
        return false;
    }

    public void S(String str, String str2) {
        String str3;
        if (!this.f17047a.isAdded()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073SP", "0");
            return;
        }
        if (str.startsWith("86")) {
            str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, 2);
        } else if (str.startsWith("+86")) {
            str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, 3);
        }
        if (str != null && !str.contains("*") && com.xunmeng.pinduoduo.aop_defensor.l.m(str) > 8) {
            str3 = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 8) + "****" + com.xunmeng.pinduoduo.aop_defensor.i.b(str, com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 4, com.xunmeng.pinduoduo.aop_defensor.l.m(str));
        } else {
            str3 = str;
        }
        if (this.f17047a.onAcceptPhoneService(str3)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073SZ", "0");
            this.bn = str;
            this.bo = str2;
            this.bm = str3;
            NewEventTrackerUtils.with(NewBaseApplication.getContext()).pageElSn(819337).click().track();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Tn", "0");
    }

    public Long U() {
        return Long.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.f(this.bl, 300L));
    }

    public void W(final String str, final String... strArr) {
        if (this.bs) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073VB", "0");
        } else {
            ThreadPool.getInstance().uiTask(ThreadBiz.Login, "LoginPresenter#showLoading", new Runnable(this, str, strArr) { // from class: com.xunmeng.pinduoduo.login.c.i

                /* renamed from: a  reason: collision with root package name */
                private final d f17082a;
                private final String b;
                private final String[] c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17082a.aT(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17082a = this;
                    this.b = str;
                    this.c = strArr;
                }
            });
        }
    }

    public void Y() {
        if (this.f17047a.getActivity() != null) {
            this.f17047a.getActivity().finish();
            ((BaseActivity) this.f17047a.getActivity()).showKeyboard(false);
        }
    }

    public void aB(String str, String str2) {
        this.bZ = str;
        this.ca = str2;
    }

    public void aD() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("gray_type", (Number) 2);
        jsonObject.addProperty("ip_type", (Number) 1);
        jsonObject.addProperty(BaseFragment.EXTRA_KEY_SCENE, "LOGIN");
        HttpCall.get().method("POST").params(String.valueOf(jsonObject)).tag(this.f17047a.requestTag()).url(com.xunmeng.pinduoduo.login.a.a.C()).header(com.xunmeng.pinduoduo.login.a.a.g()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.login.c.d.25
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Pl\u0005\u0007%s", "0", jSONObject);
                if (jSONObject != null) {
                    d.this.k = jSONObject.optBoolean("result");
                    d.this.l = jSONObject.optLong("country_id", -1L);
                    Logger.logI("Pdd.LoginPresenter", "result:" + jSONObject.optBoolean("result"), "0");
                }
            }
        }).build().execute();
    }

    public void aJ(final com.xunmeng.pinduoduo.api_login.entity.b bVar) {
        com.xunmeng.pinduoduo.arch.foundation.a.e<Boolean> eVar;
        if (this.n && ((eVar = this.cb) == null || !p.g(eVar.get()))) {
            com.xunmeng.pinduoduo.login.e.a aVar = new com.xunmeng.pinduoduo.login.e.a(this.f17047a.getContext(), new Runnable() { // from class: com.xunmeng.pinduoduo.login.c.d.7
                @Override // java.lang.Runnable
                public void run() {
                    d.this.aK(bVar);
                }
            }, new Runnable() { // from class: com.xunmeng.pinduoduo.login.c.d.8
                @Override // java.lang.Runnable
                public void run() {
                    d dVar = d.this;
                    dVar.aO(dVar.f17047a.getContext(), false, false);
                }
            });
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.login.e.a_3");
            this.o = aVar;
            aVar.show();
            return;
        }
        aK(bVar);
    }

    public void aL(Bundle bundle) {
        Activity activity = this.f17047a.getActivity();
        if (activity == null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Zx\u0005\u0007%s", "0", Boolean.valueOf(this.k));
        if (activity instanceof LoginActivity) {
            ((LoginActivity) activity).p(this.k, this.l);
            return;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putInt("add_fragment", 1);
        bundle.putBoolean("is_international_phone", this.k);
        bundle.putLong("is_international_country_id", this.l);
        bundle.putBoolean("init_status_bar", false);
        bundle.putParcelable(BaseFragment.EXTRA_ACTION, this.bc);
        if (activity.getIntent() != null && com.xunmeng.pinduoduo.aop_defensor.j.n(activity.getIntent()) != null && com.xunmeng.pinduoduo.aop_defensor.j.n(activity.getIntent()).getParcelable(BaseFragment.EXTRA_KEY_PROPS) != null) {
            bundle.putParcelable(BaseFragment.EXTRA_KEY_PROPS, com.xunmeng.pinduoduo.aop_defensor.j.n(activity.getIntent()).getParcelable(BaseFragment.EXTRA_KEY_PROPS));
        }
        RouterService.getInstance().builder(activity, "login.html").A(bundle).r();
    }

    public void aM(Bundle bundle) {
        Activity activity = this.f17047a.getActivity();
        if (activity == null) {
            return;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (activity instanceof LoginActivity) {
            ((LoginActivity) activity).r(bundle);
            return;
        }
        bundle.putInt("add_fragment", 2);
        bundle.putBoolean("init_status_bar", false);
        bundle.putParcelable(BaseFragment.EXTRA_ACTION, this.bc);
        if (activity.getIntent() != null && com.xunmeng.pinduoduo.aop_defensor.j.n(activity.getIntent()) != null && com.xunmeng.pinduoduo.aop_defensor.j.n(activity.getIntent()).getParcelable(BaseFragment.EXTRA_KEY_PROPS) != null) {
            bundle.putParcelable(BaseFragment.EXTRA_KEY_PROPS, com.xunmeng.pinduoduo.aop_defensor.j.n(activity.getIntent()).getParcelable(BaseFragment.EXTRA_KEY_PROPS));
        }
        RouterService.getInstance().builder(activity, "login.html").A(bundle).r();
    }

    public void aN(Bundle bundle, boolean z) {
        Activity activity = this.f17047a.getActivity();
        if (activity == null) {
            return;
        }
        if (activity instanceof LoginActivity) {
            ((LoginActivity) activity).t(z);
            return;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putInt("add_fragment", 3);
        bundle.putBoolean("is_from_other_login", z);
        bundle.putBoolean("init_status_bar", false);
        bundle.putParcelable(BaseFragment.EXTRA_ACTION, this.bc);
        if (activity.getIntent() != null && com.xunmeng.pinduoduo.aop_defensor.j.n(activity.getIntent()) != null && com.xunmeng.pinduoduo.aop_defensor.j.n(activity.getIntent()).getParcelable(BaseFragment.EXTRA_KEY_PROPS) != null) {
            bundle.putParcelable(BaseFragment.EXTRA_KEY_PROPS, com.xunmeng.pinduoduo.aop_defensor.j.n(activity.getIntent()).getParcelable(BaseFragment.EXTRA_KEY_PROPS));
        }
        RouterService.getInstance().builder(activity, "login.html").A(bundle).r();
    }

    public void aO(final Context context, boolean z, boolean z2) {
        com.xunmeng.pinduoduo.login.j jVar = new com.xunmeng.pinduoduo.login.j(context, z, z2);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.login.d_3");
        jVar.c = true;
        jVar.d(new j.a() { // from class: com.xunmeng.pinduoduo.login.c.d.9
            @Override // com.xunmeng.pinduoduo.login.j.a
            public void c(LoginChannel loginChannel) {
                int i = AnonymousClass10.f17052a[loginChannel.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                d.this.H();
                            }
                        } else {
                            NewEventTrackerUtils.with(context).append("page_el_sn", 1455243).click().track();
                            d.this.L();
                        }
                    } else {
                        NewEventTrackerUtils.with(context).append("page_el_sn", 505680).click().track();
                        d.this.F();
                    }
                } else {
                    NewEventTrackerUtils.with(context).append("page_el_sn", 505679).click().track();
                    if (context instanceof LoginActivity) {
                        d.this.W(com.pushsdk.a.d, LoadingType.BLACK.name);
                        boolean z3 = d.this.k;
                        Logger.logI("Pdd.LoginPresenter", "is show international fragment,service ab:" + z3, "0");
                        ((LoginActivity) context).p(z3, d.this.l);
                    } else {
                        d.this.aL(null);
                    }
                }
                if (d.this.o != null) {
                    d.this.o.dismiss();
                }
            }
        });
        if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
            jVar.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aQ(View view) {
        this.f17047a.onResponseError(new HttpError(), new JSONObject());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aR(View view) {
        this.f17047a.onResponseError(new HttpError(), new JSONObject());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aS() {
        this.bb.hideLoading();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aT(String str, String[] strArr) {
        View view = this.ba;
        if (view != null) {
            this.bb.showLoading(view, str, true, strArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aW(LoginInfo loginInfo) {
        x();
        LoginInfo.LoginType loginType = loginInfo.loginType;
        if (loginType == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ZF", "0");
            return;
        }
        int i = loginType.app_id;
        com.xunmeng.pinduoduo.login.util.a.o(i);
        PLog.logI("Pdd.LoginPresenter", "login start loginType: " + loginType, "0");
        JSONObject jSONObject = loginInfo.authInfo;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("app_id", i);
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass10.b, loginType.ordinal());
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 == 3) {
                        if (jSONObject == null) {
                            return;
                        }
                        Object optString = jSONObject.optString("access_token");
                        Object optString2 = jSONObject.optString(GroupMemberFTSPO.UID);
                        jSONObject2.put("access_token", optString);
                        jSONObject2.put(GroupMemberFTSPO.UID, optString2);
                    }
                } else {
                    if (NewAppConfig.c()) {
                        jSONObject2.put("app_id", 38);
                    }
                    if (jSONObject == null) {
                        return;
                    }
                    Object optString3 = jSONObject.optString("access_token");
                    Object optString4 = jSONObject.optString("open_id");
                    jSONObject2.put("access_token", optString3);
                    jSONObject2.put("open_id", optString4);
                    jSONObject2.put("call_time", com.pushsdk.a.d + bi);
                }
            } else {
                if (NewAppConfig.c()) {
                    jSONObject2.put("app_id", 32);
                }
                if (jSONObject == null) {
                    return;
                }
                String optString5 = jSONObject.optString("auth_code");
                String optString6 = jSONObject.optString("referrer");
                if (!TextUtils.isEmpty(optString6)) {
                    String ci = ci(NewBaseApplication.getContext(), optString6);
                    jSONObject2.put("source_application", optString6 + ":" + ci);
                }
                ck(optString5, jSONObject);
                jSONObject2.put("code", optString5);
                jSONObject2.put("call_time", com.pushsdk.a.d + bh);
            }
        } catch (JSONException e) {
            PLog.logE("Pdd.LoginPresenter", e.getMessage(), "0");
        }
        if (TextUtils.isEmpty(com.xunmeng.pinduoduo.basekit.a.b.b().e())) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "login_info", jSONObject2.toString());
            com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(46701).c(NewBaseApplication.getContext()).f("login without pdd id").g(hashMap).l();
        }
        v(jSONObject2, 3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aY() {
        ActivityToastUtil.showActivityToast(this.f17047a.getActivity(), ImString.getString((int) R.string.app_base_wx_not_installed));
    }

    public void ac(int i) {
        if (i != 50) {
            if (i != 61) {
                if (i == 113 || i == 114) {
                    this.bE[1] = 1;
                }
            } else {
                this.bE[0] = 1;
            }
        } else {
            this.bE[2] = 1;
        }
        this.bF.add(Long.valueOf(System.currentTimeMillis()));
    }

    public void ad(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1) {
            this.bI = System.currentTimeMillis();
            this.bG = motionEvent.getRawX() + "," + motionEvent.getRawY();
        }
    }

    public void af(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1) {
            this.bO = System.currentTimeMillis();
            this.bN = motionEvent.getRawX() + "," + motionEvent.getRawY();
        }
    }

    public boolean aj(String str) {
        if (this.bq) {
            return true;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) == 11 && str.startsWith("1")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void am(JSONObject jSONObject, String str) {
        char c;
        String optString = jSONObject.optString(Consts.ERRPR_CODE);
        String optString2 = jSONObject.optString("verify_auth_token");
        String optString3 = jSONObject.optString(Consts.ERROR_MSG);
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(optString)) {
            case 50543410:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "54001")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 50543418:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "54009")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 50543440:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "54010")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 52450034:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "76001")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c == 3) {
                        aq(jSONObject);
                    }
                    if (com.xunmeng.pinduoduo.login.a.a.U()) {
                        if (TextUtils.isEmpty(optString3)) {
                            optString3 = ImString.get(R.string.app_login_send_yzm_failed);
                        }
                        ActivityToastUtil.showActivityToast(this.f17047a.getActivity(), optString3);
                        return;
                    }
                    ActivityToastUtil.showActivityToast(this.f17047a.getActivity(), (int) R.string.app_login_login_request_fail_toast_text);
                    return;
                }
                ap(jSONObject);
                return;
            }
            ao(jSONObject);
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.m(optString2) > 0) {
            this.d = true;
            cv(str);
        }
    }

    public void ao(JSONObject jSONObject) {
        if (com.xunmeng.pinduoduo.util.a.d(this.f17047a.getActivity())) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073X3", "0");
            return;
        }
        aP();
        int optInt = jSONObject.optInt("loading_ttl");
        W(jSONObject.optString(Consts.ERROR_MSG), LoadingType.MESSAGE.name);
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Login, "LoginPresenter#DelayLoading", new Runnable(this) { // from class: com.xunmeng.pinduoduo.login.c.m

            /* renamed from: a  reason: collision with root package name */
            private final d f17086a;

            @Override // java.lang.Runnable
            public void run() {
                this.f17086a.aP();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17086a = this;
            }
        }, optInt * 1000);
    }

    public void ap(JSONObject jSONObject) {
        if (com.xunmeng.pinduoduo.util.a.d(this.f17047a.getActivity())) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073X4", "0");
            return;
        }
        String optString = jSONObject.optString(Consts.ERROR_MSG);
        if (com.xunmeng.pinduoduo.login.util.a.p() == LoginInfo.LoginType.WX.app_id) {
            co(optString);
            return;
        }
        aP();
        ActivityToastUtil.showActivityToast(this.f17047a.getActivity(), optString);
    }

    public void aq(JSONObject jSONObject) {
        if (com.xunmeng.pinduoduo.util.a.d(this.f17047a.getActivity())) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073X5", "0");
            return;
        }
        aP();
        ActivityToastUtil.showActivityToast(this.f17047a.getActivity(), jSONObject.optString(Consts.ERROR_MSG));
    }

    public void ar(Message0 message0, String str) {
        if (!TextUtils.equals(message0.name, "PDD_ID_CONFIRM_4540") && !TextUtils.isEmpty(this.bZ) && !TextUtils.equals(aC(), j)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Xg\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", this.f17047a.getClass(), aC(), j);
        } else {
            as(message0, str, com.pushsdk.a.d, com.pushsdk.a.d);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void as(Message0 message0, String str, String str2, String str3) {
        char c;
        SwitchAccountTabItem switchAccountTabItem;
        LoginInfo loginInfo = (LoginInfo) message0.payload.opt("extra");
        boolean optBoolean = message0.payload.optBoolean("consumed", false);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Xh\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", message0.name, this.f17047a.getClass(), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(this.f17047a)), Boolean.valueOf(optBoolean));
        String str4 = message0.name;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str4)) {
            case -1974264527:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str4, "login_message")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -946407360:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str4, "unbind_login")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -936474063:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str4, "PDD_ID_CONFIRM_4540")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -667104719:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str4, BotMessageConstants.CAPTCHA_AUTH_VERIFY_RES)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 6269951:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str4, BotMessageConstants.LOGIN_VERIFY_RES)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 251831777:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str4, "loginForceBindMobile")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2 && c != 3) {
                    if (c != 4) {
                        if (c == 5 && !optBoolean) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00073XT", "0");
                            String N = com.xunmeng.pinduoduo.login.a.a.N();
                            String optString = message0.payload.optString(BaseFragment.EXTRA_KEY_SCENE, "mobile_reuse");
                            String optString2 = message0.payload.optString("anti_content");
                            String optString3 = message0.payload.optString("verify_auth_token");
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, optString);
                                jSONObject.put("anti_content", optString2);
                                jSONObject.put("verify_auth_token", optString3);
                            } catch (JSONException e) {
                                Logger.logI("Pdd.LoginPresenter", "unbind login Error exception:" + e, "0");
                            }
                            w(jSONObject, N);
                            message0.put("consumed", true);
                            return;
                        }
                        return;
                    } else if (loginInfo != null && !optBoolean && cl(loginInfo)) {
                        message0.put("consumed", true);
                        return;
                    } else {
                        return;
                    }
                }
                if (!optBoolean) {
                    int optInt = message0.payload.optInt("is_success");
                    boolean optBoolean2 = message0.payload.optBoolean("skip");
                    String optString4 = message0.payload.optString("verify_auth_token");
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("verify_auth_token", optString4);
                    } catch (JSONException e2) {
                        PLog.logE("Pdd.LoginPresenter", e2.getMessage(), "0");
                    }
                    if (optBoolean2) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073XK", "0");
                        w(jSONObject2, com.xunmeng.pinduoduo.login.a.a.w());
                    } else if (optInt == 0) {
                        HttpError httpError = new HttpError();
                        httpError.setError_code(-999);
                        this.f17047a.onResponseError(httpError, new JSONObject());
                        return;
                    } else if (this.e && (switchAccountTabItem = this.g) != null && switchAccountTabItem.getChangeLoginType() == 1) {
                        try {
                            jSONObject2.put("ddid", this.g.getDdid());
                            jSONObject2.put("status", "1");
                        } catch (JSONException e3) {
                            Logger.i("Pdd.LoginPresenter", e3);
                        }
                        w(jSONObject2, com.xunmeng.pinduoduo.login.a.a.G());
                    } else {
                        w(jSONObject2, com.xunmeng.pinduoduo.login.a.a.w());
                    }
                }
                message0.put("consumed", true);
                return;
            } else if (!optBoolean) {
                if (message0.payload.optInt("is_success") == 1 && !TextUtils.isEmpty(str)) {
                    this.c = true;
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                        cw(str, str2, str3);
                    } else {
                        cv(str);
                    }
                }
                message0.put("consumed", true);
                return;
            } else {
                return;
            }
        }
        this.f17047a.onPddIdChange();
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    public void attachView(com.aimi.android.common.mvp.a aVar) {
        this.f17047a = (a.InterfaceC0707a) aVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0103 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void av(com.xunmeng.pinduoduo.basekit.http.entity.HttpError r6, org.json.JSONObject r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.login.c.d.av(com.xunmeng.pinduoduo.basekit.http.entity.HttpError, org.json.JSONObject, java.lang.String):void");
    }

    public void aw() {
        this.h.init(1001);
    }

    public void ax() {
        Bitmap bitmap = this.bH;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.bH.recycle();
        }
    }

    public String ay() {
        String str = com.pushsdk.a.d;
        try {
            if (this.bC > 0) {
                this.bD = System.currentTimeMillis();
            }
            if (this.bJ > 0) {
                this.bK = System.currentTimeMillis();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mobileInputEditStartTime", this.bC);
            jSONObject.put("mobileInputEditFinishTime", this.bD);
            StringBuilder sb = new StringBuilder();
            sb.append(com.xunmeng.pinduoduo.aop_defensor.l.b(this.bE, 0));
            sb.append("|");
            sb.append(com.xunmeng.pinduoduo.aop_defensor.l.b(this.bE, 1));
            sb.append("|");
            sb.append(com.xunmeng.pinduoduo.aop_defensor.l.b(this.bE, 2));
            sb.append("|");
            if (com.xunmeng.pinduoduo.aop_defensor.l.v(this.bF) >= 2) {
                for (int i = 1; i < com.xunmeng.pinduoduo.aop_defensor.l.v(this.bF); i++) {
                    sb.append(p.c((Long) com.xunmeng.pinduoduo.aop_defensor.l.z(this.bF, i)) - p.c((Long) com.xunmeng.pinduoduo.aop_defensor.l.z(this.bF, i - 1)));
                    if (i < com.xunmeng.pinduoduo.aop_defensor.l.v(this.bF) - 1) {
                        sb.append("-");
                    }
                }
            }
            jSONObject.put("mobileInputKeyboardEvent", sb.toString());
            jSONObject.put("sendSmsButtonTouchPoint", this.bG);
            jSONObject.put("sendSmsButtonClickTime", this.bI);
            jSONObject.put("smsInputEditStartTime", this.bJ);
            jSONObject.put("smsInputEditFinishTime", this.bK);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(com.xunmeng.pinduoduo.aop_defensor.l.b(this.bL, 0));
            sb2.append("|");
            sb2.append(com.xunmeng.pinduoduo.aop_defensor.l.b(this.bL, 1));
            sb2.append("|");
            sb2.append(com.xunmeng.pinduoduo.aop_defensor.l.b(this.bL, 2));
            sb2.append("|");
            if (com.xunmeng.pinduoduo.aop_defensor.l.v(this.bM) >= 2) {
                for (int i2 = 1; i2 < com.xunmeng.pinduoduo.aop_defensor.l.v(this.bM); i2++) {
                    sb2.append(p.c((Long) com.xunmeng.pinduoduo.aop_defensor.l.z(this.bM, i2)) - p.c((Long) com.xunmeng.pinduoduo.aop_defensor.l.z(this.bM, i2 - 1)));
                    if (i2 < com.xunmeng.pinduoduo.aop_defensor.l.v(this.bM) - 1) {
                        sb2.append("-");
                    }
                }
            }
            jSONObject.put("smsInputKeyboardEvent", sb2.toString());
            jSONObject.put("loginButtonTouchPoint", this.bN);
            jSONObject.put("loginButtonClickTime", this.bO);
            String jSONObject2 = jSONObject.toString();
            str = com.xunmeng.pinduoduo.secure_interface.d.a().m(com.xunmeng.pinduoduo.basekit.util.j.a(jSONObject2.getBytes()));
            PLog.logD("Pdd.LoginPresenter", jSONObject2, "0");
            if (str != null) {
                PLog.logD("Pdd.LoginPresenter", str, "0");
            }
        } catch (UnsatisfiedLinkError e) {
            PLog.logE("Pdd.LoginPresenter", e.getMessage(), "0");
        } catch (JSONException e2) {
            PLog.logE("Pdd.LoginPresenter", e2.getMessage(), "0");
        }
        return str;
    }

    public String az() {
        ArrayList arrayList = new ArrayList(this.bY);
        if (!(this.f17047a.getFragment() instanceof NewLoginFragment) && !(this.f17047a.getFragment() instanceof DirectLoginFragment)) {
            int i = this.bg;
            if (i != 1) {
                if (i != 2) {
                    arrayList.remove(this.bU);
                } else {
                    arrayList.remove(this.bV);
                    arrayList.remove(this.bU);
                }
            } else {
                arrayList.remove(this.bU);
            }
        } else {
            arrayList.remove(this.bW);
            if (this.bg == 1) {
                arrayList.remove(this.bV);
            }
        }
        if (!b) {
            arrayList.remove(this.bX);
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList); i2++) {
            sb.append((String) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i2));
            if (i2 != com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) - 1) {
                sb.append("/");
            }
        }
        return ImString.getString(R.string.app_login_other_login_warn, sb.toString());
    }

    public void w(final JSONObject jSONObject, String str) {
        if (!TextUtils.isEmpty(this.bZ)) {
            try {
                jSONObject.put("login_scene", this.bZ);
            } catch (JSONException e) {
                Logger.i("Pdd.LoginPresenter", e);
            }
        }
        if (!TextUtils.isEmpty(this.ca)) {
            try {
                jSONObject.put("refer_page_sn", this.ca);
            } catch (JSONException e2) {
                Logger.i("Pdd.LoginPresenter", e2);
            }
        }
        final boolean isEmpty = TextUtils.isEmpty(com.xunmeng.pinduoduo.basekit.a.b.b().e());
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073P6\u0005\u0007%s\u0005\u0007%s", "0", str, jSONObject);
        com.aimi.android.common.e.d.a().l().remove("pref_key_contact_all_md5").apply();
        this.i = true;
        HttpCall.get().method("post").tag(this.f17047a.requestTag()).url(str).header(com.xunmeng.pinduoduo.login.a.a.g()).params(jSONObject.toString()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.login.c.d.1
            /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onResponseSuccess(int r8, final java.lang.String r9) {
                /*
                    r7 = this;
                    r8 = 1
                    java.lang.Object[] r0 = new java.lang.Object[r8]
                    java.lang.String r1 = com.xunmeng.pinduoduo.login.util.b.i(r9)
                    r2 = 0
                    r0[r2] = r1
                    java.lang.String r1 = ""
                    java.lang.String r3 = "\u0005\u00073P5\u0005\u0007%s"
                    java.lang.String r4 = "0"
                    com.tencent.mars.xlog.PLog.logI(r1, r3, r4, r0)
                    com.xunmeng.pinduoduo.login.c.d r0 = com.xunmeng.pinduoduo.login.c.d.this
                    r0.i = r2
                    com.xunmeng.pinduoduo.login.c.d r0 = com.xunmeng.pinduoduo.login.c.d.this
                    boolean r0 = r0.an(r9)
                    if (r0 == 0) goto L25
                    com.xunmeng.pinduoduo.login.c.d r8 = com.xunmeng.pinduoduo.login.c.d.this
                    r8.y(r9)
                    return
                L25:
                    boolean r0 = r2
                    if (r0 == 0) goto L2e
                    com.xunmeng.pinduoduo.login.c.d r0 = com.xunmeng.pinduoduo.login.c.d.this
                    r0.z(r8)
                L2e:
                    org.json.JSONObject r0 = com.xunmeng.pinduoduo.aop_defensor.k.a(r9)     // Catch: org.json.JSONException -> L41
                    java.lang.String r3 = "uid"
                    java.lang.String r3 = r0.optString(r3)     // Catch: org.json.JSONException -> L41
                    java.lang.String r5 = "login_type"
                    java.lang.String r0 = r0.optString(r5)     // Catch: org.json.JSONException -> L3f
                    goto L5a
                L3f:
                    r0 = move-exception
                    goto L43
                L41:
                    r0 = move-exception
                    r3 = r1
                L43:
                    java.lang.StringBuilder r5 = new java.lang.StringBuilder
                    r5.<init>()
                    java.lang.String r6 = "uid parse json exception:"
                    r5.append(r6)
                    r5.append(r0)
                    java.lang.String r0 = r5.toString()
                    java.lang.String r5 = "Pdd.LoginPresenter"
                    com.xunmeng.core.log.Logger.logI(r5, r0, r4)
                    r0 = r1
                L5a:
                    boolean r5 = android.text.TextUtils.isEmpty(r3)
                    if (r5 != 0) goto L99
                    boolean r5 = com.aimi.android.common.auth.b.K()
                    if (r5 == 0) goto L99
                    java.lang.String r5 = com.aimi.android.common.auth.b.g()
                    boolean r3 = com.xunmeng.pinduoduo.aop_defensor.l.R(r5, r3)
                    if (r3 != 0) goto L99
                    int r3 = com.xunmeng.pinduoduo.login.util.a.p()
                    boolean r5 = android.text.TextUtils.isEmpty(r0)
                    if (r5 != 0) goto L8b
                    java.lang.Object[] r3 = new java.lang.Object[r8]
                    r3[r2] = r0
                    java.lang.String r5 = "\u0005\u00073Pc\u0005\u0007%s"
                    com.xunmeng.core.log.Logger.logI(r1, r5, r4, r3)
                    int r0 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(r0)
                    int r3 = com.xunmeng.pinduoduo.api_login.LoginInfo.getAppId(r0)
                L8b:
                    com.xunmeng.pinduoduo.api_login.b.a r0 = com.xunmeng.pinduoduo.api_login.b.a.a()
                    com.xunmeng.pinduoduo.api_login.interfaces.c r0 = r0.b()
                    r0.c(r2)
                    com.xunmeng.pinduoduo.login.util.a.o(r3)
                L99:
                    com.xunmeng.pinduoduo.login.c.d r0 = com.xunmeng.pinduoduo.login.c.d.this
                    java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
                    r0.u(r8)
                    com.xunmeng.pinduoduo.threadpool.ThreadPool r8 = com.xunmeng.pinduoduo.threadpool.ThreadPool.getInstance()
                    com.xunmeng.pinduoduo.threadpool.ThreadBiz r0 = com.xunmeng.pinduoduo.threadpool.ThreadBiz.Login
                    com.xunmeng.pinduoduo.login.c.d$1$1 r1 = new com.xunmeng.pinduoduo.login.c.d$1$1
                    r1.<init>()
                    java.lang.String r9 = "LoginPresenter#requestLogin"
                    r8.uiTask(r0, r9, r1)
                    boolean r8 = com.xunmeng.pinduoduo.login.a.a.T()
                    if (r8 == 0) goto Leb
                    org.json.JSONObject r8 = r3
                    java.lang.String r9 = "app_id"
                    java.lang.String r8 = r8.optString(r9)
                    java.lang.String r9 = "11"
                    boolean r8 = com.xunmeng.pinduoduo.aop_defensor.l.R(r9, r8)
                    if (r8 == 0) goto Leb
                    com.xunmeng.core.track.api.pmm.a r8 = com.xunmeng.core.track.ITracker.PMMReport()
                    com.xunmeng.core.track.api.pmm.params.ErrorReportParams$a r9 = new com.xunmeng.core.track.api.pmm.params.ErrorReportParams$a
                    r9.<init>()
                    r0 = 30019(0x7543, float:4.2066E-41)
                    com.xunmeng.core.track.api.pmm.params.ErrorReportParams$a r9 = r9.q(r0)
                    r0 = 62801(0xf551, float:8.8003E-41)
                    com.xunmeng.core.track.api.pmm.params.ErrorReportParams$a r9 = r9.o(r0)
                    java.lang.String r0 = "weibo login success"
                    com.xunmeng.core.track.api.pmm.params.ErrorReportParams$a r9 = r9.p(r0)
                    com.xunmeng.core.track.api.pmm.params.ErrorReportParams r9 = r9.F()
                    r8.errorReport(r9)
                Leb:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.login.c.d.AnonymousClass1.onResponseSuccess(int, java.lang.String):void");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073PD\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), httpError);
                d.this.i = false;
                if (d.this.f17047a != null && d.this.f17047a.isAdded() && httpError != null) {
                    if (isEmpty) {
                        d.this.z(2);
                    }
                    d.this.A(true);
                    long j2 = 0;
                    if (i == 409 && httpError.getError_code() == 1) {
                        j2 = 3000;
                    } else if (NetworkDowngradeManager.e().h()) {
                        j2 = 500;
                    }
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Login, "LoginPresenter#onResponseError", new Runnable() { // from class: com.xunmeng.pinduoduo.login.c.d.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            d.this.aP();
                        }
                    }, j2);
                    d.this.f17047a.onResponseError(httpError, jSONObject);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                PLog.i("Pdd.LoginPresenter", "requestLogin onFailure,Exception:%s", exc);
                d.this.i = false;
                if (d.this.f17047a != null && d.this.f17047a.isAdded()) {
                    if (isEmpty) {
                        d.this.z(3);
                    }
                    d.this.A(true);
                    long j2 = 0;
                    if (NetworkDowngradeManager.e().h()) {
                        j2 = 500;
                    }
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Login, "LoginPresenter#onFailure", new Runnable() { // from class: com.xunmeng.pinduoduo.login.c.d.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            d.this.aP();
                        }
                    }, j2);
                    d.this.f17047a.onFailure(exc);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073PC\u0005\u0007%s\u0005\u0007%s", "0", d.this.f17047a.requestTag(), exc);
                }
            }
        }).build().execute();
    }

    public void x() {
        if (this.bB && com.aimi.android.common.auth.b.K()) {
            this.bu = com.xunmeng.pinduoduo.login.util.a.p();
            Logger.logI("Pdd.LoginPresenter", "saveLastLoginAppId = " + this.bu, "0");
        }
    }

    public d() {
        String string = ImString.getString((int) R.string.app_login_wx);
        this.bU = string;
        String string2 = ImString.getString((int) R.string.app_login_qq);
        this.bV = string2;
        String string3 = ImString.getString((int) R.string.app_login_phone);
        this.bW = string3;
        String string4 = ImString.getString((int) R.string.app_login_wb);
        this.bX = string4;
        this.bY = Arrays.asList(string, string2, string3, string4);
        this.bZ = com.pushsdk.a.d;
        this.k = false;
        this.l = -1L;
        this.m = com.pushsdk.a.d;
        this.n = com.xunmeng.pinduoduo.login.h.c();
    }

    private void cg() {
        boolean z;
        boolean Q = com.xunmeng.pinduoduo.login.a.a.Q();
        boolean z2 = false;
        if (Q) {
            z = com.xunmeng.pinduoduo.login.a.a.R();
        } else {
            z = false;
        }
        if (Q && z) {
            z2 = true;
        }
        b = z2;
        Logger.logI("Pdd.LoginPresenter", "loginChannel: " + s() + ", supportWeiboLogin: " + Q + " loadedWeiboLogin:" + z, "0");
        if (Q && !z) {
            com.xunmeng.di_framework.a.c.c(com.xunmeng.di_framework.a.b.h().i("com.xunmeng.pinduoduo.login.sina_plugin.SinaLoginHandler").j(new com.xunmeng.di_framework.interfaces.a() { // from class: com.xunmeng.pinduoduo.login.c.d.12
                @Override // com.xunmeng.di_framework.interfaces.a
                public void c(Object obj, com.xunmeng.di_framework.info.b bVar) {
                    boolean z3;
                    Logger.logI("Pdd.LoginPresenter", "object:" + obj + ", loadInfo: " + obj, "0");
                    if (obj != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    d.b = z3;
                    MessageCenter.getInstance().send(new Message0("msg_weibo_plugin_loaded"));
                }
            }).h("com.xunmeng.pinduoduo.login.weibo").k(true).m(true).l(true).o());
        }
    }

    private String ci(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo a2 = com.xunmeng.pinduoduo.aop_defensor.d.a(packageManager, str, 64);
            String digest = MD5Utils.digest(a2.signatures[0].toCharsString().toLowerCase());
            String charSequence = a2.applicationInfo.loadLabel(packageManager).toString();
            return digest + ":" + charSequence;
        } catch (Exception unused) {
            return com.pushsdk.a.d;
        }
    }

    private void ck(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str)) {
            long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
            if (TextUtils.equals(this.be, str)) {
                HashMap<String, String> json2Map = JSONFormatUtils.json2Map(jSONObject);
                if (json2Map != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(json2Map, "fragment_hash", String.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(this)));
                    com.xunmeng.pinduoduo.aop_defensor.l.I(json2Map, "last_auth_time", String.valueOf(this.bf));
                    com.xunmeng.pinduoduo.aop_defensor.l.I(json2Map, "current_auth_time", String.valueOf(realLocalTimeV2));
                }
                aA(10042, "wx auth code repeat", json2Map);
            }
            this.be = str;
            this.bf = realLocalTimeV2;
        }
    }

    private void cn(final LoginInfo loginInfo, int i, String str, final boolean z) {
        String s = com.xunmeng.pinduoduo.login.a.a.s();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("login_app_id", loginInfo.loginType.app_id);
            jSONObject.put("original_error_code", i);
            jSONObject.put("original_error_msg", str);
        } catch (JSONException unused) {
        }
        String jSONObject2 = jSONObject.toString();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073UA\u0005\u0007%s\u0005\u0007%s", "0", s, jSONObject2);
        HttpCall.get().method("post").tag(this.f17047a.requestTag()).url(s).header(com.xunmeng.pinduoduo.login.a.a.g()).params(jSONObject2).requestTimeout(3000L).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.login.c.d.20
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i2, String str2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073OT\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i2), str2);
                if (z) {
                    return;
                }
                if (str2 != null) {
                    try {
                        JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(str2);
                        switch (a2.optInt(Consts.ERRPR_CODE)) {
                            case 54009:
                                d.this.ao(a2);
                                return;
                            case 54010:
                                d.this.ap(a2);
                                return;
                            case 76001:
                                d.this.aq(a2);
                                return;
                        }
                    } catch (JSONException unused2) {
                    }
                }
                d.this.T(loginInfo);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Pm\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i2), httpError);
                if (z) {
                    return;
                }
                d.this.T(loginInfo);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                Logger.logI("Pdd.LoginPresenter", "requestLoginReturnErr onFailure" + exc, "0");
                if (z) {
                    return;
                }
                d.this.T(loginInfo);
            }
        }).build().execute();
    }

    private void co(final String str) {
        aP();
        final Activity activity = this.f17047a.getActivity();
        if (!(activity instanceof FragmentActivity)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073V4", "0");
        } else if (com.xunmeng.pinduoduo.util.a.d(activity)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Vu", "0");
        } else {
            NewEventTrackerUtils.with(activity).append("page_el_sn", 1386979).impr().track();
            final FragmentActivity fragmentActivity = (FragmentActivity) activity;
            DialogHelper.showCustomContent(fragmentActivity, R.layout.pdd_res_0x7f0c02b5, new IDialog.OnCreateViewListener(this, activity, str, fragmentActivity) { // from class: com.xunmeng.pinduoduo.login.c.h

                /* renamed from: a  reason: collision with root package name */
                private final d f17081a;
                private final Activity b;
                private final String c;
                private final FragmentActivity d;

                @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
                public void onCreateView(IDialog iDialog, View view) {
                    this.f17081a.aU(this.b, this.c, this.d, iDialog, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17081a = this;
                    this.b = activity;
                    this.c = str;
                    this.d = fragmentActivity;
                }

                @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
                public void onCloseBtnClick(IDialog iDialog, View view) {
                    com.xunmeng.android_ui.dialog.f.a(this, iDialog, view);
                }
            }, null);
        }
    }

    private void cs(final String str, final String str2, String str3, String str4, final String str5, final String str6) {
        String q;
        cu();
        final JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str2)) {
            q = com.xunmeng.pinduoduo.login.a.a.J();
            try {
                jSONObject.put("login_app_id", LoginInfo.LoginType.Phone.app_id);
                jSONObject.put("mobile_id", str2);
                jSONObject.put("mobile_type", 2);
                jSONObject.put("digits", 6);
            } catch (JSONException e) {
                Logger.i("Pdd.LoginPresenter", e);
            }
        } else if (!TextUtils.isEmpty(this.bo)) {
            q = com.xunmeng.pinduoduo.login.a.a.p();
            try {
                jSONObject.put("device_id", MD5Utils.digest(com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.login.mvp.LoginPresenter")));
                jSONObject.put("fuzzy_mobile", this.bm);
            } catch (JSONException e2) {
                Logger.logI("Pdd.LoginPresenter", "requestSendSmsCode() JSONException:" + e2, "0");
            }
        } else {
            q = com.xunmeng.pinduoduo.login.a.a.q();
        }
        final String str7 = q;
        try {
            if (!TextUtils.isEmpty(this.bo)) {
                jSONObject.put("ticket", this.bo);
            } else {
                jSONObject.put("mobile", str);
            }
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("verify_code", str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("sign", str4);
            }
            String ay = ay();
            if (!TextUtils.isEmpty(ay)) {
                jSONObject.put("touchevent", ay);
            }
        } catch (JSONException e3) {
            PLog.logD("Pdd.LoginPresenter", e3.getMessage(), "0");
        }
        W(ImString.getString((int) R.string.app_login_sending), LoadingType.BLACK.name);
        if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
            try {
                jSONObject.put("country_id", str5);
                jSONObject.put("tel_code", str6);
            } catch (JSONException e4) {
                Logger.i("Pdd.LoginPresenter", e4);
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073W2\u0005\u0007%s\u0005\u0007%s", "0", str7, jSONObject);
        HttpCall.get().method("post").tag(this.f17047a.requestTag()).url(str7).header(com.xunmeng.pinduoduo.login.a.a.g()).params(jSONObject.toString()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.login.c.d.22
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: h */
            public JSONObject parseResponseString(String str8) throws Throwable {
                Logger.logI("Pdd.LoginPresenter", "requestSendSmsCode response: " + str8, "0");
                return (JSONObject) super.parseResponseString(str8);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: i */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                if (!d.this.f17047a.isAdded()) {
                    return;
                }
                d.this.aP();
                if (jSONObject2 != null && jSONObject2.length() > 0 && !TextUtils.isEmpty(jSONObject2.optString(Consts.ERRPR_CODE))) {
                    d.this.am(jSONObject2, str);
                    return;
                }
                d.this.ak(str, str2, str5, str6, System.currentTimeMillis());
                if (jSONObject2 != null) {
                    try {
                        jSONObject2.put("phone_number", str);
                    } catch (JSONException e5) {
                        Logger.i("Pdd.LoginPresenter", e5);
                    }
                }
                d.this.f17047a.onSendsmsCodeSuccess(jSONObject2);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (!d.this.f17047a.isAdded()) {
                    return;
                }
                d.this.aP();
                d.this.al();
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.ERROR_MSG, com.xunmeng.pinduoduo.aop_defensor.l.s(exc));
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "login_info", jSONObject.toString());
                d.this.aA(10041, "failed requestSendSmsCode ", hashMap);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (d.this.f17047a.isAdded() && httpError != null) {
                    d.this.aP();
                    d.this.av(httpError, new JSONObject(), str7);
                }
            }
        }).build().execute();
    }

    public void F() {
        j = aC();
        boolean h = AppUtils.h(PddActivityThread.getApplication(), "com.tencent.mobileqq");
        if (!h) {
            h = AppUtils.h(PddActivityThread.getApplication(), "com.tencent.qqlite");
            PLog.logI("Pdd.LoginPresenter", "qqlite installed: " + h, "0");
        }
        if (!h) {
            ToastUtil.showCustomToast(ImString.get(R.string.login_qq_not_install));
        } else if (this.f17047a.getActivity() == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Qg", "0");
        } else {
            bi = System.currentTimeMillis();
            if (com.xunmeng.pinduoduo.bridge.a.k()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Qh", "0");
                try {
                    Intent intent = new Intent();
                    intent.setAction("htj_qqauth").addFlags(268435456);
                    com.xunmeng.pinduoduo.sa.aop.b.a(this.f17047a.getActivity(), intent, "com.xunmeng.pinduoduo.login.c.b_3#c");
                } catch (Exception e) {
                    Activity activity = this.f17047a.getActivity();
                    ActivityToastUtil.showActivityToast(activity, "start activity failed, update htj:  " + e);
                }
            } else {
                com.xunmeng.pinduoduo.sa.aop.b.a(this.f17047a.getActivity(), new Intent(this.f17047a.getActivity(), QQAuthActivity.class), "com.xunmeng.pinduoduo.login.c.b_3#c");
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Qm", "0");
            }
            W(ImString.getString((int) R.string.app_login_start_login), LoadingType.BLACK.name);
        }
    }

    public void H() {
        j = aC();
        if (!AppUtils.l(this.f17047a.getActivity())) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "signature_code", AppUtils.k(this.f17047a.getActivity()));
            com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(46800).c(NewBaseApplication.getContext()).f("login wx signature error").g(hashMap).l();
        }
        IWXAPI createWXAPI = WXAPIFactory.createWXAPI(com.xunmeng.pinduoduo.bridge.a.b(new ContextWrapper(NewBaseApplication.getContext())), com.xunmeng.pinduoduo.j.a.a().b(), true);
        createWXAPI.setLogImpl(new b());
        try {
            if (!createWXAPI.isWXAppInstalled()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073QR", "0");
                if (com.xunmeng.pinduoduo.login.a.a.at() && Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    ThreadPool.getInstance().uiTask(ThreadBiz.Login, "LoginPresenter#loginByWx", new Runnable(this) { // from class: com.xunmeng.pinduoduo.login.c.e

                        /* renamed from: a  reason: collision with root package name */
                        private final d f17078a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f17078a.aY();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f17078a = this;
                        }
                    });
                } else {
                    ActivityToastUtil.showActivityToast(this.f17047a.getActivity(), ImString.getString((int) R.string.app_base_wx_not_installed));
                }
                ce();
                return;
            }
            createWXAPI.registerApp(com.xunmeng.pinduoduo.j.a.a().b());
            SendAuth.Req req = new SendAuth.Req();
            req.scope = "snsapi_userinfo";
            req.state = String.valueOf(System.currentTimeMillis());
            bh = System.currentTimeMillis();
            boolean sendReq = createWXAPI.sendReq(req);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073QV\u0005\u0007%s", "0", Boolean.valueOf(sendReq));
            this.bz = false;
            J(0, sendReq);
            W(ImString.getString((int) R.string.app_login_start_login), LoadingType.BLACK.name);
        } catch (Exception e) {
            Logger.e("Pdd.LoginPresenter", e);
            co(null);
            com.xunmeng.pinduoduo.apm.crash.core.a.l().x(e);
        }
    }

    public void L() {
        j = aC();
        if (!M(this.f17047a.getContext())) {
            ActivityToastUtil.showActivityToast(this.f17047a.getActivity(), ImString.getString((int) R.string.app_login_did_not_detect_weibo));
            return;
        }
        Router.build("SinaAuthActivity").go(this.f17047a.getActivity());
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073So", "0");
        W(ImString.getString((int) R.string.app_login_start_login), LoadingType.BLACK.name);
    }

    public void O() {
        RouterService.getInstance().go(this.f17047a.getActivity(), com.xunmeng.pinduoduo.login.a.a.j(), null);
    }

    public void P(View view) {
        ForwardProps forwardProps;
        Bundle e;
        Q(view);
        Bundle n = com.xunmeng.pinduoduo.aop_defensor.j.n(this.f17047a.getActivity().getIntent());
        this.bt = n;
        if (n != null && n.containsKey(BaseFragment.EXTRA_ACTION)) {
            ILoginAction iLoginAction = (ILoginAction) n.getParcelable(BaseFragment.EXTRA_ACTION);
            this.bc = iLoginAction;
            if ((iLoginAction instanceof ResultAction) && (e = ((ResultAction) iLoginAction).e()) != null) {
                this.bg = e.getInt("login_channel", this.bg);
            }
        }
        if (n != null && n.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) n.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            String props = forwardProps.getProps();
            PLog.logI("Pdd.LoginPresenter", "parseBundle " + props, "0");
            if (1 == com.xunmeng.pinduoduo.login.entity.b.i(forwardProps.getUrl())) {
                this.e = true;
            }
            boolean z = false;
            if (1 == com.xunmeng.pinduoduo.login.entity.b.l(forwardProps.getUrl(), "back_to_previous_page_when_finish_login", 0)) {
                z = true;
            }
            this.f = z;
            if (!TextUtils.isEmpty(props)) {
                try {
                    int optInt = com.xunmeng.pinduoduo.aop_defensor.k.a(props).optInt("login_channel", -1);
                    this.bg = optInt;
                    if (optInt != -1 && optInt != 1) {
                        com.xunmeng.pinduoduo.login.util.a.d(optInt);
                    }
                } catch (JSONException e2) {
                    Logger.i("Pdd.LoginPresenter", e2);
                }
            } else if (!TextUtils.isEmpty(forwardProps.getUrl())) {
                this.bg = com.xunmeng.pinduoduo.login.entity.b.f(forwardProps.getUrl());
            }
        }
        if (this.bg == -1) {
            com.xunmeng.pinduoduo.login.util.a.e(-1);
            if (this.bg == 1) {
                this.bg = -1;
                com.xunmeng.pinduoduo.login.util.a.d(-1);
            }
        }
        cg();
    }

    public void T(LoginInfo loginInfo) {
        aP();
        if (com.xunmeng.pinduoduo.util.a.d(this.f17047a.getActivity())) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073UX", "0");
        } else if (loginInfo.loginType == LoginInfo.LoginType.WX && loginInfo.result == 2) {
            ch(ImString.getString((int) R.string.app_login_wx_ban_dialog_content_for_fail), ImString.getString((int) R.string.app_login_wx_ban_dialog_confirm), 3159399);
        } else {
            ActivityToastUtil.showActivityToast(this.f17047a.getActivity(), ImString.getString((int) R.string.app_login_login_request_fail_toast_text_60109));
        }
    }

    /* renamed from: X */
    public void aP() {
        ThreadPool.getInstance().uiTask(ThreadBiz.Login, "LoginPresenter#hideLoading", new Runnable(this) { // from class: com.xunmeng.pinduoduo.login.c.j

            /* renamed from: a  reason: collision with root package name */
            private final d f17083a;

            @Override // java.lang.Runnable
            public void run() {
                this.f17083a.aS();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17083a = this;
            }
        });
    }

    public void Z(Boolean bool) {
        if (p.g(bool)) {
            this.bJ = System.currentTimeMillis();
            this.bK = -1L;
            int[] iArr = this.bL;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            this.bM.clear();
            this.bM.add(Long.valueOf(this.bJ));
            return;
        }
        this.bK = System.currentTimeMillis();
    }

    public void aA(int i, String str, Map<String, String> map) {
        com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(i).c(NewBaseApplication.getContext()).g(map).f(str).l();
    }

    public void aE() {
        long j2;
        a.b a2;
        com.xunmeng.pinduoduo.login.entity.a u = com.xunmeng.pinduoduo.login.util.a.u();
        if (u != null && (a2 = u.a()) != null) {
            j2 = a2.a();
        } else {
            j2 = 0;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("timestamp", Long.valueOf(j2));
        HttpCall.get().method("POST").params(String.valueOf(jsonObject)).tag(this.f17047a.requestTag()).url(com.xunmeng.pinduoduo.login.a.a.E()).header(com.xunmeng.pinduoduo.login.a.a.g()).callback(new CMTCallback<com.xunmeng.pinduoduo.login.entity.a>() { // from class: com.xunmeng.pinduoduo.login.c.d.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.login.entity.a aVar) {
                if (aVar != null) {
                    com.xunmeng.pinduoduo.login.util.a.t(aVar);
                    if (com.xunmeng.pinduoduo.login.a.a.ao() && d.this.f17047a != null) {
                        d.this.f17047a.a(aVar);
                    }
                    if (!aVar.c()) {
                        Logger.logI("Pdd.LoginPresenter", "sendCountryTelCodeService fail,error_code:" + aVar.b() + " error_msg" + aVar.d(), "0");
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                Logger.logI("Pdd.LoginPresenter", "sendCountryTelCodeService Error,httpError:" + httpError, "0");
            }
        }).build().execute();
    }

    public void aF() {
        HttpCall.get().method("POST").tag(this.f17047a.requestTag()).url(com.xunmeng.pinduoduo.login.a.a.F()).header(com.xunmeng.pinduoduo.login.a.a.g()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.login.c.d.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (jSONObject == null) {
                    d.this.f17047a.onLoadSwitchAccountInfo(null);
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073P2\u0005\u0007%s", "0", jSONObject);
                JSONObject optJSONObject = jSONObject.optJSONObject("result");
                if (optJSONObject == null) {
                    d.this.f17047a.onLoadSwitchAccountInfo(null);
                    return;
                }
                d.this.m = optJSONObject.optString("account_info");
                if (TextUtils.isEmpty(d.this.m)) {
                    d.this.f17047a.onLoadSwitchAccountInfo(null);
                } else {
                    d.this.f17047a.onLoadSwitchAccountInfo(JSONFormatUtils.toJson(com.xunmeng.pinduoduo.login.login_saved_account.c.d().f(d.this.m)));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                Logger.i("Pdd.LoginPresenter", "onFailure:%s", exc);
                d.this.f17047a.onLoadSwitchAccountInfo(null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073P3\u0005\u0007%s", "0", Integer.valueOf(i));
                d.this.f17047a.onLoadSwitchAccountInfo(null);
            }
        }).build().execute();
    }

    public void aG(SwitchAccountTabItem switchAccountTabItem) {
        j = aC();
        this.g = switchAccountTabItem;
        W(com.pushsdk.a.d, LoadingType.BLACK.name);
        HashMap<String, String> hashMap = new HashMap<>(3);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "ddid", switchAccountTabItem.getDdid());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "status", "0");
        if (!TextUtils.isEmpty(this.bZ)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "login_scene", this.bZ);
        }
        if (!TextUtils.isEmpty(this.ca)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "refer_page_sn", this.ca);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "remove_account", "false");
        String G = com.xunmeng.pinduoduo.login.a.a.G();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073YQ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", G, hashMap.toString(), switchAccountTabItem.getUid());
        HttpCall.get().method("POST").tag(this.f17047a.requestTag()).header(com.xunmeng.pinduoduo.login.a.a.g()).params(hashMap).url(G).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.login.c.d.5
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, final JSONObject jSONObject) {
                if (jSONObject == null) {
                    d.this.f17047a.onResponseError(new HttpError(), new JSONObject());
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073P1\u0005\u0007%s", "0", jSONObject);
                if (d.this.an(jSONObject.toString())) {
                    return;
                }
                d.this.u(true);
                com.xunmeng.pinduoduo.api_login.b.a.a().b().c(true);
                ThreadPool.getInstance().uiTask(ThreadBiz.Login, "LoginPresenter#switchAccount", new Runnable() { // from class: com.xunmeng.pinduoduo.login.c.d.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.xunmeng.pinduoduo.api_login.b.a.a().b().m(jSONObject);
                        d.this.f17047a.onResponseSuccess(jSONObject.toString());
                    }
                });
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                Logger.i("Pdd.LoginPresenter", "switchAccount onFailure:%s", exc);
                d.this.f17047a.onFailure(exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Pf\u0005\u0007%s", "0", Integer.valueOf(i));
                d.this.f17047a.onResponseError(httpError, new JSONObject());
            }
        }).build().execute();
    }

    public void aH(com.xunmeng.pinduoduo.api_login.entity.b bVar, String str) {
        j = aC();
        if (!TextUtils.isEmpty(bVar.e()) && !TextUtils.isEmpty(bVar.f())) {
            W(com.pushsdk.a.d, LoadingType.BLACK.name);
            HashMap<String, String> hashMap = new HashMap<>();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "target_account", bVar.k());
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, com.xunmeng.pinduoduo.login.a.a.c, str);
            String H = com.xunmeng.pinduoduo.login.a.a.H();
            if (!TextUtils.isEmpty(this.bZ)) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "login_scene", this.bZ);
            }
            if (!TextUtils.isEmpty(this.ca)) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "refer_page_sn", this.ca);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Z3\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", H, hashMap.toString(), bVar.e());
            HttpCall.get().method("POST").tag(this.f17047a.requestTag()).header(com.xunmeng.pinduoduo.login.a.a.g()).url(H).params(hashMap).callback(new AnonymousClass6(bVar)).build().execute();
            return;
        }
        aK(bVar);
    }

    public void aK(com.xunmeng.pinduoduo.api_login.entity.b bVar) {
        j = aC();
        int m = bVar.m();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Z4\u0005\u0007%s\u0005\u0007%s", "0", bVar.e(), Integer.valueOf(m));
        if (m == LoginInfo.LoginType.WX.app_id) {
            A(false);
            H();
        } else if (m == LoginInfo.LoginType.QQ.app_id) {
            F();
        } else if (m == LoginInfo.LoginType.Phone.app_id) {
            aP();
            if (!TextUtils.isEmpty(bVar.p())) {
                ah(bVar.r(), bVar.p());
            } else {
                aL(new Bundle());
            }
        } else {
            aL(new Bundle());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aV(Activity activity, IDialog iDialog, FragmentActivity fragmentActivity, View view) {
        com.xunmeng.pinduoduo.number.api.c fuzzyNumber;
        NewEventTrackerUtils.with(activity).append("page_el_sn", 1386979).click().track();
        iDialog.dismiss();
        if (fragmentActivity instanceof LoginActivity) {
            Fragment currentFragment = ((LoginActivity) activity).currentFragment();
            if ((currentFragment instanceof NewLoginFragment) || (currentFragment instanceof DirectLoginFragment)) {
                return;
            }
        }
        if ((activity instanceof LoginActivity) && (fuzzyNumber = ((PhoneNumberService) Router.build("PhoneNumberService").getModuleService(PhoneNumberService.class)).getFuzzyNumber(10001)) != null && fuzzyNumber.c && !TextUtils.isEmpty(fuzzyNumber.f18595a)) {
            ((LoginActivity) activity).t(false);
        } else {
            N();
        }
    }

    public void ab(Boolean bool, String str, EditText editText) {
        cq(str, editText);
        if (p.g(bool)) {
            this.bC = System.currentTimeMillis();
            this.bD = -1L;
            int[] iArr = this.bE;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            this.bF.clear();
            this.bF.add(Long.valueOf(this.bC));
            return;
        }
        this.bD = System.currentTimeMillis();
    }

    public void ag(String str, int i) {
        j = aC();
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - this.bP;
        if (com.xunmeng.pinduoduo.login.a.a.M()) {
            HashMap hashMap = new HashMap();
            if (str != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "phone_number", com.xunmeng.pinduoduo.basekit.commonutil.a.a(com.xunmeng.pinduoduo.secure_interface.d.a().e(str.getBytes(com.xunmeng.pinduoduo.login.a.a.b), com.xunmeng.pinduoduo.secure_interface.d.a().y(1).getBytes(com.xunmeng.pinduoduo.login.a.a.b))));
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "android_id", com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.login.mvp.LoginPresenter"));
            com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(5).c(NewBaseApplication.getContext()).f("phone login sendYzm").g(hashMap).l();
        }
        if (j2 > 2000 || j2 < 0) {
            this.bP = currentTimeMillis;
            if (!TextUtils.isEmpty(this.bn)) {
                str = this.bn;
            }
            if (TextUtils.isEmpty(this.bo) && !aj(str)) {
                ActivityToastUtil.showActivityToast(this.f17047a.getActivity(), ImString.get(R.string.app_login_phone_input_error));
                return;
            }
            if (i != 0) {
                NewEventTrackerUtils.with(this.f17047a.getActivity()).pageElSn(i).append("pdd_id", com.xunmeng.pinduoduo.basekit.a.b.b().e()).click().track();
            }
            if (ct(str, com.pushsdk.a.d, com.pushsdk.a.d, com.pushsdk.a.d, 1)) {
                return;
            }
            cs(str, com.pushsdk.a.d, null, null, com.pushsdk.a.d, com.pushsdk.a.d);
        }
    }

    public void ah(String str, String str2) {
        j = aC();
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - this.bP;
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "phone_number", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mobile_id", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "android_id", com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.login.mvp.LoginPresenter"));
        com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(5).c(NewBaseApplication.getContext()).f("phone login sendYzm by mobile id").g(hashMap).l();
        if (j2 > 2000 || j2 < 0) {
            this.bP = currentTimeMillis;
            if (ct(com.pushsdk.a.d, str2, com.pushsdk.a.d, com.pushsdk.a.d, 3)) {
                return;
            }
            cs(str, str2, null, null, com.pushsdk.a.d, com.pushsdk.a.d);
        }
    }

    public void ai(String str, String str2, String str3, int i) {
        j = aC();
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - this.bP;
        if (com.xunmeng.pinduoduo.login.a.a.M()) {
            HashMap hashMap = new HashMap();
            if (str3 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "phone_number", com.xunmeng.pinduoduo.basekit.commonutil.a.a(com.xunmeng.pinduoduo.secure_interface.d.a().e(str3.getBytes(com.xunmeng.pinduoduo.login.a.a.b), com.xunmeng.pinduoduo.secure_interface.d.a().y(1).getBytes(com.xunmeng.pinduoduo.login.a.a.b))));
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "android_id", com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.login.mvp.LoginPresenter"));
            com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(5).c(NewBaseApplication.getContext()).f("phone login sendYzm").g(hashMap).l();
        }
        if (j2 > 2000 || j2 < 0) {
            this.bP = currentTimeMillis;
            if (i != 0) {
                NewEventTrackerUtils.with(this.f17047a.getActivity()).pageElSn(i).append("pdd_id", com.xunmeng.pinduoduo.basekit.a.b.b().e()).click().track();
            }
            if (ct(str3, com.pushsdk.a.d, str, str2, 2)) {
                return;
            }
            cs(str3, com.pushsdk.a.d, null, null, str, str2);
        }
    }

    public void al() {
        if (NetworkDowngradeManager.e().h()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Jt", "0");
        } else {
            ActivityToastUtil.showActivityToast(this.f17047a.getActivity(), ImString.getString((int) R.string.app_base_net_has_problem_check_net));
        }
    }

    public void at() {
        String string;
        if (AbTest.instance().isFlowControl("ab_login_new_handle_failure_text_6150", true)) {
            string = ImString.getString((int) R.string.app_login_network_not_stable);
        } else {
            string = ImString.getString((int) R.string.app_login_login_request_fail_toast_text);
        }
        ActivityToastUtil.showActivityToast(this.f17047a.getActivity(), string);
    }

    public void u(Boolean bool) {
        this.bd = p.g(bool);
    }

    public void v(JSONObject jSONObject, int i) {
        boolean z;
        String h = com.xunmeng.pinduoduo.login.a.a.h();
        if (i != 3) {
            z = true;
        } else {
            z = false;
        }
        if (z && cc(i)) {
            h = this.bp;
        }
        if (!TextUtils.isEmpty(this.bn)) {
            try {
                jSONObject.put("mobile", this.bn);
            } catch (JSONException e) {
                Logger.i("Pdd.LoginPresenter", e);
            }
        }
        if (this.aZ) {
            try {
                jSONObject.put("support_enhance_type", 1);
            } catch (JSONException e2) {
                Logger.e("Pdd.LoginPresenter", e2);
            }
        }
        if (z && !TextUtils.isEmpty(this.bo)) {
            h = com.xunmeng.pinduoduo.login.a.a.o();
            jSONObject.remove("mobile");
            jSONObject.remove("app_id");
            try {
                jSONObject.put("device_id", MD5Utils.digest(com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.login.mvp.LoginPresenter")));
                jSONObject.put("fuzzy_mobile", this.bm);
                jSONObject.put("ticket", this.bo);
            } catch (JSONException unused) {
            }
        }
        w(jSONObject, h);
    }

    public void y(String str) {
        String str2;
        int i;
        if (com.xunmeng.pinduoduo.login.a.a.an()) {
            try {
                str2 = com.xunmeng.pinduoduo.aop_defensor.k.a(str).optString(Consts.ERRPR_CODE);
            } catch (JSONException e) {
                Logger.e("Pdd.LoginPresenter", e);
                str2 = com.pushsdk.a.d;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "54015")) {
                return;
            }
        }
        if (this.bB && com.aimi.android.common.auth.b.K() && (i = this.bu) != 0) {
            com.xunmeng.pinduoduo.login.util.a.o(i);
        }
    }

    public void B(boolean z) {
        this.by = z;
    }

    public void Q(View view) {
        this.ba = view;
    }

    public void V(boolean z) {
        this.bs = z;
    }

    public void aI(com.xunmeng.pinduoduo.arch.foundation.a.e<Boolean> eVar) {
        this.cb = eVar;
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    public void detachView(boolean z) {
    }

    public void aa(String str, EditText editText) {
        cq(str, editText);
    }

    public boolean I() {
        return this.bq;
    }

    public String aC() {
        return this.bZ;
    }

    public Bundle p() {
        return this.bt;
    }

    public String q() {
        return this.bo;
    }

    public ILoginAction r() {
        return this.bc;
    }

    public int s() {
        return this.bg;
    }

    public boolean t() {
        return this.bd;
    }
}
