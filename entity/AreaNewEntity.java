package com.xunmeng.pinduoduo.entity;

import android.text.TextUtils;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class AreaNewEntity {
    private List<AreaNewEntity> children;
    private AreaNewEntity hideCityEntity;
    private String id;
    private int is_hide;
    private String region_name;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AreaNewEntity)) {
            return false;
        }
        AreaNewEntity areaNewEntity = (AreaNewEntity) obj;
        String str = this.id;
        if (str == null ? areaNewEntity.id != null : !l.R(str, areaNewEntity.id)) {
            return false;
        }
        String str2 = this.region_name;
        if (str2 == null ? areaNewEntity.region_name != null : !l.R(str2, areaNewEntity.region_name)) {
            return false;
        }
        List<AreaNewEntity> list = this.children;
        List<AreaNewEntity> list2 = areaNewEntity.children;
        if (list != null) {
            return list.equals(list2);
        }
        return list2 == null;
    }

    public List<AreaNewEntity> getChildren() {
        if (this.children == null) {
            this.children = new ArrayList();
        }
        return this.children;
    }

    public String getId() {
        if (TextUtils.isEmpty(this.id)) {
            return a.d;
        }
        return this.id;
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.id;
        int i3 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i4 = i * 31;
        String str2 = this.region_name;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        List<AreaNewEntity> list = this.children;
        if (list != null) {
            i3 = list.hashCode();
        }
        return i5 + i3;
    }

    public String toString() {
        return "AreaNewEntity{id='" + this.id + "', region_name='" + this.region_name + "', children=" + this.children + '}';
    }

    public AreaNewEntity() {
        this.id = a.d;
        this.region_name = a.d;
    }

    public AreaNewEntity(String str, String str2, List<AreaNewEntity> list) {
        this.id = a.d;
        this.region_name = a.d;
        this.id = str;
        this.region_name = str2;
        this.children = list;
    }

    public boolean isDistrictCity() {
        if (!l.R(getId(), "2") && !l.R(getId(), "25") && !l.R(getId(), "27") && !l.R(getId(), "32")) {
            return false;
        }
        return true;
    }

    public void setChildren(List<AreaNewEntity> list) {
        this.children = list;
    }

    public void setHideCityEntity(AreaNewEntity areaNewEntity) {
        this.hideCityEntity = areaNewEntity;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setIs_hide(int i) {
        this.is_hide = i;
    }

    public void setRegion_name(String str) {
        this.region_name = str;
    }

    public AreaNewEntity getHideCityEntity() {
        return this.hideCityEntity;
    }

    public int getIs_hide() {
        return this.is_hide;
    }

    public String getRegion_name() {
        return this.region_name;
    }
}
