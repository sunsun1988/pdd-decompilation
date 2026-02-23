package com.xunmeng.pinduoduo.address.lbs;

import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class AddressSuggestion implements Serializable {
    private static final long serialVersionUID = -7901318309996001512L;
    private int code;
    private int count;
    private List<Poi> data;
    private String message;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AddressSuggestion)) {
            return false;
        }
        AddressSuggestion addressSuggestion = (AddressSuggestion) obj;
        if (this.code != addressSuggestion.code || this.count != addressSuggestion.count) {
            return false;
        }
        String str = this.message;
        if (str == null ? addressSuggestion.message != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, addressSuggestion.message)) {
            return false;
        }
        List<Poi> list = this.data;
        List<Poi> list2 = addressSuggestion.data;
        if (list != null) {
            return list.equals(list2);
        }
        return list2 == null;
    }

    public int hashCode() {
        int i;
        int i2 = this.code * 31;
        String str = this.message;
        int i3 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i4 = (((i2 + i) * 31) + this.count) * 31;
        List<Poi> list = this.data;
        if (list != null) {
            i3 = list.hashCode();
        }
        return i4 + i3;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public void setData(List<Poi> list) {
        this.data = list;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public int getCode() {
        return this.code;
    }

    public int getCount() {
        return this.count;
    }

    public List<Poi> getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }
}
