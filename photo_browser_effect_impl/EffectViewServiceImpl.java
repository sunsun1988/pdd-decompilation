package com.xunmeng.pinduoduo.photo_browser_effect_impl;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.album.api.AlbumEngineFactory;
import com.xunmeng.pinduoduo.album.video.api.contracts.SaveListener;
import com.xunmeng.pinduoduo.album.video.api.entity.VideoFilterConfig;
import com.xunmeng.pinduoduo.album.video.api.exception.AlbumEngineException;
import com.xunmeng.pinduoduo.album.video.api.exception.ErrorCode;
import com.xunmeng.pinduoduo.album.video.api.services.IVideoFilterSaveService;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.photo_browser_effect_impl.widght.CombinedEffectView;
import com.xunmeng.pinduoduo.photo_browser_effect_service.EffectView;
import com.xunmeng.pinduoduo.photo_browser_effect_service.IEffectViewService;
import com.xunmeng.pinduoduo.photo_browser_effect_service.c;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class EffectViewServiceImpl implements IEffectViewService {
    private IVideoFilterSaveService mEffectSaveService;
    public String mLogTag = "IEffectViewService";
    private String mBusinessId = com.pushsdk.a.d;
    private final LinkedList<EffectView> mUsingEffectViews = new LinkedList<>();

    private IVideoFilterSaveService getEffectSaveService() {
        if (this.mEffectSaveService == null) {
            this.mEffectSaveService = AlbumEngineFactory.getVideoFilterSaveService();
        }
        return this.mEffectSaveService;
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.IEffectViewService
    public EffectView acquire(Context context) {
        Logger.logI(this.mLogTag, "\u0005\u00074n1", "0");
        CombinedEffectView combinedEffectView = new CombinedEffectView(context);
        combinedEffectView.setBusinessId(this.mBusinessId);
        this.mUsingEffectViews.add(combinedEffectView);
        return combinedEffectView;
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.IEffectViewService
    public void pauseAll() {
        Logger.logI(this.mLogTag, "\u0005\u00074n5", "0");
        Iterator<EffectView> it = this.mUsingEffectViews.iterator();
        while (it.hasNext()) {
            EffectView next = it.next();
            if (next != null) {
                next.j();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.IEffectViewService
    public void pauseExcept(EffectView effectView) {
        Logger.logI(this.mLogTag, "\u0005\u00074n4", "0");
        Iterator<EffectView> it = this.mUsingEffectViews.iterator();
        while (it.hasNext()) {
            EffectView next = it.next();
            if (next != null && effectView != next) {
                next.j();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.IEffectViewService
    public void recycle(EffectView effectView) {
        if (this.mUsingEffectViews.contains(effectView)) {
            Logger.logI(this.mLogTag, "\u0005\u00074n2", "0");
            effectView.l();
            this.mUsingEffectViews.remove(effectView);
            return;
        }
        Logger.logE(this.mLogTag, "\u0005\u00074n3", "0");
        effectView.l();
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.IEffectViewService
    public void release() {
        Logger.logI(this.mLogTag, "\u0005\u00074n6", "0");
        LinkedList<EffectView> linkedList = this.mUsingEffectViews;
        Iterator<EffectView> it = linkedList.iterator();
        while (it.hasNext()) {
            EffectView next = it.next();
            if (next != null) {
                next.l();
            }
        }
        linkedList.clear();
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.IEffectViewService
    public void setBusinessId(String str) {
        this.mBusinessId = str;
        this.mLogTag = "IEffectViewService#" + str;
    }

    public boolean cuzDenied(AlbumEngineException albumEngineException) {
        ErrorCode code = albumEngineException.getCode();
        if (ErrorCode.VIDEO_FILTER_ANDROID_VERSION_LIMITED == code || ErrorCode.VIDEO_FILTER_INVALID_PARAMETER == code) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$saveEffect$0$EffectViewServiceImpl(final String str, final c cVar, final String str2, String str3) {
        File downloadOnly = GlideUtils.with(NewBaseApplication.getContext()).load(str).downloadOnly();
        if (downloadOnly == null) {
            if (cVar != null) {
                cVar.al("Save image failed: imageUrl=" + str);
                return;
            }
            return;
        }
        getEffectSaveService().saveVideo(new VideoFilterConfig.Builder().setBizType(this.mBusinessId).setDownloadConfigJson(str2).setImagePath(downloadOnly.getAbsolutePath()).setOutputPath(str3).build(), new SaveListener() { // from class: com.xunmeng.pinduoduo.photo_browser_effect_impl.EffectViewServiceImpl.1
            @Override // com.xunmeng.pinduoduo.album.video.api.contracts.SaveListener
            public void onSaveFailed(AlbumEngineException albumEngineException, String str4, JSONObject jSONObject) {
                String str5 = "Save effect failed: effectInfo=" + str2;
                if (albumEngineException != null) {
                    str5 = str5 + ", exception=" + albumEngineException.toString();
                    Logger.logE(EffectViewServiceImpl.this.mLogTag, "saveEffect#onSaveFailed: " + str5, "0");
                    if (EffectViewServiceImpl.this.cuzDenied(albumEngineException)) {
                        c cVar2 = cVar;
                        if (cVar2 != null) {
                            cVar2.am(str, str2);
                            return;
                        }
                        return;
                    }
                }
                c cVar3 = cVar;
                if (cVar3 != null) {
                    cVar3.al(str5);
                }
            }

            @Override // com.xunmeng.pinduoduo.album.video.api.contracts.SaveListener
            public void onSaved(String str4, File file, JSONObject jSONObject) {
                String str5 = EffectViewServiceImpl.this.mLogTag;
                Logger.logI(str5, "saveEffect#onSaved codecType=" + str4, "0");
                c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.ak(file);
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.photo_browser_effect_service.IEffectViewService
    public void saveEffect(ThreadBiz threadBiz, final String str, final String str2, final String str3, final c cVar) {
        ThreadPool.getInstance().ioTask(threadBiz, "IEffectViewService#saveEffect", new Runnable(this, str, cVar, str2, str3) { // from class: com.xunmeng.pinduoduo.photo_browser_effect_impl.a

            /* renamed from: a  reason: collision with root package name */
            private final EffectViewServiceImpl f19240a;
            private final String b;
            private final c c;
            private final String d;
            private final String e;

            @Override // java.lang.Runnable
            public void run() {
                this.f19240a.lambda$saveEffect$0$EffectViewServiceImpl(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19240a = this;
                this.b = str;
                this.c = cVar;
                this.d = str2;
                this.e = str3;
            }
        });
    }
}
