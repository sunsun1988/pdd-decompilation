package com.xunmeng.pinduoduo.market_ad_common.scheduler;

import com.xunmeng.pinduoduo.market_ad_common.scheduler.g;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface c {
    g bizLocalReadyImpr(int i, e eVar);

    void clearLocalCache();

    f localData(int i);

    List<Integer> observeAction();

    void onReceiveData(JSONObject jSONObject, int i);

    JSONObject requestParams();

    String resourceType();

    void startImpr(g.b bVar, int i, b bVar2, a<Integer> aVar);

    @Deprecated
    void startImpr(g.d dVar, int i, b bVar, a<Integer> aVar);
}
