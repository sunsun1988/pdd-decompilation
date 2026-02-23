package com.xunmeng.pinduoduo.arch.config.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.e.d;
import com.xunmeng.pinduoduo.arch.foundation.a.e;
import java.io.Serializable;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class LocalConfigVer implements Serializable {
    @SerializedName("cv")
    public String cv;
    @SerializedName("cvv")
    public String cvv;
    @SerializedName("md5")
    public String md5;
    private transient e<d> parser = null;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LocalConfigVer localConfigVer = (LocalConfigVer) obj;
        return l.R(this.cv, localConfigVer.cv) && l.R(this.cvv, localConfigVer.cvv);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.cv, this.cvv});
    }

    public static LocalConfigVer empty() {
        return new LocalConfigVer(com.pushsdk.a.d, com.pushsdk.a.d);
    }

    public e<d> getParser() {
        if (this.parser == null) {
            this.parser = com.xunmeng.pinduoduo.arch.foundation.b.a.b(new e<d>() { // from class: com.xunmeng.pinduoduo.arch.config.bean.LocalConfigVer.1
                @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
                /* renamed from: b */
                public d get() {
                    if (TextUtils.isEmpty(LocalConfigVer.this.cv)) {
                        return d.a();
                    }
                    return new d(LocalConfigVer.this.cv);
                }
            });
        }
        return this.parser;
    }

    public String toString() {
        return "LocalConfigVer{cv='" + this.cv + "', cvv=" + this.cvv + '}';
    }

    public LocalConfigVer(String str, String str2) {
        this.cv = str;
        this.cvv = str2;
    }

    public boolean isValid() {
        if (getParser() != null && getParser().get() != null && getParser().get().b()) {
            return true;
        }
        return false;
    }
}
