package com.xunmeng.pinduoduo.lego.v8.core;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.lego.v8.list.LegoV8ListView;
import com.xunmeng.pinduoduo.lego.v8.view.LegoNestedScrollContainer;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.event.OnLoadUrlEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OverrideUrlLoadingResultEvent;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.meepo.core.model.HeaderRefreshConfig;
import com.xunmeng.pinduoduo.meepo.core.model.RichTitleBarEntity;
import com.xunmeng.pinduoduo.meepo.core.model.TitleBarEntity;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.web.meepo.ui.titlebar.MenuEntityList;
import com.xunmeng.pinduoduo.widget.CustomWebView;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class LegoAMUIControl extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnLoadUrlEvent, OverrideUrlLoadingResultEvent, com.xunmeng.pinduoduo.web.modules.listener.a {
    private int activityStyle;
    private ICommonCallBack backPressCallback;
    public Fragment hostFragment;
    private c legoContext;
    private com.xunmeng.pinduoduo.interfaces.v mClientObserver;
    private float mScrollAlpha = 0.0f;
    private com.xunmeng.pinduoduo.widget.nested.a.c onScrollChangedListener;
    public Page page;

    private void removeCallback() {
        this.onScrollChangedListener = null;
        this.backPressCallback = null;
    }

    private void startAnimation(float f, float f2) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.setDuration(300L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.lego.v8.core.LegoAMUIControl.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float a2 = com.xunmeng.pinduoduo.web_util.b.a(com.xunmeng.pinduoduo.aop_defensor.p.d((Float) valueAnimator.getAnimatedValue()));
                int a3 = com.xunmeng.pinduoduo.x.a.a(LegoAMUIControl.this.page.u().r().e(), a2);
                LegoAMUIControl.this.page.u().r().o(a2);
                LegoAMUIControl.this.page.u().r().d(a3);
                LegoAMUIControl.this.page.u().r().g(a3);
            }
        });
        ofFloat.start();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OverrideUrlLoadingResultEvent
    public void overrideUrlLoadingResult(String str, boolean z) {
        com.xunmeng.pinduoduo.lego.log.d.g("AMUIControl", "overrideUrlLoadingResult, url: %s, isOverride: %b", str, Boolean.valueOf(z));
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_disable_clean_back_callback_4820", false)) {
            com.xunmeng.pinduoduo.lego.log.d.f("AMUIControl", "ab disable return");
        } else if (z) {
            com.xunmeng.pinduoduo.lego.log.d.g("AMUIControl", "not handle override, url: %s", str);
        } else {
            com.xunmeng.pinduoduo.lego.log.d.f("AMUIControl", "remove callback when url change");
            removeCallback();
        }
    }

    public int processScroll(int i, int i2, int i3, double d, double d2, int i4, com.xunmeng.pinduoduo.web.config.a aVar) {
        double displayDensity = i / ScreenUtil.getDisplayDensity();
        Double.isNaN(displayDensity);
        int i5 = (int) (displayDensity + 0.5d);
        if (i5 <= i2) {
            float f = (float) d;
            this.mScrollAlpha = f;
            setTitleBarAlpha(f);
            return 1;
        } else if (i5 >= i3) {
            float f2 = (float) d2;
            this.mScrollAlpha = f2;
            setTitleBarAlpha(f2);
            return 3;
        } else if (i4 == 1) {
            double d3 = i5 - i2;
            Double.isNaN(d3);
            double d4 = i3 - i2;
            Double.isNaN(d4);
            float f3 = (float) (d + ((d3 * (d2 - d)) / d4));
            this.mScrollAlpha = f3;
            setTitleBarAlpha(f3);
            return 2;
        } else {
            return 2;
        }
    }

    private boolean check(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return true;
        }
        return false;
    }

    private void initNavbarSetting(int i, boolean z) {
        this.page.u().r().j(i);
        this.page.u().r().i(i);
        this.page.u().r().f(z);
    }

    private void setTitleBarAlpha(float f) {
        this.page.u().r().o(f);
        int a2 = com.xunmeng.pinduoduo.x.a.a(this.page.u().r().e(), f);
        this.page.u().r().d(a2);
        this.page.u().r().g(a2);
    }

    @JsInterface
    public void allowWebViewPause(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
        } else {
            iCommonCallBack.invoke(0, null);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void disablePullReload(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        this.page.u().d();
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void disableSwipeBack(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        this.page.w().a("SUPPORT_SWIPE_BACK", false);
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void enablePullReload(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        this.page.u().c();
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void enableSwipeBack(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        this.page.w().a("SUPPORT_SWIPE_BACK", true);
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void getNavigationHeight(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        int statusBarHeight = ScreenUtil.getStatusBarHeight(bridgeRequest.getContext());
        jSONObject.put("navigation_height", (ScreenUtil.dip2px(46.0f) + statusBarHeight) / ScreenUtil.getDisplayDensity());
        jSONObject.put("statusbar_height", statusBarHeight / ScreenUtil.getDisplayDensity());
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void hideLoading(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws Exception {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        this.page.u().m();
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void hideNavigationBar(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        if (this.activityStyle != 3) {
            com.xunmeng.pinduoduo.meepo.core.base.b u = this.page.u().u();
            if (u != null) {
                Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(u.r(), "NavBarFlag");
                if (h instanceof Runnable) {
                    HandlerBuilder.getMainHandler(ThreadBiz.Lego).removeCallbacks((Runnable) h);
                    u.r().remove("NavBarFlag");
                }
            }
            this.page.u().r().k();
        }
        iCommonCallBack.invoke(0, null);
    }

    @Override // com.xunmeng.pinduoduo.web.modules.listener.a
    public boolean onBackPressed() {
        ICommonCallBack iCommonCallBack = this.backPressCallback;
        if (iCommonCallBack == null) {
            return false;
        }
        iCommonCallBack.invoke(0, null);
        return true;
    }

    @JsInterface
    public void onMeasured(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
        } else {
            iCommonCallBack.invoke(0, null);
        }
    }

    @JsInterface
    public void setBackButton(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback("callback");
        if (this.activityStyle != 3) {
            com.xunmeng.pinduoduo.lego.log.d.g("AMUIControl", "set backPressCallback: %s", optBridgeCallback);
            this.backPressCallback = optBridgeCallback;
        }
        com.xunmeng.pinduoduo.lego.log.d.f("AMUIControl", "set back button");
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void setBackground(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        if (this.hostFragment.isAdded()) {
            try {
                this.page.u().h(Color.parseColor(bridgeRequest.getData().optString("background_color")));
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                com.xunmeng.pinduoduo.lego.log.d.f("AMUIControl", com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            }
        }
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void setHeaderRefresh(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
        } else if (bridgeRequest.has("type")) {
            this.page.u().e((HeaderRefreshConfig) JSONFormatUtils.fromJson(bridgeRequest.getData(), HeaderRefreshConfig.class));
            iCommonCallBack.invoke(0, null);
        } else {
            iCommonCallBack.invoke(60003, null);
        }
    }

    @JsInterface(threadMode = JsThreadMode.DEFAULT)
    public void setHorizontalScroll(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        if (data != null) {
            int optInt = data.optInt("direction", 0);
            if (this.page.i() instanceof CustomWebView) {
                ((CustomWebView) this.page.i()).setHorizontalScroll(optInt);
            }
        }
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void setLeftBarButtons(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
        } else if (this.activityStyle != 3) {
            this.page.u().r().b(((MenuEntityList) JSONFormatUtils.fromJson(bridgeRequest.getData(), MenuEntityList.class)).getButtons(), bridgeRequest.getJsCore());
            iCommonCallBack.invoke(0, null);
        } else {
            iCommonCallBack.invoke(60000, null);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void setNaviBarColor(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        try {
            int parseColor = Color.parseColor(bridgeRequest.optString("color"));
            this.page.u().r().o(1.0f);
            this.page.u().r().d(parseColor);
            iCommonCallBack.invoke(0, null);
        } catch (Exception e) {
            iCommonCallBack.invoke(60000, null);
            this.legoContext.bw().e("AMUIControl", com.xunmeng.pinduoduo.aop_defensor.l.s(e));
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void setNaviBarTintColor(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        String optString = bridgeRequest.optString("color");
        if (optString == null) {
            iCommonCallBack.invoke(60003, null);
            return;
        }
        this.page.u().r().i(com.xunmeng.pinduoduo.aop_defensor.h.a(optString));
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void setNavigationBarColor(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        if (data != null) {
            String optString = data.optString("navigation_bar_color", com.pushsdk.a.d);
            if (TextUtils.isEmpty(optString)) {
                return;
            }
            if (!optString.startsWith("#")) {
                optString = "#" + optString;
            }
            com.xunmeng.pinduoduo.util.af.d(this.page.n(), com.xunmeng.pinduoduo.aop_defensor.h.a(optString));
        }
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void setRichTitle(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        if (this.activityStyle != 3) {
            this.page.u().r().r((RichTitleBarEntity) JSONFormatUtils.fromJson(bridgeRequest.getData(), RichTitleBarEntity.class));
        }
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void setRightBarButtons(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
        } else if (this.activityStyle != 3) {
            this.page.u().r().c(((MenuEntityList) JSONFormatUtils.fromJson(bridgeRequest.getData(), MenuEntityList.class)).getButtons(), bridgeRequest.getJsCore());
            iCommonCallBack.invoke(0, null);
        } else {
            iCommonCallBack.invoke(60000, null);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void setRollingAlpha(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
        } else {
            setRollingAlpha(bridgeRequest.getData(), iCommonCallBack);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.aimi.android.common.callback.ICommonCallBack] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v28, types: [com.aimi.android.common.callback.ICommonCallBack] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public void setRollingAlpha(JSONObject jSONObject, ICommonCallBack<JSONObject> iCommonCallBack) {
        com.xunmeng.pinduoduo.lego.v8.component.a aVar;
        String str;
        ICommonCallBack<JSONObject> iCommonCallBack2;
        LegoAMUIControl legoAMUIControl;
        String str2;
        double d;
        String str3;
        int i;
        final int i2;
        boolean z;
        boolean z2;
        ICommonCallBack<JSONObject> iCommonCallBack3;
        com.xunmeng.pinduoduo.lego.v8.component.a aVar2;
        com.xunmeng.pinduoduo.lego.v8.component.a aVar3;
        String str4;
        boolean z3;
        ICommonCallBack<JSONObject> iCommonCallBack4;
        if (!checkCustomNavSupport()) {
            iCommonCallBack.invoke(60001, null);
            com.xunmeng.pinduoduo.lego.log.d.f("AMUIControl", "not support");
        } else if (!new com.xunmeng.pinduoduo.web.n.a(this.page.o()).b()) {
            iCommonCallBack.invoke(60001, null);
            com.xunmeng.pinduoduo.lego.log.d.f("AMUIControl", "not rolling nav bar");
        } else {
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray(AnimationItem.TYPE_ALPHA);
                try {
                    if (optJSONArray != null) {
                        iCommonCallBack2 = 2;
                        if (optJSONArray.length() == 2) {
                            JSONArray optJSONArray2 = jSONObject.optJSONArray("offset");
                            if (optJSONArray2 != null && optJSONArray2.length() == 2) {
                                JSONArray optJSONArray3 = jSONObject.optJSONArray("btn_style");
                                if (optJSONArray3 != null && optJSONArray3.length() == 2) {
                                    JSONArray optJSONArray4 = jSONObject.optJSONArray("status_bar_style");
                                    try {
                                        try {
                                            if (optJSONArray4 != null) {
                                                try {
                                                    if (optJSONArray4.length() == 2) {
                                                        double optDouble = optJSONArray.optDouble(0);
                                                        final double optDouble2 = optJSONArray.optDouble(1);
                                                        final int optInt = optJSONArray2.optInt(0);
                                                        final int optInt2 = optJSONArray2.optInt(1);
                                                        int parseColor = Color.parseColor(optJSONArray3.optString(0));
                                                        int parseColor2 = Color.parseColor(optJSONArray3.optString(1));
                                                        final int optInt3 = optJSONArray4.optInt(0);
                                                        final int optInt4 = optJSONArray4.optInt(1);
                                                        int optInt5 = jSONObject.optInt("height", -1);
                                                        if (optInt5 == -1) {
                                                            iCommonCallBack.invoke(60003, null);
                                                            this.legoContext.bw().e("AMUIControl", "height params error:  height=" + optInt5);
                                                        } else {
                                                            final int optInt6 = jSONObject.optInt("continuous", 0);
                                                            if (optInt6 != 0 && optInt6 != 1) {
                                                                this.legoContext.bw().e("AMUIControl", "continuous params error:  continuous=" + optInt6);
                                                            } else {
                                                                final com.xunmeng.pinduoduo.web.config.a aVar4 = new com.xunmeng.pinduoduo.web.config.a();
                                                                this.mScrollAlpha = (float) optDouble;
                                                                try {
                                                                    if (optInt == 0) {
                                                                        d = optDouble;
                                                                        try {
                                                                            processBoundaryScene(aVar4, 1, optDouble, optDouble2, parseColor, parseColor2, optInt3, optInt4, 0, optInt6);
                                                                            if (optInt3 == 0) {
                                                                                z3 = true;
                                                                            } else {
                                                                                z3 = false;
                                                                            }
                                                                            initNavbarSetting(parseColor, z3);
                                                                            str3 = "AMUIControl";
                                                                            i2 = parseColor2;
                                                                            i = parseColor;
                                                                        } catch (Exception e) {
                                                                            e = e;
                                                                            iCommonCallBack2 = iCommonCallBack;
                                                                            str = "AMUIControl";
                                                                            legoAMUIControl = this;
                                                                            aVar = null;
                                                                            iCommonCallBack2.invoke(60000, aVar);
                                                                            legoAMUIControl.legoContext.bw().e(str, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                                                                            return;
                                                                        }
                                                                    } else {
                                                                        d = optDouble;
                                                                        if (optInt >= 0 || optInt2 <= 0) {
                                                                            str3 = "AMUIControl";
                                                                            i = parseColor;
                                                                            if (optInt2 <= 0) {
                                                                                processBoundaryScene(aVar4, 3, d, optDouble2, i, parseColor2, optInt3, optInt4, 0, optInt6);
                                                                                i2 = parseColor2;
                                                                                if (optInt4 == 0) {
                                                                                    z = true;
                                                                                } else {
                                                                                    z = false;
                                                                                }
                                                                                initNavbarSetting(i2, z);
                                                                            }
                                                                        } else {
                                                                            str3 = "AMUIControl";
                                                                            i = parseColor;
                                                                            processBoundaryScene(aVar4, 2, d, optDouble2, parseColor, parseColor2, optInt3, optInt4, 0, optInt6);
                                                                            if (optInt3 == 0) {
                                                                                z2 = true;
                                                                            } else {
                                                                                z2 = false;
                                                                            }
                                                                            initNavbarSetting(i, z2);
                                                                        }
                                                                        i2 = parseColor2;
                                                                    }
                                                                    try {
                                                                        if (this.onScrollChangedListener != null && (this.page.i() instanceof CustomWebView)) {
                                                                            ((CustomWebView) this.page.i()).aa(this.onScrollChangedListener);
                                                                            aVar2 = null;
                                                                            try {
                                                                                this.onScrollChangedListener = null;
                                                                            } catch (Exception e2) {
                                                                                e = e2;
                                                                                iCommonCallBack2 = iCommonCallBack;
                                                                                aVar = aVar2;
                                                                                legoAMUIControl = this;
                                                                                str = str3;
                                                                                iCommonCallBack2.invoke(60000, aVar);
                                                                                legoAMUIControl.legoContext.bw().e(str, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                                                                                return;
                                                                            }
                                                                        } else {
                                                                            aVar2 = null;
                                                                        }
                                                                        try {
                                                                            WeakReference<com.xunmeng.pinduoduo.lego.v8.component.a> aD = this.legoContext.aD();
                                                                            if (aD != null) {
                                                                                aVar3 = aD.get();
                                                                            } else {
                                                                                aVar3 = aVar2;
                                                                            }
                                                                            if (aD == null) {
                                                                                str4 = str3;
                                                                                try {
                                                                                    this.legoContext.bw().e(str4, "未找到主list，是不是没有设置keyList属性，或者主list还未渲染？");
                                                                                } catch (Exception e3) {
                                                                                    e = e3;
                                                                                    iCommonCallBack2 = iCommonCallBack;
                                                                                    str = str4;
                                                                                    aVar = aVar2;
                                                                                    legoAMUIControl = this;
                                                                                    iCommonCallBack2.invoke(60000, aVar);
                                                                                    legoAMUIControl.legoContext.bw().e(str, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                                                                                    return;
                                                                                }
                                                                            } else {
                                                                                str4 = str3;
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    if (aVar3 instanceof com.xunmeng.pinduoduo.lego.v8.component.am) {
                                                                                        try {
                                                                                            final double d2 = d;
                                                                                            String str5 = str4;
                                                                                            final int i3 = i;
                                                                                            str2 = str5;
                                                                                            ((LegoV8ListView) aVar3.getView()).o(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.lego.v8.core.LegoAMUIControl.1
                                                                                                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                                                                                                public void onScrolled(RecyclerView recyclerView, int i4, int i5) {
                                                                                                    int i6;
                                                                                                    super.onScrolled(recyclerView, i4, i5);
                                                                                                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                                                                                                    if (layoutManager instanceof VirtualLayoutManager) {
                                                                                                        i6 = ((VirtualLayoutManager) layoutManager).F();
                                                                                                    } else {
                                                                                                        i6 = 0;
                                                                                                    }
                                                                                                    try {
                                                                                                        LegoAMUIControl.this.processBoundaryScene(aVar4, LegoAMUIControl.this.processScroll(i6, optInt, optInt2, d2, optDouble2, optInt6, new com.xunmeng.pinduoduo.web.config.a()), d2, optDouble2, i3, i2, optInt3, optInt4, optInt, optInt6);
                                                                                                    } catch (Exception e4) {
                                                                                                        ThrowableExtension.printStackTrace(e4);
                                                                                                    }
                                                                                                }
                                                                                            });
                                                                                        } catch (Exception e4) {
                                                                                            e = e4;
                                                                                            legoAMUIControl = this;
                                                                                            iCommonCallBack2 = iCommonCallBack;
                                                                                            str = str4;
                                                                                            aVar = aVar2;
                                                                                            iCommonCallBack2.invoke(60000, aVar);
                                                                                            legoAMUIControl.legoContext.bw().e(str, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                                                                                            return;
                                                                                        }
                                                                                    } else {
                                                                                        str2 = str4;
                                                                                        try {
                                                                                            if (aVar3 instanceof com.xunmeng.pinduoduo.lego.v8.component.v) {
                                                                                                View view = aVar3.getView();
                                                                                                if (view instanceof LegoNestedScrollContainer) {
                                                                                                    final double d3 = d;
                                                                                                    final int i4 = i;
                                                                                                    ((LegoNestedScrollContainer) view).G(new com.xunmeng.pinduoduo.widget.nested.a.c() { // from class: com.xunmeng.pinduoduo.lego.v8.core.LegoAMUIControl.2
                                                                                                        @Override // com.xunmeng.pinduoduo.widget.nested.a.c
                                                                                                        public void onScrollChanged(int i5, int i6, int i7, int i8) {
                                                                                                            try {
                                                                                                                LegoAMUIControl.this.processBoundaryScene(aVar4, LegoAMUIControl.this.processScroll(i6, optInt, optInt2, d3, optDouble2, optInt6, new com.xunmeng.pinduoduo.web.config.a()), d3, optDouble2, i4, i2, optInt3, optInt4, optInt, optInt6);
                                                                                                            } catch (Exception e5) {
                                                                                                                ThrowableExtension.printStackTrace(e5);
                                                                                                            }
                                                                                                        }
                                                                                                    });
                                                                                                }
                                                                                            }
                                                                                            iCommonCallBack2 = iCommonCallBack;
                                                                                            aVar = null;
                                                                                            iCommonCallBack2.invoke(0, null);
                                                                                        } catch (Exception e5) {
                                                                                            e = e5;
                                                                                            iCommonCallBack2 = iCommonCallBack;
                                                                                            aVar = null;
                                                                                            legoAMUIControl = this;
                                                                                            iCommonCallBack2 = iCommonCallBack2;
                                                                                            str = str2;
                                                                                            iCommonCallBack2.invoke(60000, aVar);
                                                                                            legoAMUIControl.legoContext.bw().e(str, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                    iCommonCallBack2 = iCommonCallBack;
                                                                                    aVar = null;
                                                                                    iCommonCallBack2.invoke(0, null);
                                                                                } catch (Exception e6) {
                                                                                    e = e6;
                                                                                    legoAMUIControl = this;
                                                                                    iCommonCallBack2 = iCommonCallBack;
                                                                                    str = str2;
                                                                                    aVar = null;
                                                                                    iCommonCallBack2.invoke(60000, aVar);
                                                                                    legoAMUIControl.legoContext.bw().e(str, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                                                                                    return;
                                                                                }
                                                                            } catch (Exception e7) {
                                                                                e = e7;
                                                                                iCommonCallBack2 = iCommonCallBack;
                                                                                aVar = aVar2;
                                                                                legoAMUIControl = this;
                                                                                str = str4;
                                                                            }
                                                                        } catch (Exception e8) {
                                                                            e = e8;
                                                                            iCommonCallBack3 = iCommonCallBack;
                                                                            aVar = aVar2;
                                                                            legoAMUIControl = this;
                                                                            iCommonCallBack2 = iCommonCallBack3;
                                                                            str = str3;
                                                                            iCommonCallBack2.invoke(60000, aVar);
                                                                            legoAMUIControl.legoContext.bw().e(str, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                                                                            return;
                                                                        }
                                                                    } catch (Exception e9) {
                                                                        e = e9;
                                                                        iCommonCallBack3 = iCommonCallBack;
                                                                        aVar = null;
                                                                    }
                                                                } catch (Exception e10) {
                                                                    e = e10;
                                                                    iCommonCallBack2 = iCommonCallBack;
                                                                    legoAMUIControl = this;
                                                                    str = str3;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    aVar = null;
                                                    iCommonCallBack2 = iCommonCallBack;
                                                    legoAMUIControl = this;
                                                    str = "AMUIControl";
                                                }
                                            }
                                            str = str2;
                                            legoAMUIControl.legoContext.bw().e(str, "status bar style params error:  status_bar_style=" + optJSONArray4);
                                            iCommonCallBack2 = iCommonCallBack4;
                                        } catch (Exception e12) {
                                            e = e12;
                                            iCommonCallBack2 = iCommonCallBack4;
                                            str = str2;
                                            iCommonCallBack2.invoke(60000, aVar);
                                            legoAMUIControl.legoContext.bw().e(str, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                                            return;
                                        }
                                        aVar = null;
                                        str2 = "AMUIControl";
                                        iCommonCallBack4 = iCommonCallBack;
                                        iCommonCallBack4.invoke(60003, null);
                                        legoAMUIControl = this;
                                    } catch (Exception e13) {
                                        e = e13;
                                    }
                                } else {
                                    aVar = null;
                                    str = "AMUIControl";
                                    ICommonCallBack<JSONObject> iCommonCallBack5 = iCommonCallBack;
                                    legoAMUIControl = this;
                                    iCommonCallBack5.invoke(60003, null);
                                    legoAMUIControl.legoContext.bw().e(str, "btn style params error:  btn_style=" + optJSONArray3);
                                    iCommonCallBack2 = iCommonCallBack5;
                                }
                            } else {
                                aVar = null;
                                str = "AMUIControl";
                                ICommonCallBack<JSONObject> iCommonCallBack6 = iCommonCallBack;
                                legoAMUIControl = this;
                                iCommonCallBack6.invoke(60003, null);
                                legoAMUIControl.legoContext.bw().e(str, "offset params error:  offsets=" + optJSONArray2);
                                iCommonCallBack2 = iCommonCallBack6;
                            }
                        }
                    }
                    aVar = null;
                    str = "AMUIControl";
                    ICommonCallBack<JSONObject> iCommonCallBack7 = iCommonCallBack;
                    legoAMUIControl = this;
                    iCommonCallBack7.invoke(60003, null);
                    legoAMUIControl.legoContext.bw().e(str, "alpha params error:  alpha=" + optJSONArray);
                    iCommonCallBack2 = iCommonCallBack7;
                } catch (Exception e14) {
                    e = e14;
                }
            } catch (Exception e15) {
                e = e15;
                aVar = null;
                str = "AMUIControl";
                iCommonCallBack2 = iCommonCallBack;
            }
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void setStatusBarTextColor(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        boolean z;
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        try {
            boolean equals = "1".equals(bridgeRequest.optString("color"));
            com.xunmeng.pinduoduo.meepo.core.base.m r = this.page.u().r();
            if (!equals) {
                z = true;
            } else {
                z = false;
            }
            r.f(z);
            iCommonCallBack.invoke(0, null);
        } catch (Exception e) {
            iCommonCallBack.invoke(60000, null);
            this.legoContext.bw().e("AMUIControl", com.xunmeng.pinduoduo.aop_defensor.l.s(e));
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void setTitle(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        if (this.activityStyle != 3) {
            this.page.u().r().q((TitleBarEntity) JSONFormatUtils.fromJson(bridgeRequest.getData(), TitleBarEntity.class));
        }
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.DEFAULT)
    public void setVerticalScroll(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        int optInt = bridgeRequest.optInt("direction", 0);
        if (this.page.i() instanceof CustomWebView) {
            ((CustomWebView) this.page.i()).setVerticalScroll(optInt);
            iCommonCallBack.invoke(0, null);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Nl", "0");
        iCommonCallBack.invoke(60000, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void showLoading(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws Exception {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        String str = "message";
        String optString = bridgeRequest.optString("message");
        String optString2 = bridgeRequest.optString("loading_style", "1");
        optString2.hashCode();
        if (!optString2.equals("2")) {
            str = "transparent";
        } else if (TextUtils.isEmpty(optString)) {
            str = "black";
        }
        this.page.u().l(optString, str);
        iCommonCallBack.invoke(0, null);
        com.xunmeng.pinduoduo.lego.log.d.h("AMUIControl", "msg = " + optString);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void showNavigationBar(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        if (this.activityStyle != 3) {
            this.page.u().r().l();
        }
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void showToast(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.hostFragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        String optString = bridgeRequest.optString(PayChannel.IconContentVO.TYPE_TEXT);
        com.xunmeng.pinduoduo.lego.log.d.h("AMUIControl", "message = " + optString);
        ToastUtil.showCustomToast(optString);
        iCommonCallBack.invoke(0, null);
    }

    public LegoAMUIControl(Page page, c cVar) {
        this.hostFragment = page.l();
        this.page = page;
        this.activityStyle = page.w().l("PAGE_STYLE", 0);
        this.legoContext = cVar;
    }

    private boolean checkCustomNavSupport() {
        return com.xunmeng.pinduoduo.web.n.a.g();
    }

    public void processBoundaryScene(com.xunmeng.pinduoduo.web.config.a aVar, int i, double d, double d2, int i2, int i3, int i4, int i5, int i6, int i7) {
        if (aVar.f25947a != i) {
            com.xunmeng.pinduoduo.lego.log.d.f("AMUIControl", "newStatus=" + i);
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.page.u().r().f(i5 == 0);
                        StringBuilder sb = new StringBuilder();
                        sb.append("darkTheme2: ");
                        sb.append(i5 == 0);
                        com.xunmeng.pinduoduo.lego.log.d.f("AMUIControl", sb.toString());
                        this.page.u().r().j(i3);
                        this.page.u().r().i(i3);
                        float f = (float) d2;
                        setTitleBarAlpha(f);
                        if (i7 == 0 && aVar.c() != 3) {
                            aVar.b = 3;
                            startAnimation((float) d, f);
                            this.page.u().r().o(1.0f);
                        }
                    }
                } else if (i7 == 1) {
                    this.page.u().r().j(i2);
                    this.page.u().r().i(i2);
                    setTitleBarAlpha(this.mScrollAlpha);
                    if (aVar.f25947a == 3) {
                        this.page.u().r().f(i4 == 0);
                    }
                }
            } else {
                this.page.u().r().f(i4 == 0);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("darkTheme: ");
                sb2.append(i4 == 0);
                com.xunmeng.pinduoduo.lego.log.d.f("AMUIControl", sb2.toString());
                if (i7 != 0 || aVar.f25947a == 0 || aVar.c() == 1) {
                    if (i7 == 1 && i6 == 0) {
                        setTitleBarAlpha((float) d);
                        this.page.u().r().j(i2);
                        this.page.u().r().i(i2);
                    }
                } else {
                    aVar.b = 1;
                    startAnimation((float) d2, (float) d);
                    this.page.u().r().o(0.0f);
                }
            }
            aVar.f25947a = i;
        }
    }

    @JsInterface
    public void supportCustomNavigationBar(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) throws JSONException {
        if (!checkCustomNavSupport()) {
            iCommonCallBack.invoke(0, new JSONObject().put("enable", 0));
        } else {
            iCommonCallBack.invoke(0, new JSONObject().put("enable", 1));
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnLoadUrlEvent
    public void onLoadUrl(String str) {
        removeCallback();
    }
}
