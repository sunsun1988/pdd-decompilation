package com.xunmeng.pinduoduo.social.common.cleaner;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class Config {
    @SerializedName("absolute_path_list")
    private List<String> absolutePathList;
    private g canDeleteFunc;
    @SerializedName("clean_scene")
    private int cleanScene;
    @SerializedName("relative_cache_list")
    private List<String> relativeCacheList;
    @SerializedName("relative_file_list")
    private List<String> relativeFileList;
    @SerializedName("remain_abs_path_list")
    private List<String> remainAbsPathList;
    @SerializedName("remain_cache_path_list")
    private List<String> remainCachePathList;
    @SerializedName("remain_file_path_list")
    private List<String> remainFilePathList;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Config config = (Config) obj;
        return this.cleanScene == config.cleanScene && q.a(this.relativeFileList, config.relativeFileList) && q.a(this.relativeCacheList, config.relativeCacheList) && q.a(this.absolutePathList, config.absolutePathList) && q.a(this.remainAbsPathList, config.remainAbsPathList) && q.a(this.remainCachePathList, config.remainCachePathList) && q.a(this.remainFilePathList, config.remainFilePathList);
    }

    public int hashCode() {
        return q.c(this.relativeFileList, this.relativeCacheList, this.absolutePathList, Integer.valueOf(this.cleanScene), this.remainAbsPathList, this.remainCachePathList, this.remainFilePathList);
    }

    public static Config create() {
        return new Config();
    }

    public List<File> getTotalRemainFileList() {
        ArrayList arrayList = new ArrayList();
        List<String> list = this.remainFilePathList;
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(this.remainFilePathList);
            while (V.hasNext()) {
                String str = (String) V.next();
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(new File(StorageApi.o(SceneType.TIMELINE), str));
                }
            }
        }
        List<String> list2 = this.remainCachePathList;
        if (list2 != null && !list2.isEmpty()) {
            Iterator V2 = l.V(this.remainCachePathList);
            while (V2.hasNext()) {
                String str2 = (String) V2.next();
                if (!TextUtils.isEmpty(str2)) {
                    arrayList.add(new File(StorageApi.p(SceneType.TIMELINE), str2));
                }
            }
        }
        List<String> list3 = this.remainAbsPathList;
        if (list3 != null && !list3.isEmpty()) {
            Iterator V3 = l.V(this.remainAbsPathList);
            while (V3.hasNext()) {
                String str3 = (String) V3.next();
                if (!TextUtils.isEmpty(str3)) {
                    arrayList.add(new File(str3));
                }
            }
        }
        if (!f.b.isEmpty()) {
            arrayList.addAll(f.b);
        }
        return arrayList;
    }

    public String toString() {
        return "Config{relativeFileList=" + this.relativeFileList + ", relativeCacheList=" + this.relativeCacheList + ", absolutePathList=" + this.absolutePathList + ", cleanScene=" + this.cleanScene + ", remainAbsPathList=" + this.remainAbsPathList + ", remainCachePathList=" + this.remainCachePathList + ", remainFilePathList=" + this.remainFilePathList + '}';
    }

    public Config setAbsolutePath(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.absolutePathList == null) {
                this.absolutePathList = new ArrayList();
            }
            this.absolutePathList.add(str);
        }
        return this;
    }

    public Config setRelativeCache(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.relativeCacheList == null) {
                this.relativeCacheList = new ArrayList();
            }
            this.relativeCacheList.add(str);
        }
        return this;
    }

    public Config setRelativeFile(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.relativeFileList == null) {
                this.relativeFileList = new ArrayList();
            }
            this.relativeFileList.add(str);
        }
        return this;
    }

    public Config setRemainAbsPath(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.remainAbsPathList == null) {
                this.remainAbsPathList = new ArrayList();
            }
            this.remainAbsPathList.add(str);
        }
        return this;
    }

    public Config setRemainCachePath(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.remainAbsPathList == null) {
                this.remainAbsPathList = new ArrayList();
            }
            this.remainAbsPathList.add(str);
        }
        return this;
    }

    public Config setRemainFilePath(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.remainFilePathList == null) {
                this.remainFilePathList = new ArrayList();
            }
            this.remainFilePathList.add(str);
        }
        return this;
    }

    public Config setAbsolutePathList(List<String> list) {
        this.absolutePathList = list;
        return this;
    }

    public Config setCanDeleteFunc(g gVar) {
        this.canDeleteFunc = gVar;
        return this;
    }

    public Config setCleanScene(int i) {
        this.cleanScene = i;
        return this;
    }

    public Config setRelativeCacheList(List<String> list) {
        this.relativeCacheList = list;
        return this;
    }

    public Config setRelativeFileList(List<String> list) {
        this.relativeFileList = list;
        return this;
    }

    public Config setRemainAbsPathList(List<String> list) {
        this.remainAbsPathList = list;
        return this;
    }

    public Config setRemainCachePathList(List<String> list) {
        this.remainCachePathList = list;
        return this;
    }

    public Config setRemainFilePathList(List<String> list) {
        this.remainFilePathList = list;
        return this;
    }

    public List<String> getAbsolutePathList() {
        return this.absolutePathList;
    }

    public g getCanDeleteFunc() {
        return this.canDeleteFunc;
    }

    public int getCleanScene() {
        return this.cleanScene;
    }

    public List<String> getRelativeCacheList() {
        return this.relativeCacheList;
    }

    public List<String> getRelativeFileList() {
        return this.relativeFileList;
    }

    public List<String> getRemainAbsPathList() {
        return this.remainAbsPathList;
    }

    public List<String> getRemainCachePathList() {
        return this.remainCachePathList;
    }

    public List<String> getRemainFilePathList() {
        return this.remainFilePathList;
    }
}
