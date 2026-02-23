package com.xunmeng.pinduoduo.category.a;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.android_ui.tablayout.ArrowTabLayout;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends BaseAdapter implements ArrowTabLayout.a {
    public int c;
    public int d;
    private List<String> f;
    private int g;
    private Context h;
    private ArrowTabLayout.b i;

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        C0509a c0509a;
        if (view == null) {
            c0509a = new C0509a();
            view2 = LayoutInflater.from(this.h).inflate(this.c, viewGroup, false);
            c0509a.f8923a = view2.findViewById(R.id.pdd_res_0x7f09066d);
            c0509a.b = view2.findViewById(R.id.pdd_res_0x7f0914de);
            c0509a.c = view2.findViewById(R.id.pdd_res_0x7f091643);
            c0509a.d = view2.findViewById(R.id.pdd_res_0x7f0907be);
            view2.setTag(c0509a);
        } else {
            view2 = view;
            c0509a = (C0509a) view.getTag();
        }
        View[] viewArr = {c0509a.f8923a, c0509a.b, c0509a.c, c0509a.d};
        int u = l.u(this.f);
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = (i * 4) + i2;
            if (i3 < u) {
                l.T(viewArr[i2], 0);
                j(viewArr[i2], i3);
            } else if (i == 0 && getCount() == 1) {
                l.T(viewArr[i2], this.d);
            } else {
                l.T(viewArr[i2], 4);
            }
        }
        return view2;
    }

    private void j(View view, final int i) {
        if (view == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.title);
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090956);
        l.O(textView, (CharSequence) l.y(this.f, i));
        if (this.g == i) {
            imageView.getLayoutParams().width = (int) textView.getPaint().measureText(textView.getText().toString());
            imageView.requestLayout();
            l.U(imageView, 0);
            textView.setTypeface(Typeface.DEFAULT, 1);
            textView.setSelected(true);
        } else {
            if (imageView.getVisibility() == 0) {
                l.U(imageView, 4);
            }
            textView.setTypeface(Typeface.DEFAULT, 0);
            textView.setSelected(false);
        }
        view.setOnClickListener(new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.category.a.b

            /* renamed from: a  reason: collision with root package name */
            private final a f8924a;
            private final int b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f8924a.e(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8924a = this;
                this.b = i;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public /* synthetic */ void e(int i, View view) {
        ArrowTabLayout.b bVar = this.i;
        if (bVar != null) {
            bVar.a(i);
        }
    }

    @Override // com.xunmeng.android_ui.tablayout.ArrowTabLayout.a
    public void a(int i) {
        this.g = i;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        int u = l.u(this.f);
        if (u % 4 == 0) {
            return u / 4;
        }
        return (u / 4) + 1;
    }

    public a(Context context, List<String> list, int i, int i2, ArrowTabLayout.b bVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.c = R.layout.pdd_res_0x7f0c080d;
        this.d = 4;
        if (i2 == 4) {
            this.i = bVar;
            this.h = context;
            if (list != null) {
                arrayList.addAll(list);
            }
            if (i >= 0) {
                this.g = i;
                return;
            }
            return;
        }
        throw new RuntimeException(ImString.get(R.string.app_category_grid_title_error));
    }

    @Override // com.xunmeng.android_ui.tablayout.ArrowTabLayout.a
    public void b(ArrowTabLayout.b bVar) {
        this.i = bVar;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.category.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    private static class C0509a {

        /* renamed from: a  reason: collision with root package name */
        View f8923a;
        View b;
        View c;
        View d;

        private C0509a() {
        }
    }
}
