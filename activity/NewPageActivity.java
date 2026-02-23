package com.xunmeng.pinduoduo.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.provider.Settings;
import android.support.v4.app.Fragment;
import android.support.v7.widget.PddGapWorkerFix;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.BarUtils;
import com.aimi.android.common.util.NavigatorHelper;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.reflect.TypeToken;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.ak.a;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_swipe.c;
import com.xunmeng.pinduoduo.app_swipe.d;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment;
import com.xunmeng.pinduoduo.basekit.c.e;
import com.xunmeng.pinduoduo.basekit.c.f;
import com.xunmeng.pinduoduo.basekit.c.h;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.interfaces.k;
import com.xunmeng.pinduoduo.interfaces.p;
import com.xunmeng.pinduoduo.interfaces.q;
import com.xunmeng.pinduoduo.interfaces.r;
import com.xunmeng.pinduoduo.safemode.o;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.activity.BaseWebActivity;
import com.xunmeng.pinduoduo.web.i;
import com.xunmeng.router.Router;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class NewPageActivity extends BaseWebActivity implements com.xunmeng.pinduoduo.api_login.interfaces.b, com.xunmeng.pinduoduo.app_swipe.a, k, p, r, i {
    private static long aU;

    /* renamed from: a  reason: collision with root package name */
    protected ForwardProps f6026a;
    private d aB;
    private com.xunmeng.pinduoduo.app_swipe.a.b aC;
    private int aD;
    private boolean aE;
    private boolean aF;
    private boolean aG;
    private boolean aH;
    private View aI;
    private boolean aJ;
    private boolean aK;
    private boolean aL;
    private PddGapWorkerFix.a aN;
    private a.InterfaceC0334a aQ;
    private Boolean aS;
    private String aT;
    private com.xunmeng.pinduoduo.web.n.a ar;
    private boolean as;
    private ForwardProps ax;
    public boolean q;
    private int J = -1;
    private boolean K = true;
    private int ay = 0;
    private int az = R.color.pdd_res_0x7f0600a1;
    private String aA = null;
    private int aM = 255;
    private long aO = 0;
    public a r = null;
    private int aP = -1;
    private Boolean aR = null;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        int a(ForwardProps forwardProps);
    }

    private boolean bf() {
        boolean z;
        Map<String, String> b;
        try {
            Intent intent = getIntent();
            if (intent != null) {
                this.aG = j.a(intent, "from_splash", false);
                this.aH = j.a(intent, "from_privacy_policy", false);
                this.aE = j.a(intent, "not_support_slide", false);
                boolean bt = bt(intent);
                this.aJ = bt;
                if (bt) {
                    this.aL = true;
                }
                Map<String, String> map = (Map) j.i(intent, BaseFragment.EXTRA_KEY_REFERER);
                if (map != null) {
                    if (l.R("true", l.h(map, BaseFragment.EXTRA_REUSE_PAGE_CONTEXT))) {
                        if (this.ag == null) {
                            this.ag = new HashMap();
                        }
                        this.ag.clear();
                        map.remove(BaseFragment.EXTRA_REUSE_PAGE_CONTEXT);
                        this.ag.putAll(map);
                    } else {
                        initReferPageContext(map);
                    }
                }
                boolean e = com.xunmeng.pinduoduo.push.i.e(intent);
                this.as = e;
                bg(intent, e);
                if (!l.R("forward_push_banner", j.f(intent, "mrf_jump_tag")) && !l.R("forward_push_notification", j.f(intent, "mrf_jump_tag"))) {
                    com.xunmeng.pinduoduo.device_compat.a.a().b(this, intent);
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071Nk", "0");
                }
                if (this.as) {
                    String f = j.f(intent, BaseFragment.EXTRA_KEY_PUSH_URL);
                    if (!TextUtils.isEmpty(f)) {
                        if (intent.hasExtra(BaseFragment.EXTRA_KEY_PROPS)) {
                            ForwardProps forwardProps = (ForwardProps) j.i(intent, BaseFragment.EXTRA_KEY_PROPS);
                            this.f6026a = forwardProps;
                            com.xunmeng.pinduoduo.router.a.a(forwardProps, "push");
                        } else {
                            f = com.xunmeng.pinduoduo.router.a.b(f, "push");
                            this.f6026a = RouterService.getInstance().url2ForwardProps(f);
                        }
                    } else if (intent.hasExtra(BaseFragment.EXTRA_KEY_PROPS)) {
                        this.f6026a = (ForwardProps) j.i(intent, BaseFragment.EXTRA_KEY_PROPS);
                    }
                    ForwardProps forwardProps2 = this.f6026a;
                    if (forwardProps2 != null && l.R("web", forwardProps2.getType()) && (b = com.xunmeng.pinduoduo.basekit.util.r.b(f)) != null) {
                        injectChannelContext(b);
                    }
                } else {
                    this.f6026a = t(intent);
                    injectChannelContext((Map) j.i(intent, "pdd_extra_channel"));
                }
                if (!intent.hasExtra("router_time") && AbTest.instance().isFlowControl("ab_router_rewrite_6430", true)) {
                    if (!intent.hasExtra(BaseFragment.EXTRA_KEY_PROPS)) {
                        j.o(intent, BaseFragment.EXTRA_KEY_PROPS, this.f6026a);
                    }
                    RouterService routerService = RouterService.getInstance();
                    if (this.ax != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (routerService.rewrite(this, z)) {
                        return false;
                    }
                }
                Logger.logI("Router.NewPage", "isFromNotification " + this.as + " pddBootUrl " + this.aA + "\nIntent Extras " + j.n(intent), "0");
                bh(this.f6026a, intent);
                String bl = bl();
                this.aT = bl;
                if (!TextUtils.isEmpty(bl)) {
                    this.aE = true;
                }
            }
            ForwardProps forwardProps3 = this.f6026a;
            if (forwardProps3 == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Nl", "0");
                return false;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Nm\u0005\u0007%s\u0005\u0007%s", "0", forwardProps3.getType(), this.f6026a.getUrl());
            com.xunmeng.pinduoduo.api_router.a.a.i(this.f6026a.toString());
            return true;
        } catch (Throwable th) {
            Logger.w("Pdd.NewPageActivity", th);
            return false;
        }
    }

    private int bi(ForwardProps forwardProps) {
        if (forwardProps != null && !TextUtils.isEmpty(forwardProps.getProps()) && forwardProps.getProps() != null) {
            try {
                return com.xunmeng.pinduoduo.aop_defensor.k.a(forwardProps.getProps()).optInt("activity_style_", 0);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public void directFinish() {
        this.aL = true;
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1 && intent != null && j.a(intent, "deliver_result", false)) {
            intent.removeExtra("deliver_result");
            setResult(-1, intent);
            finish();
        }
        super.onActivityResult(i, i2, intent);
    }

    private String aV(PageStack pageStack) {
        if (pageStack == null) {
            return "null";
        }
        return "PageStack{page_type='" + pageStack.page_type + "', page_id='" + pageStack.page_id + "', page_title='" + pageStack.page_title + "', page_hash=" + pageStack.page_hash + ", page_url='" + pageStack.page_url + "'}";
    }

    private boolean aY() {
        String str;
        com.xunmeng.pinduoduo.web.n.a aVar;
        ForwardProps forwardProps = this.f6026a;
        if (forwardProps != null) {
            str = forwardProps.getType();
        } else {
            str = com.pushsdk.a.d;
        }
        if ((this.ay != 0 && TextUtils.equals("web", str)) || ((aVar = this.ar) != null && aVar.b())) {
            return true;
        }
        return false;
    }

    private boolean aZ() {
        if (!TextUtils.isEmpty(Build.BRAND)) {
            return Build.BRAND.toLowerCase().contains("nokia");
        }
        return false;
    }

    private void bg(Intent intent, boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071O4", "0");
        String f = j.f(intent, "track_boot_url");
        this.aA = f;
        if (z && TextUtils.isEmpty(f)) {
            if (intent.getData() != null) {
                this.aA = intent.getDataString();
            }
            if (TextUtils.isEmpty(this.aA)) {
                this.aA = j.f(intent, BaseFragment.EXTRA_KEY_PUSH_URL);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void bh(com.aimi.android.common.entity.ForwardProps r8, android.content.Intent r9) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.activity.NewPageActivity.bh(com.aimi.android.common.entity.ForwardProps, android.content.Intent):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
        if (r7.am != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void bj() {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.activity.NewPageActivity.bj():void");
    }

    private void bk() {
        if (this.aI != null && Build.VERSION.SDK_INT >= 24) {
            if (!com.xunmeng.pinduoduo.basekit.c.d.a() && com.xunmeng.pinduoduo.aop_defensor.p.g(this.aS)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071OQ", "0");
                return;
            }
            int i = 8;
            boolean z = false;
            if (isInMultiWindowMode()) {
                if (this.aI.getVisibility() == 0) {
                    z = true;
                }
                this.aR = Boolean.valueOf(z);
                l.T(this.aI, 8);
                return;
            }
            Boolean bool = this.aR;
            if (bool != null) {
                View view = this.aI;
                if (com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                    i = 0;
                }
                l.T(view, i);
                this.aR = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String bl() {
        /*
            Method dump skipped, instructions count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.activity.NewPageActivity.bl():java.lang.String");
    }

    private static synchronized boolean bm() {
        synchronized (NewPageActivity.class) {
            long currentTimeMillis = System.currentTimeMillis();
            long j = currentTimeMillis - aU;
            if (0 < j && j < 500) {
                return true;
            }
            aU = currentTimeMillis;
            return false;
        }
    }

    private void bn() {
        try {
            if (this.aB == null) {
                c cVar = new c(this);
                int bp = bp();
                if (bp > 0) {
                    cVar.c = (int) ((bp * getResources().getDisplayMetrics().density) + 0.5f);
                }
                this.aB = cVar;
                cVar.n(new com.xunmeng.pinduoduo.app_swipe.a.b() { // from class: com.xunmeng.pinduoduo.activity.NewPageActivity.3
                    @Override // com.xunmeng.pinduoduo.app_swipe.a.b
                    public void b(int i) {
                        NewPageActivity.this.aD = i;
                        if (NewPageActivity.this.aC != null) {
                            NewPageActivity.this.aC.b(i);
                        }
                    }
                });
            }
        } catch (Exception e) {
            Logger.logE("Pdd.NewPageActivity", Log.getStackTraceString(e), "0");
            finish();
        }
    }

    private String br() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("page_sn", l.h(getPageContext(), "page_sn"));
            ForwardProps forwardProps = this.f6026a;
            if (forwardProps != null) {
                str = forwardProps.getUrl();
            } else {
                str = com.pushsdk.a.d;
            }
            jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, str);
        } catch (Exception e) {
            Logger.i("Pdd.NewPageActivity", e);
        }
        return jSONObject.toString();
    }

    private String bs() {
        if (this.ag == null) {
            return null;
        }
        return (String) l.h(this.ag, "refer_page_sn");
    }

    private boolean bt(Intent intent) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        int b = j.b(intent, "p_direct_return", 0);
        if (b == 1) {
            z = true;
        } else {
            z = false;
        }
        if (b == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.aK = z2;
        Serializable i = j.i(intent, BaseFragment.EXTRA_KEY_PROPS);
        if (i instanceof ForwardProps) {
            ForwardProps forwardProps = (ForwardProps) i;
            if (!z) {
                String url = forwardProps.getUrl();
                if (!TextUtils.isEmpty(url) && url != null && url.contains("p_direct_return=1")) {
                    z3 = true;
                }
                z = z3;
            }
        }
        Logger.logI("Pdd.NewPageActivity", "shouldDirectReturn=" + z, "0");
        return z;
    }

    private void bu() {
        if (Build.VERSION.SDK_INT >= 24 && isInMultiWindowMode() && com.xunmeng.pinduoduo.app_activity.a.a.b()) {
            overridePendingTransition(R.anim.pdd_res_0x7f01000a, R.anim.pdd_res_0x7f01000b);
        }
    }

    @Override // com.xunmeng.pinduoduo.web.activity.BaseWebActivity, com.aimi.android.hybrid.action.IAMNavigator
    public void backToHome(int i) {
        u(i, com.pushsdk.a.d, false);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public void changeStatusBarColor(int i, boolean z) {
        this.J = i;
        this.K = z;
        if (aX() && isSuitForDarkMode()) {
            if (Build.VERSION.SDK_INT >= 21 && this.L != null) {
                bd(i);
                if (isSuitForDarkMode()) {
                    setStatusBarDarkMode(z);
                    return;
                }
                return;
            }
            return;
        }
        super.changeStatusBarColor(i, z);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            if (isFinishing()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071PB", "0");
                if (c.w() && c.u(this)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071PC", "0");
                    Activity s = c.s();
                    if (s != null && s != this) {
                        Logger.logI("Pdd.NewPageActivity", "dispatchTouchEvent-isFinishing-" + s.getClass(), "0");
                        return s.dispatchTouchEvent(motionEvent);
                    }
                }
            }
            if (this.aB != null && !q.c(this.aM)) {
                boolean a2 = q.a(this.aM);
                if (this.q && q.b(this.aM)) {
                    Fragment d = com.xunmeng.pinduoduo.fragment_slide.a.c.d(com.xunmeng.pinduoduo.fragment_slide.a.c.f(this));
                    if (d instanceof SlidePDDFragment) {
                        SlidePDDFragment slidePDDFragment = (SlidePDDFragment) d;
                        if (slidePDDFragment.fragSwipeHelper != null && slidePDDFragment.supportSlideBack()) {
                            if (slidePDDFragment.dealWithTouchEvent(motionEvent) || super.dispatchTouchEvent(motionEvent)) {
                                return true;
                            }
                            return false;
                        } else if ((a2 && this.aB.l(motionEvent)) || super.dispatchTouchEvent(motionEvent)) {
                            return true;
                        } else {
                            return false;
                        }
                    } else if ((a2 && this.aB.l(motionEvent)) || super.dispatchTouchEvent(motionEvent)) {
                        return true;
                    } else {
                        return false;
                    }
                } else if ((a2 && this.aB.l(motionEvent)) || super.dispatchTouchEvent(motionEvent)) {
                    return true;
                } else {
                    return false;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e) {
            Logger.e("Pdd.NewPageActivity", e);
            if (com.xunmeng.pinduoduo.app_activity.a.a.a()) {
                com.xunmeng.pinduoduo.apm.crash.core.a.l().v(e);
            }
            finish();
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.app.Activity
    public void finish() {
        if (!this.aL) {
            bo();
        }
        d dVar = this.aB;
        if (dVar != null) {
            dVar.m();
            this.aB = null;
        }
        super.finish();
        bu();
        ForwardProps forwardProps = this.f6026a;
        if (forwardProps != null && forwardProps.getProps() != null) {
            try {
                if (l.R("1", com.xunmeng.pinduoduo.aop_defensor.k.a(this.f6026a.getProps()).optString("pr_navigation_type"))) {
                    overridePendingTransition(R.anim.pdd_res_0x7f010004, R.anim.pdd_res_0x7f010003);
                }
            } catch (JSONException e) {
                Logger.i("Pdd.NewPageActivity", e);
            }
        }
        if (this.am instanceof BaseFragment) {
            ((BaseFragment) this.am).onFinished();
        }
        Throwable th = new Throwable();
        Logger.logI("Pdd.NewPageActivity", "finish :" + this.f6026a, "0");
        Logger.i("Pdd.NewPageActivity", th);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public boolean isAddStatusPlaceHolder() {
        if (this.aP == -1) {
            this.aP = 1;
            if (RomOsUtil.a()) {
                if (Settings.Secure.getInt(getContentResolver(), "display_notch_status", 0) == 1 || e.c(this)) {
                    this.aP = 0;
                }
            } else if (aZ() && ba() == 1) {
                this.aP = 0;
            }
        }
        if (this.aP != 1) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_swipe.a
    public boolean m() {
        return !this.aE;
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.b
    public void onLoginCallback(boolean z, String str, boolean z2) {
        if (this.am != null) {
            Intent intent = new Intent();
            intent.putExtra("login_status", z);
            intent.putExtra("login_info", str);
            intent.putExtra("pay_load", com.pushsdk.a.d);
            if (z2) {
                intent.putExtra("deliver_result", true);
            }
            setResult(-1, intent);
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ForwardProps t(Intent intent) {
        return (ForwardProps) j.i(intent, BaseFragment.EXTRA_KEY_PROPS);
    }

    public void u(int i, String str, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putInt("back_index", i);
        com.xunmeng.pinduoduo.push.i.h(bundle, this.as);
        if (!TextUtils.isEmpty(str)) {
            bundle.putString(BaseFragment.EXTRA_KEY_PUSH_URL, str);
        }
        if (z) {
            bundle.putSerializable("pass_through_type", 1);
        }
        Router.build("MainFrameActivity").with(bundle).addFlags(603979776).go(this);
    }

    public PddGapWorkerFix.a y() {
        if (this.aN == null) {
            this.aN = new PddGapWorkerFix.a(this);
        }
        return this.aN;
    }

    public NewPageActivity() {
        boolean z = true;
        if (!AbTest.instance().isFlowControl("ab_activity_fix_status_bar_61700", false) && !NewAppConfig.debuggable()) {
            z = false;
        }
        this.aS = Boolean.valueOf(z);
        this.ae = SystemClock.elapsedRealtime();
    }

    private void aW() {
        if (aX()) {
            if (isSuitForDarkMode()) {
                bb();
            } else {
                be();
            }
            int i = this.ay;
            if (i != 1 && i != -10 && i != 6) {
                int color = getResources().getColor(this.az);
                if (e.d(this)) {
                    color = -1;
                }
                this.L.setBackgroundColor(color);
                return;
            }
            this.L.setBackgroundColor(getResources().getColor(R.color.pdd_res_0x7f060089));
        }
    }

    private boolean aX() {
        String str;
        if (h.a(this) && (AbTest.instance().isFlowControl("ab_base_activity_dismiss_xm_fold_model_check_6390", false) || com.xunmeng.pinduoduo.basekit.c.d.a())) {
            return false;
        }
        ForwardProps forwardProps = this.f6026a;
        if (forwardProps != null) {
            str = forwardProps.getType();
        } else {
            str = com.pushsdk.a.d;
        }
        if (this.ay != 0 && !TextUtils.equals("web", str)) {
            return false;
        }
        return true;
    }

    private int ba() {
        try {
            return Settings.System.getInt(getContentResolver(), "notch_full_bezel");
        } catch (Settings.SettingNotFoundException e) {
            Logger.e("Pdd.NewPageActivity", e);
            return 0;
        }
    }

    private void bb() {
        int i = 0;
        View childAt = ((ViewGroup) findViewById(16908290)).getChildAt(0);
        if (childAt != null) {
            this.L = childAt;
            Window window = getWindow();
            if (Build.VERSION.SDK_INT >= 21 && window != null) {
                window.clearFlags(201326592);
                window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1024 | TDnsSourceType.kDSourceProxy);
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(0);
                boolean z = true;
                if (aY()) {
                    this.L.setFitsSystemWindows(false);
                    com.xunmeng.pinduoduo.web.n.a aVar = this.ar;
                    z = (aVar == null || !aVar.b()) ? false : false;
                    if (this.ay == 0 && !z) {
                        i = -1;
                    }
                    bd(i);
                } else {
                    this.L.setFitsSystemWindows((isMatexMulti() || e.a(this) || e.d(this)) ? false : false);
                    if (isAddStatusPlaceHolder()) {
                        this.L.setPadding(0, bq(getWindow().getDecorView()), 0, 0);
                    }
                    changeStatusBarColor(this.J, this.K);
                }
                bc();
                bk();
            }
        }
    }

    private void bc() {
        if ((RomOsUtil.a() || aZ()) && Build.VERSION.SDK_INT >= 28 && this.aQ == null) {
            this.aQ = new a.InterfaceC0334a() { // from class: com.xunmeng.pinduoduo.activity.NewPageActivity.2
                @Override // com.xunmeng.pinduoduo.ak.a.InterfaceC0334a
                public void b(boolean z) {
                    NewPageActivity.this.z();
                }
            };
            com.xunmeng.pinduoduo.ak.a.a().b(this.aQ);
        }
    }

    private void bd(int i) {
        if (!isAddStatusPlaceHolder()) {
            Logger.logE("Pdd.NewPageActivity", "createStatusBar mAddPlaceHolder " + this.aP, "0");
            View view = this.aI;
            if (view != null) {
                view.setBackgroundColor(0);
                return;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(16908290);
        View view2 = this.aI;
        if (view2 == null) {
            if (viewGroup.getChildCount() > 0) {
                View view3 = new View(this);
                this.aI = view3;
                viewGroup.addView(view3, 1);
                this.aI.getLayoutParams().height = bq(this.aI);
                this.aI.setBackgroundColor(i);
                return;
            }
            return;
        }
        view2.setBackgroundColor(i);
    }

    private void be() {
        View childAt = ((ViewGroup) findViewById(16908290)).getChildAt(0);
        if (childAt != null) {
            this.L = childAt;
            if (isSuitForDarkMode()) {
                setSystemStatusBarTint();
                changeStatusBarColor(getResources().getColor(R.color.pdd_res_0x7f060321), true);
            }
        }
    }

    private void bo() {
        if (isFinishing()) {
            return;
        }
        if (!TextUtils.isEmpty(this.aT)) {
            Logger.logI("Pdd.NewPageActivity", "mReturnUrl=" + this.aT, "0");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("is_return", 1);
            } catch (JSONException e) {
                Logger.e("Pdd.NewPageActivity", e);
            }
            RouterService.getInstance().builder(this.at, this.aT).s(jSONObject).r();
            this.aT = null;
            overridePendingTransition(R.anim.pdd_res_0x7f010005, R.anim.pdd_res_0x7f010006);
        } else if (this.aK) {
            moveTaskToBack(true);
        } else {
            try {
                if (this.aF && AppUtils.b(this) == 1) {
                    Bundle bundle = new Bundle();
                    bundle.putString("create_from", br());
                    com.xunmeng.pinduoduo.push.i.h(bundle, this.as);
                    bundle.putInt("pass_through_type", 2);
                    Router.build("MainFrameActivity").with(bundle).addFlags(603979776).go(this);
                    overridePendingTransition(17432576, 17432577);
                }
            } catch (Exception e2) {
                Logger.e("Pdd.NewPageActivity", e2);
            }
        }
    }

    private int bp() {
        Integer num;
        if (m() && (currentFragment() instanceof BaseFragment)) {
            BaseFragment baseFragment = (BaseFragment) currentFragment();
            if (baseFragment.supportSlideBack()) {
                try {
                    String str = (String) l.h(baseFragment.getPageContext(), "page_sn");
                    LinkedHashMap linkedHashMap = (LinkedHashMap) JSONFormatUtils.getGson().fromJson(com.xunmeng.pinduoduo.apollo.a.l().y("swipe.page_edge_size", "{}"), new TypeToken<LinkedHashMap<String, Integer>>() { // from class: com.xunmeng.pinduoduo.activity.NewPageActivity.4
                    }.getType());
                    if (linkedHashMap != null && (num = (Integer) linkedHashMap.get(str)) != null && num.intValue() > 0) {
                        return num.intValue();
                    }
                } catch (Exception e) {
                    Logger.e("Pdd.NewPageActivity", e);
                }
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int bq(View view) {
        if (e.c(this)) {
            return 0;
        }
        return com.xunmeng.pinduoduo.util.l.f(view);
    }

    @Override // android.app.Activity
    public boolean moveTaskToBack(boolean z) {
        try {
            return super.moveTaskToBack(z);
        } catch (Exception e) {
            Logger.i("Pdd.NewPageActivity", e);
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (bm()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071OR", "0");
        } else if (this.aJ) {
            super.onBackPressed();
            moveTaskToBack(true);
        } else {
            if (this.am instanceof BaseFragment) {
                BaseFragment baseFragment = (BaseFragment) this.am;
                if (baseFragment.onBackPressed()) {
                    if (this.q) {
                        int f = com.xunmeng.pinduoduo.fragment_slide.a.c.f(this);
                        Fragment d = com.xunmeng.pinduoduo.fragment_slide.a.c.d(f);
                        if ((d instanceof SlidePDDFragment) && d.isHidden()) {
                            if (com.xunmeng.pinduoduo.fragment_slide.a.c.c(f)) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00071OS", "0");
                                return;
                            } else {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00071OT", "0");
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } else if (baseFragment.checkLeavePopup()) {
                    return;
                }
            }
            if (onPddOpenJumpWindowBackPressed()) {
                return;
            }
            setResult(-1);
            super.onBackPressed();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        boolean z = true;
        if (!e.a(this) && !e.d(this) && !e.c(this) && !e.b(this) && (!AbTest.instance().isFlowControl("ab_base_activity_configuration_changed_magic_window_6390", true) || !f.a(this))) {
            z = false;
        }
        if (z) {
            aW();
        } else {
            bk();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.web.activity.BaseWebActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.aO = SystemClock.elapsedRealtime();
        int k = o.e.k();
        if (bundle != null && k > 0 && com.xunmeng.pinduoduo.apollo.a.l().s("ab_safemode_finish_5350", true)) {
            Logger.logE("Pdd.NewPageActivity", "safemode, finish: " + o.e.w(), "0");
            finish();
            com.xunmeng.pdd_av_foundation.a.a.c();
            return;
        }
        bu();
        registerEvent(BotMessageConstants.PAGE_REMOVE_MESSAGE, BotMessageConstants.APP_EXIT);
        this.L = findViewById(16908290);
        if (bundle != null) {
            this.ax = (ForwardProps) bundle.getSerializable("KEY_STATE_PROP");
        }
        this.aF = com.xunmeng.pinduoduo.util.a.f().k(this);
        try {
            if (!bf()) {
                finish();
                com.xunmeng.pdd_av_foundation.a.a.c();
                return;
            }
        } catch (Throwable th) {
            Logger.e("Pdd.NewPageActivity", th);
            com.xunmeng.pinduoduo.apm.crash.core.a.l().v(th);
        }
        printPageContext("passThroughContext", this.ai);
        printPageContext("exPassThroughContext", this.aj);
        bj();
        if (this.aF && isSuitForDarkMode()) {
            BarUtils.t(this, true);
            BarUtils.b(this, -1, 0);
        }
        com.xunmeng.pinduoduo.ut.b.b.a(this, new com.xunmeng.pinduoduo.ut.b.a() { // from class: com.xunmeng.pinduoduo.activity.NewPageActivity.1
            @Override // com.xunmeng.pinduoduo.ut.b.a
            public Map<String, String> b(boolean z, int i) {
                return NewPageActivity.this.getPageSource(z, i);
            }

            @Override // com.xunmeng.pinduoduo.ut.b.a
            public int c() {
                return NewPageActivity.this.getPageSourceIndex();
            }

            @Override // com.xunmeng.pinduoduo.ut.b.a
            public PageStack d() {
                return NewPageActivity.this.getPageStack();
            }
        }, this.aG, this.aF);
        List<PageStack> b = com.xunmeng.pinduoduo.api_router.a.a.b();
        if (!b.isEmpty()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071MR\u0005\u0007%s", "0", aV((PageStack) l.y(b, 0)));
        }
        bn();
        this.q = true;
        if (this.aH) {
            this.aE = true;
        }
        ForwardProps forwardProps = this.f6026a;
        if (forwardProps != null) {
            com.xunmeng.pinduoduo.animation.c.a(this, forwardProps.getProps());
        }
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        unRegisterEvent(BotMessageConstants.PAGE_REMOVE_MESSAGE);
        if (this.aQ != null) {
            com.xunmeng.pinduoduo.ak.a.a().c(this.aQ);
        }
        com.xunmeng.pinduoduo.fragment_slide.a.c.e(this);
        com.xunmeng.pinduoduo.api_router.a.a.a().e(this.Q);
        y().d();
        com.xunmeng.pinduoduo.activity.a.b.e.a(this);
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (com.xunmeng.pinduoduo.app_activity.a.a.d() && (this.am instanceof BaseFragment) && ((BaseFragment) this.am).onKeyDown(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.xunmeng.pinduoduo.api_router.a.a.a().g(this.Q);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        String url;
        super.onPostCreate(bundle);
        a aVar = this.r;
        if (aVar != null) {
            this.ay = aVar.a(this.f6026a);
        } else {
            this.ay = bi(this.f6026a);
        }
        if (this.ay == 11 && AbTest.instance().isFlowControl("ab_router_style_6090", true)) {
            BarUtils.m(getWindow());
            if (isSuitForDarkMode()) {
                BarUtils.t(this, true);
            }
        }
        ForwardProps forwardProps = this.f6026a;
        if (forwardProps == null) {
            url = com.pushsdk.a.d;
        } else {
            url = forwardProps.getUrl();
        }
        this.ar = new com.xunmeng.pinduoduo.web.n.a(url);
        aW();
    }

    @Override // com.xunmeng.pinduoduo.web.activity.BaseWebActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity
    public void onReceive(Message0 message0) {
        String str;
        super.onReceive(message0);
        if (!com.xunmeng.pinduoduo.util.a.d(this) && (str = message0.name) != null) {
            char c = 65535;
            int i = l.i(str);
            if (i != -1548118276) {
                if (i == 1979581596 && l.R(str, BotMessageConstants.APP_EXIT)) {
                    c = 1;
                }
            } else if (l.R(str, BotMessageConstants.PAGE_REMOVE_MESSAGE)) {
                c = 0;
            }
            if (c != 0) {
                if (c == 1) {
                    int i2 = this.ay;
                    if (i2 == 1 || i2 == 6) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Mh", "0");
                        NavigatorHelper.a().f();
                        return;
                    }
                    return;
                }
                return;
            }
            JSONObject jSONObject = message0.payload;
            if (jSONObject != null && jSONObject.optInt("page_hash") == this.S) {
                if (jSONObject.optBoolean("page_remove_direct")) {
                    this.aL = true;
                }
                try {
                    finish();
                    overridePendingTransition(0, 0);
                } catch (Throwable th) {
                    Logger.e("Pdd.NewPageActivity", th);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.web.activity.BaseWebActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.xunmeng.pinduoduo.api_router.a.a.a().f(this.Q);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        ForwardProps forwardProps;
        String str;
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            ForwardProps forwardProps2 = this.f6026a;
            if (forwardProps2 != null) {
                str = forwardProps2.toString();
            } else {
                str = "onSaveInstanceState props is null";
            }
            PLog.logI("Pdd.NewPageActivitysave", str, "0");
        }
        if (bundle != null && (forwardProps = this.f6026a) != null) {
            bundle.putSerializable("KEY_STATE_PROP", forwardProps);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.xunmeng.pdd_av_foundation.a.a.f();
    }

    @Override // com.xunmeng.pinduoduo.interfaces.r
    public boolean x() {
        if (!m() || !q.a(this.aM) || this.aD == 0) {
            return false;
        }
        return true;
    }

    public void z() {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.PddUI).post("NewPageActivity#onChange", new Runnable() { // from class: com.xunmeng.pinduoduo.activity.NewPageActivity.5
            @Override // java.lang.Runnable
            public void run() {
                int i;
                NewPageActivity.this.aP = -1;
                View view = NewPageActivity.this.L;
                if (NewPageActivity.this.isAddStatusPlaceHolder()) {
                    NewPageActivity newPageActivity = NewPageActivity.this;
                    i = newPageActivity.bq(newPageActivity.L);
                } else {
                    i = 0;
                }
                view.setPadding(0, i, 0, 0);
                NewPageActivity newPageActivity2 = NewPageActivity.this;
                newPageActivity2.changeStatusBarColor(newPageActivity2.J, NewPageActivity.this.K);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_swipe.a
    public void o(com.xunmeng.pinduoduo.app_swipe.a.b bVar) {
        this.aC = bVar;
    }

    public void s(a aVar) {
        this.r = aVar;
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public void setBackgroundColor(int i) {
        this.az = i;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.p
    public void v(int i) {
        this.aM = i;
    }

    @Override // com.xunmeng.pinduoduo.web.activity.BaseWebActivity
    public long A() {
        return this.aO;
    }

    @Override // com.xunmeng.pinduoduo.app_swipe.a
    public Activity b() {
        return this;
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public String getReturnUrl() {
        return this.aT;
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    protected boolean isPageStackInBase() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_swipe.a
    public boolean n() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.p
    public int w() {
        return this.aM;
    }
}
