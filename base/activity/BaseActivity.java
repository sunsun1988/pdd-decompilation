package com.xunmeng.pinduoduo.base.activity;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.interfaces.f;
import com.aimi.android.hybrid.module.AMNotification;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.ETitanAppEventType;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.di_framework.interfaces.IRedirectToHome;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_login.interfaces.ILoginAction;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.base.activity.b;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.basekit.util.n;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.basekit.util.s;
import com.xunmeng.pinduoduo.e.i;
import com.xunmeng.pinduoduo.entity.GlobalEntity;
import com.xunmeng.pinduoduo.interfaces.e;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.MainIdleTask;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.am;
import com.xunmeng.pinduoduo.util.page_time.g;
import com.xunmeng.router.Router;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class BaseActivity extends BaseFragmentActivity implements com.aimi.android.common.interfaces.c, f, e {
    private static MainIdleTask C;
    private static final boolean G;
    static int ab;
    private static boolean q;
    protected View L;
    protected String P;
    protected boolean T;
    protected MessageReceiver Y;
    protected View Z;
    private com.xunmeng.pinduoduo.router.k.b s;
    private com.xunmeng.pinduoduo.base.fragment.a t;
    private static AtomicBoolean v = new AtomicBoolean(false);
    private static String w = null;
    private static int D = 0;
    protected int M = -1;

    /* renamed from: a  reason: collision with root package name */
    private boolean f8662a = false;
    protected boolean N = false;
    public List<Object> O = new ArrayList();
    protected PageStack Q = new PageStack();
    protected final List<String> R = new ArrayList();
    protected int S = l.q(this);
    private List<WeakReference<com.xunmeng.pinduoduo.interfaces.d>> r = new ArrayList();
    private boolean u = false;
    public Map<String, String> U = new HashMap();
    private Boolean x = null;
    private Boolean y = null;
    private Boolean z = null;
    private Boolean A = null;
    private long B = 0;
    private boolean E = false;
    protected MessageReceiver V = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.base.activity.BaseActivity.1
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            BaseActivity.this.onReceive(message0);
        }
    };
    protected MessageReceiver W = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.base.activity.BaseActivity.2
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            BaseActivity.this.onLoginRequest(message0);
        }
    };
    protected MessageReceiver X = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.base.activity.BaseActivity.3
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            BaseActivity.this.onRiskControlHit(message0);
        }
    };
    private boolean F = false;
    @Deprecated
    protected MessageReceiver aa = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.base.activity.BaseActivity.7
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
        }
    };
    boolean ac = false;

    protected boolean enableGlobalNotification(GlobalEntity globalEntity) {
        boolean z;
        if (globalEntity != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this.Z == null) {
                this.Z = getWindow().getDecorView();
            }
            View view = this.Z;
            if (!(view instanceof FrameLayout) || (view instanceof ScrollView)) {
                return false;
            }
            if (this.am instanceof com.xunmeng.pinduoduo.chat.api.c.b) {
                return ((com.xunmeng.pinduoduo.chat.api.c.b) this.am).a(globalEntity);
            }
        }
        return z;
    }

    static {
        boolean z;
        if (!i.a("ab_activity_opt_check_background_activity_68700", false) && com.aimi.android.common.build.a.Y()) {
            z = false;
        } else {
            z = true;
        }
        G = z;
        ab = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealWithResult(JSONObject jSONObject, String str) {
        v.compareAndSet(true, false);
        if (jSONObject != null) {
            try {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072KX\u0005\u0007%s", "0", jSONObject.toString());
                String optString = jSONObject.optString("is_success");
                String optString2 = jSONObject.optString("verify_auth_token");
                com.xunmeng.pinduoduo.net_adapter.hera.specialcode.riskcontrol.b.a().verifyAuthTokenDone("1".equals(optString), optString2);
                sendCaptchaAuthVerifyRes("1".equals(optString), optString2);
            } catch (Exception e) {
                com.xunmeng.pinduoduo.net_adapter.hera.specialcode.riskcontrol.b.a().verifyAuthTokenDone(false, str);
                Logger.logE("Pdd.BaseActivity", "onRiskControlHit:" + l.s(e), "0");
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ly", "0");
            com.xunmeng.pinduoduo.net_adapter.hera.specialcode.riskcontrol.b.a().verifyAuthTokenDone(false, str);
        }
        Message0 message0 = new Message0("open_popup_for_54001");
        message0.put("open54001Popup", false);
        MessageCenter.getInstance().send(message0);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072LA", "0");
    }

    private void ensureAntConnectReceiver() {
        if (this.Y == null) {
            this.Y = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.base.activity.BaseActivity.4
                @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
                public void onReceive(Message0 message0) {
                    char c;
                    String str = message0.name;
                    if (l.i(str) == 1466703698 && l.R(str, "ANT_ONLINE_STATE_CHANGED")) {
                        c = 0;
                    } else {
                        c = 65535;
                    }
                    if (c == 0 && message0.payload.optBoolean("online")) {
                        BaseActivity.this.reportInvoke();
                    }
                }
            };
        }
    }

    private void fallbackLineSpacing() {
        if (Build.VERSION.SDK_INT >= 28) {
            if (w == null) {
                w = i.b("ab_app_base_activity_fallback_line_spacing_6630", "false");
            }
            if (TextUtils.equals(w, "true") && !TextUtils.equals("MainFrameActivity", getClass().getSimpleName())) {
                getTheme().applyStyle(R.style.pdd_res_0x7f110213, false);
            }
        }
    }

    private void finishSwitchFirstForeground() {
        if (D == 2) {
            Looper.myQueue().removeIdleHandler(C);
            C = null;
        }
        setSwitchForegroundStatusFinish();
    }

    private boolean getAbEnableFinishRepeatedly() {
        if (this.A == null) {
            this.A = Boolean.valueOf(AbTest.isTrue("ab_enable_finish_repeatedly_6870", false));
        }
        return p.g(this.A);
    }

    private boolean getAbFinishInThread() {
        if (this.x == null) {
            this.x = Boolean.valueOf(AbTest.isTrue("ab_finish_in_thread_6870", false));
        }
        return p.g(this.x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getAbTrackAnrFinish() {
        if (this.z == null) {
            this.z = Boolean.valueOf(AbTest.isTrue("ab_track_anr_finish_6870", false));
        }
        return p.g(this.z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getAbTrackFinishCost() {
        if (this.y == null) {
            this.y = Boolean.valueOf(AbTest.isTrue("ab_track_finish_cost_6870", false));
        }
        return p.g(this.y);
    }

    private MainIdleTask getFirstSwitchForegroundIdle() {
        if (C == null) {
            C = new MainIdleTask(ThreadBiz.PddUI, "BaseActivity#getFirstSwitchForegroundIdle") { // from class: com.xunmeng.pinduoduo.base.activity.BaseActivity.5
                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    BaseActivity.this.switchForeground();
                    BaseActivity.this.setSwitchForegroundStatusFinish();
                    MainIdleTask unused = BaseActivity.C = null;
                    return false;
                }
            };
        }
        return C;
    }

    private static boolean isAppBackground(Context context) {
        boolean a2;
        if (G) {
            a2 = com.xunmeng.pinduoduo.app_status.c.a();
        } else {
            a2 = AppUtils.a(context);
        }
        return !a2;
    }

    private void popupFailed(String str) {
        if (v.compareAndSet(true, false)) {
            com.xunmeng.pinduoduo.net_adapter.hera.specialcode.riskcontrol.b.a().verifyAuthTokenDone(false, str);
            sendCaptchaAuthVerifyRes(false, str);
            Message0 message0 = new Message0("open_popup_for_54001");
            message0.put("open54001Popup", false);
            MessageCenter.getInstance().send(message0);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072LA", "0");
        }
    }

    private void reportAntOnlineState() {
        if (D == 3 && !DateUtil.isSameDay(p.c(TimeStamp.getRealLocalTime()), readLastActivityStartedTime(this, -1L))) {
            if (com.xunmeng.basiccomponent.titan.i.aa()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072HC", "0");
                if (com.xunmeng.pinduoduo.market_activity_service.a.a()) {
                    reportInvoke();
                    return;
                }
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072I3", "0");
            ensureAntConnectReceiver();
            MessageCenter.getInstance().register(this.Y, "ANT_ONLINE_STATE_CHANGED");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportInvoke() {
        if (!this.F) {
            sendInvokeTask("activity_started:true");
            writeLastActivityStartedTime(this, p.c(TimeStamp.getRealLocalTime()));
            this.F = true;
        }
    }

    private void resetToHome(Bundle bundle) {
        String str;
        Serializable serializable = bundle.getSerializable("KEY_STATE_PROP");
        StringBuilder sb = new StringBuilder();
        sb.append("resetToHome=");
        boolean z = serializable instanceof ForwardProps;
        sb.append(z);
        PLog.logI("Pdd.BaseActivity", "save %s", "0", sb.toString());
        Object[] objArr = new Object[1];
        if (serializable != null) {
            str = serializable.toString();
        } else {
            str = "resetToHome propsObj is null";
        }
        objArr[0] = str;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072HA\u0005\u0007%s", "0", objArr);
        if (z) {
            ForwardProps forwardProps = (ForwardProps) serializable;
            String type = forwardProps.getType();
            if (!TextUtils.isEmpty(type) && type != null) {
                ((IRedirectToHome) Router.build("redirect_to_home").getModuleService(IRedirectToHome.class)).enableRedirectToHome(bundle, type, forwardProps, this);
            }
        }
    }

    private void sendCaptchaAuthVerifyRes(boolean z, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_success", z);
            jSONObject.put("VerifyAuthToken", str);
            AMNotification.get().broadcast(BotMessageConstants.CAPTCHA_AUTH_VERIFY_RES, jSONObject);
        } catch (Exception e) {
            Logger.logE("Pdd.BaseActivity", "sendCaptchaAuthVerifyRes=" + l.s(e), "0");
        }
    }

    private void setAndroidStatusBarDarkMode(boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            int systemUiVisibility = getWindow().getDecorView().getSystemUiVisibility();
            if (z) {
                getWindow().getDecorView().setSystemUiVisibility(systemUiVisibility | 1024 | 8192);
                this.u = true;
                return;
            }
            getWindow().getDecorView().setSystemUiVisibility((systemUiVisibility & (-8193)) | 1024);
            this.u = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSwitchForegroundStatusFinish() {
        if (D != 3) {
            D = 3;
            reportAntOnlineState();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchForeground() {
        if (!q) {
            q = true;
            Logger.logI("performance", "应用切换到前台了\t" + getClass().getSimpleName() + "\t" + l.q(this), "0");
            Message0 message0 = new Message0(BotMessageConstants.APP_FOREGROUND_CHANGED);
            message0.put("state", Boolean.valueOf(q));
            MessageCenter.getInstance().send(message0, true);
            com.xunmeng.pinduoduo.glide.b.a().e();
        }
    }

    public static void writeLastActivityStartedTime(Context context, long j) {
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072IL", "0");
            d.a().putLong("last_time", j);
        } catch (Exception e) {
            Logger.e("Pdd.BaseActivity", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean abPageStackRestore() {
        return l.S("true", i.b("ab_router_check_history_6730", com.pushsdk.a.d));
    }

    @Override // com.xunmeng.pinduoduo.interfaces.e
    public void addActivityConfigListener(com.xunmeng.pinduoduo.interfaces.d dVar) {
        if (dVar == null) {
            return;
        }
        Iterator V = l.V(this.r);
        while (V.hasNext()) {
            WeakReference weakReference = (WeakReference) V.next();
            if (weakReference != null && dVar == ((com.xunmeng.pinduoduo.interfaces.d) weakReference.get())) {
                return;
            }
        }
        this.r.add(new WeakReference<>(dVar));
    }

    public void changeStatusBarColor(int i, boolean z) {
        if (Build.VERSION.SDK_INT >= 21) {
            com.xunmeng.pinduoduo.app_base_activity.a.a.b(getWindow(), i);
            if (isSuitForDarkMode()) {
                setStatusBarDarkMode(z);
            }
        }
    }

    public void closeOpenJumpWindow() {
        com.xunmeng.pinduoduo.router.k.b bVar = this.s;
        if (bVar != null) {
            bVar.b();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        if (ab > 0 && getAbFinishInThread()) {
            final boolean abEnableFinishRepeatedly = getAbEnableFinishRepeatedly();
            if (!abEnableFinishRepeatedly && this.ac) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Om", "0");
                return;
            }
            this.ac = true;
            com.xunmeng.pinduoduo.app_base_activity.a.b.b("Pdd.PageStackRecord", "BaseActivity finish时标记pageStack.finished = true hash: " + this.Q.getPageHash());
            final long currentTimeMillis = System.currentTimeMillis();
            final boolean[] zArr = new boolean[1];
            if (this.B == 0) {
                this.B = com.xunmeng.pinduoduo.base.track.a.c();
            }
            try {
                ThreadPool.getInstance().delayTask(ThreadBiz.HX, "Pdd.BaseActivity#finish", new Callable<Object>() { // from class: com.xunmeng.pinduoduo.base.activity.BaseActivity.8
                    @Override // java.util.concurrent.Callable
                    public Object call() {
                        BaseActivity.this.finishAndMark();
                        BaseActivity.this.ac = false;
                        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                        if (BaseActivity.this.getAbTrackFinishCost()) {
                            com.xunmeng.pinduoduo.base.track.a.a(currentTimeMillis2, abEnableFinishRepeatedly, zArr[0]);
                        }
                        if (zArr[0] && BaseActivity.this.getAbTrackAnrFinish()) {
                            com.xunmeng.pinduoduo.base.track.a.d(BaseActivity.this.B, abEnableFinishRepeatedly, currentTimeMillis2);
                            return null;
                        }
                        return null;
                    }
                }, 0L).get(this.B, TimeUnit.MILLISECONDS);
            } catch (Exception e) {
                Logger.e("Pdd.BaseActivity", "finish in thread.", e);
                zArr[0] = true;
                if (getAbTrackAnrFinish()) {
                    com.xunmeng.pinduoduo.base.track.a.b(this.B, abEnableFinishRepeatedly, e);
                }
            }
        } else {
            finishAndMark();
        }
        ab++;
    }

    public boolean isMatex(String str) {
        if (!l.S("huawei", Build.MANUFACTURER)) {
            return false;
        }
        PackageManager packageManager = getPackageManager();
        if (AbTest.instance().isFlowControl("ab_base_activity_hw_foldable_device", true) && packageManager != null && packageManager.hasSystemFeature("com.huawei.hardware.sensor.posture")) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("ui.hw_foldable_model", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(y)) {
            Iterator V = l.V(JSONFormatUtils.fromJson2List(y, String.class));
            while (V.hasNext()) {
                if (str.startsWith((String) V.next())) {
                    return true;
                }
            }
            return false;
        } else if (!str.startsWith("TAN") && !str.startsWith("RLI")) {
            return false;
        } else {
            return true;
        }
    }

    public boolean isMatexMulti() {
        if ((Build.VERSION.SDK_INT >= 24 && com.xunmeng.pinduoduo.app_base_activity.a.a.c(this)) || !isMatex(Build.MODEL) || ScreenUtil.getDisplayWidth() == ScreenUtil.getDisplayWidth(this)) {
            return false;
        }
        return true;
    }

    public boolean isSuitForDarkMode() {
        if (Build.VERSION.SDK_INT < 21) {
            return false;
        }
        if (Build.MODEL.startsWith("ZUK")) {
            if (Build.VERSION.SDK_INT < 26) {
                return false;
            }
            return true;
        } else if (Build.VERSION.SDK_INT < 23 && !com.xunmeng.pinduoduo.basekit.util.i.f8802a && !n.f8803a) {
            return false;
        } else {
            return true;
        }
    }

    protected void onLoginRequest(Message0 message0) {
        if (l.R(BotMessageConstants.LOGIN_REQUEST, message0.name) && !message0.payload.optBoolean("consumed", false)) {
            ILoginAction iLoginAction = (ILoginAction) message0.payload.opt(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION);
            Logger.logD("Pdd.BaseActivity", "action: " + iLoginAction, "0");
            try {
                com.xunmeng.pinduoduo.api_login.b.a.a().b().g(this, iLoginAction);
            } catch (Exception e) {
                Logger.logE("Pdd.BaseActivity", Log.getStackTraceString(e), "0");
            }
            message0.put("consumed", true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean onPddOpenJumpWindowBackPressed() {
        com.xunmeng.pinduoduo.router.k.b bVar = this.s;
        if (bVar != null && bVar.o(this)) {
            return true;
        }
        return false;
    }

    public void onReceive(Message0 message0) {
        JSONObject jSONObject;
        if (l.R(BotMessageConstants.PAGE_REMOVE_MESSAGE, message0.name) && (jSONObject = message0.payload) != null && jSONObject.optInt("page_hash") == this.S) {
            try {
                finish();
                overridePendingTransition(0, 0);
            } catch (Throwable th) {
                Logger.w("Pdd.BaseActivity", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        ForwardProps forwardProps;
        if (!com.aimi.android.common.util.p.f1125a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Id\u0005\u0007%s\u0005\u0007%s", "0", toString(), Integer.valueOf(this.S));
            Fragment currentFragment = currentFragment();
            if ((currentFragment instanceof BaseFragment) && (forwardProps = ((BaseFragment) currentFragment).getForwardProps()) != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ie\u0005\u0007%s\u0005\u0007%s", "0", forwardProps.getUrl(), forwardProps.getType());
            }
        }
        super.onResume();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072IJ\u0005\u0007%s\u0005\u0007%s", "0", toString(), Integer.valueOf(this.S));
        this.f8662a = true;
        com.aimi.android.common.stat.c.d().j();
        if (ao) {
            ao = false;
            com.aimi.android.common.f.a.a(getApplicationContext());
            MessageCenter.getInstance().send(new Message0(BotMessageConstants.APP_RETURN_FROM_BACKGROUND), true);
            if (com.xunmeng.pinduoduo.market_activity_service.a.a()) {
                k.a().u();
            }
            com.xunmeng.pinduoduo.router.k.b bVar = this.s;
            if (bVar != null) {
                bVar.i(true);
            }
        } else {
            com.xunmeng.pinduoduo.router.k.b bVar2 = this.s;
            if (bVar2 != null) {
                bVar2.i(false);
            }
        }
        com.xunmeng.pinduoduo.router.k.b bVar3 = this.s;
        if (bVar3 != null) {
            bVar3.k();
        }
    }

    protected void onRiskControlHit(Message0 message0) {
        if (l.R(BotMessageConstants.RISK_CONTROL_VERIFY_AUTH_TOKEN, message0.name) && !message0.payload.optBoolean("consumed", false)) {
            final String optString = message0.payload.optString("verify_auth_token");
            Logger.logI("Pdd.BaseActivity", "risk control hit, verifyAuthToken is : " + optString + "\t isShowingRiskControl:" + v.get(), "0");
            if (!TextUtils.isEmpty(optString) && v.compareAndSet(false, true)) {
                Message0 message02 = new Message0("open_popup_for_54001");
                message02.put("open54001Popup", true);
                MessageCenter.getInstance().send(message02);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072M6", "0");
                com.xunmeng.pinduoduo.popup.highlayer.a.b w2 = j.w();
                if (w2.b("psnl_verification.html?VerifyAuthToken=" + optString + "&type=highlayer").c("CaptchaAuth").l().k(true).q().s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.base.activity.BaseActivity.6
                    @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                    public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar, PopupState popupState, PopupState popupState2) {
                        super.e(aVar, popupState, popupState2);
                        if (popupState2 == PopupState.DISMISSED) {
                            BaseActivity.this.dealWithResult((JSONObject) aVar.getCompleteResult(), optString);
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072HB", "0");
                        }
                    }
                }).z(NewBaseApplication.c()) == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072MG", "0");
                    popupFailed(optString);
                }
            }
            message0.put("consumed", true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        ForwardProps forwardProps;
        if (!com.aimi.android.common.util.p.f1125a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Jf\u0005\u0007%s\u0005\u0007%s", "0", toString(), Integer.valueOf(this.S));
            Fragment currentFragment = currentFragment();
            if ((currentFragment instanceof BaseFragment) && (forwardProps = ((BaseFragment) currentFragment).getForwardProps()) != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072JL\u0005\u0007%s\u0005\u0007%s", "0", forwardProps.getUrl(), forwardProps.getType());
            }
        }
        super.onStart();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072JN\u0005\u0007%s\u0005\u0007%s", "0", toString(), Integer.valueOf(this.S));
        if (D == 0) {
            D = 1;
            return;
        }
        switchForeground();
        finishSwitchFirstForeground();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void registerEvent(List<String> list) {
        if (list != null && l.u(list) != 0) {
            synchronized (this.R) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    String str = (String) V.next();
                    if (!this.R.contains(str)) {
                        this.R.add(str);
                    }
                }
                MessageCenter.getInstance().register(this.V, this.R);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void registerEvent(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            synchronized (this.R) {
                for (String str : strArr) {
                    if (!this.R.contains(str)) {
                        this.R.add(str);
                    }
                }
                MessageCenter.getInstance().register(this.V, this.R);
            }
        }
    }

    protected void setPageStackRoutePath(List<String> list) {
        this.Q.setPathList(list);
    }

    public void setStatusBarDarkMode(boolean z) {
        if (com.xunmeng.pinduoduo.basekit.util.i.f8802a) {
            com.xunmeng.pinduoduo.basekit.util.i.b(this, z);
            setAndroidStatusBarDarkMode(z);
            this.u = z;
        } else if (n.f8803a) {
            n.b(this, z);
            this.u = z;
            if (Build.VERSION.SDK_INT >= 23) {
                setAndroidStatusBarDarkMode(z);
            }
        } else {
            setAndroidStatusBarDarkMode(z);
        }
    }

    protected void unRegisterEvent(List<String> list) {
        if (list != null && l.u(list) != 0) {
            synchronized (this.R) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    String str = (String) V.next();
                    if (this.R.contains(str)) {
                        MessageCenter.getInstance().unregister(this.V, str);
                        this.R.remove(str);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void unRegisterEvent(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            synchronized (this.R) {
                for (String str : strArr) {
                    if (this.R.contains(str)) {
                        MessageCenter.getInstance().unregister(this.V, str);
                        this.R.remove(str);
                    }
                }
            }
        }
    }

    public void updatePageStack(int i, String str) {
        this.Q.setProperty(i, str);
    }

    public void updatePageStackTitle(String str) {
        this.P = str;
        updatePageStack(2, str);
    }

    private void addWaterMark() {
        ViewGroup viewGroup;
        String string = ImString.getString((int) R.string.app_base_activity_water_mark_default_txt);
        boolean z = false;
        if (com.aimi.android.common.build.a.f883a) {
            string = ImString.getString((int) R.string.app_base_activity_debug_commit_id_prefix) + com.xunmeng.pinduoduo.aop_defensor.i.b(com.aimi.android.common.build.a.o, 0, Math.min(9, l.m(com.aimi.android.common.build.a.o)));
        } else if (!AppUtils.l(this)) {
            string = ImString.getString((int) R.string.app_base_activity_invalidate_signature_water_mark);
        } else {
            if (com.aimi.android.common.http.policy.b.d()) {
                string = ImString.getString((int) R.string.app_base_activity_staging_water_mark);
            }
            if (!z && (viewGroup = (ViewGroup) getWindow().getDecorView()) != null) {
                View inflate = LayoutInflater.from(this).inflate(R.layout.pdd_res_0x7f0c009e, (ViewGroup) null);
                l.O((TextView) inflate.findViewById(R.id.pdd_res_0x7f091ef4), string);
                viewGroup.addView(inflate);
                return;
            }
        }
        z = true;
        if (!z) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishAndMark() {
        super.finish();
        if (q.g(this.Q)) {
            this.Q.finished = true;
            com.xunmeng.pinduoduo.app_base_activity.a.b.b("Pdd.PageStackRecord", "BaseActivity finish时标记pageStack.finished = true hash: " + this.Q.getPageHash());
        }
    }

    public static long readLastActivityStartedTime(Context context, long j) {
        try {
            return d.a().getLong("last_time", j);
        } catch (Exception e) {
            Logger.e("Pdd.BaseActivity", e);
            return -1L;
        }
    }

    private void sendInvokeTask(String str) {
        if (com.xunmeng.basiccomponent.titan.i.ae() != null) {
            com.xunmeng.basiccomponent.titan.i.ae().m(ETitanAppEventType.kAppEventInvoke, -1, str);
        } else {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072I4", "0");
        }
    }

    private void setSystemStatusBarTint(View view) {
        Window window = getWindow();
        if (Build.VERSION.SDK_INT >= 21) {
            if (view != null && !com.xunmeng.pinduoduo.app_base_activity.a.a.a(view)) {
                view.setFitsSystemWindows(true);
            }
            window.addFlags(Integer.MIN_VALUE);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.xunmeng.pinduoduo.secure_interface.a.c().a(motionEvent);
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        com.xunmeng.pinduoduo.base.fragment.a aVar = this.t;
        if (aVar != null) {
            aVar.b(motionEvent);
        }
        return dispatchTouchEvent;
    }

    protected int getGlobalNotificationMarginTop() {
        return ScreenUtil.getStatusBarHeight(this);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.b
    public String getSourceApplication() {
        String reflectGetReferrer = reflectGetReferrer();
        Logger.logI("Pdd.BaseActivity", "getSourceApplication " + reflectGetReferrer + " sourceFromWx " + this.T, "0");
        if ((l.R(getPackageName(), reflectGetReferrer) || TextUtils.isEmpty(reflectGetReferrer)) && this.T) {
            reflectGetReferrer = "com.tencent.mm";
        }
        if (!TextUtils.isEmpty(reflectGetReferrer)) {
            if (l.R(getPackageName(), reflectGetReferrer)) {
                if (TextUtils.isEmpty(b.a.e())) {
                    b.a.f(reflectGetReferrer);
                }
            } else {
                b.a.f(reflectGetReferrer);
            }
        }
        return reflectGetReferrer;
    }

    @Override // com.aimi.android.common.interfaces.f
    public boolean isSplitScreenActivity() {
        return isMatexMulti();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        com.xunmeng.pinduoduo.router.k.b bVar;
        super.onAttachedToWindow();
        if (com.xunmeng.pinduoduo.router.k.b.j() && (bVar = this.s) != null) {
            bVar.k();
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        com.xunmeng.pinduoduo.interfaces.d dVar;
        super.onConfigurationChanged(configuration);
        if (this.r.isEmpty()) {
            return;
        }
        Iterator V = l.V(this.r);
        while (V.hasNext()) {
            WeakReference weakReference = (WeakReference) V.next();
            if (weakReference != null && (dVar = (com.xunmeng.pinduoduo.interfaces.d) weakReference.get()) != null) {
                dVar.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        if (am.b() && am.c(this)) {
            am.a(this);
        }
        if ((com.aimi.android.common.build.b.i() || com.aimi.android.common.build.b.k()) && bundle != null && bundle.getBoolean("key_enable_pid_reload")) {
            Logger.logI("Pdd.BaseActivitysave", "bundle=true classname:" + toString(), "0");
            int i = bundle.getInt("key_pdd_pid");
            int pid = getPid();
            Logger.logI("Pdd.BaseActivitysave", "last_pid=" + i + " cur_pid=" + pid, "0");
            if (i != 0 && i != pid) {
                resetToHome(bundle);
            }
        }
        super.onCreate(bundle);
        Object[] objArr = new Object[3];
        objArr[0] = toString();
        objArr[1] = Integer.valueOf(this.S);
        if (bundle != null) {
            str = "has savedInstanceState";
        } else {
            str = com.pushsdk.a.d;
        }
        objArr[2] = str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072H0\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr);
        com.aimi.android.common.stat.c.d().i(this);
        if (bundle != null && abPageStackRestore()) {
            PageStack pageStack = (PageStack) JSONFormatUtils.fromJson(bundle.getString("page_stack"), PageStack.class);
            if (pageStack != null) {
                pageStack.page_hash = this.S;
                this.Q = pageStack;
            }
        } else {
            this.Q.page_hash = this.S;
            this.Q.setActivityName(getClass().getSimpleName());
            this.Q.createTime = SystemClock.elapsedRealtime();
        }
        if (isPageStackInBase()) {
            if (bundle != null && abPageStackRestore()) {
                com.xunmeng.pinduoduo.api_router.a.a.a().j(this, this.Q);
            } else {
                Logger.logI("Pdd.BaseActivity", "put pagestack " + this.Q, "0");
                com.xunmeng.pinduoduo.api_router.a.a.c(this.Q);
            }
        }
        fallbackLineSpacing();
        registerEvent(BotMessageConstants.PAGE_REMOVE_MESSAGE);
        MessageCenter.getInstance().register(this.W, BotMessageConstants.LOGIN_REQUEST);
        MessageCenter.getInstance().register(this.X, BotMessageConstants.RISK_CONTROL_VERIFY_AUTH_TOKEN);
        reportAntOnlineState();
        this.T = b.a.f8672a;
        b.a.d(false);
        this.s = new com.xunmeng.pinduoduo.router.k.b(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        com.xunmeng.pinduoduo.router.k.b bVar;
        super.onDestroy();
        if (com.xunmeng.pinduoduo.app_base_activity.a.b.a()) {
            com.xunmeng.pinduoduo.app_base_activity.a.b.b("Pdd.PageStackRecord", "BaseActivity onDestroy hash : " + this.Q.page_hash);
            com.xunmeng.pinduoduo.app_base_activity.a.b.b("Pdd.PageStackRecord", "BaseActivity onDestroy type : " + this.Q.page_type);
            List<PageStack> c = com.xunmeng.pinduoduo.api_router.a.a.a().c();
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(c);
            while (V.hasNext()) {
                arrayList.add(Integer.valueOf(((PageStack) V.next()).getPageHash()));
            }
            com.xunmeng.pinduoduo.app_base_activity.a.b.b("Pdd.PageStackRecord", "BaseActivity onDestroy时hashList : " + arrayList);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072KV\u0005\u0007%s\u0005\u0007%s", "0", toString(), Integer.valueOf(this.S));
        if (ao) {
            MessageCenter.getInstance().send(new Message0(BotMessageConstants.APP_STOP));
            ao = false;
        }
        unRegisterReceiver();
        HttpCall.cancel(this.O);
        if (getIntent() != null) {
            com.xunmeng.pinduoduo.router.preload.d.c(com.xunmeng.pinduoduo.aop_defensor.j.n(getIntent()));
        }
        if (isPageStackInBase()) {
            Logger.logI("Pdd.BaseActivity", "remove pagestack " + this.Q, "0");
            com.xunmeng.pinduoduo.api_router.a.a.d(this.Q);
        }
        com.xunmeng.pinduoduo.activity.a.b.b.a(this);
        if (com.xunmeng.pinduoduo.router.k.b.j() && (bVar = this.s) != null) {
            bVar.l();
        }
        if (!com.aimi.android.common.util.p.f1125a) {
            com.xunmeng.pinduoduo.activity.a.b.e.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        com.xunmeng.pinduoduo.app_base_activity.a.b.b("Pdd.PageStackRecord", "--------------ClearTop-------------cur hash: " + this.Q.getPageHash());
        if (abPageStackRestore()) {
            com.xunmeng.pinduoduo.api_router.a.a.a().z(this.Q.page_hash);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Jd\u0005\u0007%s\u0005\u0007%s", "0", toString(), Integer.valueOf(this.S));
        this.f8662a = false;
        com.aimi.android.common.stat.c.d().k();
        com.xunmeng.pinduoduo.router.k.b bVar = this.s;
        if (bVar != null) {
            bVar.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        g.c().h(this);
        if (isChangeStatusBarColor() && isSuitForDarkMode()) {
            setStatusBar();
        }
        if (!com.aimi.android.common.util.p.f1125a) {
            addWaterMark();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (abPageStackRestore()) {
            bundle.putString("page_stack", JSONFormatUtils.toJson(this.Q));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Kh\u0005\u0007%s\u0005\u0007%s", "0", toString(), Integer.valueOf(this.S));
        if (isAppBackground(this) && !this.N) {
            Logger.logD("Pdd.BaseActivity", "应用切换到后台了\t" + getClass().getSimpleName() + "\t" + l.q(this), "0");
            Logger.logI("performance", "应用切换到后台了\t" + getClass().getSimpleName() + "\t" + l.q(this), "0");
            ao = true;
            MessageCenter.getInstance().send(new Message0(BotMessageConstants.APP_GO_TO_BACKGROUND), true);
            q = false;
            Message0 message0 = new Message0(BotMessageConstants.APP_FOREGROUND_CHANGED);
            message0.put("state", Boolean.valueOf(q));
            MessageCenter.getInstance().send(message0, true);
            s.a(this).b("app_last_exit_time", p.c(TimeStamp.getRealLocalTime()));
            com.xunmeng.pinduoduo.glide.b.a().d();
            finishSwitchFirstForeground();
            if (AbTest.instance().isFlowControl("ab_sa_opt_5420", false)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Kj", "0");
                b.a.f(com.pushsdk.a.d);
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.E = z;
        if (z && D == 1) {
            ThreadPool.getInstance().addMainIdleHandler(getFirstSwitchForegroundIdle());
            D = 2;
        }
        if (z && !TextUtils.equals("MainFrameActivity", getClass().getSimpleName())) {
            com.aimi.android.common.util.p.c();
        }
    }

    public Object requestTag() {
        String str = StringUtil.get32UUID();
        this.O.add(str);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setPageStackRoutePath(String str) {
        setPageStackRoutePath(Collections.singletonList(str));
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        if (am.b() && am.d(i) && am.c(this)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072NO", "0");
        } else {
            super.setRequestedOrientation(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setStatusBar() {
        View childAt = ((ViewGroup) findViewById(16908290)).getChildAt(0);
        if (childAt != null) {
            setSystemStatusBarTint(childAt);
            changeStatusBarColor(getStatusBarColor(), isDarkMode());
        }
    }

    public void setSystemStatusBarTint() {
        Window window = getWindow();
        if (Build.VERSION.SDK_INT >= 21) {
            View view = this.L;
            if (view != null && !com.xunmeng.pinduoduo.app_base_activity.a.a.a(view)) {
                this.L.setFitsSystemWindows(true);
            }
            window.addFlags(Integer.MIN_VALUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void unRegisterReceiver() {
        MessageCenter.getInstance().unregister(this.V);
        MessageCenter.getInstance().unregister(this.X);
    }

    public void directFinish() {
        finish();
    }

    public int getBottomBarActualHeightInPx() {
        return 0;
    }

    public int getBottomBarHeight() {
        return 0;
    }

    public boolean getIsInDarkMode() {
        return this.u;
    }

    public int getNavigationBarColor() {
        return this.M;
    }

    public PageStack getPageStack() {
        return this.Q;
    }

    public String getReturnUrl() {
        return null;
    }

    public View getRootView() {
        return this.L;
    }

    protected int getStatusBarColor() {
        return -460552;
    }

    public boolean hasResumed() {
        return this.f8662a;
    }

    public boolean isAddStatusPlaceHolder() {
        return true;
    }

    public boolean isBottomBarHidden() {
        return false;
    }

    protected boolean isChangeStatusBarColor() {
        return false;
    }

    protected boolean isDarkMode() {
        return true;
    }

    protected boolean isPageStackInBase() {
        return true;
    }

    public boolean isWindowFocus() {
        return this.E;
    }

    public void applyImmersiveUi(boolean z) {
    }

    public void setBackgroundColor(int i) {
    }

    public void setNavigationBarColor(int i) {
        this.M = i;
    }

    public void setTouchEventListener(com.xunmeng.pinduoduo.base.fragment.a aVar) {
        this.t = aVar;
    }
}
