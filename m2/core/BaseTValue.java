package com.xunmeng.pinduoduo.m2.core;

import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.m2.core.ak;
import com.xunmeng.pinduoduo.m2.m2function.M2Error;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class BaseTValue {

    /* renamed from: a  reason: collision with root package name */
    public ah f17245a;
    public a b;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    enum INTEGRITY_LEVEL {
        FROZEN,
        SEALED
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        public ah[] b;
        public String[] c;
        public Map<Object, C0717a> k;
        private Map<Object, ah> w;

        /* renamed from: a  reason: collision with root package name */
        public int f17246a = -1;
        public int d = 0;
        public int e = 0;
        public int f = 0;
        public int g = 6;
        public boolean h = true;
        public boolean i = false;
        public boolean j = true;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.m2.core.BaseTValue$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static class C0717a {

            /* renamed from: a  reason: collision with root package name */
            public ah f17247a;
            public ah b;
            int c;
        }

        public void p(ah ahVar, Object obj, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
            r(ahVar, obj, ahVar2, null, fVar);
        }

        public void r(ah ahVar, Object obj, ah ahVar2, ah ahVar3, com.xunmeng.el.v8.core.f fVar) {
            for (ah ahVar4 = ahVar; ahVar4 != null; ahVar4 = ahVar4.f17245a) {
                if (ahVar4.ax) {
                    bb.g(ahVar4, obj, ahVar2, ahVar3, fVar, ahVar);
                    return;
                }
                ah ahVar5 = ahVar4.aQ().get(obj);
                if (ahVar5 != null && ahVar5.aF == 7) {
                    ah x = ahVar4.f().x(obj);
                    ah y = ahVar4.f().y(obj);
                    if (x != null || y != null) {
                        if (x != null) {
                            if (!aj.a(x)) {
                                ah[] ahVarArr = {ahVar2};
                                if (x.aF != 8) {
                                    M2Error.f(fVar, 4, "'set' property of one property in 'Properties' is\n    a number primitive ");
                                }
                                if (ahVar3 != null) {
                                    ahVar = ahVar3;
                                }
                                fVar.T(x, ahVarArr, ahVar);
                                return;
                            } else if (aj.a(x) && !aj.a(y)) {
                                M2Error.f(fVar, 4, " Cannot set property which has only a getter");
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    }
                }
            }
            if ((ahVar.t(obj) & 1) != 0) {
                M2Error.f(fVar, 4, "Cannot redefine property:" + obj);
            }
            m().put(obj, ahVar2);
        }

        public ah t(ah ahVar, Object obj, com.xunmeng.el.v8.core.f fVar) {
            return u(ahVar, obj, null, fVar);
        }

        private ah x(Object obj) {
            C0717a c0717a;
            Map<Object, C0717a> map = this.k;
            if (map == null || (c0717a = map.get(obj)) == null) {
                return null;
            }
            return c0717a.b;
        }

        private ah y(Object obj) {
            C0717a c0717a;
            Map<Object, C0717a> map = this.k;
            if (map == null || (c0717a = map.get(obj)) == null) {
                return null;
            }
            return c0717a.f17247a;
        }

        public Map<Object, ah> m() {
            if (this.w == null) {
                this.w = new HashMap();
            }
            return this.w;
        }

        public Map<Object, C0717a> n() {
            if (this.k == null) {
                this.k = new HashMap();
            }
            return this.k;
        }

        @Deprecated
        public void o(Map<ah, ah> map) {
            for (Map.Entry<ah, ah> entry : map.entrySet()) {
                ah key = entry.getKey();
                if (key.aF == 2) {
                    m().put(key.aO(), entry.getValue());
                } else if (key.aF == 11) {
                    m().put(key.az, entry.getValue());
                }
            }
        }

        public void q(ah ahVar, Object obj, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
            ah x = x(obj);
            if (!aj.a(x)) {
                ah[] ahVarArr = {ahVar2};
                if (x.aF == 7) {
                    return;
                }
                if (x.aF != 8) {
                    M2Error.f(fVar, 4, "'set' property of one property in 'Properties' is\n    a number primitive ");
                }
                fVar.T(x, ahVarArr, ahVar);
                return;
            }
            if (!aj.a(y(obj))) {
                M2Error.f(fVar, 4, " Cannot set property which has only a getter");
            }
            m().put(obj, ahVar2);
        }

        public boolean s(Object obj) {
            return m().containsKey(obj);
        }

        public ah u(ah ahVar, Object obj, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
            ah y = y(obj);
            if (y != null) {
                if (y.aF == 7) {
                    return ah.bk();
                }
                if (y.aF != 8) {
                    M2Error.f(fVar, 4, "'get' property of one property in 'Properties' is\n    a number primitive");
                }
                if (ahVar2 != null) {
                    ahVar = ahVar2;
                }
                return fVar.T(y, null, ahVar);
            }
            return m().get(obj);
        }

        public void v(Object obj) {
            m().remove(obj);
            n().remove(obj);
        }

        public void l(Map<Object, ah> map) {
            this.w = map;
        }
    }

    private void ay(Object obj) {
        ah ahVar = (ah) this;
        if (ahVar.aF == 8) {
            String str = (String) obj;
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case -1106363674:
                    if (str.equals("length")) {
                        c = 0;
                        break;
                    }
                    break;
                case -598792926:
                    if (str.equals("prototype")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3373707:
                    if (str.equals("name")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    f().g = 32768;
                    return;
                case 1:
                    f().d = 32768;
                    return;
                case 2:
                    f().f = 32768;
                    return;
                default:
                    return;
            }
        } else if (ahVar.aF == 5 && obj.equals("length")) {
            f().g = 32768;
        }
    }

    public ah B(com.xunmeng.el.v8.core.f fVar, Object obj, ah ahVar) {
        return E(fVar, obj, ahVar, null);
    }

    public boolean D() {
        if (((ah) this).aF == 5) {
            return true;
        }
        return false;
    }

    public ah E(com.xunmeng.el.v8.core.f fVar, Object obj, ah ahVar, ah ahVar2) {
        Object obj2;
        ah ahVar3 = (ah) this;
        if (ahVar3.aF == 5) {
            boolean z = obj instanceof ah;
            if (z) {
                obj2 = o((ah) obj, fVar, true);
            } else {
                obj2 = obj;
            }
            if (obj2 instanceof Number) {
                long g = com.xunmeng.el.v8.c.f.g((Number) obj2, -1L);
                if (g >= 0) {
                    ah r = r(obj2);
                    if (r != null) {
                        if (r.aF == 7) {
                            return ah.bk();
                        }
                        if (r.aF != 8) {
                            M2Error.f(fVar, 4, "'get' property of one property in 'Properties' is\n    a number primitive");
                        }
                        return fVar.T(r, null, ahVar3);
                    }
                    int i = (int) g;
                    if (i >= 0 && i < ahVar3.aJ && ahVar3.aE[i] != ah.aw) {
                        return (ah) ahVar3.aE[i];
                    }
                }
                ah C = C(obj2, null);
                if (C != null) {
                    return C;
                }
                ah ax = ax(fVar, obj2, ahVar, ahVar2, this.f17245a);
                if (ax == ahVar && z) {
                    Object o = o((ah) obj, fVar, false);
                    ah C2 = C(o, null);
                    if (C2 != null) {
                        return C2;
                    }
                    return ax(fVar, o, ahVar, ahVar2, this.f17245a);
                }
                return ax;
            }
        }
        return F(fVar, obj, ahVar, ahVar2);
    }

    public ah K(com.xunmeng.el.v8.core.f fVar, String str) {
        return B(fVar, str, null);
    }

    public ah L(Object obj, ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        ah ahVar2 = (ah) this;
        if (ahVar2.aF == 5) {
            if ("length".equals(obj)) {
                return com.xunmeng.pinduoduo.m2.core.a.e.d(ahVar2, fVar);
            }
            if (obj instanceof Number) {
                long g = com.xunmeng.el.v8.c.f.g((Number) obj, -1L);
                if (g >= 0) {
                    ah r = r(obj);
                    if (r != null) {
                        if (r.aF == 7) {
                            return ah.bk();
                        }
                        if (r.aF != 8) {
                            M2Error.f(fVar, 4, "'get' property of one property in 'Properties' is\n    a number primitive");
                        }
                        return fVar.T(r, null, ahVar2);
                    }
                    int i = (int) g;
                    if (i >= 0 && i < ahVar2.aJ && ahVar2.aE[i] != ah.aw) {
                        return (ah) ahVar2.aE[i];
                    }
                    ah C = C(obj, null);
                    if (C != null) {
                        return C;
                    }
                    return ahVar;
                }
            }
        }
        if (f().s(obj)) {
            return f().t(ahVar2, obj, fVar);
        }
        return ahVar;
    }

    public boolean M(Object obj, ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        return Q(obj, ahVar, null, fVar);
    }

    public void R(com.xunmeng.el.v8.core.f fVar) {
        a aVar;
        if (((ah) this).aF == 6 && (aVar = this.b) != null && aVar.f17246a != -1) {
            if (this.b.c != null) {
                for (int i = 0; i < this.b.c.length; i++) {
                    String str = this.b.c[i];
                    if (str != null) {
                        S(str, ah.aM(this.b.b[i]), null, fVar);
                    }
                }
                this.b.c = null;
            }
            this.b.b = null;
            this.b.f17246a = -1;
        }
    }

    public void V(String str, ah ahVar) {
        U(str, ahVar, 2);
    }

    public void W(int i, String str, int i2, ah ahVar, int i3) {
        try {
            V(str, ah.aX(i, str, i2, null, ahVar, i3));
        } catch (Exception unused) {
            Log.e("initStaticMethod", "error");
        }
    }

    public final boolean aa(Object obj, com.xunmeng.el.v8.core.f fVar) {
        boolean z;
        ah ahVar = (ah) this;
        if (ahVar.aF == 5) {
            long j = -1;
            if (obj instanceof Number) {
                j = com.xunmeng.el.v8.c.f.g((Number) obj, -1L);
            }
            if (j >= 0) {
                if (j < ahVar.aJ && ahVar.aE[(int) j] != ah.aw) {
                    z = true;
                } else {
                    z = false;
                }
                if (ahVar.d()) {
                    return z;
                }
                if (z) {
                    return true;
                }
            }
        }
        if (!f().s(obj)) {
            return false;
        }
        return true;
    }

    public final ah ac(ah ahVar, Object obj, com.xunmeng.el.v8.core.f fVar) {
        return ad(ahVar, obj, null, fVar);
    }

    final ah ad(ah ahVar, Object obj, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
        ah ahVar3;
        boolean z;
        ah ahVar4 = (ah) this;
        if (ahVar4.aF == 5) {
            long j = -1;
            if (obj instanceof String) {
                if (obj.equals("length")) {
                    return com.xunmeng.pinduoduo.m2.core.a.e.d(ahVar4, fVar);
                }
            } else if (obj instanceof Number) {
                j = com.xunmeng.el.v8.c.f.g((Number) obj, -1L);
            }
            if (j >= 0) {
                if (j < ahVar4.aJ && ahVar4.aE[(int) j] != ah.aw) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return (ah) ahVar4.aE[(int) j];
                }
                if (ahVar4.d()) {
                    return ah.bk();
                }
            }
        }
        if (ahVar4.ax) {
            ah[] ahVarArr = {ah.at};
            if (obj instanceof String) {
                ahVar3 = new ah((String) obj);
            } else {
                ahVar3 = new ah((com.xunmeng.pinduoduo.m2.m2function.i) obj);
            }
            bb.q(ahVar4, ahVar3, ahVarArr, fVar, ahVar);
            if (ahVarArr[0].aF == 7) {
                return null;
            }
            return ahVarArr[0];
        }
        return f().u(ahVar, obj, ahVar2, fVar);
    }

    public Object ai(int i, com.xunmeng.el.v8.core.f fVar) {
        ah ahVar = (ah) this;
        int i2 = ahVar.aF;
        if (i2 != 5) {
            if (i2 != 6 && i2 != 7) {
                if (i2 != 8) {
                    return ah.bk();
                }
                switch (i) {
                    case 7:
                        if (f().g >= 0) {
                            if (ahVar.aS()) {
                                return C("length", new ah(0L));
                            }
                            return new ah(((ak.a) ahVar.az).f17258a.f - 2);
                        }
                        return ah.aw;
                    case 8:
                        if (f().f >= 0) {
                            if (ahVar.aS()) {
                                return new ah(ahVar.aT());
                            }
                            return new ah("上层函数，位置未知name");
                        }
                        return ah.aw;
                    case 9:
                        return ah.bk();
                    case 10:
                        return y(fVar);
                    default:
                        return null;
                }
            }
            return ah.bk();
        } else if (i != 1) {
            return null;
        } else {
            return com.xunmeng.pinduoduo.m2.core.a.e.d(ahVar, fVar);
        }
    }

    protected void aj(int i, ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        ah ahVar2 = (ah) this;
        int i2 = ahVar2.aF;
        if (i2 != 5) {
            if (i2 == 8) {
                if (i != 7) {
                    if (i != 8) {
                        if (i == 10 && (f().d & 1) == 0) {
                            try {
                                ((ah) this).bB(ahVar);
                                return;
                            } catch (Exception unused) {
                                Log.e("setInstanceIdValue", "error");
                                return;
                            }
                        }
                        return;
                    }
                    ((ak.a) ahVar2.az).e = ahVar.aO();
                    return;
                }
                f().p(ahVar2, "length", ahVar, fVar);
            }
        } else if (i == 1) {
            if (ahVar.aF == 7) {
                M2Error.f(fVar, 1, " Invalid array length");
            } else if (ahVar.aF == 3 && ((int) ahVar.aB) != ahVar.aB) {
                M2Error.f(fVar, 1, " Invalid array length");
            }
            com.xunmeng.pinduoduo.m2.core.a.e.f(ahVar2, ahVar, fVar);
        }
    }

    protected void ak(int i, ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        ah ahVar2 = (ah) this;
        int i2 = ahVar2.aF;
        if (i2 != 5) {
            if (i2 == 8) {
                if (i != 7) {
                    if (i != 8) {
                        if (i == 10 && (f().d & 1) == 0) {
                            try {
                                ((ah) this).bB(ahVar);
                                return;
                            } catch (Exception unused) {
                                Log.e("setInstanceIdValue", "error");
                                return;
                            }
                        }
                        return;
                    }
                    f().q(ahVar2, "name", ahVar, fVar);
                    return;
                }
                f().q(ahVar2, "length", ahVar, fVar);
            }
        } else if (i == 1) {
            if (ahVar.aF == 7) {
                M2Error.f(fVar, 1, " Invalid array length");
            } else if (ahVar.aF == 3 && ((int) ahVar.aB) != ahVar.aB) {
                M2Error.f(fVar, 1, " Invalid array length");
            }
            com.xunmeng.pinduoduo.m2.core.a.e.j(ahVar2, ahVar, fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void am(int i, int i2) {
        ah ahVar = (ah) this;
        if (ahVar.aF == 8) {
            if (i != 7) {
                if (i != 8) {
                    if (i == 10) {
                        f().d = i2;
                        return;
                    }
                    return;
                }
                f().f = i2;
                return;
            }
            f().g = i2;
        } else if (ahVar.aF == 5 && i == 1) {
            f().g = i2;
        }
    }

    public ah ao(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        return fVar.T(ahVar, null, (ah) this);
    }

    public Object aq(int i, com.xunmeng.el.v8.core.f fVar) {
        boolean z;
        String str;
        ah T;
        for (int i2 = 0; i2 < 2; i2++) {
            if (i != 2 ? i2 == 1 : i2 == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str = "toString";
            } else {
                str = "valueOf";
            }
            ah B = B(fVar, str, ah.aw);
            if (B.aF == 8 && (T = fVar.T(B, null, (ah) this)) != null) {
                int i3 = T.aF;
                if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4 && i3 != 7 && i3 != 10) {
                    if (i3 == 11) {
                        return (com.xunmeng.pinduoduo.m2.m2function.i) T.az;
                    }
                } else {
                    return T.toString();
                }
            }
        }
        M2Error.f(fVar, 4, "msg.default.value undefined");
        return null;
    }

    protected static int ah(int i, int i2) {
        return (i << 16) | i2;
    }

    public static Object an(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        if (ahVar == null) {
            return "null";
        }
        if (ahVar.aF == 7) {
            return "undefined";
        }
        if (ahVar.aF == 10) {
            return "null";
        }
        if (ahVar.aF == 2) {
            return ahVar.aO();
        }
        if (ahVar.aF == 4) {
            return ahVar.aC + com.pushsdk.a.d;
        } else if (ahVar.aF == 3) {
            return ahVar.aB + com.pushsdk.a.d;
        } else {
            if (ahVar.aF == 11) {
                M2Error.f(fVar, 4, "msg.not.a.string");
            }
            ah ap = ahVar.ap(fVar.i.x().K(fVar, "toPrimitive"), fVar);
            if (ap != null) {
                ah ao = ahVar.ao(ap, fVar);
                if (ao.aF == 11) {
                    return (com.xunmeng.pinduoduo.m2.m2function.i) ao.az;
                }
                return ao.toString();
            }
            return ahVar.aq(2, fVar);
        }
    }

    private void ar(com.xunmeng.el.v8.core.f fVar, Object obj, ah ahVar) {
        if (ahVar.ab("value")) {
            at(obj, null);
            as(obj, null);
            return;
        }
        for (ah ahVar2 = ahVar; ahVar2 != null; ahVar2 = ahVar2.f17245a) {
            if (ahVar2.ab("set") || ahVar2.ab("get")) {
                if (ahVar2.f().m().get("set") != null) {
                    av(fVar, obj, ahVar2.f().t(ahVar, "set", fVar));
                }
                if (ahVar2.f().m().get("get") != null) {
                    au(fVar, obj, ahVar2.f().t(ahVar, "get", fVar));
                }
                f().m().put(obj, ah.bn());
                ah ahVar3 = (ah) this;
                if (ahVar3.aF == 5 && d()) {
                    O(new ah(ahVar3.aJ), fVar);
                    e(false);
                    return;
                }
                return;
            }
        }
        at(obj, null);
        as(obj, null);
    }

    private void au(com.xunmeng.el.v8.core.f fVar, Object obj, ah ahVar) {
        if (ahVar.aF != 8 && ahVar.aF != 7) {
            M2Error.f(fVar, 4, "Getter must be a function");
        }
        at(obj, ahVar);
    }

    private void av(com.xunmeng.el.v8.core.f fVar, Object obj, ah ahVar) {
        if (ahVar.aF != 8 && ahVar.aF != 7) {
            M2Error.f(fVar, 4, "TypeError: Setter must be a function");
        }
        as(obj, ahVar);
    }

    private int aw(com.xunmeng.el.v8.core.f fVar, int i, Object obj, ah ahVar) {
        int i2;
        ah I = ahVar.I("enumerable", ah.aw, fVar);
        if (I != ah.aw) {
            if (I.bq()) {
                i &= -3;
            } else {
                i |= 2;
            }
        }
        ah I2 = ahVar.I("writable", ah.aw, fVar);
        if (I2 != ah.aw) {
            if (I2.bq()) {
                i &= -2;
            } else {
                i |= 1;
            }
        }
        ah I3 = ahVar.I("configurable", ah.aw, fVar);
        if (I3 != ah.aw) {
            if (I3.bq()) {
                i2 = i & (-5);
            } else {
                i2 = i | 4;
            }
            return i2;
        }
        return i;
    }

    public static ah g(ak.a aVar, ah ahVar) {
        ah ahVar2 = new ah();
        ahVar2.aF = 6;
        ah ahVar3 = new ah();
        ahVar3.aF = 8;
        ahVar3.az = aVar;
        try {
            ahVar2.f().m().put("constructor", ahVar3);
        } catch (Exception unused) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073St", "0");
        }
        ahVar2.q("constructor", 2);
        ahVar2.f17245a = ahVar;
        return ahVar2;
    }

    public static Object o(ah ahVar, com.xunmeng.el.v8.core.f fVar, boolean z) {
        Object an;
        if (ahVar.aF == 4) {
            if (z) {
                return Long.valueOf(ahVar.aC);
            }
            return ahVar.aC + com.pushsdk.a.d;
        } else if (ahVar.aF == 3) {
            double d = ahVar.aB;
            long round = Math.round(d);
            if (round == d) {
                if (z) {
                    return Long.valueOf(round);
                }
                return round + com.pushsdk.a.d;
            }
            return an(ahVar, fVar);
        } else if (ahVar.aF == 11) {
            return ahVar.az;
        } else {
            if (ahVar.aF == 2) {
                an = ahVar.aO();
            } else if (ahVar.aF == 1) {
                if (ahVar.aA) {
                    return "true";
                }
                return "false";
            } else {
                an = an(ahVar, fVar);
                if (an instanceof com.xunmeng.pinduoduo.m2.m2function.i) {
                    return an;
                }
            }
            long h = com.xunmeng.el.v8.c.f.h((String) an);
            if (h >= 0) {
                return h + com.pushsdk.a.d;
            }
            return an;
        }
    }

    public static Object p(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        switch (ahVar.aF) {
            case 1:
                if (ahVar.aA) {
                    return "true";
                }
                return "false";
            case 2:
                return ahVar.aO();
            case 3:
                double d = ahVar.aB;
                long round = Math.round(d);
                if (round == d) {
                    return round + com.pushsdk.a.d;
                }
                return an(ahVar, fVar);
            case 4:
                return ahVar.aC + com.pushsdk.a.d;
            case 5:
                Object an = an(ahVar, fVar);
                if (an instanceof com.xunmeng.pinduoduo.m2.m2function.i) {
                }
                return an;
            case 6:
                Object an2 = an(ahVar, fVar);
                if (an2 instanceof com.xunmeng.pinduoduo.m2.m2function.i) {
                }
                return an2;
            case 7:
                Object an3 = an(ahVar, fVar);
                if (an3 instanceof com.xunmeng.pinduoduo.m2.m2function.i) {
                }
                return an3;
            case 8:
                Object an4 = an(ahVar, fVar);
                if (an4 instanceof com.xunmeng.pinduoduo.m2.m2function.i) {
                }
                return an4;
            case 9:
                Object an5 = an(ahVar, fVar);
                if (an5 instanceof com.xunmeng.pinduoduo.m2.m2function.i) {
                }
                return an5;
            case 10:
                Object an6 = an(ahVar, fVar);
                if (an6 instanceof com.xunmeng.pinduoduo.m2.m2function.i) {
                }
                return an6;
            case 11:
                return ahVar.az;
            default:
                Object an7 = an(ahVar, fVar);
                if (an7 instanceof com.xunmeng.pinduoduo.m2.m2function.i) {
                    return an7;
                }
                return an7;
        }
    }

    public ah A(com.xunmeng.el.v8.core.f fVar, Object obj) {
        if (obj instanceof ah) {
            obj = o((ah) obj, fVar, D());
        } else if ((obj instanceof Number) && !D()) {
            obj = String.valueOf(obj);
        }
        return B(fVar, obj, null);
    }

    public ah G(com.xunmeng.el.v8.core.f fVar, Object obj, ah ahVar, ah ahVar2) {
        if (obj instanceof ah) {
            obj = o((ah) obj, fVar, false);
        }
        int ag = ag(obj);
        if (ag == 0) {
            for (BaseTValue baseTValue = this; baseTValue != null; baseTValue = baseTValue.f17245a) {
                ah ad = baseTValue.ad((ah) this, obj, ahVar2, fVar);
                if (ad != null) {
                    return ad;
                }
            }
            return ahVar;
        }
        return (ah) ai(65535 & ag, fVar);
    }

    public ah H(com.xunmeng.el.v8.core.f fVar, Object obj) {
        int b;
        if (obj instanceof Number) {
            int intValue = ((Integer) obj).intValue();
            if (intValue >= 0) {
                ah ahVar = (ah) this;
                if (intValue < ahVar.aD.length()) {
                    ah r = r(obj);
                    if (r != null) {
                        if (r.aF == 7) {
                            return ah.bk();
                        }
                        if (r.aF != 8) {
                            M2Error.f(fVar, 4, "'get' property of one property in 'Properties' is\n    a number primitive");
                        }
                        return fVar.T(r, null, ahVar);
                    }
                    return new ah(ahVar.aD.substring(intValue, intValue + 1));
                }
            }
        } else if (obj instanceof String) {
            String str = (String) obj;
            if (com.xunmeng.el.v8.c.f.b(str, -1L) != -1 && (b = (int) com.xunmeng.el.v8.c.f.b(str, -1L)) >= 0) {
                ah ahVar2 = (ah) this;
                if (b < ahVar2.aD.length()) {
                    ah r2 = r(obj);
                    if (r2 != null) {
                        if (r2.aF == 7) {
                            return ah.bk();
                        }
                        if (r2.aF != 8) {
                            M2Error.f(fVar, 4, "'get' property of one property in 'Properties' is\n    a number primitive");
                        }
                        return fVar.T(r2, null, ahVar2);
                    }
                    return new ah(ahVar2.aD.substring(b, b + 1));
                }
            }
        }
        return null;
    }

    public boolean Q(Object obj, ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
        Object obj2;
        if (ae()) {
            return false;
        }
        ah ahVar3 = (ah) this;
        if (ahVar3.aF == 5) {
            if (obj instanceof ah) {
                obj2 = o((ah) obj, fVar, true);
            } else {
                obj2 = obj;
            }
            if (obj2 instanceof Number) {
                long g = com.xunmeng.el.v8.c.f.g((Number) obj2, -1L);
                long c = com.xunmeng.pinduoduo.m2.core.a.e.c(ahVar3, fVar);
                if (g >= c && !f().h) {
                    M2Error.f(fVar, 4, "Strict Mode:Cannot redefine property:" + obj2);
                }
                if (g >= 0) {
                    int Y = Y(obj2);
                    if (d() && g < com.xunmeng.pinduoduo.m2.core.a.a.f17250a) {
                        if ((Y & 1) != 0) {
                            M2Error.f(fVar, 4, "Cannot redefine property:" + obj2);
                        }
                        if (ahVar3.ar == 23) {
                            if (g < ahVar3.aJ) {
                                ahVar3.aE[(int) g] = ahVar;
                            } else {
                                ahVar3.f().m().put(Long.valueOf(g), ahVar);
                            }
                            return true;
                        }
                        int i = (int) g;
                        ahVar3.bK(i + 1);
                        for (int i2 = ahVar3.aJ; i2 <= i; i2++) {
                            ahVar3.bN(ah.aw);
                        }
                        ahVar3.aE[i] = ahVar;
                        return true;
                    }
                    if (g >= c) {
                        O(new ah(1 + g), fVar);
                    }
                    e(false);
                    f().p(ahVar3, obj2, ahVar, fVar);
                    if (g < ahVar3.aJ) {
                        ahVar3.aE[(int) g] = ah.aw;
                    }
                    return true;
                }
            }
            if (d()) {
                if (ahVar3.aE != null) {
                    O(new ah(ahVar3.aJ), fVar);
                }
                e(false);
            }
        } else {
            R(fVar);
        }
        return S(obj, ahVar, ahVar2, fVar);
    }

    public boolean S(Object obj, ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
        if (obj instanceof ah) {
            obj = o((ah) obj, fVar, false);
        }
        Object obj2 = obj;
        int ag = ag(obj2);
        if (ag == 0) {
            if (!f().s(obj2) && !this.b.h) {
                M2Error.f(fVar, 4, "Strict Mode:Cannot redefine property:" + obj2);
                return false;
            }
            this.b.r((ah) this, obj2, ahVar, ahVar2, fVar);
        } else if (x()) {
            return false;
        } else {
            if (((ag >>> 16) & 1) == 0) {
                aj(ag & 4095, ahVar, fVar);
            }
        }
        return true;
    }

    public boolean X(Object obj, com.xunmeng.el.v8.core.f fVar) {
        if (obj instanceof ah) {
            ah ahVar = (ah) obj;
            int i = ahVar.aF;
            if (i != 2) {
                if (i != 3 && i != 4) {
                    if (i != 11) {
                        obj = null;
                    } else {
                        obj = ahVar.az;
                    }
                } else {
                    obj = Double.valueOf(ahVar.br());
                }
            } else {
                obj = ahVar.aO();
            }
        }
        if (ae()) {
            return false;
        }
        ah ahVar2 = (ah) this;
        if (ahVar2.aF == 5 && (obj instanceof Number)) {
            long g = com.xunmeng.el.v8.c.f.g((Number) obj, -1L);
            if (g >= 0) {
                if ((Y(obj) & 4) != 0) {
                    return false;
                }
                if (g < ahVar2.aJ) {
                    ahVar2.aE[(int) g] = ah.aw;
                }
                if (!ahVar2.d()) {
                    if ((Y(obj) & 4) != 0) {
                        M2Error.f(fVar, 4, "Strict Mode:Cannot delete property " + obj.toString());
                    }
                    f().v(obj);
                }
                return true;
            }
        }
        if ((Y(obj) & 4) != 0) {
            M2Error.f(fVar, 4, "Strict Mode:Cannot delete property " + obj.toString());
        }
        if (ag(obj) != 0) {
            ay(obj);
        } else {
            f().v(obj);
        }
        return true;
    }

    public int Z(ah ahVar) {
        Object obj;
        if (ahVar.aF == 2) {
            obj = ahVar.aO();
        } else if (ahVar.aF == 11) {
            obj = ahVar.az;
        } else {
            obj = null;
        }
        int ag = ag(obj);
        if (ag != 0) {
            return ag >>> 16;
        }
        return t(obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
        if (r7.equals("prototype") == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int ag(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof java.lang.String
            r1 = 0
            if (r0 == 0) goto L7a
            r0 = r6
            com.xunmeng.pinduoduo.m2.core.ah r0 = (com.xunmeng.pinduoduo.m2.core.ah) r0
            int r2 = r0.aF
            r3 = 1
            java.lang.String r4 = "length"
            r5 = 8
            if (r2 != r5) goto L64
            java.lang.String r7 = (java.lang.String) r7
            r7.hashCode()
            r0 = -1
            int r2 = r7.hashCode()
            switch(r2) {
                case -1106363674: goto L34;
                case -598792926: goto L2b;
                case 3373707: goto L20;
                default: goto L1e;
            }
        L1e:
            r3 = -1
            goto L3c
        L20:
            java.lang.String r2 = "name"
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto L29
            goto L1e
        L29:
            r3 = 2
            goto L3c
        L2b:
            java.lang.String r2 = "prototype"
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto L3c
            goto L1e
        L34:
            boolean r7 = r7.equals(r4)
            if (r7 != 0) goto L3b
            goto L1e
        L3b:
            r3 = 0
        L3c:
            switch(r3) {
                case 0: goto L58;
                case 1: goto L4b;
                case 2: goto L40;
                default: goto L3f;
            }
        L3f:
            goto L7a
        L40:
            com.xunmeng.pinduoduo.m2.core.BaseTValue$a r7 = r6.f()
            int r7 = r7.f
            int r7 = ah(r7, r5)
            return r7
        L4b:
            com.xunmeng.pinduoduo.m2.core.BaseTValue$a r7 = r6.f()
            int r7 = r7.d
            r0 = 10
            int r7 = ah(r7, r0)
            return r7
        L58:
            com.xunmeng.pinduoduo.m2.core.BaseTValue$a r7 = r6.f()
            int r7 = r7.g
            r0 = 7
            int r7 = ah(r7, r0)
            return r7
        L64:
            int r0 = r0.aF
            r2 = 5
            if (r0 != r2) goto L7a
            boolean r7 = r7.equals(r4)
            if (r7 == 0) goto L7a
            com.xunmeng.pinduoduo.m2.core.BaseTValue$a r7 = r6.f()
            int r7 = r7.g
            int r7 = ah(r7, r3)
            return r7
        L7a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.core.BaseTValue.ag(java.lang.Object):int");
    }

    public boolean d() {
        if (this.b == null) {
            return true;
        }
        return f().j;
    }

    public a f() {
        if (this.b == null) {
            this.b = new a();
        }
        return this.b;
    }

    protected boolean h(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        if (!ahVar.z("value", fVar) && !ahVar.z("writable", fVar)) {
            return false;
        }
        return true;
    }

    protected boolean i(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        if (!ahVar.z("get", fVar) && !ahVar.z("set", fVar)) {
            return false;
        }
        return true;
    }

    protected boolean j(ah ahVar, ah ahVar2) {
        if (ahVar2 == null) {
            return true;
        }
        if (ahVar == null) {
            return false;
        }
        if (ahVar2.aF == 3 && Double.isNaN(ahVar.aB)) {
            return Double.isNaN(ahVar.aB);
        }
        return ahVar.equals(ahVar2);
    }

    protected void m(com.xunmeng.el.v8.core.f fVar, int i, ah ahVar, ah ahVar2) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if ((i & 4) == 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 1) == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 2) == 0) {
            z3 = true;
        }
        if (!z) {
            if (v(ahVar2, fVar)) {
                M2Error.f(fVar, 4, "msg.change.configurable.false.to.true");
            }
            if (z3 != u(ahVar2, fVar)) {
                M2Error.f(fVar, 4, "msg.change.enumerable.with.configurable.false");
            }
            boolean h = h(ahVar2, fVar);
            boolean i2 = i(ahVar2, fVar);
            if (h || i2) {
                if (h && h(ahVar, fVar)) {
                    if (!z2) {
                        if (w(ahVar2, fVar)) {
                            M2Error.f(fVar, 4, "msg.change.writable.false.to.true.with.writable.false");
                        }
                        if (!j(ahVar.ac(ahVar, "value", fVar), ahVar2.B(fVar, "value", null))) {
                            M2Error.f(fVar, 4, "msg.change.value.with.writable.false");
                        }
                    }
                } else if (i2 && i(ahVar, fVar)) {
                    if (!j(ahVar.ac(ahVar, "set", fVar), ahVar2.B(fVar, "set", null))) {
                        M2Error.f(fVar, 4, "msg.change.setter.with.configurable.false");
                    }
                    if (!j(ahVar.ac(ahVar, "get", fVar), ahVar2.B(fVar, "get", null))) {
                        M2Error.f(fVar, 4, "msg.change.getter.with.configurable.false");
                    }
                } else {
                    if (h(ahVar, fVar)) {
                        M2Error.f(fVar, 4, "msg.change.property.data.to.accessor.with.configurable.false");
                    }
                    M2Error.f(fVar, 4, "msg.change.property.accessor.to.data.with.configurable.false");
                }
            }
        }
    }

    public boolean n(Object obj, ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        Object obj2 = obj;
        if (obj2 instanceof ah) {
            obj2 = o((ah) obj2, fVar, D());
        }
        k(fVar, ahVar);
        ah ahVar2 = (ah) this;
        int i = 7;
        if (ahVar2.aF == 5) {
            if (obj2 instanceof Number) {
                long g = com.xunmeng.el.v8.c.f.g((Number) obj2, -1L);
                Long valueOf = Long.valueOf(g);
                if (g >= 0) {
                    l(fVar, valueOf, ahVar2, ahVar);
                    if (g >= com.xunmeng.pinduoduo.m2.core.a.e.d(ahVar2, fVar).bu() && (f().g & 1) != 0) {
                        M2Error.f(fVar, 4, "Cannot redefine property:" + g);
                    }
                    if (aa(valueOf, fVar)) {
                        i = t(valueOf);
                    }
                    int aw = aw(fVar, i, valueOf, ahVar);
                    ar(fVar, valueOf, ahVar);
                    q(valueOf, aw);
                    if (ahVar2.d() && g < com.xunmeng.pinduoduo.m2.core.a.a.f17250a) {
                        int i2 = (int) g;
                        ahVar2.bK(i2 + 1);
                        for (int i3 = ahVar2.aJ; i3 <= i2; i3++) {
                            ahVar2.bN(ah.aw);
                        }
                        ah I = ahVar.I("value", ah.aw, fVar);
                        if (I != ah.aw) {
                            ahVar2.aE[i2] = I;
                            return true;
                        }
                    }
                    long c = com.xunmeng.pinduoduo.m2.core.a.e.c(ahVar2, fVar);
                    if (g >= c) {
                        O(new ah(1 + g), fVar);
                    } else if (d()) {
                        O(new ah(c), fVar);
                    }
                    ah B = ahVar.B(fVar, "value", ah.aw);
                    if (g < ahVar2.aJ) {
                        if (B == ah.aw) {
                            B = ah.aN((ah) ahVar2.aE[(int) g]);
                        }
                        ahVar2.aE[(int) g] = ah.aw;
                    }
                    e(false);
                    this.b.m().put(valueOf, B);
                    return true;
                }
            }
            if (d()) {
                O(new ah(ahVar2.aJ), fVar);
                e(false);
            }
        }
        int ag = ag(obj2);
        if (ag == 0) {
            if (f().i) {
                return false;
            }
            if (!ahVar.bC()) {
                M2Error.f(fVar, 4, "description is undefined but type is" + ahVar.aF);
            }
            l(fVar, obj2, ahVar2, ahVar);
            ah I2 = ahVar.I("value", ah.aw, fVar);
            if (aa(obj2, fVar)) {
                i = t(obj2);
            }
            int aw2 = aw(fVar, i, obj2, ahVar);
            if (I2 != ah.aw) {
                f().m().put(obj2, I2);
            } else if (!f().s(obj2)) {
                f().m().put(obj2, ah.bn());
            }
            ar(fVar, obj2, ahVar);
            q(obj2, aw2);
            return true;
        }
        int i4 = 65535 & ag;
        int i5 = ag >>> 16;
        if (ahVar2.aF == 5 && (obj2 instanceof String) && obj2.equals("length")) {
            m(fVar, i5, com.xunmeng.pinduoduo.m2.core.a.i.D(ahVar2, obj2, fVar), ahVar);
            ah I3 = ahVar.I("value", ah.aw, fVar);
            if (I3 != ah.aw) {
                ak(i4, I3, fVar);
            }
        } else {
            m(fVar, i5, com.xunmeng.pinduoduo.m2.core.a.i.D(ahVar2, obj2, fVar), ahVar);
            ah I4 = ahVar.I("value", ah.aw, fVar);
            if (I4 != ah.aw && (i5 & 1) == 0) {
                ak(i4, I4, fVar);
            }
        }
        ar(fVar, obj2, ahVar);
        al(obj2, aw(fVar, i5, obj2, ahVar));
        return true;
    }

    public ah r(Object obj) {
        Map<Object, a.C0717a> map;
        a.C0717a c0717a;
        a aVar = this.b;
        if (aVar == null || (map = aVar.k) == null || (c0717a = map.get(obj)) == null) {
            return null;
        }
        return c0717a.f17247a;
    }

    public ah s(Object obj) {
        Map<Object, a.C0717a> map;
        a.C0717a c0717a;
        a aVar = this.b;
        if (aVar == null || (map = aVar.k) == null || (c0717a = map.get(obj)) == null) {
            return null;
        }
        return c0717a.b;
    }

    public int t(Object obj) {
        Map<Object, a.C0717a> map;
        a.C0717a c0717a;
        a aVar = this.b;
        if (aVar == null || (map = aVar.k) == null || (c0717a = map.get(obj)) == null) {
            return 0;
        }
        return c0717a.c;
    }

    public boolean u(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        ah I = ahVar.I("enumerable", null, fVar);
        if (I == null) {
            return false;
        }
        return I.bq();
    }

    public boolean v(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        ah I = ahVar.I("configurable", null, fVar);
        if (I == null) {
            return false;
        }
        return I.bq();
    }

    public boolean w(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        ah I = ahVar.I("writable", null, fVar);
        if (I == null) {
            return false;
        }
        return I.bq();
    }

    public boolean z(Object obj, com.xunmeng.el.v8.core.f fVar) {
        if (obj instanceof ah) {
            obj = o((ah) obj, fVar, false);
        }
        if (f().s(obj)) {
            return true;
        }
        for (ah ahVar = this.f17245a; ahVar != null; ahVar = ahVar.f17245a) {
            if (ahVar.aa(obj, fVar)) {
                return true;
            }
        }
        return false;
    }

    private void as(Object obj, ah ahVar) {
        a.C0717a c0717a = f().n().get(obj);
        if (c0717a == null) {
            a.C0717a c0717a2 = new a.C0717a();
            c0717a2.b = ahVar;
            f().k.put(obj, c0717a2);
            return;
        }
        c0717a.b = ahVar;
    }

    private void at(Object obj, ah ahVar) {
        a.C0717a c0717a = f().n().get(obj);
        if (c0717a == null) {
            a.C0717a c0717a2 = new a.C0717a();
            c0717a2.f17247a = ahVar;
            f().k.put(obj, c0717a2);
            return;
        }
        c0717a.f17247a = ahVar;
    }

    private ah ax(com.xunmeng.el.v8.core.f fVar, Object obj, ah ahVar, ah ahVar2, ah ahVar3) {
        int ag = ag(obj);
        if (ag == 0) {
            while (ahVar3 != null) {
                ah ad = ahVar3.ad((ah) this, obj, ahVar2, fVar);
                if (ad != null) {
                    return ad;
                }
                ahVar3 = ahVar3.f17245a;
            }
            return ahVar;
        }
        return (ah) ai(65535 & ag, fVar);
    }

    public ah C(Object obj, ah ahVar) {
        ah ahVar2 = f().m().get(obj);
        if (ahVar2 == null) {
            return ahVar;
        }
        return ahVar2;
    }

    public ah F(com.xunmeng.el.v8.core.f fVar, Object obj, ah ahVar, ah ahVar2) {
        R(fVar);
        return G(fVar, obj, ahVar, ahVar2);
    }

    public ah I(Object obj, ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        return (ah) J(obj, ahVar, fVar);
    }

    public Object J(Object obj, Object obj2, com.xunmeng.el.v8.core.f fVar) {
        int ag = ag(obj);
        if (ag == 0) {
            for (BaseTValue baseTValue = this; baseTValue != null; baseTValue = baseTValue.f17245a) {
                ah ad = baseTValue.ad((ah) this, obj, null, fVar);
                if (ad != null) {
                    return ad;
                }
            }
            return obj2;
        }
        return ai(65535 & ag, fVar);
    }

    public void N(Object obj, ah ahVar) {
        f().m().put(obj, ahVar);
    }

    public void O(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        if (ae()) {
            return;
        }
        int ag = ag("length");
        if (ag == 0) {
            if ((Y("length") & 1) != 0) {
                M2Error.f(fVar, 4, "Cannot redefine property:length");
            }
            if (!f().s("length") && !f().h) {
                M2Error.f(fVar, 4, "Strict Mode:Cannot redefine property:length");
                return;
            }
            N("length", ah.aM(ahVar));
        } else if (!x() && ((ag >>> 16) & 1) == 0) {
            N("length", ah.aM(ahVar));
        }
    }

    public boolean P(com.xunmeng.el.v8.core.f fVar, boolean z) {
        int i;
        if (ae()) {
            return false;
        }
        int ag = ag("length");
        if (ag == 0) {
            i = Y("length");
        } else if (x()) {
            return false;
        } else {
            i = ag >>> 16;
        }
        if (!z && (i & 1) != 0) {
            M2Error.f(fVar, 4, "Cannot redefine property:length");
            return false;
        } else if (f().s("length") || f().h) {
            return true;
        } else {
            M2Error.f(fVar, 4, "Strict Mode:Cannot redefine property:length");
            return false;
        }
    }

    public boolean T(Object obj, ah ahVar, ah ahVar2, com.xunmeng.el.v8.core.f fVar) {
        if (ae()) {
            return false;
        }
        ah ahVar3 = (ah) this;
        if (ahVar3.aF == 5) {
            if (-1 >= com.xunmeng.pinduoduo.m2.core.a.e.c(ahVar3, fVar) && !f().h) {
                M2Error.f(fVar, 4, "Strict Mode:Cannot redefine property:" + obj);
            }
            if (d() && ahVar3.aE != null) {
                O(new ah(ahVar3.aJ), fVar);
            }
        }
        int ag = ag(obj);
        if (ag == 0) {
            if (!f().s(obj) && !f().h) {
                M2Error.f(fVar, 4, "Strict Mode:Cannot redefine property:" + obj);
                return false;
            }
            f().r(ahVar3, obj, ahVar, ahVar2, fVar);
        } else if (x()) {
            return false;
        } else {
            if (((ag >>> 16) & 1) == 0) {
                aj(ag & 4095, ahVar, fVar);
            }
        }
        return true;
    }

    public void U(Object obj, ah ahVar, int i) {
        q(obj, i);
        N(obj, ahVar);
    }

    public int Y(Object obj) {
        int ag = ag(obj);
        if (ag != 0) {
            return ag >>> 16;
        }
        return t(obj);
    }

    public final boolean ab(String str) {
        return f().s(str);
    }

    public boolean ae() {
        return f().i;
    }

    public void af(boolean z) {
        f().i = z;
    }

    public void al(Object obj, int i) {
        int ag = ag(obj);
        if (ag != 0) {
            int i2 = 65535 & ag;
            if (i != (ag >>> 16)) {
                am(i2, i);
                return;
            }
            return;
        }
        q(obj, i);
    }

    public ah ap(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        return A(fVar, ahVar);
    }

    public boolean c() {
        return f().h;
    }

    public void e(boolean z) {
        f().j = z;
    }

    protected void k(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        boolean i = i(ahVar, fVar);
        if (i) {
            ah I = ahVar.I("get", ah.bn(), fVar);
            if (I.aF != 7 && I.aF != 8) {
                M2Error.f(fVar, 4, "getter notFunctionError");
            }
            ah I2 = ahVar.I("set", ah.bn(), fVar);
            if (I2.aF != 7 && I2.aF != 8) {
                M2Error.f(fVar, 4, "setter notFunctionError");
            }
        }
        if (h(ahVar, fVar) && i) {
            M2Error.f(fVar, 4, "msg.both.data.and.accessor.desc");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void l(com.xunmeng.el.v8.core.f fVar, Object obj, ah ahVar, ah ahVar2) {
        boolean z;
        boolean z2;
        if (!ahVar.aa(obj, fVar)) {
            if (!ahVar.f().h) {
                M2Error.f(fVar, 4, "msg.not.extensible");
                return;
            }
            return;
        }
        int t = ahVar.t(obj);
        boolean z3 = false;
        if ((t & 4) == 0) {
            z = true;
        } else {
            z = false;
        }
        if ((t & 1) == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((t & 2) == 0) {
            z3 = true;
        }
        ah D = com.xunmeng.pinduoduo.m2.core.a.i.D(ahVar, obj, fVar);
        if (!z) {
            if (v(ahVar2, fVar)) {
                M2Error.f(fVar, 4, "msg.change.configurable.false.to.true");
            }
            if (z3 != u(ahVar2, fVar)) {
                M2Error.f(fVar, 4, "msg.change.enumerable.with.configurable.false");
            }
            boolean h = h(ahVar2, fVar);
            boolean i = i(ahVar2, fVar);
            if (h || i) {
                if (h && h(D, fVar)) {
                    if (!z2) {
                        if (w(ahVar2, fVar)) {
                            M2Error.f(fVar, 4, "msg.change.writable.false.to.true.with.writable.false");
                        }
                        if (!j(D.ac(D, "value", fVar), ahVar2.B(fVar, "value", null))) {
                            M2Error.f(fVar, 4, "msg.change.value.with.writable.false");
                        }
                    }
                } else if (i && i(D, fVar)) {
                    if (!j(D.ac(D, "set", fVar), ahVar2.B(fVar, "set", null))) {
                        M2Error.f(fVar, 4, "msg.change.setter.with.configurable.false");
                    }
                    if (!j(D.ac(D, "get", fVar), ahVar2.B(fVar, "get", null))) {
                        M2Error.f(fVar, 4, "msg.change.getter.with.configurable.false");
                    }
                } else {
                    if (h(D, fVar)) {
                        M2Error.f(fVar, 4, "msg.change.property.data.to.accessor.with.configurable.false");
                    }
                    M2Error.f(fVar, 4, "msg.change.property.accessor.to.data.with.configurable.false");
                }
            }
        }
    }

    public void q(Object obj, int i) {
        a.C0717a c0717a = f().n().get(obj);
        if (c0717a == null) {
            a.C0717a c0717a2 = new a.C0717a();
            c0717a2.c = i;
            f().k.put(obj, c0717a2);
            return;
        }
        c0717a.c = i;
    }

    public final boolean x() {
        return f().i;
    }

    public BaseTValue y(com.xunmeng.el.v8.core.f fVar) {
        return null;
    }
}
