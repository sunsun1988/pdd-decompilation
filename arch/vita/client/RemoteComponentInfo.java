package com.xunmeng.pinduoduo.arch.vita.client;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RemoteComponentInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<RemoteComponentInfo> CREATOR = new Parcelable.Creator<RemoteComponentInfo>() { // from class: com.xunmeng.pinduoduo.arch.vita.client.RemoteComponentInfo.1

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f8429a;

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public RemoteComponentInfo createFromParcel(Parcel parcel) {
            e c = d.c(new Object[]{parcel}, this, f8429a, false, 4255);
            if (c.f1422a) {
                return (RemoteComponentInfo) c.b;
            }
            return new RemoteComponentInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c */
        public RemoteComponentInfo[] newArray(int i) {
            return new RemoteComponentInfo[i];
        }
    };
    public static com.android.efix.a efixTag = null;
    private static final long serialVersionUID = 1100137145977990501L;
    @SerializedName("auto_upgrade")
    public boolean autoUpgrade;
    @SerializedName("background_download")
    public boolean backgroundDownload;
    @SerializedName("basic_info_md5")
    public String basicInfoMd5;
    private Pair<String, String> brDiffPair;
    private Pair<String, String> brFullPair;
    @SerializedName("brotli_diff_signkey")
    private String brotliDiffSign;
    @SerializedName("brotli_diff_url")
    private String brotliDiffUrl;
    @SerializedName("signkey_brotli")
    private String brotliFullSign;
    @SerializedName("url_brotli")
    private String brotliFullUrl;
    @SerializedName("build_no")
    public String buildNumber;
    @SerializedName("deploy_id")
    public long deployId;
    public String diffType;
    @SerializedName("dir_name")
    public String dirName;
    @SerializedName("flat_so")
    public boolean flatSo;
    @SerializedName("id")
    public long id;
    public boolean isV3Comp;
    @SerializedName("mcm_group_en_name")
    public String mcmGroupEnName;
    @SerializedName("offline")
    public boolean offlineFlag;
    @SerializedName("private_properties")
    public String privateProperties;
    @SerializedName("release_stage")
    public int releaseStage;
    @SerializedName("release_status")
    public int releaseStatus;
    @SerializedName("dir_schemas")
    public List<String> schemas;
    @SerializedName("security_key")
    public String securityKey;
    @SerializedName("security_level")
    public int securityLevel;
    @SerializedName("cpnt_sort")
    public int sort;
    @SerializedName("sort_seq")
    public int sortSeq;
    @SerializedName("diff_flag")
    public boolean supportDiff;
    @SerializedName("tags")
    public List<String> tags;
    @SerializedName("type")
    public String type;
    @SerializedName("cpnt_id")
    public String uniqueName;
    @SerializedName("version")
    public String version;
    private Pair<String, String> z7DiffPair;
    @SerializedName("sevenz_diff_signkey")
    private String z7DiffSign;
    @SerializedName("sevenz_diff_url")
    private String z7DiffUrl;
    private Pair<String, String> z7FullPair;
    @SerializedName("signkey_sevenz")
    private String z7FullSign;
    @SerializedName("url_sevenz")
    private String z7FullUrl;
    private Pair<String, String> zipDiffPair;
    @SerializedName("zip_diff_signkey")
    private String zipDiffSign;
    @SerializedName("zip_diff_url")
    private String zipDiffUrl;
    private Pair<String, String> zipFullPair;
    @SerializedName("signkey")
    private String zipFullSign;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    private String zipFullUrl;

    public static LocalComponentInfo toLocalComponentInfo(RemoteComponentInfo remoteComponentInfo) {
        e c = d.c(new Object[]{remoteComponentInfo}, null, efixTag, true, 4283);
        if (c.f1422a) {
            return (LocalComponentInfo) c.b;
        }
        LocalComponentInfo localComponentInfo = new LocalComponentInfo();
        localComponentInfo.uniqueName = remoteComponentInfo.uniqueName;
        localComponentInfo.dirName = remoteComponentInfo.dirName;
        localComponentInfo.version = remoteComponentInfo.version;
        localComponentInfo.type = remoteComponentInfo.type;
        localComponentInfo.buildNumber = remoteComponentInfo.buildNumber;
        localComponentInfo.privateProperties = remoteComponentInfo.privateProperties;
        localComponentInfo.upgradeType = remoteComponentInfo.autoUpgrade ? 1 : 0;
        localComponentInfo.mcmGroupEnName = remoteComponentInfo.mcmGroupEnName;
        localComponentInfo.schemas = remoteComponentInfo.schemas;
        localComponentInfo.tags = remoteComponentInfo.tags;
        localComponentInfo.setInstallTime(System.currentTimeMillis());
        localComponentInfo.flatSo = remoteComponentInfo.flatSo;
        localComponentInfo.basicInfoMd5 = remoteComponentInfo.basicInfoMd5;
        return localComponentInfo;
    }

    public void assembleV3Info() {
        String str;
        boolean z;
        String str2;
        if (d.c(new Object[0], this, efixTag, false, 4286).f1422a) {
            return;
        }
        this.isV3Comp = true;
        String q = com.xunmeng.pinduoduo.arch.vita.b.a.b().q();
        StringBuilder sb = new StringBuilder();
        sb.append(q);
        if (this.securityLevel == 1) {
            str = "/volantis3-open/aes/component";
        } else {
            str = "/volantis3-open/component";
        }
        sb.append(str);
        String sb2 = sb.toString();
        this.brotliFullUrl = sb2 + h.h("/%s/%s.%s", this.buildNumber, this.uniqueName, "br");
        this.z7FullUrl = sb2 + h.h("/%s/%s.%s", this.buildNumber, this.uniqueName, "7z");
        this.zipFullUrl = sb2 + h.h("/%s/%s.%s", this.buildNumber, this.uniqueName, "zip");
        LocalComponentInfo d = com.xunmeng.pinduoduo.arch.vita.b.a.g().d(this.uniqueName);
        if (d != null && !TextUtils.equals(d.buildNumber, this.buildNumber)) {
            z = true;
        } else {
            z = false;
        }
        this.supportDiff = z;
        if (z) {
            if (TextUtils.isEmpty(d.buildNumber)) {
                str2 = "0";
            } else {
                str2 = d.buildNumber;
            }
            this.brotliDiffUrl = sb2 + h.h("/diff/0/%s/%s/%s.%s", str2, this.buildNumber, this.uniqueName, "br");
        }
    }

    public Pair<String, String> getBrDiffPair() {
        e c = d.c(new Object[0], this, efixTag, false, 4281);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        if (this.brDiffPair == null) {
            this.brDiffPair = Pair.create(this.brotliDiffUrl, this.brotliDiffSign);
        }
        return this.brDiffPair;
    }

    public Pair<String, String> getBrFullPair() {
        e c = d.c(new Object[0], this, efixTag, false, 4278);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        if (this.brFullPair == null) {
            this.brFullPair = Pair.create(this.brotliFullUrl, this.brotliFullSign);
        }
        return this.brFullPair;
    }

    public Pair<String, String> getZ7DiffPair() {
        e c = d.c(new Object[0], this, efixTag, false, 4270);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        if (this.z7DiffPair == null) {
            this.z7DiffPair = Pair.create(this.z7DiffUrl, this.z7DiffSign);
        }
        return this.z7DiffPair;
    }

    public Pair<String, String> getZ7FullPair() {
        e c = d.c(new Object[0], this, efixTag, false, 4267);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        if (this.z7FullPair == null) {
            this.z7FullPair = Pair.create(this.z7FullUrl, this.z7FullSign);
        }
        return this.z7FullPair;
    }

    public Pair<String, String> getZipDiffPair() {
        e c = d.c(new Object[0], this, efixTag, false, 4275);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        if (this.zipDiffPair == null) {
            this.zipDiffPair = Pair.create(this.zipDiffUrl, this.zipDiffSign);
        }
        return this.zipDiffPair;
    }

    public Pair<String, String> getZipFullPair() {
        e c = d.c(new Object[0], this, efixTag, false, 4272);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        if (this.zipFullPair == null) {
            this.zipFullPair = Pair.create(this.zipFullUrl, this.zipFullSign);
        }
        return this.zipFullPair;
    }

    public String toString() {
        e c = d.c(new Object[0], this, efixTag, false, 4265);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.uniqueName + ":" + this.version;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (d.c(new Object[]{parcel, new Integer(i)}, this, efixTag, false, 4260).f1422a) {
            return;
        }
        parcel.writeLong(this.id);
        parcel.writeString(this.uniqueName);
        parcel.writeString(this.buildNumber);
        parcel.writeInt(this.sort);
        parcel.writeInt(this.sortSeq);
        parcel.writeString(this.version);
        parcel.writeString(this.dirName);
        parcel.writeString(this.type);
        parcel.writeString(this.privateProperties);
        parcel.writeByte(this.autoUpgrade ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.backgroundDownload ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.securityLevel);
        parcel.writeString(this.mcmGroupEnName);
        parcel.writeLong(this.deployId);
        parcel.writeString(this.securityKey);
        parcel.writeString(this.basicInfoMd5);
        parcel.writeInt(this.releaseStage);
        parcel.writeStringList(this.tags);
        parcel.writeByte(this.flatSo ? (byte) 1 : (byte) 0);
    }

    public void deprecateBrDFull() {
        this.brotliFullUrl = com.pushsdk.a.d;
    }

    public void deprecateBrDiff() {
        this.brotliDiffUrl = com.pushsdk.a.d;
    }

    public RemoteComponentInfo() {
        this.offlineFlag = false;
        this.zipFullSign = com.pushsdk.a.d;
        this.z7FullSign = com.pushsdk.a.d;
        this.brotliFullSign = com.pushsdk.a.d;
        this.zipDiffSign = com.pushsdk.a.d;
        this.z7DiffSign = com.pushsdk.a.d;
        this.brotliDiffSign = com.pushsdk.a.d;
        this.uniqueName = com.pushsdk.a.d;
        this.autoUpgrade = true;
        this.backgroundDownload = false;
        this.mcmGroupEnName = com.pushsdk.a.d;
        this.tags = new ArrayList();
        this.z7FullUrl = com.pushsdk.a.d;
        this.z7DiffUrl = com.pushsdk.a.d;
        this.zipFullUrl = com.pushsdk.a.d;
        this.zipDiffUrl = com.pushsdk.a.d;
        this.brotliFullUrl = com.pushsdk.a.d;
        this.brotliDiffUrl = com.pushsdk.a.d;
        this.releaseStatus = 2;
        this.isV3Comp = false;
        this.diffType = com.pushsdk.a.d;
    }

    public RemoteComponentInfo(Parcel parcel) {
        boolean z;
        boolean z2;
        this.offlineFlag = false;
        this.zipFullSign = com.pushsdk.a.d;
        this.z7FullSign = com.pushsdk.a.d;
        this.brotliFullSign = com.pushsdk.a.d;
        this.zipDiffSign = com.pushsdk.a.d;
        this.z7DiffSign = com.pushsdk.a.d;
        this.brotliDiffSign = com.pushsdk.a.d;
        this.uniqueName = com.pushsdk.a.d;
        this.autoUpgrade = true;
        this.backgroundDownload = false;
        this.mcmGroupEnName = com.pushsdk.a.d;
        this.tags = new ArrayList();
        this.z7FullUrl = com.pushsdk.a.d;
        this.z7DiffUrl = com.pushsdk.a.d;
        this.zipFullUrl = com.pushsdk.a.d;
        this.zipDiffUrl = com.pushsdk.a.d;
        this.brotliFullUrl = com.pushsdk.a.d;
        this.brotliDiffUrl = com.pushsdk.a.d;
        this.releaseStatus = 2;
        this.isV3Comp = false;
        this.diffType = com.pushsdk.a.d;
        this.id = parcel.readLong();
        this.uniqueName = parcel.readString();
        this.buildNumber = parcel.readString();
        this.sort = parcel.readInt();
        this.sortSeq = parcel.readInt();
        this.version = parcel.readString();
        this.dirName = parcel.readString();
        this.type = parcel.readString();
        this.privateProperties = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.autoUpgrade = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.backgroundDownload = z2;
        this.securityLevel = parcel.readInt();
        this.mcmGroupEnName = parcel.readString();
        this.deployId = parcel.readLong();
        this.securityKey = parcel.readString();
        this.basicInfoMd5 = parcel.readString();
        this.releaseStage = parcel.readInt();
        this.tags = parcel.createStringArrayList();
        this.flatSo = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
