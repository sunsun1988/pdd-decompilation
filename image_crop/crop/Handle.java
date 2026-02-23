package com.xunmeng.pinduoduo.image_crop.crop;

import android.graphics.Rect;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum TOP_LEFT uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: Pdd */
/* loaded from: classes4.dex */
public final class Handle {
    private static final /* synthetic */ Handle[] $VALUES;
    public static final Handle BOTTOM;
    public static final Handle BOTTOM_LEFT;
    public static final Handle BOTTOM_RIGHT;
    public static final Handle CENTER;
    public static final Handle LEFT;
    public static final Handle RIGHT;
    public static final Handle TOP;
    public static final Handle TOP_LEFT;
    public static final Handle TOP_RIGHT;
    private f mHelper;

    static {
        final Edge edge = Edge.TOP;
        final Edge edge2 = Edge.LEFT;
        Handle handle = new Handle("TOP_LEFT", 0, new f(edge, edge2) { // from class: com.xunmeng.pinduoduo.image_crop.crop.c
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.xunmeng.pinduoduo.image_crop.crop.f
            public void b(float f, float f2, float f3, Rect rect, float f4) {
                e d = d(f, f2, f3);
                Edge edge3 = d.f16401a;
                Edge edge4 = d.b;
                edge3.adjustCoordinate(f, f2, rect, f4, f3);
                edge4.adjustCoordinate(f3);
                if (edge4.isOutsideMargin(rect, f4)) {
                    edge4.snapToRect(rect);
                    edge3.adjustCoordinate(f3);
                }
            }
        });
        TOP_LEFT = handle;
        final Edge edge3 = Edge.TOP;
        final Edge edge4 = Edge.RIGHT;
        Handle handle2 = new Handle("TOP_RIGHT", 1, new f(edge3, edge4) { // from class: com.xunmeng.pinduoduo.image_crop.crop.c
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.xunmeng.pinduoduo.image_crop.crop.f
            public void b(float f, float f2, float f3, Rect rect, float f4) {
                e d = d(f, f2, f3);
                Edge edge32 = d.f16401a;
                Edge edge42 = d.b;
                edge32.adjustCoordinate(f, f2, rect, f4, f3);
                edge42.adjustCoordinate(f3);
                if (edge42.isOutsideMargin(rect, f4)) {
                    edge42.snapToRect(rect);
                    edge32.adjustCoordinate(f3);
                }
            }
        });
        TOP_RIGHT = handle2;
        final Edge edge5 = Edge.BOTTOM;
        final Edge edge6 = Edge.LEFT;
        Handle handle3 = new Handle("BOTTOM_LEFT", 2, new f(edge5, edge6) { // from class: com.xunmeng.pinduoduo.image_crop.crop.c
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.xunmeng.pinduoduo.image_crop.crop.f
            public void b(float f, float f2, float f3, Rect rect, float f4) {
                e d = d(f, f2, f3);
                Edge edge32 = d.f16401a;
                Edge edge42 = d.b;
                edge32.adjustCoordinate(f, f2, rect, f4, f3);
                edge42.adjustCoordinate(f3);
                if (edge42.isOutsideMargin(rect, f4)) {
                    edge42.snapToRect(rect);
                    edge32.adjustCoordinate(f3);
                }
            }
        });
        BOTTOM_LEFT = handle3;
        final Edge edge7 = Edge.BOTTOM;
        final Edge edge8 = Edge.RIGHT;
        Handle handle4 = new Handle("BOTTOM_RIGHT", 3, new f(edge7, edge8) { // from class: com.xunmeng.pinduoduo.image_crop.crop.c
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.xunmeng.pinduoduo.image_crop.crop.f
            public void b(float f, float f2, float f3, Rect rect, float f4) {
                e d = d(f, f2, f3);
                Edge edge32 = d.f16401a;
                Edge edge42 = d.b;
                edge32.adjustCoordinate(f, f2, rect, f4, f3);
                edge42.adjustCoordinate(f3);
                if (edge42.isOutsideMargin(rect, f4)) {
                    edge42.snapToRect(rect);
                    edge32.adjustCoordinate(f3);
                }
            }
        });
        BOTTOM_RIGHT = handle4;
        final Edge edge9 = Edge.LEFT;
        Handle handle5 = new Handle("LEFT", 4, new f(edge9) { // from class: com.xunmeng.pinduoduo.image_crop.crop.k
            private Edge e;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(null, edge9);
                this.e = edge9;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.xunmeng.pinduoduo.image_crop.crop.f
            public void b(float f, float f2, float f3, Rect rect, float f4) {
                this.e.adjustCoordinate(f, f2, rect, f4, f3);
                float coordinate = Edge.LEFT.getCoordinate();
                float coordinate2 = Edge.TOP.getCoordinate();
                float coordinate3 = Edge.RIGHT.getCoordinate();
                float coordinate4 = Edge.BOTTOM.getCoordinate();
                float h = (a.h(coordinate, coordinate3, f3) - (coordinate4 - coordinate2)) / 2.0f;
                Edge.TOP.setCoordinate(coordinate2 - h);
                Edge.BOTTOM.setCoordinate(coordinate4 + h);
                if (Edge.TOP.isOutsideMargin(rect, f4) && !this.e.isNewRectangleOutOfBounds(Edge.TOP, rect, f3)) {
                    Edge.BOTTOM.offset(-Edge.TOP.snapToRect(rect));
                    this.e.adjustCoordinate(f3);
                }
                if (Edge.BOTTOM.isOutsideMargin(rect, f4) && !this.e.isNewRectangleOutOfBounds(Edge.BOTTOM, rect, f3)) {
                    Edge.TOP.offset(-Edge.BOTTOM.snapToRect(rect));
                    this.e.adjustCoordinate(f3);
                }
            }
        });
        LEFT = handle5;
        final Edge edge10 = Edge.TOP;
        Handle handle6 = new Handle("TOP", 5, new f(edge10) { // from class: com.xunmeng.pinduoduo.image_crop.crop.h
            private Edge e;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(edge10, null);
                this.e = edge10;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.xunmeng.pinduoduo.image_crop.crop.f
            public void b(float f, float f2, float f3, Rect rect, float f4) {
                this.e.adjustCoordinate(f, f2, rect, f4, f3);
                float coordinate = Edge.LEFT.getCoordinate();
                float coordinate2 = Edge.TOP.getCoordinate();
                float coordinate3 = Edge.RIGHT.getCoordinate();
                float g = (a.g(coordinate2, Edge.BOTTOM.getCoordinate(), f3) - (coordinate3 - coordinate)) / 2.0f;
                Edge.LEFT.setCoordinate(coordinate - g);
                Edge.RIGHT.setCoordinate(coordinate3 + g);
                if (Edge.LEFT.isOutsideMargin(rect, f4) && !this.e.isNewRectangleOutOfBounds(Edge.LEFT, rect, f3)) {
                    Edge.RIGHT.offset(-Edge.LEFT.snapToRect(rect));
                    this.e.adjustCoordinate(f3);
                }
                if (Edge.RIGHT.isOutsideMargin(rect, f4) && !this.e.isNewRectangleOutOfBounds(Edge.RIGHT, rect, f3)) {
                    Edge.LEFT.offset(-Edge.RIGHT.snapToRect(rect));
                    this.e.adjustCoordinate(f3);
                }
            }
        });
        TOP = handle6;
        final Edge edge11 = Edge.RIGHT;
        Handle handle7 = new Handle("RIGHT", 6, new f(edge11) { // from class: com.xunmeng.pinduoduo.image_crop.crop.k
            private Edge e;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(null, edge11);
                this.e = edge11;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.xunmeng.pinduoduo.image_crop.crop.f
            public void b(float f, float f2, float f3, Rect rect, float f4) {
                this.e.adjustCoordinate(f, f2, rect, f4, f3);
                float coordinate = Edge.LEFT.getCoordinate();
                float coordinate2 = Edge.TOP.getCoordinate();
                float coordinate3 = Edge.RIGHT.getCoordinate();
                float coordinate4 = Edge.BOTTOM.getCoordinate();
                float h = (a.h(coordinate, coordinate3, f3) - (coordinate4 - coordinate2)) / 2.0f;
                Edge.TOP.setCoordinate(coordinate2 - h);
                Edge.BOTTOM.setCoordinate(coordinate4 + h);
                if (Edge.TOP.isOutsideMargin(rect, f4) && !this.e.isNewRectangleOutOfBounds(Edge.TOP, rect, f3)) {
                    Edge.BOTTOM.offset(-Edge.TOP.snapToRect(rect));
                    this.e.adjustCoordinate(f3);
                }
                if (Edge.BOTTOM.isOutsideMargin(rect, f4) && !this.e.isNewRectangleOutOfBounds(Edge.BOTTOM, rect, f3)) {
                    Edge.TOP.offset(-Edge.BOTTOM.snapToRect(rect));
                    this.e.adjustCoordinate(f3);
                }
            }
        });
        RIGHT = handle7;
        final Edge edge12 = Edge.BOTTOM;
        Handle handle8 = new Handle("BOTTOM", 7, new f(edge12) { // from class: com.xunmeng.pinduoduo.image_crop.crop.h
            private Edge e;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(edge12, null);
                this.e = edge12;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.xunmeng.pinduoduo.image_crop.crop.f
            public void b(float f, float f2, float f3, Rect rect, float f4) {
                this.e.adjustCoordinate(f, f2, rect, f4, f3);
                float coordinate = Edge.LEFT.getCoordinate();
                float coordinate2 = Edge.TOP.getCoordinate();
                float coordinate3 = Edge.RIGHT.getCoordinate();
                float g = (a.g(coordinate2, Edge.BOTTOM.getCoordinate(), f3) - (coordinate3 - coordinate)) / 2.0f;
                Edge.LEFT.setCoordinate(coordinate - g);
                Edge.RIGHT.setCoordinate(coordinate3 + g);
                if (Edge.LEFT.isOutsideMargin(rect, f4) && !this.e.isNewRectangleOutOfBounds(Edge.LEFT, rect, f3)) {
                    Edge.RIGHT.offset(-Edge.LEFT.snapToRect(rect));
                    this.e.adjustCoordinate(f3);
                }
                if (Edge.RIGHT.isOutsideMargin(rect, f4) && !this.e.isNewRectangleOutOfBounds(Edge.RIGHT, rect, f3)) {
                    Edge.LEFT.offset(-Edge.RIGHT.snapToRect(rect));
                    this.e.adjustCoordinate(f3);
                }
            }
        });
        BOTTOM = handle8;
        Handle handle9 = new Handle("CENTER", 8, new f() { // from class: com.xunmeng.pinduoduo.image_crop.crop.b
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.xunmeng.pinduoduo.image_crop.crop.f
            public void a(float f, float f2, Rect rect, float f3) {
                float coordinate = Edge.LEFT.getCoordinate();
                float coordinate2 = Edge.TOP.getCoordinate();
                float coordinate3 = f - ((coordinate + Edge.RIGHT.getCoordinate()) / 2.0f);
                float coordinate4 = f2 - ((coordinate2 + Edge.BOTTOM.getCoordinate()) / 2.0f);
                Edge.LEFT.offset(coordinate3);
                Edge.TOP.offset(coordinate4);
                Edge.RIGHT.offset(coordinate3);
                Edge.BOTTOM.offset(coordinate4);
                if (Edge.LEFT.isOutsideMargin(rect, f3)) {
                    Edge.RIGHT.offset(Edge.LEFT.snapToRect(rect));
                } else if (Edge.RIGHT.isOutsideMargin(rect, f3)) {
                    Edge.LEFT.offset(Edge.RIGHT.snapToRect(rect));
                }
                if (Edge.TOP.isOutsideMargin(rect, f3)) {
                    Edge.BOTTOM.offset(Edge.TOP.snapToRect(rect));
                } else if (Edge.BOTTOM.isOutsideMargin(rect, f3)) {
                    Edge.TOP.offset(Edge.BOTTOM.snapToRect(rect));
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.xunmeng.pinduoduo.image_crop.crop.f
            public void b(float f, float f2, float f3, Rect rect, float f4) {
                a(f, f2, rect, f4);
            }
        });
        CENTER = handle9;
        $VALUES = new Handle[]{handle, handle2, handle3, handle4, handle5, handle6, handle7, handle8, handle9};
    }

    public static Handle valueOf(String str) {
        return (Handle) Enum.valueOf(Handle.class, str);
    }

    public static Handle[] values() {
        return (Handle[]) $VALUES.clone();
    }

    public void updateCropWindow(float f, float f2, float f3, Rect rect, float f4) {
        this.mHelper.b(f, f2, f3, rect, f4);
    }

    public void updateCropWindow(float f, float f2, Rect rect, float f3) {
        this.mHelper.a(f, f2, rect, f3);
    }

    private Handle(String str, int i, f fVar) {
        this.mHelper = fVar;
    }
}
