package com.xunmeng.pinduoduo.app_search_common.widgets;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.widget.SearchView;
import com.xunmeng.pinduoduo.basekit.util.v;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SearchBarView extends SearchView {

    /* renamed from: a  reason: collision with root package name */
    protected View f7851a;
    protected View b;
    protected View c;
    protected View d;
    private a p;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void w(View view);

        void x(View view);

        void y(String str, int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean i(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 3) {
            g(2);
            return true;
        }
        return true;
    }

    protected void f() {
        View view;
        a aVar = this.p;
        if (aVar != null && (view = this.f7851a) != null) {
            aVar.w(view);
        }
    }

    protected void g(int i) {
        a aVar = this.p;
        if (aVar == null) {
            return;
        }
        aVar.y(getSearchText(), i);
    }

    protected void h() {
        if (this.p == null) {
            return;
        }
        getEtInput().setText(com.pushsdk.a.d);
        v.b(getContext(), getEtInput());
        this.p.x(this.k);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.widget.SearchView
    public void e() {
        super.e();
        this.f7851a = findViewById(R.id.pdd_res_0x7f0914c3);
        this.b = findViewById(R.id.pdd_res_0x7f0914c6);
        this.c = findViewById(R.id.pdd_res_0x7f0914c4);
        this.d = findViewById(R.id.pdd_res_0x7f0914c7);
        View view = this.f7851a;
        if (view != null) {
            view.setOnClickListener(this);
        }
        View view2 = this.b;
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
        getEtInput().setEllipsize(TextUtils.TruncateAt.END);
        getEtInput().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: com.xunmeng.pinduoduo.app_search_common.widgets.b

            /* renamed from: a  reason: collision with root package name */
            private final SearchBarView f7857a;

            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return this.f7857a.i(textView, i, keyEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7857a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getSearchText() {
        if (getEtInput().getText() == null) {
            return com.pushsdk.a.d;
        }
        return getEtInput().getText().toString();
    }

    @Override // com.xunmeng.pinduoduo.base.widget.SearchView, android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0914c3) {
            f();
        } else if (id == R.id.pdd_res_0x7f0914c6) {
            g(1);
        } else if (id == getDeleteView().getId()) {
            h();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.widget.SearchView
    public void setHeight(int i) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        setLayoutParams(layoutParams);
    }

    public void setSearchContent(String str) {
        getEtInput().setText(str);
        getEtInput().setSelection(l.m(str));
    }

    public void setSearchHint(int i) {
        setSearchHint(ImString.get(i));
    }

    public void setSearchHint(String str) {
        getEtInput().setHint(str);
    }

    public SearchBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.xunmeng.pinduoduo.base.widget.SearchView, android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
    }

    public void setListener(a aVar) {
        this.p = aVar;
    }

    public View getBackBtn() {
        return this.f7851a;
    }

    public View getBottomLine() {
        return this.c;
    }

    public View getDeleteView() {
        return this.k;
    }

    public a getListener() {
        return this.p;
    }

    public View getMagnifierView() {
        return this.d;
    }

    public View getSearchBtn() {
        return this.b;
    }
}
