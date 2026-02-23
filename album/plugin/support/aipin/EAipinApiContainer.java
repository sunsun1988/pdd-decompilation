package com.xunmeng.pinduoduo.album.plugin.support.aipin;

import android.graphics.Bitmap;
import com.xunmeng.algorithm.aipin_adapter.ApiContainer;
import com.xunmeng.algorithm.algo_system.IDetectManager;
import com.xunmeng.algorithm.core.IFaceSwapEngine;
import com.xunmeng.algorithm.detect_result_data.DetectResultData;
import com.xunmeng.algorithm.detect_source.IPhotoTagEngine;
import com.xunmeng.algorithm.detect_source.PhotoTagPreload;
import com.xunmeng.effect.a.b;
import com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EAipinApiContainer {

    /* renamed from: a  reason: collision with root package name */
    public ApiContainer f6204a;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface ApiContainerCreateCallback {
        void onFail(int i);

        void onSuccess(EAipinApiContainer eAipinApiContainer, String str);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class DetectManager {

        /* renamed from: a  reason: collision with root package name */
        volatile IDetectManager f6206a;

        public void deInitAndWait(int i) {
            this.f6206a.deInitAndWait(i);
        }

        public EDetectResultData detect(EVideoDataFrame eVideoDataFrame) {
            DetectResultData detect = this.f6206a.detect(eVideoDataFrame.toVideoDataFrame());
            if (detect == null) {
                return null;
            }
            return new EDetectResultData(detect);
        }

        public EDetectResultData detectV2(int i, EVideoDataFrame eVideoDataFrame) {
            DetectResultData detectV2 = this.f6206a.detectV2(i, eVideoDataFrame.toVideoDataFrame());
            if (detectV2 == null) {
                return null;
            }
            return new EDetectResultData(detectV2);
        }

        public boolean enableAlgo(int i, boolean z) {
            return this.f6206a.enableAlgo(i, z);
        }

        public boolean getModelStatus(int i) {
            return this.f6206a.getModelStatus(i);
        }

        public void initAndWait(EEngineInitParam eEngineInitParam, final EIAipinInitAndWaitCallback eIAipinInitAndWaitCallback) {
            this.f6206a.initAndWait(eEngineInitParam.toEngineInitParam(), new IAipinInitAndWaitCallback() { // from class: com.xunmeng.pinduoduo.album.plugin.support.aipin.EAipinApiContainer.DetectManager.1
                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void initFailed(int i) {
                    eIAipinInitAndWaitCallback.initFailed(i);
                }

                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void initSuccess() {
                    eIAipinInitAndWaitCallback.initSuccess();
                }

                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void onDownload() {
                    eIAipinInitAndWaitCallback.onDownload();
                }
            });
        }

        public boolean isAlgoResourceReady(List<String> list) {
            return this.f6206a.isAlgoResourceReady(list);
        }

        public void preload(int i, String str, final EIAipinInitAndWaitCallback eIAipinInitAndWaitCallback) {
            this.f6206a.preload(i, str, new IAipinInitAndWaitCallback() { // from class: com.xunmeng.pinduoduo.album.plugin.support.aipin.EAipinApiContainer.DetectManager.2
                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void initFailed(int i2) {
                    eIAipinInitAndWaitCallback.initFailed(i2);
                }

                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void initSuccess() {
                    eIAipinInitAndWaitCallback.initSuccess();
                }

                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void onDownload() {
                    eIAipinInitAndWaitCallback.onDownload();
                }
            });
        }

        public void preload(EEngineInitParam eEngineInitParam, final EIAipinInitAndWaitCallback eIAipinInitAndWaitCallback) {
            this.f6206a.preload(eEngineInitParam.toEngineInitParam(), new IAipinInitAndWaitCallback() { // from class: com.xunmeng.pinduoduo.album.plugin.support.aipin.EAipinApiContainer.DetectManager.3
                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void initFailed(int i) {
                    EIAipinInitAndWaitCallback eIAipinInitAndWaitCallback2 = eIAipinInitAndWaitCallback;
                    if (eIAipinInitAndWaitCallback2 != null) {
                        eIAipinInitAndWaitCallback2.initFailed(i);
                    }
                }

                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void initSuccess() {
                    EIAipinInitAndWaitCallback eIAipinInitAndWaitCallback2 = eIAipinInitAndWaitCallback;
                    if (eIAipinInitAndWaitCallback2 != null) {
                        eIAipinInitAndWaitCallback2.initSuccess();
                    }
                }

                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void onDownload() {
                    EIAipinInitAndWaitCallback eIAipinInitAndWaitCallback2 = eIAipinInitAndWaitCallback;
                    if (eIAipinInitAndWaitCallback2 != null) {
                        eIAipinInitAndWaitCallback2.onDownload();
                    }
                }
            });
        }

        public void setDetectScene(int i, int i2) {
            this.f6206a.setDetectScene(i, i2);
        }

        public void setFaceLandMark(int i, ArrayList<Float> arrayList) {
            this.f6206a.setFaceLandMark(i, arrayList);
        }

        public void setNeedFaceAttrX(int i, boolean z) {
            this.f6206a.setNeedFaceAttrX(i, z);
        }

        public void setNeedFaceQuality(int i, boolean z) {
            this.f6206a.setNeedFaceQuality(i, z);
        }

        public EDetectResultData skinBalance(int i, float[] fArr, Bitmap bitmap) {
            DetectResultData skinBalance = this.f6206a.skinBalance(i, fArr, bitmap);
            if (skinBalance == null) {
                return null;
            }
            return new EDetectResultData(skinBalance);
        }

        public DetectManager() {
            this.f6206a = b.d().createDetectManager();
        }

        public DetectManager(ApiContainer apiContainer) {
            this.f6206a = apiContainer.createDetectManager();
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class FaceSwapEngine {

        /* renamed from: a  reason: collision with root package name */
        volatile IFaceSwapEngine f6210a = b.d().createFaceSwapEngine();

        public void deInitAndWait() {
            this.f6210a.deInitAndWait();
        }

        public EFaceSwapEngineOutput detect(Bitmap bitmap, Bitmap bitmap2) {
            return new EFaceSwapEngineOutput(this.f6210a.detect(bitmap, bitmap2));
        }

        public EFaceSwapEngineOutput detect(Bitmap bitmap, Bitmap bitmap2, float[] fArr, float[] fArr2) {
            return new EFaceSwapEngineOutput(this.f6210a.detect(bitmap, bitmap2, fArr, fArr2));
        }

        public void initAndWait(String str, String str2, final EIAipinInitAndWaitCallback eIAipinInitAndWaitCallback) {
            this.f6210a.initAndWait(str, str2, new IAipinInitAndWaitCallback() { // from class: com.xunmeng.pinduoduo.album.plugin.support.aipin.EAipinApiContainer.FaceSwapEngine.2
                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void initFailed(int i) {
                    eIAipinInitAndWaitCallback.initFailed(i);
                }

                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void initSuccess() {
                    eIAipinInitAndWaitCallback.initSuccess();
                }

                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void onDownload() {
                    eIAipinInitAndWaitCallback.onDownload();
                }
            });
        }

        public void preload(String str, String str2, final EIAipinInitAndWaitCallback eIAipinInitAndWaitCallback) {
            this.f6210a.preload(str, str2, new IAipinInitAndWaitCallback() { // from class: com.xunmeng.pinduoduo.album.plugin.support.aipin.EAipinApiContainer.FaceSwapEngine.1
                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void initFailed(int i) {
                    eIAipinInitAndWaitCallback.initFailed(i);
                }

                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void initSuccess() {
                    eIAipinInitAndWaitCallback.initSuccess();
                }

                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void onDownload() {
                }
            });
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class PhotoTagEngine {

        /* renamed from: a  reason: collision with root package name */
        volatile IPhotoTagEngine f6213a;

        public void preload(String str, boolean z) {
            if (this.f6213a instanceof PhotoTagPreload) {
                ((PhotoTagPreload) this.f6213a).preload(str, null, z);
            } else {
                this.f6213a.preload(str, null);
            }
        }

        public PhotoTagEngine(ApiContainer apiContainer) {
            this.f6213a = apiContainer.createPhotoTagEngine();
        }
    }

    public static void createAdvanceContainerAsync(long j, final ApiContainerCreateCallback apiContainerCreateCallback) {
        b.a(j, new b.a() { // from class: com.xunmeng.pinduoduo.album.plugin.support.aipin.EAipinApiContainer.1
            @Override // com.xunmeng.effect.a.b.a
            public void onFail(int i) {
                ApiContainerCreateCallback.this.onFail(i);
            }

            @Override // com.xunmeng.effect.a.b.a
            public void onSuccess(ApiContainer apiContainer, String str) {
                EAipinApiContainer eAipinApiContainer = new EAipinApiContainer();
                eAipinApiContainer.f6204a = apiContainer;
                ApiContainerCreateCallback.this.onSuccess(eAipinApiContainer, str);
            }
        });
    }

    public static int getEffectSdkVersion() {
        return com.xunmeng.pdd_av_foundation.chris_api.b.f3546a.getEffectSdkVersion();
    }

    public DetectManager createDetectManager() {
        return new DetectManager(this.f6204a);
    }

    public PhotoTagEngine createPhotoTagEngine() {
        return new PhotoTagEngine(this.f6204a);
    }

    public static void preload(String str) {
        com.xunmeng.effect.b.b.a().preload(str);
    }
}
