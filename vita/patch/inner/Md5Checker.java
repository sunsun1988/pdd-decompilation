package com.xunmeng.pinduoduo.vita.patch.inner;

import android.os.SystemClock;
import android.support.v4.util.j$$ExternalSynthetic0;
import android.util.Pair;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.vita.patch.b.d;
import java.io.File;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class Md5Checker {
    private static final String TAG = "Vita.Md5Checker";
    @SerializedName("component_id")
    public String componentId;
    @SerializedName("md5_list")
    public Map<String, Md5Pack> md5PackMap;
    @SerializedName("version")
    public String version;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static final class Md5Pack {
        @SerializedName("length")
        public long length;
        @SerializedName("md5")
        public String md5;
    }

    public Pair<Boolean, String> validateMd5(File file) {
        return validateMd5(file, false);
    }

    public Pair<Boolean, String> validateFileLength(File file) {
        Map<String, Md5Pack> map = this.md5PackMap;
        if (map != null && !map.isEmpty()) {
            long uptimeMillis = SystemClock.uptimeMillis();
            for (Map.Entry<String, Md5Pack> entry : this.md5PackMap.entrySet()) {
                if (d.a(entry.getKey(), this.componentId + ".manifest")) {
                    Logger.logV(com.pushsdk.a.d, "\u0005\u00075yn\u0005\u0007%s", "0", entry.getKey());
                } else {
                    File file2 = new File(file, entry.getKey());
                    if (!l.G(file2)) {
                        if (this.componentId.contains("lib") && file2.getAbsolutePath().endsWith("extra_info.json")) {
                            com.xunmeng.pinduoduo.arch.vita.b.a.e().f("patchFileLengthExtraNotExist", this.componentId);
                        } else {
                            return new Pair<>(false, h.h("file not exist: %s", file2.getAbsolutePath()));
                        }
                    } else if (file2.length() != entry.getValue().length) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00075yp", "0");
                        return new Pair<>(false, "error file: " + file2.getAbsolutePath());
                    }
                }
            }
            Logger.logV(com.pushsdk.a.d, "\u0005\u00075yq\u0005\u0007%s\u0005\u0007%s", "0", this.componentId, Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            return new Pair<>(true, com.pushsdk.a.d);
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075xK", "0");
        return new Pair<>(false, "empty md5 checker");
    }

    public Pair<Boolean, String> validateMd5(File file, boolean z) {
        Map<String, Md5Pack> map = this.md5PackMap;
        if (map != null && !map.isEmpty()) {
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                for (Map.Entry<String, Md5Pack> entry : this.md5PackMap.entrySet()) {
                    if (d.a(entry.getKey(), this.componentId + ".manifest")) {
                        Logger.logV(com.pushsdk.a.d, "\u0005\u00075ys\u0005\u0007%s", "0", entry.getKey());
                    } else {
                        File file2 = new File(file, entry.getKey());
                        if (!file2.exists()) {
                            if (!z && this.componentId.contains("lib") && file2.getAbsolutePath().endsWith("extra_info.json")) {
                                com.xunmeng.pinduoduo.arch.vita.b.a.e().f("patchMd5ExtraNotExist", this.componentId);
                            } else {
                                return new Pair<>(false, String.format("file not exist: %s", file2.getAbsolutePath()));
                            }
                        } else if (!j$$ExternalSynthetic0.m0(com.xunmeng.pinduoduo.vita.patch.b.b.f(file2), entry.getValue().md5)) {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00075yt", "0");
                            return new Pair<>(false, "error file: " + file2.getAbsolutePath());
                        }
                    }
                }
                Logger.logV(com.pushsdk.a.d, "\u0005\u00075yu\u0005\u0007%s\u0005\u0007%s", "0", this.componentId, Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
                return new Pair<>(true, com.pushsdk.a.d);
            } catch (Exception e) {
                Logger.e(TAG, "md5 check exception:", e);
                return new Pair<>(false, l.s(e));
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075yr", "0");
        return new Pair<>(false, "empty md5 checker");
    }
}
