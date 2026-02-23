package com.xunmeng.pinduoduo.arch.vita.client;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class UpdateComp implements Parcelable, Serializable {
    public static final Parcelable.Creator<UpdateComp> CREATOR = new Parcelable.Creator<UpdateComp>() { // from class: com.xunmeng.pinduoduo.arch.vita.client.UpdateComp.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public UpdateComp createFromParcel(Parcel parcel) {
            return new UpdateComp(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public UpdateComp[] newArray(int i) {
            return new UpdateComp[i];
        }
    };
    private static final long serialVersionUID = -3671266792271756099L;
    @SerializedName("bizTypes")
    public List<String> bizTypes;
    @SerializedName("build_no")
    public String buildNumber;
    @SerializedName("version")
    public String currentVersion;
    @SerializedName("flat_so_diff")
    public boolean flatSoDiff;
    @SerializedName("cpnt_id")
    public String name;
    @SerializedName("private_properties")
    public String privateProperties;

    public static UpdateComp fromFakeComp(String str, String str2) {
        return new UpdateComp(str, str2, null, null, null, false);
    }

    public static UpdateComp fromIndexComp(com.xunmeng.pinduoduo.arch.vita.fs.e.b bVar) {
        return new UpdateComp(bVar.d(), bVar.e(), bVar.f(), null, null, false);
    }

    public static UpdateComp fromLocalComp(LocalComponentInfo localComponentInfo) {
        return new UpdateComp(localComponentInfo.uniqueName, localComponentInfo.version, localComponentInfo.buildNumber, localComponentInfo.privateProperties, null, localComponentInfo.flatSo);
    }

    public static List<UpdateComp> fromLocalComp(Collection<LocalComponentInfo> collection) {
        if (collection != null && collection.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (LocalComponentInfo localComponentInfo : collection) {
                if (localComponentInfo != null) {
                    arrayList.add(fromLocalComp(localComponentInfo));
                }
            }
            return arrayList;
        }
        return new ArrayList(0);
    }

    public static UpdateComp fromLocalCompForSoDiff(LocalComponentInfo localComponentInfo) {
        boolean z;
        String str = localComponentInfo.uniqueName;
        String str2 = localComponentInfo.version;
        String str3 = localComponentInfo.buildNumber;
        String str4 = localComponentInfo.privateProperties;
        if (!localComponentInfo.flatSo && TextUtils.isEmpty(localComponentInfo.getAbsFilesDir())) {
            z = false;
        } else {
            z = true;
        }
        return new UpdateComp(str, str2, str3, str4, null, z);
    }

    public static List<UpdateComp> fromLocalCompForSoDiff(Collection<LocalComponentInfo> collection) {
        if (collection != null && collection.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (LocalComponentInfo localComponentInfo : collection) {
                if (localComponentInfo != null) {
                    arrayList.add(fromLocalCompForSoDiff(localComponentInfo));
                }
            }
            return arrayList;
        }
        return new ArrayList(0);
    }

    public static UpdateComp fromOfflineIndexComp(String str, String str2, String str3) {
        return new UpdateComp(str, str2, str3, null, null, false);
    }

    public static UpdateComp fromOnlyName(String str) {
        return new UpdateComp(str, null, null, null, null, false);
    }

    public String toString() {
        return this.name + ":" + this.currentVersion;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.currentVersion);
        parcel.writeString(this.buildNumber);
        parcel.writeString(this.privateProperties);
        parcel.writeStringList(this.bizTypes);
        parcel.writeByte(this.flatSoDiff ? (byte) 1 : (byte) 0);
    }

    protected UpdateComp(Parcel parcel) {
        boolean z;
        this.name = parcel.readString();
        this.currentVersion = parcel.readString();
        this.buildNumber = parcel.readString();
        this.privateProperties = parcel.readString();
        this.bizTypes = parcel.createStringArrayList();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.flatSoDiff = z;
    }

    public UpdateComp(String str, String str2, String str3, String str4, List<String> list, boolean z) {
        this.name = str;
        this.currentVersion = str2;
        this.buildNumber = str3;
        this.privateProperties = str4;
        this.bizTypes = list;
        this.flatSoDiff = z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
