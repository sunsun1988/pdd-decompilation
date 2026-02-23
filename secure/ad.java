package com.xunmeng.pinduoduo.secure;

import com.xunmeng.pinduoduo.local_config_interface.IEventCollectCallback;
import java.util.Map;

/* loaded from: classes5.dex */
public final /* synthetic */ class ad implements IEventCollectCallback {

    /* renamed from: a  reason: collision with root package name */
    static final IEventCollectCallback f20521a = new ad();

    @Override // com.xunmeng.pinduoduo.local_config_interface.IEventCollectCallback
    public void onEventCollectEnd(int i, Map map) {
        ac.h().a(i, map);
    }

    private ad() {
    }
}
