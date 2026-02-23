package com.xunmeng.pinduoduo.timeline.media_browser.component;

import android.app.Activity;
import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback;
import com.xunmeng.basiccomponent.irisinterface.downloader.c;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.share.ai;
import com.xunmeng.pinduoduo.social.common.component.AbsUiComponent;
import com.xunmeng.pinduoduo.social.common.component.Event;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.ReviewPicInfo;
import com.xunmeng.pinduoduo.social.common.media_browser.gb;
import com.xunmeng.pinduoduo.social.common.media_browser.gf;
import com.xunmeng.pinduoduo.social.common.util.bp;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.entity.MediaBrowserShareInfo;
import com.xunmeng.pinduoduo.timeline.media_browser.component.PxqShareComponent;
import com.xunmeng.pinduoduo.timeline.videoalbum.vo.Process;
import com.xunmeng.pinduoduo.util.ImString;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PxqShareComponent extends AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> {
    private com.xunmeng.basiccomponent.irisinterface.downloader.a<com.xunmeng.basiccomponent.irisinterface.downloader.d> irisCaller;
    private int pageIndex = 0;
    private List<String> videoSuffixList = null;
    private String videoSuffix = null;
    private List<String> imageSuffixList = null;
    private String imageSuffix = null;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.media_browser.component.PxqShareComponent$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 extends com.xunmeng.pinduoduo.share.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MediaBrowserShareInfo f23534a;

        AnonymousClass1(MediaBrowserShareInfo mediaBrowserShareInfo) {
            this.f23534a = mediaBrowserShareInfo;
        }

        @Override // com.xunmeng.pinduoduo.share.g, com.xunmeng.pinduoduo.share.u
        public void b(com.xunmeng.pinduoduo.share.w wVar) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075gg", "0");
        }

        @Override // com.xunmeng.pinduoduo.share.g, com.xunmeng.pinduoduo.share.u
        public void d(final AppShareChannel appShareChannel, com.xunmeng.pinduoduo.share.ai aiVar, final com.xunmeng.pinduoduo.share.v vVar) {
            PLog.logI("PxqShareComponent", "handleShareAction: onShare channel = " + appShareChannel, "0");
            Activity activity = PxqShareComponent.this.getActivity();
            final MediaBrowserShareInfo mediaBrowserShareInfo = this.f23534a;
            com.xunmeng.pinduoduo.social.common.util.bp.a("PxqShareComponent", activity, new bp.a(this, appShareChannel, mediaBrowserShareInfo, vVar) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.cb
                private final PxqShareComponent.AnonymousClass1 b;
                private final AppShareChannel c;
                private final MediaBrowserShareInfo d;
                private final com.xunmeng.pinduoduo.share.v e;

                @Override // com.xunmeng.pinduoduo.social.common.util.bp.a
                public void a() {
                    this.b.h(this.c, this.d, this.e);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = appShareChannel;
                    this.d = mediaBrowserShareInfo;
                    this.e = vVar;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void h(AppShareChannel appShareChannel, MediaBrowserShareInfo mediaBrowserShareInfo, com.xunmeng.pinduoduo.share.v vVar) {
            if (appShareChannel == AppShareChannel.T_WX || appShareChannel == AppShareChannel.T_SAVE_TO_GALLERY) {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(PxqShareComponent.this.getProps().m).h(cc.f23577a).h(cd.f23578a).f(ce.b);
                String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mediaBrowserShareInfo.getData()).h(cf.f23579a).j(null);
                boolean z = !TextUtils.isEmpty(str);
                if (!z) {
                    str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mediaBrowserShareInfo.getData()).h(cg.f23580a).j(null);
                }
                PxqShareComponent.this.handleDownloadFile(z, str, appShareChannel);
                vVar.h();
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.media_browser.component.PxqShareComponent$3  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass3 implements DownloadCallback<com.xunmeng.basiccomponent.irisinterface.downloader.d> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pinduoduo.timeline.media_browser.a.a f23535a;
        final /* synthetic */ AppShareChannel b;
        final /* synthetic */ String c;
        final /* synthetic */ boolean d;

        AnonymousClass3(com.xunmeng.pinduoduo.timeline.media_browser.a.a aVar, AppShareChannel appShareChannel, String str, boolean z) {
            this.f23535a = aVar;
            this.b = appShareChannel;
            this.c = str;
            this.d = z;
        }

        @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
        /* renamed from: f */
        public void onCompleted(com.xunmeng.basiccomponent.irisinterface.downloader.d dVar) {
            StorageApi.Params.FileType fileType;
            PLog.logI("PxqShareComponent", "downloadFile: downloadResponse = " + dVar, "0");
            if (dVar != null && dVar.f == 8 && !TextUtils.isEmpty(dVar.c)) {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f23535a).f(ci.b);
                String str = dVar.c;
                String str2 = this.c;
                if (this.d) {
                    fileType = StorageApi.Params.FileType.VIDEO;
                } else {
                    fileType = StorageApi.Params.FileType.IMAGE;
                }
                com.xunmeng.pinduoduo.social.common.util.av.c(str, str2, true, fileType);
                com.xunmeng.pinduoduo.social.common.util.av.d(dVar.c);
                PxqShareComponent.this.updateProgress(this.b, this.d, 100);
                PxqShareComponent.this.shareComplete(this.b, this.d);
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ge", "0");
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f23535a).f(ch.b);
            PxqShareComponent.this.shareFailure(this.b);
        }

        @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
        public void onProgress(long j, long j2) {
            float f;
            if (j2 > 0) {
                f = ((((float) j) * 1.0f) / ((float) j2)) * 100.0f;
            } else {
                f = 0.0f;
            }
            int i = (int) f;
            PLog.logI("PxqShareComponent", "downloadFile: progress = " + j + ", total = " + j2 + ", percent = " + i, "0");
            PxqShareComponent.this.updateProgress(this.b, this.d, i);
        }
    }

    private MediaBrowserShareInfo buildShareInfo() {
        MediaBrowserShareInfo mediaBrowserShareInfo = new MediaBrowserShareInfo();
        MediaBrowserShareInfo.Data data = new MediaBrowserShareInfo.Data();
        com.xunmeng.pinduoduo.app_base_photo_browser.c.b bVar = (com.xunmeng.pinduoduo.app_base_photo_browser.c.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().l).h(bi.f23561a).j(null);
        if (bVar instanceof gf) {
            Review.ReviewVideo reviewVideo = (Review.ReviewVideo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().g).h(bj.f23562a).j(null);
            if (reviewVideo == null || TextUtils.isEmpty(reviewVideo.getUrl())) {
                return null;
            }
            mediaBrowserShareInfo.setType(4);
            data.setLocalPath(false);
            data.setVideoPath(reviewVideo.getUrl());
            data.setVideoDuration(((gf) bVar).e() / 1000);
            data.setPreviewPhotoPath(reviewVideo.getCoverImageUrl());
            data.setPreviewPhotoWidth(com.xunmeng.pinduoduo.basekit.commonutil.b.a(reviewVideo.getCoverImageWidth()));
            data.setPreviewPhotoHeight(com.xunmeng.pinduoduo.basekit.commonutil.b.a(reviewVideo.getCoverImageHeight()));
        } else {
            final boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().g).h(bk.f23563a).h(bl.f23564a).j(false));
            ReviewPicInfo reviewPicInfo = (ReviewPicInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().g).h(bm.f23565a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(this, g) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.bn

                /* renamed from: a  reason: collision with root package name */
                private final PxqShareComponent f23566a;
                private final boolean b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return this.f23566a.lambda$buildShareInfo$7$PxqShareComponent(this.b, (List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23566a = this;
                    this.b = g;
                }
            }).j(null);
            if (reviewPicInfo == null || TextUtils.isEmpty(reviewPicInfo.getUrl())) {
                return null;
            }
            mediaBrowserShareInfo.setType(3);
            data.setLocalPath(false);
            data.setPhotoPath(reviewPicInfo.getUrl());
            data.setWidth(reviewPicInfo.getWidth());
            data.setHeight(reviewPicInfo.getHeight());
        }
        mediaBrowserShareInfo.setData(data);
        return mediaBrowserShareInfo;
    }

    private void ensureFile(File file) {
        final boolean h = StorageApi.h(file, "com.xunmeng.pinduoduo.timeline.media_browser.component.PxqShareComponent");
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(file.getParentFile()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(h) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.bt
            private final boolean b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                PxqShareComponent.lambda$ensureFile$12$PxqShareComponent(this.b, (File) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = h;
            }
        });
        com.xunmeng.pinduoduo.social.common.cleaner.e.f(file);
    }

    private String getDialogHintText(AppShareChannel appShareChannel, boolean z) {
        if (appShareChannel == AppShareChannel.T_WX) {
            if (z) {
                if (TextUtils.equals(getProps().b, "pxq_album_video")) {
                    return ImString.getString((int) R.string.app_timeline_wechat_share);
                }
                return ImString.getString((int) R.string.app_timeline_wechat_share_magic_video);
            }
            return ImString.getString((int) R.string.app_timeline_wechat_share_magic_photo);
        } else if (z) {
            if (TextUtils.equals(getProps().b, "pxq_album_video")) {
                return ImString.getString((int) R.string.app_timeline_album_video_end_text);
            }
            return ImString.getString((int) R.string.app_timeline_video_end_text);
        } else {
            return ImString.getString((int) R.string.app_timeline_photo_end_text);
        }
    }

    private String getImageSuffix() {
        String str = this.imageSuffix;
        if (str == null || TextUtils.isEmpty(str)) {
            this.imageSuffix = Configuration.getInstance().getConfiguration("timeline.media_browser_image_suffix_name", ".jpg");
        }
        return this.imageSuffix;
    }

    private List<String> getImageSuffixList() {
        List<String> list = this.imageSuffixList;
        if (list == null || com.xunmeng.pinduoduo.social.common.util.a.c(list)) {
            List<String> fromJson2List = JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("timeline.image_suffix_name", com.pushsdk.a.d), String.class);
            this.imageSuffixList = fromJson2List;
            if (com.xunmeng.pinduoduo.social.common.util.a.c(fromJson2List)) {
                this.imageSuffixList.add(".jpg");
                this.imageSuffixList.add(".png");
                this.imageSuffixList.add(".jpeg");
            }
        }
        return this.imageSuffixList;
    }

    private String getProgressMessage(AppShareChannel appShareChannel, boolean z) {
        if (z) {
            if (TextUtils.equals(getProps().b, "pxq_album_video")) {
                return ImString.getString((int) R.string.app_timeline_album_video_loading_text);
            }
            return ImString.getString((int) R.string.app_timeline_magic_video_loading_text);
        }
        return ImString.get(R.string.app_social_common_media_browser_save_photo);
    }

    private String getSaveFolderPath() {
        return StorageApi.o(SceneType.TIMELINE) + File.separator + "media_browser";
    }

    private String getVideoSuffix() {
        String str = this.videoSuffix;
        if (str == null || TextUtils.isEmpty(str)) {
            this.videoSuffix = Configuration.getInstance().getConfiguration("timeline.media_browser_video_suffix_name", ".mp4");
        }
        return this.videoSuffix;
    }

    private List<String> getVideoSuffixList() {
        List<String> list = this.videoSuffixList;
        if (list == null || com.xunmeng.pinduoduo.social.common.util.a.c(list)) {
            List<String> fromJson2List = JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("timeline.video_suffix_name", com.pushsdk.a.d), String.class);
            this.videoSuffixList = fromJson2List;
            if (com.xunmeng.pinduoduo.social.common.util.a.c(fromJson2List)) {
                this.videoSuffixList.add(".mp4");
            }
        }
        return this.videoSuffixList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$ensureFile$12$PxqShareComponent(boolean z, File file) {
        boolean a2 = com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.timeline.media_browser.component.PxqShareComponent#lambda$ensureFile$12$PxqShareComponent");
        PLog.logI("PxqShareComponent", "ensureFile: deleteResult = " + z + ", mkdirsResult = " + a2, "0");
    }

    public void downloadFile(boolean z, String str, AppShareChannel appShareChannel) {
        StorageApi.Params.FileType fileType;
        PLog.logI("PxqShareComponent", "downloadFile: downloadUrl = " + str, "0");
        if (!TextUtils.isEmpty(str) && str != null) {
            String fileName = getFileName(str, z);
            PLog.logI("PxqShareComponent", "downloadFile: fileName = " + fileName + ", downloadUrl = " + str, "0");
            StorageApi.Params.a z2 = StorageApi.Params.p().v(fileName).z(SceneType.TIMELINE);
            if (z) {
                fileType = StorageApi.Params.FileType.VIDEO;
            } else {
                fileType = StorageApi.Params.FileType.IMAGE;
            }
            if (StorageApi.m(z2.u(fileType).y(true).A())) {
                shareComplete(appShareChannel, z);
                return;
            }
            updateProgress(appShareChannel, z, 0);
            com.xunmeng.basiccomponent.irisinterface.downloader.c T = new c.a().A("pxq_media_browser").w(str).B(4).x(getSaveFolderPath()).y(fileName).T();
            com.xunmeng.pinduoduo.timeline.media_browser.a.a aVar = new com.xunmeng.pinduoduo.timeline.media_browser.a.a();
            aVar.a(Process.START, "init");
            com.xunmeng.basiccomponent.irisinterface.downloader.a<com.xunmeng.basiccomponent.irisinterface.downloader.d> c = com.xunmeng.basiccomponent.irisinterface.downloader.f.a().c(T);
            this.irisCaller = c;
            if (c == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075gx", "0");
                return;
            }
            ensureFile(new File(getSaveFolderPath() + File.separator + fileName));
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075gy", "0");
            this.irisCaller.a(new AnonymousClass3(aVar, appShareChannel, fileName, z));
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    protected void handleBroadcastEvent(Event event) {
        PLog.logI("PxqShareComponent", "handleBroadcastEvent: event = " + event, "0");
        if (TextUtils.equals("event_page_select", event.name)) {
            this.pageIndex = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(event.object).g(bq.f23569a).h(bu.f23572a).j(0));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ ReviewPicInfo lambda$buildShareInfo$7$PxqShareComponent(boolean z, List list) {
        int i;
        if (z) {
            i = this.pageIndex - 1;
        } else {
            i = this.pageIndex;
        }
        return (ReviewPicInfo) com.xunmeng.pinduoduo.social.common.util.a.h(list, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onComponentDestroy$1$PxqShareComponent(com.xunmeng.basiccomponent.irisinterface.downloader.a aVar) {
        this.irisCaller.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$shareFailure$11$PxqShareComponent(AppShareChannel appShareChannel) {
        int i;
        if (appShareChannel == AppShareChannel.T_WX) {
            i = R.string.app_social_common_media_browser_share_failure;
        } else {
            i = R.string.app_social_common_media_browser_save_failure;
        }
        dispatchSingleEvent(Event.obtain("event_share_failure", ImString.getString(i)));
    }

    public void updateProgress(final AppShareChannel appShareChannel, final boolean z, final int i) {
        com.xunmeng.pinduoduo.social.common.h.a.a(new Runnable(this, i, appShareChannel, z) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.bp

            /* renamed from: a  reason: collision with root package name */
            private final PxqShareComponent f23568a;
            private final int b;
            private final AppShareChannel c;
            private final boolean d;

            @Override // java.lang.Runnable
            public void run() {
                this.f23568a.lambda$updateProgress$9$PxqShareComponent(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23568a = this;
                this.b = i;
                this.c = appShareChannel;
                this.d = z;
            }
        }, "PxqShareComponent#updateProgress");
    }

    private String getFileName(String str, boolean z) {
        String imageSuffix;
        final String str2;
        List<String> imageSuffixList;
        String imageSuffix2;
        int i;
        if (!TextUtils.isEmpty(str) && str != null && !com.xunmeng.pinduoduo.social.common.util.ci.U()) {
            int n = com.xunmeng.pinduoduo.aop_defensor.l.n(str, 47);
            if (n != -1 && (i = n + 1) < com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
                str2 = com.xunmeng.pinduoduo.aop_defensor.i.a(str, i);
            } else {
                str2 = str;
            }
            if (z) {
                imageSuffixList = getVideoSuffixList();
            } else {
                imageSuffixList = getImageSuffixList();
            }
            if (!com.xunmeng.pinduoduo.social.common.util.a.f(imageSuffixList, new com.xunmeng.pinduoduo.arch.foundation.a.d(str2) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.bo

                /* renamed from: a  reason: collision with root package name */
                private final String f23567a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return PxqShareComponent.lambda$getFileName$8$PxqShareComponent(this.f23567a, (String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23567a = str2;
                }
            })) {
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                if (z) {
                    imageSuffix2 = getVideoSuffix();
                } else {
                    imageSuffix2 = getImageSuffix();
                }
                sb.append(imageSuffix2);
                str2 = sb.toString();
            }
            PLog.logI("PxqShareComponent", "getFileName: downloadUrl = " + str + ", fileName = " + str2, "0");
            return str2;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(System.currentTimeMillis());
        if (z) {
            imageSuffix = getVideoSuffix();
        } else {
            imageSuffix = getImageSuffix();
        }
        sb2.append(imageSuffix);
        return sb2.toString();
    }

    private void handleShareAction() {
        MediaBrowserShareInfo buildShareInfo = buildShareInfo();
        if (buildShareInfo == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075gm", "0");
            return;
        }
        if (buildShareInfo.getType() == 4) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().m).h(bv.f23573a).h(bw.f23574a).f(bx.b);
        } else {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().m).h(by.f23575a).h(bz.f23576a).f(ca.b);
        }
        ai.b bVar = new ai.b();
        String json = JSONFormatUtils.toJson(buildShareInfo);
        if (!TextUtils.isEmpty(json)) {
            bVar.r(com.xunmeng.pinduoduo.timeline.share.e.a.k(json));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(AppShareChannel.T_WX);
        arrayList.add(AppShareChannel.T_SAVE_TO_GALLERY);
        ShareService.getInstance().showSharePopup(this.mContext, bVar.A(), arrayList, new AnonymousClass1(buildShareInfo), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$getFileName$8$PxqShareComponent(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && str.endsWith(str2)) {
            return true;
        }
        return false;
    }

    public void handleDownloadFile(final boolean z, final String str, final AppShareChannel appShareChannel) {
        com.xunmeng.pinduoduo.app_base_photo_browser.c.b bVar = (com.xunmeng.pinduoduo.app_base_photo_browser.c.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().l).h(bg.f23559a).j(null);
        if (bVar instanceof gb) {
            PhotoBrowserItemEntity photoBrowserItemEntity = (PhotoBrowserItemEntity) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().l).h(bh.f23560a).j(null);
            if (photoBrowserItemEntity != null && photoBrowserItemEntity.getItemConfig() != null && !TextUtils.isEmpty(photoBrowserItemEntity.getItemConfig().getEffectInfo())) {
                gb gbVar = (gb) bVar;
                String str2 = gbVar.z;
                final String fileName = getFileName(str2, true);
                PLog.logI("PxqShareComponent", "handleDownloadFile: photoUrl = " + str2 + ", fileName = " + fileName, "0");
                if (StorageApi.m(StorageApi.Params.p().v(fileName).z(SceneType.TIMELINE).u(StorageApi.Params.FileType.VIDEO).y(true).A())) {
                    shareComplete(appShareChannel, z);
                    return;
                }
                String str3 = getSaveFolderPath() + File.separator + fileName;
                ensureFile(new File(str3));
                updateProgress(appShareChannel, false, 0);
                gbVar.o(ThreadBiz.PXQ, str3, new com.xunmeng.pinduoduo.app_base_photo_browser.d.b() { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.PxqShareComponent.2
                    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.d.b
                    public void a(File file) {
                        PLog.logI("PxqShareComponent", "handleDownloadFile: holderSaveEffectSucceed target = " + file, "0");
                        if (file != null && com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
                            com.xunmeng.pinduoduo.social.common.util.av.a(file.getAbsolutePath(), fileName, true);
                            com.xunmeng.pinduoduo.social.common.util.av.d(file.getAbsolutePath());
                            PxqShareComponent.this.updateProgress(appShareChannel, false, 100);
                            PxqShareComponent.this.shareComplete(appShareChannel, false);
                            return;
                        }
                        PxqShareComponent.this.downloadFile(z, str, appShareChannel);
                    }

                    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.d.b
                    public void b(String str4) {
                        PLog.logI("PxqShareComponent", "handleDownloadFile: holderSaveEffectFailed errorMsg = " + str4, "0");
                        PxqShareComponent.this.downloadFile(z, str, appShareChannel);
                    }

                    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.d.b
                    public void c(String str4, String str5) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075gf", "0");
                        PxqShareComponent.this.downloadFile(z, str, appShareChannel);
                    }
                });
                return;
            }
            return;
        }
        downloadFile(z, str, appShareChannel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$shareComplete$10$PxqShareComponent(AppShareChannel appShareChannel, boolean z) {
        dispatchSingleEvent(Event.obtain("event_share_complete", getDialogHintText(appShareChannel, z)).addExtInfo("share_channel_type", appShareChannel));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$updateProgress$9$PxqShareComponent(int i, AppShareChannel appShareChannel, boolean z) {
        if (isContextValid()) {
            dispatchSingleEvent(Event.obtain("event_share_progress", Integer.valueOf(i)).addExtInfo("progress_message", getProgressMessage(appShareChannel, z)).addExtInfo("share_channel_type", appShareChannel));
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public void onComponentCreate(Context context, View view, com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        super.onComponentCreate(context, view, (View) aVar);
        FlexibleIconView flexibleIconView = new FlexibleIconView(context);
        flexibleIconView.setLayoutParams(new ViewGroup.LayoutParams(ScreenUtil.dip2px(32.0f), ScreenUtil.dip2px(32.0f)));
        flexibleIconView.setGravity(17);
        flexibleIconView.setText(R.string.app_timeline_video_share);
        flexibleIconView.setTextSize(1, 20.0f);
        flexibleIconView.getRender().aN().a(ContextCompat.getColor(context, R.color.pdd_res_0x7f060086)).b(ContextCompat.getColor(context, R.color.pdd_res_0x7f06021b)).c();
        ((ViewGroup) view).addView(flexibleIconView);
        this.mUiView = flexibleIconView;
        flexibleIconView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.be

            /* renamed from: a  reason: collision with root package name */
            private final PxqShareComponent f23558a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23558a.lambda$onComponentCreate$0$PxqShareComponent(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23558a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsLifecycleUiComponent
    public void onComponentDestroy() {
        super.onComponentDestroy();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.irisCaller).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.bf
            private final PxqShareComponent b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.lambda$onComponentDestroy$1$PxqShareComponent((com.xunmeng.basiccomponent.irisinterface.downloader.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    public void shareComplete(final AppShareChannel appShareChannel, final boolean z) {
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "PxqShareComponent#shareComplete", new Runnable(this, appShareChannel, z) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.br

            /* renamed from: a  reason: collision with root package name */
            private final PxqShareComponent f23570a;
            private final AppShareChannel b;
            private final boolean c;

            @Override // java.lang.Runnable
            public void run() {
                this.f23570a.lambda$shareComplete$10$PxqShareComponent(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23570a = this;
                this.b = appShareChannel;
                this.c = z;
            }
        }, 100L);
    }

    public void shareFailure(final AppShareChannel appShareChannel) {
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "PxqShareComponent#shareFailure", new Runnable(this, appShareChannel) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.bs

            /* renamed from: a  reason: collision with root package name */
            private final PxqShareComponent f23571a;
            private final AppShareChannel b;

            @Override // java.lang.Runnable
            public void run() {
                this.f23571a.lambda$shareFailure$11$PxqShareComponent(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23571a = this;
                this.b = appShareChannel;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$handleBroadcastEvent$2$PxqShareComponent(Object obj) {
        return obj instanceof Integer;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Integer lambda$handleBroadcastEvent$3$PxqShareComponent(Object obj) {
        return (Integer) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onComponentCreate$0$PxqShareComponent(View view) {
        handleShareAction();
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.b
    public String getName() {
        return "ShareComponent";
    }
}
