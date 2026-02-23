package com.xunmeng.pinduoduo.wallet.common.widget.input;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView.a;
import java.util.LinkedList;
import java.util.Queue;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class IdInputView<EC extends a> extends RecInputView {
    protected k U;
    protected EC V;
    protected b W;

    /* renamed from: a  reason: collision with root package name */
    private final Queue<Runnable> f25685a;
    private String h;
    private boolean k;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void e();

        void f();

        void g();
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b<T> {
        void r(T t, String str, int i);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.InputView
    public void setText(String str) {
        this.k = false;
        this.U.d(str);
        this.k = true;
        this.h = com.pushsdk.a.d;
    }

    private void l() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Jc", "0");
        super.f(true);
        if (this.aq == 2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075JL", "0");
            return;
        }
        this.ap.setSVG("\uea0c", ScreenUtil.dip2px(21.0f), "#FF9C9C9C", "#FF58595B");
        this.aq = 2;
        this.ap.setContentDescription(ImString.getString((int) R.string.wallet_common_access_camera));
        EC ec = this.V;
        if (ec != null) {
            ec.g();
        } else {
            this.f25685a.add(new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.input.f

                /* renamed from: a  reason: collision with root package name */
                private final IdInputView f25694a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25694a.aj();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25694a = this;
                }
            });
        }
    }

    public void ae() {
        this.h = com.pushsdk.a.d;
        au();
    }

    public boolean af() {
        return !TextUtils.isEmpty(this.h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ah() {
        EC ec = this.V;
        if (ec != null) {
            ec.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ai() {
        EC ec = this.V;
        if (ec != null) {
            ec.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aj() {
        EC ec = this.V;
        if (ec != null) {
            ec.g();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.InputView
    public void f(boolean z) {
        if (z) {
            if (this.an != null && !TextUtils.isEmpty(this.an.getText()) && this.an.hasFocus()) {
                super.f(true);
                ax();
                return;
            } else if (C()) {
                l();
                return;
            } else {
                return;
            }
        }
        ac();
    }

    public void setEventCallback(EC ec) {
        this.V = ec;
        if (ec != null) {
            while (!this.f25685a.isEmpty()) {
                Runnable poll = this.f25685a.poll();
                if (poll != null) {
                    poll.run();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setGroupRule(int[] iArr) {
        k kVar = this.U;
        if (kVar != null) {
            kVar.c(iArr);
        }
    }

    public IdInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25685a = new LinkedList();
        this.k = true;
        this.U = new k(this.an) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView.1
            @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.k, android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (IdInputView.this.k && IdInputView.this.af()) {
                    IdInputView.this.ae();
                } else {
                    super.afterTextChanged(editable);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.k
            public String b(String str) {
                IdInputView.this.H(l.l(str).replaceAll(" ", com.pushsdk.a.d));
                return super.b(str);
            }
        };
        this.an.addTextChangedListener(this.U);
        ac();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.InputView
    public void N() {
        super.N();
        EC ec = this.V;
        if (ec != null) {
            ec.f();
        } else {
            this.f25685a.add(new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.input.h

                /* renamed from: a  reason: collision with root package name */
                private final IdInputView f25696a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25696a.ah();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25696a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.InputView
    public void aa() {
        super.aa();
        setEventCallback(null);
        this.f25685a.clear();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void ac() {
        if (C() && av()) {
            l();
        } else {
            super.f(false);
        }
    }

    public void ad(String str, String str2) {
        setText(str);
        this.h = str2;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.InputView
    protected void ag() {
        boolean z = true;
        z = (ay() && this.aq == 1) ? false : false;
        super.ag();
        if (!z) {
            EC ec = this.V;
            if (ec != null) {
                ec.e();
            } else {
                this.f25685a.add(new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.input.g

                    /* renamed from: a  reason: collision with root package name */
                    private final IdInputView f25695a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f25695a.ai();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25695a = this;
                    }
                });
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.InputView
    public String getInputText() {
        return super.getInputText().replace(" ", com.pushsdk.a.d);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (this.an != null) {
            this.an.setVisibility(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void H(String str) {
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.RecInputView
    protected boolean ab(String str) {
        return true;
    }

    public void setListener(b bVar) {
        this.W = bVar;
    }

    protected boolean C() {
        return false;
    }

    public String getIdIndex() {
        return this.h;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.RecInputView
    protected String getResultKey() {
        return "SCAN_RESULT_KEY";
    }
}
