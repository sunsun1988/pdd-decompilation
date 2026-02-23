package com.xunmeng.pinduoduo.widget.picker.extension;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.a;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.widget.picker.wheel.WheelView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MonthWheelView extends WheelView<Integer> {
    private int A;
    private int B;
    private int C;
    private int D;
    private int f;

    public MonthWheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void c(int i, boolean z) {
        d(i, z, 0);
    }

    public void d(int i, boolean z, int i2) {
        if (i >= 1 && i <= 12) {
            if (K(i)) {
                i = this.C;
            } else if (L(i)) {
                i = this.D;
            }
            I(i, z, i2);
        }
    }

    public void setSelectedMonth(int i) {
        c(i, false);
    }

    private void E() {
        ArrayList arrayList = new ArrayList(1);
        for (int i = 1; i <= 12; i++) {
            arrayList.add(Integer.valueOf(i));
        }
        super.setData(arrayList);
    }

    private void F() {
        ArrayList arrayList = new ArrayList(1);
        for (int i = this.D; i <= 12; i++) {
            arrayList.add(Integer.valueOf(i));
        }
        super.setData(arrayList);
    }

    private void G() {
        ArrayList arrayList = new ArrayList(1);
        for (int i = 1; i <= this.C; i++) {
            arrayList.add(Integer.valueOf(i));
        }
        super.setData(arrayList);
    }

    private void H() {
        ArrayList arrayList = new ArrayList(1);
        for (int i = this.D; i <= this.C; i++) {
            arrayList.add(Integer.valueOf(i));
        }
        super.setData(arrayList);
    }

    private void J(int i) {
        if (this.A == this.B) {
            H();
        } else if (M()) {
            G();
        } else if (N()) {
            F();
        } else {
            E();
        }
        if (K(i)) {
            setSelectedMonth(this.C);
        } else if (L(i)) {
            setSelectedMonth(this.D);
        }
    }

    private boolean M() {
        int i = this.A;
        if ((i > 0 && this.f == i) || (this.f < 0 && i < 0 && this.B < 0)) {
            return true;
        }
        return false;
    }

    private boolean N() {
        int i = this.f;
        int i2 = this.B;
        if ((i == i2 && i2 > 0) || (i < 0 && this.A < 0 && i2 < 0)) {
            return true;
        }
        return false;
    }

    public void a(int i, int i2) {
        this.A = i;
        this.C = i2;
        J(p.b(getSelectedItemData()));
    }

    public void b(int i, int i2) {
        this.B = i;
        this.D = i2;
        J(p.b(getSelectedItemData()));
    }

    public void setCurrentSelectedYear(int i) {
        this.f = i;
        J(p.b(getSelectedItemData()));
    }

    @Override // com.xunmeng.pinduoduo.widget.picker.wheel.WheelView
    public void setData(List<Integer> list) {
        throw new UnsupportedOperationException("You can not invoke setData method in " + MonthWheelView.class.getSimpleName() + ".");
    }

    public void setMaxMonth(int i) {
        this.C = i;
        J(p.b(getSelectedItemData()));
    }

    public void setMinMonth(int i) {
        this.D = i;
        J(p.b(getSelectedItemData()));
    }

    public MonthWheelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = -1;
        this.A = -1;
        this.B = -1;
        this.C = -1;
        this.D = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.bJ);
        int i2 = obtainStyledAttributes.getInt(0, Calendar.getInstance().get(2) + 1);
        obtainStyledAttributes.recycle();
        E();
        setSelectedMonth(i2);
    }

    private void I(int i, boolean z, int i2) {
        int i3;
        if (N()) {
            i3 = this.D;
        } else {
            i3 = 1;
        }
        q(i - i3, z, i2);
    }

    private boolean K(int i) {
        int i2;
        if (M() && i > (i2 = this.C) && i2 > 0) {
            return true;
        }
        return false;
    }

    private boolean L(int i) {
        int i2;
        if (N() && i < (i2 = this.D) && i2 > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.picker.wheel.WheelView
    /* renamed from: e */
    public void g(Integer num, int i) {
        J(p.b(num));
    }

    public int getSelectedMonth() {
        return p.b(getSelectedItemData());
    }

    public int getCurrentSelectedYear() {
        return this.f;
    }
}
