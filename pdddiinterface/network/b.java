package com.xunmeng.pinduoduo.pdddiinterface.network;

import java.util.List;
import java.util.Map;
import okhttp3.q;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface b<Response> {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a<Request, Response> {
        b<Response> a(Request request, q qVar, Map<String, String> map);

        b<Response> b(Request request, Map<String, List<String>> map, q qVar, Map<String, String> map2);
    }

    Response a(c cVar);

    void b();
}
