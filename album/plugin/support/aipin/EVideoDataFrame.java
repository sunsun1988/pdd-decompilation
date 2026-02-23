package com.xunmeng.pinduoduo.album.plugin.support.aipin;

import com.xunmeng.algorithm.detect_param.VideoDataFrame;
import java.nio.ByteBuffer;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EVideoDataFrame {
    public int mHeight;
    public final int mMirrorConfig;
    public int mRotation;
    public ByteBuffer mVideoBuffer;
    public int mVideoFormat;
    public int mWidth;

    public EVideoDataFrame(int i, ByteBuffer byteBuffer, int i2, int i3, int i4) {
        this(i, byteBuffer, i2, i3, i4, -1);
    }

    public VideoDataFrame toVideoDataFrame() {
        return new VideoDataFrame(this.mVideoFormat, this.mVideoBuffer, this.mWidth, this.mHeight, this.mRotation, this.mMirrorConfig);
    }

    public EVideoDataFrame(int i, ByteBuffer byteBuffer, int i2, int i3, int i4, int i5) {
        this.mVideoFormat = i;
        this.mVideoBuffer = byteBuffer;
        this.mWidth = i2;
        this.mHeight = i3;
        this.mRotation = i4;
        this.mMirrorConfig = i5;
    }
}
