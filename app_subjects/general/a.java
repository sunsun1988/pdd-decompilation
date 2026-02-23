package com.xunmeng.pinduoduo.app_subjects.general;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_subjects.entity.TabEntity;
import com.xunmeng.pinduoduo.app_subjects.entity.TabTopInfo;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.util.r;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends com.xunmeng.pinduoduo.app_subjects.widget.a<TabEntity> implements ITrack {
    private int A;
    private int B;
    private boolean C;
    private boolean D;
    private Drawable I;
    private TabTopInfo J;
    private String K;
    private String L;

    /* renamed from: a  reason: collision with root package name */
    public Drawable f7920a;
    public Drawable b;
    public Context c;
    public String d;
    public String e;
    private int z = -1;
    private int E = h.a("#151516");
    private int F = h.a("#e02e24");
    private int G = 15;
    private int H = 16;

    private void U(TextView textView, int i) {
        if (i != 1) {
            if (i != 2) {
                textView.setTypeface(Typeface.DEFAULT, 0);
                return;
            } else {
                textView.setTypeface(Typeface.DEFAULT, 1);
                return;
            }
        }
        textView.setTypeface(Typeface.DEFAULT, 0);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: n */
    public SimpleHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            return com.xunmeng.pinduoduo.app_subjects.tabs.a.b.d(viewGroup);
        }
        return com.xunmeng.pinduoduo.app_subjects.tabs.a.a.c(viewGroup);
    }

    private void M(TabTopInfo tabTopInfo) {
        try {
            this.A = Color.parseColor(tabTopInfo.text_color);
            this.B = Color.parseColor(tabTopInfo.text_selected_color);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        this.d = tabTopInfo.image_selected_url;
        this.e = tabTopInfo.image_url;
        V(tabTopInfo.image_url, true);
        V(tabTopInfo.image_selected_url, false);
    }

    private void N(com.xunmeng.pinduoduo.app_subjects.tabs.a.b bVar, int i, TabEntity tabEntity) {
        if (i == this.s) {
            bVar.f7958a.setBackgroundDrawable(this.I);
            bVar.f7958a.setTextColor(this.F);
        } else {
            bVar.f7958a.setBackgroundDrawable(null);
            bVar.f7958a.setTextColor(this.E);
        }
        l.O(bVar.f7958a, tabEntity.tab_name);
    }

    private void O(com.xunmeng.pinduoduo.app_subjects.tabs.a.b bVar, int i, TabEntity tabEntity) {
        String str;
        if (i == this.s) {
            if (this.f7920a != null) {
                bVar.c.setBackgroundDrawable(this.f7920a);
            } else {
                bVar.c.setBackgroundDrawable(this.I);
            }
            if (this.B != 0) {
                bVar.f7958a.setTextColor(this.B);
            } else {
                bVar.f7958a.setTextColor(this.F);
            }
        } else {
            bVar.c.setBackgroundDrawable(null);
            if (this.A != 0) {
                bVar.f7958a.setTextColor(this.A);
            } else {
                bVar.f7958a.setTextColor(this.E);
            }
        }
        bVar.f7958a.setTag(tabEntity.image_url);
        if (!TextUtils.isEmpty(tabEntity.image_url)) {
            Q(bVar.f7958a, tabEntity.image_url);
        } else {
            bVar.f7958a.setBackgroundDrawable(null);
        }
        if (tabEntity.text_colors != null && l.u(tabEntity.text_colors) > 0) {
            int u = l.u(tabEntity.text_colors);
            String str2 = (String) l.y(tabEntity.text_colors, 0);
            if (u > 1) {
                str = (String) l.y(tabEntity.text_colors, 1);
            } else {
                str = str2;
            }
            R(bVar.f7958a, str2, str);
        } else {
            R(bVar.f7958a, null, null);
        }
        l.O(bVar.f7958a, tabEntity.tab_name);
    }

    private void P(com.xunmeng.pinduoduo.app_subjects.tabs.a.b bVar, int i, TabEntity tabEntity) {
        T(bVar.f7958a, null, i, tabEntity);
        int i2 = 1;
        if (i == this.s) {
            bVar.f7958a.setBackgroundDrawable(this.f7920a);
            bVar.f7958a.setTextSize(1, this.H);
            TextView textView = bVar.f7958a;
            TabTopInfo tabTopInfo = this.J;
            if (tabTopInfo != null) {
                i2 = tabTopInfo.name_font;
            }
            U(textView, i2);
            return;
        }
        bVar.f7958a.setBackgroundDrawable(this.b);
        bVar.f7958a.setTextSize(1, this.G);
        TextView textView2 = bVar.f7958a;
        TabTopInfo tabTopInfo2 = this.J;
        if (tabTopInfo2 != null) {
            i2 = tabTopInfo2.name_unselected_font;
        }
        U(textView2, i2);
    }

    private void Q(final View view, final String str) {
        GlideUtils.with(this.c).load(str).into(new EmptyTarget<Drawable>() { // from class: com.xunmeng.pinduoduo.app_subjects.general.a.1
            @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
            /* renamed from: d */
            public void onResourceReady(Drawable drawable) {
                if (!com.xunmeng.pinduoduo.util.a.c(a.this.c) && (view.getTag() instanceof String) && TextUtils.equals((String) view.getTag(), str)) {
                    view.setBackgroundDrawable(drawable);
                }
            }
        });
    }

    private void S(com.xunmeng.pinduoduo.app_subjects.tabs.a.a aVar, int i, TabEntity tabEntity) {
        T(aVar.f7957a, aVar.b, i, tabEntity);
        if (i == this.s) {
            aVar.itemView.setBackgroundDrawable(this.f7920a);
        } else {
            aVar.itemView.setBackgroundDrawable(this.b);
        }
    }

    private void T(TextView textView, ImageView imageView, int i, TabEntity tabEntity) {
        if (i == this.s) {
            textView.setTextColor(this.B);
        } else {
            textView.setTextColor(this.A);
        }
        if (imageView != null) {
            GlideUtils.with(this.c).load(tabEntity.tab_icon).build().into(imageView);
        }
        l.O(textView, tabEntity.tab_name);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        TabEntity v;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            int b = p.b((Integer) V.next());
            if (b < getItemCount() && b >= 0 && (v = v(b)) != null) {
                arrayList.add(new f(v, this.K, this.L));
            }
        }
        return arrayList;
    }

    public void i(TabTopInfo tabTopInfo) {
        this.J = tabTopInfo;
        int i = tabTopInfo.style_type;
        this.z = i;
        if (!g.d(i)) {
            this.C = true;
        } else if (g.c(this.z)) {
            this.D = true;
        } else {
            this.C = false;
        }
        M(tabTopInfo);
        if (getItemCount() > 0) {
            notifyDataSetChanged();
        }
        this.L = StringUtil.get36UUID();
    }

    public void m(int i) {
        this.f7920a = new com.xunmeng.pinduoduo.app_subjects.widget.b(i);
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.widget.a
    /* renamed from: o */
    public void p(SimpleHolder simpleHolder, int i, TabEntity tabEntity) {
        if (simpleHolder instanceof com.xunmeng.pinduoduo.app_subjects.tabs.a.b) {
            if (this.C) {
                N((com.xunmeng.pinduoduo.app_subjects.tabs.a.b) simpleHolder, i, tabEntity);
            } else if (this.D) {
                O((com.xunmeng.pinduoduo.app_subjects.tabs.a.b) simpleHolder, i, tabEntity);
            } else {
                P((com.xunmeng.pinduoduo.app_subjects.tabs.a.b) simpleHolder, i, tabEntity);
            }
        } else if (simpleHolder instanceof com.xunmeng.pinduoduo.app_subjects.tabs.a.a) {
            S((com.xunmeng.pinduoduo.app_subjects.tabs.a.a) simpleHolder, i, tabEntity);
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof f) {
                    ((f) trackable).a(this.c);
                }
            }
        }
    }

    public a(Context context, boolean z) {
        this.c = context;
        this.C = z;
        int color = context.getResources().getColor(R.color.pdd_res_0x7f060362);
        this.A = color;
        this.B = color;
        this.I = context.getResources().getDrawable(R.drawable.pdd_res_0x7f07042b);
        this.L = StringUtil.get36UUID();
    }

    private void R(TextView textView, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, textView.getMeasuredWidth(), 0.0f, r.b(str, this.A), r.b(str2, this.A), Shader.TileMode.CLAMP));
            return;
        }
        textView.getPaint().setShader(null);
    }

    private void V(final String str, final boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        GlideUtils.with(this.c).load(str).reportEmptyUrlStack(false).downloadOnly(new EmptyTarget<File>() { // from class: com.xunmeng.pinduoduo.app_subjects.general.a.2
            @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
            /* renamed from: d */
            public void onResourceReady(File file) {
                Bitmap decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
                if (decodeFile != null) {
                    if (z) {
                        if (TextUtils.equals(str, a.this.e)) {
                            a.this.b = new BitmapDrawable(decodeFile);
                        }
                    } else if (TextUtils.equals(str, a.this.d)) {
                        a.this.f7920a = new BitmapDrawable(decodeFile);
                    }
                    a.this.notifyDataSetChanged();
                }
            }
        });
    }

    public void l(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.d = str;
            V(str, false);
        }
    }

    public void f(int i) {
        this.G = i;
    }

    public void g(int i) {
        this.H = i;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.z;
    }

    public void h(String str) {
        this.K = str;
    }

    public void j(int i) {
        this.A = i;
    }

    public void k(int i) {
        this.B = i;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
