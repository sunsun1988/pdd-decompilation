package com.xunmeng.pinduoduo.app_subjects.tabs;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SubOpt {
    public String image_url;
    public String opt_id;
    public String opt_name;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SubOpt subOpt = (SubOpt) obj;
        String str = this.opt_id;
        if (str == null ? subOpt.opt_id != null : !l.R(str, subOpt.opt_id)) {
            return false;
        }
        String str2 = this.opt_name;
        if (str2 == null ? subOpt.opt_name != null : !l.R(str2, subOpt.opt_name)) {
            return false;
        }
        String str3 = this.image_url;
        String str4 = subOpt.image_url;
        if (str3 != null) {
            return l.R(str3, str4);
        }
        return str4 == null;
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.opt_id;
        int i3 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i4 = i * 31;
        String str2 = this.opt_name;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        String str3 = this.image_url;
        if (str3 != null) {
            i3 = l.i(str3);
        }
        return i5 + i3;
    }
}
