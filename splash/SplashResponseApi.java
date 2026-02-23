package com.xunmeng.pinduoduo.splash;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SplashResponseApi implements Serializable {
    private static final long serialVersionUID = -8140251724158683744L;
    @SerializedName("freq_rule")
    public FreqRule freqRule;
    public List<SplashConfig> splash_list;
    public long valid_splash_id;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class FreqRule implements Serializable {
        @SerializedName("display_time")
        public int displayTime;
        @SerializedName("period_length")
        public int periodLength;

        public String toString() {
            return "FreqRule{periodLength=" + this.periodLength + ", displayTime=" + this.displayTime + '}';
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("SplashResponseApi{valid_splash_id=");
        sb.append(this.valid_splash_id);
        sb.append(", splash_list=");
        List<SplashConfig> list = this.splash_list;
        String str2 = "null";
        if (list == null) {
            str = "null";
        } else {
            str = list.toString();
        }
        sb.append(str);
        sb.append(", freq_rule=");
        FreqRule freqRule = this.freqRule;
        if (freqRule != null) {
            str2 = freqRule.toString();
        }
        sb.append(str2);
        sb.append('}');
        return sb.toString();
    }
}
