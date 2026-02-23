package com.xunmeng.pinduoduo.goods.j;

import android.app.Activity;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.util.x;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15990a;

    public static a b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15990a, true, 7739);
        if (c.f1422a) {
            return (a) c.b;
        }
        return new a();
    }

    public static com.xunmeng.pinduoduo.popup.highlayer.a.a c(Activity activity, com.xunmeng.pinduoduo.popup.highlayer.a.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{activity, aVar}, null, f15990a, true, 7741);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.popup.highlayer.a.a) c.b;
        }
        return new com.xunmeng.pinduoduo.goods.j.a(activity, aVar);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f15991a;
        private final com.xunmeng.pinduoduo.popup.highlayer.a.b o = j.w();
        private boolean p;
        private com.xunmeng.pinduoduo.popup.highlayer.a.a q;
        private boolean r;
        private int s;

        private void t(Activity activity) {
            if (com.android.efix.d.c(new Object[]{activity}, this, f15991a, false, 7760).f1422a) {
                return;
            }
            this.o.k(this.r);
            int i = this.s;
            if (i != 1) {
                if (i != 2) {
                    if (com.xunmeng.pinduoduo.goods.util.j.ch() && com.aimi.android.common.build.a.s) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073CI", "0");
                        this.o.m();
                    } else {
                        this.o.i();
                    }
                } else {
                    this.o.m();
                }
            } else {
                this.o.j();
            }
            if (this.p) {
                this.o.r(b.c(activity, this.q));
                return;
            }
            com.xunmeng.pinduoduo.popup.highlayer.a.a aVar = this.q;
            if (aVar != null) {
                this.o.r(aVar);
            }
        }

        public a b(String str) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f15991a, false, 7745);
            if (c.f1422a) {
                return (a) c.b;
            }
            if (str != null) {
                this.o.b(str);
            }
            return this;
        }

        public a c(String str) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f15991a, false, 7747);
            if (c.f1422a) {
                return (a) c.b;
            }
            if (str != null) {
                this.o.c(str);
            }
            return this;
        }

        public a d(String str) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f15991a, false, 7749);
            if (c.f1422a) {
                return (a) c.b;
            }
            if (str != null) {
                this.o.d(str);
            }
            return this;
        }

        public a e(JSONObject jSONObject) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{jSONObject}, this, f15991a, false, 7751);
            if (c.f1422a) {
                return (a) c.b;
            }
            if (jSONObject != null) {
                this.o.e(jSONObject);
            }
            return this;
        }

        public a f(Object obj) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, f15991a, false, 7753);
            if (c.f1422a) {
                return (a) c.b;
            }
            if (obj != null) {
                this.o.f(obj);
            }
            return this;
        }

        public a g(int i) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f15991a, false, 7754);
            if (c.f1422a) {
                return (a) c.b;
            }
            this.o.o(i);
            return this;
        }

        public a j() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15991a, false, 7756);
            if (c.f1422a) {
                return (a) c.b;
            }
            this.o.p();
            return this;
        }

        public a m(String str) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f15991a, false, 7757);
            if (c.f1422a) {
                return (a) c.b;
            }
            this.o.t(str);
            return this;
        }

        public com.xunmeng.pinduoduo.popup.highlayer.a n(Activity activity) {
            GoodsViewModel fromContext;
            com.android.efix.e c = com.android.efix.d.c(new Object[]{activity}, this, f15991a, false, 7761);
            if (c.f1422a) {
                return (com.xunmeng.pinduoduo.popup.highlayer.a) c.b;
            }
            if (x.b(activity)) {
                t(activity);
                com.xunmeng.pinduoduo.popup.highlayer.a A = this.o.A(activity);
                if (A != null && (fromContext = GoodsViewModel.fromContext(activity)) != null) {
                    fromContext.onSceneEvent(14);
                }
                return A;
            }
            return null;
        }

        a() {
        }

        public a h(boolean z) {
            this.r = z;
            return this;
        }

        public a i(int i) {
            this.s = i;
            return this;
        }

        public a k(boolean z) {
            this.p = z;
            return this;
        }

        public a l(com.xunmeng.pinduoduo.popup.highlayer.a.a aVar) {
            this.q = aVar;
            return this;
        }
    }
}
