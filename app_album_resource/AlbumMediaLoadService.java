package com.xunmeng.pinduoduo.app_album_resource;

import com.xunmeng.pinduoduo.app_album_resource.entity.b;
import com.xunmeng.pinduoduo.entity.BaseMedia;
import com.xunmeng.router.ModuleService;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface AlbumMediaLoadService extends ModuleService {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void i(List<BaseMedia> list, List<b> list2, boolean z);
    }

    void addListener(a aVar);

    void addListener(a aVar, String str);

    List<BaseMedia> getAll();

    void load(int i);

    void removeListener(a aVar);
}
