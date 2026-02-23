package com.xunmeng.pinduoduo.deprecated.commonChat.a.a;

import com.xunmeng.pinduoduo.timeline.extension.friends.ITimelineFriendOperate;
import com.xunmeng.router.Router;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    static final Runnable f14313a = new b();

    private b() {
    }

    @Override // java.lang.Runnable
    public void run() {
        ((ITimelineFriendOperate) Router.build("app_timeline_ITimelineFriendOperate").getGlobalService(ITimelineFriendOperate.class)).sync();
    }
}
