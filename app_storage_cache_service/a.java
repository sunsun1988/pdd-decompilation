package com.xunmeng.pinduoduo.app_storage_cache_service;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements c {
    private static String c = "Pdd.CleanCacheService";
    private static a f;
    private c d;
    private Class<c> e;

    public static a b() {
        if (f == null) {
            synchronized (a.class) {
                if (f == null) {
                    f = new a();
                }
            }
        }
        return f;
    }

    private c g() {
        if (this.d == null) {
            try {
                this.d = this.e.newInstance();
            } catch (Exception e) {
                Logger.e(c, e);
            }
        }
        if (this.d == null) {
            this.d = new C0430a();
        }
        return this.d;
    }

    private void i() {
        this.e = com.xunmeng.pinduoduo.h.a.class;
    }

    public a() {
        i();
    }

    @Override // com.xunmeng.pinduoduo.app_storage_cache_service.c
    public void a(com.xunmeng.pinduoduo.arch.foundation.a.a<Object> aVar) {
        g().a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_storage_cache_service.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0430a implements c {
        @Override // com.xunmeng.pinduoduo.app_storage_cache_service.c
        public void a(com.xunmeng.pinduoduo.arch.foundation.a.a<Object> aVar) {
            d.c(aVar);
        }

        private C0430a() {
        }
    }

    static {
        h();
    }

    private static void h() {
    }
}
