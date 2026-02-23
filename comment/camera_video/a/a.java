package com.xunmeng.pinduoduo.comment.camera_video.a;

import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleImageView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.comment.camera_video.a.a;
import com.xunmeng.pinduoduo.comment.camera_video.t;
import com.xunmeng.pinduoduo.comment.model.CommentCameraViewModel;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.RoundedCornersTransformation;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.SimpleTrackable;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public final Context f13496a;
    public final b b;
    public String d;
    public CommentCameraViewModel e;
    private final LayoutInflater j;
    private final List<com.xunmeng.pinduoduo.comment.model.d> i = new ArrayList();
    public int c = 0;
    private final int k = 1;
    private final int l = 2;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.comment.camera_video.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0580a extends RecyclerView.ViewHolder {
        private final Context c;
        private final ImageView d;
        private final ImageView e;
        private final TextView f;
        private final b g;
        private boolean h;

        public void a(final com.xunmeng.pinduoduo.comment.model.d dVar) {
            int i;
            String stringForAop;
            if (dVar == null) {
                return;
            }
            boolean f = com.xunmeng.pinduoduo.comment.k.a.f();
            this.h = f;
            ImageView imageView = this.d;
            if (f) {
                i = R.drawable.pdd_res_0x7f0701a0;
            } else {
                i = R.drawable.pdd_res_0x7f07019f;
            }
            imageView.setImageResource(i);
            TextView textView = this.f;
            if (this.h) {
                stringForAop = ImString.getStringForAop(this.c.getResources(), R.string.app_comment_camera_almighty_filter_status_open);
            } else {
                stringForAop = ImString.getStringForAop(this.c.getResources(), R.string.app_comment_camera_almighty_filter_status_close);
            }
            l.O(textView, stringForAop);
            this.itemView.setOnClickListener(new View.OnClickListener(this, dVar) { // from class: com.xunmeng.pinduoduo.comment.camera_video.a.b

                /* renamed from: a  reason: collision with root package name */
                private final a.C0580a f13499a;
                private final com.xunmeng.pinduoduo.comment.model.d b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f13499a.b(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13499a = this;
                    this.b = dVar;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(com.xunmeng.pinduoduo.comment.model.d dVar, View view) {
            int i;
            String stringForAop;
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007389", "0");
            boolean z = !this.h;
            this.h = z;
            com.xunmeng.pinduoduo.comment.k.a.e(z);
            ImageView imageView = this.d;
            if (this.h) {
                i = R.drawable.pdd_res_0x7f0701a0;
            } else {
                i = R.drawable.pdd_res_0x7f07019f;
            }
            imageView.setImageResource(i);
            TextView textView = this.f;
            if (this.h) {
                stringForAop = ImString.getStringForAop(this.c.getResources(), R.string.app_comment_camera_almighty_filter_status_open);
            } else {
                stringForAop = ImString.getStringForAop(this.c.getResources(), R.string.app_comment_camera_almighty_filter_status_close);
            }
            l.O(textView, stringForAop);
            b bVar = this.g;
            if (bVar != null) {
                bVar.a(dVar, true);
            }
            t.i(this.c, this.h);
        }

        public C0580a(Context context, View view, b bVar) {
            super(view);
            this.c = context;
            this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090170);
            this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f09016e);
            this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f090171);
            this.g = bVar;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void a(com.xunmeng.pinduoduo.comment.model.d dVar, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class c extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final FlexibleView f13497a;
        private final TextView f;
        private final ImageView g;
        private final FlexibleImageView h;

        public c(View view) {
            super(view);
            this.f = (TextView) view.findViewById(R.id.title);
            this.g = (ImageView) view.findViewById(R.id.pdd_res_0x7f090668);
            this.f13497a = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f090664);
            FlexibleImageView flexibleImageView = (FlexibleImageView) view.findViewById(R.id.pdd_res_0x7f090669);
            this.h = flexibleImageView;
            if (flexibleImageView != null) {
                flexibleImageView.setVisibility(0);
            }
        }

        private void i(com.xunmeng.pinduoduo.comment.model.d dVar, int i) {
            if (TextUtils.equals(a.this.d, dVar.getFilterName())) {
                this.f13497a.setVisibility(0);
                a.this.c = i;
                return;
            }
            this.f13497a.setVisibility(8);
        }

        public void c(final com.xunmeng.pinduoduo.comment.model.d dVar, final int i) {
            if (dVar == null) {
                return;
            }
            l.O(this.f, dVar.a());
            GlideUtils.with(a.this.f13496a).load(dVar.getFilterSampleUrl()).transform(new RoundedCornersTransformation(a.this.f13496a, a.this.f13496a.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0800f2), 0)).build().into(this.g);
            i(dVar, i);
            this.g.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.comment.camera_video.a.a.c.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    String str = com.pushsdk.a.d;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000738I", "0");
                    if (TextUtils.equals(a.this.d, dVar.getFilterName())) {
                        a.this.b.a(dVar, false);
                        return;
                    }
                    a.this.d = dVar.getFilterName();
                    com.xunmeng.pinduoduo.comment.k.a.k(a.this.d);
                    c.this.f13497a.setVisibility(0);
                    a.this.notifyItemChanged(a.this.c, 1);
                    a.this.c = i;
                    a.this.b.a(dVar, true);
                    EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(a.this.f13496a);
                    with.pageElSn(3260036);
                    List<String> g = a.this.e.c().g();
                    if (i < l.u(g)) {
                        with.append("ps_category", (String) l.y(g, i));
                    }
                    with.append("ps_type", dVar.a());
                    with.click().track();
                    if (i < l.u(g)) {
                        str = (String) l.y(g, i);
                    }
                    t.j(a.this.f13496a, str, dVar.a(), 1);
                }
            });
        }

        public void d() {
            this.f13497a.setVisibility(0);
        }

        public void e() {
            this.f13497a.setVisibility(8);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 2) {
            return new C0580a(this.f13496a, this.j.inflate(R.layout.pdd_res_0x7f0c0187, viewGroup, false), this.b);
        }
        return new c(this.j.inflate(R.layout.pdd_res_0x7f0c01a1, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (!x.a(this.f13496a)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null && l.u(list) > 0) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                int b2 = p.b((Integer) V.next());
                if (getItemViewType(b2) != 2) {
                    JSONObject jSONObject = new JSONObject();
                    if (b2 < l.u(this.i)) {
                        List<String> g = this.e.c().g();
                        if (g != null) {
                            try {
                                if (b2 < l.u(g)) {
                                    jSONObject.put("ps_category", l.y(g, b2));
                                }
                            } catch (JSONException e) {
                                Logger.e("FilterAdapter", e);
                            }
                        }
                        if (l.y(this.i, b2) != null) {
                            jSONObject.put("ps_type", ((com.xunmeng.pinduoduo.comment.model.d) l.y(this.i, b2)).a());
                        }
                        arrayList.add(new SimpleTrackable(jSONObject.toString()));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (l.u(this.i) > i && (l.y(this.i, i) instanceof com.xunmeng.pinduoduo.comment.model.a)) {
            return 2;
        }
        return 1;
    }

    public void h(com.xunmeng.pinduoduo.comment.model.d dVar, int i) {
        if (this.c != i && l.u(this.i) > i && dVar != null && TextUtils.equals(((com.xunmeng.pinduoduo.comment.model.d) l.y(this.i, i)).getFilterName(), dVar.getFilterName())) {
            this.d = dVar.getFilterName();
            notifyItemChanged(this.c, 1);
            this.c = i;
            notifyItemChanged(i, 2);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if ((viewHolder instanceof c) && l.u(this.i) > i) {
            ((c) viewHolder).c((com.xunmeng.pinduoduo.comment.model.d) l.y(this.i, i), i);
        }
        if ((viewHolder instanceof C0580a) && l.u(this.i) > i) {
            ((C0580a) viewHolder).a((com.xunmeng.pinduoduo.comment.model.d) l.y(this.i, i));
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof SimpleTrackable) {
                    try {
                        JSONObject a2 = k.a((String) trackable.t);
                        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(this.f13496a);
                        with.append("ps_type", a2.optString("ps_type"));
                        String optString = a2.optString("ps_category");
                        if (!TextUtils.isEmpty(optString)) {
                            with.append("ps_category", optString);
                        }
                        with.pageElSn(3260036).impr().track();
                    } catch (JSONException e) {
                        Logger.e("FilterAdapter", e);
                    }
                }
            }
        }
    }

    public a(Context context, b bVar, String str) {
        CommentCameraViewModel commentCameraViewModel;
        this.f13496a = context;
        this.j = LayoutInflater.from(context);
        this.b = bVar;
        this.d = str;
        if (context instanceof FragmentActivity) {
            commentCameraViewModel = CommentCameraViewModel.a((FragmentActivity) context);
        } else {
            commentCameraViewModel = new CommentCameraViewModel();
        }
        this.e = commentCameraViewModel;
    }

    public void f(List<com.xunmeng.pinduoduo.comment.model.d> list, int i) {
        com.xunmeng.pinduoduo.comment.model.d dVar;
        if (l.u(list) > 0) {
            this.i.clear();
            this.i.addAll(list);
            if (TextUtils.isEmpty(this.d)) {
                int i2 = 1;
                this.c = (i != 1 || l.u(this.i) <= 1) ? 0 : 0;
                int u = l.u(this.i);
                int i3 = this.c;
                if (u > i3) {
                    dVar = (com.xunmeng.pinduoduo.comment.model.d) l.y(this.i, i3);
                } else {
                    dVar = new com.xunmeng.pinduoduo.comment.model.d();
                }
                if (dVar != null) {
                    this.d = dVar.getFilterName();
                }
            }
            notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        int itemViewType = getItemViewType(i);
        if (itemViewType == 1) {
            if (list.isEmpty()) {
                onBindViewHolder(viewHolder, i);
                return;
            }
            int b2 = p.b((Integer) l.y(list, 0));
            if (b2 != 1) {
                if (b2 == 2) {
                    ((c) viewHolder).d();
                    return;
                }
                return;
            }
            ((c) viewHolder).e();
        } else if (itemViewType == 2 && list.isEmpty()) {
            onBindViewHolder(viewHolder, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public List<com.xunmeng.pinduoduo.comment.model.d> g() {
        return this.i;
    }
}
