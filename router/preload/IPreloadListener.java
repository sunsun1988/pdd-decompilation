package com.xunmeng.pinduoduo.router.preload;

import android.os.Bundle;
import com.xunmeng.router.ModuleService;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface IPreloadListener extends ModuleService {
    boolean csEnable();

    boolean enable();

    @Deprecated
    String owner();

    void preload(Bundle bundle);

    boolean radical();
}
