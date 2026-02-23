package com.xunmeng.pinduoduo.album.video.api.entity;

import android.graphics.Bitmap;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.sensitive_api.c;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class MediaEntities {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class ImageEntity extends MediaEntity {
        @SerializedName("path")

        /* renamed from: a  reason: collision with root package name */
        protected final String f6291a;
        private final transient Bitmap d;

        private ImageEntity(int i, String str, int i2) {
            this(i, str, i2, (Bitmap) null);
        }

        private ImageEntity(int i, String str, int i2, Bitmap bitmap) {
            super(i, i2);
            this.f6291a = str;
            this.d = bitmap;
        }

        @Override // com.xunmeng.pinduoduo.album.video.api.entity.MediaEntities.MediaEntity
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
                return false;
            }
            ImageEntity imageEntity = (ImageEntity) obj;
            String str = this.f6291a;
            return ((str == null && imageEntity.f6291a == null) || (str != null && l.R(str, imageEntity.f6291a))) && this.d == imageEntity.d;
        }

        @Override // com.xunmeng.pinduoduo.album.video.api.entity.MediaEntities.MediaEntity
        public int hashCode() {
            return q.c(Integer.valueOf(super.hashCode()), this.f6291a, this.d);
        }

        @Override // com.xunmeng.pinduoduo.album.video.api.entity.MediaEntities.MediaEntity
        public boolean checkParams() {
            Bitmap bitmap;
            String str = this.f6291a;
            if ((str != null && !str.startsWith("http") && !c.l(this.f6291a)) || (((bitmap = this.d) != null && bitmap.isRecycled()) || (this.f6291a == null && this.d == null))) {
                return false;
            }
            return true;
        }

        public String toString() {
            return "ImageEntity{path='" + this.f6291a + "', bitmap=" + this.d + '}';
        }

        public Bitmap getBitmap() {
            return this.d;
        }

        public String getPath() {
            return this.f6291a;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class PathMediaEntity extends MediaEntity {
        @SerializedName("path")

        /* renamed from: a  reason: collision with root package name */
        protected final String f6292a;

        public PathMediaEntity(int i, String str, int i2) {
            super(i, i2);
            this.f6292a = str;
        }

        @Override // com.xunmeng.pinduoduo.album.video.api.entity.MediaEntities.MediaEntity
        public int hashCode() {
            return q.c(Integer.valueOf(super.hashCode()), this.f6292a);
        }

        @Override // com.xunmeng.pinduoduo.album.video.api.entity.MediaEntities.MediaEntity
        public boolean checkParams() {
            return c.l(this.f6292a);
        }

        @Override // com.xunmeng.pinduoduo.album.video.api.entity.MediaEntities.MediaEntity
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
                return false;
            }
            return l.R(this.f6292a, ((PathMediaEntity) obj).f6292a);
        }

        public String getPath() {
            return this.f6292a;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class VideoEntity extends PathMediaEntity {
        public String toString() {
            return "VideoEntity{type=" + this.b + ", from=" + this.c + ", path='" + this.f6292a + "'}";
        }

        @Override // com.xunmeng.pinduoduo.album.video.api.entity.MediaEntities.PathMediaEntity, com.xunmeng.pinduoduo.album.video.api.entity.MediaEntities.MediaEntity
        public boolean equals(Object obj) {
            return super.equals(obj);
        }

        private VideoEntity(int i, String str, int i2) {
            super(i, str, i2);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class MediaEntity {
        @SerializedName("type")
        protected final int b;
        @SerializedName("from")
        protected final int c;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            MediaEntity mediaEntity = (MediaEntity) obj;
            return this.b == mediaEntity.b && this.c == mediaEntity.c;
        }

        public int hashCode() {
            return q.c(Integer.valueOf(this.b), Integer.valueOf(this.c));
        }

        private MediaEntity(int i, int i2) {
            this.b = i;
            this.c = i2;
        }

        public boolean checkParams() {
            return true;
        }

        public int getFrom() {
            return this.c;
        }

        public int getType() {
            return this.b;
        }
    }

    public static ImageEntity newImage(String str, int i) {
        return new ImageEntity(4, str, i);
    }

    public static ImageEntity newImage(String str, int i, Bitmap bitmap) {
        return new ImageEntity(4, str, i, bitmap);
    }

    public static VideoEntity newVideo(String str, int i) {
        return new VideoEntity(2, str, i);
    }
}
