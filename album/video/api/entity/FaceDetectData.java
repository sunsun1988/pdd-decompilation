package com.xunmeng.pinduoduo.album.video.api.entity;

import com.xunmeng.effect.aipin_wrapper.face.FaceEngineOutput;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class FaceDetectData {
    public int detectImgHeight;
    public int detectImgWith;
    public FaceEngineOutput faceEngineOutput;
    public boolean hitCache;
    public int resultCode = -9999;
    public String resultMsg;

    public FaceEngineOutput.FaceInfo getFaceInfo() {
        List<FaceEngineOutput.FaceInfo> list;
        FaceEngineOutput faceEngineOutput = this.faceEngineOutput;
        if (faceEngineOutput != null && (list = faceEngineOutput.faceInfos) != null && l.u(list) > 0) {
            return (FaceEngineOutput.FaceInfo) l.y(list, 0);
        }
        return null;
    }

    public List<FaceEngineOutput.FaceInfo> getFaceInfos() {
        FaceEngineOutput faceEngineOutput = this.faceEngineOutput;
        if (faceEngineOutput != null) {
            return faceEngineOutput.faceInfos;
        }
        return null;
    }

    public float[] getFaceTlvData() {
        FaceEngineOutput faceEngineOutput = this.faceEngineOutput;
        if (faceEngineOutput != null) {
            return faceEngineOutput.tlvData;
        }
        return null;
    }

    public FaceDetectData() {
    }

    public FaceDetectData(FaceEngineOutput faceEngineOutput, int i, int i2) {
        this.detectImgWith = i;
        this.detectImgHeight = i2;
        this.faceEngineOutput = faceEngineOutput;
    }

    public boolean hasFaceInfo() {
        if (getFaceInfo() != null) {
            return true;
        }
        return false;
    }
}
