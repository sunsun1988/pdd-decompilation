package com.xunmeng.pinduoduo.pddplaycontrol.data;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    private String i;
    private LivePlayUrlEntity k;
    private int l;
    private int m;
    private List<LivePlayUrlEntity> h = new ArrayList();
    private boolean j = false;

    private void n(LivePlayUrlEntity livePlayUrlEntity) {
        livePlayUrlEntity.setDefault(true);
        this.k = livePlayUrlEntity;
        this.i = livePlayUrlEntity.getPlayUrl();
        this.j = livePlayUrlEntity.getPlayInInfo();
        this.l = livePlayUrlEntity.getWidth();
        this.m = livePlayUrlEntity.getHeight();
    }

    public void b(List<LivePlayUrlEntity> list) {
        LivePlayUrlEntity livePlayUrlEntity;
        Iterator V = l.V(list);
        while (V.hasNext()) {
            LivePlayUrlEntity livePlayUrlEntity2 = (LivePlayUrlEntity) V.next();
            if (livePlayUrlEntity2 != null && !TextUtils.isEmpty(livePlayUrlEntity2.getPlayUrl())) {
                String resolution = livePlayUrlEntity2.getResolution();
                if (TextUtils.equals(resolution, "default")) {
                    Logger.logD("PDDLiveUrlEntity", "default url " + livePlayUrlEntity2.getPlayUrl(), "0");
                    n(livePlayUrlEntity2);
                    this.h.add(livePlayUrlEntity2);
                } else if (resolution != null && resolution.contains(LivePlayUrlEntity.PLUS_SIGN)) {
                    Logger.logD("PDDLiveUrlEntity", "add url " + livePlayUrlEntity2.getPlayUrl(), "0");
                    this.h.add(livePlayUrlEntity2);
                }
            }
        }
        if (!this.h.isEmpty()) {
            Collections.sort(this.h, new Comparator<LivePlayUrlEntity>() { // from class: com.xunmeng.pinduoduo.pddplaycontrol.data.f.1
                @Override // java.util.Comparator
                /* renamed from: b */
                public int compare(LivePlayUrlEntity livePlayUrlEntity3, LivePlayUrlEntity livePlayUrlEntity4) {
                    return (int) (livePlayUrlEntity3.getResolutionNum() - livePlayUrlEntity4.getResolutionNum());
                }
            });
            if (this.k == null && (livePlayUrlEntity = (LivePlayUrlEntity) l.y(this.h, 0)) != null) {
                Logger.logD("PDDLiveUrlEntity", "additional add default url " + livePlayUrlEntity.getPlayUrl(), "0");
                n(livePlayUrlEntity);
            }
        }
    }

    public List<LivePlayUrlEntity> a() {
        return this.h;
    }

    public String c() {
        return this.i;
    }

    public boolean d() {
        return this.j;
    }

    public LivePlayUrlEntity e() {
        return this.k;
    }

    public int f() {
        return this.l;
    }

    public int g() {
        return this.m;
    }
}
