package com.xunmeng.pinduoduo.app_base_ui.widget;

import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class NewYearDownGradeErrorView extends AbsErrorStateView {

    /* renamed from: a  reason: collision with root package name */
    private TextView f7002a;

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setOnRetryListener(final OnRetryListener onRetryListener) {
        final WeakReference weakReference = new WeakReference(this.f7002a);
        this.f7002a.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.NewYearDownGradeErrorView.1
            /* JADX WARN: Type inference failed for: r7v2, types: [com.xunmeng.pinduoduo.app_base_ui.widget.NewYearDownGradeErrorView$1$1] */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (onRetryListener == null) {
                    return;
                }
                new CountDownTimer(VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT, 1000L) { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.NewYearDownGradeErrorView.1.1
                    @Override // android.os.CountDownTimer
                    public void onFinish() {
                        TextView textView = (TextView) weakReference.get();
                        if (textView != null) {
                            textView.setEnabled(true);
                            l.O(textView, ImString.getStringForAop(NewYearDownGradeErrorView.this.getContext(), R.string.error_network_down_grade_retry_again));
                        }
                    }

                    @Override // android.os.CountDownTimer
                    public void onTick(long j) {
                        TextView textView = (TextView) weakReference.get();
                        if (textView != null) {
                            textView.setEnabled(false);
                            l.O(textView, ImString.getStringForAop(NewYearDownGradeErrorView.this.getContext(), R.string.error_network_down_grade_refresh_seconds, Long.valueOf(j / 1000)));
                        }
                    }
                }.start();
                onRetryListener.onRetry();
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void init(Context context) {
        inflate(context, R.layout.pdd_res_0x7f0c073b, this);
        this.f7002a = (TextView) findViewById(R.id.pdd_res_0x7f0903a9);
    }

    public NewYearDownGradeErrorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setHint(String str) {
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IErrorState
    public void setHintDrawableResource(int i) {
    }
}
