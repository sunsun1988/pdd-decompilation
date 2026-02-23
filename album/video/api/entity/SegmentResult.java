package com.xunmeng.pinduoduo.album.video.api.entity;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SegmentResult {
    @SerializedName("imageSegmentHeight")
    public int imageSegmentHeight;
    @SerializedName("imageSegmentWidth")
    public int imageSegmentWidth;
    public transient Bitmap resultBitmap;
    @SerializedName("faceLandmark")
    public ArrayList<Float> faceLandmark = null;
    @SerializedName("extendedFaceLandmark")
    public ArrayList<Float> extendedFaceLandmark = null;
    @SerializedName("figureRect")
    public RectF figureRect = null;
    @SerializedName("tlvData")
    public float[] tlvData = null;
}
