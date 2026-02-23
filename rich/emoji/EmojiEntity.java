package com.xunmeng.pinduoduo.rich.emoji;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.tencent.mars.xlog.PLog;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class EmojiEntity implements Serializable {
    @SerializedName("default")
    public DefaultEmoji defaultEmoji;
    public String type;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class DefaultEmoji implements Serializable {
        List<Emoji> emojis;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class Emoji implements Serializable {
        private static final String TAG = "Emoji";
        public String desc;
        @SerializedName("forbidden_input")
        public int forbiddenInput;
        public String id;
        public String path;
        public String res;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Emoji emoji = (Emoji) obj;
            return com.xunmeng.pinduoduo.basekit.util.q.a(Integer.valueOf(this.forbiddenInput), Integer.valueOf(emoji.forbiddenInput)) && com.xunmeng.pinduoduo.basekit.util.q.a(this.id, emoji.id) && com.xunmeng.pinduoduo.basekit.util.q.a(this.desc, emoji.desc) && com.xunmeng.pinduoduo.basekit.util.q.a(this.res, emoji.res);
        }

        public int hashCode() {
            return com.xunmeng.pinduoduo.basekit.util.q.c(this.id, this.desc, this.res, Integer.valueOf(this.forbiddenInput));
        }

        public String toString() {
            return "Emoji{id='" + this.id + "', desc='" + this.desc + "', res='" + this.res + "', path='" + this.path + "', forbiddenInput=" + this.forbiddenInput + '}';
        }

        public boolean valid() {
            if (TextUtils.isEmpty(this.desc)) {
                PLog.logI(TAG, "check emoji valid des is " + this.desc, "0");
                return false;
            } else if (TextUtils.isEmpty(this.path)) {
                PLog.logI(TAG, "check emoji path is " + this.path, "0");
                return false;
            } else {
                return true;
            }
        }

        public Emoji(String str, String str2, String str3, String str4, int i) {
            this.id = str;
            this.desc = str2;
            this.res = str3;
            this.path = str4;
            this.forbiddenInput = i;
        }
    }

    public List<Emoji> getEmojiData() {
        DefaultEmoji defaultEmoji = this.defaultEmoji;
        if (defaultEmoji == null) {
            return null;
        }
        return defaultEmoji.emojis;
    }
}
