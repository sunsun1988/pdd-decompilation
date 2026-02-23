package com.xunmeng.pinduoduo.video_helper.upload;

import android.text.TextUtils;
import com.xunmeng.pdd_av_foundation.av_converter.controller.VideoMaker;
import com.xunmeng.pdd_av_foundation.av_converter.controller.VideoMakerBuilder;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.upload_base.a.a;
import com.xunmeng.pinduoduo.upload_base.interfaces.ICompressVideoService;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class VideoUploadServiceImpl implements ICompressVideoService {
    @Override // com.xunmeng.pinduoduo.upload_base.interfaces.ICompressVideoService
    public boolean compressVideo(String str, String str2, String str3, final a aVar) {
        return TextUtils.equals(VideoMakerBuilder.createDefaultBuilder(NewBaseApplication.b, str).setProgressListener(new VideoMaker.VideoMakerProgressListener() { // from class: com.xunmeng.pinduoduo.video_helper.upload.VideoUploadServiceImpl.1
            @Override // com.xunmeng.pdd_av_foundation.av_converter.controller.VideoMaker.VideoMakerProgressListener
            public void onProgress(float f) {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.e(f);
                }
            }
        }).makeVideo(str2, str3), str3);
    }
}
