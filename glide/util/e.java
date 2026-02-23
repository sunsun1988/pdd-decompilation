package com.xunmeng.pinduoduo.glide.util;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    public static int a(int i) {
        int i2;
        if (i < 32 && i > 2) {
            i2 = i % 2;
        } else if (i < 100 && i >= 32) {
            i2 = i % 4;
        } else if (i < 300 && i >= 100) {
            i2 = i % 10;
        } else if (i < 1000 && i >= 300) {
            i2 = i % 20;
        } else if (i >= 1000) {
            i2 = i % 40;
        } else if (i <= 0) {
            return -1;
        } else {
            i2 = 0;
        }
        return i - i2;
    }
}
