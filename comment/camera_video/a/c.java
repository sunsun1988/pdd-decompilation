package com.xunmeng.pinduoduo.comment.camera_video.a;

import android.content.Context;
import android.graphics.Typeface;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.SimpleTrackable;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends RecyclerView.Adapter<b> implements ITrack {
    private final Context h;
    private final a i;
    private final List<String> j = new ArrayList();
    private int k = 0;
    private final int l;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void b(String str);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b extends RecyclerView.ViewHolder {
        private final TextView c;

        void a(String str) {
            l.O(this.c, str);
        }

        void b(boolean z) {
            Typeface defaultFromStyle;
            int a2;
            TextView textView = this.c;
            if (z) {
                defaultFromStyle = Typeface.defaultFromStyle(1);
            } else {
                defaultFromStyle = Typeface.defaultFromStyle(0);
            }
            textView.setTypeface(defaultFromStyle);
            TextView textView2 = this.c;
            if (z) {
                a2 = -1;
            } else {
                a2 = h.a("#99FFFFFF");
            }
            textView2.setTextColor(a2);
        }

        public b(View view) {
            super(view);
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f090662);
        }
    }

    public void a(List<String> list) {
        this.j.clear();
        this.j.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: b */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(this.h).inflate(R.layout.pdd_res_0x7f0c0198, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: c */
    public void onBindViewHolder(b bVar, final int i) {
        boolean z;
        final String str = (String) l.y(this.j, i);
        bVar.a(str);
        bVar.itemView.setOnClickListener(new View.OnClickListener(this, i, str) { // from class: com.xunmeng.pinduoduo.comment.camera_video.a.d

            /* renamed from: a  reason: collision with root package name */
            private final c f13500a;
            private final int b;
            private final String c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f13500a.g(this.b, this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13500a = this;
                this.b = i;
                this.c = str;
            }
        });
        if (this.k == i) {
            z = true;
        } else {
            z = false;
        }
        bVar.b(z);
    }

    public void e(int i) {
        if (this.k != i && i < l.u(this.j)) {
            notifyItemChanged(this.k, 2);
            this.k = i;
            notifyItemChanged(i, 1);
        }
    }

    public String f() {
        int i = this.k;
        if (i < 0) {
            i = 0;
        }
        if (i >= l.u(this.j)) {
            return com.pushsdk.a.d;
        }
        return (String) l.y(this.j, i);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && l.u(list) > 0) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                int b2 = p.b((Integer) V.next());
                if (b2 < l.u(this.j)) {
                    arrayList.add(new SimpleTrackable(l.y(this.j, b2)));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(int i, String str, View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000738E", "0");
        e(i);
        this.i.b(str);
        if (this.l == 1) {
            EventTrackSafetyUtils.with(this.h).pageElSn(3370613).append("ps_category", str).click().track();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.j);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (this.l == 1 && list != null && l.u(list) > 0) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable != null) {
                    EventTrackSafetyUtils.with(this.h).pageElSn(3370613).append("ps_category", trackable.t).impr().track();
                }
            }
        }
    }

    public c(Context context, int i, a aVar) {
        this.h = context;
        this.i = aVar;
        this.l = i;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: d */
    public void onBindViewHolder(b bVar, int i, List list) {
        if (list.isEmpty()) {
            onBindViewHolder(bVar, i);
            return;
        }
        boolean z = false;
        if (p.b((Integer) l.y(list, 0)) == 1) {
            z = true;
        }
        bVar.b(z);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
