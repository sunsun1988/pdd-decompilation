package com.xunmeng.pinduoduo.social.topic.d;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.NewTimelineInfo;
import com.xunmeng.pinduoduo.social.common.util.bz;
import com.xunmeng.pinduoduo.social.common.view.MomentsRefreshTipView;
import com.xunmeng.pinduoduo.social.common.view.RefreshRecyclerView;
import com.xunmeng.pinduoduo.social.topic.entity.TopicResponse;
import com.xunmeng.pinduoduo.social.topic.interfaces.TopicService;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g {
    private bz f;
    private final RefreshRecyclerView g;
    private Context h;
    private String i;

    private void k(TopicResponse topicResponse, TopicResponse.TopBar topBar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007558\u0005\u0007%s", "0", topBar.toString());
        final NewTimelineInfo newTimelineInfo = new NewTimelineInfo();
        newTimelineInfo.setNewsStyle(3);
        newTimelineInfo.setNewsText(topBar.getTextTip());
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(newTimelineInfo) { // from class: com.xunmeng.pinduoduo.social.topic.d.i
            private final NewTimelineInfo b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((bz) obj).b(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = newTimelineInfo;
            }
        });
        topicResponse.setTopBar(null);
    }

    private void j(View view, RefreshRecyclerView refreshRecyclerView) {
        if (view != null && refreshRecyclerView != null) {
            this.h = view.getContext();
            PLog.logI(com.pushsdk.a.d, "\u0005\u000754A", "0");
            this.f = new bz(refreshRecyclerView, (MomentsRefreshTipView) view.findViewById(R.id.pdd_res_0x7f090f39), h.f22569a);
        }
    }

    private void l() {
        if (TextUtils.equals("friend_zone", this.i)) {
            ((TopicService) Router.build("app_route_topic_service").getModuleService(TopicService.class)).reportFriendTabAllRead(this.h, null);
        }
    }

    private void m() {
        EventTrackSafetyUtils.with(this.h).pageElSn(7344946).impr().track();
    }

    public void b(TopicResponse topicResponse) {
        if (topicResponse == null) {
            return;
        }
        l();
        TopicResponse.TopBar topBar = topicResponse.getTopBar();
        if (topBar != null && !TextUtils.isEmpty(topBar.getTextTip())) {
            k(topicResponse, topBar);
            if (this.g != null) {
                ThreadPool threadPool = ThreadPool.getInstance();
                ThreadBiz threadBiz = ThreadBiz.PXQ;
                RefreshRecyclerView refreshRecyclerView = this.g;
                refreshRecyclerView.getClass();
                threadPool.uiTask(threadBiz, "TopicRefreshTipManager#updateTimelineInfoAutoShow", j.a(refreshRecyclerView));
                m();
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000755p", "0");
    }

    public void c() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000755F", "0");
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f).f(k.b);
    }

    public g(View view, RefreshRecyclerView refreshRecyclerView, String str) {
        this.g = refreshRecyclerView;
        this.i = str;
        j(view, refreshRecyclerView);
    }

    public void a(TopicResponse topicResponse) {
        l();
        TopicResponse.TopBar topBar = topicResponse.getTopBar();
        if (topBar != null && !TextUtils.isEmpty(topBar.getTextTip())) {
            m();
            k(topicResponse, topBar);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000754P", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e() {
    }
}
