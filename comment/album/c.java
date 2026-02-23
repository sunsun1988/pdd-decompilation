package com.xunmeng.pinduoduo.comment.album;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.bumptech.glide.load.DecodeFormat;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.comment.camera_video.t;
import com.xunmeng.pinduoduo.entity.BaseMedia;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.ad;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f13407a;
    public final InterfaceC0577c c;
    public int d;
    private final Fragment o;
    private final LayoutInflater p;
    private final int q;
    private BaseMedia s;
    public List<BaseMedia> b = new LinkedList();
    public final LinkedList<a> e = new LinkedList<>();
    private final List<String> r = new ArrayList();

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class b extends RecyclerView.ViewHolder implements View.OnClickListener {
        private final ImageView e;
        private final ImageView f;
        private final ImageView g;
        private final ImageView h;
        private final TextView i;
        private final FlexibleTextView j;
        private final View k;
        private BaseMedia l;
        private long m;
        private final int n;

        public void c(String str) {
            int i = 1;
            while (true) {
                if (i <= l.w(c.this.e)) {
                    a aVar = (a) l.A(c.this.e, i - 1);
                    if (aVar != null && aVar.f13408a != null && !TextUtils.isEmpty(aVar.f13408a.path) && TextUtils.equals(str, aVar.f13408a.path)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i == -1) {
                this.i.setVisibility(8);
                l.U(this.g, 8);
                l.U(this.f, 0);
                return;
            }
            l.O(this.i, String.valueOf(i));
            this.i.setVisibility(0);
            l.U(this.g, 0);
            l.U(this.f, 8);
        }

        public b(View view, int i) {
            super(view);
            ViewGroup.LayoutParams layoutParams;
            ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f09015a);
            this.e = imageView;
            this.f = (ImageView) view.findViewById(R.id.pdd_res_0x7f090155);
            this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f090156);
            this.j = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f090167);
            this.g = (ImageView) view.findViewById(R.id.pdd_res_0x7f090157);
            this.h = (ImageView) view.findViewById(R.id.pdd_res_0x7f090995);
            this.k = view.findViewById(R.id.pdd_res_0x7f091c9e);
            this.n = i;
            if (imageView != null && (layoutParams = imageView.getLayoutParams()) != null) {
                layoutParams.height = i;
                layoutParams.width = i;
            }
        }

        private void o(boolean z) {
            if (c.this.e.isEmpty()) {
                if (this.l != null) {
                    c.this.c.e(this.l.path, this.m, z, this.l.mIsSnapshot);
                }
                t.n(c.this.f13407a);
                return;
            }
            ActivityToastUtil.showActivityToast((Activity) c.this.f13407a, ImString.getString((int) R.string.app_comment_camera_album_photo_video_item_select_toast));
            t.p(c.this.f13407a);
        }

        private void p() {
            BaseMedia baseMedia = this.l;
            if (baseMedia != null && baseMedia.mIsSelectable) {
                if (this.l.isVideo) {
                    o(this.l.mIsChecked);
                    return;
                }
                c.this.c.d(this.l);
                t.m(c.this.f13407a);
            }
        }

        private void q() {
            BaseMedia baseMedia = this.l;
            if (baseMedia != null && baseMedia.mIsSelectable) {
                if (this.l.isVideo) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000737h", "0");
                    o(true);
                } else if (l.w(c.this.e) >= c.this.d) {
                    ActivityToastUtil.showActivityToast((Activity) c.this.f13407a, ImString.getString(R.string.app_comment_camera_album_photo_max_item_toast, Integer.valueOf(c.this.d)));
                    t.o(c.this.f13407a);
                } else {
                    this.l.isChecked(true);
                    c.this.e.add(new a(this.l, c.this.b.indexOf(this.l)));
                    c(this.l.path);
                    Iterator V = l.V(c.this.b);
                    while (true) {
                        if (!V.hasNext()) {
                            break;
                        }
                        BaseMedia baseMedia2 = (BaseMedia) V.next();
                        if (baseMedia2 != null && TextUtils.equals(baseMedia2.path, this.l.path)) {
                            baseMedia2.isChecked(true);
                            break;
                        }
                    }
                    if (c.this.c != null) {
                        c.this.c.b(this.l);
                    }
                }
            }
        }

        private void r() {
            a next;
            if (this.l == null) {
                return;
            }
            Iterator<a> it = c.this.e.iterator();
            int i = 0;
            while (it.hasNext() && ((next = it.next()) == null || next.f13408a != this.l)) {
                i++;
            }
            if (i < l.w(c.this.e)) {
                this.l.isChecked(false);
                if (c.this.c != null) {
                    c.this.c.c(this.l);
                }
                c.this.k(i);
            }
        }

        public void b(BaseMedia baseMedia) {
            int i;
            int i2;
            if (baseMedia == null) {
                return;
            }
            this.l = baseMedia;
            String str = "00:00";
            int i3 = 0;
            if (baseMedia instanceof com.xunmeng.pinduoduo.app_album_resource.entity.d) {
                baseMedia.isVideo(true);
                com.xunmeng.pinduoduo.app_album_resource.entity.d dVar = (com.xunmeng.pinduoduo.app_album_resource.entity.d) baseMedia;
                this.m = dVar.f();
                String g = dVar.g();
                if (!TextUtils.isEmpty(g)) {
                    str = g;
                }
                this.j.setText(str);
            } else if (baseMedia instanceof com.xunmeng.pinduoduo.comment.ui.a.b) {
                baseMedia.isVideo(true);
                long e = ((com.xunmeng.pinduoduo.comment.ui.a.b) baseMedia).e();
                this.m = e;
                String a2 = ad.a(e);
                if (!TextUtils.isEmpty(a2)) {
                    str = a2;
                }
                this.j.setText(str);
            } else {
                baseMedia.isVideo(false);
            }
            FlexibleTextView flexibleTextView = this.j;
            if (baseMedia.isVideo) {
                i = 0;
            } else {
                i = 8;
            }
            flexibleTextView.setVisibility(i);
            ImageView imageView = this.h;
            if (baseMedia.mIsSnapshot) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            l.U(imageView, i2);
            View view = this.k;
            if (baseMedia.mIsSelectable) {
                i3 = 8;
            }
            l.T(view, i3);
            this.f.setClickable(baseMedia.mIsSelectable);
            ImageView imageView2 = this.e;
            if (imageView2 != null) {
                imageView2.setClickable(baseMedia.mIsSelectable);
                this.e.setOnClickListener(this);
            }
            this.i.setClickable(baseMedia.mIsSelectable);
            c(baseMedia.path);
            GlideUtils.Builder with = GlideUtils.with(this.itemView.getContext());
            int i4 = this.n;
            with.override(i4, i4).cacheConfig(com.xunmeng.pinduoduo.glide.diskcache.b.f()).load(baseMedia.path).format(DecodeFormat.PREFER_RGB_565).error(R.drawable.pdd_res_0x7f070195).into(this.e);
            this.i.setOnClickListener(this);
            this.f.setOnClickListener(this);
        }

        public void d(BaseMedia baseMedia) {
            if (baseMedia != null && this.e != null) {
                this.f.setClickable(baseMedia.mIsSelectable);
                this.e.setClickable(baseMedia.mIsSelectable);
                this.i.setClickable(baseMedia.mIsSelectable);
                c(baseMedia.path);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (aa.a()) {
                return;
            }
            int id = view.getId();
            if (id == R.id.pdd_res_0x7f09015a) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000737D", "0");
                p();
            } else if (id == R.id.pdd_res_0x7f090155) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000737E", "0");
                q();
            } else if (id == R.id.pdd_res_0x7f090156) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000737F", "0");
                r();
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.comment.album.c$c  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0577c {
        void b(BaseMedia baseMedia);

        void c(BaseMedia baseMedia);

        void d(BaseMedia baseMedia);

        void e(String str, long j, boolean z, boolean z2);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public BaseMedia f13408a;
        public int b;

        public a(BaseMedia baseMedia, int i) {
            this.b = i;
            this.f13408a = baseMedia;
        }
    }

    private void t(List<String> list) {
        boolean z;
        Iterator<a> it = this.e.iterator();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                break;
            }
            a next = it.next();
            if (next.f13408a != null && next.f13408a.isVideo) {
                z = true;
            } else {
                z = false;
            }
            Iterator V = l.V(list);
            while (true) {
                if (V.hasNext()) {
                    String str = (String) V.next();
                    if (next.f13408a != null && TextUtils.equals(str, next.f13408a.path)) {
                        break;
                    }
                } else {
                    z2 = z;
                    break;
                }
            }
            if (!z2) {
                arrayList.add(Integer.valueOf(i2));
            }
            i2++;
        }
        Iterator V2 = l.V(arrayList);
        while (V2.hasNext()) {
            k(p.b((Integer) V2.next()) - i);
            i++;
        }
    }

    private void u(RecyclerView.ViewHolder viewHolder, int i) {
        BaseMedia baseMedia;
        BaseMedia baseMedia2;
        boolean z;
        if (l.u(this.b) > i) {
            baseMedia = (BaseMedia) l.y(this.b, i);
        } else {
            baseMedia = null;
        }
        if (((baseMedia instanceof com.xunmeng.pinduoduo.app_album_resource.entity.d) || (baseMedia instanceof com.xunmeng.pinduoduo.comment.ui.a.b)) && baseMedia.mIsSelectable && (baseMedia2 = this.s) != null && baseMedia2.mIsChecked && !TextUtils.equals(baseMedia.path, this.s.path)) {
            z = true;
        } else {
            z = false;
        }
        if (z && baseMedia != null) {
            baseMedia.isSelectable(false);
        }
        ((b) viewHolder).b(baseMedia);
    }

    public LinkedList<a> g() {
        return new LinkedList<>(this.e);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.b);
    }

    public void h(com.xunmeng.pinduoduo.comment.ui.a.b bVar, String str) {
        a aVar;
        BaseMedia baseMedia;
        Iterator V = l.V(this.b);
        while (true) {
            aVar = null;
            if (V.hasNext()) {
                baseMedia = (BaseMedia) V.next();
                if (baseMedia != null && baseMedia.isVideo && TextUtils.equals(baseMedia.path, str)) {
                    break;
                }
            } else {
                baseMedia = null;
                break;
            }
        }
        if (baseMedia != null) {
            int indexOf = this.b.indexOf(baseMedia);
            this.b.remove(indexOf);
            l.C(this.b, indexOf, bVar);
            Iterator<a> it = this.e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                a next = it.next();
                if (next != null && next.f13408a != null && TextUtils.equals(str, next.f13408a.path)) {
                    aVar = next;
                    break;
                }
            }
            if (aVar != null) {
                int indexOf2 = this.e.indexOf(aVar);
                this.e.remove(aVar);
                this.e.add(indexOf2, new a(bVar, indexOf));
            } else {
                this.e.add(new a(bVar, indexOf));
            }
            this.s = bVar;
            Logger.logI("CommentCameraAlbumAdapter", "updateEditVideo.position:" + indexOf, "0");
            notifyItemChanged(indexOf);
            boolean z = baseMedia.mIsChecked;
            return;
        }
        this.e.add(0, new a(bVar, 0));
        l.C(this.b, 0, bVar);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000737B", "0");
        notifyItemInserted(0);
    }

    public void i(List<BaseMedia> list) {
        if (list == null) {
            this.b = new LinkedList();
        } else {
            this.b = list;
        }
        notifyDataSetChanged();
    }

    public void j(List<BaseMedia> list) {
        if (list != null && l.u(list) > 0) {
            int u = l.u(this.b);
            if (l.u(list) >= u) {
                this.b = list;
                Logger.logI("CommentCameraAlbumAdapter", "setAppendedList.from position:" + u + "to position:" + l.u(list), "0");
                notifyItemRangeInserted(u, l.u(list) - u);
                return;
            }
            i(list);
        }
    }

    public void k(int i) {
        BaseMedia baseMedia;
        if (i < l.w(this.e)) {
            int i2 = ((a) l.A(this.e, i)).b;
            if (i2 < l.u(this.b)) {
                baseMedia = (BaseMedia) l.y(this.b, i2);
            } else {
                baseMedia = null;
            }
            if (baseMedia != null) {
                baseMedia.isChecked(false);
                baseMedia.isSelectable(true);
                if (baseMedia.isVideo) {
                    this.s = null;
                }
            }
            this.e.remove(i);
            if (i2 < l.u(this.b)) {
                Logger.logI("CommentCameraAlbumAdapter", "removeCheckList.position:" + i2, "0");
                notifyItemChanged(i2, 1);
            }
            Iterator<a> it = this.e.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null && next.b < l.u(this.b)) {
                    Logger.logI("CommentCameraAlbumAdapter", "removeCheckList.update position:" + next.b, "0");
                    notifyItemChanged(next.b, 1);
                }
            }
        }
    }

    public void l(List<String> list) {
        if (list != null) {
            this.e.clear();
            Iterator V = l.V(list);
            int i = 0;
            while (V.hasNext()) {
                String str = (String) V.next();
                int i2 = 0;
                while (true) {
                    if (i2 < l.u(this.b)) {
                        BaseMedia baseMedia = (BaseMedia) l.y(this.b, i2);
                        if (baseMedia != null && TextUtils.equals(str, baseMedia.path)) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = 0;
                        break;
                    }
                }
                if (i2 >= 0 && i2 < l.u(this.b)) {
                    this.e.add(new a((BaseMedia) l.y(this.b, i2), i2));
                    i++;
                    if (i >= this.d) {
                        break;
                    }
                }
            }
            notifyDataSetChanged();
        }
    }

    public ArrayList<String> m() {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<a> it = this.e.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next != null && next.f13408a != null && !next.f13408a.isVideo) {
                arrayList.add(next.f13408a.path);
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2;
        View inflate = this.p.inflate(R.layout.pdd_res_0x7f0c0186, viewGroup, false);
        int dip2px = this.q - ScreenUtil.dip2px(2.0f);
        if (i % 3 == 0) {
            i2 = dip2px - ((dip2px / 3) * 2);
        } else {
            i2 = dip2px / 3;
        }
        return new b(inflate, i2);
    }

    public c(Fragment fragment, int i, int i2, InterfaceC0577c interfaceC0577c) {
        this.o = fragment;
        Context context = fragment.getContext();
        this.f13407a = context;
        this.p = LayoutInflater.from(context);
        this.c = interfaceC0577c;
        this.q = i;
        this.d = i2;
    }

    public void f(List<BaseMedia> list, List<String> list2) {
        a aVar;
        BaseMedia baseMedia;
        t(list2);
        for (int i = 0; i < l.u(list2); i++) {
            String str = (String) l.y(list2, i);
            BaseMedia baseMedia2 = (BaseMedia) l.y(list, i);
            Iterator V = l.V(this.b);
            while (true) {
                aVar = null;
                if (V.hasNext()) {
                    baseMedia = (BaseMedia) V.next();
                    if (baseMedia != null && TextUtils.equals(baseMedia.path, str)) {
                        break;
                    }
                } else {
                    baseMedia = null;
                    break;
                }
            }
            if (baseMedia != null) {
                int indexOf = this.b.indexOf(baseMedia);
                this.b.remove(indexOf);
                l.C(this.b, indexOf, baseMedia2);
                Iterator<a> it = this.e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    a next = it.next();
                    if (next != null && next.f13408a != null && TextUtils.equals(str, next.f13408a.path)) {
                        aVar = next;
                        break;
                    }
                }
                if (aVar != null) {
                    int indexOf2 = this.e.indexOf(aVar);
                    this.e.remove(aVar);
                    this.e.add(indexOf2, new a(baseMedia2, indexOf));
                } else {
                    this.e.add(new a(baseMedia2, indexOf));
                }
                Logger.logI("CommentCameraAlbumAdapter", "updateEditImageList.position:" + indexOf, "0");
                notifyItemChanged(indexOf);
            } else {
                this.e.add(0, new a(baseMedia2, 0));
                l.C(this.b, 0, baseMedia2);
                Logger.logI(com.pushsdk.a.d, "\u0005\u000737j", "0");
                notifyItemInserted(0);
            }
        }
    }

    public void n(String str, boolean z) {
        int indexOf;
        String str2 = StringUtil.get32UUID();
        this.r.clear();
        Iterator V = l.V(this.b);
        while (V.hasNext()) {
            BaseMedia baseMedia = (BaseMedia) V.next();
            if (baseMedia != null && !(baseMedia instanceof com.xunmeng.pinduoduo.app_album_resource.entity.d) && !(baseMedia instanceof com.xunmeng.pinduoduo.comment.ui.a.b)) {
                this.r.add(baseMedia.path);
            }
        }
        ArrayList<String> m = m();
        if (!z ? (indexOf = m.indexOf(str)) < 0 || indexOf >= l.v(m) : (indexOf = this.r.indexOf(str)) < 0 || indexOf >= l.u(this.r)) {
            indexOf = 0;
        }
        com.xunmeng.pinduoduo.app_album_resource.entity.a.f6925a.b(str2, this.r);
        PhotoBrowserConfig photoBrowserConfig = new PhotoBrowserConfig();
        photoBrowserConfig.setDataList(null);
        photoBrowserConfig.setEnablePagerLoop(false);
        photoBrowserConfig.setDefaultDataIndex(indexOf);
        Bundle bundle = new Bundle();
        bundle.putString("data_key", str2);
        bundle.putParcelable("photo_browser_config", photoBrowserConfig);
        bundle.putBoolean("only_read", false);
        bundle.putInt("maxSelectCount", this.d);
        bundle.putStringArrayList("album_checklist_path", m);
        RouterService.getInstance().builder(this.f13407a, new Uri.Builder().path("pdd_comment_camera_album_browser.html").build().toString()).A(bundle).x(101, this.o).r();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        super.onBindViewHolder(viewHolder, i, list);
        if (l.u(list) > 0 && l.y(list, 0) != null && p.b((Integer) l.y(list, 0)) == 1 && (viewHolder instanceof b) && l.u(this.b) > i) {
            ((b) viewHolder).d((BaseMedia) l.y(this.b, i));
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        u(viewHolder, i);
    }
}
