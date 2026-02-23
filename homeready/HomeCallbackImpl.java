package com.xunmeng.pinduoduo.homeready;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.home.base.e.c;
import com.xunmeng.pinduoduo.home.base.interfaces.IHomeBiz;
import com.xunmeng.pinduoduo.home.base.interfaces.IHomeCallback;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class HomeCallbackImpl implements IHomeCallback {
    private com.xunmeng.pinduoduo.home.base.e.a homePageReadyHandler;
    private b mHomeLogic;

    private void initLogicAfterReady() {
        this.mHomeLogic = new com.xunmeng.pinduoduo.homeready.a.a((IHomeBiz) Router.build("home_base").getGlobalService(IHomeBiz.class));
    }

    private void reset() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073H9", "0");
        com.xunmeng.pinduoduo.home.base.e.a aVar = this.homePageReadyHandler;
        if (aVar != null) {
            aVar.c();
            this.homePageReadyHandler = null;
        }
        b bVar = this.mHomeLogic;
        if (bVar != null) {
            bVar.a();
            this.mHomeLogic = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onCreate$0$HomeCallbackImpl() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Hr", "0");
        homeReady();
    }

    @Override // com.xunmeng.pinduoduo.home.base.interfaces.IHomeCallback
    public void onBottomTabGroupChanged() {
        b bVar = this.mHomeLogic;
        if (bVar != null) {
            bVar.b();
        }
    }

    @Override // com.xunmeng.pinduoduo.home.base.interfaces.IHomeCallback
    public void onCreate() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Ha", "0");
        reset();
        com.xunmeng.pinduoduo.home.base.e.a aVar = new com.xunmeng.pinduoduo.home.base.e.a();
        this.homePageReadyHandler = aVar;
        aVar.a(new c(this) { // from class: com.xunmeng.pinduoduo.homeready.a

            /* renamed from: a  reason: collision with root package name */
            private final HomeCallbackImpl f16384a;

            @Override // com.xunmeng.pinduoduo.home.base.e.c
            public void b() {
                this.f16384a.lambda$onCreate$0$HomeCallbackImpl();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16384a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.home.base.interfaces.IHomeCallback
    public void onDestory() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Hq", "0");
        reset();
    }

    private void homeReady() {
        initLogicAfterReady();
    }
}
