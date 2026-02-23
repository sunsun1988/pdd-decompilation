package com.xunmeng.pinduoduo.sku_checkout.checkout.c;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class at {

    /* renamed from: a  reason: collision with root package name */
    public static int f21206a = 41003;
    private static at d;

    public boolean c(int i, HttpError httpError) {
        int i2;
        if (httpError != null) {
            i2 = httpError.getError_code();
        } else {
            i2 = 0;
        }
        if (i2 != 0) {
            i = i2;
        }
        return Arrays.asList(1101, 4000004, 511, 512, 409).contains(Integer.valueOf(i));
    }

    public static at b() {
        if (d == null) {
            d = new at();
        }
        return d;
    }

    private at() {
    }
}
