package com.xunmeng.pinduoduo.comment.f;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.comment.entity.CommentBaseMessage;
import com.xunmeng.pinduoduo.comment.entity.CommentCacheData;
import com.xunmeng.pinduoduo.comment_base.WorksTrackData;
import com.xunmeng.pinduoduo.interfaces.ILiveSceneService;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i {
    public static void a(final CommentCacheData commentCacheData) {
        if (TextUtils.isEmpty(commentCacheData.orderSN)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000739b", "0");
        } else {
            com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.Comment, "OrderCommentCacheModel#cacheCommentInfo", new Callable(commentCacheData) { // from class: com.xunmeng.pinduoduo.comment.f.j

                /* renamed from: a  reason: collision with root package name */
                private final CommentCacheData f13552a;

                @Override // java.util.concurrent.Callable
                public Object call() {
                    return i.m(this.f13552a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13552a = commentCacheData;
                }
            });
        }
    }

    public static void b(CommentCacheData commentCacheData, List<CommentBaseMessage> list, CommentBaseMessage commentBaseMessage) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                CommentBaseMessage commentBaseMessage2 = (CommentBaseMessage) V.next();
                if (commentBaseMessage2 != null && !TextUtils.isEmpty(commentBaseMessage2.getContent())) {
                    arrayList2.add(commentBaseMessage2.getContent());
                }
            }
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(commentCacheData.getImageInfo());
            while (V2.hasNext()) {
                CommentBaseMessage commentBaseMessage3 = (CommentBaseMessage) V2.next();
                if (commentBaseMessage3 != null && !TextUtils.isEmpty(commentBaseMessage3.getContent()) && !arrayList2.contains(commentBaseMessage3.getContent())) {
                    arrayList.add(commentBaseMessage3.getContent());
                }
            }
        } else {
            Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(commentCacheData.getImageInfo());
            while (V3.hasNext()) {
                CommentBaseMessage commentBaseMessage4 = (CommentBaseMessage) V3.next();
                if (commentBaseMessage4 != null && !TextUtils.isEmpty(commentBaseMessage4.getContent())) {
                    arrayList.add(commentBaseMessage4.getContent());
                }
            }
        }
        CommentBaseMessage commentBaseMessage5 = commentCacheData.videoInfo;
        if ((commentBaseMessage == null && commentBaseMessage5 != null) || (commentBaseMessage != null && commentBaseMessage5 != null && !TextUtils.equals(commentBaseMessage.getContent(), commentBaseMessage5.getContent()))) {
            arrayList.add(commentBaseMessage5.getContent());
            arrayList.add(commentBaseMessage5.getCoverLocalPath());
        }
        com.xunmeng.pinduoduo.comment_base.c.e.l(arrayList);
    }

    public static String g(MediaMetadataRetriever mediaMetadataRetriever) {
        String i;
        Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L, 2);
        if (frameAtTime != null) {
            if (a.o()) {
                i = com.xunmeng.pinduoduo.comment_base.c.e.j(frameAtTime);
            } else {
                i = com.xunmeng.pinduoduo.comment_base.c.e.i(frameAtTime, System.currentTimeMillis() + ".jpeg");
            }
            frameAtTime.recycle();
            return i;
        }
        return null;
    }

    public static void i(com.xunmeng.pinduoduo.comment.b.n nVar, com.xunmeng.pinduoduo.comment.c.d dVar, boolean z) {
        boolean z2;
        if (((ILiveSceneService) Router.build("ILiveSceneService").getModuleService(ILiveSceneService.class)).getLiveSettingsValue("setting_auto_save_album_enable") && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        Logger.logI("OrderCommentCacheModel", "saveWorksToAlbum:" + z2, "0");
        List<String> list = null;
        if (a.t() && (list = nVar.v()) != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.comment_base.a.o((String) V.next(), "deleteCache");
            }
        }
        if (z2) {
            Map<String, WorksTrackData> L = dVar.L();
            if (com.xunmeng.pinduoduo.aop_defensor.l.M(L) > 0) {
                ThreadPool.getInstance().ioTask(ThreadBiz.Comment, "BaseCommentFragment#saveWorksToAlbum", new n(L, dVar.v(), list));
            }
        } else if (a.u()) {
            com.xunmeng.pinduoduo.comment_base.c.e.l(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object j(com.xunmeng.pinduoduo.comment.interfaces.b bVar, com.xunmeng.pinduoduo.bolts.b bVar2) throws Exception {
        CommentCacheData commentCacheData;
        if (bVar2 != null && (commentCacheData = (CommentCacheData) bVar2.l()) != null) {
            bVar.ba(commentCacheData);
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object m(CommentCacheData commentCacheData) throws Exception {
        com.xunmeng.pinduoduo.comment_base.c.e.u(commentCacheData.orderSN);
        String json = JSONFormatUtils.toJson(commentCacheData);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073ag\u0005\u0007%s\u0005\u0007%s", "0", commentCacheData.orderSN, json);
        com.xunmeng.pinduoduo.comment_base.c.e.s(commentCacheData.orderSN, json);
        return null;
    }

    public static void c(final String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000739o", "0");
            return;
        }
        Logger.logI("OrderCommentCacheModel", "removeCacheInfo:" + str, "0");
        com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.Comment, "OrderCommentCacheModel#removeCacheInfo", new Callable(str) { // from class: com.xunmeng.pinduoduo.comment.f.k

            /* renamed from: a  reason: collision with root package name */
            private final String f13553a;

            @Override // java.util.concurrent.Callable
            public Object call() {
                return i.l(this.f13553a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13553a = str;
            }
        });
    }

    public static void d(final String str, final com.xunmeng.pinduoduo.comment.interfaces.b bVar) {
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000739K", "0");
        } else {
            com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.Comment, "OrderCommentCacheModel#getCommentCacheInfo", new Callable(str) { // from class: com.xunmeng.pinduoduo.comment.f.l

                /* renamed from: a  reason: collision with root package name */
                private final String f13554a;

                @Override // java.util.concurrent.Callable
                public Object call() {
                    return i.k(this.f13554a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13554a = str;
                }
            }).g("OrderCommentCacheModel.onRestoreCache", new com.xunmeng.pinduoduo.bolts.j(bVar) { // from class: com.xunmeng.pinduoduo.comment.f.m
                private final com.xunmeng.pinduoduo.comment.interfaces.b b;

                @Override // com.xunmeng.pinduoduo.bolts.j
                public Object a(com.xunmeng.pinduoduo.bolts.b bVar2) {
                    return i.j(this.b, bVar2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = bVar;
                }
            });
        }
    }

    public static void e(CommentCacheData commentCacheData) {
        if (!a.r() && commentCacheData != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000739L", "0");
            Map<String, WorksTrackData> map = commentCacheData.mWorksTrackMap;
            for (String str : map.keySet()) {
                WorksTrackData worksTrackData = (WorksTrackData) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
                if (worksTrackData != null && worksTrackData.isEffectFilter()) {
                    Logger.logI("OrderCommentCacheModel", "isEffectFilter key:" + str, "0");
                    worksTrackData.setMotionType(null);
                    worksTrackData.setMotionId(null);
                    worksTrackData.setEffectInfo(null);
                }
            }
        }
    }

    public static void f(final String str, final com.xunmeng.pinduoduo.comment.interfaces.b bVar) {
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000739W", "0");
        } else {
            ThreadPool.getInstance().singleTask(ThreadBiz.Comment, "OrderCommentCacheModel#getCommentCacheInfoV2", new Runnable() { // from class: com.xunmeng.pinduoduo.comment.f.i.1
                @Override // java.lang.Runnable
                public void run() {
                    String t = com.xunmeng.pinduoduo.comment_base.c.e.t(str);
                    if (TextUtils.isEmpty(t)) {
                        t = com.aimi.android.common.util.c.f1119a.get(str);
                    }
                    Logger.logI("OrderCommentCacheModel", "getCommentCacheInfoV2:" + t, "0");
                    CommentCacheData commentCacheData = (CommentCacheData) JSONFormatUtils.fromJson(t, CommentCacheData.class);
                    i.e(commentCacheData);
                    if (commentCacheData != null) {
                        CommentBaseMessage commentBaseMessage = commentCacheData.videoInfo;
                        if (commentBaseMessage != null) {
                            String content = commentBaseMessage.getContent();
                            String coverLocalPath = commentBaseMessage.getCoverLocalPath();
                            if (!TextUtils.isEmpty(content) && TextUtils.isEmpty(coverLocalPath)) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u000739a", "0");
                                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                                com.xunmeng.pinduoduo.sensitive_api.c.q(mediaMetadataRetriever, commentBaseMessage.getContent());
                                commentBaseMessage.setCoverLocalPath(i.g(mediaMetadataRetriever));
                            }
                        }
                        try {
                            bVar.ba(commentCacheData);
                        } catch (JSONException e) {
                            Logger.logI("OrderCommentCacheModel", Log.getStackTraceString(e), "0");
                        }
                    }
                }
            });
        }
    }

    public static boolean h(String str) {
        CommentCacheData commentCacheData;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String str2 = com.aimi.android.common.util.c.f1119a.get(str);
        if (TextUtils.isEmpty(str2)) {
            str2 = com.xunmeng.pinduoduo.comment_base.c.e.t(str);
        }
        if (TextUtils.isEmpty(str2) || (commentCacheData = (CommentCacheData) JSONFormatUtils.fromJson(str2, CommentCacheData.class)) == null) {
            return false;
        }
        return commentCacheData.hasCache();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ CommentCacheData k(String str) throws Exception {
        String t = com.xunmeng.pinduoduo.comment_base.c.e.t(str);
        if (TextUtils.isEmpty(t)) {
            t = com.aimi.android.common.util.c.f1119a.get(str);
        }
        if (!TextUtils.isEmpty(t)) {
            Logger.logI("OrderCommentCacheModel", "getCommentCacheInfo:" + t, "0");
            CommentCacheData commentCacheData = (CommentCacheData) JSONFormatUtils.fromJson(t, CommentCacheData.class);
            e(commentCacheData);
            return commentCacheData;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object l(String str) throws Exception {
        com.xunmeng.pinduoduo.comment_base.c.e.u(str);
        com.aimi.android.common.util.c.f1119a.remove(str);
        return null;
    }
}
