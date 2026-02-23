package com.xunmeng.pinduoduo.app_album;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_album.album.a.a;
import com.xunmeng.pinduoduo.app_album.album.a.c;
import com.xunmeng.pinduoduo.app_album_resource.IAlbumService;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class AlbumServiceImpl implements IAlbumService {
    private static void deleteRemovableFilesAll(File file, long j) {
        File[] listFiles;
        if (file != null && (listFiles = file.listFiles()) != null) {
            Logger.logI("AlbumServiceImpl", "files.length:" + listFiles.length, "0");
            for (File file2 : listFiles) {
                if (file2 != null && l.G(file2) && System.currentTimeMillis() - file2.lastModified() >= j) {
                    StorageApi.h(file2, "com.xunmeng.pinduoduo.app_album.AlbumServiceImpl");
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.IAlbumService
    public void onCleanAlbumCacheFile() {
        if (a.j()) {
            long d = c.d();
            if (isTrackEnabled("LAST_INVALID_CACHE_KIBANA_TIME_KEY", d)) {
                try {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071Yn", "0");
                    deleteRemovableFilesAll(StorageApi.o(SceneType.APP_ALBUM), d);
                    deleteRemovableFilesAll(StorageApi.o(SceneType.SAVE_IMAGE), d);
                    deleteRemovableFilesAll(StorageApi.p(SceneType.SAVE_IMAGE), d);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071Yv", "0");
                    deleteRemovableFilesAll(StorageApi.p(SceneType.SCREEN), d);
                } catch (Exception e) {
                    Logger.i("AlbumServiceImpl", e);
                }
            }
        }
    }

    private static boolean isTrackEnabled(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        com.xunmeng.pinduoduo.mmkv.a p = MMKVCompat.p(MMKVModuleSource.Album, "app_album");
        long j2 = p.getLong(str, 0L);
        Logger.logI("AlbumServiceImpl", "lastKey:" + str + ",cur:" + currentTimeMillis, "0");
        if (currentTimeMillis - j2 > j) {
            p.putLong(str, currentTimeMillis);
            return true;
        }
        return false;
    }
}
