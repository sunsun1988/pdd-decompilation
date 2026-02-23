package com.xunmeng.pinduoduo.arch.vita.client;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface VitaClient {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a<T> {
        void a(int i, T t);
    }

    void a(b bVar, a<FetchResp> aVar);

    void b(c cVar, a<QueryResp> aVar);

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum Env {
        ONLINE_PROD("online_prod"),
        ONLINE_TEST("online_test"),
        HTJ_PROD("htj_prod"),
        HTJ_TEST("htj_test");
        
        private final String value;

        Env(String str) {
            this.value = str;
        }

        public String value() {
            return this.value;
        }
    }
}
