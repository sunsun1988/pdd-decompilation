package com.xunmeng.pinduoduo.arch.config.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlivescene.view.manager.g;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.c;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class FullValue implements Serializable {
    private transient boolean backup = false;
    @SerializedName(g.f5242a)
    private List<ConditionValue> conditionValues;
    @SerializedName("d")
    private String defVal;
    @SerializedName("v")
    private String versionLimit;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class Condition implements Serializable {
        @SerializedName("Brand")
        String brand;
        @SerializedName("re")
        String endRom;
        @SerializedName("rs")
        String startRom;

        private boolean meetBrand() {
            String[] k;
            if (TextUtils.isEmpty(this.brand)) {
                return true;
            }
            String d = c.c().f().d();
            for (String str : l.k(this.brand, ",")) {
                if (str != null && l.S(str, d)) {
                    return true;
                }
            }
            return false;
        }

        private boolean meetRom() {
            if (TextUtils.isEmpty(this.startRom) && TextUtils.isEmpty(this.endRom)) {
                return true;
            }
            String b = c.c().f().b();
            if (this.startRom == null) {
                this.startRom = "-∞";
            }
            if (this.endRom == null) {
                this.endRom = "+∞";
            }
            this.startRom = this.startRom.replace(LivePlayUrlEntity.PLUS_SIGN, "0");
            this.endRom = this.endRom.replace(LivePlayUrlEntity.PLUS_SIGN, "99");
            return com.xunmeng.pinduoduo.arch.config.e.a.t(b, "[" + this.startRom + ":" + this.endRom + "]");
        }

        boolean meet() {
            if (!meetBrand() || !meetRom()) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class ConditionValue implements Serializable {
        @SerializedName(g.f5242a)
        public Condition condition;
        @SerializedName("v")
        public String val;
    }

    public String getCurVal() {
        List<ConditionValue> list = this.conditionValues;
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                ConditionValue conditionValue = (ConditionValue) V.next();
                if (conditionValue.condition != null && conditionValue.condition.meet()) {
                    return conditionValue.val;
                }
            }
        }
        return this.defVal;
    }

    public String toString() {
        return "FullValue{defVal='" + this.defVal + "', versionLimit='" + this.versionLimit + "', conditionValues=" + this.conditionValues + ", backup=" + this.backup + '}';
    }

    public boolean meetAppVerLimit() {
        return com.xunmeng.pinduoduo.arch.config.e.a.t(c.c().e().e(), this.versionLimit);
    }

    public String getDefVal() {
        return this.defVal;
    }

    public String getVersionLimit() {
        return this.versionLimit;
    }

    public boolean isBackup() {
        return this.backup;
    }

    public void setBackup(boolean z) {
        this.backup = z;
    }

    public void setDefVal(String str) {
        this.defVal = str;
    }
}
