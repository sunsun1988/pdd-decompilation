package com.xunmeng.pinduoduo.app_push_unify;

import com.xunmeng.pinduoduo.app_push_unify.interfaces.IBizResourceScheduler;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.market_ad_common.scheduler.f;
import com.xunmeng.pinduoduo.market_ad_common.scheduler.g;
import com.xunmeng.pinduoduo.push.IPushUtils;
import com.xunmeng.pinduoduo.push.NotificationEntity;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.router.Router;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PushResourceScheduler implements IBizResourceScheduler {
    private final com.xunmeng.pinduoduo.app_push_base.a.b logger;
    private final IPushUtils mPushUtils;
    private final com.xunmeng.pinduoduo.app_push_base.a.b mainLogger;

    @Override // com.xunmeng.pinduoduo.market_ad_common.scheduler.c
    public void clearLocalCache() {
        this.mPushUtils.clearNotification();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onReceiveData$0$PushResourceScheduler(String str, int i) {
        com.xunmeng.pinduoduo.app_push_base.a.b bVar = this.mainLogger;
        bVar.b("[onReceiveData] show new protocols result:" + i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onReceiveData$1$PushResourceScheduler(String str, int i) {
        com.xunmeng.pinduoduo.app_push_base.a.b bVar = this.mainLogger;
        bVar.e("[onReceiveData] show old protocols result:" + i);
    }

    @Override // com.xunmeng.pinduoduo.app_push_unify.interfaces.b
    public boolean onHandleData(JSONObject jSONObject) {
        return jSONObject.has("msg_id");
    }

    @Override // com.xunmeng.pinduoduo.market_ad_common.scheduler.c
    public void onReceiveData(JSONObject jSONObject, int i) {
        int optInt = jSONObject.optInt("notification_id", 0);
        int optInt2 = jSONObject.optInt("notification_protocol_version", 0);
        this.mainLogger.c("[onReceiveData] notificationId:%d, version:%s.", Integer.valueOf(optInt), Integer.valueOf(optInt2));
        if (jSONObject.has("notification") && optInt2 > 0) {
            NotificationEntity notificationEntity = null;
            try {
                notificationEntity = (NotificationEntity) JSONFormatUtils.fromJson(jSONObject.getJSONObject("notification"), NotificationEntity.class);
            } catch (JSONException e) {
                this.mainLogger.h("[onReceiveData] parse json failed.", e);
            }
            if (notificationEntity != null && notificationEntity.getBusinessId() == 1) {
                this.mainLogger.c("[onReceiveData] show push with new protocols, id:%d", Integer.valueOf(optInt));
                this.mPushUtils.showUnifyNotification(jSONObject.toString(), optInt, new com.xunmeng.pinduoduo.push.c(this) { // from class: com.xunmeng.pinduoduo.app_push_unify.a
                    private final PushResourceScheduler c;

                    @Override // com.xunmeng.pinduoduo.push.c
                    public void a(String str, int i2) {
                        this.c.lambda$onReceiveData$0$PushResourceScheduler(str, i2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.c = this;
                    }

                    @Override // com.xunmeng.pinduoduo.push.c
                    public void b(String str, int i2, boolean z) {
                        com.xunmeng.pinduoduo.push.d.a(this, str, i2, z);
                    }
                });
                return;
            }
        }
        this.mainLogger.f("[onReceiveData] show push with old protocols, id:%d", Integer.valueOf(optInt));
        this.mPushUtils.showPushNotification(NewBaseApplication.getContext(), jSONObject.toString(), com.pushsdk.a.d, optInt, new com.xunmeng.pinduoduo.push.c(this) { // from class: com.xunmeng.pinduoduo.app_push_unify.b
            private final PushResourceScheduler c;

            @Override // com.xunmeng.pinduoduo.push.c
            public void a(String str, int i2) {
                this.c.lambda$onReceiveData$1$PushResourceScheduler(str, i2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.c = this;
            }

            @Override // com.xunmeng.pinduoduo.push.c
            public void b(String str, int i2, boolean z) {
                com.xunmeng.pinduoduo.push.d.a(this, str, i2, z);
            }
        });
    }

    public PushResourceScheduler() {
        com.xunmeng.pinduoduo.app_push_base.a.b a2 = com.xunmeng.pinduoduo.app_push_base.a.b.a("Unify.PushResourceScheduler");
        this.logger = a2;
        this.mainLogger = com.xunmeng.pinduoduo.app_push_base.a.b.a("Push_Main.PushResourceScheduler");
        this.mPushUtils = (IPushUtils) Router.build("PushUtils").getModuleService(IPushUtils.class);
        a2.b("init PushResourceScheduler.");
    }

    @Override // com.xunmeng.pinduoduo.market_ad_common.scheduler.c
    public g bizLocalReadyImpr(int i, com.xunmeng.pinduoduo.market_ad_common.scheduler.e eVar) {
        return com.xunmeng.pinduoduo.market_ad_common.scheduler.d.e(this, i, eVar);
    }

    public String bizType() {
        return com.xunmeng.pinduoduo.market_ad_common.scheduler.d.b(this);
    }

    public boolean imprTogether() {
        return com.xunmeng.pinduoduo.market_ad_common.scheduler.d.i(this);
    }

    @Override // com.xunmeng.pinduoduo.market_ad_common.scheduler.c
    public f localData(int i) {
        return com.xunmeng.pinduoduo.market_ad_common.scheduler.d.c(this, i);
    }

    @Override // com.xunmeng.pinduoduo.market_ad_common.scheduler.c
    public List observeAction() {
        return com.xunmeng.pinduoduo.market_ad_common.scheduler.d.a(this);
    }

    @Override // com.xunmeng.pinduoduo.market_ad_common.scheduler.c
    public JSONObject requestParams() {
        return com.xunmeng.pinduoduo.market_ad_common.scheduler.d.j(this);
    }

    @Override // com.xunmeng.pinduoduo.app_push_unify.interfaces.IBizResourceScheduler, com.xunmeng.pinduoduo.market_ad_common.scheduler.c
    public String resourceType() {
        return com.xunmeng.pinduoduo.app_push_unify.interfaces.a.a(this);
    }

    public boolean supportTrackUnshow() {
        return com.xunmeng.pinduoduo.market_ad_common.scheduler.d.k(this);
    }

    @Override // com.xunmeng.pinduoduo.market_ad_common.scheduler.c
    public void startImpr(g.b bVar, int i, com.xunmeng.pinduoduo.market_ad_common.scheduler.b bVar2, com.xunmeng.pinduoduo.market_ad_common.scheduler.a aVar) {
        com.xunmeng.pinduoduo.market_ad_common.scheduler.d.h(this, bVar, i, bVar2, aVar);
    }

    @Override // com.xunmeng.pinduoduo.market_ad_common.scheduler.c
    public void startImpr(g.d dVar, int i, com.xunmeng.pinduoduo.market_ad_common.scheduler.b bVar, com.xunmeng.pinduoduo.market_ad_common.scheduler.a aVar) {
        com.xunmeng.pinduoduo.market_ad_common.scheduler.d.g(this, dVar, i, bVar, aVar);
    }

    public void startImpr(int i, com.xunmeng.pinduoduo.market_ad_common.scheduler.b bVar, com.xunmeng.pinduoduo.market_ad_common.scheduler.a aVar) {
        com.xunmeng.pinduoduo.market_ad_common.scheduler.d.f(this, i, bVar, aVar);
    }
}
