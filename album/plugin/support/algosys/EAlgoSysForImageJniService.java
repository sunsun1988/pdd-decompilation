package com.xunmeng.pinduoduo.album.plugin.support.algosys;

import android.content.Context;
import com.android.efix.a;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.effect.render_engine_sdk.algo_system.b;
import com.xunmeng.effect.render_engine_sdk.algo_system.model.ImageAnalysisInfo;
import com.xunmeng.effect.render_engine_sdk.algo_system.model.OCRDetectInfo;
import com.xunmeng.effect.render_engine_sdk.algo_system.model.SingleAlgoDetectResult;
import com.xunmeng.pinduoduo.album.plugin.support.aipin.EFaceEngineOutput;
import com.xunmeng.pinduoduo.album.plugin.support.algosys.model.EAlgoSysDetectInfo;
import com.xunmeng.pinduoduo.album.plugin.support.algosys.model.EImageAnalysisInfo;
import com.xunmeng.pinduoduo.album.plugin.support.algosys.model.EOCRDetectInfo;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EAlgoSysForImageJniService {
    public static a efixTag;

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.effect.render_engine_sdk.algo_system.a f6217a;
    private Context b;
    private String c;

    public EImageAnalysisInfo ImageAnalysis(EAlgoSysDetectInfo eAlgoSysDetectInfo) {
        ImageAnalysisInfo analysisSingleImage;
        e c = d.c(new Object[]{eAlgoSysDetectInfo}, this, efixTag, false, 20082);
        if (c.f1422a) {
            return (EImageAnalysisInfo) c.b;
        }
        com.xunmeng.effect.render_engine_sdk.algo_system.a aVar = this.f6217a;
        if (aVar == null || (analysisSingleImage = aVar.analysisSingleImage(eAlgoSysDetectInfo.convert())) == null) {
            return null;
        }
        EImageAnalysisInfo eImageAnalysisInfo = new EImageAnalysisInfo();
        eImageAnalysisInfo.errorCode = analysisSingleImage.errorCode;
        eImageAnalysisInfo.score = analysisSingleImage.score;
        return eImageAnalysisInfo;
    }

    public EOCRDetectInfo ImageOCR(EAlgoSysDetectInfo eAlgoSysDetectInfo) {
        OCRDetectInfo ocrSingleImage;
        e c = d.c(new Object[]{eAlgoSysDetectInfo}, this, efixTag, false, 20085);
        if (c.f1422a) {
            return (EOCRDetectInfo) c.b;
        }
        com.xunmeng.effect.render_engine_sdk.algo_system.a aVar = this.f6217a;
        if (aVar == null || (ocrSingleImage = aVar.ocrSingleImage(eAlgoSysDetectInfo.convert())) == null) {
            return null;
        }
        EOCRDetectInfo eOCRDetectInfo = new EOCRDetectInfo();
        eOCRDetectInfo.errorCode = ocrSingleImage.errorCode;
        eOCRDetectInfo.textCount = ocrSingleImage.textCount;
        return eOCRDetectInfo;
    }

    public void destroy() {
        com.xunmeng.effect.render_engine_sdk.algo_system.a aVar;
        if (d.c(new Object[0], this, efixTag, false, 20097).f1422a || (aVar = this.f6217a) == null) {
            return;
        }
        aVar.destroy();
    }

    public EFaceEngineOutput detect(EAlgoSysDetectInfo eAlgoSysDetectInfo) {
        SingleAlgoDetectResult detectSingleImage;
        e c = d.c(new Object[]{eAlgoSysDetectInfo}, this, efixTag, false, 20073);
        if (c.f1422a) {
            return (EFaceEngineOutput) c.b;
        }
        com.xunmeng.effect.render_engine_sdk.algo_system.a aVar = this.f6217a;
        if (aVar == null || (detectSingleImage = aVar.detectSingleImage(eAlgoSysDetectInfo.convert())) == null) {
            return null;
        }
        return EFaceEngineOutput.toFaceEngineOutput(detectSingleImage);
    }

    public EAlgoSysForImageJniService(Context context, String str) {
        this.b = context;
        this.c = str;
        this.f6217a = b.a(str);
    }
}
