package com.xunmeng.pinduoduo.timeline.view.b;

import android.content.Context;
import android.graphics.Color;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bigkoo.pickerview.lib.WheelView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.util.ImString;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class h extends com.bigkoo.pickerview.e.a implements View.OnClickListener {
    private b K;
    private int L;
    private boolean[] M;
    private String N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private Calendar S;
    private Calendar T;
    private Calendar U;
    private int V;
    private int W;
    private boolean X;
    private boolean Y;
    private boolean Z;

    /* renamed from: a  reason: collision with root package name */
    com.bigkoo.pickerview.e.c f24994a;
    private int aa;
    private int ab;
    private int ac;
    private int ad;
    private float ae;
    private boolean af;
    private String ag;
    private String ah;
    private String ai;
    private String aj;
    private String ak;
    private String al;
    private WheelView.DividerType am;
    private View d;
    private View e;
    private TextView f;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {
        public String A;
        public String B;
        public String C;
        public String D;
        public String E;

        /* renamed from: a  reason: collision with root package name */
        public Context f24995a;
        public b b;
        public String e;
        public int f;
        public int g;
        public Calendar j;
        public Calendar k;
        public Calendar l;
        public int m;
        public int n;
        public ViewGroup r;
        public int s;
        public int t;
        public int u;
        public int v;
        public WheelView.DividerType w;
        public boolean y;
        public String z;
        public boolean[] c = {true, true, true, true, true, true};
        public int d = 17;
        public int h = 18;
        public int i = 18;
        public boolean o = false;
        public boolean p = true;
        public boolean q = true;
        public float x = 1.6f;

        public a J(Calendar calendar, Calendar calendar2) {
            this.k = calendar;
            this.l = calendar2;
            return this;
        }

        public h M() {
            return new h(this);
        }

        public a(Context context, b bVar) {
            this.f24995a = context;
            this.b = bVar;
        }

        public a F(boolean[] zArr) {
            this.c = zArr;
            return this;
        }

        public a G(int i) {
            this.g = i;
            return this;
        }

        public a H(int i) {
            this.i = i;
            return this;
        }

        public a I(Calendar calendar) {
            this.j = calendar;
            return this;
        }

        public a K(float f) {
            this.x = f;
            return this;
        }

        public a L(boolean z) {
            this.p = z;
            return this;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b {
        void a(Date date, View view);
    }

    public h(a aVar) {
        super(aVar.f24995a);
        this.L = 17;
        this.ae = 1.6f;
        this.K = aVar.b;
        this.L = aVar.d;
        this.M = aVar.c;
        this.N = aVar.e;
        this.O = aVar.f;
        this.P = aVar.g;
        this.Q = aVar.h;
        this.R = aVar.i;
        this.V = aVar.m;
        this.W = aVar.n;
        this.T = aVar.k;
        this.U = aVar.l;
        this.S = aVar.j;
        this.X = aVar.o;
        this.Z = aVar.q;
        this.Y = aVar.p;
        this.ag = aVar.z;
        this.ah = aVar.A;
        this.ai = aVar.B;
        this.aj = aVar.C;
        this.ak = aVar.D;
        this.al = aVar.E;
        this.ab = aVar.t;
        this.aa = aVar.s;
        this.ac = aVar.u;
        this.ae = aVar.x;
        this.af = aVar.y;
        this.am = aVar.w;
        this.ad = aVar.v;
        this.i = aVar.r;
        an(aVar.f24995a);
    }

    private void an(Context context) {
        String str;
        int i;
        F(this.Y);
        t(this.ad);
        u();
        v();
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c06cd, this.h);
        this.f = (TextView) G(R.id.tv_title);
        this.d = G(R.id.pdd_res_0x7f0917df);
        this.e = G(R.id.pdd_res_0x7f0917a5);
        this.d.setTag("submit");
        this.e.setTag("cancel");
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        TextView textView = this.f;
        if (TextUtils.isEmpty(this.N)) {
            str = ImString.getString((int) R.string.app_timeline_birthday_select);
        } else {
            str = this.N;
        }
        l.O(textView, str);
        TextView textView2 = this.f;
        int i2 = this.O;
        if (i2 == 0) {
            i2 = ContextCompat.getColor(context, R.color.pdd_res_0x7f060209);
        }
        textView2.setTextColor(i2);
        this.f.setTextSize(this.Q);
        LinearLayout linearLayout = (LinearLayout) G(R.id.pdd_res_0x7f091647);
        int i3 = this.P;
        if (i3 == 0) {
            i3 = this.o;
        }
        linearLayout.setBackgroundColor(i3);
        this.f24994a = new com.bigkoo.pickerview.e.c(linearLayout, this.M, this.L, this.R);
        int i4 = this.V;
        if (i4 != 0 && (i = this.W) != 0 && i4 <= i) {
            ao();
        }
        Calendar calendar = this.T;
        if (calendar != null && this.U != null) {
            if (calendar.getTimeInMillis() <= this.U.getTimeInMillis()) {
                ap();
            }
        } else if (calendar != null && this.U == null) {
            ap();
        } else if (calendar == null && this.U != null) {
            ap();
        }
        aq();
        this.f24994a.q(this.ag, this.ah, this.ai, this.aj, this.ak, this.al);
        E(this.Y);
        this.f24994a.r(this.X);
        this.f24994a.v(this.ac);
        this.f24994a.w(this.am);
        this.f24994a.u(this.ae);
        this.f24994a.y(this.aa);
        this.f24994a.x(this.ab);
        this.f24994a.z(Boolean.valueOf(this.Z));
    }

    private void ao() {
        this.f24994a.d = this.V;
        this.f24994a.e = this.W;
    }

    private void ap() {
        this.f24994a.t(this.T, this.U);
        Calendar calendar = this.T;
        if (calendar != null && this.U != null) {
            Calendar calendar2 = this.S;
            if (calendar2 == null || calendar2.getTimeInMillis() < this.T.getTimeInMillis() || this.S.getTimeInMillis() > this.U.getTimeInMillis()) {
                this.S = this.T;
            }
        } else if (calendar != null) {
            this.S = calendar;
        } else {
            Calendar calendar3 = this.U;
            if (calendar3 != null) {
                this.S = calendar3;
            }
        }
    }

    public void b() {
        if (this.K != null) {
            try {
                this.K.a(com.bigkoo.pickerview.e.c.f1474a.parse(this.f24994a.s()), this.s);
            } catch (ParseException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    private void aq() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = this.S;
        if (calendar2 == null) {
            calendar.setTimeInMillis(System.currentTimeMillis());
            i = calendar.get(1);
            i2 = calendar.get(2);
            i3 = calendar.get(5);
            i4 = calendar.get(11);
            i5 = calendar.get(12);
            i6 = calendar.get(13);
        } else {
            i = calendar2.get(1);
            i2 = this.S.get(2);
            i3 = this.S.get(5);
            i4 = this.S.get(11);
            i5 = this.S.get(12);
            i6 = this.S.get(13);
        }
        int i7 = i4;
        int i8 = i3;
        int i9 = i2;
        com.bigkoo.pickerview.e.c cVar = this.f24994a;
        cVar.o(i, i9, i8, i7, i5, i6);
    }

    public static void c(Context context, b bVar) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1900, 0, 1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(p.c(TimeStamp.getRealLocalTime()));
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(1980, 0, 1);
        new a(context, bVar).G(Color.rgb(255, 255, 255)).H(16).K(2.0f).L(true).F(new boolean[]{true, true, true, false, false, false}).I(calendar3).J(calendar, calendar2).M().w();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (l.R((String) view.getTag(), "submit")) {
            b();
        }
        y();
    }

    @Override // com.bigkoo.pickerview.e.a
    public boolean g() {
        return this.af;
    }
}
