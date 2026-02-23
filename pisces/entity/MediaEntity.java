package com.xunmeng.pinduoduo.pisces.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.pushsdk.a;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MediaEntity {
    public static final int IMAGE_TYPE = 3;
    public static final int VIDEO_TYPE = 2;
    public long duration;
    public int height;
    public boolean hide;
    @SerializedName("id")
    public String id;
    @SerializedName("media_type")
    public int mediaType;
    public String name;
    public String path;
    public boolean self;
    public long size;
    @SerializedName("date_modified")
    public long time;
    public String type;
    public int width;
    private static final List<String> CAMERA_CONFIG = JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("timeline.pisces_camera_path_config", "[DCIM]"), String.class);
    private static final String[] VIDEO_ARRAY = {"video/mp4"};

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MediaEntity mediaEntity = (MediaEntity) obj;
        String str = this.path;
        return str != null && l.S(str, mediaEntity.path);
    }

    public int hashCode() {
        return q.c(this.path);
    }

    public static MediaEntity createImageEntity(String str) {
        MediaEntity mediaEntity = new MediaEntity();
        mediaEntity.path = str;
        mediaEntity.mediaType = 3;
        return mediaEntity;
    }

    public static MediaEntity createVideoEntity(String str) {
        MediaEntity mediaEntity = new MediaEntity();
        mediaEntity.path = str;
        mediaEntity.mediaType = 2;
        return mediaEntity;
    }

    public String getPath() {
        String str = this.path;
        if (str == null) {
            return a.d;
        }
        return str;
    }

    public String getType() {
        String str = this.type;
        if (str == null) {
            return a.d;
        }
        return str;
    }

    public boolean isSelf() {
        if (this.path == null) {
            return false;
        }
        List<String> list = CAMERA_CONFIG;
        if (list == null || list.isEmpty()) {
            return true;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            if (this.path.contains((String) V.next())) {
                return true;
            }
        }
        return false;
    }

    public boolean isVideo() {
        String[] strArr;
        for (String str : VIDEO_ARRAY) {
            if (!TextUtils.isEmpty(str) && l.R(str, this.type)) {
                return true;
            }
        }
        if (this.mediaType != 2) {
            return false;
        }
        return true;
    }

    public String toString() {
        return "MediaEntity{path='" + this.path + "', name='" + this.name + "', time=" + this.time + ", type='" + this.type + "', size=" + this.size + ", duration=" + this.duration + ", id='" + this.id + "', self=" + this.self + ", mediaType=" + this.mediaType + ", hide=" + this.hide + ", width=" + this.width + ", height=" + this.height + '}';
    }

    public MediaEntity(String str) {
        this.path = str;
    }

    public MediaEntity(String str, long j, String str2, long j2, long j3, int i, int i2) {
        this.path = str;
        this.time = j;
        this.type = str2;
        this.size = j2;
        this.duration = j3;
        this.id = String.valueOf(i);
        this.mediaType = i2;
    }

    public MediaEntity(String str, long j, String str2, long j2, long j3, String str3, int i) {
        this.path = str;
        this.time = j;
        this.type = str2;
        this.size = j2;
        this.duration = j3;
        this.id = str3;
        this.mediaType = i;
        this.self = isSelf();
    }

    public MediaEntity(String str, String str2, long j, String str3, long j2, int i, int i2) {
        this.path = str;
        this.name = str2;
        this.time = j;
        this.type = str3;
        this.size = j2;
        this.id = String.valueOf(i);
        this.mediaType = i2;
    }

    public MediaEntity(String str, String str2, long j, String str3, long j2, String str4, int i) {
        this.path = str;
        this.name = str2;
        this.time = j;
        this.type = str3;
        this.size = j2;
        this.id = str4;
        this.mediaType = i;
        this.self = isSelf();
    }

    public MediaEntity() {
    }
}
