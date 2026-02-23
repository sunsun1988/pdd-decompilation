package com.xunmeng.pinduoduo.timeline.helper;

import android.os.SystemClock;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.timeline.b.ap;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ab;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ag;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ai;
import com.xunmeng.pinduoduo.util.impr.DefaultOnScreenCalculator;
import com.xunmeng.pinduoduo.util.impr.OnScreenCalculator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    protected com.xunmeng.pinduoduo.timeline.new_moments.a.g f23385a;
    private final boolean d = ap.D();
    private final boolean e = ap.E();
    private final boolean f = ap.F();
    private OnScreenCalculator g = new DefaultOnScreenCalculator();
    private long h;

    private void j(List<MomentModuleData> list) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashMap hashMap = new HashMap();
        HashSet hashSet3 = new HashSet();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            MomentModuleData momentModuleData = (MomentModuleData) V.next();
            if (momentModuleData != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Integer.valueOf(momentModuleData.getParasiticPos()), Integer.valueOf(momentModuleData.getType()));
            }
        }
        this.f23385a.aI(list, hashSet3, hashSet, hashSet2, true);
        this.f23385a.bE(hashSet, hashSet2, hashMap, true);
        this.f23385a.bG(hashSet3);
    }

    private boolean n(RecyclerView recyclerView, LinearLayoutManager linearLayoutManager, int i) {
        return this.g.isOnScreen(recyclerView, linearLayoutManager, this.f23385a, i);
    }

    public void b() {
        MomentModuleData momentModuleData;
        MomentModuleData momentModuleData2;
        int i;
        int max;
        if (!this.d) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075dF", "0");
            return;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.a.g gVar = this.f23385a;
        if (gVar == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075dG", "0");
        } else if (!gVar.as) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075dH", "0");
        } else {
            List<com.xunmeng.pinduoduo.social.new_moments.b.a> ai = this.f23385a.ai();
            if (ai != null && !ai.isEmpty()) {
                ArrayList arrayList = new ArrayList(0);
                for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(ai); i2++) {
                    com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(ai, i2);
                    if ((aVar instanceof ag) && !(aVar instanceof ab)) {
                        MomentModuleData momentModuleData3 = ((ag) aVar).K;
                        int b = p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentModuleData3).h(b.f23386a).j(-1));
                        int b2 = p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentModuleData3).h(c.f23387a).j(-1));
                        boolean g = p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentModuleData3).h(d.f23388a).j(false));
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075dJ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(b), Integer.valueOf(b2), Boolean.valueOf(g));
                        if (-1 != b2 && !g) {
                            arrayList.add(aVar);
                        }
                    }
                }
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
                while (V.hasNext()) {
                    com.xunmeng.pinduoduo.social.new_moments.b.a aVar2 = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
                    if ((aVar2 instanceof ag) && (momentModuleData2 = ((ag) aVar2).K) != null) {
                        if (momentModuleData2.getPreLoadPos() != null) {
                            i = p.b(momentModuleData2.getPreLoadPos());
                        } else {
                            i = -1;
                        }
                        int indexOf = ai.indexOf(aVar2);
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075eg\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(indexOf));
                        if (i >= 0 && indexOf >= 0) {
                            if (this.f) {
                                max = Math.max(0, indexOf - 1);
                                int i3 = 0;
                                int i4 = 0;
                                while (true) {
                                    if (max >= 0) {
                                        if (i((com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(ai, max))) {
                                            i3++;
                                        }
                                        if (i3 >= i) {
                                            break;
                                        }
                                        i4 = max;
                                        max--;
                                    } else {
                                        max = i4;
                                        break;
                                    }
                                }
                            } else {
                                max = Math.max(0, indexOf - i);
                            }
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00075eh\u0005\u0007%s", "0", Integer.valueOf(max));
                            momentModuleData2.setParasiticPos(indexOf);
                            momentModuleData2.setPreLoadCellInserted(true);
                            ab abVar = new ab();
                            abVar.L(momentModuleData2);
                            abVar.b();
                            com.xunmeng.pinduoduo.aop_defensor.l.C(ai, max, abVar);
                        }
                    }
                }
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
                while (V2.hasNext()) {
                    com.xunmeng.pinduoduo.social.new_moments.b.a aVar3 = (com.xunmeng.pinduoduo.social.new_moments.b.a) V2.next();
                    if ((aVar3 instanceof ag) && (momentModuleData = ((ag) aVar3).K) != null) {
                        int indexOf2 = ai.indexOf(aVar3);
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ei\u0005\u0007%s", "0", Integer.valueOf(indexOf2));
                        if (indexOf2 >= 0) {
                            momentModuleData.setParasiticPos(indexOf2);
                        }
                    }
                }
            }
        }
    }

    public void c(RecyclerView recyclerView) {
        LinearLayoutManager linearLayoutManager;
        List<Integer> k;
        if (!this.d) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ej", "0");
        } else if (recyclerView == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ek", "0");
        } else {
            com.xunmeng.pinduoduo.timeline.new_moments.a.g gVar = this.f23385a;
            if (gVar == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075el", "0");
            } else if (!gVar.as) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075em", "0");
            } else {
                long j = this.h;
                long uptimeMillis = SystemClock.uptimeMillis();
                this.h = uptimeMillis;
                if (uptimeMillis - j < 10) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075en", "0");
                    return;
                }
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (k = k(recyclerView, (linearLayoutManager = (LinearLayoutManager) layoutManager))) != null && !k.isEmpty()) {
                    ArrayList arrayList = new ArrayList(0);
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(k);
                    while (V.hasNext()) {
                        Object m = m(linearLayoutManager, p.b((Integer) V.next()));
                        if (l(m)) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00075eo", "0");
                            MomentModuleData momentModuleData = ((com.xunmeng.pinduoduo.timeline.new_moments.b.c) m).f23866a;
                            if (momentModuleData != null && momentModuleData.getPreLoadPos() != null) {
                                if (momentModuleData.isPreLoadRequested()) {
                                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075eq", "0");
                                    return;
                                }
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00075er", "0");
                                momentModuleData.setPreLoadPos(null);
                                momentModuleData.setPreLoadRequested(true);
                                if (ap.Q()) {
                                    MomentModuleData momentModuleData2 = new MomentModuleData();
                                    momentModuleData2.setPosition(momentModuleData.getPosition());
                                    momentModuleData2.setParasiticPos(momentModuleData.getParasiticPos());
                                    momentModuleData2.setType(momentModuleData.getParasiticType());
                                    momentModuleData2.setData(momentModuleData.getData());
                                    momentModuleData2.setObject(momentModuleData.getObject());
                                    momentModuleData2.setPreLoadPos(momentModuleData.getPreLoadPos());
                                    momentModuleData2.setInvalid(momentModuleData.isInvalid());
                                    momentModuleData2.setPreLoadCellInserted(momentModuleData.isPreLoadCellInserted());
                                    momentModuleData2.setPreLoadRequested(momentModuleData.isPreLoadRequested());
                                    arrayList.add(momentModuleData2);
                                } else {
                                    arrayList.add(momentModuleData);
                                }
                            } else {
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00075ep", "0");
                                return;
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        j(arrayList);
                    }
                }
            }
        }
    }

    public a(com.xunmeng.pinduoduo.timeline.new_moments.a.g gVar) {
        this.f23385a = gVar;
    }

    private List<Integer> k(RecyclerView recyclerView, LinearLayoutManager linearLayoutManager) {
        int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (findFirstVisibleItemPosition != -1 && findLastVisibleItemPosition != -1) {
            ArrayList arrayList = new ArrayList();
            Object m = m(linearLayoutManager, findFirstVisibleItemPosition);
            if ((this.e && l(m)) || n(recyclerView, linearLayoutManager, findFirstVisibleItemPosition)) {
                arrayList.add(Integer.valueOf(findFirstVisibleItemPosition));
            }
            while (true) {
                findFirstVisibleItemPosition++;
                if (findFirstVisibleItemPosition >= findLastVisibleItemPosition) {
                    break;
                }
                arrayList.add(Integer.valueOf(findFirstVisibleItemPosition));
            }
            Object m2 = m(linearLayoutManager, findLastVisibleItemPosition);
            if ((this.e && l(m2)) || n(recyclerView, linearLayoutManager, findLastVisibleItemPosition)) {
                arrayList.add(Integer.valueOf(findLastVisibleItemPosition));
            }
            return arrayList;
        }
        return null;
    }

    private Object m(LinearLayoutManager linearLayoutManager, int i) {
        View findViewByPosition = linearLayoutManager.findViewByPosition(i);
        if (findViewByPosition != null) {
            return findViewByPosition.getTag(R.id.pdd_res_0x7f0902b1);
        }
        return null;
    }

    private boolean i(com.xunmeng.pinduoduo.social.new_moments.b.a aVar) {
        return aVar instanceof ai;
    }

    private boolean l(Object obj) {
        return obj instanceof com.xunmeng.pinduoduo.timeline.new_moments.b.c;
    }
}
