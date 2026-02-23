package com.xunmeng.pinduoduo.lego.v8.component;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.content.ContextCompat;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import java.lang.reflect.Field;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p extends h<EditText> implements com.xunmeng.pinduoduo.lego.v8.view.a.a {
    static a.b g = new a.b("input", 30);
    b b;
    Parser.Node c;
    Parser.Node d;
    Parser.Node e;
    int f;
    private int s;
    private int t;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        /* renamed from: a */
        public p b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new p(cVar, node);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        public Parser.Node f16822a;

        b() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (this.f16822a != null) {
                try {
                    p.this.legoContext.cf().q(this.f16822a, new Parser.Node(charSequence.toString()));
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    private void w(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ((EditText) this.mView).setInputType(8194);
                    return;
                }
                return;
            }
            ((EditText) this.mView).setInputType(8194);
            return;
        }
        ((EditText) this.mView).setInputType(1);
    }

    public static void i(EditText editText, Integer num) {
        Drawable drawable;
        if (num == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Drawable textCursorDrawable = editText.getTextCursorDrawable();
            if (textCursorDrawable != null) {
                textCursorDrawable.setColorFilter(new BlendModeColorFilter(com.xunmeng.pinduoduo.aop_defensor.p.b(num), BlendMode.SRC_IN));
                editText.setTextCursorDrawable(textCursorDrawable);
            }
        } else if (Build.VERSION.SDK_INT == 28) {
        } else {
            try {
                Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
                declaredField.setAccessible(true);
                int i = declaredField.getInt(editText);
                if (i == 0 || (drawable = ContextCompat.getDrawable(editText.getContext(), i)) == null) {
                    return;
                }
                drawable.setColorFilter(com.xunmeng.pinduoduo.aop_defensor.p.b(num), PorterDuff.Mode.SRC_IN);
                Drawable[] drawableArr = {drawable, drawable};
                Field declaredField2 = TextView.class.getDeclaredField("mEditor");
                declaredField2.setAccessible(true);
                Object obj = declaredField2.get(editText);
                Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
                declaredField3.setAccessible(true);
                declaredField3.set(obj, drawableArr);
            } catch (IllegalAccessException | NoSuchFieldException unused) {
            }
        }
    }

    private void u(boolean z) {
        InputFilter[] filters = ((EditText) this.mView).getFilters();
        ArrayList arrayList = new ArrayList();
        for (InputFilter inputFilter : filters) {
            if (inputFilter instanceof InputFilter.LengthFilter) {
                if (!z) {
                    arrayList.add(inputFilter);
                }
            } else if (z) {
                arrayList.add(inputFilter);
            }
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList);
        InputFilter[] inputFilterArr = new InputFilter[u];
        for (int i = 0; i < u; i++) {
            inputFilterArr[i] = (InputFilter) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i);
        }
        ((EditText) this.mView).setFilters(inputFilterArr);
    }

    private void v(final com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        ArrayList arrayList = new ArrayList();
        if (aVar.fO.d(211)) {
            arrayList.add(new InputFilter.LengthFilter(aVar.dh));
        }
        if (aVar.fO.d(245)) {
            arrayList.add(new InputFilter() { // from class: com.xunmeng.pinduoduo.lego.v8.component.p.3
                @Override // android.text.InputFilter
                public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                    String str;
                    if (!com.pushsdk.a.d.contentEquals(charSequence)) {
                        charSequence = com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, i, i2);
                    }
                    if (com.pushsdk.a.d.contentEquals(spanned)) {
                        str = charSequence.toString();
                    } else {
                        str = spanned.subSequence(0, i3).toString() + charSequence.toString() + spanned.subSequence(i4, spanned.length()).toString();
                    }
                    if (aVar.dP != null) {
                        try {
                            if (p.this.legoContext.cf().q(aVar.dP, new Parser.Node(str)).toBool()) {
                                return null;
                            }
                            return com.pushsdk.a.d;
                        } catch (Exception e) {
                            ThrowableExtension.printStackTrace(e);
                            return null;
                        }
                    }
                    return null;
                }
            });
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList);
        InputFilter[] inputFilterArr = new InputFilter[u];
        for (int i = 0; i < u; i++) {
            inputFilterArr[i] = (InputFilter) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i);
        }
        ((EditText) this.mView).setFilters(inputFilterArr);
    }

    private void x(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            ((EditText) this.mView).setImeOptions(4);
                            return;
                        }
                        return;
                    }
                    ((EditText) this.mView).setImeOptions(3);
                    return;
                }
                ((EditText) this.mView).setImeOptions(5);
                return;
            }
            ((EditText) this.mView).setImeOptions(2);
            return;
        }
        ((EditText) this.mView).setImeOptions(6);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.a.a
    public void l() {
        ((EditText) this.mView).clearFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) com.xunmeng.pinduoduo.aop_defensor.l.P(this.legoContext.bI(), "input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(((EditText) this.mView).getWindowToken(), 0);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.a.a
    public boolean m() {
        ((EditText) this.mView).requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) com.xunmeng.pinduoduo.aop_defensor.l.P(this.legoContext.bI(), "input_method");
        if (inputMethodManager == null) {
            return false;
        }
        return inputMethodManager.showSoftInput(this.mView, 0);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.a.a
    public String n() {
        return ((EditText) this.mView).getText().toString();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.a.a
    public void o(int i, int i2) {
        ((EditText) this.mView).setSelection(i, i2);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.a.a
    public void p() {
        ((EditText) this.mView).dispatchKeyEvent(new KeyEvent(0, 67));
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.a.a
    public JSONObject q() {
        int selectionStart = ((EditText) this.mView).getSelectionStart();
        int selectionEnd = ((EditText) this.mView).getSelectionEnd();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(GestureAction.ACTION_START, selectionStart);
            jSONObject.put(GestureAction.ACTION_END, selectionEnd);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return jSONObject;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.a.a
    public JSONObject r() {
        return new JSONObject();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.h, com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        int i;
        int i2;
        super.applyAttribute(aVar, acVar);
        if (aVar == null) {
            return;
        }
        int[] f = acVar.f();
        int length = f.length;
        boolean z = false;
        for (int i3 = 0; i3 < length; i3++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(f, i3);
            if (b2 != 43) {
                if (b2 != 87) {
                    if (b2 != 273) {
                        if (b2 != 303) {
                            if (b2 != 318) {
                                switch (b2) {
                                    case 209:
                                        w(aVar.df);
                                        break;
                                    case 210:
                                        ((EditText) this.mView).setHintTextColor(aVar.dg);
                                        break;
                                    case 211:
                                        if (z) {
                                            break;
                                        } else {
                                            v(aVar);
                                            z = true;
                                            break;
                                        }
                                    case 212:
                                        this.b.f16822a = aVar.di;
                                        break;
                                    case 213:
                                        x(aVar.dj);
                                        break;
                                    case 214:
                                        ((EditText) this.mView).setText(aVar.dk);
                                        EditText editText = (EditText) this.mView;
                                        if (((EditText) this.mView).getText() != null) {
                                            i2 = ((EditText) this.mView).getText().length();
                                        } else {
                                            i2 = 0;
                                        }
                                        editText.setSelection(i2);
                                        break;
                                    default:
                                        switch (b2) {
                                            case 245:
                                                if (z) {
                                                    break;
                                                } else {
                                                    v(aVar);
                                                    z = true;
                                                    break;
                                                }
                                            case 246:
                                                this.c = aVar.dQ;
                                                break;
                                            case 247:
                                                this.d = aVar.dR;
                                                break;
                                        }
                                }
                            } else if (aVar.fj != null) {
                                ((EditText) this.mView).setText(com.xunmeng.pinduoduo.lego.v8.utils.h.b(aVar.fj));
                                EditText editText2 = (EditText) this.mView;
                                if (((EditText) this.mView).getText() != null) {
                                    i = ((EditText) this.mView).getText().length();
                                } else {
                                    i = 0;
                                }
                                editText2.setSelection(i);
                            }
                        } else {
                            i((EditText) this.mView, Integer.valueOf(aVar.eU));
                        }
                    } else {
                        this.e = aVar.er;
                    }
                } else {
                    android.support.v4.widget.q.l((TextView) this.mView, (int) this.attr.aN);
                }
            } else {
                ((EditText) this.mView).setHint(aVar.V);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.h, com.xunmeng.pinduoduo.lego.v8.component.a
    public void clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar2) {
        super.clearAttribute(acVar, acVar2);
        int[] f = acVar.f();
        int length = f.length;
        for (int i = 0; i < length; i++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(f, i);
            if (b2 != 43) {
                if (b2 != 87) {
                    if (b2 != 273) {
                        if (b2 != 303) {
                            if (b2 != 318) {
                                switch (b2) {
                                    case 209:
                                        ((EditText) this.mView).setInputType(1);
                                        continue;
                                    case 210:
                                        ((EditText) this.mView).setHintTextColor(this.s);
                                        continue;
                                    case 211:
                                        u(true);
                                        continue;
                                    case 212:
                                        this.b.f16822a = null;
                                        continue;
                                    case 213:
                                        ((EditText) this.mView).setImeOptions(this.t);
                                        continue;
                                    case 214:
                                        ((EditText) this.mView).setText((CharSequence) null);
                                        continue;
                                    default:
                                        switch (b2) {
                                            case 245:
                                                u(false);
                                                continue;
                                            case 246:
                                                this.c = null;
                                                continue;
                                            case 247:
                                                this.d = null;
                                                continue;
                                                continue;
                                        }
                                }
                            } else {
                                ((EditText) this.mView).setText((CharSequence) null);
                            }
                        } else {
                            i((EditText) this.mView, Integer.valueOf((int) R.drawable.pdd_res_0x7f0705b6));
                        }
                    } else {
                        this.e = null;
                    }
                } else {
                    android.support.v4.widget.q.l((TextView) this.mView, this.f);
                }
            } else {
                ((EditText) this.mView).setHint((CharSequence) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: j */
    public EditText createView(final com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        EditText editText = (EditText) LayoutInflater.from(cVar.bI()).inflate(R.layout.pdd_res_0x7f0c0852, (ViewGroup) null);
        editText.setBackgroundDrawable(null);
        editText.setIncludeFontPadding(false);
        editText.setPadding(0, 0, 0, 0);
        b bVar = new b();
        this.b = bVar;
        editText.addTextChangedListener(bVar);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.xunmeng.pinduoduo.lego.v8.component.p.1
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (!z) {
                    InputMethodManager inputMethodManager = (InputMethodManager) com.xunmeng.pinduoduo.aop_defensor.l.P(cVar.bI(), "input_method");
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                    }
                    if (p.this.d != null) {
                        try {
                            cVar.cf().r(p.this.d);
                        } catch (Exception e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                    }
                } else if (p.this.c != null) {
                    try {
                        cVar.cf().r(p.this.c);
                    } catch (Exception e2) {
                        ThrowableExtension.printStackTrace(e2);
                    }
                }
            }
        });
        editText.setInputType(1);
        this.s = editText.getHintTextColors().getDefaultColor();
        this.t = editText.getImeOptions();
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.xunmeng.pinduoduo.lego.v8.component.p.2
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (((i & 255) != 0 || i == 0) && p.this.e != null) {
                    try {
                        cVar.cf().q(p.this.e, new Parser.Node(textView.getText().toString()));
                        return false;
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                        return false;
                    }
                }
                return false;
            }
        });
        this.f = editText.getLineHeight();
        return editText;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return g;
    }

    public p(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
    }
}
