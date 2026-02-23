package com.xunmeng.pinduoduo.comment.ui.continuous;

import android.graphics.Bitmap;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment.ui.continuous.a;
import com.xunmeng.pinduoduo.comment.ui.continuous.g;
import com.xunmeng.pinduoduo.entity.BaseMedia;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private boolean A;
    private String B;
    private int C;
    private boolean D;

    /* renamed from: a  reason: collision with root package name */
    public final List<BaseMedia> f13701a;
    public g.a b;
    public boolean c;
    public final int d;
    private int x = 6;
    private final ItemFlex y;
    private LayoutInflater z;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.comment.ui.continuous.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class C0593a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        protected RoundedImageView f13702a;
        protected ImageView b;
        protected ImageView c;

        public C0593a(View view) {
            super(view);
            this.f13702a = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090b8b);
            this.b = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a50);
            this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a42);
            if (a.this.c) {
                l.U(this.b, 8);
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class b extends C0593a {
        public b(View view) {
            super(view);
        }

        public void f(final int i, Bitmap bitmap, boolean z) {
            l.U(this.c, 8);
            this.f13702a.setImageBitmap(bitmap);
            this.f13702a.setOnClickListener(new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.comment.ui.continuous.c

                /* renamed from: a  reason: collision with root package name */
                private final a.b f13704a;
                private final int b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f13704a.h(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13704a = this;
                    this.b = i;
                }
            });
            this.b.setOnClickListener(new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.comment.ui.continuous.d

                /* renamed from: a  reason: collision with root package name */
                private final a.b f13705a;
                private final int b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f13705a.g(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13705a = this;
                    this.b = i;
                }
            });
            if (z) {
                this.f13702a.setBorderColor(-2085340);
            } else {
                this.f13702a.setBorderColor(16777215);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(int i, View view) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073b0", "0");
            if (a.this.b != null && i < l.u(a.this.f13701a)) {
                a.this.b.f(i, new ArrayList(a.this.f13701a));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void h(int i, View view) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073b1", "0");
            if (a.this.b != null && i < l.u(a.this.f13701a)) {
                a.this.b.e(i, new ArrayList(a.this.f13701a));
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class c extends C0593a {
        public c(View view) {
            super(view);
        }

        public void f(final int i, BaseMedia baseMedia, boolean z) {
            int i2;
            ImageView imageView = this.c;
            if (baseMedia.isVideo) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            l.U(imageView, i2);
            GlideUtils.with(this.itemView.getContext()).load(baseMedia.path).override(a.this.d, a.this.d).centerCrop().into(this.f13702a);
            this.f13702a.setOnClickListener(new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.comment.ui.continuous.e

                /* renamed from: a  reason: collision with root package name */
                private final a.c f13706a;
                private final int b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f13706a.h(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13706a = this;
                    this.b = i;
                }
            });
            this.b.setOnClickListener(new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.comment.ui.continuous.f

                /* renamed from: a  reason: collision with root package name */
                private final a.c f13707a;
                private final int b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f13707a.g(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13707a = this;
                    this.b = i;
                }
            });
            if (z) {
                this.f13702a.setBorderColor(-2085340);
            } else {
                this.f13702a.setBorderColor(16777215);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(int i, View view) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073aY", "0");
            if (a.this.b != null && i < l.u(a.this.f13701a)) {
                a.this.b.f(i, new ArrayList(a.this.f13701a));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void h(int i, View view) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073bh", "0");
            if (a.this.b != null && i < l.u(a.this.f13701a)) {
                a.this.b.e(i, new ArrayList(a.this.f13701a));
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class d extends RecyclerView.ViewHolder {
        private final TextView b;

        public void a(int i, int i2, boolean z) {
            int i3;
            String string;
            TextView textView = this.b;
            if (i2 >= i) {
                string = com.pushsdk.a.d;
            } else {
                if (z) {
                    i3 = R.string.app_comment_camera_continue_photo_item_album_tip;
                } else {
                    i3 = R.string.app_comment_camera_continue_photo_item_tip;
                }
                string = ImString.getString(i3, Integer.valueOf(i2));
            }
            l.O(textView, string);
        }

        public d(View view) {
            super(view);
            this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f091be7);
        }
    }

    public void e(BaseMedia baseMedia, String str) {
        BaseMedia baseMedia2;
        Iterator V = l.V(this.f13701a);
        while (true) {
            if (V.hasNext()) {
                baseMedia2 = (BaseMedia) V.next();
                if (baseMedia2 != null && TextUtils.equals(baseMedia2.path, str)) {
                    break;
                }
            } else {
                baseMedia2 = null;
                break;
            }
        }
        if (baseMedia2 != null) {
            int indexOf = this.f13701a.indexOf(baseMedia2);
            this.f13701a.remove(baseMedia2);
            l.C(this.f13701a, indexOf, baseMedia);
            notifyItemChanged(indexOf);
        } else {
            this.f13701a.add(baseMedia);
            notifyItemInserted(l.u(this.f13701a));
        }
        notifyItemChanged(l.u(this.f13701a));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.y.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.y.getItemViewType(i);
    }

    public void h(boolean z) {
        if (this.D != z) {
            this.D = z;
            notifyItemChanged(n());
        }
    }

    public void i(BaseMedia baseMedia) {
        if (l.u(this.f13701a) <= this.x) {
            this.f13701a.add(baseMedia);
            notifyItemInserted(l.u(this.f13701a) - 1);
            notifyItemChanged(l.u(this.f13701a));
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073aI\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(l.u(this.f13701a)), Integer.valueOf(this.x));
    }

    public int n() {
        return l.u(this.f13701a);
    }

    public List<BaseMedia> o() {
        return new ArrayList(this.f13701a);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        com.xunmeng.pinduoduo.comment.ui.a.a aVar;
        if (viewHolder instanceof c) {
            if (i >= l.u(this.f13701a) || ((BaseMedia) l.y(this.f13701a, i)) == null) {
                return;
            }
            ((c) viewHolder).f(i, (BaseMedia) l.y(this.f13701a, i), TextUtils.equals(((BaseMedia) l.y(this.f13701a, i)).path, this.B));
        } else if (viewHolder instanceof b) {
            if (i < l.u(this.f13701a) && (aVar = (com.xunmeng.pinduoduo.comment.ui.a.a) l.y(this.f13701a, i)) != null && aVar.f13685a != null) {
                ((b) viewHolder).f(i, aVar.f13685a, TextUtils.equals(aVar.path, this.B));
            }
        } else if (viewHolder instanceof d) {
            int i2 = this.x;
            ((d) viewHolder).a(i2, i2 - l.u(this.f13701a), this.D);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (this.z == null) {
            this.z = LayoutInflater.from(viewGroup.getContext());
        }
        if (i == 1) {
            return new c(this.z.inflate(R.layout.pdd_res_0x7f0c0195, viewGroup, false));
        }
        if (i == 2) {
            return new b(this.z.inflate(R.layout.pdd_res_0x7f0c0195, viewGroup, false));
        }
        return new d(this.z.inflate(R.layout.pdd_res_0x7f0c0196, viewGroup, false));
    }

    public void p(List<? extends BaseMedia> list) {
        if (list != null && l.u(list) <= this.x) {
            this.f13701a.clear();
            this.f13701a.addAll(list);
            notifyDataSetChanged();
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073aX\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(l.u(this.f13701a)), Integer.valueOf(this.x));
    }

    public void q(String str) {
        this.B = str;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < l.u(this.f13701a)) {
                BaseMedia baseMedia = (BaseMedia) l.y(this.f13701a, i);
                if (baseMedia != null && TextUtils.equals(baseMedia.path, this.B)) {
                    this.C = i;
                    notifyDataSetChanged();
                    z = true;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        if (!z) {
            notifyItemChanged(this.C);
        }
    }

    public boolean r() {
        if (l.u(this.f13701a) < this.x) {
            return true;
        }
        return false;
    }

    public void s(String str) {
        Iterator V = l.V(this.f13701a);
        int i = -1;
        while (true) {
            if (!V.hasNext()) {
                break;
            }
            i++;
            if (TextUtils.equals(((BaseMedia) V.next()).path, str)) {
                V.remove();
                notifyItemRemoved(i);
                notifyItemRangeChanged(i, (l.u(this.f13701a) + 1) - i);
                break;
            }
        }
        if (i == -1) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073bi", "0");
        }
    }

    public void v(int i) {
        if (i >= 0 && i < l.u(this.f13701a)) {
            this.B = ((BaseMedia) l.y(this.f13701a, i)).path;
            this.C = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean w() {
        if (l.u(this.f13701a) < this.x && this.A) {
            return true;
        }
        return false;
    }

    public a(boolean z) {
        ArrayList arrayList = new ArrayList();
        this.f13701a = arrayList;
        ItemFlex itemFlex = new ItemFlex();
        this.y = itemFlex;
        this.B = com.pushsdk.a.d;
        this.d = ScreenUtil.dip2px(52.0f);
        if (z) {
            itemFlex.add(2, arrayList);
        } else {
            itemFlex.add(1, arrayList);
        }
        itemFlex.add(3, new ICondition(this) { // from class: com.xunmeng.pinduoduo.comment.ui.continuous.b

            /* renamed from: a  reason: collision with root package name */
            private final a f13703a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f13703a.w();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13703a = this;
            }
        }).build();
    }

    public void f(List<BaseMedia> list, List<String> list2) {
        g(list2);
        for (int i = 0; i < l.u(list2); i++) {
            BaseMedia baseMedia = (BaseMedia) l.y(list, i);
            if (baseMedia != null) {
                BaseMedia baseMedia2 = null;
                Iterator V = l.V(this.f13701a);
                while (true) {
                    if (!V.hasNext()) {
                        break;
                    }
                    BaseMedia baseMedia3 = (BaseMedia) V.next();
                    if (baseMedia3 != null && !baseMedia3.isVideo && TextUtils.equals(baseMedia3.path, (CharSequence) l.y(list2, i))) {
                        baseMedia2 = baseMedia3;
                        break;
                    }
                }
                if (baseMedia2 != null) {
                    int indexOf = this.f13701a.indexOf(baseMedia2);
                    this.f13701a.remove(baseMedia2);
                    l.C(this.f13701a, indexOf, baseMedia);
                    notifyItemChanged(indexOf);
                } else {
                    this.f13701a.add(baseMedia);
                    notifyItemInserted(l.u(this.f13701a));
                }
            }
        }
        notifyItemChanged(l.u(this.f13701a));
    }

    public void g(List<String> list) {
        if (list.isEmpty()) {
            this.f13701a.clear();
            notifyDataSetChanged();
            return;
        }
        Iterator V = l.V(this.f13701a);
        int i = 0;
        while (V.hasNext()) {
            BaseMedia baseMedia = (BaseMedia) V.next();
            boolean z = baseMedia.isVideo;
            Iterator V2 = l.V(list);
            while (true) {
                if (!V2.hasNext()) {
                    break;
                } else if (TextUtils.equals((String) V2.next(), baseMedia.path)) {
                    z = true;
                    break;
                }
            }
            if (!z) {
                V.remove();
                notifyItemRemoved(i);
            }
            i++;
        }
    }

    public void j(g.a aVar) {
        this.b = aVar;
    }

    public void k(int i) {
        this.x = i;
    }

    public void l(boolean z) {
        this.A = z;
    }

    public void m(boolean z) {
        this.c = z;
    }

    public int t() {
        return this.C;
    }

    public String u() {
        return this.B;
    }
}
