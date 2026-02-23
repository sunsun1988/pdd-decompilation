package com.xunmeng.pinduoduo.album.album_algo.model;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    @SerializedName("GAN_YAW_MAX")
    private int d = 40;
    @SerializedName("GAN_YAW_MIN")
    private int e = -40;
    @SerializedName("GAN_PITCH_MAX")
    private int f = 40;
    @SerializedName("GAN_PITCH_MIN")
    private int g = -30;
    @SerializedName("GAN_ROLL_MAX")
    private int h = 80;
    @SerializedName("GAN_ROLL_MIN")
    private int i = -80;
    @SerializedName("GAN_FACE_MIN_WIDTH")
    private int j = 50;
    @SerializedName("GAN_FACE_MIN_HEIGHT")
    private int k = 50;
    @SerializedName("GAN_FACE_SAMPLE_SIZE_WIDTH")
    private int l = 720;
    @SerializedName("GAN_FACE_SAMPLE_SIZE_HEIGHT")
    private int m = 1280;
    @SerializedName("GAN_FACE_IMAGE_SIZE_LIMIT")
    private int n = 0;
    @SerializedName("GAN_FACE_SAMPLE_FACTOR")
    private float o = 0.2f;
    @SerializedName("FACE_SWAP_HANDLER_POOL_SIZE")
    private int p = 4;
    @SerializedName("FACE_SEGMENT_DISK_CACHE_SIZE")
    private int q = 10;
    @SerializedName("FACE_DETECT_MEMORY_BITMAP_NUM")
    private int r = 5;
    @SerializedName("USER_IMAGE_CDN_BUCKET_DIR")
    private String s = "avbum-server-process-image";
    @SerializedName("USER_IMAGE_CDN_BUCKET_DIR_BD")
    private String t = "effect-album-process-image-bd";
    @SerializedName("USER_IMAGE_CDN_HOST_API")
    private String u;
    @SerializedName("isMarkVisible")
    private boolean v;
    @SerializedName("FACE_MARK_VISIBLE_POINT_LIST")
    private int[][] w;

    public c() {
        String str;
        if (!com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().g()) {
            str = "file-b.pinduoduo.com";
        } else {
            str = "file-b.hutaojie.com";
        }
        this.u = str;
        this.v = false;
    }

    public String a() {
        return this.s;
    }

    public String b() {
        return this.t;
    }

    public String c() {
        return this.u;
    }
}
