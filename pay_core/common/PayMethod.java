package com.xunmeng.pinduoduo.pay_core.common;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PayMethod implements Serializable, Comparable<PayMethod> {
    public String hint;
    public String method;
    public int priority;
    public int type;
    public boolean isSelected = false;
    public boolean isRecommended = false;
    public boolean isBanned = false;
    public boolean isFolded = false;
    public boolean isHidden = false;
    public Map<String, Object> extra = new HashMap();

    public static boolean isAlternativeType(int i, int i2) {
        if (i == i2) {
            return true;
        }
        List asList = Arrays.asList(1, 5, 8);
        return asList.contains(Integer.valueOf(i)) && asList.contains(Integer.valueOf(i2));
    }

    private void setFlags(int... iArr) {
        if (iArr != null && iArr.length > 0) {
            int length = iArr.length;
            for (int i = 0; i < length; i++) {
                int b = l.b(iArr, i);
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                this.isHidden = true;
                            }
                        } else {
                            this.isFolded = true;
                        }
                    } else {
                        this.isRecommended = true;
                    }
                } else {
                    this.isSelected = true;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(PayMethod payMethod) {
        if (payMethod == null) {
            return 1;
        }
        return payMethod.priority - this.priority;
    }

    public boolean equals(Object obj) {
        if (this != obj && (!(obj instanceof PayMethod) || this.type != ((PayMethod) obj).type)) {
            return false;
        }
        return true;
    }

    public <T> T getExtra(String str) {
        Map<String, Object> map = this.extra;
        if (map == null) {
            return null;
        }
        return (T) l.h(map, str);
    }

    public int hashCode() {
        int i;
        int i2 = this.type * 31;
        String str = this.method;
        int i3 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i4 = (i2 + i) * 31;
        String str2 = this.hint;
        if (str2 != null) {
            i3 = l.i(str2);
        }
        return ((((((i4 + i3) * 31) + (this.isRecommended ? 1 : 0)) * 31) + (this.isSelected ? 1 : 0)) * 31) + this.priority;
    }

    public void putExtra(String str, Object obj) {
        l.I(this.extra, str, obj);
    }

    public String toString() {
        return this.method + " (" + this.type + ")";
    }

    public PayMethod() {
    }

    public PayMethod(int i, String str, String str2, int i2, int... iArr) {
        this.type = i;
        this.method = str;
        this.hint = str2;
        this.priority = i2;
        setFlags(iArr);
    }
}
