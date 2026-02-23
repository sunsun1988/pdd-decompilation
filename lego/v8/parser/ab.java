package com.xunmeng.pinduoduo.lego.v8.parser;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ab {
    private static int b(int i) {
        if (i != 1) {
            if (i != 3) {
                if (i != 5) {
                    if (i == 6) {
                        return 3;
                    }
                    if (i != 7) {
                        return 131072;
                    }
                    return 2;
                }
                return 32;
            }
            return 224;
        }
        return 4;
    }

    public static aa a(int i) {
        boolean z;
        aa aaVar = new aa();
        aaVar.f16931a = b(i);
        if (i != 3 && i != 8) {
            z = false;
        } else {
            z = true;
        }
        aaVar.b = z;
        return aaVar;
    }
}
