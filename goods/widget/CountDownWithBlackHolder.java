package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.widget.CountDownListener;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CountDownWithBlackHolder extends LinearLayout implements PddHandler.e {
    private TextView d;
    private TextView e;
    private TextView f;
    private long g;
    private final PddHandler h;
    private CountDownListener i;
    private com.xunmeng.pinduoduo.goods.helper.a j;

    private void l(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.ar);
        int i = R.layout.pdd_res_0x7f0c07e7;
        if (obtainStyledAttributes != null) {
            i = obtainStyledAttributes.getResourceId(0, R.layout.pdd_res_0x7f0c07e7);
            obtainStyledAttributes.recycle();
        }
        View inflate = LayoutInflater.from(context).inflate(i, this);
        this.d = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0916a2);
        this.e = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09199d);
        this.f = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091ba8);
        this.j = new com.xunmeng.pinduoduo.goods.helper.a().a(this.d).b(this.e).c(this.f);
    }

    public void a(long j) {
        if (j == -1 || this.h.hasMessages(0)) {
            return;
        }
        this.g = j;
        this.h.sendEmptyMessage("CountDownWithBlackHolder#start#CountDownBlackHolderStart", 0);
    }

    public void b(long j) {
        if (j == -1 || this.h.hasMessages(0)) {
            return;
        }
        this.g = j;
        this.h.sendEmptyMessageDelayed("CountDownWithBlackHolder#startToDelayed#CountDownBlackHolderStartDelayed", 0, 100L);
    }

    public void c() {
        if (this.h.hasMessages(0)) {
            this.h.removeMessages(0);
        }
    }

    public List<TextView> getTimeViewList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.d);
        arrayList.add(this.e);
        arrayList.add(this.f);
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.e
    public void handleMessage(Message message) {
        if (message.what == 0) {
            k();
        }
    }

    public CountDownWithBlackHolder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = -1L;
        this.h = ThreadPool.getInstance().newMainHandler(ThreadBiz.Goods, this);
        l(context, attributeSet);
    }

    public CountDownWithBlackHolder(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = -1L;
        this.h = ThreadPool.getInstance().newMainHandler(ThreadBiz.Goods, this);
        l(context, attributeSet);
    }

    private void k() {
        long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        long mills = DateUtil.getMills(this.g);
        if (mills <= c) {
            CountDownListener countDownListener = this.i;
            if (countDownListener != null) {
                countDownListener.onFinish();
            }
            c();
            return;
        }
        b(this.g);
        m(mills, c);
    }

    private void m(long j, long j2) {
        this.j.e(Math.abs(DateUtil.getMills(j) - DateUtil.getMills(j2)));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b(this.g);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    public void setSpikeListener(CountDownListener countDownListener) {
        this.i = countDownListener;
    }
}
