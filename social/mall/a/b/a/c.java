package com.xunmeng.pinduoduo.social.mall.a.b.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.MediaBrief;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.social.mall.a.b.a.c;
import com.xunmeng.pinduoduo.social.mall.entity.MallMoment;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends RecyclerView.Adapter<a> implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22256a;
    private final Context e;
    private MallMoment f;
    private final com.xunmeng.pinduoduo.social.mall.a.e.c g;
    private final List<MediaBrief> h = new ArrayList(0);

    public void b(MallMoment mallMoment, List<MediaBrief> list) {
        if (com.android.efix.d.c(new Object[]{mallMoment, list}, this, f22256a, false, 14091).f1422a) {
            return;
        }
        this.f = mallMoment;
        this.h.clear();
        this.h.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: c */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f22256a, false, 14096);
        if (c.f1422a) {
            return (a) c.b;
        }
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0597, viewGroup, false), this.g);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: d */
    public void onBindViewHolder(a aVar, int i) {
        if (!com.android.efix.d.c(new Object[]{aVar, new Integer(i)}, this, f22256a, false, 14098).f1422a && i >= 0 && i < l.u(this.h)) {
            aVar.b(this.f, (MediaBrief) l.y(this.h, i));
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f22256a, false, 14103);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Integer num = (Integer) V.next();
            if (num != null && p.b(num) >= 0 && p.b(num) < l.u(this.h)) {
                arrayList.add(new com.xunmeng.pinduoduo.social.mall.entity.a.b((MediaBrief) l.y(this.h, p.b(num))));
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f22256a, false, 14099);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return l.u(this.h);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f22256a, false, 14107).f1422a) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            if (((Trackable) V.next()) instanceof com.xunmeng.pinduoduo.social.mall.entity.a.b) {
                com.xunmeng.pinduoduo.social.mall.c.c.a(this.e, this.f, this.g).pageElSn(8542272).impr().track();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f22256a, false, 14110).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f22257a;
        private MallMoment d;
        private final com.xunmeng.pinduoduo.social.mall.a.e.c e;
        private final RoundedImageView f;
        private final ImageView g;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public void c(View view) {
            if (com.android.efix.d.c(new Object[]{view}, this, f22257a, false, 14095).f1422a) {
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000752c", "0");
            MallMoment mallMoment = this.d;
            if (mallMoment != null && !TextUtils.isEmpty(mallMoment.getJumpUrl())) {
                RouterService.getInstance().go(view.getContext(), this.d.getJumpUrl(), com.xunmeng.pinduoduo.social.mall.c.c.b(view.getContext(), this.d, this.e).pageElSn(8542272).click().track());
            }
        }

        public void b(MallMoment mallMoment, MediaBrief mediaBrief) {
            int i = 0;
            if (com.android.efix.d.c(new Object[]{mallMoment, mediaBrief}, this, f22257a, false, 14088).f1422a) {
                return;
            }
            this.d = mallMoment;
            if (mediaBrief != null) {
                l.T(this.itemView, 0);
                com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).load(mediaBrief.getImageUrl()).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).centerCrop().into(this.f);
                ImageView imageView = this.g;
                if (!TextUtils.equals("video", mediaBrief.getType())) {
                    i = 8;
                }
                l.U(imageView, i);
                return;
            }
            l.T(this.itemView, 8);
        }

        public a(View view, com.xunmeng.pinduoduo.social.mall.a.e.c cVar) {
            super(view);
            this.f = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f09138f);
            this.g = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b93);
            view.setOnClickListener(new q(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.a.d
                private final c.a b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view2) {
                    this.b.c(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public long getFastClickInterval() {
                    return r.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                public void onClick(View view2) {
                    r.a(this, view2);
                }
            });
            this.e = cVar;
        }
    }

    public c(Context context, com.xunmeng.pinduoduo.social.mall.a.e.c cVar) {
        this.e = context;
        this.g = cVar;
    }
}
