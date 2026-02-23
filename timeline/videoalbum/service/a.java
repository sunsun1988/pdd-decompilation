package com.xunmeng.pinduoduo.timeline.videoalbum.service;

import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.videoalbum.c.a;
import java.util.List;

/* loaded from: classes6.dex */
public final /* synthetic */ class a implements a.InterfaceC0918a {
    private final ModuleServiceCallback c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a.InterfaceC0918a b(ModuleServiceCallback moduleServiceCallback) {
        return new a(moduleServiceCallback);
    }

    @Override // com.xunmeng.pinduoduo.timeline.videoalbum.c.a.InterfaceC0918a
    public void a(List list) {
        this.c.onAction(list);
    }

    private a(ModuleServiceCallback moduleServiceCallback) {
        this.c = moduleServiceCallback;
    }
}
