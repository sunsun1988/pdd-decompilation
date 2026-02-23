package com.xunmeng.pinduoduo.pisces.a;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.pisces.a.e;
import com.xunmeng.pinduoduo.pisces.entity.MediaEntity;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final com.xunmeng.pinduoduo.pisces.c.d d;
    private List<MediaEntity> e = new ArrayList();
    private boolean f;
    private boolean g;
    private ItemFlex h;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends RecyclerView.ViewHolder {
        private TextView c;

        public static a a(ViewGroup viewGroup, com.xunmeng.pinduoduo.pisces.c.d dVar, boolean z) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0408, viewGroup, false), dVar, z);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void b(com.xunmeng.pinduoduo.pisces.c.d dVar, View view) {
            if (dVar != null) {
                dVar.h();
            }
        }

        public a(View view, final com.xunmeng.pinduoduo.pisces.c.d dVar, boolean z) {
            super(view);
            int i;
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091782);
            this.c = textView;
            if (textView != null) {
                if (z) {
                    i = R.string.app_pisces_camera_title;
                } else {
                    i = R.string.app_pisces_camera_title_v2;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(i));
            }
            view.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(dVar) { // from class: com.xunmeng.pinduoduo.pisces.a.h
                private final com.xunmeng.pinduoduo.pisces.c.d b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view2) {
                    e.a.b(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = dVar;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public long getFastClickInterval() {
                    return com.xunmeng.pinduoduo.social.common.view.r.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                public void onClick(View view2) {
                    com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
                }
            });
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 2) {
            return a.a(viewGroup, this.d, this.g);
        }
        return i.a(viewGroup);
    }

    public int a(int i) {
        return i - this.h.getPositionStart(1);
    }

    public void b(List<MediaEntity> list) {
        if (list != null && !list.isEmpty()) {
            this.e.clear();
            this.e.addAll(list);
            notifyDataSetChanged();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074nR", "0");
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.h.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.h.getItemViewType(i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof i) {
            int a2 = a(i);
            if (a2 >= 0 && a2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.e)) {
                ((i) viewHolder).b((MediaEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, a2));
                return;
            }
            PLog.logI("MediaAdapter", "onBindViewHolder realPosition is " + a2, "0");
        }
    }

    public e(com.xunmeng.pinduoduo.pisces.c.d dVar, boolean z, boolean z2) {
        ItemFlex itemFlex = new ItemFlex();
        this.h = itemFlex;
        itemFlex.add(2, new ICondition(this) { // from class: com.xunmeng.pinduoduo.pisces.a.f

            /* renamed from: a  reason: collision with root package name */
            private final e f19262a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f19262a.c();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19262a = this;
            }
        });
        ItemFlex itemFlex2 = this.h;
        List<MediaEntity> list = this.e;
        list.getClass();
        itemFlex2.add(1, g.b(list));
        this.d = dVar;
        this.f = z;
        this.g = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean c() {
        return this.f;
    }
}
