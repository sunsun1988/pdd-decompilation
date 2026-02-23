package com.xunmeng.pinduoduo.web.meepo.extension;

import android.text.TextUtils;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnResumeEvent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PageStackSamePageSnReportSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnDestroyEvent, OnResumeEvent {
    private boolean isRepeatPage = false;
    public Runnable reportPageSn;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent
    public void onDestroy() {
        if (this.reportPageSn != null) {
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).removeCallbacks(this.reportPageSn);
        }
    }

    public void report(boolean z, String str, String str2, int i) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "1");
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "0");
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_sn", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_url_path", com.xunmeng.pinduoduo.web_url_handler.b.a.l(str2));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "page_sn_count", Long.valueOf(i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "page_url", str2);
        ITracker.PMMReport().customReport(new c.a().q(70019L).l(hashMap).t(com.xunmeng.pinduoduo.web_url_handler.b.a.u(str2)).s(com.xunmeng.pinduoduo.web_url_handler.b.a.k(str2)).o(hashMap2).n(hashMap3).v());
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnResumeEvent
    public void onResume() {
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_page_sn_report", false) || this.isRepeatPage) {
            return;
        }
        this.isRepeatPage = true;
        final List<PageStack> b = com.xunmeng.pinduoduo.api_router.a.a.b();
        this.reportPageSn = new Runnable() { // from class: com.xunmeng.pinduoduo.web.meepo.extension.PageStackSamePageSnReportSubscriber.1
            @Override // java.lang.Runnable
            public void run() {
                List list = b;
                if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
                    List list2 = b;
                    if (TextUtils.equals("web", ((PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, com.xunmeng.pinduoduo.aop_defensor.l.u(list2) - 1)).getPageType())) {
                        List list3 = b;
                        if (!TextUtils.isEmpty(((PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(list3, com.xunmeng.pinduoduo.aop_defensor.l.u(list3) - 1)).getPageSn())) {
                            HashMap hashMap = new HashMap();
                            HashMap hashMap2 = new HashMap();
                            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(b);
                            while (V.hasNext()) {
                                PageStack pageStack = (PageStack) V.next();
                                boolean z = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap2, pageStack.getPageSn());
                                if (z == null) {
                                    z = false;
                                }
                                List list4 = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, pageStack.getPageSn());
                                if (list4 == null) {
                                    list4 = new ArrayList();
                                }
                                if (com.xunmeng.pinduoduo.aop_defensor.l.u(list4) != 0 && !TextUtils.equals((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(list4, com.xunmeng.pinduoduo.aop_defensor.l.u(list4) - 1), pageStack.getPageUrl())) {
                                    z = true;
                                }
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, pageStack.getPageSn(), z);
                                list4.add(pageStack.getPageUrl());
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, pageStack.getPageSn(), list4);
                            }
                            for (Map.Entry entry : hashMap.entrySet()) {
                                if (com.xunmeng.pinduoduo.aop_defensor.l.u((List) entry.getValue()) > 1) {
                                    if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap2, entry.getKey()))) {
                                        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V((List) entry.getValue());
                                        while (V2.hasNext()) {
                                            PageStackSamePageSnReportSubscriber.this.report(true, (String) entry.getKey(), (String) V2.next(), com.xunmeng.pinduoduo.aop_defensor.l.u((List) entry.getValue()));
                                        }
                                    } else {
                                        PageStackSamePageSnReportSubscriber.this.report(false, (String) entry.getKey(), (String) com.xunmeng.pinduoduo.aop_defensor.l.y((List) entry.getValue(), 0), com.xunmeng.pinduoduo.aop_defensor.l.u((List) entry.getValue()));
                                    }
                                }
                            }
                            PageStackSamePageSnReportSubscriber.this.reportPageSn = null;
                        }
                    }
                }
            }
        };
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).postDelayed("PageStackSamePageSnReportSubscriber#onResume", this.reportPageSn, 2000L);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }
}
