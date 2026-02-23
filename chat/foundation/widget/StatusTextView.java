package com.xunmeng.pinduoduo.chat.foundation.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class StatusTextView extends TextView {

    /* renamed from: a  reason: collision with root package name */
    private int f11399a;
    private String b;
    private int c;
    private String d;
    private boolean e;

    public StatusTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    private void f() {
        setRead(this.e);
    }

    public void setRead(boolean z) {
        this.e = z;
        if (z) {
            setText(this.b);
            setTextColor(this.f11399a);
            return;
        }
        setText(this.d);
        setTextColor(this.c);
    }

    public StatusTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.cY);
        this.b = obtainStyledAttributes.getString(1);
        this.f11399a = obtainStyledAttributes.getColor(0, com.xunmeng.pinduoduo.aop_defensor.h.a("#9E9E9E"));
        this.d = obtainStyledAttributes.getString(3);
        this.c = obtainStyledAttributes.getColor(2, com.xunmeng.pinduoduo.aop_defensor.h.a("#E02E24"));
        obtainStyledAttributes.recycle();
        f();
    }

    public boolean getRead() {
        return this.e;
    }
}
