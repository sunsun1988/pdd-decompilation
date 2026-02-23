package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.app_search_common.entity.MidHintEntity;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import com.xunmeng.pinduoduo.search.entity.SearchResultEntity;
import com.xunmeng.pinduoduo.search.entity.header.SearchDirectMallEntity;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.timeline.constant.Consts;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.ListIdProvider;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements ITrack {
    private ListIdProvider b;
    private com.xunmeng.pinduoduo.search.viewmodel.a c;
    private com.xunmeng.pinduoduo.search.filter.g d;
    private com.xunmeng.pinduoduo.search.c e;
    private Context f;
    private RecyclerView g;

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        com.xunmeng.pinduoduo.search.entity.b.a A;
        SearchResultEntity e;
        if (list == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ListIdProvider listIdProvider = this.b;
        String listId = listIdProvider != null ? listIdProvider.getListId() : null;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
            int itemViewType = this.e.getItemViewType(b);
            if (itemViewType >= 40000) {
                int dataPosition = this.e.getDataPosition(b);
                if (dataPosition < this.e.E() && dataPosition >= 0 && (A = this.e.A(b)) != null) {
                    Object d = A.d();
                    if (d instanceof DynamicViewEntity) {
                        DynamicViewEntity dynamicViewEntity = (DynamicViewEntity) d;
                        RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.g.findViewHolderForAdapterPosition(b);
                        if (findViewHolderForAdapterPosition instanceof com.xunmeng.pinduoduo.app_dynamic_view.f.b) {
                            HashMap hashMap = new HashMap();
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "list_id", listId);
                            arrayList.add(new com.xunmeng.pinduoduo.app_dynamic_view.d.a(this.g.getContext(), dynamicViewEntity, ((com.xunmeng.pinduoduo.app_dynamic_view.f.b) findViewHolderForAdapterPosition).af(), hashMap, dataPosition, listId));
                        }
                    }
                }
            } else {
                if (itemViewType != 1) {
                    if (itemViewType != 2 && itemViewType != 3 && itemViewType != 4) {
                        if (itemViewType != 107) {
                            if (itemViewType != 116) {
                                if (itemViewType != 118) {
                                    if (itemViewType != 127) {
                                        if (itemViewType != 133) {
                                            if (itemViewType != 140) {
                                                if (itemViewType != 149 && itemViewType != 153) {
                                                    if (itemViewType != 179) {
                                                        if (itemViewType != 9998) {
                                                            if (itemViewType != 123 && itemViewType != 124 && itemViewType != 181 && itemViewType != 182) {
                                                                switch (itemViewType) {
                                                                    case 102:
                                                                        break;
                                                                    case 103:
                                                                        if (this.d.i()) {
                                                                            arrayList.add(new t(listId, this.d.j()));
                                                                        }
                                                                        if (this.d.n()) {
                                                                            arrayList.add(new f(this.d, listId));
                                                                        }
                                                                        if (this.d.P() && this.c.ao() != null) {
                                                                            arrayList.add(new e(this.c.ao(), listId));
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case ErrorCode.EVENT_TRANSFER_ERROR /* 104 */:
                                                                        break;
                                                                    case ConversationInfo.CONVERSATION_SUB_TYPE_MALL /* 105 */:
                                                                        break;
                                                                    default:
                                                                        switch (itemViewType) {
                                                                            case 112:
                                                                                arrayList.add(new a(this.d, listId).b());
                                                                                continue;
                                                                            case 113:
                                                                                arrayList.add(new com.xunmeng.pinduoduo.search.recharge.internal.l(listId));
                                                                                continue;
                                                                            case Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS /* 114 */:
                                                                                arrayList.add(new a(this.d, listId).c());
                                                                                continue;
                                                                        }
                                                                }
                                                            }
                                                        } else {
                                                            arrayList.add(new m(String.valueOf(b), listId));
                                                        }
                                                    } else {
                                                        com.xunmeng.pinduoduo.search.entity.j v = this.c.v();
                                                        if (v != null) {
                                                            arrayList.add(new r(v, listId, v.a()));
                                                        }
                                                    }
                                                } else {
                                                    com.xunmeng.pinduoduo.search.entity.s t = this.c.t();
                                                    if (t != null) {
                                                        arrayList.add(new ag(t, listId));
                                                    }
                                                }
                                            }
                                            SearchDirectMallEntity r = this.c.r();
                                            if (r != null) {
                                                arrayList.add(new aa(r, listId));
                                            }
                                        } else {
                                            arrayList.add(new g(this.c, listId));
                                        }
                                    }
                                } else {
                                    arrayList.add(new d(this.c, listId));
                                }
                            }
                            if (this.c.p() != null) {
                                com.xunmeng.pinduoduo.aop_defensor.l.C(arrayList, 0, new n(this.c.p(), listId));
                            }
                        } else if (this.c.s() != null) {
                            arrayList.add(new y(this.c.s(), listId));
                        }
                    }
                    com.xunmeng.pinduoduo.search.entity.b.a A2 = this.e.A(b);
                    if (A2 != null && (A2.d() instanceof MidHintEntity)) {
                        Object d2 = A2.d();
                        if (d2 instanceof MidHintEntity) {
                            MidHintEntity midHintEntity = (MidHintEntity) d2;
                            arrayList.add(new q(midHintEntity, midHintEntity.getType(), listId));
                        }
                    }
                }
                com.xunmeng.pinduoduo.search.entity.b.a A3 = this.e.A(b);
                if (A3 != null && (e = A3.e()) != null) {
                    j jVar = new j(e, this.c.P(A3), listId, this.c.Q(this.e.getDataPosition(b), this.c.P(A3)));
                    jVar.e(e.isRec());
                    RecyclerView.ViewHolder findViewHolderForAdapterPosition2 = this.g.findViewHolderForAdapterPosition(b);
                    jVar.f(com.xunmeng.pinduoduo.search.s.x.a(findViewHolderForAdapterPosition2));
                    jVar.d = com.xunmeng.pinduoduo.search.s.x.b(findViewHolderForAdapterPosition2);
                    jVar.g(com.xunmeng.pinduoduo.search.s.x.c(findViewHolderForAdapterPosition2));
                    arrayList.add(jVar);
                }
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof com.xunmeng.pinduoduo.app_search_common.f.a) {
                ((com.xunmeng.pinduoduo.app_search_common.f.a) trackable).a(this.f);
            } else if (trackable instanceof com.xunmeng.pinduoduo.app_dynamic_view.d.a) {
                ((com.xunmeng.pinduoduo.app_dynamic_view.d.a) trackable).track();
            }
        }
    }

    public b(Context context, RecyclerView recyclerView, com.xunmeng.pinduoduo.search.c cVar, com.xunmeng.pinduoduo.search.viewmodel.a aVar, com.xunmeng.pinduoduo.search.filter.g gVar) {
        this.c = aVar;
        this.e = cVar;
        this.f = context;
        this.d = gVar;
        this.g = recyclerView;
    }

    public b a(ListIdProvider listIdProvider) {
        this.b = listIdProvider;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
