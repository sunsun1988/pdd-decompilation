package com.xunmeng.pinduoduo.image_crop.crop;

import android.graphics.Rect;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class f {
    private Edge e;
    private Edge f;
    private e g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void b(float f, float f2, float f3, Rect rect, float f4);

    private float h(float f, float f2) {
        float coordinate;
        float coordinate2;
        if (this.f == Edge.LEFT) {
            coordinate = f;
        } else {
            coordinate = Edge.LEFT.getCoordinate();
        }
        if (this.e == Edge.TOP) {
            coordinate2 = f2;
        } else {
            coordinate2 = Edge.TOP.getCoordinate();
        }
        if (this.f != Edge.RIGHT) {
            f = Edge.RIGHT.getCoordinate();
        }
        if (this.e != Edge.BOTTOM) {
            f2 = Edge.BOTTOM.getCoordinate();
        }
        return a.a(coordinate, coordinate2, f, f2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Edge edge, Edge edge2) {
        this.e = edge;
        this.f = edge2;
        this.g = new e(edge, edge2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(float f, float f2, Rect rect, float f3) {
        e c = c();
        Edge edge = c.f16401a;
        Edge edge2 = c.b;
        if (edge != null) {
            edge.adjustCoordinate(f, f2, rect, f3, 1.0f);
        }
        if (edge2 != null) {
            edge2.adjustCoordinate(f, f2, rect, f3, 1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e d(float f, float f2, float f3) {
        if (h(f, f2) > f3) {
            this.g.f16401a = this.f;
            this.g.b = this.e;
        } else {
            this.g.f16401a = this.e;
            this.g.b = this.f;
        }
        return this.g;
    }

    e c() {
        return this.g;
    }
}
