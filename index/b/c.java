package com.xunmeng.pinduoduo.index.b;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.index.entity.FirstCategoryOpt;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends RecyclerView.Adapter<f> implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public Context f16665a;
    public String c;
    public String d;
    public boolean e;
    private com.xunmeng.pinduoduo.index.entity.a j;
    public List<FirstCategoryOpt> b = new ArrayList();
    private Map<String, Drawable> k = new WeakHashMap();
    private View.OnClickListener l = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.index.b.c.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getTag() instanceof FirstCategoryOpt) {
                c.this.f((FirstCategoryOpt) view.getTag());
            }
        }
    };
    private View.OnClickListener m = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.index.b.c.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (aa.a()) {
                return;
            }
            com.xunmeng.pinduoduo.index.entity.a aVar = null;
            if (view.getTag() instanceof com.xunmeng.pinduoduo.index.entity.a) {
                aVar = (com.xunmeng.pinduoduo.index.entity.a) view.getTag();
            }
            int f = com.xunmeng.pinduoduo.index.entity.a.f(aVar);
            if (f != 0) {
                if (f != 1) {
                    if (f != 2 || aVar == null) {
                        return;
                    }
                    RouterService.getInstance().go(c.this.f16665a, aVar.e(), EventTrackSafetyUtils.with(c.this.f16665a).pageElSn(376916).append("opt_id", "1").idx(c.this.getItemCount() - 1).click().track());
                    return;
                }
                if (l.u(c.this.b) > 10) {
                    if (c.this.e) {
                        EventTrackSafetyUtils.with(c.this.f16665a).click().pageElSn(2245016).append("open_or_close", 1).track();
                        c.this.e = false;
                    } else {
                        EventTrackSafetyUtils.with(c.this.f16665a).click().pageElSn(2245016).append("open_or_close", 0).track();
                        c.this.e = true;
                    }
                }
                c.this.notifyDataSetChanged();
                return;
            }
            Map<String, String> track = EventTrackSafetyUtils.with(c.this.f16665a).pageElSn(376916).appendSafely("opt_id", c.this.c).idx(c.this.getItemCount() - 1).click().track();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("page_from", "24");
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            String str = c.this.c;
            RouterService.getInstance().builder(c.this.f16665a, PageUrlJoint.category("category", str, "1&opt_name=" + c.this.d)).s(jSONObject).t(track).r();
        }
    };

    private void n(FirstCategoryOpt firstCategoryOpt, int i, String str) {
        Map<String, String> track = EventTrackSafetyUtils.with(this.f16665a).pageElSn(376916).appendSafely("p_rec", (Object) firstCategoryOpt.p_rec).appendSafely("goods_id", firstCategoryOpt.goods_id).appendSafely("opt_id", firstCategoryOpt.id).appendSafely("link_url", firstCategoryOpt.link_url).appendSafely("brand_id", firstCategoryOpt.brand_id).idx(i).click().track();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("page_from", "24");
            if (!TextUtils.isEmpty(firstCategoryOpt.goods_id)) {
                jSONObject.put("goods_id", firstCategoryOpt.goods_id);
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        String str2 = firstCategoryOpt.link_url;
        if (TextUtils.isEmpty(str2)) {
            String str3 = firstCategoryOpt.id;
            str2 = PageUrlJoint.category("category", str3, str + "&opt_name=" + firstCategoryOpt.opt_name);
        }
        RouterService.getInstance().builder(this.f16665a, str2).s(jSONObject).t(track).r();
    }

    public void f(FirstCategoryOpt firstCategoryOpt) {
        int indexOf = this.b.indexOf(firstCategoryOpt);
        if (indexOf >= 0) {
            n(firstCategoryOpt, indexOf, "2");
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                int b = p.b((Integer) V.next());
                if (l.u(this.b) > 10 && com.xunmeng.pinduoduo.index.entity.a.f(this.j) == 1 && b == getItemCount() - 1) {
                    if (this.e) {
                        arrayList.add(new e(true));
                    } else {
                        arrayList.add(new e(false));
                    }
                } else if (b <= l.u(this.b) - 1) {
                    arrayList.add(new a((FirstCategoryOpt) l.y(this.b, b), b));
                }
            }
            return arrayList;
        }
        return null;
    }

    public void g(String str, String str2, List<FirstCategoryOpt> list, com.xunmeng.pinduoduo.index.entity.a aVar, boolean z) {
        this.c = str;
        this.d = str2;
        if (!q.a(this.j, aVar)) {
            this.e = z;
        }
        this.j = aVar;
        this.b.clear();
        this.b.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        int f = com.xunmeng.pinduoduo.index.entity.a.f(this.j);
        if (f != 0) {
            if (f != 1) {
                if (f != 2) {
                    if (f != 3) {
                        return 0;
                    }
                    return l.u(this.b);
                }
            } else if (l.u(this.b) <= 10) {
                return l.u(this.b);
            } else {
                if (this.e) {
                    return ((l.u(this.b) / 5) + 1) * 5;
                }
                return Math.min(l.u(this.b), 10);
            }
        }
        return l.u(this.b) + 1;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: i */
    public void onBindViewHolder(f fVar, int i) {
        com.xunmeng.pinduoduo.index.entity.a aVar;
        int f = com.xunmeng.pinduoduo.index.entity.a.f(this.j);
        if (f != 0) {
            if (f != 1) {
                if (f != 2) {
                    if (f == 3) {
                        FirstCategoryOpt firstCategoryOpt = (FirstCategoryOpt) l.y(this.b, i);
                        fVar.a(firstCategoryOpt);
                        fVar.itemView.setTag(firstCategoryOpt);
                        fVar.itemView.setOnClickListener(this.l);
                    }
                } else if (i < getItemCount() - 1) {
                    FirstCategoryOpt firstCategoryOpt2 = (FirstCategoryOpt) l.y(this.b, i);
                    fVar.a(firstCategoryOpt2);
                    fVar.itemView.setTag(firstCategoryOpt2);
                    fVar.itemView.setOnClickListener(this.l);
                } else {
                    com.xunmeng.pinduoduo.index.entity.a aVar2 = this.j;
                    if (aVar2 != null) {
                        fVar.c(aVar2.b(), this.j.c(), this.k, f);
                        fVar.itemView.setTag(this.j);
                        fVar.itemView.setOnClickListener(this.m);
                    }
                }
            } else if (l.u(this.b) <= 10) {
                FirstCategoryOpt firstCategoryOpt3 = (FirstCategoryOpt) l.y(this.b, i);
                fVar.a(firstCategoryOpt3);
                fVar.itemView.setTag(firstCategoryOpt3);
                fVar.itemView.setOnClickListener(this.l);
            } else if (this.e) {
                if (i <= l.u(this.b) - 1) {
                    FirstCategoryOpt firstCategoryOpt4 = (FirstCategoryOpt) l.y(this.b, i);
                    fVar.a(firstCategoryOpt4);
                    fVar.itemView.setTag(firstCategoryOpt4);
                    fVar.itemView.setOnClickListener(this.l);
                } else if (i > l.u(this.b) - 1 && i < getItemCount() - 1) {
                    fVar.b();
                    fVar.itemView.setTag(null);
                    fVar.itemView.setOnClickListener(null);
                } else if (i == getItemCount() - 1 && (aVar = this.j) != null) {
                    fVar.c(aVar.d(), this.j.a(), this.k, f);
                    fVar.itemView.setTag(this.j);
                    fVar.itemView.setOnClickListener(this.m);
                }
            } else if (i < getItemCount() - 1) {
                FirstCategoryOpt firstCategoryOpt5 = (FirstCategoryOpt) l.y(this.b, i);
                fVar.a(firstCategoryOpt5);
                fVar.itemView.setTag(firstCategoryOpt5);
                fVar.itemView.setOnClickListener(this.l);
            } else {
                com.xunmeng.pinduoduo.index.entity.a aVar3 = this.j;
                if (aVar3 != null) {
                    fVar.c(aVar3.b(), this.j.c(), this.k, f);
                    fVar.itemView.setTag(this.j);
                    fVar.itemView.setOnClickListener(this.m);
                }
            }
        } else if (i < getItemCount() - 1) {
            FirstCategoryOpt firstCategoryOpt6 = (FirstCategoryOpt) l.y(this.b, i);
            fVar.a(firstCategoryOpt6);
            fVar.itemView.setTag(firstCategoryOpt6);
            fVar.itemView.setOnClickListener(this.l);
        } else {
            fVar.d();
            fVar.itemView.setTag(null);
            fVar.itemView.setOnClickListener(this.m);
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof e) {
                    EventTrackSafetyUtils.with(this.f16665a).impr().pageElSn(2245016).append("open_or_close", p.g((Boolean) ((e) trackable).t) ? 1 : 0).track();
                } else if (trackable instanceof a) {
                    a aVar = (a) trackable;
                    FirstCategoryOpt firstCategoryOpt = (FirstCategoryOpt) aVar.t;
                    EventTrackSafetyUtils.with(this.f16665a).pageElSn(376916).appendTrans("p_rec", firstCategoryOpt.p_rec).appendSafely("goods_id", firstCategoryOpt.goods_id).appendSafely("opt_id", firstCategoryOpt.id).appendSafely("brand_id", firstCategoryOpt.brand_id).appendSafely("link_url", firstCategoryOpt.link_url).idx(aVar.f16664a).impr().track();
                }
            }
        }
    }

    public c(Context context) {
        this.f16665a = context;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: h */
    public f onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate;
        if (com.xunmeng.pinduoduo.index.d.a.g()) {
            inflate = b.a(viewGroup.getContext());
        } else {
            inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c02ae, viewGroup, false);
        }
        return new f(inflate);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
