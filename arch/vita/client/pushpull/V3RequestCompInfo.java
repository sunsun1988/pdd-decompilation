package com.xunmeng.pinduoduo.arch.vita.client.pushpull;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.arch.vita.client.pushpull.V3RespCompInfo;
import com.xunmeng.pinduoduo.util.ac;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class V3RequestCompInfo implements Serializable {
    @SerializedName("basic_info_md5")
    protected String basicInfoMd5;
    @SerializedName("cpnt_id")
    protected String compId;
    @SerializedName("release_list")
    protected List<ReleaseRecord> recordList = new ArrayList();

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class ReleaseRecord implements Serializable {
        @SerializedName("build_no")
        public String buildNum;
        @SerializedName("max_app_version")
        protected String maxVersion;
        @SerializedName("min_app_version")
        protected String minVersion;
        @SerializedName("release_status")
        public int releaseStatus;
        @SerializedName("version")
        public String version;

        public ReleaseRecord() {
            this.releaseStatus = 2;
            this.minVersion = "-∞";
            this.maxVersion = "+∞";
        }

        public ReleaseRecord(V3RespCompInfo.V3CompRecord v3CompRecord) {
            this.releaseStatus = 2;
            this.minVersion = "-∞";
            this.maxVersion = "+∞";
            this.releaseStatus = v3CompRecord.releaseStatus;
            this.version = v3CompRecord.version;
            this.buildNum = v3CompRecord.buildNumber;
            this.minVersion = v3CompRecord.minVersion;
            this.maxVersion = v3CompRecord.maxVersion;
        }
    }

    public static V3RequestCompInfo fromV3CompInfo(V3RespCompInfo v3RespCompInfo) {
        V3RequestCompInfo v3RequestCompInfo = new V3RequestCompInfo();
        v3RequestCompInfo.compId = v3RespCompInfo.compId;
        v3RequestCompInfo.basicInfoMd5 = v3RespCompInfo.basicInfoMd5;
        v3RequestCompInfo.recordList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(v3RespCompInfo.recordList);
        while (V.hasNext()) {
            v3RequestCompInfo.recordList.add(new ReleaseRecord((V3RespCompInfo.V3CompRecord) V.next()));
        }
        return v3RequestCompInfo;
    }

    public static List<V3RequestCompInfo> fromV3CompInfo(List<V3RespCompInfo> list) {
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            arrayList.add(fromV3CompInfo((V3RespCompInfo) V.next()));
        }
        return arrayList;
    }

    public String getDefaultVersion() {
        if (!ac.a(this.recordList)) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.recordList);
            while (V.hasNext()) {
                ReleaseRecord releaseRecord = (ReleaseRecord) V.next();
                if (releaseRecord.releaseStatus == 2) {
                    return releaseRecord.version;
                }
            }
            return "0.0.0";
        }
        return "0.0.0";
    }

    public String getCompId() {
        return this.compId;
    }
}
