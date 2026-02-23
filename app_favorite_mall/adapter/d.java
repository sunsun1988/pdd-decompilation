package com.xunmeng.pinduoduo.app_favorite_mall.adapter;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.c;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends RecyclerView.Adapter implements ITrack {
    private float b;
    private final List<com.xunmeng.pinduoduo.app_favorite_mall.entity.c> c = new ArrayList();
    private final LayoutInflater d;
    private PDDFragment e;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a extends RecyclerView.ViewHolder implements View.OnClickListener {
        private final int g;
        private final ImageView h;
        private final TextView i;
        private final TextView j;
        private final TextView k;
        private final TextView l;
        private c.b m;
        private com.xunmeng.pinduoduo.app_favorite_mall.entity.c n;
        private PDDFragment o;
        private String p;
        private int q;

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ Goods.TagEntity c(List list) {
            return (Goods.TagEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ Goods.TagEntity e(List list) {
            return (Goods.TagEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
        }

        private void r(String str) {
            if (TextUtils.equals(this.p, str)) {
                return;
            }
            this.p = str;
            if (TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, str);
                return;
            }
            while (com.xunmeng.pinduoduo.util.ak.b(this.i, str) > this.g && com.xunmeng.pinduoduo.aop_defensor.l.m(str) != 0) {
                str = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, str);
        }

        private void s(c.b bVar) {
            if (bVar == null) {
                this.k.setVisibility(4);
                return;
            }
            this.k.setVisibility(0);
            if (bVar.equals(this.m)) {
                return;
            }
            this.m = bVar;
            String a2 = bVar.a();
            String regularFormatPrice = SourceReFormat.regularFormatPrice(bVar.c());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i = 16; i >= 9; i--) {
                if (spannableStringBuilder.length() > 0) {
                    spannableStringBuilder.clear();
                }
                float f = 0.0f;
                if (!TextUtils.isEmpty(a2)) {
                    this.l.setTextSize(1, i - 4);
                    f = 0.0f + this.l.getPaint().measureText(a2);
                }
                if (!TextUtils.isEmpty(regularFormatPrice)) {
                    int i2 = i - 4;
                    spannableStringBuilder.append((CharSequence) t(ImString.getString((int) R.string.app_base_rmb), i2));
                    spannableStringBuilder.append((CharSequence) " ");
                    spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(1.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    int indexOf = regularFormatPrice.indexOf(".");
                    if (indexOf != -1 && indexOf < com.xunmeng.pinduoduo.aop_defensor.l.m(regularFormatPrice)) {
                        spannableStringBuilder.append((CharSequence) t(com.xunmeng.pinduoduo.aop_defensor.i.b(regularFormatPrice, 0, indexOf), i));
                        spannableStringBuilder.append((CharSequence) t(com.xunmeng.pinduoduo.aop_defensor.i.b(regularFormatPrice, indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m(regularFormatPrice)), i2));
                    } else {
                        spannableStringBuilder.append((CharSequence) t(regularFormatPrice, i));
                    }
                    f += this.k.getPaint().measureText(spannableStringBuilder, 0, spannableStringBuilder.length());
                }
                if (f <= this.g) {
                    break;
                }
            }
            if (TextUtils.isEmpty(a2)) {
                this.l.setVisibility(8);
            } else {
                this.l.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, a2);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, spannableStringBuilder);
        }

        private SpannableString t(String str, int i) {
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new AbsoluteSizeSpan(i, true), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str), 33);
            return spannableString;
        }

        public void b(com.xunmeng.pinduoduo.app_favorite_mall.entity.c cVar, int i) {
            if (cVar == null) {
                return;
            }
            this.q = i;
            this.n = cVar;
            String d = cVar.d();
            GlideUtils.Builder imageCDNParams = GlideUtils.with(this.itemView.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN);
            int i2 = this.g;
            GlideUtils.Builder load = imageCDNParams.override(i2, i2).load(cVar.n());
            if (!TextUtils.isEmpty(d)) {
                load = load.watermark(d).wmSize(400);
            }
            load.into(this.h);
            r(cVar.k());
            Goods.TagEntity tagEntity = (Goods.TagEntity) com.xunmeng.pinduoduo.arch.foundation.b.f.c(cVar.m()).g(e.f7307a).h(f.f7308a).j(null);
            if (tagEntity != null) {
                this.j.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, tagEntity.getText());
                this.j.setTextColor(com.xunmeng.pinduoduo.util.r.b(tagEntity.getTextColor(), -2085340));
            } else {
                this.j.setVisibility(4);
            }
            s(cVar.h());
        }

        public a(View view, int i, PDDFragment pDDFragment) {
            super(view);
            ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aa5);
            this.h = imageView;
            this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c2);
            this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f091a80);
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
            this.k = textView;
            textView.getPaint().setFakeBoldText(true);
            this.l = (TextView) view.findViewById(R.id.pdd_res_0x7f091a7c);
            this.g = i;
            view.getLayoutParams().width = i;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            imageView.getLayoutParams().height = i;
            layoutParams.width = i;
            this.o = pDDFragment;
            imageView.setColorFilter(new PorterDuffColorFilter(134217728, PorterDuff.Mode.SRC_OVER));
            view.setOnClickListener(this);
        }

        public static a a(LayoutInflater layoutInflater, ViewGroup viewGroup, float f, PDDFragment pDDFragment) {
            return new a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0244, viewGroup, false), (int) f, pDDFragment);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ boolean d(List list) {
            return !list.isEmpty();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ boolean f(List list) {
            return !list.isEmpty();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.xunmeng.pinduoduo.app_favorite_mall.entity.c cVar;
            if (com.xunmeng.pinduoduo.util.aa.a() || (cVar = this.n) == null) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000724l\u0005\u0007%s", "0", cVar.l());
            Goods.TagEntity tagEntity = (Goods.TagEntity) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.n.m()).g(g.f7309a).h(h.f7310a).j(null);
            EventTrackSafetyUtils.with(this.o).pageElSn(5836664).appendSafely("idx", (Object) Integer.valueOf(this.q)).appendSafely("p_rec", (Object) this.n.i()).appendSafely("goods_id", this.n.j()).appendSafely("rec_tag_type", (Object) this.n.o()).click().track();
            RouterService.getInstance().go(this.itemView.getContext(), this.n.l(), null);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return a.a(this.d, viewGroup, this.b, this.e);
        }
        return EmptyHolder.create(viewGroup, R.layout.pdd_res_0x7f0c00ad);
    }

    public void a(List<com.xunmeng.pinduoduo.app_favorite_mall.entity.c> list) {
        if (list != null && !list.isEmpty()) {
            this.c.clear();
            this.c.addAll(list);
            notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        com.xunmeng.pinduoduo.app_favorite_mall.entity.c cVar;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0 && this.e != null) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (getItemViewType(b) == 1 && b >= 0 && b < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) && (cVar = (com.xunmeng.pinduoduo.app_favorite_mall.entity.c) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, b)) != null) {
                    arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.track.t(cVar, this.e.getListId(), b));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
            return 1;
        }
        return 2;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if ((viewHolder instanceof a) && i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
            ((a) viewHolder).b((com.xunmeng.pinduoduo.app_favorite_mall.entity.c) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i), i);
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof com.xunmeng.pinduoduo.app_favorite_mall.track.t) {
                    ((com.xunmeng.pinduoduo.app_favorite_mall.track.t) trackable).a(this.e);
                }
            }
        }
    }

    public d(PDDFragment pDDFragment, float f, LayoutInflater layoutInflater) {
        this.b = ScreenUtil.dip2px(128.0f);
        this.b = f;
        this.d = layoutInflater;
        this.e = pDDFragment;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
