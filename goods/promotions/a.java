package com.xunmeng.pinduoduo.goods.promotions;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.goods.entity.PromotionSimplifyCell;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.util.m;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements PopupWindow.OnDismissListener {
    private final Context e;
    private final long f = m.o();
    private long g;
    private long h;
    private String i;
    private boolean j;
    private PromotionSimplifyCell.CellList k;
    private com.xunmeng.pinduoduo.goods.q.b.b l;

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.j = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void d() {
        com.xunmeng.pinduoduo.goods.q.b.b bVar = this.l;
        if (bVar != null && bVar.isShowing()) {
            if (this.h - p.c(TimeStamp.getRealLocalTime()) < 0) {
                c();
                return;
            }
            s().f(q(this.i));
            n();
        }
    }

    private void n() {
        HandlerBuilder.getMainHandler(ThreadBiz.Goods).postDelayed("CouponHintHolder#postCountdown", new Runnable(this) { // from class: com.xunmeng.pinduoduo.goods.promotions.b

            /* renamed from: a  reason: collision with root package name */
            private final a f16122a;

            @Override // java.lang.Runnable
            public void run() {
                this.f16122a.d();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16122a = this;
            }
        }, 1000L);
    }

    private void o() {
        HandlerBuilder.getMainHandler(ThreadBiz.Goods).postDelayed("CouponHintHolder#postDismiss", new Runnable(this) { // from class: com.xunmeng.pinduoduo.goods.promotions.c

            /* renamed from: a  reason: collision with root package name */
            private final a f16123a;

            @Override // java.lang.Runnable
            public void run() {
                this.f16123a.c();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16123a = this;
            }
        }, this.f);
    }

    private String p(String str) {
        if (str == null) {
            return com.pushsdk.a.d;
        }
        if (str.contains("#time#")) {
            return q(str);
        }
        return str;
    }

    private long r(long j) {
        if (j < 0) {
            return 0L;
        }
        if (j > 99) {
            return j % 24;
        }
        return j;
    }

    private com.xunmeng.pinduoduo.goods.q.b.b s() {
        if (this.l == null) {
            com.xunmeng.pinduoduo.goods.q.b.b bVar = new com.xunmeng.pinduoduo.goods.q.b.b(this.e);
            com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.goods.popup.nofocus.DarkHintPop");
            this.l = bVar;
            bVar.setOnDismissListener(this);
        }
        return this.l;
    }

    public void a(PromotionSimplifyCell.CellList cellList, View view, View view2) {
        int i;
        if (!this.j && cellList != null && cellList != this.k) {
            String str = null;
            if (cellList.enableShowExpiredTips()) {
                str = cellList.getExpiredTipsCopyWriting();
            } else if (cellList.enableShowTips()) {
                str = cellList.getTipsCopyWriting();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            long endTimeMillis = cellList.getEndTimeMillis();
            long c = p.c(TimeStamp.getRealLocalTime());
            if (0 < endTimeMillis && endTimeMillis < VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT + c) {
                return;
            }
            this.j = true;
            this.k = cellList;
            this.i = str;
            this.g = endTimeMillis;
            this.h = Math.min(endTimeMillis, c + this.f);
            com.xunmeng.pinduoduo.goods.q.b.b s = s();
            b(s.d, str);
            s.f(p(str));
            if (com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
                i = com.xunmeng.pinduoduo.goods.utils.a.j;
            } else {
                i = com.xunmeng.pinduoduo.goods.utils.a.i;
            }
            s.e(view, view2, -i);
            if (str.contains("#time#")) {
                n();
            } else {
                o();
            }
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.e).b(7397903).h("cell_tag_type", cellList.getCellType()).o().p();
        }
    }

    public void b(TextView textView, String str) {
        if (textView == null) {
            return;
        }
        ay.m(textView, ay.z(textView, StringUtil.replaceAll(str, "#time#", "00:00:00")) + com.xunmeng.pinduoduo.goods.utils.a.A);
    }

    public void c() {
        com.xunmeng.pinduoduo.goods.q.b.b bVar = this.l;
        if (bVar != null) {
            bVar.dismiss();
        }
    }

    public a(Context context) {
        this.e = context;
    }

    private String q(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        long c = this.g - p.c(TimeStamp.getRealLocalTime());
        if (c < 0) {
            c = 0;
        }
        int r = (int) r(c / 3600000);
        long j = c % 3600000;
        String format = ImString.format(R.string.goods_detail_text_clock_time, Integer.valueOf(r), Integer.valueOf((int) r(j / 60000)), Integer.valueOf((int) r((j % 60000) / 1000)));
        return StringUtil.opt(StringUtil.replaceAll(str, "#time#", format), format);
    }
}
