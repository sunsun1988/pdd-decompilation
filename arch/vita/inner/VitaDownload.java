package com.xunmeng.pinduoduo.arch.vita.inner;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.arch.vita.model.CompDownloadInfo;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class VitaDownload {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public enum PatchType {
        ZIP_DIFF("Zip Diff", 1),
        ZIP_FULL("Zip Full", 2),
        Z7_DIFF("7z Diff", 3),
        Z7_FULL("7z Full", 4),
        BR_DIFF("Br Diff", 5),
        BR_FULL("Br Full", 6),
        UNKNOWN("Unknown", -1);
        
        public final int id;
        public final String val;

        PatchType(String str, int i) {
            this.val = str;
            this.id = i;
        }
    }

    public static PatchType a(CompDownloadInfo compDownloadInfo, String str) {
        if (TextUtils.isEmpty(str)) {
            return PatchType.UNKNOWN;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, compDownloadInfo.remoteInfo.getBrDiffPair().first)) {
            return PatchType.BR_DIFF;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, compDownloadInfo.remoteInfo.getZ7DiffPair().first)) {
            return PatchType.Z7_DIFF;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, compDownloadInfo.remoteInfo.getZipDiffPair().first)) {
            return PatchType.ZIP_DIFF;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, compDownloadInfo.remoteInfo.getBrFullPair().first)) {
            return PatchType.BR_FULL;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, compDownloadInfo.remoteInfo.getZ7FullPair().first)) {
            return PatchType.Z7_FULL;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, compDownloadInfo.remoteInfo.getZipFullPair().first)) {
            return PatchType.ZIP_FULL;
        }
        return PatchType.UNKNOWN;
    }

    public static void b(List<CompDownloadInfo> list) {
        v.c().m(list);
    }

    public static h c() {
        return v.c().d();
    }
}
