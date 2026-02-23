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
public class YearWheelView extends WheelView<Integer> {
    private int e;
    private int f;

    public YearWheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void b(int i, boolean z) {
        c(i, z, 0);
    }

    public void setSelectedYear(int i) {
        b(i, false);
    }

    private void A() {
        int i = this.f;
        int i2 = this.e;
        if (i < i2) {
            this.f = i2;
        }
    }

    private void B() {
        ArrayList arrayList = new ArrayList(1);
        for (int i = this.e; i <= this.f; i++) {
            arrayList.add(Integer.valueOf(i));
        }
        super.setData(arrayList);
    }

    private void C(int i, boolean z, int i2) {
        q(i - this.e, z, i2);
    }

    private boolean E(int i) {
        int i2 = this.f;
        if (i > i2 && i2 > 0) {
            return true;
        }
        return false;
    }

    private boolean F(int i) {
        int i2 = this.e;
        if (i < i2 && i2 > 0) {
            return true;
        }
        return false;
    }

    public void a(int i, int i2) {
        this.e = i;
        this.f = i2;
        A();
        B();
    }

    public void c(int i, boolean z, int i2) {
        if (i >= this.e && i <= this.f) {
            if (E(i)) {
                i = this.f;
            } else if (F(i)) {
                i = this.e;
            }
            C(i, z, i2);
        }
    }

    @Override // com.xunmeng.pinduoduo.widget.picker.wheel.WheelView
    public void setData(List<Integer> list) {
        throw new UnsupportedOperationException("You can not invoke setData method in " + YearWheelView.class.getSimpleName() + ".");
    }

    public void setMaxYear(int i) {
        this.f = i;
        D(p.b(getSelectedItemData()));
    }

    public void setMinYear(int i) {
        this.e = i;
        D(p.b(getSelectedItemData()));
    }

    public YearWheelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.dC);
        this.e = obtainStyledAttributes.getInt(2, 1900);
        this.f = obtainStyledAttributes.getInt(0, 2100);
        int i2 = obtainStyledAttributes.getInt(1, Calendar.getInstance().get(1));
        obtainStyledAttributes.recycle();
        B();
        setSelectedYear(i2);
    }

    private void D(int i) {
        if (E(i)) {
            setSelectedYear(this.f);
        } else if (F(i)) {
            setSelectedYear(this.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.picker.wheel.WheelView
    /* renamed from: d */
    public void g(Integer num, int i) {
        D(p.b(num));
    }

    public int getSelectedYear() {
        if (getSelectedItemData() == null) {
            return this.e;
        }
        return p.b(getSelectedItemData());
    }
}
