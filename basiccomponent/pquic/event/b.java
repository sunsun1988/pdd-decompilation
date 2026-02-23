package com.xunmeng.pinduoduo.basiccomponent.pquic.event;

import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements com.xunmeng.basiccomponent.connectivity.a {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.basiccomponent.connectivity.a f8837a = new b();

    private b() {
    }

    @Override // com.xunmeng.basiccomponent.connectivity.a
    public void onNetworkChanged() {
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).post("PquicNetworkEvent#onNetworkChanged", a.f8836a);
    }
}
