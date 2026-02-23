package com.xunmeng.pinduoduo.search.o;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.g.s;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.widget.BubbleShadowView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends BaseAdapter {
    private InterfaceC0830a e;
    private List<String> f;
    private String g;
    private boolean h;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.search.o.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0830a {
        void a(String str);
    }

    @Override // android.widget.Adapter
    /* renamed from: b */
    public String getItem(int i) {
        return (String) l.y(this.f, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(int i, View view) {
        InterfaceC0830a interfaceC0830a = this.e;
        if (interfaceC0830a != null) {
            interfaceC0830a.a(getItem(i));
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return l.u(this.f);
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, final ViewGroup viewGroup) {
        b bVar;
        int i2;
        float f;
        float f2;
        if (view == null) {
            b bVar2 = new b();
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c(), viewGroup, false);
            bVar2.f20360a = (TextView) inflate.findViewById(R.id.name);
            inflate.setTag(bVar2);
            bVar = bVar2;
            view = inflate;
        } else {
            bVar = (b) view.getTag();
        }
        if (i == 0) {
            if (getCount() == 1) {
                view.setBackgroundResource(R.drawable.pdd_res_0x7f0703b2);
            } else {
                view.setBackgroundResource(R.drawable.pdd_res_0x7f0700e1);
            }
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.search.o.a.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    ViewParent parent = viewGroup.getParent();
                    if (parent instanceof BubbleShadowView) {
                        BubbleShadowView bubbleShadowView = (BubbleShadowView) parent;
                        int action = motionEvent.getAction();
                        if (action != 0) {
                            if (action == 1 || action == 3) {
                                bubbleShadowView.e(-1, false);
                            }
                        } else {
                            bubbleShadowView.e(viewGroup.getContext().getResources().getColor(R.color.pdd_res_0x7f0602c4), false);
                        }
                    }
                    return false;
                }
            });
        } else if (i == getCount() - 1) {
            view.setBackgroundResource(R.drawable.pdd_res_0x7f0700d8);
        } else {
            view.setBackgroundResource(R.drawable.pdd_res_0x7f0700d9);
        }
        String b2 = c.b((String) l.y(this.f, i));
        if (this.h) {
            b2 = (String) l.y(this.f, i);
        }
        l.O(bVar.f20360a, b2);
        TextView textView = bVar.f20360a;
        if (TextUtils.equals(b2, this.g)) {
            i2 = -2085340;
        } else if (this.h) {
            i2 = -15395562;
        } else {
            i2 = -10987173;
        }
        textView.setTextColor(i2);
        if (s.a()) {
            bVar.f20360a.setTextSize(1, 18.0f);
        } else {
            TextView textView2 = bVar.f20360a;
            if (this.h) {
                f = 14.0f;
            } else {
                f = 16.0f;
            }
            textView2.setTextSize(1, f);
        }
        ViewGroup.LayoutParams layoutParams = bVar.f20360a.getLayoutParams();
        if (this.h) {
            f2 = 38.0f;
        } else {
            f2 = 48.0f;
        }
        layoutParams.height = ScreenUtil.dip2px(f2);
        bVar.f20360a.setLayoutParams(layoutParams);
        view.setOnClickListener(new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.search.o.b

            /* renamed from: a  reason: collision with root package name */
            private final a f20361a;
            private final int b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f20361a.d(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20361a = this;
                this.b = i;
            }
        });
        return view;
    }

    public a(List<String> list, String str, boolean z) {
        this.f = list;
        this.g = str;
        this.h = z;
    }

    public void a(InterfaceC0830a interfaceC0830a) {
        this.e = interfaceC0830a;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        TextView f20360a;

        private b() {
        }
    }

    protected int c() {
        return R.layout.pdd_res_0x7f0c0468;
    }
}
