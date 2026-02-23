package com.xunmeng.pinduoduo.comment.f;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.album.api.AlbumEngineFactory;
import com.xunmeng.pinduoduo.album.video.api.contracts.SaveListener;
import com.xunmeng.pinduoduo.album.video.api.entity.VideoFilterConfig;
import com.xunmeng.pinduoduo.album.video.api.exception.AlbumEngineException;
import com.xunmeng.pinduoduo.album.video.api.exception.ErrorCode;
import com.xunmeng.pinduoduo.comment_base.WorksTrackData;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.effect.base.api.support.def.EffectBiz;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.upload_base.entity.SelectVideoEntity;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n implements Runnable {
    private Map<String, WorksTrackData> c;
    private SelectVideoEntity d;
    private List<String> e;

    public void a(final String str, final boolean z, final boolean z2) {
        Logger.logI("Comment.SaveWorksToAlbumRunnable", "addFile2Album path:" + str + ", isVideo:" + z + ", needDelete:" + z2, "0");
        ThreadPool.getInstance().ioTask(ThreadBiz.Comment, "SaveWorksToAlbumRunnable#SaveWorksToAlbumRunnable", new Runnable() { // from class: com.xunmeng.pinduoduo.comment.f.n.2
            @Override // java.lang.Runnable
            public void run() {
                n.this.b(str, z, z2);
            }
        });
    }

    @Override // java.lang.Runnable
    public void run() {
        List<String> list;
        boolean z;
        int i = 0;
        for (final String str : this.c.keySet()) {
            WorksTrackData worksTrackData = (WorksTrackData) com.xunmeng.pinduoduo.aop_defensor.l.h(this.c, str);
            if (worksTrackData != null && !f(worksTrackData.getSourceType())) {
                SelectVideoEntity selectVideoEntity = this.d;
                if (selectVideoEntity != null && TextUtils.equals(selectVideoEntity.getPath(), str)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && worksTrackData.isEffectFilter()) {
                    int i2 = i + 1;
                    final String e = com.xunmeng.pinduoduo.comment_base.c.e.e(i);
                    VideoFilterConfig.Builder builder = new VideoFilterConfig.Builder();
                    builder.setImagePath(str);
                    builder.setDownloadConfigJson(worksTrackData.getEffectInfo());
                    builder.setOutputPath(e);
                    builder.setBizType(EffectBiz.EVALUATION.PUBLISH.VALUE);
                    Logger.logI("Comment.SaveWorksToAlbumRunnable", "img path:" + str + ", output path:" + e, "0");
                    AlbumEngineFactory.getVideoFilterSaveService().saveVideo(builder.build(), new SaveListener() { // from class: com.xunmeng.pinduoduo.comment.f.n.1
                        @Override // com.xunmeng.pinduoduo.album.video.api.contracts.SaveListener
                        public void onSaveFailed(AlbumEngineException albumEngineException, String str2, JSONObject jSONObject) {
                            String str3;
                            ErrorCode code;
                            super.onSaveFailed(albumEngineException, str2, jSONObject);
                            StringBuilder sb = new StringBuilder();
                            sb.append("onSaveFailed: ");
                            if (jSONObject != null) {
                                str3 = jSONObject.toString();
                            } else {
                                str3 = com.pushsdk.a.d;
                            }
                            sb.append(str3);
                            Logger.logI("Comment.SaveWorksToAlbumRunnable", sb.toString(), "0");
                            if (albumEngineException != null && (code = albumEngineException.getCode()) != null && code.getCode() == ErrorCode.VIDEO_FILTER_ANDROID_VERSION_LIMITED.getCode()) {
                                n.this.a(str, false, false);
                            }
                        }

                        @Override // com.xunmeng.pinduoduo.album.video.api.contracts.SaveListener
                        public void onSaved(String str2, File file, JSONObject jSONObject) {
                            String str3;
                            super.onSaved(str2, file, jSONObject);
                            StringBuilder sb = new StringBuilder();
                            sb.append("onSaved: ");
                            if (jSONObject != null) {
                                str3 = jSONObject.toString();
                            } else {
                                str3 = com.pushsdk.a.d;
                            }
                            sb.append(str3);
                            Logger.logI("Comment.SaveWorksToAlbumRunnable", sb.toString(), "0");
                            n.this.a(e, true, true);
                        }
                    });
                    i = i2;
                } else {
                    a(str, z, false);
                }
            }
        }
        if (a.u() && (list = this.e) != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.comment_base.c.e.k((String) V.next());
            }
        }
    }

    public n(Map<String, WorksTrackData> map, SelectVideoEntity selectVideoEntity, List<String> list) {
        this.c = map;
        this.d = selectVideoEntity;
        this.e = list;
    }

    private boolean f(String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.equals("1", str) && !TextUtils.equals(GalerieService.APPID_C, str)) {
            return false;
        }
        return true;
    }

    public void b(final String str, boolean z, final boolean z2) {
        String str2;
        StorageApi.Params.FileType fileType;
        StorageApi.Params.a x = StorageApi.Params.p().q(new File(str)).z(SceneType.COMMENT).x(true);
        if (z) {
            str2 = ".mp4";
        } else {
            str2 = ".jpg";
        }
        StorageApi.Params.a w = x.w(str2);
        if (z) {
            fileType = StorageApi.Params.FileType.VIDEO;
        } else {
            fileType = StorageApi.Params.FileType.IMAGE;
        }
        StorageApi.l(w.u(fileType).y(false).A(), new com.xunmeng.pinduoduo.sensitive_api.storage.e() { // from class: com.xunmeng.pinduoduo.comment.f.n.3
            @Override // com.xunmeng.pinduoduo.sensitive_api.storage.e
            public void a(int i) {
                Logger.logI("Comment.SaveWorksToAlbumRunnable", "saveWorksToAlbum result: " + i, "0");
                if (z2) {
                    com.xunmeng.pinduoduo.comment_base.c.e.k(str);
                }
            }
        });
    }
}
