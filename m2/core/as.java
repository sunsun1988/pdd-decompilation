package com.xunmeng.pinduoduo.m2.core;

import com.xunmeng.pinduoduo.m2.core.BaseTValue;
import com.xunmeng.pinduoduo.m2.core.TC39;
import com.xunmeng.pinduoduo.m2.core.af;
import com.xunmeng.pinduoduo.m2.core.ak;
import com.xunmeng.pinduoduo.m2.core.at;
import com.xunmeng.pinduoduo.m2.core.bb;
import com.xunmeng.pinduoduo.m2.m2function.M2Error;
import java.io.PrintStream;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class as {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f17260a = false;
    public static int b = 917504;
    public static int c = 4096;

    private static void A(int[] iArr, ah[] ahVarArr, int i, ak akVar, int[] iArr2) {
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        ah ahVar = ahVarArr[i3 + i];
        af.a aVar = akVar.c.b.get(i4);
        if (aVar.f17253a != null) {
            aVar.f17253a = ah.aK(ahVar);
        } else {
            ah.aL(ahVar, ahVarArr, aVar.b);
        }
    }

    private static void B(int[] iArr, ah[] ahVarArr, int i, ak akVar, int[] iArr2) {
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        af.a aVar = akVar.c.b.get(iArr[i2 + 2]);
        if (aVar.f17253a != null) {
            ah.aL(aVar.f17253a, ahVarArr, i3 + i);
        } else {
            ah.aL(ahVarArr[aVar.b], ahVarArr, i3 + i);
        }
    }

    private static void C(int[] iArr, ah[] ahVarArr, int i, int[] iArr2) {
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        ah.aL(ahVarArr[iArr[i2 + 2] + i], ahVarArr, iArr[i2 + 1] + i);
    }

    private static void D(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        String d;
        String d2;
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        ah ahVar = ahVarArr[i4 + i];
        ah ahVar2 = ahVarArr[i5 + i];
        int i6 = ahVar.aF;
        if (i6 != 2) {
            if (i6 != 3) {
                if (i6 != 4) {
                    fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.add, ahVar2);
                    return;
                }
                int i7 = ahVar2.aF;
                if (i7 != 2) {
                    if (i7 != 3) {
                        if (i7 != 4) {
                            fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.add, ahVar2);
                            return;
                        }
                        aq(ahVar.aC + ahVar2.aC, ahVarArr, i3 + i);
                        return;
                    }
                    double d3 = ahVar.aC;
                    double d4 = ahVar2.aB;
                    Double.isNaN(d3);
                    ar(d3 + d4, ahVarArr, i3 + i);
                    return;
                }
                ahVarArr[i3 + i] = new ah(ahVar.aC + ahVar2.aD);
                return;
            }
            int i8 = ahVar2.aF;
            if (i8 != 2) {
                if (i8 != 3) {
                    if (i8 != 4) {
                        fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.add, ahVar2);
                        return;
                    }
                    double d5 = ahVar.aB;
                    double d6 = ahVar2.aC;
                    Double.isNaN(d6);
                    ar(d5 + d6, ahVarArr, i3 + i);
                    return;
                }
                ar(ahVar.aB + ahVar2.aB, ahVarArr, i3 + i);
                return;
            }
            double d7 = ahVar.aB;
            StringBuilder sb = new StringBuilder();
            if (d7 % 1.0d == 0.0d) {
                d2 = Long.toString((long) d7);
            } else {
                d2 = Double.toString(d7);
            }
            sb.append(d2);
            sb.append(ahVar2.aD);
            ahVarArr[i3 + i] = new ah(sb.toString());
            return;
        }
        int i9 = ahVar2.aF;
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 != 4) {
                    fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.add, ahVar2);
                    return;
                }
                ahVarArr[i3 + i] = new ah(ahVar.aD + ahVar2.aC);
                return;
            }
            double d8 = ahVar2.aB;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ahVar.aD);
            if (d8 % 1.0d == 0.0d) {
                d = Long.toString((long) d8);
            } else {
                d = Double.toString(d8);
            }
            sb2.append(d);
            ahVarArr[i3 + i] = new ah(sb2.toString());
            return;
        }
        ahVarArr[i3 + i] = new ah(ahVar.aD + ahVar2.aD);
    }

    private static void E(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        double d;
        double d2;
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        ah ahVar = ahVarArr[i4 + i];
        ah ahVar2 = ahVarArr[i5 + i];
        if (ahVar.bw() && ahVar2.bw()) {
            if (ahVar.aF == 4 && ahVar2.aF == 4) {
                aq(ahVar.aC - ahVar2.aC, ahVarArr, i3 + i);
                return;
            }
            if (ahVar.aF == 4) {
                d = ahVar.aC;
            } else {
                d = ahVar.aB;
            }
            if (ahVar2.aF == 4) {
                d2 = ahVar2.aC;
            } else {
                d2 = ahVar2.aB;
            }
            ar(d - d2, ahVarArr, i3 + i);
            return;
        }
        fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.subtract, ahVar2);
    }

    private static void G(int[] iArr, ah[] ahVarArr, int i, int[] iArr2) {
        ah ahVar;
        boolean z = false;
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        ah ahVar2 = ahVarArr[i4 + i];
        ah ahVar3 = ahVarArr[i5 + i];
        if (!ahVar2.ax && !ahVar3.ax) {
            z = F(ahVar2, ahVar3);
        } else if (ahVar2.ax && ahVar3.ax) {
            z = F(bb.p(ahVar2), bb.p(ahVar3));
        }
        int i6 = i3 + i;
        if (z) {
            ahVar = ah.au;
        } else {
            ahVar = ah.av;
        }
        ahVarArr[i6] = ahVar;
    }

    private static void H(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        ah ahVar;
        ah ahVar2;
        ah ahVar3;
        ah ahVar4;
        ah ahVar5;
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        ah ahVar6 = ahVarArr[i4 + i];
        ah ahVar7 = ahVarArr[i5 + i];
        int i6 = ahVar6.aF;
        if (i6 != 2) {
            if (i6 != 3) {
                if (i6 != 4) {
                    fVar.d.c[i3 + i] = TC39.b(fVar, ahVar6, ahVar7);
                    return;
                }
                int i7 = ahVar7.aF;
                if (i7 != 3) {
                    if (i7 != 4) {
                        fVar.d.c[i3 + i] = TC39.b(fVar, ahVar6, ahVar7);
                        return;
                    }
                    int i8 = i3 + i;
                    if (ahVar6.aC < ahVar7.aC) {
                        ahVar5 = ah.au;
                    } else {
                        ahVar5 = ah.av;
                    }
                    ahVarArr[i8] = ahVar5;
                    return;
                }
                int i9 = i3 + i;
                if (ahVar6.aC < ahVar7.aB) {
                    ahVar4 = ah.au;
                } else {
                    ahVar4 = ah.av;
                }
                ahVarArr[i9] = ahVar4;
                return;
            }
            int i10 = ahVar7.aF;
            if (i10 != 3) {
                if (i10 != 4) {
                    fVar.d.c[i3 + i] = TC39.b(fVar, ahVar6, ahVar7);
                    return;
                }
                int i11 = i3 + i;
                if (ahVar6.aB < ahVar7.aC) {
                    ahVar3 = ah.au;
                } else {
                    ahVar3 = ah.av;
                }
                ahVarArr[i11] = ahVar3;
                return;
            }
            int i12 = i3 + i;
            if (ahVar6.aB < ahVar7.aB) {
                ahVar2 = ah.au;
            } else {
                ahVar2 = ah.av;
            }
            ahVarArr[i12] = ahVar2;
        } else if (ahVar7.aF != 2) {
            fVar.d.c[i3 + i] = TC39.b(fVar, ahVar6, ahVar7);
        } else {
            int i13 = i3 + i;
            if (ahVar6.aD.compareTo(ahVar7.aD) < 0) {
                ahVar = ah.au;
            } else {
                ahVar = ah.av;
            }
            ahVarArr[i13] = ahVar;
        }
    }

    private static void I(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        ah ahVar;
        ah ahVar2;
        ah ahVar3;
        ah ahVar4;
        ah ahVar5;
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        ah ahVar6 = ahVarArr[i4 + i];
        ah ahVar7 = ahVarArr[i5 + i];
        int i6 = ahVar6.aF;
        if (i6 != 2) {
            if (i6 != 3) {
                if (i6 != 4) {
                    fVar.d.c[i3 + i] = TC39.a(fVar, ahVar6, ahVar7);
                    return;
                }
                int i7 = ahVar7.aF;
                if (i7 != 3) {
                    if (i7 != 4) {
                        fVar.d.c[i3 + i] = TC39.a(fVar, ahVar6, ahVar7);
                        return;
                    }
                    int i8 = i3 + i;
                    if (ahVar6.aC <= ahVar7.aC) {
                        ahVar5 = ah.au;
                    } else {
                        ahVar5 = ah.av;
                    }
                    ahVarArr[i8] = ahVar5;
                    return;
                }
                int i9 = i3 + i;
                if (ahVar6.aC <= ahVar7.aB) {
                    ahVar4 = ah.au;
                } else {
                    ahVar4 = ah.av;
                }
                ahVarArr[i9] = ahVar4;
                return;
            }
            int i10 = ahVar7.aF;
            if (i10 != 3) {
                if (i10 != 4) {
                    fVar.d.c[i3 + i] = TC39.a(fVar, ahVar6, ahVar7);
                    return;
                }
                int i11 = i3 + i;
                if (ahVar6.aB <= ahVar7.aC) {
                    ahVar3 = ah.au;
                } else {
                    ahVar3 = ah.av;
                }
                ahVarArr[i11] = ahVar3;
                return;
            }
            int i12 = i3 + i;
            if (ahVar6.aB <= ahVar7.aB) {
                ahVar2 = ah.au;
            } else {
                ahVar2 = ah.av;
            }
            ahVarArr[i12] = ahVar2;
        } else if (ahVar7.aF != 2) {
            fVar.d.c[i3 + i] = TC39.a(fVar, ahVar6, ahVar7);
        } else {
            int i13 = i3 + i;
            if (ahVar6.aD.compareTo(ahVar7.aD) <= 0) {
                ahVar = ah.au;
            } else {
                ahVar = ah.av;
            }
            ahVarArr[i13] = ahVar;
        }
    }

    private static void J(int[] iArr, ah[] ahVarArr, int i, ak akVar, ak.b bVar, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        int i2;
        int i3 = iArr[iArr2[0] + 1];
        iArr2[0] = iArr2[0] + 4;
        akVar.k = new ah();
        int min = Math.min(akVar.c.f17258a.f - 2, akVar.g);
        if (akVar.r > 0) {
            i2 = akVar.r;
        } else {
            i2 = 0;
        }
        int i4 = min + i2;
        ah[] ahVarArr2 = new ah[i4];
        for (int i5 = 0; i5 < min; i5++) {
            ahVarArr2[i5] = ah.aM(ahVarArr[i + i5 + 1]);
        }
        for (int i6 = 0; i6 < i2; i6++) {
            ahVarArr2[min + i6] = ah.aM(bVar.i[akVar.q + i6]);
        }
        akVar.k.aE = ahVarArr2;
        akVar.k.aJ = i4;
        akVar.k.b = new BaseTValue.a();
        akVar.k.f().g = 2;
        akVar.k.ar = 23;
        akVar.k.f17245a = fVar.i.r();
        akVar.k.aF = 5;
        ahVarArr[i3 + i] = akVar.k;
    }

    private static void K(int[] iArr, ah[] ahVarArr, int i, ak akVar, ak.b bVar, int[] iArr2) {
        int i2 = iArr2[0];
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        iArr2[0] = iArr2[0] + 4;
        int min = Math.min(akVar.c.f17258a.f - 2, akVar.g);
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < min; i5++) {
            arrayList.add(ah.aM(ahVarArr[i + i5 + 1]));
        }
        int bt = ahVarArr[i4 + i].bt();
        if (bt < min) {
            ah.aL(ahVarArr[bt + i + 1], ahVarArr, i3 + i);
        } else {
            ah.aL(bVar.i[(akVar.q + bt) - min], ahVarArr, i3 + i);
        }
    }

    private static void M(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        ah ahVar = ahVarArr[i4 + i];
        ah ahVar2 = ahVarArr[i5 + i];
        if (ahVar.bw() && ahVar2.bw()) {
            if (ahVar.aF == 4 && ahVar2.aF == 4) {
                aq(ahVar.aC * ahVar2.aC, ahVarArr, i3 + i);
                return;
            } else {
                ar(ahVar.br() * ahVar2.br(), ahVarArr, i3 + i);
                return;
            }
        }
        fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.multiply, ahVar2);
    }

    private static void N(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        double d;
        double d2;
        double d3;
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        ah ahVar = ahVarArr[i4 + i];
        ah ahVar2 = ahVarArr[i5 + i];
        if (ahVar.bw() && ahVar2.bw() && !ahVar.bx() && !ahVar2.bx()) {
            if (ahVar.aF == 4) {
                d = ahVar.aC;
            } else {
                d = ahVar.aB;
            }
            if (ahVar2.aF == 4) {
                d2 = ahVar2.aC;
            } else {
                d2 = ahVar2.aB;
            }
            if (d2 == 0.0d) {
                if (d == 0.0d) {
                    d3 = Double.NaN;
                } else if (d < 0.0d) {
                    d3 = Double.NEGATIVE_INFINITY;
                } else {
                    d3 = Double.POSITIVE_INFINITY;
                }
            } else {
                d3 = d / d2;
            }
            ar(d3, ahVarArr, i3 + i);
            return;
        }
        fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.divide, ahVar2);
    }

    private static void O(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        double d;
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        ah ahVar = ahVarArr[i4 + i];
        ah ahVar2 = ahVarArr[i5 + i];
        if (ahVar.bw() && ahVar2.bw()) {
            if ((ahVar.br() == 1.0d || ahVar.br() == -1.0d) && Double.isInfinite(ahVar2.aB)) {
                d = Double.NaN;
            } else if (ahVar.aF == 4 && ahVar2.aF == 4 && ahVar2.aC >= 0) {
                d = Math.pow(ahVar.aC, ahVar2.aC);
            } else {
                d = Math.pow(ahVar.br(), ahVar2.br());
            }
            ar(d, ahVarArr, i3 + i);
            return;
        }
        fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.exponentiate, ahVar2);
    }

    private static void P(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        ah ahVar = ahVarArr[i4 + i];
        ah ahVar2 = ahVarArr[i5 + i];
        if (ahVar.bw() && ahVar2.bw()) {
            int i6 = i3 + i;
            ah ahVar3 = ahVarArr[i6];
            if (ahVar.aF == 4 && ahVar2.aF == 4) {
                if (ahVar2.aC == 0) {
                    ar(Double.NaN, ahVarArr, i6);
                    return;
                } else {
                    aq(ahVar.aC % ahVar2.aC, ahVarArr, i6);
                    return;
                }
            }
            ar(ahVar.br() % ahVar2.br(), ahVarArr, i6);
            return;
        }
        fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.remainder, ahVar2);
    }

    private static void Q(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        ah ahVar = ahVarArr[i4 + i];
        ah ahVar2 = ahVarArr[i5 + i];
        int i6 = ahVar.aF;
        long j = 0;
        if (i6 != 3) {
            if (i6 != 4) {
                fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.bitwiseAND, ahVar2);
                return;
            }
            int i7 = ahVar2.aF;
            if (i7 != 3) {
                if (i7 != 4) {
                    fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.bitwiseAND, ahVar2);
                    return;
                }
                aq(((int) ahVar2.aC) & ((int) ahVar.aC), ahVarArr, i3 + i);
                return;
            }
            if (!Double.isNaN(ahVar2.aB) && !Double.isInfinite(ahVar2.aB)) {
                j = ((int) ahVar2.aB) & ((int) ahVar.aC);
            }
            aq(j, ahVarArr, i3 + i);
        } else if (!Double.isNaN(ahVar.aB) && !Double.isInfinite(ahVar.aB)) {
            int i8 = ahVar2.aF;
            if (i8 != 3) {
                if (i8 != 4) {
                    fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.bitwiseAND, ahVar2);
                    return;
                }
                aq(((int) ahVar2.aC) & ((int) ahVar.aB), ahVarArr, i3 + i);
                return;
            }
            if (!Double.isNaN(ahVar2.aB) && !Double.isInfinite(ahVar2.aB)) {
                j = ((int) ahVar2.aB) & ((int) ahVar.aB);
            }
            aq(j, ahVarArr, i3 + i);
        } else {
            int i9 = ahVar2.aF;
            if (i9 != 3 && i9 != 4) {
                fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.bitwiseAND, ahVar2);
                return;
            }
            aq(0L, ahVarArr, i3 + i);
        }
    }

    private static void R(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        long j;
        int i2;
        int i3;
        int i4 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i5 = iArr[i4 + 1];
        int i6 = iArr[i4 + 2];
        int i7 = iArr[i4 + 3];
        ah ahVar = ahVarArr[i6 + i];
        ah ahVar2 = ahVarArr[i7 + i];
        int i8 = ahVar.aF;
        if (i8 != 3) {
            if (i8 != 4) {
                fVar.d.c[i5 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.bitwiseOR, ahVar2);
                return;
            }
            int i9 = ahVar2.aF;
            if (i9 != 3) {
                if (i9 != 4) {
                    fVar.d.c[i5 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.bitwiseOR, ahVar2);
                    return;
                }
                aq(((int) ahVar2.aC) | ((int) ahVar.aC), ahVarArr, i5 + i);
                return;
            }
            if (!Double.isNaN(ahVar2.aB) && !Double.isInfinite(ahVar2.aB)) {
                i3 = ((int) ahVar2.aB) | ((int) ahVar.aC);
            } else {
                i3 = (int) ahVar.aC;
            }
            aq(i3, ahVarArr, i5 + i);
        } else if (!Double.isNaN(ahVar.aB) && !Double.isInfinite(ahVar.aB)) {
            int i10 = ahVar2.aF;
            if (i10 != 3) {
                if (i10 != 4) {
                    fVar.d.c[i5 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.bitwiseOR, ahVar2);
                    return;
                }
                aq(((int) ahVar2.aC) | ((int) ahVar.aB), ahVarArr, i5 + i);
                return;
            }
            if (!Double.isNaN(ahVar2.aB) && !Double.isInfinite(ahVar2.aB)) {
                i2 = ((int) ahVar2.aB) | ((int) ahVar.aB);
            } else {
                i2 = (int) ahVar.aB;
            }
            aq(i2, ahVarArr, i5 + i);
        } else {
            int i11 = ahVar2.aF;
            if (i11 != 3) {
                if (i11 != 4) {
                    fVar.d.c[i5 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.bitwiseOR, ahVar2);
                    return;
                }
                aq((int) ahVar2.aC, ahVarArr, i5 + i);
                return;
            }
            if (!Double.isNaN(ahVar2.aB) && !Double.isInfinite(ahVar2.aB)) {
                j = (int) ahVar2.aB;
            } else {
                j = 0;
            }
            aq(j, ahVarArr, i5 + i);
        }
    }

    private static void S(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        long j;
        int i2;
        int i3;
        int i4 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i5 = iArr[i4 + 1];
        int i6 = iArr[i4 + 2];
        int i7 = iArr[i4 + 3];
        ah ahVar = ahVarArr[i6 + i];
        ah ahVar2 = ahVarArr[i7 + i];
        int i8 = ahVar.aF;
        if (i8 != 3) {
            if (i8 != 4) {
                fVar.d.c[i5 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.bitwiseXOR, ahVar2);
                return;
            }
            int i9 = ahVar2.aF;
            if (i9 != 3) {
                if (i9 != 4) {
                    fVar.d.c[i5 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.bitwiseXOR, ahVar2);
                    return;
                }
                aq(((int) ahVar2.aC) ^ ((int) ahVar.aC), ahVarArr, i5 + i);
                return;
            }
            if (!Double.isNaN(ahVar2.aB) && !Double.isInfinite(ahVar2.aB)) {
                i3 = ((int) ahVar2.aB) ^ ((int) ahVar.aC);
            } else {
                i3 = (int) ahVar.aC;
            }
            aq(i3, ahVarArr, i5 + i);
        } else if (!Double.isNaN(ahVar.aB) && !Double.isInfinite(ahVar.aB)) {
            int i10 = ahVar2.aF;
            if (i10 != 3) {
                if (i10 != 4) {
                    fVar.d.c[i5 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.bitwiseXOR, ahVar2);
                    return;
                }
                aq(((int) ahVar2.aC) ^ ((int) ahVar.aB), ahVarArr, i5 + i);
                return;
            }
            if (!Double.isNaN(ahVar2.aB) && !Double.isInfinite(ahVar2.aB)) {
                i2 = ((int) ahVar2.aB) ^ ((int) ahVar.aB);
            } else {
                i2 = (int) ahVar.aB;
            }
            aq(i2, ahVarArr, i5 + i);
        } else {
            int i11 = ahVar2.aF;
            if (i11 != 3) {
                if (i11 != 4) {
                    fVar.d.c[i5 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.bitwiseXOR, ahVar2);
                    return;
                }
                aq((int) ahVar2.aC, ahVarArr, i5 + i);
                return;
            }
            if (!Double.isNaN(ahVar2.aB) && !Double.isInfinite(ahVar2.aB)) {
                j = (int) ahVar2.aB;
            } else {
                j = 0;
            }
            aq(j, ahVarArr, i5 + i);
        }
    }

    private static void T(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        long j;
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        ah ahVar = ahVarArr[iArr[i2 + 2] + i];
        int i4 = ahVar.aF;
        if (i4 != 1) {
            if (i4 != 3) {
                if (i4 != 4) {
                    fVar.d.c[i3 + i] = TC39.e(fVar, ahVar);
                    return;
                }
                aq(((int) ahVar.aC) ^ (-1), ahVarArr, i3 + i);
                return;
            }
            if (!Double.isNaN(ahVar.aB) && !Double.isInfinite(ahVar.aB)) {
                j = ((int) ahVar.aB) ^ (-1);
            } else {
                j = -1;
            }
            aq(j, ahVarArr, i3 + i);
            return;
        }
        aq((ahVar.aA ? 1 : 0) ^ (-1), ahVarArr, i3 + i);
    }

    private static void U(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        int i2;
        int i3;
        int i4 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i5 = iArr[i4 + 1];
        int i6 = iArr[i4 + 2];
        int i7 = iArr[i4 + 3];
        ah ahVar = ahVarArr[i6 + i];
        ah ahVar2 = ahVarArr[i7 + i];
        int i8 = ahVar.aF;
        if (i8 != 3) {
            if (i8 != 4) {
                fVar.d.c[i5 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.leftShift, ahVar2);
                return;
            }
            int i9 = ahVar2.aF;
            if (i9 != 3) {
                if (i9 != 4) {
                    fVar.d.c[i5 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.leftShift, ahVar2);
                    return;
                }
                aq(((int) ahVar.aC) << ((int) ahVar2.aC), ahVarArr, i5 + i);
                return;
            }
            if (!Double.isNaN(ahVar2.aB) && !Double.isInfinite(ahVar2.aB)) {
                i3 = ((int) ahVar.aC) << ((int) ahVar2.aB);
            } else {
                i3 = (int) ahVar.aC;
            }
            aq(i3, ahVarArr, i5 + i);
        } else if (!Double.isNaN(ahVar.aB) && !Double.isInfinite(ahVar.aB)) {
            int i10 = ahVar2.aF;
            if (i10 != 3) {
                if (i10 != 4) {
                    fVar.d.c[i5 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.leftShift, ahVar2);
                    return;
                }
                aq(((int) ahVar.aB) << ((int) ahVar2.aC), ahVarArr, i5 + i);
                return;
            }
            if (!Double.isNaN(ahVar2.aB) && !Double.isInfinite(ahVar2.aB)) {
                i2 = ((int) ahVar.aB) << ((int) ahVar2.aB);
            } else {
                i2 = (int) ahVar.aB;
            }
            aq(i2, ahVarArr, i5 + i);
        } else {
            int i11 = ahVar2.aF;
            if (i11 != 3 && i11 != 4) {
                fVar.d.c[i5 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.leftShift, ahVar2);
                return;
            }
            aq(0L, ahVarArr, i5 + i);
        }
    }

    private static void V(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        int i2;
        int i3;
        int i4 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i5 = iArr[i4 + 1];
        int i6 = iArr[i4 + 2];
        int i7 = iArr[i4 + 3];
        ah ahVar = ahVarArr[i6 + i];
        ah ahVar2 = ahVarArr[i7 + i];
        int i8 = ahVar.aF;
        if (i8 != 3) {
            if (i8 != 4) {
                fVar.d.c[i5 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.signedRightShift, ahVar2);
                return;
            }
            int i9 = ahVar2.aF;
            if (i9 != 3) {
                if (i9 != 4) {
                    fVar.d.c[i5 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.signedRightShift, ahVar2);
                    return;
                }
                aq(((int) ahVar.aC) >> ((int) ahVar2.aC), ahVarArr, i5 + i);
                return;
            }
            if (!Double.isNaN(ahVar2.aB) && !Double.isInfinite(ahVar2.aB)) {
                i3 = ((int) ahVar.aC) >> ((int) ahVar2.aB);
            } else {
                i3 = (int) ahVar.aC;
            }
            aq(i3, ahVarArr, i5 + i);
        } else if (!Double.isNaN(ahVar.aB) && !Double.isInfinite(ahVar.aB)) {
            int i10 = ahVar2.aF;
            if (i10 != 3) {
                if (i10 != 4) {
                    fVar.d.c[i5 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.signedRightShift, ahVar2);
                    return;
                }
                aq(((int) ahVar.aB) >> ((int) ahVar2.aC), ahVarArr, i5 + i);
                return;
            }
            if (!Double.isNaN(ahVar2.aB) && !Double.isInfinite(ahVar2.aB)) {
                i2 = ((int) ahVar.aB) >> ((int) ahVar2.aB);
            } else {
                i2 = (int) ahVar.aB;
            }
            aq(i2, ahVarArr, i5 + i);
        } else {
            int i11 = ahVar2.aF;
            if (i11 != 3 && i11 != 4) {
                fVar.d.c[i5 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.signedRightShift, ahVar2);
                return;
            }
            aq(0L, ahVarArr, i5 + i);
        }
    }

    private static void X(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        ah ahVar;
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        ah ahVar2 = ahVarArr[iArr[i2 + 2] + i];
        ah[] ahVarArr2 = fVar.d.c;
        int i4 = i3 + i;
        if (TC39.c(fVar, ahVar2)) {
            ahVar = ah.au;
        } else {
            ahVar = ah.av;
        }
        ahVarArr2[i4] = ahVar;
    }

    private static void Y(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        ah ahVar = ahVarArr[iArr[i2 + 2] + i];
        int i4 = ahVar.aF;
        if (i4 != 3) {
            if (i4 != 4) {
                fVar.d.c[i3 + i] = TC39.f(fVar, ahVar);
                return;
            }
            aq(ahVar.aC, ahVarArr, i3 + i);
            return;
        }
        ar(ahVar.aB, ahVarArr, i3 + i);
    }

    private static void Z(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        fVar.d.c[iArr[i2 + 1] + i] = TC39.g(fVar, ahVarArr[iArr[i2 + 2] + i]);
    }

    private static void aa(int[] iArr, ah[] ahVarArr, int i, int[] iArr2) {
        ah ahVar;
        boolean z = false;
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        ah ahVar2 = ahVarArr[i4 + i];
        ah ahVar3 = ahVarArr[i5 + i];
        if (!ahVar2.ax && !ahVar3.ax) {
            z = F(ahVar2, ahVar3);
        } else if (ahVar2.ax && ahVar3.ax) {
            z = F(bb.p(ahVar2), bb.p(ahVar3));
        }
        int i6 = i3 + i;
        if (z) {
            ahVar = ah.av;
        } else {
            ahVar = ah.au;
        }
        ahVarArr[i6] = ahVar;
    }

    private static void ab(int[] iArr, ah[] ahVarArr, int i, int[] iArr2) {
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        long j = 13;
        switch (ahVarArr[iArr[i2 + 2] + i].aF) {
            case 1:
                j = 3;
                break;
            case 2:
                j = 4;
                break;
            case 3:
            case 4:
                j = 2;
                break;
            case 5:
                j = 12;
                break;
            case 6:
                j = 10;
                break;
            case 7:
                j = 1;
                break;
            case 8:
                j = 6;
                break;
            case 10:
                j = 11;
                break;
            case 11:
                j = 5;
                break;
        }
        aq(j, ahVarArr, i3 + i);
    }

    private static void ac(int[] iArr, ah[] ahVarArr, int i, int[] iArr2) {
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        String str = "object";
        switch (ahVarArr[iArr[i2 + 2] + i].aF) {
            case 1:
                str = "boolean";
                break;
            case 2:
                str = "string";
                break;
            case 3:
            case 4:
                str = "number";
                break;
            case 7:
                str = "undefined";
                break;
            case 8:
                str = "function";
                break;
            case 11:
                str = "symbol";
                break;
        }
        ahVarArr[i3 + i] = new ah(str);
    }

    private static void ad(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) throws Exception {
        ah ahVar;
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        ah ahVar2 = ahVarArr[i4 + i];
        ah aM = ah.aM(ahVarArr[i5 + i]);
        Object o = BaseTValue.o(aM, fVar, ahVar2.D());
        if (ahVar2.ax) {
            bb.h(ahVar2, aM, fVar, ahVar2);
            return;
        }
        ah[] ahVarArr2 = fVar.d.c;
        int i6 = i3 + i;
        if (ahVar2.X(o, fVar)) {
            ahVar = ah.au;
        } else {
            ahVar = ah.av;
        }
        ahVarArr2[i6] = ahVar;
    }

    private static void af(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) throws Exception {
        boolean z = true;
        ah ahVar = ahVarArr[iArr[iArr2[0] + 1] + i];
        if (ahVar.aF != 6) {
            ag(iArr, ahVarArr, i, fVar, iArr2);
            iArr2[0] = iArr2[0] + 4;
            return;
        }
        int i2 = iArr[iArr2[0] + 2];
        int i3 = iArr[iArr2[0] + 3];
        int i4 = iArr[iArr2[0] + 5];
        int i5 = iArr[iArr2[0] + 6];
        iArr2[0] = iArr2[0] + 8;
        String str = ahVarArr[i2 + i].aD;
        ah aM = ah.aM(ahVarArr[i3 + i]);
        int i6 = (int) ahVarArr[i4 + i].aC;
        int i7 = (int) ahVarArr[i + i5].aC;
        if (ahVar.b == null) {
            ahVar.b = new BaseTValue.a();
        }
        BaseTValue.a aVar = ahVar.b;
        if (aVar.f17246a == i6) {
            int i8 = i7 + 1;
            int length = aVar.b.length;
            if (length >= i8) {
                z = false;
            }
            if (z) {
                length = Math.max(length * 2, i8);
                ah[] ahVarArr2 = new ah[length];
                System.arraycopy(aVar.b, 0, ahVarArr2, 0, aVar.b.length);
                aVar.b = ahVarArr2;
            }
            aVar.b[i7] = aM;
            if (aVar.c == null) {
                aVar.c = new String[length];
            } else if (z || aVar.c.length < i8) {
                String[] strArr = new String[length];
                System.arraycopy(aVar.c, 0, strArr, 0, aVar.c.length);
                aVar.c = strArr;
            }
            aVar.c[i7] = str;
            return;
        }
        ahVar.R(fVar);
        int max = Math.max(4, i7 + 1);
        aVar.f17246a = i6;
        aVar.b = new ah[max];
        aVar.c = new String[max];
        aVar.b[i7] = aM;
        aVar.c[i7] = str;
    }

    private static void ag(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) throws Exception {
        int i2 = iArr2[0];
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        iArr2[0] = iArr2[0] + 4;
        int i6 = i3 + i;
        ah ahVar = ahVarArr[i6];
        ah ahVar2 = ahVarArr[i4 + i];
        ah ahVar3 = ahVarArr[i + i5];
        if (ahVar.ax) {
            bb.g(ahVar, ah.aM(ahVar2), ah.aM(ahVar3), ahVar, fVar, ahVar);
            return;
        }
        switch (ahVar.aF) {
            case 5:
                int i7 = (int) ahVar2.aC;
                if (ahVar.ar == 21) {
                    ahVar.aE[i7] = ah.aM(ahVar3);
                    return;
                } else if (ahVar.d() && ahVar2.aF == 4 && ahVar2.aC >= 0 && ahVar2.aC <= ahVar.aJ) {
                    if (ahVar2.aC == ahVar.aJ) {
                        if (ahVar.ar != 23) {
                            ahVar.bM(ah.aM(ahVar3));
                            return;
                        } else {
                            ahVar.f().m().put(Long.valueOf(ahVar2.aC), ah.aM(ahVar3));
                            return;
                        }
                    }
                    ahVar.aE[i7] = ah.aM(ahVar3);
                    return;
                } else {
                    ahVar.Q(ahVar2, ah.aM(ahVar3), null, fVar);
                    return;
                }
            case 6:
                Object p = BaseTValue.p(ahVar2, fVar);
                ahVar.R(fVar);
                ahVar.S(p, ah.aM(ahVar3), null, fVar);
                return;
            case 7:
            case 10:
                return;
            case 8:
                ahVar.Q(BaseTValue.o(ahVar2, fVar, false), ah.aM(ahVar3), null, fVar);
                return;
            case 9:
                ahVar.Q(BaseTValue.o(ahVar2, fVar, false), ah.aM(ahVar3), null, fVar);
                return;
            case 11:
                ahVar.Q(BaseTValue.o(ahVar2, fVar, false), ah.aM(ahVar3), null, fVar);
                return;
            default:
                Object o = BaseTValue.o(ahVar2, fVar, false);
                ah ahVar4 = new ah();
                ahVar4.aA = ahVar.aA;
                ahVar4.aD = ahVar.aD;
                ahVar4.aB = ahVar.aB;
                ahVar4.aC = ahVar.aC;
                ahVarArr[i6] = ahVar4;
                ahVar4.aF = 6;
                ahVar4.aG = true;
                ahVar4.Q(o, ah.aM(ahVar3), null, fVar);
                return;
        }
    }

    private static void ah(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        ah ahVar;
        boolean z = true;
        int i2 = iArr[iArr2[0] + 1];
        ah ahVar2 = ahVarArr[iArr[iArr2[0] + 2] + i];
        if (ahVar2.aF != 6) {
            ai(iArr, ahVarArr, i, fVar, iArr2);
            iArr2[0] = iArr2[0] + 4;
            return;
        }
        int i3 = iArr[iArr2[0] + 3];
        int i4 = iArr[iArr2[0] + 5];
        int i5 = iArr[iArr2[0] + 6];
        iArr2[0] = iArr2[0] + 8;
        ak.b bVar = fVar.d;
        int i6 = (int) ahVarArr[i4 + i].aC;
        int i7 = (int) ahVarArr[i5 + i].aC;
        if (ahVar2.b == null) {
            ahVar2.b = new BaseTValue.a();
        }
        BaseTValue.a aVar = ahVar2.b;
        if (aVar.f17246a == i6) {
            int i8 = i7 + 1;
            int length = aVar.b.length;
            if (length >= i8) {
                z = false;
            }
            if (z) {
                ah[] ahVarArr2 = new ah[Math.max(length * 2, i8)];
                System.arraycopy(aVar.b, 0, ahVarArr2, 0, aVar.b.length);
                aVar.b = ahVarArr2;
                ahVar = null;
            } else {
                ahVar = aVar.b[i7];
            }
            if (ahVar != null) {
                ah.aL(ahVar, bVar.c, i2 + i);
                return;
            }
            ah G = ahVar2.G(fVar, bVar.c[i3 + i].aD, null, null);
            if (G == null) {
                G = ah.bn();
            }
            aVar.b[i7] = ah.aM(G);
            ah.aL(G, bVar.c, i2 + i);
            return;
        }
        ah F = ahVar2.F(fVar, bVar.c[i3 + i].aD, null, null);
        if (F == null) {
            F = ah.bn();
        }
        int max = Math.max(4, i7 + 1);
        aVar.f17246a = i6;
        aVar.b = new ah[max];
        aVar.b[i7] = ah.aM(F);
        ah.aL(F, bVar.c, i2 + i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static void ai(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        ah ahVar;
        int i2 = iArr2[0];
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        iArr2[0] = iArr2[0] + 4;
        ah ahVar2 = ahVarArr[i4 + i];
        ah ahVar3 = ahVarArr[i5 + i];
        ak.b bVar = fVar.d;
        if (ahVar2.ax) {
            if (((bb.b) ahVar2.ay.az).c) {
                M2Error.f(fVar, 4, "Cannot perform '" + ahVar3.toString() + "' on a proxy that has been revoked");
            }
            ah[] ahVarArr2 = {ah.at};
            if (bb.q(ahVar2, ahVar3, ahVarArr2, fVar, null)) {
                bVar.c[i3 + i] = ahVarArr2[0];
                return;
            }
        }
        switch (ahVar2.aF) {
            case 1:
                bVar.c[i3 + i] = ah.at;
                return;
            case 2:
                Object o = BaseTValue.o(ahVar3, fVar, false);
                ah H = ahVar2.H(fVar, o);
                if (H != null) {
                    ah.aL(H, bVar.c, i3 + i);
                    return;
                } else if ((o instanceof String) && o.equals("length")) {
                    bVar.c[i3 + i] = new ah(ahVar2.aD.length());
                    return;
                } else {
                    ahVar2.bF(fVar);
                    ah.aL(ahVar2.E(fVar, o, ah.bn(), null), bVar.c, i3 + i);
                    return;
                }
            case 3:
                bVar.c[i3 + i] = ah.at;
                return;
            case 4:
                bVar.c[i3 + i] = ah.at;
                return;
            case 5:
                int i6 = (int) ahVar3.aC;
                if (ahVar2.ar == 21) {
                    ah.aL((ah) ahVar2.aE[i6], ahVarArr, i3 + i);
                    return;
                } else if (ahVar2.d() && ahVar3.aF == 4 && ahVar3.aC >= 0 && ahVar3.aC < ahVar2.aJ && (ahVar = (ah) ahVar2.aE[i6]) != ah.aw) {
                    ah.aL(ahVar, ahVarArr, i3 + i);
                    return;
                } else {
                    ah.aL(ahVar2.E(fVar, ahVar3, ah.bn(), null), bVar.c, i3 + i);
                    return;
                }
            case 6:
                ah F = ahVar2.F(fVar, BaseTValue.p(ahVar3, fVar), null, null);
                if (F == null) {
                    bVar.c[i3 + i] = ah.at;
                    return;
                } else {
                    ah.aL(F, bVar.c, i3 + i);
                    return;
                }
            case 7:
                bVar.c[i3 + i] = ah.at;
                return;
            case 8:
                Object o2 = BaseTValue.o(ahVar3, fVar, false);
                if ((o2 instanceof String) && o2.equals("prototype")) {
                    ah.aL(ahVar2.y(fVar), bVar.c, i3 + i);
                    return;
                } else {
                    ah.aL(ahVar2.E(fVar, o2, ah.bn(), null), bVar.c, i3 + i);
                    return;
                }
            case 9:
                ah.aL(ahVar2.E(fVar, BaseTValue.o(ahVar3, fVar, false), ah.bn(), null), bVar.c, i3 + i);
                return;
            case 10:
                bVar.c[i3 + i] = ah.at;
                return;
            case 11:
                if (ahVar3.aO().equals("description")) {
                    String str = ((com.xunmeng.pinduoduo.m2.m2function.i) ahVar2.az).f17277a;
                    if (str == null) {
                        bVar.c[i3 + i] = ah.at;
                        return;
                    } else {
                        bVar.c[i3 + i] = new ah(str);
                        return;
                    }
                }
                break;
        }
        ah.aL(ahVar2.E(fVar, BaseTValue.o(ahVar3, fVar, false), ah.bn(), null), bVar.c, i3 + i);
    }

    private static void aj(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) throws Exception {
        int i2 = iArr2[0];
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        iArr2[0] = iArr2[0] + 4;
        ah ahVar = ahVarArr[i4 + i];
        ah ahVar2 = ahVarArr[i5 + i];
        if (bb.r(ahVar2, fVar)) {
            bb.a n = bb.n(ahVar2, ahVar, fVar);
            ahVarArr = fVar.d.c;
            if (n.f17264a) {
                ah.aL(n.b, ahVarArr, i3 + i);
                return;
            }
            ahVar2 = n.c;
        }
        if (ahVar2.aF == 5) {
            long j = -1;
            if (ahVar.aF == 2) {
                j = com.xunmeng.el.v8.c.f.e(ahVar.aO(), -1L);
            } else if (ahVar.aF == 4 || ahVar.aF == 3) {
                j = com.xunmeng.el.v8.c.f.f(ahVar.br(), -1L);
            }
            if (j >= 0 && j < ahVar2.aJ && ahVar2.aE[(int) j] != ah.aw) {
                ahVarArr[i3 + i] = ah.au;
                return;
            } else if ((ahVar.aF == 4 || ahVar.aF == 3) && ahVar2.z(Long.valueOf(j), fVar)) {
                ahVarArr[i3 + i] = ah.au;
                return;
            }
        }
        if (ahVar2.z(ahVar, fVar)) {
            ahVarArr[i3 + i] = ah.au;
        } else {
            ahVarArr[i3 + i] = ah.av;
        }
    }

    private static void ak(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) throws Exception {
        int i2 = iArr2[0];
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        iArr2[0] = iArr2[0] + 4;
        int i6 = iArr2[0];
        iArr2[0] = iArr2[0] + (i5 * 4);
        int i7 = i3 + i;
        ah ahVar = ahVarArr[i7];
        if (ahVar.aF != 8) {
            M2Error.f(fVar, 4, "TypeError:is not a constructor");
        }
        if (bb.r(ahVar, fVar)) {
            ah[] ahVarArr2 = new ah[i4];
            for (int i8 = 0; i8 < i4; i8++) {
                ahVarArr2[i8] = ah.aK(ahVarArr[iArr[i6 + i8] + i]);
            }
            bb.a A = bb.A(ahVar, ah.bg(ahVarArr2, fVar), ahVar, fVar);
            if (A.f17264a) {
                ah.aL(A.b, fVar.d.c, i7);
                return;
            }
            ahVar = A.c;
        }
        ah ahVar2 = ahVar;
        if (ahVar2.aS()) {
            ar.o(ahVar2.aU(), ahVar2.aV(), false, ahVar2.aT(), i4, i6, fVar, i3, ahVar2.aW(), ahVar2, false);
            return;
        }
        ah aZ = ah.aZ();
        aZ.f17245a = ahVar2.y(fVar);
        ah[] ahVarArr3 = fVar.d.c;
        ah[] ahVarArr4 = new ah[i4];
        for (int i9 = 0; i9 < i4; i9++) {
            ahVarArr4[i9] = ah.aK(ahVarArr3[iArr[i6 + i9] + i]);
        }
        ah T = fVar.T(ahVarArr3[i7], ahVarArr4, aZ);
        ah[] ahVarArr5 = fVar.d.c;
        if (T.bC()) {
            ah.aL(T, ahVarArr5, i7);
        } else {
            ah.aL(aZ, ahVarArr5, i7);
        }
    }

    private static void al(int[] iArr, ah[] ahVarArr, int i, int[] iArr2) {
        int i2 = iArr[iArr2[0] + 1];
        iArr2[0] = iArr2[0] + 4;
        ahVarArr[i2 + i] = ah.at;
    }

    private static void am(int[] iArr, ak akVar, int[] iArr2) {
        int i;
        int i2 = iArr[iArr2[0] + 1];
        int i3 = iArr[iArr2[0] + 2];
        iArr2[0] = iArr2[0] + 4;
        ai aiVar = new ai();
        aiVar.d = akVar.j;
        akVar.j = aiVar;
        int i4 = -1;
        if (i2 >= 0) {
            i = iArr2[0] + ((i2 - 1) * 4);
        } else {
            i = -1;
        }
        aiVar.b = i;
        if (i3 >= 0) {
            i4 = iArr2[0] + ((i3 - 1) * 4);
        }
        aiVar.c = i4;
    }

    private static void an(ak akVar, int[] iArr) {
        iArr[0] = iArr[0] + 4;
        ai aiVar = akVar.j;
        aiVar.f17256a = iArr[0];
        aiVar.b = -1;
        iArr[0] = aiVar.c;
        aiVar.c = -1;
    }

    private static void ao(int[] iArr, ak akVar, int[] iArr2) {
        int i = iArr[iArr2[0] + 1];
        iArr2[0] = iArr2[0] + 4;
        ai aiVar = akVar.j;
        akVar.j = aiVar.d;
        if (i == 0) {
            iArr2[0] = aiVar.f17256a;
        }
    }

    private static void ap(int[] iArr, ah[] ahVarArr, int i, ak akVar, int[] iArr2) {
        int i2 = iArr[iArr2[0] + 1];
        iArr2[0] = iArr2[0] + 4;
        aq(akVar.g, ahVarArr, i2 + i);
    }

    public static void k(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.aS()) {
            ar.e(n.aT(), fVar);
            return;
        }
        af afVar = ((ak.a) n.az).f17258a;
        ar.e(afVar.n.i + "," + afVar.b, fVar);
    }

    private static void o(int[] iArr, ah[] ahVarArr, int i, int[] iArr2) {
        int i2 = iArr2[0];
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        iArr2[0] = iArr2[0] + 4;
        ah.aL(ahVarArr[i4 + i], ahVarArr, i3 + i);
    }

    private static void p(int[] iArr, ah[] ahVarArr, int i, int[] iArr2) {
        int i2 = iArr2[0];
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        iArr2[0] = iArr2[0] + 4;
        if (i4 == 0) {
            ahVarArr[i3 + i] = ah.av;
        } else if (i4 == 1) {
            ahVarArr[i3 + i] = ah.au;
        } else if (i4 == 2) {
            ahVarArr[i3 + i] = ah.as;
        } else {
            ahVarArr[i3 + i] = ah.at;
        }
    }

    private static void q(int[] iArr, ah[] ahVarArr, int i, ak akVar, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        int i2 = iArr2[0];
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        iArr2[0] = iArr2[0] + 4;
        fVar.M(akVar.c.f17258a.n.h).a(i4, ah.aK(ahVarArr[i + i3]));
    }

    private static void r(int[] iArr, ah[] ahVarArr, int i, ak akVar, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        int i2 = iArr2[0];
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        iArr2[0] = iArr2[0] + 4;
        ah b2 = fVar.M(akVar.c.f17258a.n.h).b(i4);
        if (b2 == null) {
            ahVarArr[i3 + i] = ah.at;
        } else {
            ah.aL(b2, ahVarArr, i3 + i);
        }
    }

    private static void s(int[] iArr, ah[] ahVarArr, int i, ak akVar, com.xunmeng.el.v8.core.f fVar, int[] iArr2) throws Exception {
        int i2 = iArr2[0];
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        iArr2[0] = iArr2[0] + 4;
        int i5 = i4 + 1;
        at.j(akVar.c.f17258a.n, i5, fVar);
        ahVarArr[i3 + i] = fVar.k.get(akVar.c.f17258a.n.h)[i5];
    }

    private static void t(int[] iArr, ah[] ahVarArr, int i, ak akVar, ak.b bVar, com.xunmeng.el.v8.core.f fVar, int[] iArr2) throws Exception {
        int i2 = iArr2[0];
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        iArr2[0] = iArr2[0] + 4;
        ak.a aVar = new ak.a();
        at.j(akVar.c.f17258a.n, i4, fVar);
        ah ahVar = fVar.k.get(akVar.c.f17258a.n.h)[i4];
        aVar.f17258a = ((ak.a) ahVar.az).f17258a;
        aVar.b = new ArrayList();
        for (int i5 = 0; i5 < aVar.f17258a.d.length; i5++) {
            af.b bVar2 = aVar.f17258a.d[i5];
            if (bVar2.f17254a == 1) {
                aVar.b.add(bVar.h.get(akVar.h + bVar2.b));
            } else {
                aVar.b.add(akVar.c.b.get(bVar2.b));
            }
        }
        ah ahVar2 = new ah();
        ahVar2.b = new BaseTValue.a();
        ahVar2.b.g = 3;
        ahVar2.b.d = 6;
        ahVar2.f17245a = ahVar.f17245a;
        ahVar2.aF = 8;
        ahVar2.az = aVar;
        ahVarArr[i3 + i] = ahVar2;
    }

    private static int v(int[] iArr, ah[] ahVarArr, int i, ak akVar, ak.b bVar, int i2, com.xunmeng.el.v8.core.f fVar, int[] iArr2, int[] iArr3, int[][] iArr4) {
        int i3 = iArr[iArr2[0] + 1];
        int i4 = iArr[iArr2[0] + 2];
        iArr2[0] = iArr2[0] + 4;
        if (i4 == 1) {
            ah ahVar = ahVarArr[i3 + i];
            ahVar.aG = true;
            ahVarArr[akVar.d] = ahVar;
        } else {
            ahVarArr[akVar.d] = ah.at;
        }
        for (int i5 = 0; i5 < akVar.i; i5++) {
            af.a aVar = bVar.h.get(akVar.h + i5);
            aVar.f17253a = ah.aM(ahVarArr[aVar.b]);
        }
        for (int i6 = (akVar.h + akVar.i) - 1; i6 >= akVar.h; i6--) {
            bVar.h.remove(i6);
        }
        for (int i7 = akVar.q; i7 < akVar.q + akVar.r; i7++) {
            bVar.i[i7] = ah.at;
        }
        int i8 = akVar.f + akVar.e;
        for (int i9 = akVar.f; i9 < i8; i9++) {
            if (ahVarArr[i9].aG) {
                ahVarArr[i9] = ah.at;
            }
        }
        if (fVar.r.c) {
            bg.g(akVar.c.f17258a.n.i, akVar.c.f17258a.b, 1, fVar.r);
        }
        if (bVar.e - 1 >= i2) {
            bVar.f17259a = bVar.d[bVar.e - 1];
            iArr3[0] = bVar.f17259a.f;
            iArr2[0] = bVar.f17259a.b;
            iArr4[0] = bVar.f17259a.c.f17258a.f17252a;
            fVar.m = iArr4[0];
            bVar.e--;
            return 0;
        }
        if (i2 == 0) {
            bVar.e = -1;
            bVar.f17259a = null;
        } else {
            bVar.f17259a = bVar.d[bVar.e - 1];
            bVar.e--;
            iArr3[0] = bVar.f17259a.f;
            iArr2[0] = bVar.f17259a.b;
            iArr4[0] = bVar.f17259a.c.f17258a.f17252a;
            fVar.m = iArr4[0];
        }
        return 1;
    }

    private static void w(int[] iArr, com.xunmeng.pinduoduo.lego.v8.core.c cVar, com.xunmeng.el.v8.core.f fVar, int[] iArr2) throws Exception {
        int i = iArr2[0];
        int i2 = iArr[i + 1];
        int i3 = iArr[i + 2];
        int i4 = i + 4;
        iArr2[0] = i4 + (iArr[i4] * 4);
        ar.a(fVar, i4 + 1, i2, i3, cVar);
    }

    private static void x(int[] iArr, ah[] ahVarArr, int i, int[] iArr2) {
        int i2 = iArr2[0];
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        iArr2[0] = iArr2[0] + 4;
        ah ahVar = ahVarArr[i3 + i];
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 == 3 && ahVar.aF == 7) {
                        iArr2[0] = iArr2[0] + 4;
                    }
                } else if (ahVar.aF == 7 || ahVar.aF == 10) {
                    iArr2[0] = iArr2[0] + 4;
                }
            } else if (ahVar.bq()) {
                iArr2[0] = iArr2[0] + 4;
            }
        } else if (!ahVar.bq()) {
            iArr2[0] = iArr2[0] + 4;
        }
    }

    private static void y(int[] iArr, ah[] ahVarArr, int i, int[] iArr2) {
        int i2 = iArr2[0];
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        iArr2[0] = iArr2[0] + 4;
        ah ahVar = ahVarArr[i4 + i];
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 == 3) {
                        if (ahVar.aF == 7) {
                            iArr2[0] = iArr2[0] + 4;
                        } else {
                            ah.aL(ahVar, ahVarArr, i3 + i);
                        }
                    }
                } else if (ahVar.aF != 7 && ahVar.aF != 10) {
                    ah.aL(ahVar, ahVarArr, i3 + i);
                } else {
                    iArr2[0] = iArr2[0] + 4;
                }
            } else if (ahVar.bq()) {
                iArr2[0] = iArr2[0] + 4;
            } else {
                ah.aL(ahVar, ahVarArr, i3 + i);
            }
        } else if (!ahVar.bq()) {
            iArr2[0] = iArr2[0] + 4;
        } else {
            ah.aL(ahVar, ahVarArr, i3 + i);
        }
    }

    private static void z(int[] iArr, int[] iArr2) {
        int i = iArr2[0];
        iArr2[0] = i + 4 + (iArr[i + 1] * 4);
    }

    private static void L(int[] iArr, ah[] ahVarArr, int i, ak akVar, ak.b bVar, com.xunmeng.el.v8.core.f fVar, int[] iArr2, int[] iArr3, int[][] iArr4) throws Exception {
        int i2 = iArr2[0];
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        iArr2[0] = iArr2[0] + 4;
        ah ahVar = ahVarArr[i4 + i];
        ah ahVar2 = ahVarArr[i5 + i];
        int i6 = ahVar2.aF;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        switch (i6) {
                            case 9:
                                M2Error.f(fVar, 4, "CreateListFromArrayLike called on non-object");
                                break;
                            case 11:
                                M2Error.f(fVar, 4, "CreateListFromArrayLike called on non-object");
                                break;
                        }
                    } else {
                        M2Error.f(fVar, 4, "CreateListFromArrayLike called on non-object");
                    }
                } else {
                    M2Error.f(fVar, 4, "CreateListFromArrayLike called on non-object");
                }
            } else {
                M2Error.f(fVar, 4, "CreateListFromArrayLike called on non-object");
            }
        } else {
            M2Error.f(fVar, 4, "CreateListFromArrayLike called on non-object");
        }
        while (bVar.e + 1 >= bVar.d.length) {
            int length = bVar.d.length;
            int i7 = length * 2;
            if (i7 > c) {
                M2Error.f(fVar, 6, "frame overflow");
            }
            ak[] akVarArr = new ak[i7];
            System.arraycopy(bVar.d, 0, akVarArr, 0, length);
            while (length < i7) {
                akVarArr[length] = new ak();
                length++;
            }
            bVar.d = akVarArr;
        }
        ak akVar2 = bVar.d[bVar.e + 1];
        akVar2.k = ah.at;
        akVar2.b = 0;
        int i8 = i + i3;
        akVar2.d = i8;
        akVar2.f = akVar2.d + 1;
        if (ahVarArr[akVar2.d].ax) {
            ah ahVar3 = ahVarArr[akVar2.d];
            ah[] ahVarArr2 = new ah[ahVar2.aJ];
            for (int i9 = 0; i9 < ahVar2.aJ; i9++) {
                ahVarArr2[i9] = (ah) ahVar2.aE[i9];
            }
            ah m = bb.m(ahVar3, ahVarArr2, ahVar, fVar);
            m.aG = true;
            bVar.c[i8] = m;
        } else if (ahVarArr[akVar2.d].aS()) {
            int i10 = ahVar2.aJ;
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                ah.aL((ah) ahVar2.aE[i11], ahVarArr, akVar2.f + i11 + 1);
            }
            ah.aL(ahVar, ahVarArr, akVar2.f);
            ar.o(ahVarArr[akVar2.d].aU(), ahVarArr[akVar2.d].aV(), true, ahVarArr[akVar2.d].aT(), i10 + 1, -1, fVar, i3, ahVarArr[akVar2.d].aW(), ahVarArr[akVar2.d], true);
        } else {
            akVar2.c = (ak.a) ahVarArr[akVar2.d].az;
            ak.a aVar = akVar2.c;
            akVar2.e = aVar.f17258a.e;
            while (aVar.f17258a.e + akVar2.d >= bVar.c.length) {
                int length2 = bVar.c.length;
                int i12 = length2 * 2;
                if (i12 > b) {
                    M2Error.f(fVar, 6, "variable overflow");
                }
                ah[] ahVarArr3 = new ah[i12];
                System.arraycopy(bVar.c, 0, ahVarArr3, 0, length2);
                while (length2 < i12) {
                    ahVarArr3[length2] = ah.at;
                    length2++;
                }
                bVar.c = ahVarArr3;
            }
            ah[] ahVarArr4 = bVar.c;
            akVar2.h = bVar.h.size();
            akVar2.i = akVar2.c.f17258a.m.length;
            for (int i13 = 0; i13 < akVar2.c.f17258a.m.length; i13++) {
                af.a aVar2 = new af.a();
                aVar2.b = akVar2.f + akVar2.c.f17258a.m[i13];
                bVar.h.add(aVar2);
            }
            if (ahVar2.aF != 5) {
                akVar2.g = ahVar2.C("length", ah.bn()).bt();
            } else {
                akVar2.g = ahVar2.aJ;
            }
            int i14 = akVar2.c.f17258a.f - 1;
            akVar2.q = akVar.q + akVar.r;
            int i15 = i14 - 1;
            if (i15 < akVar2.g) {
                if (ahVar2.aF == 5) {
                    akVar2.r = akVar2.g - i15;
                    while (akVar2.q + akVar2.r >= bVar.i.length) {
                        int length3 = bVar.i.length;
                        int i16 = length3 * 2;
                        ah[] ahVarArr5 = new ah[i16];
                        System.arraycopy(bVar.i, 0, ahVarArr5, 0, length3);
                        while (length3 < i16) {
                            ahVarArr5[length3] = ah.at;
                            length3++;
                        }
                        bVar.i = ahVarArr5;
                    }
                    for (int i17 = i15; i17 < akVar2.g; i17++) {
                        ah.aL((ah) ahVar2.aE[i17], bVar.i, akVar2.q + (i17 - i15));
                    }
                } else {
                    akVar2.r = akVar2.g - i15;
                    for (int i18 = i15; i18 < akVar2.g; i18++) {
                        ah.aL(ahVar2.A(fVar, Integer.valueOf(i18)), bVar.i, akVar2.q + (i18 - i15));
                    }
                }
                ahVarArr4[akVar2.d + i14 + 1] = ah.at;
            } else {
                ahVarArr4[akVar2.d + i14 + 1] = ah.at;
                akVar2.r = 0;
            }
            if (ahVar2.aF == 5) {
                for (int min = Math.min(i15, akVar2.g) - 1; min >= 0; min--) {
                    ah.aL((ah) ahVar2.aE[min], ahVarArr4, akVar2.d + min + 1 + 1);
                }
            } else {
                for (int min2 = Math.min(i15, akVar2.g) - 1; min2 >= 0; min2--) {
                    ah.aL(ahVar2.A(fVar, Integer.valueOf(min2)), ahVarArr4, akVar2.d + min2 + 1 + 1);
                }
            }
            for (int i19 = akVar2.g; i19 < i15; i19++) {
                ahVarArr4[akVar2.d + i19 + 1 + 1] = ah.at;
            }
            ah.aL(ahVar, ahVarArr4, akVar2.d + 1);
            bVar.f17259a.b = iArr2[0];
            bVar.f17259a = akVar2;
            bVar.e++;
            iArr3[0] = bVar.f17259a.f;
            iArr2[0] = 0;
            af afVar = bVar.f17259a.c.f17258a;
            if (afVar.o) {
                at.g(afVar, afVar.p, afVar.q, afVar.r);
                at.m(afVar, afVar.p, afVar.s, afVar.t, true);
                afVar.o = false;
                afVar.p = null;
            }
            if (bVar.f17259a.c.f17258a.h > 0) {
                l(bVar.f17259a, bVar, fVar);
            }
            if (fVar.r.c) {
                bg.g(bVar.f17259a.c.f17258a.n.i, bVar.f17259a.c.f17258a.b, 0, fVar.r);
            }
            iArr4[0] = bVar.f17259a.c.f17258a.f17252a;
            fVar.m = iArr4[0];
        }
    }

    private static void W(int[] iArr, ah[] ahVarArr, int i, com.xunmeng.el.v8.core.f fVar, int[] iArr2) {
        long j;
        long j2;
        long j3;
        long j4;
        int i2 = iArr2[0];
        iArr2[0] = iArr2[0] + 4;
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        ah ahVar = ahVarArr[i + i4];
        ah ahVar2 = ahVarArr[i + i5];
        int i6 = ahVar.aF;
        if (i6 != 3) {
            if (i6 != 4) {
                fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.unsignedRightShift, ahVar2);
                return;
            }
            int i7 = ahVar2.aF;
            if (i7 != 3) {
                if (i7 != 4) {
                    fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.unsignedRightShift, ahVar2);
                    return;
                }
                long j5 = ahVar2.aC;
                if (j5 == 0) {
                    j4 = ((int) ahVar.aC) & 4294967295L;
                } else {
                    j4 = ((int) ahVar.aC) >>> ((int) j5);
                }
                aq(j4, ahVarArr, i3 + i);
                return;
            }
            double d = ahVar2.aB;
            if (!Double.isNaN(d) && !Double.isInfinite(d) && d != 0.0d) {
                j3 = ((int) ahVar.aC) >>> ((int) d);
            } else {
                j3 = ((int) ahVar.aC) & 4294967295L;
            }
            aq(j3, ahVarArr, i3 + i);
        } else if (!Double.isNaN(ahVar.aB) && !Double.isInfinite(ahVar.aB)) {
            int i8 = ahVar2.aF;
            if (i8 != 3) {
                if (i8 != 4) {
                    fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.unsignedRightShift, ahVar2);
                    return;
                }
                long j6 = ahVar2.aC;
                if (j6 == 0) {
                    j2 = ((int) ahVar.aB) & 4294967295L;
                } else {
                    j2 = ((int) ahVar.aB) >>> ((int) j6);
                }
                aq(j2, ahVarArr, i3 + i);
                return;
            }
            double d2 = ahVar2.aB;
            if (!Double.isNaN(d2) && !Double.isInfinite(d2) && d2 != 0.0d) {
                j = ((int) ahVar.aB) >>> ((int) d2);
            } else {
                j = ((int) ahVar.aB) & 4294967295L;
            }
            aq(j, ahVarArr, i3 + i);
        } else {
            int i9 = ahVar2.aF;
            if (i9 != 3 && i9 != 4) {
                fVar.d.c[i3 + i] = TC39.h(fVar, ahVar, TC39.BinaryOperator.unsignedRightShift, ahVar2);
                return;
            }
            aq(0L, ahVarArr, i3 + i);
        }
    }

    private static void ae(int[] iArr, ah[] ahVarArr, int i, ak akVar, ak.b bVar, com.xunmeng.el.v8.core.f fVar, int[] iArr2, int[] iArr3, int[][] iArr4) throws Exception {
        int i2 = iArr2[0];
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        iArr2[0] = iArr2[0] + 4;
        while (bVar.e + 1 >= bVar.d.length) {
            int length = bVar.d.length;
            int i6 = length * 2;
            if (i6 > c) {
                M2Error.f(fVar, 6, "frame overflow");
            }
            ak[] akVarArr = new ak[i6];
            System.arraycopy(bVar.d, 0, akVarArr, 0, length);
            while (length < i6) {
                akVarArr[length] = new ak();
                length++;
            }
            bVar.d = akVarArr;
        }
        ak akVar2 = bVar.d[bVar.e + 1];
        akVar2.k = ah.at;
        akVar2.b = 0;
        int i7 = i + i3;
        akVar2.d = i7;
        akVar2.f = akVar2.d + 1;
        if (ahVarArr[akVar2.d].aF != 8) {
            M2Error.f(fVar, 4, " is not a function");
        } else if (ahVarArr[akVar2.d].ax) {
            ah ahVar = ahVarArr[akVar2.d];
            ah[] ahVarArr2 = new ah[i4 - 1];
            for (int i8 = 1; i8 < i4; i8++) {
                ahVarArr2[i8 - 1] = ah.aK(ahVarArr[iArr[iArr2[0] + i8] + i]);
            }
            ah aK = ah.aK(ahVarArr[iArr[iArr2[0]] + i]);
            iArr2[0] = iArr2[0] + (i5 * 4);
            ah m = bb.m(ahVar, ahVarArr2, aK, fVar);
            m.aG = true;
            bVar.c[i7] = m;
        } else if (ahVarArr[akVar2.d].aS()) {
            int i9 = iArr2[0];
            iArr2[0] = iArr2[0] + (i5 * 4);
            ar.o(ahVarArr[akVar2.d].aU(), ahVarArr[akVar2.d].aV(), false, ahVarArr[akVar2.d].aT(), i4, i9, fVar, i3, ahVarArr[akVar2.d].aW(), ahVarArr[akVar2.d], false);
        } else {
            akVar2.c = (ak.a) ahVarArr[akVar2.d].az;
            ak.a aVar = akVar2.c;
            akVar2.e = aVar.f17258a.e;
            while (aVar.f17258a.e + akVar2.d >= bVar.c.length) {
                int length2 = bVar.c.length;
                int i10 = length2 * 2;
                if (i10 > b) {
                    M2Error.f(fVar, 6, "variable overflow");
                }
                ah[] ahVarArr3 = new ah[i10];
                System.arraycopy(bVar.c, 0, ahVarArr3, 0, length2);
                while (length2 < i10) {
                    ahVarArr3[length2] = ah.at;
                    length2++;
                }
                bVar.c = ahVarArr3;
            }
            ah[] ahVarArr4 = bVar.c;
            akVar2.h = bVar.h.size();
            akVar2.i = akVar2.c.f17258a.m.length;
            for (int i11 = 0; i11 < akVar2.c.f17258a.m.length; i11++) {
                af.a aVar2 = new af.a();
                aVar2.b = akVar2.f + akVar2.c.f17258a.m[i11];
                bVar.h.add(aVar2);
            }
            int i12 = iArr2[0];
            iArr2[0] = iArr2[0] + (i5 * 4);
            akVar2.g = i4;
            int i13 = akVar2.c.f17258a.f;
            int i14 = i13 - 1;
            if (i14 < akVar2.g) {
                akVar2.r = akVar2.g - i14;
                akVar2.q = akVar.q + akVar.r;
                while (akVar2.q + akVar2.r >= bVar.i.length) {
                    int length3 = bVar.i.length;
                    int i15 = length3 * 2;
                    ah[] ahVarArr5 = new ah[i15];
                    System.arraycopy(bVar.i, 0, ahVarArr5, 0, length3);
                    while (length3 < i15) {
                        ahVarArr5[length3] = ah.at;
                        length3++;
                    }
                    bVar.i = ahVarArr5;
                }
                for (int i16 = i14; i16 < akVar2.g; i16++) {
                    ah.aL(ahVarArr4[i + iArr[i12 + i16]], bVar.i, (akVar2.q + i16) - i14);
                }
            } else {
                ahVarArr4[akVar2.d + i13] = ah.at;
                akVar2.r = 0;
                akVar2.q = akVar.q + akVar.r;
            }
            if (i4 > 0) {
                for (int min = Math.min(i14, akVar2.g) - 1; min >= 0; min--) {
                    ah.aL(ahVarArr4[i + iArr[i12 + min]], ahVarArr4, akVar2.d + min + 1);
                }
            }
            for (int i17 = akVar2.g; i17 < i14; i17++) {
                ahVarArr4[akVar2.d + i17 + 1] = ah.at;
            }
            bVar.f17259a.b = iArr2[0];
            bVar.f17259a = akVar2;
            bVar.e++;
            iArr3[0] = bVar.f17259a.f;
            iArr2[0] = 0;
            af afVar = bVar.f17259a.c.f17258a;
            if (afVar.o) {
                at.g(afVar, afVar.p, afVar.q, afVar.r);
                at.m(afVar, afVar.p, afVar.s, afVar.t, true);
                afVar.o = false;
                afVar.p = null;
            }
            if (bVar.f17259a.c.f17258a.h > 0) {
                l(bVar.f17259a, bVar, fVar);
            }
            akVar2.g = i4 - 1;
            if (fVar.r.c) {
                bg.g(bVar.f17259a.c.f17258a.n.i, bVar.f17259a.c.f17258a.b, 0, fVar.r);
            }
            iArr4[0] = bVar.f17259a.c.f17258a.f17252a;
            fVar.m = iArr4[0];
        }
    }

    private static void aq(long j, ah[] ahVarArr, int i) {
        boolean z;
        ah ahVar = ahVarArr[i];
        if (ahVar.aG) {
            ah ahVar2 = new ah(j);
            if (ahVar == ah.at) {
                z = true;
            } else {
                z = false;
            }
            ahVar2.aG = z;
            ahVarArr[i] = ahVar2;
            return;
        }
        ahVar.bD(j);
    }

    private static void ar(double d, ah[] ahVarArr, int i) {
        boolean z;
        ah ahVar = ahVarArr[i];
        if (ahVar.aG) {
            ah ahVar2 = new ah(d);
            if (ahVar == ah.at) {
                z = true;
            } else {
                z = false;
            }
            ahVar2.aG = z;
            ahVarArr[i] = ahVar2;
            return;
        }
        ahVar.bE(d);
    }

    public static void e(at.b bVar, com.xunmeng.el.v8.core.f fVar) {
        fVar.k.add(new ah[bVar.e]);
        fVar.l.add(bVar.f);
    }

    public static void g(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar, ak.b bVar, int i) {
        int i2 = bVar.e;
        af afVar = bVar.f17259a.c.f17258a;
        if (afVar.o) {
            at.g(afVar, afVar.p, afVar.q, afVar.r);
            at.m(afVar, afVar.p, afVar.s, afVar.t, true);
            afVar.o = false;
            afVar.p = null;
        }
        if (bVar.f17259a.c.f17258a.h > 0) {
            l(bVar.f17259a, bVar, fVar);
        }
        do {
        } while (!m(fVar, cVar, bVar, i, i2, bVar.f17259a.f));
    }

    public static void h(com.xunmeng.el.v8.core.f fVar) {
        ar.h(fVar.i.s(), fVar);
    }

    public static void i(com.xunmeng.el.v8.core.f fVar) {
        ar.h(fVar.i.q(), fVar);
    }

    public static void j(com.xunmeng.el.v8.core.f fVar) {
        ar.h(fVar.g, fVar);
    }

    private static void l(ak akVar, ak.b bVar, com.xunmeng.el.v8.core.f fVar) {
        int i = akVar.f + akVar.c.f17258a.f;
        ah[] ahVarArr = akVar.c.f17258a.c;
        int length = ahVarArr.length;
        int length2 = bVar.c.length;
        int i2 = length2;
        while (i + length >= i2) {
            i2 *= 2;
        }
        if (i2 > length2) {
            ah[] ahVarArr2 = new ah[i2];
            System.arraycopy(bVar.c, 0, ahVarArr2, 0, length2);
            while (length2 < i2) {
                ahVarArr2[length2] = ah.at;
                length2++;
            }
            bVar.c = ahVarArr2;
        }
        ah[] ahVarArr3 = bVar.c;
        for (int i3 = 0; i3 < length; i3++) {
            ahVarArr3[i + i3] = ahVarArr[i3];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0177, code lost:
        if (r1.aC > r2.aC) goto L109;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0384 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0365 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m(com.xunmeng.el.v8.core.f r18, com.xunmeng.pinduoduo.lego.v8.core.c r19, com.xunmeng.pinduoduo.m2.core.ak.b r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 1160
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.core.as.m(com.xunmeng.el.v8.core.f, com.xunmeng.pinduoduo.lego.v8.core.c, com.xunmeng.pinduoduo.m2.core.ak$b, int, int, int):boolean");
    }

    private static void n(com.xunmeng.el.v8.core.f fVar, ak.b bVar, int[] iArr, int[] iArr2, int i, ak akVar, ah[] ahVarArr) {
        long j;
        int i2 = iArr2[iArr[0] + 1];
        int i3 = iArr2[iArr[0] + 2];
        int i4 = iArr2[iArr[0] + 3];
        int i5 = iArr2[iArr[0] + 5];
        int i6 = iArr2[iArr[0] + 6];
        iArr[0] = iArr[0] + 8;
        ah ahVar = ahVarArr[i2 + i];
        int i7 = i + i3;
        int i8 = i7 + 1;
        long bu = ahVarArr[i8].bu();
        int i9 = ahVar.aJ;
        long j2 = bu + 1;
        if (j2 != 0) {
            for (int i10 = i5; i10 < i5 + i6; i10++) {
                af.a aVar = bVar.h.get(akVar.h + i10);
                aVar.f17253a = ah.aM(ahVarArr[aVar.b]);
                af.a aVar2 = new af.a();
                aVar2.b = bVar.f17259a.f + bVar.f17259a.c.f17258a.m[i10];
                bVar.h.set(akVar.h + i10, aVar2);
            }
        }
        aq(j2, bVar.c, i8);
        while (true) {
            j = i9;
            if (j2 >= j) {
                break;
            } else if (ahVar.d()) {
                ah ahVar2 = (ah) ahVar.aE[(int) j2];
                if (ahVar2 != ah.aw) {
                    ah.aL(ahVar2, bVar.c, i7);
                    break;
                } else {
                    j2++;
                    aq(j2, bVar.c, i8);
                }
            } else {
                ah E = ahVar.E(fVar, Long.valueOf(j2), null, null);
                if (E != null) {
                    ah.aL(E, bVar.c, i7);
                    break;
                } else {
                    j2++;
                    aq(j2, bVar.c, i8);
                }
            }
        }
        if (j2 >= j) {
            iArr[0] = (int) (iArr[0] + (i4 * 4));
        }
    }

    private static void u(int[] iArr, ah[] ahVarArr, int i, ak akVar, ak.b bVar, com.xunmeng.el.v8.core.f fVar, int[] iArr2, int[] iArr3, int[][] iArr4) {
        int i2 = iArr2[0];
        int i3 = iArr[i2 + 1];
        int i4 = iArr[i2 + 2];
        int i5 = iArr[i2 + 3];
        iArr2[0] = iArr2[0] + 4;
        while (bVar.e + 1 >= bVar.d.length) {
            int length = bVar.d.length;
            int i6 = length * 2;
            if (i6 > c) {
                M2Error.f(fVar, 6, "frame overflow");
            }
            ak[] akVarArr = new ak[i6];
            System.arraycopy(bVar.d, 0, akVarArr, 0, length);
            while (length < i6) {
                akVarArr[length] = new ak();
                length++;
            }
            bVar.d = akVarArr;
        }
        int i7 = i + i3;
        ah ahVar = ahVarArr[i7];
        if (ahVar.ax) {
            if (ahVar.aF != 8) {
                M2Error.f(fVar, 4, "call on not a function");
            }
            ah[] ahVarArr2 = new ah[i4];
            for (int i8 = 0; i8 < i4; i8++) {
                ahVarArr2[i8] = ah.aK(ahVarArr[iArr[iArr2[0] + i8] + i]);
            }
            iArr2[0] = iArr2[0] + (i5 * 4);
            ah m = bb.m(ahVar, ahVarArr2, ah.bk(), fVar);
            m.aG = true;
            bVar.c[i7] = m;
            return;
        }
        ak akVar2 = bVar.d[bVar.e + 1];
        akVar2.k = ah.at;
        akVar2.b = 0;
        akVar2.d = i7;
        akVar2.f = akVar2.d + 1;
        if (ahVarArr[akVar2.d].aF != 8) {
            M2Error.f(fVar, 4, " is not a function");
        }
        akVar2.c = (ak.a) ahVarArr[akVar2.d].az;
        ak.a aVar = akVar2.c;
        akVar2.e = aVar.f17258a.e;
        while (aVar.f17258a.e + akVar2.d >= bVar.c.length) {
            int length2 = bVar.c.length;
            int i9 = length2 * 2;
            if (i9 > b) {
                M2Error.f(fVar, 6, "variable overflow");
            }
            ah[] ahVarArr3 = new ah[i9];
            System.arraycopy(bVar.c, 0, ahVarArr3, 0, length2);
            while (length2 < i9) {
                ahVarArr3[length2] = ah.at;
                length2++;
            }
            bVar.c = ahVarArr3;
        }
        ah[] ahVarArr4 = bVar.c;
        akVar2.h = bVar.h.size();
        akVar2.i = akVar2.c.f17258a.m.length;
        for (int i10 = 0; i10 < akVar2.c.f17258a.m.length; i10++) {
            af.a aVar2 = new af.a();
            aVar2.b = akVar2.f + akVar2.c.f17258a.m[i10];
            bVar.h.add(aVar2);
        }
        int i11 = iArr2[0];
        iArr2[0] = iArr2[0] + (i5 * 4);
        akVar2.g = i4;
        int i12 = akVar2.c.f17258a.f - 1;
        int i13 = i12 - 1;
        if (i13 < akVar2.g) {
            akVar2.r = akVar2.g - i13;
            akVar2.q = akVar.q + akVar.r;
            while (akVar2.q + akVar2.r >= bVar.i.length) {
                int length3 = bVar.i.length;
                int i14 = length3 * 2;
                ah[] ahVarArr5 = new ah[i14];
                System.arraycopy(bVar.i, 0, ahVarArr5, 0, length3);
                while (length3 < i14) {
                    ahVarArr5[length3] = ah.at;
                    length3++;
                }
                bVar.i = ahVarArr5;
            }
            for (int i15 = i13; i15 < akVar2.g; i15++) {
                ah.aL(ahVarArr4[iArr[i11 + i15] + i], bVar.i, (akVar2.q + i15) - i13);
            }
        } else {
            ahVarArr4[akVar2.d + i12 + 1] = ah.at;
            akVar2.q = akVar.q + akVar.r;
            akVar2.r = 0;
        }
        if (i4 > 0) {
            for (int min = Math.min(i13, akVar2.g) - 1; min >= 0; min--) {
                ah.aL(ahVarArr4[iArr[i11 + min] + i], ahVarArr4, akVar2.d + min + 1 + 1);
            }
        }
        for (int i16 = akVar2.g; i16 < i13; i16++) {
            ahVarArr4[akVar2.d + i16 + 1 + 1] = ah.at;
        }
        ahVarArr4[akVar2.f] = ah.at;
        bVar.f17259a.b = iArr2[0];
        bVar.f17259a = akVar2;
        bVar.e++;
        iArr3[0] = bVar.f17259a.f;
        iArr2[0] = 0;
        af afVar = bVar.f17259a.c.f17258a;
        if (afVar.o) {
            at.g(afVar, afVar.p, afVar.q, afVar.r);
            at.m(afVar, afVar.p, afVar.s, afVar.t, true);
            afVar.o = false;
            afVar.p = null;
        }
        if (bVar.f17259a.c.f17258a.h > 0) {
            l(bVar.f17259a, bVar, fVar);
        }
        if (fVar.r.c) {
            bg.g(bVar.f17259a.c.f17258a.n.i, bVar.f17259a.c.f17258a.b, 0, fVar.r);
        }
        iArr4[0] = bVar.f17259a.c.f17258a.f17252a;
        fVar.m = iArr4[0];
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
        if (r5.az == r6.az) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
        if (r5.az == r6.az) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0040, code lost:
        if (r5.az == r6.az) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0069, code lost:
        if (r5.az == r6.az) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0074, code lost:
        if (r5.f() == r6.f()) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0097, code lost:
        if (r5.aC == r6.aC) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a0, code lost:
        if (r5.aB == r6.aB) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ac, code lost:
        if (r5.aA == r6.aA) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ae, code lost:
        r1 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean F(com.xunmeng.pinduoduo.m2.core.ah r5, com.xunmeng.pinduoduo.m2.core.ah r6) {
        /*
            boolean r0 = com.xunmeng.pinduoduo.m2.core.aj.b(r5)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1c
            boolean r0 = com.xunmeng.pinduoduo.m2.core.aj.b(r6)
            if (r0 == 0) goto L1c
            double r3 = r5.br()
            double r5 = r6.br()
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto L1b
            r1 = 1
        L1b:
            return r1
        L1c:
            int r0 = r5.aF
            int r3 = r6.aF
            if (r0 == r3) goto L23
            return r1
        L23:
            int r0 = r5.aF
            switch(r0) {
                case 1: goto La8;
                case 2: goto La3;
                case 3: goto L9a;
                case 4: goto L91;
                case 5: goto L77;
                case 6: goto L6c;
                case 7: goto Lb0;
                case 8: goto L38;
                case 9: goto L30;
                case 10: goto Lb0;
                default: goto L28;
            }
        L28:
            java.lang.Object r5 = r5.az
            java.lang.Object r6 = r6.az
            if (r5 != r6) goto Laf
            goto Lae
        L30:
            java.lang.Object r5 = r5.az
            java.lang.Object r6 = r6.az
            if (r5 != r6) goto Laf
            goto Lae
        L38:
            boolean r0 = r5.ax
            if (r0 == 0) goto L44
            java.lang.Object r5 = r5.az
            java.lang.Object r6 = r6.az
            if (r5 != r6) goto Laf
            goto Lae
        L44:
            boolean r0 = r5.aS()
            if (r0 == 0) goto L65
            boolean r0 = r6.aS()
            if (r0 == 0) goto L65
            int r0 = r5.aU()
            int r3 = r6.aU()
            if (r0 != r3) goto L65
            int r0 = r5.aV()
            int r3 = r6.aV()
            if (r0 != r3) goto L65
            goto Lb0
        L65:
            java.lang.Object r5 = r5.az
            java.lang.Object r6 = r6.az
            if (r5 != r6) goto Laf
            goto Lae
        L6c:
            com.xunmeng.pinduoduo.m2.core.BaseTValue$a r5 = r5.f()
            com.xunmeng.pinduoduo.m2.core.BaseTValue$a r6 = r6.f()
            if (r5 != r6) goto Laf
            goto Lae
        L77:
            int r0 = r5.ar
            r3 = 21
            if (r0 != r3) goto L84
            java.lang.Object[] r5 = r5.aE
            java.lang.Object[] r6 = r6.aE
            if (r5 != r6) goto Laf
            goto Lae
        L84:
            java.lang.Object[] r0 = r5.aE
            java.lang.Object[] r3 = r6.aE
            if (r0 != r3) goto Laf
            int r5 = r5.aJ
            int r6 = r6.aJ
            if (r5 != r6) goto Laf
            goto Lae
        L91:
            long r3 = r5.aC
            long r5 = r6.aC
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto Laf
            goto Lae
        L9a:
            double r3 = r5.aB
            double r5 = r6.aB
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto Laf
            goto Lae
        La3:
            boolean r2 = r5.equals(r6)
            goto Lb0
        La8:
            boolean r5 = r5.aA
            boolean r6 = r6.aA
            if (r5 != r6) goto Laf
        Lae:
            r1 = 1
        Laf:
            r2 = r1
        Lb0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.core.as.F(com.xunmeng.pinduoduo.m2.core.ah, com.xunmeng.pinduoduo.m2.core.ah):boolean");
    }

    public static ah f(at.b bVar, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        long currentTimeMillis = System.currentTimeMillis();
        af afVar = bVar.f[0];
        fVar.J(cVar);
        e(bVar, fVar);
        ah[] ahVarArr = new ah[1024];
        for (int i = 0; i < 1024; i++) {
            ahVarArr[i] = ah.at;
        }
        ahVarArr[0] = new ah(afVar);
        ak.b bVar2 = new ak.b();
        bVar2.c = ahVarArr;
        ak akVar = new ak();
        ak.a aVar = new ak.a();
        aVar.f17258a = afVar;
        akVar.e = afVar.e;
        akVar.c = aVar;
        akVar.d = 0;
        akVar.f = 1;
        akVar.k = ah.at;
        akVar.r = 0;
        akVar.q = 0;
        bVar2.f17259a = akVar;
        bVar2.e = 0;
        bVar2.d = new ak[64];
        bVar2.d[0] = akVar;
        for (int i2 = 1; i2 < 64; i2++) {
            bVar2.d[i2] = new ak();
        }
        for (int i3 = 0; i3 < 64; i3++) {
            bVar2.i[i3] = new ah();
        }
        bVar2.b = bVar2.f17259a;
        fVar.d = bVar2;
        if (fVar.r.c) {
            bg.g(bVar2.f17259a.c.f17258a.n.i, bVar2.f17259a.c.f17258a.b, 0, fVar.r);
        }
        try {
            g(fVar, cVar, bVar2, 0);
            long currentTimeMillis2 = System.currentTimeMillis();
            PrintStream printStream = System.out;
            printStream.println("main执行后耗时：" + (currentTimeMillis2 - currentTimeMillis));
            bVar2.f17259a = null;
            bVar2.e = -1;
            return ah.aM(bVar2.c[0]);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.lego.v8.utils.d bw = cVar.bw();
            bw.e("M2Function", "error occurs when executing code", th);
            try {
                bw.e("M2Function", "js error = " + fVar.d.f);
                bw.e("M2Function", "js bt:" + fVar.d.g);
                if (cVar != null) {
                    cVar.cA(fVar.d.f);
                }
            } catch (Throwable th2) {
                bw.e("M2Function", "error occurs again", th2);
            }
            throw th;
        }
    }

    public static void d(boolean z) {
        f17260a = z;
    }
}
