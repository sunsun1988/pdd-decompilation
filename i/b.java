package com.xunmeng.pinduoduo.i;

import com.xunmeng.pinduoduo.i.a;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b implements com.xunmeng.pinduoduo.stat.interfaces.a {
    private final a.InterfaceC0680a c;

    @Override // com.xunmeng.pinduoduo.stat.interfaces.a
    public void a(String str, boolean z) {
        a.InterfaceC0680a interfaceC0680a = this.c;
        if (interfaceC0680a != null) {
            interfaceC0680a.a(str, z);
        }
    }

    @Override // com.xunmeng.pinduoduo.stat.interfaces.a
    public void b(int i, String str) {
        a.InterfaceC0680a interfaceC0680a = this.c;
        if (interfaceC0680a != null) {
            interfaceC0680a.b(i, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a.InterfaceC0680a interfaceC0680a) {
        this.c = interfaceC0680a;
    }
}
