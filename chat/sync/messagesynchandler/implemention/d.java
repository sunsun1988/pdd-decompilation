package com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.n;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.chat.api.foundation.g;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.MessageSyncApi;
import com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.SyncDataItem;
import com.xunmeng.pinduoduo.chat.sync.messagesynchandler.serviceinterface.IConsumerSyncDataService;
import com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.SyncTask;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private static final String l = com.xunmeng.pinduoduo.t.a.C("/api/rainbow/message/sync", null);
    private volatile IConsumerSyncDataService m;
    private Map<Integer, b<com.xunmeng.pinduoduo.chat.sync.messagesynchandler.serviceinterface.a>> n = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f12877a = false;

    private void q(int i) {
        if (i != 1) {
            if (i != 3) {
                if (i != 10) {
                    if (i == 100 || i == 101) {
                        com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.a("MessageSyncHandler", "BoxMessageSync syncRequest seqtype:" + i);
                        t.a(90466, 6, 1);
                        return;
                    }
                    return;
                }
                t.b(90465, 44);
                return;
            }
            t.b(90465, 43);
            return;
        }
        t.b(90465, 20);
    }

    private boolean s(com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b bVar, int i) {
        if (bVar == null) {
            return true;
        }
        return bVar.b <= com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.a.a(i);
    }

    public void e() {
        int i;
        this.f12877a = true;
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_sync_limit_max_time_switch_5011", false)) {
            i = 600000;
        } else {
            i = 120000;
        }
        com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.a("MessageSyncHandler", "current-limiting-> start countdown");
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "MessageSyncHandler#startSyncLimitCountDown", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.e

            /* renamed from: a  reason: collision with root package name */
            private final d f12880a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12880a.k();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12880a = this;
            }
        }, new Random().nextInt(i) + VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS);
    }

    public void f(List<com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b> list) {
        r(list, 0);
    }

    public boolean h(SyncTask syncTask, SyncDataItem syncDataItem, int i, com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b bVar) {
        boolean z;
        if (syncDataItem == null) {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.d("MessageSyncHandler", "handleSingleSyncData, syncDataItem.data is null");
            return true;
        } else if (com.aimi.android.common.build.b.k() && 100 != syncDataItem.seq_type && 101 != syncDataItem.seq_type) {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.a("MessageSyncHandler", "TitanProcess, not message_box");
            return true;
        } else if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_discard_titan_msg_switch_5270", false) && com.aimi.android.common.build.b.k() && n.d(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo")) {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.a("MessageSyncHandler", "main process is alive  titanProcess do not consume data");
            return true;
        } else {
            long a2 = com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.a.a(syncDataItem.seq_type);
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.c("MessageSyncHandler", "handleSingleSyncData, curSeqId=" + a2 + ",syncType = " + i + ", syncDataItem =" + syncDataItem);
            if (syncDataItem.reset_seq_id) {
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.a("MessageSyncHandler", "error seqid and reset seq_type = " + syncDataItem.seq_type + "syncId = " + syncDataItem.seq_id);
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.a.b(syncDataItem.seq_type, syncDataItem.seq_id);
                return true;
            } else if (syncDataItem.seq_id > a2) {
                if (syncDataItem.has_more) {
                    com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.a("MessageSyncHandler", "handleSingleSyncData, sync has more, seqType = " + syncDataItem.seq_type + ", seqId = " + syncDataItem.seq_id);
                    z = false;
                } else {
                    com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.a("MessageSyncHandler", "handleSingleSyncData, sync finish, seqType = " + syncDataItem.seq_type + ", seqId = " + syncDataItem.seq_id);
                    z = true;
                }
                a.a(syncDataItem);
                if (com.xunmeng.pinduoduo.chat.base.c.a.b()) {
                    a2 = com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.a.a(syncDataItem.seq_type);
                }
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report.a.c(syncTask);
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.a.b.f(syncTask);
                boolean t = t(syncDataItem.seq_type, syncDataItem.data.toString(), i);
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.a.b.g(syncTask);
                if (syncDataItem.base_seq_id <= a2 && t && s(bVar, syncDataItem.seq_type)) {
                    com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.a.b(syncDataItem.seq_type, syncDataItem.seq_id);
                    com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.b("MessageSyncHandler", "handleSingleSyncData, set seq_id of seq_type %s to %s", Integer.valueOf(syncDataItem.seq_type), Long.valueOf(syncDataItem.seq_id));
                } else {
                    com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.a("MessageSyncHandler", "handleSingleSyncData, base_seq_id > maxSeqId,don't save seq_id, base_seq_id = " + syncDataItem.base_seq_id + ", maxSeqId = " + a2);
                }
                return z;
            } else {
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.a("MessageSyncHandler", "handleSingleSyncData, sync seq_id less than or equal to curSeqId  seqType = " + syncDataItem.seq_type + ", seqId = " + syncDataItem.seq_id);
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k() {
        this.f12877a = false;
        com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.a("MessageSyncHandler", "current-limiting-> end countdown mSyncLimit:" + this.f12877a);
    }

    private List<Integer> p(List<com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                arrayList.add(Integer.valueOf(((com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b) V.next()).f12874a));
            }
        }
        return arrayList;
    }

    private void r(List<com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b> list, int i) {
        com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.a("MessageSyncHandler", "notifySyncFinishBatch, seqTypeItemList = " + list.toString());
        Iterator V = l.V(list);
        while (V.hasNext()) {
            u(((com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b) V.next()).f12874a, i);
        }
    }

    private String v(List<com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b> list, String str) {
        JSONObject jSONObject = new JSONObject();
        int j = com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report.a.j(str);
        com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report.a.l(j);
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b bVar = (com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b) V.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("seq_id", bVar.b);
                jSONObject2.put("seq_type", bVar.f12874a);
                jSONArray.put(jSONObject2);
                q(bVar.f12874a);
            }
            jSONObject.put("sync_key", jSONArray);
            jSONObject.put(Consts.PAGE_SOURCE, j);
            return jSONObject.toString();
        } catch (JSONException e) {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.d("MessageSyncHandler", e.getMessage());
            return com.pushsdk.a.d;
        }
    }

    private IConsumerSyncDataService w() {
        if (this.m == null) {
            this.m = (IConsumerSyncDataService) Router.build("chat_consumer_sync_data_service").getModuleService(IConsumerSyncDataService.class);
        }
        return this.m;
    }

    public void b(SyncTask syncTask, g<Boolean> gVar) {
        if (syncTask != null && syncTask.getSeqTypeSet() != null && syncTask.getSeqTypeSet().size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (Integer num : syncTask.getSeqTypeSet()) {
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b bVar = new com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b();
                bVar.f12874a = p.b(num);
                bVar.b = com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.a.a(p.b(num));
                arrayList.add(bVar);
            }
            if (!com.xunmeng.pinduoduo.chat.base.c.b.b(arrayList)) {
                o(syncTask, arrayList, gVar);
                return;
            }
            return;
        }
        gVar.a(true);
    }

    public void g(SyncTask syncTask, MessageSyncApi messageSyncApi, g<Boolean> gVar, List<com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b> list) {
        ArrayList arrayList = new ArrayList();
        if (messageSyncApi != null && messageSyncApi.result != null && messageSyncApi.result.sync_data != null && l.u(messageSyncApi.result.sync_data) > 0) {
            Iterator V = l.V(messageSyncApi.result.sync_data);
            while (V.hasNext()) {
                SyncDataItem syncDataItem = (SyncDataItem) V.next();
                long i = com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report.a.i();
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b bVar = null;
                Iterator V2 = l.V(list);
                while (V2.hasNext()) {
                    com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b bVar2 = (com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b) V2.next();
                    if (bVar2.f12874a == syncDataItem.seq_type) {
                        bVar = bVar2;
                    }
                }
                boolean h = h(syncTask, syncDataItem, 1, bVar);
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b bVar3 = new com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b();
                bVar3.b = syncDataItem.seq_id;
                bVar3.f12874a = syncDataItem.seq_type;
                if (h) {
                    r(Collections.singletonList(bVar3), 1);
                    if ((syncDataItem.seq_type == 100 || syncDataItem.seq_type == 101) && !com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.a.d(syncDataItem.seq_type)) {
                        com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.a("MessageSyncHandler", "type:" + syncDataItem.seq_type + ",first syncFinished");
                        com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.a.c(syncDataItem.seq_type, true);
                    }
                } else if (s(bVar, syncDataItem.seq_type)) {
                    arrayList.add(bVar3);
                }
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report.a.g(syncDataItem, com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report.a.i() - i, syncTask);
            }
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report.a.h(syncTask);
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.a.b.h(syncTask, messageSyncApi.result.sync_data);
        }
        if (!com.xunmeng.pinduoduo.chat.base.c.b.b(arrayList)) {
            o(syncTask, arrayList, gVar);
        } else {
            gVar.a(true);
        }
    }

    public boolean i(MessageSyncApi messageSyncApi) {
        if (messageSyncApi != null && messageSyncApi.success && messageSyncApi.result != null && messageSyncApi.result.sync_data != null && l.u(messageSyncApi.result.sync_data) > 0) {
            return false;
        }
        return true;
    }

    public void j(int i, com.xunmeng.pinduoduo.chat.sync.messagesynchandler.serviceinterface.a aVar) {
        synchronized (this.n) {
            b bVar = (b) l.h(this.n, Integer.valueOf(i));
            if (bVar != null) {
                bVar.b(aVar);
                if (com.xunmeng.pinduoduo.chat.base.c.a.c() && bVar.d() == 0) {
                    this.n.remove(Integer.valueOf(i));
                }
            }
        }
    }

    private void o(final SyncTask syncTask, final List<com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b> list, final g<Boolean> gVar) {
        if (!com.aimi.android.common.auth.b.K()) {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.d("MessageSyncHandler", "user login out");
            gVar.a(true);
        } else if (this.f12877a && d()) {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.a("MessageSyncHandler", "current-limiting-> mSyncLimit is true");
            f(list);
            gVar.a(true);
        } else {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report.a.e(p(list), syncTask);
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.a.b.c(syncTask, list);
            final String g = com.aimi.android.common.auth.b.g();
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.a("MessageSyncHandler", "to sync syncSeqTypeList = " + list);
            String v = v(list, syncTask.getTsRecord().getScene());
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.a("MessageSyncHandler", "params = " + v);
            t.b(90465, 71);
            HttpCall.get().method("POST").url(l).params(v).callbackOnMain(false).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<MessageSyncApi>() { // from class: com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.d.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: f */
                public void onResponseSuccess(int i, MessageSyncApi messageSyncApi) {
                    com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.a.b.d(syncTask);
                    d.this.c(syncTask, list, messageSyncApi, g, gVar);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.d("MessageSyncHandler", "syncSeqTypeList onFailure");
                    d.this.f(list);
                    super.onFailure(exc);
                    gVar.b("syncSeqTypeList onFailure ", 1);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.d("MessageSyncHandler", "syncSeqTypeList onResponseError");
                    d.this.f(list);
                    super.onResponseError(i, httpError);
                    gVar.b("syncSeqTypeList onFailure ", httpError);
                }
            }).build().execute();
        }
    }

    private boolean t(int i, String str, int i2) {
        return w().syncDataReceived(i2, str, i);
    }

    private void u(int i, int i2) {
        w().onSyncDataFinish(i, i2);
    }

    public void c(final SyncTask syncTask, final List<com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.b> list, final MessageSyncApi messageSyncApi, final String str, final g<Boolean> gVar) {
        com.xunmeng.pinduoduo.chat.sync.a.a.b().c(new Runnable() { // from class: com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.d.2
            @Override // java.lang.Runnable
            public void run() {
                int i;
                String str2;
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report.a.f(syncTask);
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.a.b.e(syncTask);
                if (d.this.i(messageSyncApi)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("doHandleSyncResponse response invalid, error_code = ");
                    MessageSyncApi messageSyncApi2 = messageSyncApi;
                    if (messageSyncApi2 != null) {
                        i = messageSyncApi2.error_code;
                    } else {
                        i = -1;
                    }
                    sb.append(i);
                    sb.append(", error_msg = ");
                    MessageSyncApi messageSyncApi3 = messageSyncApi;
                    if (messageSyncApi3 != null) {
                        str2 = messageSyncApi3.error_msg;
                    } else {
                        str2 = com.pushsdk.a.d;
                    }
                    sb.append(str2);
                    com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.d("MessageSyncHandler", sb.toString());
                    d.this.f(list);
                    gVar.a(true);
                } else if (messageSyncApi.result != null && messageSyncApi.result.throttling && d.this.d()) {
                    com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.a("MessageSyncHandler", "current-limiting->response throttling is->" + messageSyncApi.result.throttling);
                    d.this.f(list);
                    t.b(90465, 41);
                    if (!d.this.f12877a) {
                        d.this.e();
                    }
                    gVar.a(true);
                } else if (TextUtils.equals(str, com.aimi.android.common.auth.b.g())) {
                    d.this.g(syncTask, messageSyncApi, gVar, list);
                } else {
                    com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.e("MessageSyncHandler", "doHandleSyncResponse response oldUid %s, now Uid %s", str, com.aimi.android.common.auth.b.g());
                    d.this.f(list);
                    gVar.a(true);
                }
            }
        });
    }

    public boolean d() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_common_chat_sync_limit_switch_4810", true);
    }
}
