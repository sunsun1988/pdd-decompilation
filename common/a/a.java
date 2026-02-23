package com.xunmeng.pinduoduo.common.a;

import com.xunmeng.pinduoduo.util.ImString;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    protected int f13783a;
    protected String b = null;

    public static boolean e(int i) {
        return Arrays.asList(400001, 400002, 400003, 400004, 400005, 400099).contains(Integer.valueOf(i));
    }

    private String g(int i) {
        return ImString.getString("api_error_code_" + i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String c() {
        /*
            Method dump skipped, instructions count: 2020
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.common.a.a.c():java.lang.String");
    }

    public boolean d() {
        switch (this.f13783a) {
            case 41002:
            case 41003:
            case 42004:
            case 45008:
            case 45009:
            case 46001:
                return true;
            default:
                return false;
        }
    }

    public boolean f() {
        switch (this.f13783a) {
            case 40003:
            case 47030:
            case 47031:
                return true;
            default:
                return false;
        }
    }

    public a(int i) {
        this.f13783a = -2;
        this.f13783a = i;
    }
}
