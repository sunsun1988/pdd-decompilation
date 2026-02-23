package com.xunmeng.pinduoduo.social.common.badge;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class Remind extends ComHint {
    @SerializedName("entrance_remind_icon")
    private String entryRemindIcon;
    @SerializedName("type")
    private int type;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.user != null && this.user.equals(((Remind) obj).user);
    }

    public String toString() {
        return "Remind{, type=" + this.type + ", entryRemindIcon=" + this.entryRemindIcon + ", userBrief=" + this.user + '}';
    }

    public void setEntryRemindIcon(String str) {
        this.entryRemindIcon = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getEntryRemindIcon() {
        return this.entryRemindIcon;
    }

    public int getType() {
        return this.type;
    }
}
