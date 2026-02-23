package com.xunmeng.pinduoduo.album.plugin.support.album;

import com.xunmeng.pinduoduo.album.plugin.support.aipin.EFaceEngineOutput;
import com.xunmeng.pinduoduo.album.video.api.entity.FaceDetectData;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EFaceDetectData {
    public int detectImgHeight;
    public int detectImgWith;
    public EFaceEngineOutput faceEngineOutput;
    public int resultCode;
    public String resultMsg;

    public FaceDetectData toFaceDetectData() {
        FaceDetectData faceDetectData = new FaceDetectData();
        EFaceEngineOutput eFaceEngineOutput = this.faceEngineOutput;
        if (eFaceEngineOutput != null) {
            faceDetectData.faceEngineOutput = eFaceEngineOutput.toFaceEngineOutput();
        }
        faceDetectData.detectImgWith = this.detectImgWith;
        faceDetectData.detectImgHeight = this.detectImgHeight;
        return faceDetectData;
    }

    public EFaceDetectData() {
        this.resultCode = -9999;
    }

    public EFaceDetectData(EFaceEngineOutput eFaceEngineOutput, int i, int i2) {
        this.resultCode = -9999;
        this.detectImgWith = i;
        this.detectImgHeight = i2;
        this.faceEngineOutput = eFaceEngineOutput;
    }

    public EFaceDetectData(FaceDetectData faceDetectData) {
        this.resultCode = -9999;
        this.detectImgWith = faceDetectData.detectImgWith;
        this.detectImgHeight = faceDetectData.detectImgHeight;
        if (faceDetectData.faceEngineOutput != null) {
            this.faceEngineOutput = new EFaceEngineOutput(faceDetectData.faceEngineOutput);
        }
        this.resultCode = faceDetectData.resultCode;
        this.resultMsg = faceDetectData.resultMsg;
    }
}
