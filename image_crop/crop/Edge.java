package com.xunmeng.pinduoduo.image_crop.crop;

import android.graphics.Rect;
import android.view.View;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public enum Edge {
    LEFT,
    TOP,
    RIGHT,
    BOTTOM;
    
    public static int MIN_CROP_LENGTH_PX = CommandConfig.VIDEO_DUMP;
    private float mCoordinate;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.image_crop.crop.Edge$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f16400a;

        static {
            int[] iArr = new int[Edge.values().length];
            f16400a = iArr;
            try {
                iArr[Edge.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16400a[Edge.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16400a[Edge.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16400a[Edge.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static float adjustBottom(float f, Rect rect, float f2, float f3) {
        float f4;
        if (rect.bottom - f < f2) {
            return rect.bottom;
        }
        Edge edge = TOP;
        float f5 = Float.NEGATIVE_INFINITY;
        if (f <= edge.getCoordinate() + MIN_CROP_LENGTH_PX) {
            f4 = edge.getCoordinate() + MIN_CROP_LENGTH_PX;
        } else {
            f4 = Float.NEGATIVE_INFINITY;
        }
        if ((f - edge.getCoordinate()) * f3 <= MIN_CROP_LENGTH_PX) {
            f5 = (MIN_CROP_LENGTH_PX / f3) + edge.getCoordinate();
        }
        return Math.max(f, Math.max(f5, f4));
    }

    private static float adjustLeft(float f, Rect rect, float f2, float f3) {
        float f4;
        if (f - rect.left < f2) {
            return rect.left;
        }
        Edge edge = RIGHT;
        float f5 = Float.POSITIVE_INFINITY;
        if (f >= edge.getCoordinate() - MIN_CROP_LENGTH_PX) {
            f4 = edge.getCoordinate() - MIN_CROP_LENGTH_PX;
        } else {
            f4 = Float.POSITIVE_INFINITY;
        }
        if ((edge.getCoordinate() - f) / f3 <= MIN_CROP_LENGTH_PX) {
            f5 = edge.getCoordinate() - (MIN_CROP_LENGTH_PX * f3);
        }
        return Math.min(f, Math.min(f4, f5));
    }

    private static float adjustRight(float f, Rect rect, float f2, float f3) {
        float f4;
        if (rect.right - f < f2) {
            return rect.right;
        }
        Edge edge = LEFT;
        float f5 = Float.NEGATIVE_INFINITY;
        if (f <= edge.getCoordinate() + MIN_CROP_LENGTH_PX) {
            f4 = edge.getCoordinate() + MIN_CROP_LENGTH_PX;
        } else {
            f4 = Float.NEGATIVE_INFINITY;
        }
        if ((f - edge.getCoordinate()) / f3 <= MIN_CROP_LENGTH_PX) {
            f5 = (MIN_CROP_LENGTH_PX * f3) + edge.getCoordinate();
        }
        return Math.max(f, Math.max(f4, f5));
    }

    private static float adjustTop(float f, Rect rect, float f2, float f3) {
        float f4;
        if (f - rect.top < f2) {
            return rect.top;
        }
        Edge edge = BOTTOM;
        float f5 = Float.POSITIVE_INFINITY;
        if (f >= edge.getCoordinate() - MIN_CROP_LENGTH_PX) {
            f4 = edge.getCoordinate() - MIN_CROP_LENGTH_PX;
        } else {
            f4 = Float.POSITIVE_INFINITY;
        }
        if ((edge.getCoordinate() - f) * f3 <= MIN_CROP_LENGTH_PX) {
            f5 = edge.getCoordinate() - (MIN_CROP_LENGTH_PX / f3);
        }
        return Math.min(f, Math.min(f4, f5));
    }

    public static float getHeight() {
        return BOTTOM.getCoordinate() - TOP.getCoordinate();
    }

    public static float getWidth() {
        return RIGHT.getCoordinate() - LEFT.getCoordinate();
    }

    private boolean isOutOfBounds(float f, float f2, float f3, float f4, Rect rect) {
        if (f >= rect.top && f2 >= rect.left && f3 <= rect.bottom && f4 <= rect.right) {
            return false;
        }
        return true;
    }

    public void adjustCoordinate(float f) {
        float coordinate = LEFT.getCoordinate();
        float coordinate2 = TOP.getCoordinate();
        float coordinate3 = RIGHT.getCoordinate();
        float coordinate4 = BOTTOM.getCoordinate();
        int i = AnonymousClass1.f16400a[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.mCoordinate = a.f(coordinate, coordinate2, coordinate3, f);
                        return;
                    }
                    return;
                }
                this.mCoordinate = a.e(coordinate, coordinate2, coordinate4, f);
                return;
            }
            this.mCoordinate = a.d(coordinate, coordinate3, coordinate4, f);
            return;
        }
        this.mCoordinate = a.c(coordinate2, coordinate3, coordinate4, f);
    }

    public void adjustCoordinate(float f, float f2, Rect rect, float f3, float f4) {
        int i = AnonymousClass1.f16400a[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.mCoordinate = adjustBottom(f2, rect, f3, f4);
                        return;
                    }
                    return;
                }
                this.mCoordinate = adjustRight(f, rect, f3, f4);
                return;
            }
            this.mCoordinate = adjustTop(f2, rect, f3, f4);
            return;
        }
        this.mCoordinate = adjustLeft(f, rect, f3, f4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
        if ((r8.bottom - r7.mCoordinate) < 0.0d) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
        if ((r8.right - r7.mCoordinate) < 0.0d) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
        if ((r7.mCoordinate - r8.top) < 0.0d) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
        if ((r7.mCoordinate - r8.left) < 0.0d) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004a, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean isOutsideFrame(android.graphics.Rect r8) {
        /*
            r7 = this;
            int[] r0 = com.xunmeng.pinduoduo.image_crop.crop.Edge.AnonymousClass1.f16400a
            int r1 = r7.ordinal()
            r0 = r0[r1]
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 == r1) goto L3c
            r5 = 2
            if (r0 == r5) goto L30
            r5 = 3
            if (r0 == r5) goto L24
            r5 = 4
            if (r0 == r5) goto L18
            goto L4a
        L18:
            int r8 = r8.bottom
            float r8 = (float) r8
            float r0 = r7.mCoordinate
            float r8 = r8 - r0
            double r5 = (double) r8
            int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r8 >= 0) goto L48
            goto L49
        L24:
            int r8 = r8.right
            float r8 = (float) r8
            float r0 = r7.mCoordinate
            float r8 = r8 - r0
            double r5 = (double) r8
            int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r8 >= 0) goto L48
            goto L49
        L30:
            float r0 = r7.mCoordinate
            int r8 = r8.top
            float r8 = (float) r8
            float r0 = r0 - r8
            double r5 = (double) r0
            int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r8 >= 0) goto L48
            goto L49
        L3c:
            float r0 = r7.mCoordinate
            int r8 = r8.left
            float r8 = (float) r8
            float r0 = r0 - r8
            double r5 = (double) r0
            int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r8 >= 0) goto L48
            goto L49
        L48:
            r1 = 0
        L49:
            r2 = r1
        L4a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.image_crop.crop.Edge.isOutsideFrame(android.graphics.Rect):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
        if ((r5.bottom - r4.mCoordinate) < r6) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
        if ((r5.right - r4.mCoordinate) < r6) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
        if ((r4.mCoordinate - r5.top) < r6) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
        if ((r4.mCoordinate - r5.left) < r6) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0044, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean isOutsideMargin(android.graphics.Rect r5, float r6) {
        /*
            r4 = this;
            int[] r0 = com.xunmeng.pinduoduo.image_crop.crop.Edge.AnonymousClass1.f16400a
            int r1 = r4.ordinal()
            r0 = r0[r1]
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L37
            r3 = 2
            if (r0 == r3) goto L2c
            r3 = 3
            if (r0 == r3) goto L21
            r3 = 4
            if (r0 == r3) goto L16
            goto L44
        L16:
            int r5 = r5.bottom
            float r5 = (float) r5
            float r0 = r4.mCoordinate
            float r5 = r5 - r0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 >= 0) goto L42
            goto L43
        L21:
            int r5 = r5.right
            float r5 = (float) r5
            float r0 = r4.mCoordinate
            float r5 = r5 - r0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 >= 0) goto L42
            goto L43
        L2c:
            float r0 = r4.mCoordinate
            int r5 = r5.top
            float r5 = (float) r5
            float r0 = r0 - r5
            int r5 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r5 >= 0) goto L42
            goto L43
        L37:
            float r0 = r4.mCoordinate
            int r5 = r5.left
            float r5 = (float) r5
            float r0 = r0 - r5
            int r5 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r5 >= 0) goto L42
            goto L43
        L42:
            r1 = 0
        L43:
            r2 = r1
        L44:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.image_crop.crop.Edge.isOutsideMargin(android.graphics.Rect, float):boolean");
    }

    public void offset(float f) {
        this.mCoordinate += f;
    }

    public float snapOffset(Rect rect) {
        int i;
        float f;
        float f2 = this.mCoordinate;
        int i2 = AnonymousClass1.f16400a[ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        f = f2;
                        return f - f2;
                    }
                    i = rect.bottom;
                } else {
                    i = rect.right;
                }
            } else {
                i = rect.top;
            }
        } else {
            i = rect.left;
        }
        f = i;
        return f - f2;
    }

    public float snapToRect(Rect rect) {
        float f = this.mCoordinate;
        int i = AnonymousClass1.f16400a[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.mCoordinate = rect.bottom;
                    }
                } else {
                    this.mCoordinate = rect.right;
                }
            } else {
                this.mCoordinate = rect.top;
            }
        } else {
            this.mCoordinate = rect.left;
        }
        return this.mCoordinate - f;
    }

    public void snapToView(View view) {
        int i = AnonymousClass1.f16400a[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.mCoordinate = view.getHeight();
                        return;
                    }
                    return;
                }
                this.mCoordinate = view.getWidth();
                return;
            }
            this.mCoordinate = 0.0f;
            return;
        }
        this.mCoordinate = 0.0f;
    }

    public boolean isNewRectangleOutOfBounds(Edge edge, Rect rect, float f) {
        float snapOffset = edge.snapOffset(rect);
        int i = AnonymousClass1.f16400a[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        Edge edge2 = LEFT;
                        if (edge.equals(edge2)) {
                            float f2 = rect.left;
                            float coordinate = RIGHT.getCoordinate() - snapOffset;
                            float coordinate2 = TOP.getCoordinate();
                            return isOutOfBounds(coordinate2, f2, a.f(f2, coordinate2, coordinate, f), coordinate, rect);
                        } else if (edge.equals(RIGHT)) {
                            float f3 = rect.right;
                            float coordinate3 = edge2.getCoordinate() - snapOffset;
                            float coordinate4 = TOP.getCoordinate();
                            return isOutOfBounds(coordinate4, coordinate3, a.f(coordinate3, coordinate4, f3, f), f3, rect);
                        }
                    }
                } else {
                    Edge edge3 = TOP;
                    if (edge.equals(edge3)) {
                        float f4 = rect.top;
                        float coordinate5 = BOTTOM.getCoordinate() - snapOffset;
                        float coordinate6 = LEFT.getCoordinate();
                        return isOutOfBounds(f4, coordinate6, coordinate5, a.e(coordinate6, f4, coordinate5, f), rect);
                    } else if (edge.equals(BOTTOM)) {
                        float f5 = rect.bottom;
                        float coordinate7 = edge3.getCoordinate() - snapOffset;
                        float coordinate8 = LEFT.getCoordinate();
                        return isOutOfBounds(coordinate7, coordinate8, f5, a.e(coordinate8, coordinate7, f5, f), rect);
                    }
                }
            } else {
                Edge edge4 = LEFT;
                if (edge.equals(edge4)) {
                    float f6 = rect.left;
                    float coordinate9 = RIGHT.getCoordinate() - snapOffset;
                    float coordinate10 = BOTTOM.getCoordinate();
                    return isOutOfBounds(a.d(f6, coordinate9, coordinate10, f), f6, coordinate10, coordinate9, rect);
                } else if (edge.equals(RIGHT)) {
                    float f7 = rect.right;
                    float coordinate11 = edge4.getCoordinate() - snapOffset;
                    float coordinate12 = BOTTOM.getCoordinate();
                    return isOutOfBounds(a.d(coordinate11, f7, coordinate12, f), coordinate11, coordinate12, f7, rect);
                }
            }
        } else {
            Edge edge5 = TOP;
            if (edge.equals(edge5)) {
                float f8 = rect.top;
                float coordinate13 = BOTTOM.getCoordinate() - snapOffset;
                float coordinate14 = RIGHT.getCoordinate();
                return isOutOfBounds(f8, a.c(f8, coordinate14, coordinate13, f), coordinate13, coordinate14, rect);
            } else if (edge.equals(BOTTOM)) {
                float f9 = rect.bottom;
                float coordinate15 = edge5.getCoordinate() - snapOffset;
                float coordinate16 = RIGHT.getCoordinate();
                return isOutOfBounds(coordinate15, a.c(coordinate15, coordinate16, f9, f), f9, coordinate16, rect);
            }
        }
        return true;
    }

    public void setCoordinate(float f) {
        this.mCoordinate = f;
    }

    public float getCoordinate() {
        return this.mCoordinate;
    }
}
