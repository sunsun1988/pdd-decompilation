package com.xunmeng.pinduoduo.effect.effect_ui.font;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    int f14453a;
    int b;
    Bitmap c;
    Resources d;
    private ArrayList<Integer> j = new ArrayList<>();
    private ArrayList<Integer> k = new ArrayList<>();
    private Rect l;

    public e e(int i, int i2) {
        this.j.add(Integer.valueOf(i));
        this.j.add(Integer.valueOf(i + i2));
        return this;
    }

    public e f(int i, int i2) {
        this.k.add(Integer.valueOf(i));
        this.k.add(Integer.valueOf(i + i2));
        return this;
    }

    public byte[] g() {
        if (l.v(this.j) == 0) {
            this.j.add(0);
            this.j.add(Integer.valueOf(this.f14453a));
        }
        if (l.v(this.k) == 0) {
            this.k.add(0);
            this.k.add(Integer.valueOf(this.b));
        }
        ByteBuffer order = ByteBuffer.allocate((l.v(this.j) + 8 + l.v(this.k) + 9) * 4).order(ByteOrder.nativeOrder());
        order.put((byte) 1);
        order.put((byte) l.v(this.j));
        order.put((byte) l.v(this.k));
        order.put((byte) 9);
        order.putInt(0);
        order.putInt(0);
        Rect rect = this.l;
        if (rect != null) {
            order.putInt(rect.left);
            order.putInt(this.l.right);
            order.putInt(this.l.top);
            order.putInt(this.l.bottom);
        } else {
            order.putInt(0);
            order.putInt(0);
            order.putInt(0);
            order.putInt(0);
        }
        order.putInt(0);
        Iterator W = l.W(this.j);
        while (W.hasNext()) {
            order.putInt(p.b((Integer) W.next()));
        }
        Iterator W2 = l.W(this.k);
        while (W2.hasNext()) {
            order.putInt(p.b((Integer) W2.next()));
        }
        for (int i = 0; i < 9; i++) {
            order.putInt(1);
        }
        return order.array();
    }

    public e(Resources resources, Bitmap bitmap) {
        this.f14453a = bitmap.getWidth();
        this.b = bitmap.getHeight();
        this.c = bitmap;
        this.d = resources;
    }

    public NinePatch h() {
        byte[] g = g();
        if (this.c == null) {
            return null;
        }
        return new NinePatch(this.c, g, null);
    }

    public NinePatchDrawable i() {
        NinePatch h = h();
        if (h != null) {
            return new NinePatchDrawable(this.d, h);
        }
        return null;
    }
}
