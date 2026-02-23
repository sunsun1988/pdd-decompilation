package com.xunmeng.pinduoduo.app_default_home.header;

import android.support.v4.util.j$$ExternalSynthetic0;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HeaderModuleInfo {
    private static final int NO_ERROR = 0;
    @SerializedName("double_column")
    public boolean doubleColumn;
    @SerializedName("error")
    private int error = 0;
    public String module_name;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HeaderModuleInfo headerModuleInfo = (HeaderModuleInfo) obj;
        return this.doubleColumn == headerModuleInfo.doubleColumn && j$$ExternalSynthetic0.m0(this.module_name, headerModuleInfo.module_name);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.module_name, Boolean.valueOf(this.doubleColumn)});
    }

    public String toString() {
        return "HeaderModuleInfo{module_name='" + this.module_name + "'}";
    }

    public boolean isResultValid() {
        if (getError() == 0) {
            return true;
        }
        return false;
    }

    public void setError(int i) {
        this.error = i;
    }

    public int getError() {
        return this.error;
    }
}
