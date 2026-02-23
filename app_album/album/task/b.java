package com.xunmeng.pinduoduo.app_album.album.task;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.common.upload.b.e;
import com.xunmeng.pinduoduo.common.upload.entity.d;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.upload_base.entity.VideoUploadEntity;
import com.xunmeng.pinduoduo.upload_base.interfaces.ICompressVideoService;
import com.xunmeng.pinduoduo.upload_base.interfaces.c;
import com.xunmeng.router.Router;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends com.xunmeng.pinduoduo.av.a implements com.xunmeng.pinduoduo.upload_base.a.a {
    private long D;

    /* renamed from: a  reason: collision with root package name */
    public String f6898a;
    private com.xunmeng.pinduoduo.app_album.album.interfaces.a l;
    private VideoUploadEntity m;
    private com.xunmeng.pinduoduo.upload_base.interfaces.a n;
    private String o;
    private boolean p;
    private d q;
    private a r;
    private com.xunmeng.pinduoduo.av.b s;
    private String t;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.av.a
    /* renamed from: c */
    public Object[] b(Object[] objArr) {
        Object[] objArr2 = new Object[1];
        String E = E(this.m);
        if (!TextUtils.isEmpty(E)) {
            Logger.logD("AlbumUploadVideoTask", "execute: " + E, "0");
        }
        return objArr2;
    }

    public b(String str, boolean z, VideoUploadEntity videoUploadEntity, com.xunmeng.pinduoduo.app_album.album.interfaces.a aVar, com.xunmeng.pinduoduo.upload_base.interfaces.a aVar2) {
        super("upload_video");
        this.p = true;
        this.q = null;
        this.D = com.xunmeng.pinduoduo.basekit.commonutil.b.b(Configuration.getInstance().getConfiguration("timeline.social_video_upload_max_time", GalerieService.APPID_C));
        this.p = z;
        this.m = videoUploadEntity;
        this.l = aVar;
        this.n = aVar2;
        this.o = str;
    }

    private String E(VideoUploadEntity videoUploadEntity) {
        if (videoUploadEntity == null) {
            return com.pushsdk.a.d;
        }
        Logger.logI("AlbumUploadVideoTask", " is need compress " + this.p, "0");
        if (this.p) {
            G(videoUploadEntity, this);
        }
        F();
        return com.pushsdk.a.d;
    }

    private void F() {
        CountDownLatch countDownLatch = new CountDownLatch(2);
        H(this.m, countDownLatch);
        I(this.m, countDownLatch);
        try {
            countDownLatch.await(this.D, TimeUnit.MINUTES);
            if (TextUtils.isEmpty(this.m.getCoverUrl())) {
                this.m.setErrorCode(10004);
                this.l.d(this.m);
            } else if (TextUtils.isEmpty(this.m.getDownloadUrl())) {
                countDownLatch.countDown();
                this.l.d(this.m);
            } else {
                Logger.logI("AlbumUploadVideoTask", "noNeedWaitTranscode.video download url:" + this.m.getDownloadUrl(), "0");
                if (this.m.isHasCompress()) {
                    StorageApi.h(new File(this.m.getLocalPath()), "com.xunmeng.pinduoduo.upload.task.UploadVideoTask");
                }
                if (!TextUtils.isEmpty(this.t)) {
                    StorageApi.h(new File(this.t), "com.xunmeng.pinduoduo.upload.task.UploadVideoTask");
                }
                this.l.c(this.m, this.f6898a);
            }
        } catch (InterruptedException e) {
            Logger.logW("AlbumUploadVideoTask", "count down await error " + e, "0");
            this.m.setErrorCode(10005);
            this.l.d(this.m);
        }
    }

    private void H(final VideoUploadEntity videoUploadEntity, final CountDownLatch countDownLatch) {
        if (videoUploadEntity == null) {
            countDownLatch.countDown();
            return;
        }
        final String f = f(videoUploadEntity);
        if (TextUtils.isEmpty(f)) {
            countDownLatch.countDown();
            return;
        }
        this.s = new com.xunmeng.pinduoduo.av.b(ThreadBiz.Album);
        com.xunmeng.pinduoduo.upload_base.entity.a aVar = new com.xunmeng.pinduoduo.upload_base.entity.a();
        aVar.setBucket(videoUploadEntity.getCoverImageBucket());
        aVar.setContent(f);
        a aVar2 = new a("upload_video_cover_image", Collections.singletonList(aVar), new com.xunmeng.pinduoduo.upload_base.interfaces.b() { // from class: com.xunmeng.pinduoduo.app_album.album.task.b.1
            @Override // com.xunmeng.pinduoduo.upload_base.interfaces.b
            public void an(com.xunmeng.pinduoduo.upload_base.entity.a aVar3, int i) {
                countDownLatch.countDown();
            }

            @Override // com.xunmeng.pinduoduo.upload_base.interfaces.b
            public void ao(com.xunmeng.pinduoduo.upload_base.entity.a aVar3) {
                videoUploadEntity.setCoverUrl(aVar3.getUrl());
                videoUploadEntity.setCoverImageHeight(aVar3.getSize().getHeight());
                videoUploadEntity.setCoverImageWidth(aVar3.getSize().getWidth());
                Logger.logI("AlbumUploadVideoTask", "cover image url is " + aVar3.getUrl() + " size is " + aVar3.getSize(), "0");
                countDownLatch.countDown();
                b.this.k(f);
            }
        }, videoUploadEntity.getCoverUploadExtension());
        this.r = aVar2;
        this.s.a(aVar2, new Object[0]);
    }

    private void I(final VideoUploadEntity videoUploadEntity, final CountDownLatch countDownLatch) {
        if (videoUploadEntity == null) {
            countDownLatch.countDown();
            return;
        }
        String J = J(videoUploadEntity);
        if (TextUtils.isEmpty(J)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Z4", "0");
            countDownLatch.countDown();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Z5", "0");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Za", "0");
        GalerieService.getInstance().asyncVideoUpload(d.a.M().T(true).W(videoUploadEntity.getBucket()).X("video/mp4").V(J).ag(new e() { // from class: com.xunmeng.pinduoduo.app_album.album.task.b.2
            @Override // com.xunmeng.pinduoduo.common.upload.b.e
            public void c(long j, long j2, d dVar) {
                c callback = videoUploadEntity.getCallback();
                if (callback != null) {
                    callback.b(j, j2, (((float) j) * 1.0f) / ((float) j2));
                }
            }

            @Override // com.xunmeng.pinduoduo.common.upload.b.e
            public void d(int i, String str, d dVar, String str2) {
                videoUploadEntity.setErrorCode(i);
                videoUploadEntity.setErrorMSg(str);
                videoUploadEntity.setDownloadUrl(dVar.bY());
                b.this.f6898a = dVar.cc();
                countDownLatch.countDown();
            }

            @Override // com.xunmeng.pinduoduo.common.upload.b.e
            public void b(d dVar) {
            }
        }).N());
    }

    public String d(String str) {
        String a2 = i.a(str, l.o(str, "/") + 1);
        String b = i.b(a2, 0, l.o(a2, "."));
        String a3 = i.a(a2, l.o(a2, "."));
        File p = StorageApi.p(SceneType.VIDEO_COMPRESS_TEMP);
        return p.getAbsolutePath() + File.separator + b + "_c_" + System.currentTimeMillis() + a3;
    }

    @Override // com.xunmeng.pinduoduo.upload_base.a.a
    public void e(float f) {
        Logger.logD("AlbumUploadVideoTask", "percent: " + f, "0");
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00b4: MOVE  (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:27:0x00b4 */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String f(com.xunmeng.pinduoduo.upload_base.entity.VideoUploadEntity r10) {
        /*
            r9 = this;
            java.lang.String r0 = "0"
            java.lang.String r1 = "AlbumUploadVideoTask"
            java.lang.String r2 = r9.J(r10)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            r4 = 0
            if (r3 == 0) goto L10
            return r4
        L10:
            r3 = 29
            android.media.MediaMetadataRetriever r5 = new android.media.MediaMetadataRetriever     // Catch: java.lang.Throwable -> Lb8 java.lang.Exception -> Lba
            r5.<init>()     // Catch: java.lang.Throwable -> Lb8 java.lang.Exception -> Lba
            r5.setDataSource(r2)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            r6 = 18
            java.lang.String r6 = r5.extractMetadata(r6)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            float r6 = com.xunmeng.pinduoduo.basekit.commonutil.b.c(r6)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            int r6 = (int) r6     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            r10.setVideoWidth(r6)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            r6 = 19
            java.lang.String r6 = r5.extractMetadata(r6)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            float r6 = com.xunmeng.pinduoduo.basekit.commonutil.b.c(r6)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            int r6 = (int) r6     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            r10.setVideoHeight(r6)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            r6 = 9
            java.lang.String r6 = r5.extractMetadata(r6)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            float r6 = com.xunmeng.pinduoduo.basekit.commonutil.b.c(r6)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            int r6 = (int) r6     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            r10.setDuration(r6)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            r6.<init>(r2)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            boolean r2 = r6.exists()     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            if (r2 == 0) goto L5c
            boolean r2 = r6.isFile()     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            if (r2 == 0) goto L5c
            long r6 = r6.length()     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            r10.setVideoSize(r6)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
        L5c:
            r6 = 0
            r10 = 2
            android.graphics.Bitmap r10 = r5.getFrameAtTime(r6, r10)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            if (r10 != 0) goto L69
            android.graphics.Bitmap r10 = r5.getFrameAtTime()     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
        L69:
            if (r10 == 0) goto L92
            java.lang.String r2 = r9.i()     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            r6.<init>()     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            r6.append(r7)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            java.lang.String r7 = ".jpeg"
            r6.append(r7)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            java.lang.String r2 = r9.h(r10, r2, r6)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            boolean r6 = r10.isRecycled()     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            if (r6 != 0) goto L93
            r10.recycle()     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            goto L93
        L92:
            r2 = r4
        L93:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            r10.<init>()     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            java.lang.String r6 = "parseVideoAndMakeCoverImage.cover image path:"
            r10.append(r6)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            r10.append(r2)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            com.xunmeng.core.log.Logger.logI(r1, r10, r0)     // Catch: java.lang.Throwable -> Lb3 java.lang.Exception -> Lb6
            int r10 = android.os.Build.VERSION.SDK_INT
            if (r10 < r3) goto Laf
            r5.close()
            goto Lb2
        Laf:
            r5.release()
        Lb2:
            return r2
        Lb3:
            r10 = move-exception
            r4 = r5
            goto Lde
        Lb6:
            r10 = move-exception
            goto Lbc
        Lb8:
            r10 = move-exception
            goto Lde
        Lba:
            r10 = move-exception
            r5 = r4
        Lbc:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb3
            r2.<init>()     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r6 = "makeCoverImageFail"
            r2.append(r6)     // Catch: java.lang.Throwable -> Lb3
            r2.append(r10)     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r10 = r2.toString()     // Catch: java.lang.Throwable -> Lb3
            com.xunmeng.core.log.Logger.logW(r1, r10, r0)     // Catch: java.lang.Throwable -> Lb3
            if (r5 == 0) goto Ldd
            int r10 = android.os.Build.VERSION.SDK_INT
            if (r10 < r3) goto Lda
            r5.close()
            goto Ldd
        Lda:
            r5.release()
        Ldd:
            return r4
        Lde:
            if (r4 == 0) goto Leb
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r3) goto Le8
            r4.close()
            goto Leb
        Le8:
            r4.release()
        Leb:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_album.album.task.b.f(com.xunmeng.pinduoduo.upload_base.entity.VideoUploadEntity):java.lang.String");
    }

    public String h(Bitmap bitmap, String str, String str2) {
        if (bitmap == null) {
            return com.pushsdk.a.d;
        }
        File file = new File(str);
        if (!l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.b(file, "com.xunmeng.pinduoduo.app_album.album.task.AlbumUploadVideoTask#saveImage");
        }
        File file2 = new File(file, str2);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return file2.getAbsolutePath();
    }

    public String i() {
        File p = StorageApi.p(SceneType.SAVE_IMAGE);
        if (!l.G(p)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(p, "com.xunmeng.pinduoduo.app_album.album.task.AlbumUploadVideoTask#getCoverImageParentPath");
        }
        return p.getAbsolutePath();
    }

    private void G(VideoUploadEntity videoUploadEntity, com.xunmeng.pinduoduo.upload_base.a.a aVar) {
        String J = J(videoUploadEntity);
        String d = d(J);
        Logger.logI("AlbumUploadVideoTask", "localPath is " + J + " \ncompressPath is " + d, "0");
        com.xunmeng.pinduoduo.upload_base.interfaces.a aVar2 = this.n;
        if (aVar2 != null) {
            aVar2.a();
        }
        ICompressVideoService iCompressVideoService = (ICompressVideoService) Router.build("ICompressVideoService").getModuleService(ICompressVideoService.class);
        if (d != null && iCompressVideoService.compressVideo(this.o, J, d, aVar)) {
            videoUploadEntity.setLocalPath(d);
            videoUploadEntity.setHasCompress(true);
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071YG", "0");
            videoUploadEntity.setErrorCode(10003);
        }
        com.xunmeng.pinduoduo.upload_base.interfaces.a aVar3 = this.n;
        if (aVar3 != null) {
            aVar3.b();
        }
    }

    private String J(VideoUploadEntity videoUploadEntity) {
        String localPath = videoUploadEntity.getLocalPath();
        if (!TextUtils.isEmpty(this.t)) {
            return this.t;
        }
        if (!com.xunmeng.pinduoduo.sensitive_api.c.y(localPath)) {
            return localPath;
        }
        String w = com.xunmeng.pinduoduo.sensitive_api.c.w(localPath, new File(StorageApi.o(SceneType.APP_ALBUM) + File.separator + "videos" + File.separator + MD5Utils.digest(localPath) + ".mp4"), true);
        this.t = w;
        return w;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.av.a
    public void j() {
        a aVar;
        super.j();
        if (this.s != null && (aVar = this.r) != null) {
            aVar.y();
        }
    }

    public void k(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                File file = new File(str);
                if (file.exists()) {
                    StorageApi.h(file, "com.xunmeng.pinduoduo.upload.controller.UploadVideoQuickController");
                }
            } catch (Exception e) {
                Logger.logW("AlbumUploadVideoTask", "del cover temp file failed " + e, "0");
            }
        }
    }
}
