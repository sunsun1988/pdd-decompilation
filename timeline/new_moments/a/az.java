package com.xunmeng.pinduoduo.timeline.new_moments.a;

import android.app.Activity;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.social.common.entity.MallUpdateInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.new_moments.base.AbstractSection;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import java.lang.ref.WeakReference;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class az extends com.xunmeng.pinduoduo.timeline.c.j {
    public static com.android.efix.a cz;
    private Runnable ar;
    protected final boolean cA;
    protected final List<String> cB;
    protected final WeakReference<BaseSocialFragment> cC;
    protected final com.xunmeng.pinduoduo.timeline.new_moments.base.p cD;

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public void A(JSONObject jSONObject) {
        List list;
        if (!com.android.efix.d.c(new Object[]{jSONObject}, this, cz, false, 16778).f1422a && jSONObject != null && (list = (List) jSONObject.opt("broadcast_sn_list")) != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                String str = (String) V.next();
                if (!TextUtils.isEmpty(str)) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("broadcast_sn", str);
                        h(SectionEvent.obtain("cell_action_add_like", jSONObject2));
                    } catch (JSONException e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public void B(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, cz, false, 16781).f1422a) {
            return;
        }
        h(SectionEvent.obtain("cell_action_remove_like", jSONObject));
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public void C(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, cz, false, 16784).f1422a) {
            return;
        }
        try {
            jSONObject.put("broadcast_sn", this.s);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        h(SectionEvent.obtain("PDDUpdateTimelineSingleGroupOrderStatusNotification", jSONObject));
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public void D() {
        if (com.android.efix.d.c(new Object[0], this, cz, false, 16785).f1422a) {
            return;
        }
        h(SectionEvent.obtain("cell_action_update_avatar", null));
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public void F(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, cz, false, 16786).f1422a) {
            return;
        }
        h(SectionEvent.obtain("cell_action_add_comment_new", jSONObject));
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public void G(WorkSpec workSpec, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (com.android.efix.d.c(new Object[]{workSpec, jSONObject, jSONObject2, jSONObject3}, this, cz, false, 16788).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(3);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "out", jSONObject2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "input", jSONObject);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "params", jSONObject3);
        h(SectionEvent.obtain("cell_action_update_nano_time_by_work_spec", workSpec, hashMap));
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public void H(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, cz, false, 16790).f1422a) {
            return;
        }
        h(SectionEvent.obtain("cell_action_update_red_envelope_status", jSONObject));
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public void I(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, cz, false, 16791).f1422a) {
            return;
        }
        h(SectionEvent.obtain("PDDMomentsCommentUpdateFromH5", jSONObject));
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public void J(Moment moment) {
        if (com.android.efix.d.c(new Object[]{moment}, this, cz, false, 16792).f1422a) {
            return;
        }
        h(SectionEvent.obtain("cell_action_update_refresh_invited_friends", moment));
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public void K(Moment moment) {
        if (com.android.efix.d.c(new Object[]{moment}, this, cz, false, 16793).f1422a) {
            return;
        }
        h(SectionEvent.obtain("cell_action_update_red_packet_refer_friends", moment));
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public void K_(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, cz, false, 16796).f1422a) {
            return;
        }
        am(ah(str));
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public void ae(String str, List<StarFriendEntity> list) {
        if (com.android.efix.d.c(new Object[]{str, list}, this, cz, false, 16794).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(1);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "event_type", str);
        h(SectionEvent.obtain("cell_action_handle_star_friend_event", list, hashMap));
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public void af(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, cz, false, 16795).f1422a) {
            return;
        }
        h(SectionEvent.obtain("cell_action_update_at_info_by_at_friends_tail", jSONObject));
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public void c(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, cz, false, 16797).f1422a) {
            return;
        }
        an(ah(str));
    }

    public Activity cE() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cz, false, 16743);
        if (c.f1422a) {
            return (Activity) c.b;
        }
        BaseSocialFragment cc2 = cc();
        if (cc2 != null && cc2.i()) {
            return cc2.getActivity();
        }
        return null;
    }

    public Context cF() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cz, false, 16748);
        if (c.f1422a) {
            return (Context) c.b;
        }
        BaseSocialFragment cc2 = cc();
        if (cc2 != null) {
            return cc2.getContext();
        }
        return null;
    }

    public <T extends com.xunmeng.pinduoduo.social.new_moments.b.a> T cG(int i, Class<T> cls) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), cls}, this, cz, false, 16751);
        if (c.f1422a) {
            return (T) c.b;
        }
        try {
            Iterator<com.xunmeng.pinduoduo.social.new_moments.b.a> it = this.o.iterator();
            while (it.hasNext()) {
                T t = (T) it.next();
                if (t != null && cls.isInstance(t) && t.i() == i) {
                    return t;
                }
            }
            return null;
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    public void cH(com.xunmeng.pinduoduo.social.new_moments.b.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, cz, false, 16754).f1422a) {
            return;
        }
        cJ(aVar, null);
    }

    public void cI(com.xunmeng.pinduoduo.social.new_moments.b.a aVar, Class<? extends AbstractSection> cls, int i) {
        if (com.android.efix.d.c(new Object[]{aVar, cls, new Integer(i)}, this, cz, false, 16756).f1422a) {
            return;
        }
        if (i <= com.xunmeng.pinduoduo.aop_defensor.l.u(this.o) && i >= 0) {
            aVar.b();
            com.xunmeng.pinduoduo.aop_defensor.l.C(this.o, i, aVar);
            as(aVar, cls);
        } else if (!NewAppConfig.debuggable()) {
        } else {
            throw new IllegalArgumentException("index = " + i + ", size = " + com.xunmeng.pinduoduo.aop_defensor.l.u(this.o));
        }
    }

    public void cJ(com.xunmeng.pinduoduo.social.new_moments.b.a aVar, Class<? extends AbstractSection> cls) {
        if (com.android.efix.d.c(new Object[]{aVar, cls}, this, cz, false, 16759).f1422a) {
            return;
        }
        aVar.b();
        this.o.add(aVar);
        as(aVar, cls);
    }

    public void cK() {
        if (com.android.efix.d.c(new Object[0], this, cz, false, 16763).f1422a) {
            return;
        }
        this.o.clear();
        this.q.clear();
        this.p.clear();
    }

    public boolean cL(int i) {
        com.xunmeng.pinduoduo.social.new_moments.b.a aVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, cz, false, 16765);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        int w = this.m.w(i);
        if (w <= 0 || w >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.o) || (aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, w)) == null) {
            return false;
        }
        return com.xunmeng.pinduoduo.timeline.d.a.a(aVar.i());
    }

    public boolean cM(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, cz, false, 16768);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i);
            if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai) {
                if (com.xunmeng.pinduoduo.timeline.b.ap.al()) {
                    return true;
                }
                return com.xunmeng.pinduoduo.timeline.d.a.a(aVar.i());
            }
        }
        return false;
    }

    public void cN(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, cz, false, 23553).f1422a) {
            return;
        }
        an(ah(str));
    }

    public int cO(com.xunmeng.pinduoduo.social.new_moments.b.a aVar) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.o oVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, this, cz, false, 16812);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (aVar == null || (oVar = (com.xunmeng.pinduoduo.timeline.new_moments.base.o) com.xunmeng.pinduoduo.aop_defensor.l.h(this.q, aVar)) == null) {
            return -1;
        }
        return oVar.c();
    }

    public void cP(long j) {
        MallUpdateInfo mallUpdateInfo;
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, cz, false, 16819).f1422a) {
            return;
        }
        PLog.logI("MomentsListByteHouse", "followMall: mallId = " + j, "0");
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.o);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            if ((aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai) && (mallUpdateInfo = (MallUpdateInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(((com.xunmeng.pinduoduo.timeline.new_moments.d.ai) aVar).u).h(bb.f23846a).j(null)) != null && mallUpdateInfo.getMallId() == j) {
                mallUpdateInfo.setFav(true);
            }
        }
    }

    public void cQ() {
        if (com.android.efix.d.c(new Object[0], this, cz, false, 16821).f1422a) {
            return;
        }
        if (this.t != null) {
            if (this.t.isComputingLayout()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075jB", "0");
                cR();
                return;
            }
            notifyDataSetChanged();
            return;
        }
        cR();
    }

    public void cR() {
        if (com.android.efix.d.c(new Object[0], this, cz, false, 16823).f1422a) {
            return;
        }
        if (this.ar != null) {
            return;
        }
        this.ar = new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.a.bc

            /* renamed from: a  reason: collision with root package name */
            private final az f23847a;

            @Override // java.lang.Runnable
            public void run() {
                this.f23847a.cS();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23847a = this;
            }
        };
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "MomentsListByteHouse#postNotifyDataChanged", this.ar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cS() {
        this.ar = null;
        if (this.cC.get() != null && this.cC.get().i()) {
            notifyDataSetChanged();
        }
    }

    public BaseSocialFragment cc() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, cz, false, 16746);
        if (c.f1422a) {
            return (BaseSocialFragment) c.b;
        }
        return this.cC.get();
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public void d(Moment moment) {
        BaseSocialFragment cc2;
        if (!com.android.efix.d.c(new Object[]{moment}, this, cz, false, 16799).f1422a && moment != null && (cc2 = cc()) != null && cc2.i()) {
            cN(moment.getBroadcastSn());
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public void j(int i, com.xunmeng.pinduoduo.arch.foundation.a.a<Moment> aVar) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), aVar}, this, cz, false, 16818).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.r);
        while (V.hasNext()) {
            Moment moment = ((com.xunmeng.pinduoduo.timeline.new_moments.d.ai) V.next()).u;
            if (moment != null && moment.getType() == i) {
                if (aVar != null) {
                    aVar.a(moment);
                }
                arrayList.add(moment.getBroadcastSn());
            }
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
        while (V2.hasNext()) {
            K_((String) V2.next());
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.a, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, cz, false, 16770).f1422a) {
            return;
        }
        int itemViewType = getItemViewType(i);
        if (com.xunmeng.pinduoduo.timeline.d.d.a(itemViewType)) {
            int w = this.m.w(i);
            if (w >= 0 && w < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
                com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, w);
                if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.u) {
                    DynamicViewEntity dynamicViewEntity = ((com.xunmeng.pinduoduo.timeline.new_moments.d.u) aVar).C;
                    if (viewHolder instanceof com.xunmeng.pinduoduo.app_dynamic_view.f.b) {
                        ((com.xunmeng.pinduoduo.app_dynamic_view.f.b) viewHolder).bindData(dynamicViewEntity);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.base.h<?, ?> d = this.cD.d(itemViewType);
        if (d != null && (viewHolder instanceof com.xunmeng.pinduoduo.timeline.new_moments.base.a)) {
            com.xunmeng.pinduoduo.timeline.new_moments.base.a aVar2 = (com.xunmeng.pinduoduo.timeline.new_moments.base.a) viewHolder;
            aVar2.C((RecyclerView) a.C0881a.a(cc()).g(ba.f23845a).b());
            d.a(aVar2, ak(i), getDataPosition(i));
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00075ip\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", d, viewHolder, Integer.valueOf(itemViewType));
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [com.xunmeng.pinduoduo.timeline.new_moments.base.a, android.support.v7.widget.RecyclerView$ViewHolder] */
    @Override // com.xunmeng.pinduoduo.social.common.g.a, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, cz, false, 16771);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        if (com.xunmeng.pinduoduo.timeline.d.d.a(i)) {
            return ay(viewGroup);
        }
        com.xunmeng.pinduoduo.timeline.new_moments.base.h<?, ?> d = this.cD.d(i);
        if (d != null) {
            return d.onCreateCell(cc(), viewGroup, i);
        }
        return onCreateEmptyHolder(viewGroup);
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public void x(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, cz, false, 16776).f1422a) {
            return;
        }
        h(SectionEvent.obtain("cell_action_add_comment", jSONObject));
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public void y(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, cz, false, 16774).f1422a) {
            return;
        }
        h(SectionEvent.obtain("cell_action_remove_comment", jSONObject));
        if (ci.au()) {
            h(SectionEvent.obtain("cell_interaction_delete_fail_comment_reload", jSONObject));
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public void z(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, cz, false, 16777).f1422a) {
            return;
        }
        h(SectionEvent.obtain("cell_action_add_like", jSONObject));
    }

    private void as(com.xunmeng.pinduoduo.social.new_moments.b.a aVar, Class<? extends AbstractSection> cls) {
        if (com.android.efix.d.c(new Object[]{aVar, cls}, this, cz, false, 16760).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.base.o oVar = (com.xunmeng.pinduoduo.timeline.new_moments.base.o) com.xunmeng.pinduoduo.aop_defensor.l.h(this.q, aVar);
        if (oVar == null) {
            oVar = new com.xunmeng.pinduoduo.timeline.new_moments.base.o(this, aVar);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.q, aVar, oVar);
        }
        if (cls != null && ((AbstractSection) com.xunmeng.pinduoduo.aop_defensor.l.h(this.p, aVar)) == null) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                Type genericSuperclass = cls.getGenericSuperclass();
                genericSuperclass.getClass();
                AbstractSection<?> newInstance = cls.getDeclaredConstructor((Class) ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0], com.xunmeng.pinduoduo.timeline.new_moments.base.o.class).newInstance(aVar, oVar);
                PLog.logI("MomentsListByteHouse", "create section cost time :" + (System.currentTimeMillis() - currentTimeMillis), "0");
                BaseSocialFragment cc2 = cc();
                if (cc2 != null) {
                    cc2.getLifecycle().a(newInstance);
                }
                this.p.put(aVar, newInstance);
            } catch (Exception e) {
                PLog.e("MomentsListByteHouse", "addSectionModel", e);
            }
        }
    }

    public az(BaseSocialFragment baseSocialFragment) {
        super(baseSocialFragment);
        this.cA = ci.p();
        this.cB = new ArrayList(0);
        this.cD = new com.xunmeng.pinduoduo.timeline.new_moments.base.p();
        this.cC = new WeakReference<>(baseSocialFragment);
    }

    public com.xunmeng.pinduoduo.app_dynamic_view.f.b<DynamicViewEntity> ay(ViewGroup viewGroup) {
        return null;
    }

    public List<String> c() {
        return this.cB;
    }
}
