package com.xunmeng.pinduoduo.arch.vita.model;

import com.android.efix.e;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class LocalComponentInfo implements Serializable {
    public static final int COMP_META_INFO_VERSION = 1;
    private static final String TAG = "Vita.LocalComponentInfo";
    public static final int UPGRADE_TYPE_AUTO = 1;
    public static final int UPGRADE_TYPE_MANUAL = 0;
    public static final int UPGRADE_TYPE_UNKNOWN = -1;
    public static com.android.efix.a efixTag = null;
    private static final long serialVersionUID = -9183556590188529807L;
    @SerializedName("abs_files_dir")
    private String absFilesDir;
    @SerializedName("basic_info_md5")
    public String basicInfoMd5;
    @SerializedName("build_no")
    public String buildNumber;
    @SerializedName("compIdMd5")
    private String compIdMd5;
    @SerializedName("dirName")
    public String dirName;
    @SerializedName("flat_so")
    public boolean flatSo;
    @SerializedName("install_time")
    private long installTime;
    public String privateProperties;
    @SerializedName("dir_schemas")
    public List<String> schemas;
    @SerializedName("type")
    public String type;
    @SerializedName("uniqueName")
    public String uniqueName;
    @SerializedName("version")
    public String version;
    @SerializedName("upgrade_type")
    public int upgradeType = -1;
    @SerializedName("mcm_group_en_name")
    public String mcmGroupEnName = com.pushsdk.a.d;
    @SerializedName("tags")
    public List<String> tags = new ArrayList();
    @SerializedName("use_new_dir")
    public boolean useNewDir = false;
    public boolean isFileSeparatePatching = false;
    public boolean isUsedFileSeparatePatch = false;

    public static LocalComponentInfo copyLocalComponentInfo(LocalComponentInfo localComponentInfo) {
        e c = com.android.efix.d.c(new Object[]{localComponentInfo}, null, efixTag, true, 4578);
        if (c.f1422a) {
            return (LocalComponentInfo) c.b;
        }
        LocalComponentInfo localComponentInfo2 = (LocalComponentInfo) JSONFormatUtils.fromJson(JSONFormatUtils.toJson(localComponentInfo), LocalComponentInfo.class);
        if (localComponentInfo2 != null) {
            localComponentInfo2.privateProperties = localComponentInfo.privateProperties;
            localComponentInfo2.isFileSeparatePatching = localComponentInfo.isFileSeparatePatching;
            localComponentInfo2.isUsedFileSeparatePatch = localComponentInfo.isUsedFileSeparatePatch;
        }
        return localComponentInfo2;
    }

    public static LocalComponentInfo fromJson(String str) {
        e c = com.android.efix.d.c(new Object[]{str}, null, efixTag, true, 4585);
        if (c.f1422a) {
            return (LocalComponentInfo) c.b;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            LocalComponentInfo localComponentInfo = new LocalComponentInfo();
            localComponentInfo.uniqueName = jSONObject.optString("uniqueName");
            localComponentInfo.version = jSONObject.optString("version");
            localComponentInfo.absFilesDir = jSONObject.optString("abs_files_dir");
            localComponentInfo.dirName = jSONObject.optString("dirName");
            localComponentInfo.type = jSONObject.optString("type");
            localComponentInfo.buildNumber = jSONObject.optString("build_no");
            localComponentInfo.upgradeType = jSONObject.optInt("upgrade_type", -1);
            localComponentInfo.mcmGroupEnName = jSONObject.optString("mcm_group_en_name");
            JSONArray optJSONArray = jSONObject.optJSONArray("dir_schemas");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                int length = optJSONArray.length();
                localComponentInfo.schemas = new ArrayList();
                for (int i = 0; i < length; i++) {
                    localComponentInfo.schemas.add(optJSONArray.getString(i));
                }
            }
            JSONArray optJSONArray2 = jSONObject.optJSONArray("tags");
            if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                int length2 = optJSONArray2.length();
                localComponentInfo.tags = new ArrayList();
                for (int i2 = 0; i2 < length2; i2++) {
                    localComponentInfo.tags.add(optJSONArray2.getString(i2));
                }
            }
            localComponentInfo.installTime = jSONObject.optLong("install_time");
            localComponentInfo.flatSo = jSONObject.optBoolean("flat_so");
            localComponentInfo.useNewDir = jSONObject.optBoolean("use_new_dir");
            localComponentInfo.privateProperties = jSONObject.optString("privateProperties");
            localComponentInfo.isFileSeparatePatching = jSONObject.optBoolean("isFileSeparatePatching");
            localComponentInfo.isUsedFileSeparatePatch = jSONObject.optBoolean("isUsedFileSeparatePatch");
            localComponentInfo.basicInfoMd5 = jSONObject.optString("basic_info_md5");
            return localComponentInfo;
        } catch (Exception e) {
            Logger.e(TAG, "fromJson exception", e);
            return null;
        }
    }

    public static LocalComponentInfo fromVitaComponent(b bVar) {
        e c = com.android.efix.d.c(new Object[]{bVar}, null, efixTag, true, 4557);
        if (c.f1422a) {
            return (LocalComponentInfo) c.b;
        }
        LocalComponentInfo localComponentInfo = new LocalComponentInfo();
        localComponentInfo.uniqueName = bVar.k();
        localComponentInfo.compIdMd5 = com.xunmeng.pinduoduo.vita.patch.b.b.a(bVar.k());
        localComponentInfo.dirName = bVar.m();
        localComponentInfo.version = bVar.l();
        localComponentInfo.type = bVar.n();
        localComponentInfo.buildNumber = bVar.o();
        localComponentInfo.upgradeType = 1;
        List<String> p = bVar.p();
        if (p != null) {
            localComponentInfo.tags = p;
        }
        localComponentInfo.schemas = bVar.q();
        return localComponentInfo;
    }

    public static String toJson(LocalComponentInfo localComponentInfo) {
        e c = com.android.efix.d.c(new Object[]{localComponentInfo}, null, efixTag, true, 4594);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (localComponentInfo == null) {
            return com.pushsdk.a.d;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uniqueName", localComponentInfo.uniqueName);
            jSONObject.put("version", localComponentInfo.version);
            jSONObject.put("abs_files_dir", localComponentInfo.absFilesDir);
            jSONObject.put("dirName", localComponentInfo.dirName);
            jSONObject.put("type", localComponentInfo.type);
            jSONObject.put("build_no", localComponentInfo.buildNumber);
            jSONObject.put("upgrade_type", localComponentInfo.upgradeType);
            jSONObject.put("mcm_group_en_name", localComponentInfo.mcmGroupEnName);
            jSONObject.put("dir_schemas", new JSONArray((Collection) localComponentInfo.schemas));
            jSONObject.put("tags", new JSONArray((Collection) localComponentInfo.tags));
            jSONObject.put("install_time", localComponentInfo.installTime);
            jSONObject.put("flat_so", localComponentInfo.flatSo);
            jSONObject.put("use_new_dir", localComponentInfo.useNewDir);
            jSONObject.put("privateProperties", localComponentInfo.privateProperties);
            jSONObject.put("isFileSeparatePatching", localComponentInfo.isFileSeparatePatching);
            jSONObject.put("isUsedFileSeparatePatch", localComponentInfo.isUsedFileSeparatePatch);
            jSONObject.put("basic_info_md5", localComponentInfo.basicInfoMd5);
            return jSONObject.toString();
        } catch (Exception e) {
            Logger.e(TAG, "toJson exception", e);
            return com.pushsdk.a.d;
        }
    }

    public boolean equals(Object obj) {
        e c = com.android.efix.d.c(new Object[]{obj}, this, efixTag, false, 4549);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return q.a(this.uniqueName, ((LocalComponentInfo) obj).uniqueName);
    }

    public String getCompIdMd5() {
        e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 4574);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (com.xunmeng.pinduoduo.vita.patch.b.d.b(this.compIdMd5)) {
            this.compIdMd5 = com.xunmeng.pinduoduo.vita.patch.b.b.a(getCompId());
        }
        return this.compIdMd5;
    }

    public int hashCode() {
        e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 4553);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        String str = this.uniqueName;
        if (str != null) {
            return l.i(str);
        }
        return super.hashCode();
    }

    public String toString() {
        e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 4561);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.uniqueName + ":" + this.version + " dir: " + this.dirName + " useNewDir: " + this.useNewDir;
    }

    public String getAbsFilesDir() {
        return this.absFilesDir;
    }

    public String getCompId() {
        return this.uniqueName;
    }

    public String getCompVersion() {
        return this.version;
    }

    public long getInstallTime() {
        return this.installTime;
    }

    public void setAbsFilesDir(String str) {
        this.absFilesDir = str;
    }

    public void setInstallTime(long j) {
        this.installTime = j;
    }
}
