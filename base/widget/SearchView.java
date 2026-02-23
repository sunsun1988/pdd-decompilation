package com.xunmeng.pinduoduo.base.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SearchView extends LinearLayout implements View.OnClickListener, View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    private View f8683a;
    protected EditText j;
    protected View k;
    protected Context l;
    protected c m;
    protected b n;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public class a implements TextWatcher {
        private a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (!l.R(com.pushsdk.a.d, charSequence.toString())) {
                l.T(SearchView.this.k, 0);
            } else {
                l.T(SearchView.this.k, 8);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface b {
        void a(String str);

        void b();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface c {
        void a(String str);
    }

    protected void o(String str) {
        c cVar = this.m;
        if (cVar != null) {
            cVar.a(str);
        }
    }

    public void onFocusChange(View view, boolean z) {
        b bVar;
        if (z && (bVar = this.n) != null) {
            bVar.a(this.j.getText().toString());
        }
    }

    public void setBackColor(int i) {
        this.j.setBackgroundColor(i);
    }

    public void setBackRes(int i) {
        this.j.setBackgroundResource(i);
    }

    public void setHeight(int i) {
        ViewGroup.LayoutParams layoutParams = this.f8683a.getLayoutParams();
        layoutParams.height = i;
        this.f8683a.setLayoutParams(layoutParams);
    }

    public void setHint(String str) {
        this.j.setHint(str);
    }

    public void setRichHint(CharSequence charSequence) {
        this.j.setHint(charSequence);
    }

    public void setText(CharSequence charSequence) {
        this.j.setText(charSequence);
        this.j.setSelection(l.t(charSequence));
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.cJ);
        int i = R.layout.pdd_res_0x7f0c0831;
        if (obtainStyledAttributes != null) {
            i = obtainStyledAttributes.getResourceId(17, R.layout.pdd_res_0x7f0c0831);
            obtainStyledAttributes.recycle();
        }
        LayoutInflater.from(context).inflate(i, this);
        e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e() {
        this.j = (EditText) findViewById(R.id.pdd_res_0x7f0914d0);
        this.k = findViewById(R.id.pdd_res_0x7f0914d4);
        this.f8683a = findViewById(R.id.pdd_res_0x7f0900de);
        this.k.setOnClickListener(this);
        this.j.addTextChangedListener(new a());
        this.j.setOnClickListener(this);
        this.j.setOnFocusChangeListener(this);
        this.j.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.xunmeng.pinduoduo.base.widget.SearchView.1
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i == 3) {
                    SearchView searchView = SearchView.this;
                    searchView.o(searchView.j.getText().toString());
                    return true;
                }
                return true;
            }
        });
    }

    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0914d0) {
            if (this.n != null && this.j.getText() != null) {
                this.n.a(this.j.getText().toString());
            }
        } else if (id == R.id.pdd_res_0x7f0914d4) {
            this.j.setText(com.pushsdk.a.d);
            b bVar = this.n;
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    public void setOnDeleteListener(b bVar) {
        this.n = bVar;
    }

    public void setSearchViewListener(c cVar) {
        this.m = cVar;
    }

    public EditText getEtInput() {
        return this.j;
    }
}
