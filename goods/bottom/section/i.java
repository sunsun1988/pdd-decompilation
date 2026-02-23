package com.xunmeng.pinduoduo.goods.bottom.section;

import android.os.Message;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.util.ae;
import com.xunmeng.pinduoduo.goods.util.af;
import com.xunmeng.pinduoduo.goods.util.am;
import com.xunmeng.pinduoduo.goods.widget.countdown.CountTextView;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i extends a implements View.OnClickListener, PddHandler.e {
    protected ImageView C;
    protected com.xunmeng.pinduoduo.goods.entity.i D;
    protected int E;
    private CountTextView.a H;
    private final PddHandler I;
    private List<com.xunmeng.pinduoduo.goods.entity.l> J;
    private long K;
    private boolean L;
    protected CountTextView b;
    protected TextView w;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(int i) {
        if (i == 0) {
            this.I.sendEmptyMessageDelayed("FavGuideBuySection#getCountListener#BottomCountDownStart", 0, 200L);
        } else if (this.I.hasMessages(0)) {
            this.I.removeMessages(0);
        }
    }

    private CountTextView.a N() {
        if (this.H == null) {
            this.H = new CountTextView.a(this) { // from class: com.xunmeng.pinduoduo.goods.bottom.section.j
                private final i b;

                @Override // com.xunmeng.pinduoduo.goods.widget.countdown.CountTextView.a
                public void a(int i) {
                    this.b.G(i);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            };
        }
        return this.H;
    }

    private boolean O() {
        boolean z = false;
        if (this.J == null) {
            return false;
        }
        long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        String format = ImString.format(R.string.goods_detail_text_zero_time, com.pushsdk.a.d);
        long j = this.K;
        if (j * 1000 > c) {
            format = af.a(DateUtil.getMills(j), c, false, true);
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.J);
        boolean z2 = false;
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.goods.entity.l lVar = (com.xunmeng.pinduoduo.goods.entity.l) V.next();
            if (!TextUtils.isEmpty(lVar.f15812a) && lVar.f15812a.contains("#time")) {
                lVar.s = lVar.f15812a;
                lVar.f15812a = lVar.f15812a.replaceAll("#time#", format);
            } else if (!TextUtils.isEmpty(lVar.s) && lVar.s.contains("#time")) {
                lVar.f15812a = lVar.s.replaceAll("#time#", format);
            }
            z2 = true;
        }
        if (this.K * 1000 > c) {
            z = z2;
        }
        com.xunmeng.pinduoduo.goods.utils.b.r(this.b, ae.e(this.J));
        return z;
    }

    protected com.xunmeng.pinduoduo.goods.entity.i F(com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        return (com.xunmeng.pinduoduo.goods.entity.i) bVar.getSectionData(com.xunmeng.pinduoduo.goods.entity.i.class);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.e
    public void handleMessage(Message message) {
        if (message.what == 0) {
            if (this.I.hasMessages(0)) {
                this.I.removeMessages(0);
            }
            if (O()) {
                this.I.sendEmptyMessageDelayed("FavGuideBuySection#getCountListener#BottomCountDownStart", 0, 200L);
            }
        }
    }

    public i(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
        this.I = ThreadPool.getInstance().newMainHandler(ThreadBiz.Goods, this);
        this.J = null;
        this.D = null;
        this.K = 0L;
        this.L = false;
        this.E = 8376239;
    }

    private void M(List<com.xunmeng.pinduoduo.goods.entity.l> list, int i) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.goods.entity.l lVar = (com.xunmeng.pinduoduo.goods.entity.l) V.next();
            if (lVar.d > 0) {
                lVar.t = lVar.d;
                lVar.d = i;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    protected View k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c07c6, viewGroup, false);
        this.b = (CountTextView) inflate.findViewById(R.id.tv_content);
        this.C = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090c5a);
        TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09085e);
        this.w = textView;
        com.xunmeng.pinduoduo.goods.utils.b.h(textView, this);
        com.xunmeng.pinduoduo.goods.utils.b.h(inflate, this);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    protected void n(com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        com.xunmeng.pinduoduo.goods.entity.i F = F(bVar);
        this.D = F;
        if (F != null && F.e() != null && this.b != null) {
            List<com.xunmeng.pinduoduo.goods.entity.l> e = this.D.e();
            this.J = e;
            com.xunmeng.pinduoduo.goods.utils.b.r(this.b, ae.e(e));
            if (!TextUtils.isEmpty(this.D.f15809a)) {
                com.xunmeng.pinduoduo.goods.utils.b.r(this.w, this.D.f15809a);
            }
            ImageView imageView = this.C;
            if (imageView != null && (imageView.getLayoutParams() instanceof ConstraintLayout.LayoutParams)) {
                double displayWidth = ScreenUtil.getDisplayWidth();
                Double.isNaN(displayWidth);
                double d = com.xunmeng.pinduoduo.goods.utils.a.o;
                Double.isNaN(d);
                double d2 = ((displayWidth * 0.36d) * 0.5d) - d;
                double d3 = com.xunmeng.pinduoduo.goods.utils.a.g;
                Double.isNaN(d3);
                ((ConstraintLayout.LayoutParams) this.C.getLayoutParams()).leftMargin = (int) (d2 - d3);
            }
            long j = this.D.d;
            this.K = j;
            if (j > 0) {
                this.b.setCountListener(N());
                if (O()) {
                    this.I.sendEmptyMessageDelayed("FavGuideBuySection#getCountListener#BottomCountDownStart", 0, 200L);
                }
            }
            if (((ScreenUtil.getDisplayWidth() - (com.xunmeng.pinduoduo.goods.utils.a.A * 2)) - com.xunmeng.pinduoduo.goods.utils.a.as) - com.xunmeng.pinduoduo.goods.utils.a.g < com.xunmeng.pinduoduo.aop_defensor.h.b(this.b.getPaint(), this.b.getText().toString())) {
                M(this.J, 13);
                com.xunmeng.pinduoduo.goods.utils.b.r(this.b, ae.e(this.J));
            }
            if (!this.L) {
                this.L = true;
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).b(this.E).o().p();
                return;
            }
            return;
        }
        r(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && this.D != null) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).b(this.E).n().p();
            am.e(this.d, null);
            s();
        }
    }
}
