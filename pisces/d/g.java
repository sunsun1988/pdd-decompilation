package com.xunmeng.pinduoduo.pisces.d;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.pisces.entity.MediaEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {
    public static boolean d(List<MediaEntity> list) {
        if (list == null) {
            return false;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            MediaEntity mediaEntity = (MediaEntity) V.next();
            if (mediaEntity != null && mediaEntity.isVideo()) {
                return true;
            }
        }
        return false;
    }

    public static <T> List<T> a(List<T> list) {
        if (list == null) {
            return null;
        }
        return new ArrayList(list);
    }

    public static ArrayList<String> b(List<MediaEntity> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                MediaEntity mediaEntity = (MediaEntity) V.next();
                if (mediaEntity != null) {
                    arrayList.add(mediaEntity.path);
                }
            }
        }
        return arrayList;
    }

    public static List<MediaEntity> c(List<MediaEntity> list, List<MediaEntity> list2) {
        if (list2 != null && !list2.isEmpty()) {
            if (list != null && !list.isEmpty()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074oq", "0");
                if (((MediaEntity) l.y(list, l.u(list) - 1)).time > ((MediaEntity) l.y(list2, 0)).time) {
                    list.addAll(list2);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074oM", "0");
                    return list;
                }
                ListIterator<MediaEntity> listIterator = list.listIterator();
                ListIterator<MediaEntity> listIterator2 = list2.listIterator();
                while (listIterator.hasNext()) {
                    MediaEntity next = listIterator.next();
                    while (true) {
                        if (!listIterator2.hasNext()) {
                            break;
                        }
                        MediaEntity next2 = listIterator2.next();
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
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074oN", "0");
                return list;
            }
            return list2;
        }
        return list;
    }

    public static List<MediaEntity> e(List<String> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                String str = (String) V.next();
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(new MediaEntity(str));
                }
            }
            return arrayList;
        }
        return null;
    }
}
