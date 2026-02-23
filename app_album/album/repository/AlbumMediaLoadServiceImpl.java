package com.xunmeng.pinduoduo.app_album.album.repository;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_album.album.a.c;
import com.xunmeng.pinduoduo.app_album_resource.AlbumMediaLoadService;
import com.xunmeng.pinduoduo.app_album_resource.entity.d;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.entity.BaseMedia;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.c;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class AlbumMediaLoadServiceImpl implements AlbumMediaLoadService {
    private int loadMode;
    private List<com.xunmeng.pinduoduo.app_album_resource.entity.b> folderList = new CopyOnWriteArrayList();
    private List<com.xunmeng.pinduoduo.app_album_resource.entity.b> mFolders = new LinkedList();
    private List<BaseMedia> mMedias = new ArrayList();
    private List<AlbumMediaLoadService.a> listenerList = new LinkedList();
    private int lastImageSize = 1;
    private int lastVideoSize = 1;
    private int imageOffset = 0;
    private int videoOffset = 0;
    private boolean isLoadAll = true;
    private boolean isMediaEmpty = true;
    private boolean isLoadingMedia = false;
    private int invalidImageSizeNum = 0;
    private int invalidOtherSizeNum = 0;
    private int invalideFileSize = 0;
    private Map<String, Integer> invalidJpgMap = new HashMap();
    private Map<String, Integer> invalidPngMap = new HashMap();
    private Map<String, Integer> invalidHeifMap = new HashMap();
    private Map<String, Integer> invalidFileTypeMap = new ConcurrentHashMap();
    private String myScene = "album";

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final String[] f6892a = {"_data", "_display_name", "date_modified", "mime_type", "_size", "_id"};
        public static final String[] b = {"_data", "mime_type", "_size", "date_modified", Consts.DURATION, "_id"};
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean isValidImage(com.xunmeng.pinduoduo.sensitive_api.c.a r15) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_album.album.repository.AlbumMediaLoadServiceImpl.isValidImage(com.xunmeng.pinduoduo.sensitive_api.c$a):boolean");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$load$0$AlbumMediaLoadServiceImpl() {
        this.isLoadingMedia = true;
        loadAll();
    }

    public static Bundle createSqlQueryBundle(String str, String[] strArr, String str2, int i, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("android:query-arg-limit", i);
        bundle.putInt("android:query-arg-offset", i2);
        if (str != null) {
            bundle.putString("android:query-arg-sql-selection", str);
        }
        if (strArr != null) {
            bundle.putStringArray("android:query-arg-sql-selection-args", strArr);
        }
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("android:query-arg-sql-sort-order", str2);
        }
        return bundle;
    }

    private com.xunmeng.pinduoduo.app_album_resource.entity.b getFolderByPath(String str) {
        List<com.xunmeng.pinduoduo.app_album_resource.entity.b> list = this.folderList;
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_album_resource.entity.b bVar = (com.xunmeng.pinduoduo.app_album_resource.entity.b) V.next();
                if (TextUtils.equals(bVar.b, str)) {
                    return bVar;
                }
            }
            return null;
        }
        return null;
    }

    private static String getInvalidString(Map<String, Integer> map) {
        StringBuilder sb = new StringBuilder(com.pushsdk.a.d);
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append(":");
            sb.append(entry.getValue());
            sb.append(";");
        }
        return sb.toString();
    }

    private List<BaseMedia> load(int i, int i2) {
        List<BaseMedia> linkedList = new LinkedList<>();
        List<BaseMedia> linkedList2 = new LinkedList<>();
        if (i != 2) {
            if (i != 3) {
                if (this.lastImageSize > 0) {
                    linkedList = queryByAlbumApi(0, i2, this.imageOffset);
                }
            } else {
                if (this.lastImageSize > 0) {
                    linkedList = queryByAlbumApi(0, i2, this.imageOffset);
                }
                if (this.lastVideoSize > 0) {
                    linkedList2 = queryByAlbumApi(2, i2, this.videoOffset);
                }
            }
        } else if (this.lastVideoSize > 0) {
            linkedList2 = queryByAlbumApi(2, i2, this.videoOffset);
        }
        return mergeMedia(linkedList, linkedList2);
    }

    private void loadAll() {
        boolean z;
        PLog.logI("AlbumMediaLoadServiceImpl", "load all " + getExternalState() + " load mode: " + this.loadMode, "0");
        List<com.xunmeng.pinduoduo.app_album_resource.entity.b> list = this.folderList;
        if (list != null) {
            list.clear();
        }
        List<BaseMedia> load = load(this.loadMode, CommandConfig.VIDEO_DUMP);
        if (com.xunmeng.pinduoduo.app_album.album.a.a.p() && !isLoadAllInPage(false, this.imageOffset) && !isLoadAllInPage(false, this.videoOffset)) {
            z = true;
        } else {
            z = false;
        }
        showMedia(load, updateFolder(load), z);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00071YJ", "0");
        if (com.xunmeng.pinduoduo.app_album.album.a.a.p()) {
            if (isLoadAllInPage(true, this.imageOffset) || isLoadAllInPage(true, this.videoOffset)) {
                int i = 0;
                while (true) {
                    i++;
                    List<BaseMedia> load2 = load(this.loadMode, 3200);
                    if (!isLoadAllInPage(false, this.imageOffset) && !isLoadAllInPage(false, this.videoOffset)) {
                        showMedia(load2, updateFolder(load2), true);
                        PLog.logI("AlbumMediaLoadServiceImpl", "load page " + i, "0");
                        break;
                    }
                    showMedia(load2, updateFolder(load2), z);
                    PLog.logI("AlbumMediaLoadServiceImpl", "load page " + i, "0");
                    if (load2 != null) {
                        if (load2.isEmpty()) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        } else if (isLoadAllInPage(true, this.imageOffset) || isLoadAllInPage(true, this.videoOffset)) {
            int i2 = 0;
            do {
                i2++;
                List<BaseMedia> load3 = load(this.loadMode, 3200);
                showMedia(load3, updateFolder(load3), z);
                PLog.logI("AlbumMediaLoadServiceImpl", "load page " + i2, "0");
                if (load3 == null || load3.isEmpty()) {
                    break;
                }
            } while (isLoadAllInPage(false, this.imageOffset));
        }
        if (this.loadMode != 2 && this.isMediaEmpty) {
            Logger.logW("AlbumMediaLoadServiceImpl", "repository get empty media result loadmode " + this.loadMode, "0");
            if (isTrackEnabled("LAST_EMPTY_KIBANA_TIME_KEY", c.a())) {
                HashMap hashMap = new HashMap();
                l.I(hashMap, "disk_state", getExternalState());
                l.I(hashMap, "isLoadAll", String.valueOf(this.isLoadAll));
                if (this.isLoadAll) {
                    setInvalidPayLoad(hashMap);
                }
                com.xunmeng.core.track.api.b g = ITracker.error().e(30086).d(1).c(NewBaseApplication.getContext()).g(hashMap);
                g.f("catch null gallery result loadmode " + this.loadMode).l();
            }
        } else if (this.invalidImageSizeNum <= 0 && this.invalidPngMap.isEmpty() && this.invalidJpgMap.isEmpty() && this.invalidHeifMap.isEmpty()) {
            if (this.invalideFileSize > 0 || this.invalidOtherSizeNum > 0 || !this.invalidFileTypeMap.isEmpty()) {
                Logger.logW("AlbumMediaLoadServiceImpl", "repository get invalid file result loadmode " + this.loadMode, "0");
                if (com.xunmeng.pinduoduo.app_album.album.a.a.a() && isTrackEnabled("LAST_INVALID_FILE_KIBANA_TIME_KEY", c.c())) {
                    HashMap hashMap2 = new HashMap();
                    l.I(hashMap2, "isLoadAll", String.valueOf(this.isLoadAll));
                    setInvalidPayLoad(hashMap2);
                    com.xunmeng.core.track.api.b c = ITracker.error().e(30086).d(5).c(NewBaseApplication.getContext());
                    c.f("catch invalid file result loadmode " + this.loadMode).g(hashMap2).l();
                }
            }
        } else {
            Logger.logW("AlbumMediaLoadServiceImpl", "repository get invalid image result loadmode " + this.loadMode, "0");
            if (isTrackEnabled("LAST_INVALID_IMAGE_KIBANA_TIME_KEY", c.b())) {
                HashMap hashMap3 = new HashMap();
                l.I(hashMap3, "isLoadAll", String.valueOf(this.isLoadAll));
                setInvalidPayLoad(hashMap3);
                com.xunmeng.core.track.api.b c2 = ITracker.error().e(30086).d(3).c(NewBaseApplication.getContext());
                c2.f("catch invalid image result loadmode " + this.loadMode).g(hashMap3).l();
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00071Z1", "0");
    }

    private void notifyMediaLoad(List<BaseMedia> list, List<com.xunmeng.pinduoduo.app_album_resource.entity.b> list2, boolean z) {
        int u;
        Iterator V = l.V(this.listenerList);
        while (V.hasNext()) {
            AlbumMediaLoadService.a aVar = (AlbumMediaLoadService.a) V.next();
            StringBuilder sb = new StringBuilder();
            sb.append("notifyMediaLoad mediaList size: ");
            int i = -1;
            if (list == null) {
                u = -1;
            } else {
                u = l.u(list);
            }
            sb.append(u);
            sb.append(" folderList size: ");
            if (list2 != null) {
                i = l.u(list2);
            }
            sb.append(i);
            sb.append(" isFinish: ");
            sb.append(z);
            Logger.logI("AlbumMediaLoadServiceImpl", sb.toString(), "0");
            aVar.i(list, list2, z);
        }
    }

    private void processAlbumImage(List<BaseMedia> list, List<c.a> list2) {
        if (list2 != null && l.u(list2) != 0) {
            Iterator V = l.V(list2);
            while (V.hasNext()) {
                c.a aVar = (c.a) V.next();
                if (isValidImage(aVar) && com.xunmeng.pinduoduo.app_album.album.a.b.a(aVar.j())) {
                    com.xunmeng.pinduoduo.app_album_resource.entity.c cVar = new com.xunmeng.pinduoduo.app_album_resource.entity.c(aVar.j(), aVar.f20562a, aVar.b);
                    cVar.b = aVar.l();
                    cVar.parentPath(aVar.k());
                    list.add(cVar);
                }
            }
        }
    }

    private void processAlbumVideo(List<BaseMedia> list, List<c.b> list2) {
        if (list2 != null && l.u(list2) != 0) {
            Iterator V = l.V(list2);
            while (V.hasNext()) {
                c.b bVar = (c.b) V.next();
                if (!com.xunmeng.pinduoduo.app_album.album.a.a.o() || (bVar != null && bVar.e != null)) {
                    d time = new d().d(bVar.c).e(bVar.e).path(bVar.g()).parentPath(bVar.j()).size(String.valueOf(bVar.d)).isVideo(true).time(bVar.b);
                    time.c = bVar.i();
                    list.add(time);
                }
            }
        }
    }

    private List<BaseMedia> queryByAlbumApi(int i, int i2, int i3) {
        List<c.b> j;
        List<c.a> h;
        Logger.logI("AlbumMediaLoadServiceImpl", "queryByAlbumApi modeId: " + i + " pageSize: " + i2 + " offset: " + i3, "0");
        LinkedList linkedList = new LinkedList();
        String str = "com.xunmeng.pinduoduo.app_album.repository.album.AlbumMediaLoadServiceImpl";
        if (i == 0) {
            if (com.xunmeng.pinduoduo.app_album.album.a.a.h()) {
                Bundle createSqlQueryBundle = createSqlQueryBundle(com.pushsdk.a.d, null, "date_modified DESC", i2, i3);
                Context context = NewBaseApplication.b;
                Uri a2 = com.xunmeng.pinduoduo.sensitive_api.c.a("com.xunmeng.pinduoduo.app_album.repository.album.AlbumMediaLoadServiceImpl");
                String[] strArr = a.f6892a;
                if (com.xunmeng.pinduoduo.app_album.album.a.a.q()) {
                    str = this.myScene;
                }
                h = com.xunmeng.pinduoduo.sensitive_api.c.i(context, a2, strArr, createSqlQueryBundle, null, str);
            } else {
                Context context2 = NewBaseApplication.b;
                Uri a3 = com.xunmeng.pinduoduo.sensitive_api.c.a("com.xunmeng.pinduoduo.app_album.repository.album.AlbumMediaLoadServiceImpl");
                String[] strArr2 = a.f6892a;
                String str2 = "date_modified DESC limit " + i2 + " offset " + i3;
                if (com.xunmeng.pinduoduo.app_album.album.a.a.q()) {
                    str = this.myScene;
                }
                h = com.xunmeng.pinduoduo.sensitive_api.c.h(context2, a3, strArr2, com.pushsdk.a.d, null, str2, str);
            }
            int u = l.u(h);
            this.lastImageSize = u;
            if (u > 0) {
                this.imageOffset += u;
            }
            Logger.logI("AlbumMediaLoadServiceImpl", "queryByAlbumApi image lastImageSize: " + this.lastImageSize + " imageOffset: " + this.imageOffset, "0");
            processAlbumImage(linkedList, h);
        } else if (i == 2) {
            if (com.xunmeng.pinduoduo.app_album.album.a.a.h()) {
                Bundle createSqlQueryBundle2 = createSqlQueryBundle("mime_type=?", new String[]{"video/mp4"}, "date_modified DESC", i2, i3);
                Context context3 = NewBaseApplication.b;
                Uri b = com.xunmeng.pinduoduo.sensitive_api.c.b("com.xunmeng.pinduoduo.app_album.repository.album.AlbumMediaLoadServiceImpl");
                String[] strArr3 = a.b;
                if (com.xunmeng.pinduoduo.app_album.album.a.a.q()) {
                    str = this.myScene;
                }
                j = com.xunmeng.pinduoduo.sensitive_api.c.k(context3, b, strArr3, createSqlQueryBundle2, null, str);
            } else {
                Context context4 = NewBaseApplication.b;
                Uri b2 = com.xunmeng.pinduoduo.sensitive_api.c.b("com.xunmeng.pinduoduo.app_album.repository.album.AlbumMediaLoadServiceImpl");
                String[] strArr4 = a.b;
                String[] strArr5 = {"video/mp4"};
                String str3 = "date_modified DESC limit " + i2 + " offset " + i3;
                if (com.xunmeng.pinduoduo.app_album.album.a.a.q()) {
                    str = this.myScene;
                }
                j = com.xunmeng.pinduoduo.sensitive_api.c.j(context4, b2, strArr4, "mime_type=?", strArr5, str3, str);
            }
            int u2 = l.u(j);
            this.lastVideoSize = u2;
            if (u2 > 0) {
                this.videoOffset += u2;
            }
            Logger.logI("AlbumMediaLoadServiceImpl", "queryByAlbumApi video lastVideoSize: " + this.lastVideoSize + " videoOffset: " + this.videoOffset, "0");
            processAlbumVideo(linkedList, j);
        }
        return linkedList;
    }

    private void reset() {
        this.mFolders.clear();
        this.mMedias.clear();
        this.imageOffset = 0;
        this.videoOffset = 0;
        this.lastImageSize = 1;
        this.lastVideoSize = 1;
        this.isMediaEmpty = true;
        this.invalidImageSizeNum = 0;
        this.invalidOtherSizeNum = 0;
        this.invalideFileSize = 0;
        this.invalidJpgMap.clear();
        this.invalidPngMap.clear();
        this.invalidHeifMap.clear();
        this.invalidFileTypeMap.clear();
    }

    private void setInvalidPayLoad(Map<String, String> map) {
        int i = this.invalidImageSizeNum;
        if (i > 0) {
            l.I(map, "invalidJpgPngSizeNum", String.valueOf(i));
            Logger.logW("AlbumMediaLoadServiceImpl", "invalidJpgPngSizeNum " + this.invalidImageSizeNum, "0");
        }
        int i2 = this.invalidOtherSizeNum;
        if (i2 > 0) {
            l.I(map, "invalidOtherSizeNum", String.valueOf(i2));
            Logger.logW("AlbumMediaLoadServiceImpl", "invalidOtherSizeNum " + this.invalidOtherSizeNum, "0");
        }
        int i3 = this.invalideFileSize;
        if (i3 > 0) {
            l.I(map, "invalidFileSizeNum", String.valueOf(i3));
            Logger.logW("AlbumMediaLoadServiceImpl", "invalidFileSizeNum " + this.invalideFileSize, "0");
        }
        String invalidString = getInvalidString(this.invalidJpgMap);
        if (l.m(invalidString) > 0) {
            l.I(map, "invalidJpg", invalidString);
            Logger.logW("AlbumMediaLoadServiceImpl", "invalid jpg " + invalidString, "0");
        }
        String invalidString2 = getInvalidString(this.invalidPngMap);
        if (l.m(invalidString2) > 0) {
            l.I(map, "invalidPng", invalidString2);
            Logger.logW("AlbumMediaLoadServiceImpl", "invalid png " + invalidString2, "0");
        }
        String invalidString3 = getInvalidString(this.invalidHeifMap);
        if (l.m(invalidString2) > 0) {
            l.I(map, "invalidHeif", invalidString3);
            Logger.logW("AlbumMediaLoadServiceImpl", "invalid heif " + invalidString3, "0");
        }
        String invalidString4 = getInvalidString(this.invalidFileTypeMap);
        if (l.m(invalidString4) > 0) {
            l.I(map, "invalidFileType", invalidString4);
            Logger.logW("AlbumMediaLoadServiceImpl", "invalid fileType " + invalidString4, "0");
        }
    }

    private void showMedia(final List<BaseMedia> list, final List<com.xunmeng.pinduoduo.app_album_resource.entity.b> list2, final boolean z) {
        if (list != null && !list.isEmpty()) {
            this.isMediaEmpty = false;
        }
        ThreadPool.getInstance().newMainHandler(ThreadBiz.Album).post("AlbumMediaLoadServiceImpl#showMedia", new Runnable(this, list, list2, z) { // from class: com.xunmeng.pinduoduo.app_album.album.repository.b

            /* renamed from: a  reason: collision with root package name */
            private final AlbumMediaLoadServiceImpl f6894a;
            private final List b;
            private final List c;
            private final boolean d;

            @Override // java.lang.Runnable
            public void run() {
                this.f6894a.lambda$showMedia$1$AlbumMediaLoadServiceImpl(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6894a = this;
                this.b = list;
                this.c = list2;
                this.d = z;
            }
        });
    }

    private List<com.xunmeng.pinduoduo.app_album_resource.entity.b> updateFolder(List<BaseMedia> list) {
        LinkedList linkedList = new LinkedList();
        if (list == null) {
            return linkedList;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            BaseMedia baseMedia = (BaseMedia) V.next();
            String str = baseMedia.parentPath;
            com.xunmeng.pinduoduo.app_album_resource.entity.b folderByPath = getFolderByPath(str);
            if (folderByPath == null) {
                if (com.xunmeng.pinduoduo.app_album.album.a.b.a(str)) {
                    com.xunmeng.pinduoduo.app_album_resource.entity.b bVar = new com.xunmeng.pinduoduo.app_album_resource.entity.b();
                    bVar.f6926a = getFileName(str);
                    bVar.b = str;
                    bVar.c = baseMedia;
                    LinkedList linkedList2 = new LinkedList();
                    linkedList2.add(baseMedia);
                    bVar.d = linkedList2;
                    List<com.xunmeng.pinduoduo.app_album_resource.entity.b> list2 = this.folderList;
                    if (list2 != null && !list2.contains(bVar)) {
                        this.folderList.add(bVar);
                    }
                }
            } else {
                List<BaseMedia> list3 = folderByPath.d;
                if (list3 != null) {
                    list3.add(baseMedia);
                }
            }
        }
        linkedList.addAll(this.folderList);
        return linkedList;
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.AlbumMediaLoadService
    public void addListener(AlbumMediaLoadService.a aVar) {
        if (aVar != null && !this.listenerList.contains(aVar)) {
            this.listenerList.add(aVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.AlbumMediaLoadService
    public void addListener(AlbumMediaLoadService.a aVar, String str) {
        if (aVar != null && !this.listenerList.contains(aVar)) {
            this.listenerList.add(aVar);
        }
        if (str != null && !l.R(com.pushsdk.a.d, str)) {
            this.myScene = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showMedia$1$AlbumMediaLoadServiceImpl(List list, List list2, boolean z) {
        boolean z2;
        if (list != null) {
            this.mMedias = mergeMedia(this.mMedias, list);
        }
        this.mFolders = list2;
        PLog.logI("AlbumMediaLoadServiceImpl", "scan over list size " + l.u(this.mMedias), "0");
        CollectionUtils.removeNull(this.mMedias);
        CollectionUtils.removeNull(this.mFolders);
        List<BaseMedia> list3 = this.mMedias;
        List<com.xunmeng.pinduoduo.app_album_resource.entity.b> list4 = this.mFolders;
        if (list != null && !list.isEmpty() && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        notifyMediaLoad(list3, list4, z2);
        this.isLoadingMedia = false;
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.AlbumMediaLoadService
    public void removeListener(AlbumMediaLoadService.a aVar) {
        if (aVar != null) {
            this.listenerList.remove(aVar);
        }
    }

    public AlbumMediaLoadServiceImpl() {
        Logger.logI("AlbumMediaLoadServiceImpl", "isLoadAll " + this.isLoadAll + " object: " + l.q(this), "0");
    }

    private static String getExternalState() {
        try {
            return Environment.getExternalStorageState();
        } catch (Throwable th) {
            Logger.logI("AlbumMediaLoadServiceImpl", Log.getStackTraceString(th), "0");
            return com.pushsdk.a.d;
        }
    }

    private static String getFileName(String str) {
        int n;
        if (TextUtils.isEmpty(str) || (n = l.n(str, 47)) < 0) {
            return com.pushsdk.a.d;
        }
        return i.a(str, n + 1);
    }

    private boolean isLoadAllInPage(boolean z, int i) {
        if (com.xunmeng.pinduoduo.app_album.album.a.a.g()) {
            return true;
        }
        if (z) {
            if (i == 200) {
                return true;
            }
            return false;
        } else if ((i - CommandConfig.VIDEO_DUMP) % 3200 == 0) {
            return true;
        } else {
            return false;
        }
    }

    private boolean isTrackEnabled(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        com.xunmeng.pinduoduo.mmkv.a f = com.xunmeng.pinduoduo.ag.a.f("app_album", "Album");
        if (currentTimeMillis - f.getLong(str, 0L) > j) {
            f.putLong(str, currentTimeMillis);
            return true;
        }
        return false;
    }

    private List<BaseMedia> mergeMedia(List<BaseMedia> list, List<BaseMedia> list2) {
        if (list2.isEmpty()) {
            return list;
        }
        if (list.isEmpty()) {
            return list2;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00071Zj", "0");
        if (((BaseMedia) l.y(list, l.u(list) - 1)).time > ((BaseMedia) l.y(list2, 0)).time) {
            list.addAll(list2);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00071Zy", "0");
            return list;
        }
        ListIterator<BaseMedia> listIterator = list.listIterator();
        ListIterator<BaseMedia> listIterator2 = list2.listIterator();
        while (listIterator.hasNext()) {
            BaseMedia next = listIterator.next();
            while (true) {
                if (!listIterator2.hasNext()) {
                    break;
                }
                BaseMedia next2 = listIterator2.next();
                if (next2.time > next.time) {
                    listIterator.previous();
                    listIterator.add(next2);
                    listIterator.next();
                } else {
                    listIterator2.previous();
                    break;
                }
            }
            if (!listIterator2.hasNext()) {
                break;
            }
        }
        if (listIterator2.hasNext()) {
            list.addAll(list2.subList(listIterator2.nextIndex(), l.u(list2)));
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00071ZR", "0");
        return list;
    }

    private static void processType(String str, Map<String, Integer> map) {
        int i;
        Integer num = (Integer) l.h(map, str);
        if (num != null) {
            i = p.b(num);
        } else {
            i = 0;
        }
        l.I(map, str, Integer.valueOf(i + 1));
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.AlbumMediaLoadService
    public void load(int i) {
        reset();
        this.loadMode = i;
        if (!this.isLoadingMedia) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Album, "AlbumMediaLoadServiceImpl#load", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_album.album.repository.a

                /* renamed from: a  reason: collision with root package name */
                private final AlbumMediaLoadServiceImpl f6893a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6893a.lambda$load$0$AlbumMediaLoadServiceImpl();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6893a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.AlbumMediaLoadService
    public List<BaseMedia> getAll() {
        return this.mMedias;
    }
}
