package com.xunmeng.pinduoduo.app_default_home.dynamic;

import android.text.TextUtils;
import android.util.SparseArray;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.i;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class TemplateUpdateManager {
    private SparseArray<DynamicViewEntity> d;
    private List<Integer> e;
    private List<MessageReceiver> f;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class TemplateTitanPushHandler implements com.xunmeng.basiccomponent.titan.push.b {

        /* renamed from: a  reason: collision with root package name */
        private int f7189a;
        private a b;
        private DynamicViewEntity c;

        @Override // com.xunmeng.basiccomponent.titan.push.b
        public boolean handleMessage(TitanPushMessage titanPushMessage) {
            if (titanPushMessage != null) {
                try {
                    JSONObject jSONObject = new JSONObject(titanPushMessage.msgBody);
                    JSONObject jSONObjectData = this.c.getJSONObjectData();
                    JSONObject jSONObject2 = null;
                    if (jSONObjectData != null) {
                        jSONObject2 = jSONObjectData.optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
                    }
                    TemplateUpdateManager.c(jSONObject, jSONObject2);
                    this.b.a(this.f7189a);
                    return false;
                } catch (Exception e) {
                    PLog.logE("PddHome.TemplateUpdateManager", "handleMessage exception:" + l.s(e), "0");
                    return false;
                }
            }
            return false;
        }

        private TemplateTitanPushHandler(int i, DynamicViewEntity dynamicViewEntity, a aVar) {
            this.f7189a = i;
            this.b = aVar;
            this.c = dynamicViewEntity;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a(int i);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class b implements MessageReceiver {

        /* renamed from: a  reason: collision with root package name */
        private int f7190a;
        private a b;
        private DynamicViewEntity c;

        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            try {
                JSONObject jSONObject = message0.payload;
                JSONObject jSONObjectData = this.c.getJSONObjectData();
                JSONObject jSONObject2 = null;
                if (jSONObjectData != null) {
                    jSONObject2 = jSONObjectData.optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
                }
                TemplateUpdateManager.c(jSONObject, jSONObject2);
                TemplateUpdateManager.c(jSONObject, jSONObjectData);
                this.b.a(this.f7190a);
            } catch (Exception e) {
                PLog.logE("PddHome.TemplateUpdateManager", "handleMessage exception:" + l.s(e), "0");
            }
        }

        private b(int i, DynamicViewEntity dynamicViewEntity, a aVar) {
            this.f7190a = i;
            this.b = aVar;
            this.c = dynamicViewEntity;
        }
    }

    public static void c(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null) {
            try {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject2.put(next, jSONObject.get(next));
                }
            } catch (Exception e) {
                PLog.logE("PddHome.TemplateUpdateManager", "mergeJson exception:" + l.s(e), "0");
            }
        }
    }

    public void a(SparseArray<DynamicViewEntity> sparseArray, a aVar) {
        if (sparseArray != null && sparseArray.size() > 0) {
            b();
            this.d = sparseArray;
            for (int i = 0; i < sparseArray.size(); i++) {
                int keyAt = sparseArray.keyAt(i);
                DynamicViewEntity dynamicViewEntity = sparseArray.get(keyAt);
                JsonObject h = com.xunmeng.pinduoduo.basekit.util.l.h(dynamicViewEntity.getDyTemplate(), "module_info");
                int q = com.xunmeng.pinduoduo.basekit.util.l.q(h, "push_id");
                if (q != 0) {
                    i.o(q, new TemplateTitanPushHandler(keyAt, dynamicViewEntity, aVar));
                    List<Integer> list = this.e;
                    if (list != null) {
                        list.add(Integer.valueOf(q));
                    }
                }
                String j = com.xunmeng.pinduoduo.basekit.util.l.j(h, "notification_id");
                if (!TextUtils.isEmpty(j)) {
                    b bVar = new b(keyAt, dynamicViewEntity, aVar);
                    MessageCenter.getInstance().register(bVar, j);
                    List<MessageReceiver> list2 = this.f;
                    if (list2 != null) {
                        list2.add(bVar);
                    }
                }
            }
        }
    }

    public void b() {
        List<Integer> list = this.e;
        if (list == null) {
            this.e = new ArrayList(4);
        } else {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                i.w(p.b((Integer) V.next()));
            }
            this.e.clear();
        }
        List<MessageReceiver> list2 = this.f;
        if (list2 == null) {
            this.f = new ArrayList(4);
            return;
        }
        Iterator V2 = l.V(list2);
        while (V2.hasNext()) {
            MessageCenter.getInstance().unregister((MessageReceiver) V2.next());
        }
        this.f.clear();
    }
}
