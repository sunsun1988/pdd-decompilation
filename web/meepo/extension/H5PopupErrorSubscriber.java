package com.xunmeng.pinduoduo.web.meepo.extension;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceRequest;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.NavigatorHelper;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.meepo.core.event.OnActivityFinishEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnLoadUrlEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnReceivedErrorEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnWebMountedEvent;
import com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.meepo.event.OnBackPressEvent;
import java.util.Iterator;
import java.util.List;
import mecox.webkit.WebResourceError;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class H5PopupErrorSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnActivityFinishEvent, OnLoadUrlEvent, OnReceivedErrorEvent, OnWebMountedEvent, ShouldOverrideUrlLoadingEvent, OnBackPressEvent {
    private int activityStyle;
    private List<String> errorBlackList;
    private List<ErrorTimeoutConfig> timeoutConfigs;
    private Object timeoutToken = new Object();
    private boolean hasFailed = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public class ErrorTimeoutConfig {
        @SerializedName("timeout")
        private int timeout = 5000;
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        private String url;

        private ErrorTimeoutConfig() {
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnLoadUrlEvent
    public void onLoadUrl(final String str) {
        this.hasFailed = false;
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).removeCallbacksAndMessages(this.timeoutToken);
        if (shouldCloseWhenError(str)) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00075TY\u0005\u0007%s", "0", Integer.valueOf(getTimeout(str)));
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).postAtTime("H5PopupErrorSubscriber#loadingTimeout", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.web.meepo.extension.c

                /* renamed from: a  reason: collision with root package name */
                private final H5PopupErrorSubscriber f26016a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f26016a.lambda$onLoadUrl$0$H5PopupErrorSubscriber(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f26016a = this;
                    this.b = str;
                }
            }, this.timeoutToken, getTimeout(str) + SystemClock.uptimeMillis());
        }
    }

    private void fireError(int i, String str) {
        Logger.logE("Popup.H5PopupErrorSubscriber", "fire error: " + str, "0");
        this.hasFailed = true;
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).removeCallbacksAndMessages(this.timeoutToken);
        ICommonCallBack<JSONObject> completeCallback = getCompleteCallback();
        if (completeCallback == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075V7", "0");
            return;
        }
        com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
        aVar.a("error", str);
        completeCallback.invoke(i, aVar.f());
        View view = this.page.l().getView();
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 4);
        }
    }

    private boolean isCloseWhenError() {
        return com.xunmeng.pinduoduo.web_util.n.a(this.page.l(), "close_when_error", true);
    }

    private boolean isMaskPage() {
        if (this.page == null) {
            return false;
        }
        int i = this.activityStyle;
        if ((i != 1 && i != -10) || !(this.page.n() instanceof com.xunmeng.pinduoduo.web.i)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onLoadUrl$0$H5PopupErrorSubscriber(String str) {
        fireError(630602, "loading timeout: " + getTimeout(str));
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnActivityFinishEvent
    public void onActivityFinish() {
        Logger.logD(com.pushsdk.a.d, "\u0005\u00075Ur", "0");
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).removeCallbacksAndMessages(this.timeoutToken);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
        this.activityStyle = this.page.w().l("PAGE_STYLE", 0);
        this.errorBlackList = JSONFormatUtils.fromJson2List(com.xunmeng.pinduoduo.apollo.a.l().y("popup.error_black_list", "[\"app_cash_coupon_popup.html\", \"app_unpayed_alarm.html\"]"), String.class);
        this.timeoutConfigs = JSONFormatUtils.fromJson2List(com.xunmeng.pinduoduo.apollo.a.l().y("popup.error_timeout_config", "[]"), ErrorTimeoutConfig.class);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnReceivedErrorEvent
    public void onReceivedError(int i, String str, String str2) {
        if (!this.hasFailed && TextUtils.equals(str2, this.page.o()) && shouldCloseWhenError(this.page.o())) {
            fireError(630601, "received error, code: " + i + ", desc: " + str);
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnReceivedErrorEvent
    public void onReceivedError(WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (!this.hasFailed && isMaskPage() && TextUtils.equals(webResourceRequest.getUrl().toString(), this.page.o()) && shouldCloseWhenError(this.page.o())) {
            fireError(630601, "received error, code: " + webResourceError.getErrorCode() + ", desc: " + ((Object) webResourceError.getDescription()));
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnWebMountedEvent
    public boolean onWebMounted() {
        Logger.logD(com.pushsdk.a.d, "\u0005\u00075Up", "0");
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).removeCallbacksAndMessages(this.timeoutToken);
        return false;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent
    public boolean shouldOverrideUrlLoading(WebResourceRequest webResourceRequest) {
        if (!this.hasFailed && isMaskPage() && com.xunmeng.pinduoduo.web_url_handler.b.a.n(webResourceRequest.getUrl().toString())) {
            fireError(630603, "redirect to index");
            return false;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent
    public boolean shouldOverrideUrlLoading(String str) {
        if (!this.hasFailed && isMaskPage() && com.xunmeng.pinduoduo.web_url_handler.b.a.n(str)) {
            fireError(630603, "redirect to index");
            return false;
        }
        return false;
    }

    private ICommonCallBack<JSONObject> getCompleteCallback() {
        ForwardProps forwardProps;
        Bundle arguments = getPage().l().getArguments();
        if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null && !TextUtils.isEmpty(forwardProps.getProps())) {
            try {
                return NavigatorHelper.a().c(new JSONObject(forwardProps.getProps()).optJSONObject("extra").getString("complete"));
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                return null;
            }
        }
        return null;
    }

    private int getTimeout(String str) {
        if (com.xunmeng.pinduoduo.popup.base.a.d()) {
            return 86400000;
        }
        if (com.xunmeng.pinduoduo.popup.base.a.b.a().b() == 0) {
            return 15000;
        }
        String lastPathSegment = com.xunmeng.pinduoduo.aop_defensor.r.a(str).getLastPathSegment();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.timeoutConfigs);
        while (V.hasNext()) {
            ErrorTimeoutConfig errorTimeoutConfig = (ErrorTimeoutConfig) V.next();
            if (TextUtils.equals(errorTimeoutConfig.url, lastPathSegment)) {
                if (errorTimeoutConfig.timeout <= 0) {
                    return 5000;
                }
                return errorTimeoutConfig.timeout;
            }
        }
        return 5000;
    }

    private boolean hitUrl(String str) {
        String lastPathSegment = com.xunmeng.pinduoduo.aop_defensor.r.a(str).getLastPathSegment();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.errorBlackList);
        while (V.hasNext()) {
            if (TextUtils.equals((String) V.next(), lastPathSegment)) {
                return false;
            }
        }
        return true;
    }

    private boolean shouldCloseWhenError(String str) {
        if (isMaskPage() && hitUrl(str) && isCloseWhenError()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.web.meepo.event.OnBackPressEvent
    public boolean onBackPressed() {
        if (isMaskPage() && com.xunmeng.pinduoduo.apollo.a.l().s("ab_mask_web_back_press_handle_by_subscriber", true)) {
            NavigatorHelper.a().d();
            getPage().n().finish();
            return true;
        }
        return false;
    }
}
