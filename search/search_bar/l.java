package com.xunmeng.pinduoduo.search.search_bar;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class l {
    private CharSequence i;
    private CharSequence j;
    private int k;

    public static boolean g(int i) {
        if (i != 4 && i != 8) {
            return false;
        }
        return true;
    }

    public static boolean h(int i) {
        if (i == 2) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CharSequence charSequence = this.i;
        CharSequence charSequence2 = ((l) obj).i;
        if (charSequence != null) {
            return charSequence.equals(charSequence2);
        }
        return charSequence2 == null;
    }

    public static boolean f(int i) {
        if ((i & 48) != 0) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (!TextUtils.isEmpty(this.i) && !TextUtils.isEmpty(this.j)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        CharSequence charSequence = this.i;
        if (charSequence != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.q(charSequence);
        }
        return 0;
    }

    public l(CharSequence charSequence, CharSequence charSequence2, int i) {
        this.i = charSequence;
        this.j = charSequence2;
        this.k = i;
    }

    public void d(int i) {
        this.k = i;
    }

    public l(CharSequence charSequence, int i) {
        this(charSequence, charSequence, i);
    }

    public CharSequence a() {
        return this.i;
    }

    public CharSequence b() {
        return this.j;
    }

    public int c() {
        return this.k;
    }
}
