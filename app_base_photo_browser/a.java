package com.xunmeng.pinduoduo.app_base_photo_browser;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static List<PhotoBrowserItemEntity> a(List<PhotoBrowserItemConfig> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(l.u(list));
            Iterator V = l.V(list);
            while (V.hasNext()) {
                arrayList.add(new PhotoBrowserItemEntity((PhotoBrowserItemConfig) V.next()));
            }
            return arrayList;
        }
        return Collections.EMPTY_LIST;
    }
}
