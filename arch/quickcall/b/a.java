package com.xunmeng.pinduoduo.arch.quickcall.b;

import com.xunmeng.pinduoduo.arch.quickcall.NeedReturnException;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import java.io.IOException;
import java.lang.reflect.Type;
import java.net.UnknownHostException;
import java.util.List;
import okhttp3.OkHttpClient;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.f;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface a {
    void checkTagIllegalOrNot(Object obj);

    boolean debugToolisReady();

    boolean enableUsePnetFeatureInDebugTool();

    f getApiCall(af afVar, com.xunmeng.pinduoduo.net_base.hera.model.c cVar);

    boolean getLiteAb(String str, boolean z);

    String getShardValueFromshardKey(String str);

    f getWebfastCall(af afVar, com.xunmeng.pinduoduo.net_base.hera.model.c cVar);

    OkHttpClient getWebfastClient();

    List<String> lookupIpForHost(String str) throws UnknownHostException;

    com.xunmeng.pinduoduo.arch.quickcall.f processResponse(ah ahVar, Type type, QuickCall quickCall) throws NeedReturnException, IOException;

    void qcRequestEnd(String str, com.xunmeng.pinduoduo.net_base.hera.model.d dVar);

    void tryAsynInitPnetOnlyOnce();

    void wrapAntiToken(af.a aVar, af afVar, boolean z);

    void wrapSignature(af.a aVar, af afVar);
}
