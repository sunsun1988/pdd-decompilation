package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Size;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class Photo implements Parcelable {
    public static final Parcelable.Creator<Photo> CREATOR = new Parcelable.Creator<Photo>() { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.Photo.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public Photo createFromParcel(Parcel parcel) {
            return new Photo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public Photo[] newArray(int i) {
            return new Photo[i];
        }
    };
    protected int couldSave;
    protected boolean downloading;
    protected long expireTime;
    private long id;
    protected String msgId;
    protected Size size;
    protected int status;
    protected int step;
    protected String thumb_data;
    protected long ts;
    protected int type;
    protected String uri;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Photo photo = (Photo) obj;
        if (TextUtils.isEmpty(this.msgId) && TextUtils.isEmpty(photo.msgId)) {
            return this.id == photo.id;
        }
        return TextUtils.equals(this.msgId, photo.msgId);
    }

    public boolean couldSave() {
        if (this.couldSave == 1) {
            return true;
        }
        return false;
    }

    public String getMsgId() {
        if (this.msgId == null) {
            this.msgId = com.pushsdk.a.d;
        }
        return this.msgId;
    }

    public Size getSize() {
        if (this.size == null) {
            this.size = new Size(0, 0);
        }
        return this.size;
    }

    public String getThumbData() {
        if (this.thumb_data == null) {
            this.thumb_data = com.pushsdk.a.d;
        }
        return this.thumb_data;
    }

    public int hashCode() {
        String str = this.msgId;
        if (str != null) {
            return l.i(str);
        }
        return 0;
    }

    public String toString() {
        return "Photo{type=" + this.type + ", size=" + this.size + ", msgId='" + this.msgId + "', uri='" + this.uri + "', thumb_data='" + this.thumb_data + "', id=" + this.id + ", step=" + this.step + ", downloading=" + this.downloading + ", ts=" + this.ts + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeString(this.msgId);
        parcel.writeString(this.uri);
        parcel.writeLong(this.id);
        parcel.writeSerializable(this.size);
        parcel.writeString(this.thumb_data);
        parcel.writeLong(this.ts);
        parcel.writeInt(this.status);
        parcel.writeLong(this.expireTime);
        parcel.writeInt(this.couldSave);
    }

    public Photo() {
        this.expireTime = 0L;
        this.couldSave = 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Photo(Parcel parcel) {
        this.expireTime = 0L;
        this.couldSave = 1;
        this.type = parcel.readInt();
        this.msgId = parcel.readString();
        this.uri = parcel.readString();
        this.id = parcel.readLong();
        this.size = (Size) parcel.readSerializable();
        this.thumb_data = parcel.readString();
        this.ts = parcel.readLong();
        this.status = parcel.readInt();
        this.expireTime = parcel.readLong();
        this.couldSave = parcel.readInt();
    }

    public void setCouldSave(boolean z) {
        this.couldSave = z ? 1 : 0;
    }

    public void setDownloading(boolean z) {
        this.downloading = z;
    }

    public void setExpireTime(long j) {
        this.expireTime = j;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setMsgId(String str) {
        this.msgId = str;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setStep(int i) {
        this.step = i;
    }

    public void setThumbData(String str) {
        this.thumb_data = str;
    }

    public void setTs(long j) {
        this.ts = j;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public long getId() {
        return this.id;
    }

    public int getStatus() {
        return this.status;
    }

    public int getStep() {
        return this.step;
    }

    public long getTs() {
        return this.ts;
    }

    public int getType() {
        return this.type;
    }

    public String getUri() {
        return this.uri;
    }

    public boolean isDownloading() {
        return this.downloading;
    }
}
