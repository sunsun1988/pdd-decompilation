package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a;

import com.xunmeng.pinduoduo.arch.foundation.a.d;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements d {
    private final String b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d a(String str) {
        return new b(str);
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
    public boolean test(Object obj) {
        return this.b.contains((String) obj);
    }

    private b(String str) {
        this.b = str;
    }
}
