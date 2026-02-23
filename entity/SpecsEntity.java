package com.xunmeng.pinduoduo.entity;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SpecsEntity implements ISkuSpec {
    private String spec_key;
    private String spec_value;
    private transient int status;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SpecsEntity specsEntity = (SpecsEntity) obj;
        String str = this.spec_key;
        if (str == null ? specsEntity.spec_key != null : !l.R(str, specsEntity.spec_key)) {
            return false;
        }
        String str2 = this.spec_value;
        String str3 = specsEntity.spec_value;
        if (str2 != null) {
            return l.R(str2, str3);
        }
        return str3 == null;
    }

    public int hashCode() {
        int i;
        String str = this.spec_key;
        int i2 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.spec_value;
        if (str2 != null) {
            i2 = l.i(str2);
        }
        return i3 + i2;
    }

    public void setSpec_key(String str) {
        this.spec_key = str;
    }

    public void setSpec_value(String str) {
        this.spec_value = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    @Override // com.xunmeng.pinduoduo.entity.ISkuSpec
    public String getKey() {
        return this.spec_key;
    }

    public String getSpec_key() {
        return this.spec_key;
    }

    public String getSpec_value() {
        return this.spec_value;
    }

    public int getStatus() {
        return this.status;
    }

    @Override // com.xunmeng.pinduoduo.entity.ISkuSpec
    public String getValue() {
        return this.spec_value;
    }
}
