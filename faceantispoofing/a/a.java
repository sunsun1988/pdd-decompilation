package com.xunmeng.pinduoduo.faceantispoofing.a;

import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final long f14869a;
    public final String b;
    public final int c;
    public final com.xunmeng.pinduoduo.faceantispoofing.c.a d;
    public final com.xunmeng.pinduoduo.faceantispoofing.c.b e;
    public String f;
    public final int g;
    public final int h;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.faceantispoofing.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0633a {

        /* renamed from: a  reason: collision with root package name */
        public long f14870a = VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT;
        public String b = "wallet";
        public int c = 0;
        public int d = 720;
        public int e = 1280;
        public com.xunmeng.pinduoduo.faceantispoofing.c.a f;
        public com.xunmeng.pinduoduo.faceantispoofing.c.b g;

        public C0633a l(int i, int i2) {
            this.d = i;
            this.e = i2;
            return this;
        }

        public a m() {
            if (this.g != null) {
                if (this.f != null) {
                    return new a(this);
                }
                throw new IllegalArgumentException("faceAntiSpoofingBaseCallback can not be null!");
            }
            throw new IllegalArgumentException("faceDetectStatusCallback can not be null!");
        }

        public C0633a h(long j) {
            this.f14870a = j;
            return this;
        }

        public C0633a i(String str) {
            this.b = str;
            return this;
        }

        public C0633a j(com.xunmeng.pinduoduo.faceantispoofing.c.a aVar) {
            this.f = aVar;
            return this;
        }

        public C0633a k(com.xunmeng.pinduoduo.faceantispoofing.c.b bVar) {
            this.g = bVar;
            return this;
        }
    }

    public static C0633a i() {
        return new C0633a();
    }

    private a(C0633a c0633a) {
        this.f14869a = c0633a.f14870a;
        this.d = c0633a.f;
        this.b = c0633a.b;
        this.e = c0633a.g;
        this.c = c0633a.c;
        this.g = c0633a.d;
        this.h = c0633a.e;
    }
}
