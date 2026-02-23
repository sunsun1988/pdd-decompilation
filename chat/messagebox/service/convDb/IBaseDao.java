package com.xunmeng.pinduoduo.chat.messagebox.service.convDb;

import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class IBaseDao<T> {
    public abstract int delete(T t);

    public abstract int delete(List<T> list);

    public abstract long insert(T t);

    public abstract List<Long> insert(List<T> list);

    public abstract int update(T t);

    public abstract int update(List<T> list);

    public void upsert(T t) {
        if (insert((IBaseDao<T>) t) == -1) {
            update((IBaseDao<T>) t);
        }
    }

    public void upsert(List<T> list) {
        List<Long> insert = insert((List) list);
        List<T> arrayList = new ArrayList<>();
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(insert); i++) {
            if (p.c((Long) com.xunmeng.pinduoduo.aop_defensor.l.y(insert, i)) == -1) {
                arrayList.add(com.xunmeng.pinduoduo.aop_defensor.l.y(list, i));
            }
        }
        if (!arrayList.isEmpty()) {
            update((List) arrayList);
        }
    }
}
