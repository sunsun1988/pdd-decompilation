package com.xunmeng.pinduoduo.app_default_home.small.circle;

import android.arch.lifecycle.ViewModel;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_default_home.g;
import com.xunmeng.pinduoduo.app_default_home.util.DefaultHomeDataUtil;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.badge.entity.SmallCircleInfo;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService;
import com.xunmeng.router.Router;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SmallCircleViewModel extends ViewModel {
    private PDDFragment i;
    private com.xunmeng.pinduoduo.app_default_home.header.d j;
    private TimelineService k;
    private SmallCircleInfo l;
    private g m;
    private MessageReceiver n = new MessageReceiver(this) { // from class: com.xunmeng.pinduoduo.app_default_home.small.circle.a

        /* renamed from: a  reason: collision with root package name */
        private final SmallCircleViewModel f7263a;

        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            this.f7263a.h(message0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f7263a = this;
        }
    };

    public void d() {
        o(1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f() {
        o(2);
    }

    private void p(JSONObject jSONObject) {
        PLog.logI("PddHome.SmallCircleViewModel", "notifySmallCircle(), SmallCircleInfo = " + jSONObject, "0");
        SmallCircleInfo smallCircleInfo = (SmallCircleInfo) JSONFormatUtils.fromJson(jSONObject, SmallCircleInfo.class);
        q(smallCircleInfo);
        DefaultHomeDataUtil.updateSmallCircleInfo(smallCircleInfo);
    }

    private void q(SmallCircleInfo smallCircleInfo) {
        if (smallCircleInfo != null && !com.aimi.android.common.auth.b.S()) {
            int h = com.xunmeng.pinduoduo.app_default_home.header.c.h(this.l);
            int h2 = com.xunmeng.pinduoduo.app_default_home.header.c.h(smallCircleInfo);
            this.l = smallCircleInfo;
            this.j.s(h, h2);
        }
    }

    public void a(PDDFragment pDDFragment, com.xunmeng.pinduoduo.app_default_home.header.d dVar, g gVar) {
        this.i = pDDFragment;
        this.j = dVar;
        this.k = (TimelineService) Router.build("app_route_timeline_service").getModuleService(TimelineService.class);
        this.m = gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(Message0 message0) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000724e", "0");
        if (!this.i.isAdded()) {
            this.m.S(true);
        } else {
            p(message0.payload);
        }
    }

    private void o(int i) {
        if (com.aimi.android.common.auth.b.S()) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u000723B", "0");
        } else {
            this.k.requestMomentsNoticeByScene(com.xunmeng.pinduoduo.timeline.extension.a.a.a(), i);
        }
    }

    public void b() {
        SmallCircleInfo smallCircleInfo = DefaultHomeDataUtil.getSmallCircleInfo();
        PLog.logI("PddHome.SmallCircleViewModel", "initWithCachedData smallCircleInfo = " + smallCircleInfo, "0");
        if (this.l == null) {
            if (smallCircleInfo instanceof SmallCircleInfo) {
                this.l = smallCircleInfo;
            } else if (f.a()) {
                this.l = f.b();
            }
        }
        if (this.l == null) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Home, "SmallCircleViewModel#loadSmallCircleInfoV2", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_default_home.small.circle.b

                /* renamed from: a  reason: collision with root package name */
                private final SmallCircleViewModel f7264a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7264a.g();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7264a = this;
                }
            });
        }
    }

    public void c() {
        MessageCenter.getInstance().register(this.n, BotMessageConstants.MOMENTS_BADGE_CHANGE);
        ThreadPool.getInstance().ioTask(ThreadBiz.Home, "SmallCircleViewModel#initDataDelay", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_default_home.small.circle.c

            /* renamed from: a  reason: collision with root package name */
            private final SmallCircleViewModel f7265a;

            @Override // java.lang.Runnable
            public void run() {
                this.f7265a.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7265a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g() {
        SmallCircleInfo loadSmallCircleInfo = DefaultHomeDataUtil.loadSmallCircleInfo();
        this.l = loadSmallCircleInfo;
        if (loadSmallCircleInfo == null && f.a()) {
            this.l = f.b();
        }
    }

    @Override // android.arch.lifecycle.ViewModel
    public void onCleared() {
        MessageCenter.getInstance().unregister(this.n);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000723G", "0");
    }

    public SmallCircleInfo e() {
        return this.l;
    }
}
