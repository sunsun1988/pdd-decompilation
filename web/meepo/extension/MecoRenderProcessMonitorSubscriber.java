package com.xunmeng.pinduoduo.web.meepo.extension;

import android.graphics.Bitmap;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnLoadUrlEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnPageStartedEvent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MecoRenderProcessMonitorSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnDestroyEvent, OnLoadUrlEvent, OnPageStartedEvent {
    private Object token;
    private static final boolean enableMecoRenderProcessMonitor = com.xunmeng.pinduoduo.apollo.a.l().s("ab_enable_meco_render_process_monitor_5920", false);
    private static final boolean enableKillMecoRenderProcess = com.xunmeng.pinduoduo.apollo.a.l().s("ab_enable_kill_meco_render_process_5920", false);
    private static final boolean enableHtmlLoadStateCheck = !com.xunmeng.pinduoduo.apollo.a.l().s("ab_disable_html_load_state_check_6160", false);

    private boolean doubleCheckProcessStuck() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Uh", "0");
        if (Looper.myLooper() == Looper.getMainLooper()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075UF", "0");
            return false;
        }
        if (enableHtmlLoadStateCheck) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075UG", "0");
            this.page.T();
            String U = this.page.U();
            if (!TextUtils.equals(U, "READING_RESPONSE")) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075UP\u0005\u0007%s", "0", U);
                return false;
            }
        }
        try {
            if (this.page.i() instanceof FastJsWebView) {
                final FastJsWebView fastJsWebView = (FastJsWebView) this.page.i();
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                ThreadPool.getInstance().uiTask(ThreadBiz.Uno, "MecoRenderProcessMonitorSubscriber#doubleCheckProcessStuck", new Runnable(fastJsWebView, countDownLatch) { // from class: com.xunmeng.pinduoduo.web.meepo.extension.g

                    /* renamed from: a  reason: collision with root package name */
                    private final FastJsWebView f26020a;
                    private final CountDownLatch b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f26020a.b("return 1;", new ValueCallback(this.b) { // from class: com.xunmeng.pinduoduo.web.meepo.extension.h

                            /* renamed from: a  reason: collision with root package name */
                            private final CountDownLatch f26021a;

                            @Override // android.webkit.ValueCallback
                            public void onReceiveValue(Object obj) {
                                this.f26021a.countDown();
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f26021a = r1;
                            }
                        });
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f26020a = fastJsWebView;
                        this.b = countDownLatch;
                    }
                });
                return !countDownLatch.await(500L, TimeUnit.MILLISECONDS);
            }
        } catch (Exception e) {
            Logger.i("Web.MecoRenderProcessMonitorSubscriber", "doubleCheckProcessStuck, e:", e);
        }
        return false;
    }

    private void reportProcessStuck() {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "type", "stuck");
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "url_without_query", com.xunmeng.pinduoduo.web_url_handler.b.a.l(com.android.meco.base.d.b.b));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "core_version", mecox.c.a.h());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "kill_process", String.valueOf(enableKillMecoRenderProcess));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "foreground", String.valueOf(com.xunmeng.pinduoduo.aa.a.a().d()));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "start_by_user", String.valueOf(com.aimi.android.common.build.b.v()));
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, BaseFragment.EXTRA_KEY_PUSH_URL, com.android.meco.base.d.b.b);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "task", com.android.meco.base.d.b.c);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "current_url", this.page.o());
        HashMap hashMap3 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "set_duration", Long.valueOf(com.android.meco.base.d.b.e));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "actual_duration", Long.valueOf(com.android.meco.base.d.b.f));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Vq\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2, hashMap3);
        com.aimi.android.common.cmt.a.a().E(10919L, hashMap, hashMap2, hashMap3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onLoadUrl$0$MecoRenderProcessMonitorSubscriber() {
        if (com.android.meco.base.d.b.f1452a && doubleCheckProcessStuck()) {
            reportProcessStuck();
            if (enableKillMecoRenderProcess) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075VY\u0005\u0007%d", "0", Integer.valueOf(com.android.meco.base.d.b.d));
                Process.killProcess(com.android.meco.base.d.b.d);
                com.android.meco.base.d.b.g(false);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent
    public void onDestroy() {
        if (this.token != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075VB", "0");
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).removeCallbacksAndMessages(this.token);
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnLoadUrlEvent
    public void onLoadUrl(String str) {
        if (enableMecoRenderProcessMonitor && com.xunmeng.pinduoduo.fastjs.utils.j.a() && com.android.meco.base.d.b.f1452a && this.token == null) {
            this.token = new Object();
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).postDelayed("MecoRenderProcessMonitorSubscriber#onLoadUrl", new Runnable(this) { // from class: com.xunmeng.pinduoduo.web.meepo.extension.f

                /* renamed from: a  reason: collision with root package name */
                private final MecoRenderProcessMonitorSubscriber f26019a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f26019a.lambda$onLoadUrl$0$MecoRenderProcessMonitorSubscriber();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f26019a = this;
                }
            }, this.token, 4000L);
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnPageStartedEvent
    public void onPageStarted(String str, Bitmap bitmap) {
        if (this.token != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Vr", "0");
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).removeCallbacksAndMessages(this.token);
        }
        com.android.meco.base.d.b.g(false);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }
}
