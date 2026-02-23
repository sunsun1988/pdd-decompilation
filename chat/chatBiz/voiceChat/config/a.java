package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private volatile Map<Integer, b> c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0529a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f10618a = new a();
    }

    public b b(int i) {
        return (b) l.h(this.c, Integer.valueOf(i));
    }

    private a() {
        this.c = new ConcurrentHashMap();
        l.I(this.c, 1, new d());
        l.I(this.c, 2, new c());
    }

    public static a a() {
        return C0529a.f10618a;
    }
}
