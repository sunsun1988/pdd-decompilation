package com.xunmeng.pinduoduo.web.recordreport;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.event.OnBeforeDestroyEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnPageFinishedEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnPagePullToRefreshEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnReceivedErrorEvent;
import com.xunmeng.pinduoduo.meepo.core.message.PageTimeStampRecord;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.prerender.PreRenderUtil;
import java.util.Map;
import mecox.webkit.WebResourceError;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PageAllNodeReportSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnBeforeDestroyEvent, OnPageFinishedEvent, OnPagePullToRefreshEvent, OnReceivedErrorEvent {
    private Runnable getH5DataRunnable;
    public boolean isReported = false;
    private boolean isFirstPageFinished = true;
    public boolean isGetH5Data = false;
    private boolean isPagePullToRefresh = false;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnPagePullToRefreshEvent
    public void onPagePullToRefresh() {
        this.isPagePullToRefresh = true;
    }

    private String getCurPageSn() {
        String v = PreRenderUtil.v(this.page);
        if (v != null) {
            return v;
        }
        return com.pushsdk.a.d;
    }

    private String getPageArrivePoint() {
        PageTimeStampRecord G = this.page.G();
        if (G != null) {
            return G.y().key;
        }
        return com.pushsdk.a.d;
    }

    private String getReferPageSn() {
        Map<String, String> referPageContext;
        Activity n = this.page.n();
        if (n == null || !(n instanceof BaseActivity) || (referPageContext = ((BaseActivity) n).getReferPageContext()) == null || !referPageContext.containsKey("refer_page_sn")) {
            return com.pushsdk.a.d;
        }
        return (String) l.h(referPageContext, "refer_page_sn");
    }

    private void receivedErrorReport(String str, Page page) {
        if (page != null && TextUtils.equals(str, page.o())) {
            boolean z = false;
            com.xunmeng.pinduoduo.meepo.core.message.b g = com.xunmeng.pinduoduo.web.parallelrequesthtml.a.a().g(page);
            if (g != null) {
                z = g.d;
            }
            if (z) {
                report(91065, b.a(page), b.b(page), b.c(page));
            }
        }
    }

    private void report() {
        report(b.a(this.page), b.b(this.page), b.c(this.page));
    }

    private void report(int i, Map<String, String> map, Map<String, String> map2, Map<String, Long> map3) {
        Object obj;
        String o = this.page.o();
        l.I(map2, "string_page_url", o);
        l.I(map2, "string_refer_page_sn", getReferPageSn());
        String str = "1";
        if (this.isGetH5Data) {
            obj = "1";
        } else {
            obj = "0";
        }
        l.I(map2, "string_is_get_h5_data", obj);
        l.I(map2, "string_cur_page_sn", getCurPageSn());
        String l = com.xunmeng.pinduoduo.web_url_handler.b.a.l(o);
        String pageArrivePoint = getPageArrivePoint();
        l.I(map2, "string_page_url_path", l);
        l.I(map2, "string_page_arrive_point", pageArrivePoint);
        if (!this.isPagePullToRefresh) {
            str = "0";
        }
        l.I(map, "string_pull_refresh_done", str);
        if (i == 70226) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000763A\u0005\u0007%s", "0", map);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000763B\u0005\u0007%s", "0", map2);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000763C\u0005\u0007%s", "0", map3);
        }
        ITracker.PMMReport().customReport(new c.a().q(i).l(map).n(map2).o(map3).p(null).s(com.xunmeng.pinduoduo.web_url_handler.b.a.k(o)).t(com.xunmeng.pinduoduo.web_url_handler.b.a.u(o)).v());
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnBeforeDestroyEvent
    public void onBeforeDestroy() {
        if (this.isReported) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007638", "0");
            com.xunmeng.pinduoduo.web.parallelrequesthtml.a.a().h(this.page);
            return;
        }
        this.isReported = true;
        if (this.getH5DataRunnable != null) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).removeCallbacks(this.getH5DataRunnable);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007639", "0");
        report();
        com.xunmeng.pinduoduo.web.parallelrequesthtml.a.a().h(this.page);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnPageFinishedEvent
    public void onPageFinished(String str) {
        if (!this.isFirstPageFinished) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000762k", "0");
            return;
        }
        this.isFirstPageFinished = false;
        final String b = c.f26109a.b();
        long c = c.f26109a.c();
        if (c.f26109a.d() && com.xunmeng.pinduoduo.apollo.a.l().s("ab_all_node_report_add_h5_message", false)) {
            if (c >= 0 && !TextUtils.isEmpty(b)) {
                this.getH5DataRunnable = new Runnable(this, b) { // from class: com.xunmeng.pinduoduo.web.recordreport.a

                    /* renamed from: a  reason: collision with root package name */
                    private final PageAllNodeReportSubscriber f26108a;
                    private final String b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f26108a.lambda$onPageFinished$0$PageAllNodeReportSubscriber(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f26108a = this;
                        this.b = b;
                    }
                };
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Uno, "PageRecordSubscriber#onPageFinished", this.getH5DataRunnable, c);
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u0007637", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000762U", "0");
        this.isReported = true;
        report();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnReceivedErrorEvent
    public void onReceivedError(int i, String str, String str2) {
        receivedErrorReport(str2, this.page);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnReceivedErrorEvent
    public void onReceivedError(WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (webResourceRequest != null) {
            receivedErrorReport(webResourceRequest.getUrl().toString(), this.page);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onPageFinished$0$PageAllNodeReportSubscriber(String str) {
        FastJsWebView fastJsWebView = getFastJsWebView();
        if (fastJsWebView != null && !fastJsWebView.M_()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000763L", "0");
            try {
                fastJsWebView.b(str, new ValueCallback() { // from class: com.xunmeng.pinduoduo.web.recordreport.PageAllNodeReportSubscriber.1
                    @Override // android.webkit.ValueCallback
                    public void onReceiveValue(Object obj) {
                        try {
                            Logger.logI("Uno.PageAllNodeReportSubscriber", "onReceiveValue: script result data = " + obj, "0");
                            Map<String, String> a2 = b.a(PageAllNodeReportSubscriber.this.page);
                            Map<String, String> b = b.b(PageAllNodeReportSubscriber.this.page);
                            Map<String, Long> c = b.c(PageAllNodeReportSubscriber.this.page);
                            if (obj != null && !TextUtils.isEmpty(obj.toString()) && !TextUtils.equals(obj.toString(), "{}")) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u000762V", "0");
                                JSONObject jSONObject = new JSONObject(obj.toString());
                                JSONObject optJSONObject = jSONObject.optJSONObject("tags");
                                if (optJSONObject != null) {
                                    for (String str2 : c.f26109a.e()) {
                                        Object opt = optJSONObject.opt(str2);
                                        if (opt != null) {
                                            a2.put(str2, opt.toString());
                                        }
                                    }
                                }
                                JSONObject optJSONObject2 = jSONObject.optJSONObject("longFields");
                                if (optJSONObject2 != null) {
                                    for (String str3 : c.f26109a.f()) {
                                        c.put(str3, Long.valueOf(optJSONObject2.optLong(str3, -1L)));
                                    }
                                }
                            }
                            PageAllNodeReportSubscriber.this.isReported = true;
                            PageAllNodeReportSubscriber.this.isGetH5Data = true;
                            PageAllNodeReportSubscriber.this.report(a2, b, c);
                        } catch (Exception e) {
                            Logger.logE("Uno.PageAllNodeReportSubscriber", "onReceiveValue: error is " + e, "0");
                        }
                    }
                });
            } catch (Exception e) {
                Logger.logE("Uno.PageAllNodeReportSubscriber", "onPageFinished: view evaluateJavascript error is " + e, "0");
            }
        }
    }

    public void report(Map<String, String> map, Map<String, String> map2, Map<String, Long> map3) {
        report(70226, map, map2, map3);
        report(90632, map, map2, map3);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }
}
