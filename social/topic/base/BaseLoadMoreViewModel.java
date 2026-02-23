package com.xunmeng.pinduoduo.social.topic.base;

import android.arch.lifecycle.MutableLiveData;
import com.xunmeng.pinduoduo.social.common.vo.ReqState;
import com.xunmeng.pinduoduo.social.common.vo.Status;
import com.xunmeng.pinduoduo.social.topic.base.j;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class BaseLoadMoreViewModel<DR extends j> extends BaseViewModel<DR> {

    /* renamed from: a  reason: collision with root package name */
    protected static int f22394a = 1;
    protected HashMap<Long, Integer> b = new HashMap<>();

    @Override // com.xunmeng.pinduoduo.social.topic.base.BaseViewModel
    public void c() {
        d(0L);
    }

    public void e() {
        f(0L);
    }

    @Override // com.xunmeng.pinduoduo.social.topic.base.BaseViewModel
    public <T> void g(com.xunmeng.pinduoduo.social.common.vo.b<T> bVar) {
        h(0L, bVar);
    }

    public int j() {
        return k(0L);
    }

    public int k(long j) {
        if (!this.b.containsKey(Long.valueOf(j))) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(this.b, Long.valueOf(j), Integer.valueOf(f22394a));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.L(this.b, Long.valueOf(j)));
    }

    public boolean m() {
        return l(0L);
    }

    public void n(int i) {
        o(0L, i);
    }

    public void o(long j, int i) {
        com.xunmeng.pinduoduo.aop_defensor.l.K(this.b, Long.valueOf(j), Integer.valueOf(i));
    }

    public String p() {
        return q(0L);
    }

    public String q(long j) {
        if (!this.A.containsKey(Long.valueOf(j))) {
            return K(j);
        }
        return (String) com.xunmeng.pinduoduo.aop_defensor.l.L(this.A, Long.valueOf(j));
    }

    public String s() {
        return t(0L);
    }

    public String t(long j) {
        return (String) com.xunmeng.pinduoduo.aop_defensor.l.L(this.A, Long.valueOf(j));
    }

    public void u(String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.K(this.A, 0L, str);
    }

    public <T> int v(com.xunmeng.pinduoduo.social.common.vo.b<T> bVar) {
        if (bVar.d == ReqState.REFRESH) {
            if (bVar.f22251a == Status.SUCCESS) {
                return 1;
            }
            return 2;
        } else if (bVar.d == ReqState.LOAD_MORE) {
            if (bVar.f22251a == Status.SUCCESS) {
                return 3;
            }
            return 4;
        } else {
            return -1;
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.base.BaseViewModel
    public void d(long j) {
        if (C(j)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(this.b, Long.valueOf(j), Integer.valueOf(f22394a));
            MutableLiveData mutableLiveData = (MutableLiveData) com.xunmeng.pinduoduo.aop_defensor.l.L(this.y, Long.valueOf(j));
            if (mutableLiveData == null) {
                mutableLiveData = new MutableLiveData();
                com.xunmeng.pinduoduo.aop_defensor.l.K(this.y, Long.valueOf(j), mutableLiveData);
            }
            mutableLiveData.setValue(new k(j, L()));
        }
    }

    public void f(long j) {
        if (i(j)) {
            MutableLiveData mutableLiveData = (MutableLiveData) com.xunmeng.pinduoduo.aop_defensor.l.L(this.y, Long.valueOf(j));
            if (mutableLiveData == null) {
                mutableLiveData = new MutableLiveData();
                com.xunmeng.pinduoduo.aop_defensor.l.K(this.y, Long.valueOf(j), mutableLiveData);
            }
            mutableLiveData.setValue(new k(j, L()));
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.base.BaseViewModel
    public <T> void h(long j, com.xunmeng.pinduoduo.social.common.vo.b<T> bVar) {
        ReqState D = D(j);
        if (bVar.f22251a == Status.SUCCESS) {
            if (D == ReqState.REFRESH) {
                o(j, f22394a + 1);
            } else if (D == ReqState.LOAD_MORE) {
                o(j, k(j) + 1);
            }
        }
        bVar.d = D;
    }

    public boolean i(long j) {
        ReqState D = D(j);
        if (D != ReqState.REFRESH && D != ReqState.LOAD_MORE) {
            B(j, ReqState.LOAD_MORE);
            return true;
        }
        return false;
    }

    public boolean l(long j) {
        if (k(j) == f22394a) {
            return true;
        }
        return false;
    }

    public String r() {
        if (m()) {
            return K(0L);
        }
        return p();
    }
}
