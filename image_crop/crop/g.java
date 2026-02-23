package com.xunmeng.pinduoduo.image_crop.crop;

import android.content.Context;
import android.util.Pair;
import android.util.TypedValue;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    private static boolean d(float f, float f2, float f3, float f4, float f5) {
        if (Math.abs(f - f3) <= f5 && Math.abs(f2 - f4) <= f5) {
            return true;
        }
        return false;
    }

    private static boolean f(float f, float f2, float f3, float f4, float f5, float f6) {
        if (Math.abs(f - f3) <= f6 && f2 > f4 && f2 < f5) {
            return true;
        }
        return false;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.image_crop.crop.g$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f16402a;

        static {
            int[] iArr = new int[Handle.values().length];
            f16402a = iArr;
            try {
                iArr[Handle.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16402a[Handle.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16402a[Handle.BOTTOM_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16402a[Handle.BOTTOM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16402a[Handle.LEFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f16402a[Handle.TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f16402a[Handle.RIGHT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f16402a[Handle.BOTTOM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f16402a[Handle.CENTER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Pair<Float, Float> c(Handle handle, float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        if (handle == null) {
            return null;
        }
        float f8 = 0.0f;
        switch (AnonymousClass1.f16402a[handle.ordinal()]) {
            case 1:
                f8 = f3 - f;
                f7 = f4 - f2;
                break;
            case 2:
                f8 = f5 - f;
                f7 = f4 - f2;
                break;
            case 3:
                f8 = f3 - f;
                f7 = f6 - f2;
                break;
            case 4:
                f8 = f5 - f;
                f7 = f6 - f2;
                break;
            case 5:
                f8 = f3 - f;
                f7 = 0.0f;
                break;
            case 6:
                f7 = f4 - f2;
                break;
            case 7:
                f8 = f5 - f;
                f7 = 0.0f;
                break;
            case 8:
                f7 = f6 - f2;
                break;
            case 9:
                f5 = (f5 + f3) / 2.0f;
                f4 = (f4 + f6) / 2.0f;
                f8 = f5 - f;
                f7 = f4 - f2;
                break;
            default:
                f7 = 0.0f;
                break;
        }
        return new Pair<>(Float.valueOf(f8), Float.valueOf(f7));
    }

    private static boolean e(float f, float f2, float f3, float f4, float f5, float f6) {
        if (f > f3 && f < f4 && Math.abs(f2 - f5) <= f6) {
            return true;
        }
        return false;
    }

    private static boolean g(float f, float f2, float f3, float f4, float f5, float f6) {
        if (f > f3 && f < f5 && f2 > f4 && f2 < f6) {
            return true;
        }
        return false;
    }

    public static float a(Context context) {
        return TypedValue.applyDimension(1, 24.0f, context.getResources().getDisplayMetrics());
    }

    public static Handle b(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        if (d(f, f2, f3, f4, f7)) {
            return Handle.TOP_LEFT;
        }
        if (d(f, f2, f5, f4, f7)) {
            return Handle.TOP_RIGHT;
        }
        if (d(f, f2, f3, f6, f7)) {
            return Handle.BOTTOM_LEFT;
        }
        if (d(f, f2, f5, f6, f7)) {
            return Handle.BOTTOM_RIGHT;
        }
        if (g(f, f2, f3, f4, f5, f6) && h()) {
            return Handle.CENTER;
        }
        if (e(f, f2, f3, f5, f4, f7)) {
            return Handle.TOP;
        }
        if (e(f, f2, f3, f5, f6, f7)) {
            return Handle.BOTTOM;
        }
        if (f(f, f2, f3, f4, f6, f7)) {
            return Handle.LEFT;
        }
        if (f(f, f2, f5, f4, f6, f7)) {
            return Handle.RIGHT;
        }
        if (g(f, f2, f3, f4, f5, f6) && !h()) {
            return Handle.CENTER;
        }
        return null;
    }

    private static boolean h() {
        return !CropOverlayView.f();
    }
}
