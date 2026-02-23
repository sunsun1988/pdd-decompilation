package com.xunmeng.pinduoduo.social.mall.entity;

import android.support.v4.util.j$$ExternalSynthetic0;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CommentUser {
    @SerializedName("avatar")
    private String avatar;
    @SerializedName("display_name")
    private String displayName;
    @SerializedName("id")
    public long id;
    @SerializedName("id_type")
    private int idType;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CommentUser commentUser = (CommentUser) obj;
        if (this.id != commentUser.id || this.idType != commentUser.idType || !j$$ExternalSynthetic0.m0(this.displayName, commentUser.displayName)) {
            return false;
        }
        return j$$ExternalSynthetic0.m0(this.avatar, commentUser.avatar);
    }

    public int hashCode() {
        int i;
        long j = this.id;
        int i2 = ((((int) (j ^ (j >>> 32))) * 31) + this.idType) * 31;
        String str = this.displayName;
        int i3 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i4 = (i2 + i) * 31;
        String str2 = this.avatar;
        if (str2 != null) {
            i3 = l.i(str2);
        }
        return i4 + i3;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setIdType(int i) {
        this.idType = i;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public long getId() {
        return this.id;
    }

    public int getIdType() {
        return this.idType;
    }
}
