package com.xunmeng.pinduoduo.net_interface.hera.guard;

import com.xunmeng.router.GlobalService;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface IRequestGuard extends GlobalService {
    public static final String ROUTER_KEY = "RequestGuard_router_key";

    void monitorBeforeSendRequest(Map<String, List<String>> map, String str, Map<String, String> map2);
}
