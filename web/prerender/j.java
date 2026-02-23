package com.xunmeng.pinduoduo.web.prerender;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j {
    private boolean i;
    private Integer j;
    private Integer k;
    private PreRenderBean l;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {
        private boolean g;
        private Integer h;
        private Integer i;
        private PreRenderBean j;

        public static a a() {
            return new a();
        }

        public j f() {
            j jVar = new j();
            jVar.d(this.g);
            jVar.e(this.h);
            jVar.f(this.i);
            jVar.h(this.j);
            return jVar;
        }

        private a() {
        }

        public a b(boolean z) {
            this.g = z;
            return this;
        }

        public a c(Integer num) {
            this.h = num;
            return this;
        }

        public a d(Integer num) {
            this.i = num;
            return this;
        }

        public a e(PreRenderBean preRenderBean) {
            this.j = preRenderBean;
            return this;
        }
    }

    j() {
    }

    public boolean a() {
        return this.i;
    }

    public Integer b() {
        return this.j;
    }

    public Integer c() {
        return this.k;
    }

    public PreRenderBean g() {
        return this.l;
    }

    public void d(boolean z) {
        this.i = z;
    }

    public void e(Integer num) {
        this.j = num;
    }

    public void f(Integer num) {
        this.k = num;
    }

    public void h(PreRenderBean preRenderBean) {
        this.l = preRenderBean;
    }
}
