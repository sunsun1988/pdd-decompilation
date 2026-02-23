package com.xunmeng.pinduoduo.web.engine;

import com.xunmeng.router.ModuleService;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface UnoEngineService extends ModuleService {
    a createUnoV8Engine();

    void createUnoV8EngineAsync(b bVar, boolean z);

    void idleLoadV8();
}
