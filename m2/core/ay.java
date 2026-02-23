package com.xunmeng.pinduoduo.m2.core;

import com.xunmeng.pinduoduo.m2.m2function.M2Error;
import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ay {
    private static final Object j = "Map";
    private final HashMap<ah, ah> k = new HashMap<>();
    private boolean l = false;

    public ay a(ah ahVar, ah ahVar2) {
        this.k.put(ah.aM(ahVar), ah.aM(ahVar2));
        return this;
    }

    public boolean b(ah ahVar) {
        if (this.k.remove(ahVar) != null) {
            return true;
        }
        return false;
    }

    public ah c(ah ahVar) {
        ah ahVar2 = this.k.get(ahVar);
        if (ahVar2 == null) {
            return ah.bk();
        }
        return ah.aM(ahVar2);
    }

    public boolean d(ah ahVar) {
        return this.k.containsKey(ahVar);
    }

    public int e() {
        return this.k.size();
    }

    public ah f() {
        this.k.clear();
        return ah.bk();
    }

    public ah[] g() {
        Set<ah> keySet = this.k.keySet();
        ah[] ahVarArr = new ah[keySet.size()];
        int i = 0;
        for (ah ahVar : keySet) {
            ahVarArr[i] = ah.aM(ahVar);
            i++;
        }
        return ahVarArr;
    }

    public ah[] h() {
        Collection<ah> values = this.k.values();
        ah[] ahVarArr = new ah[values.size()];
        int i = 0;
        for (ah ahVar : values) {
            ahVarArr[i] = ah.aM(ahVar);
            i++;
        }
        return ahVarArr;
    }

    public void i(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        if (ahVar.aF != 10 && ahVar.aF != 7) {
            if (ahVar.aF == 5) {
                for (int i = 0; i < ahVar.aJ; i++) {
                    ah ahVar2 = (ah) ahVar.aE[i];
                    if (ahVar2.aF == 5) {
                        int i2 = ahVar2.aJ;
                        if (i2 == 0) {
                            a(ah.bk(), ah.bk());
                        } else if (i2 == 1) {
                            a(ah.aM((ah) ahVar2.aE[0]), ah.bk());
                        } else {
                            a(ah.aM((ah) ahVar2.aE[0]), (ah) ahVar2.aE[1]);
                        }
                    } else {
                        M2Error.f(fVar, 4, "Iterator value is not an Array");
                    }
                }
                return;
            }
            M2Error.f(fVar, 4, "argument is not an Array");
        }
    }
}
