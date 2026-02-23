package com.xunmeng.pinduoduo.net_logger.Entity;

import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public String f18305a;
    public int b;
    public int c;
    private Map<NetStatus, com.xunmeng.pinduoduo.net_logger.Entity.a> e;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f18306a = com.pushsdk.a.d;
        public int b = 0;
        public int c = 0;
        public Map<NetStatus, com.xunmeng.pinduoduo.net_logger.Entity.a> d = new HashMap();

        public b i() {
            return new b(this);
        }

        public a e(String str) {
            this.f18306a = str;
            return this;
        }

        public a f(int i) {
            this.b = i;
            return this;
        }

        public a g(int i) {
            this.c = i;
            return this;
        }

        public a h(Map<NetStatus, com.xunmeng.pinduoduo.net_logger.Entity.a> map) {
            this.d = map;
            return this;
        }
    }

    public String toString() {
        return "processName:" + this.f18305a + ";longLinkConnectCount:" + this.b + ";netChangeCount:" + this.c + ";netInfoMap:" + this.e.toString();
    }

    private b(a aVar) {
        this.f18305a = aVar.f18306a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.e = aVar.d;
    }

    public Map<NetStatus, com.xunmeng.pinduoduo.net_logger.Entity.a> d() {
        return this.e;
    }
}
