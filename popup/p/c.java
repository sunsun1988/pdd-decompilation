package com.xunmeng.pinduoduo.popup.p;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface c extends Cloneable {
    c a();

    com.xunmeng.pinduoduo.popup.p.a.c b();

    com.xunmeng.pinduoduo.popup.p.a.a c();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a implements c {
        private com.xunmeng.pinduoduo.popup.p.a.c d = new com.xunmeng.pinduoduo.popup.p.a.c();
        private com.xunmeng.pinduoduo.popup.p.a.a e = new com.xunmeng.pinduoduo.popup.p.a.a();

        @Override // com.xunmeng.pinduoduo.popup.p.c
        /* renamed from: a */
        public c clone() {
            return this;
        }

        @Override // com.xunmeng.pinduoduo.popup.p.c
        public com.xunmeng.pinduoduo.popup.p.a.c b() {
            return this.d;
        }

        @Override // com.xunmeng.pinduoduo.popup.p.c
        public com.xunmeng.pinduoduo.popup.p.a.a c() {
            return this.e;
        }
    }
}
