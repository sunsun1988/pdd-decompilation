package com.xunmeng.pinduoduo.timeline.extension.friends;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TimelineFriend implements Serializable, Comparable<TimelineFriend> {
    public static final String UNMATCHED_FAKE_SCID = "unmatched";
    protected String avatar;
    @SerializedName("display_name")
    protected String displayName;
    @SerializedName("display_name_pinyin")
    protected List<PinyinEntity> displayNamePinyin;
    private boolean friend;
    protected int gender;
    protected String nickname;
    @SerializedName("nickname_pinyin")
    protected List<PinyinEntity> nicknamePinyin;
    protected String scid;
    @SerializedName("user_tag")
    private String userTag;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class PinyinEntity implements Serializable {
        @SerializedName(alternate = {"is_chinese"}, value = "isChinese")
        private boolean isChinese;
        private String originText;
        @SerializedName("pinyin")
        private List<String> pinyin;

        public List<String> getPinyin() {
            if (this.pinyin == null) {
                this.pinyin = new ArrayList(0);
            }
            return this.pinyin;
        }

        public String toString() {
            return "PinyinEntity{isChinese=" + this.isChinese + ", pinyin=" + this.pinyin + ", originText='" + this.originText + "'}";
        }

        public void setChinese(boolean z) {
            this.isChinese = z;
        }

        public void setOriginText(String str) {
            this.originText = str;
        }

        public void setPinyin(List<String> list) {
            this.pinyin = list;
        }

        public String getOriginText() {
            return this.originText;
        }

        public boolean isChinese() {
            return this.isChinese;
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(TimelineFriend timelineFriend) {
        if (timelineFriend == null) {
            return 1;
        }
        if (TextUtils.equals(this.scid, timelineFriend.scid)) {
            return 0;
        }
        String str = this.scid;
        if (str == null) {
            return -1;
        }
        String str2 = timelineFriend.scid;
        if (str2 == null) {
            return 1;
        }
        return str.compareTo(str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimelineFriend)) {
            return false;
        }
        String str = this.scid;
        String str2 = ((TimelineFriend) obj).scid;
        if (str != null) {
            return l.R(str, str2);
        }
        return str2 == null;
    }

    public List<PinyinEntity> getDisplayNamePinyin() {
        if (this.displayNamePinyin == null) {
            this.displayNamePinyin = new ArrayList(0);
        }
        return this.displayNamePinyin;
    }

    public List<PinyinEntity> getNicknamePinyin() {
        if (this.nicknamePinyin == null) {
            this.nicknamePinyin = new ArrayList(0);
        }
        return this.nicknamePinyin;
    }

    public int hashCode() {
        String str = this.scid;
        if (str != null) {
            return l.i(str);
        }
        return 0;
    }

    public boolean isUnmatched() {
        return TextUtils.equals(UNMATCHED_FAKE_SCID, this.scid);
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setDisplayNamePinyin(List<PinyinEntity> list) {
        this.displayNamePinyin = list;
    }

    public void setFriend(boolean z) {
        this.friend = z;
    }

    public void setGender(int i) {
        this.gender = i;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setNicknamePinyin(List<PinyinEntity> list) {
        this.nicknamePinyin = list;
    }

    public void setScid(String str) {
        this.scid = str;
    }

    public void setUserTag(String str) {
        this.userTag = str;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public int getGender() {
        return this.gender;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getScid() {
        return this.scid;
    }

    public String getUserTag() {
        return this.userTag;
    }

    public boolean isFriend() {
        return this.friend;
    }
}
