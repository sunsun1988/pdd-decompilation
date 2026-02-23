package com.xunmeng.pinduoduo.minos;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LowDeviceUtil {
    private static volatile LowDeviceUtil d;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public enum LowDeviceRate {
        onePerCent,
        threePercent,
        fivePercent,
        tenPercent,
        fifteenPercent,
        twentyPercent,
        thirtyPercent,
        fiftyPercent,
        seventyPercent,
        ninetyPercent,
        unknown
    }

    public LowDeviceRate b(int i) {
        if (i != 1) {
            if (i != 3) {
                if (i != 5) {
                    if (i != 10) {
                        if (i != 15) {
                            if (i != 20) {
                                if (i != 30) {
                                    if (i != 50) {
                                        if (i != 70) {
                                            if (i != 90) {
                                                return LowDeviceRate.unknown;
                                            }
                                            return LowDeviceRate.ninetyPercent;
                                        }
                                        return LowDeviceRate.seventyPercent;
                                    }
                                    return LowDeviceRate.fiftyPercent;
                                }
                                return LowDeviceRate.thirtyPercent;
                            }
                            return LowDeviceRate.twentyPercent;
                        }
                        return LowDeviceRate.fifteenPercent;
                    }
                    return LowDeviceRate.tenPercent;
                }
                return LowDeviceRate.fivePercent;
            }
            return LowDeviceRate.threePercent;
        }
        return LowDeviceRate.onePerCent;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.minos.LowDeviceUtil$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18137a;

        static {
            int[] iArr = new int[LowDeviceRate.values().length];
            f18137a = iArr;
            try {
                iArr[LowDeviceRate.onePerCent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18137a[LowDeviceRate.threePercent.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18137a[LowDeviceRate.fivePercent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18137a[LowDeviceRate.tenPercent.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18137a[LowDeviceRate.fifteenPercent.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18137a[LowDeviceRate.twentyPercent.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18137a[LowDeviceRate.thirtyPercent.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18137a[LowDeviceRate.fiftyPercent.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18137a[LowDeviceRate.seventyPercent.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f18137a[LowDeviceRate.ninetyPercent.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static LowDeviceUtil a() {
        if (d == null) {
            synchronized (LowDeviceUtil.class) {
                if (d == null) {
                    d = new LowDeviceUtil();
                }
            }
        }
        return d;
    }

    public boolean c(LowDeviceRate lowDeviceRate) {
        Float m = k.e().m();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073ZX\u0005\u0007%f", "0", m);
        if (p.d(m) <= 0.0f) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000740o", "0");
            return false;
        }
        switch (com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f18137a, lowDeviceRate.ordinal())) {
            case 1:
                if (p.d(m) < 36700.0f) {
                    return true;
                }
                return false;
            case 2:
                if (p.d(m) < 43000.0f) {
                    return true;
                }
                return false;
            case 3:
                if (p.d(m) < 47000.0f) {
                    return true;
                }
                return false;
            case 4:
                if (p.d(m) < 52750.0f) {
                    return true;
                }
                return false;
            case 5:
                if (p.d(m) < 56100.0f) {
                    return true;
                }
                return false;
            case 6:
                if (p.d(m) < 57900.0f) {
                    return true;
                }
                return false;
            case 7:
                if (p.d(m) < 61900.0f) {
                    return true;
                }
                return false;
            case 8:
                if (p.d(m) < 69150.0f) {
                    return true;
                }
                return false;
            case 9:
                if (p.d(m) < 92960.0f) {
                    return true;
                }
                return false;
            case 10:
                if (p.d(m) < 111100.0f) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }
}
