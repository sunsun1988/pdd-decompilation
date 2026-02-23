package com.xunmeng.pinduoduo.qrcode.embed.encode.oned;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class a extends m {

    /* renamed from: a  reason: collision with root package name */
    static final char[] f19678a = com.xunmeng.pinduoduo.aop_defensor.l.p("0123456789-$:/.+ABCD");
    static final int[] b = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};
    private static final char[] d = {'A', 'B', 'C', 'D'};

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(char[] cArr, char c) {
        if (cArr != null) {
            int length = cArr.length;
            for (int i = 0; i < length; i++) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.f(cArr, i) == c) {
                    return true;
                }
            }
        }
        return false;
    }
}
