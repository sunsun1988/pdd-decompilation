package com.xunmeng.pinduoduo.chat.chatBiz.b;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends com.xunmeng.pinduoduo.widget.b {
    public EditText d;
    public TextView e;
    private TextView r;
    private IconView s;
    private TextView t;
    private String u;
    private int v;
    private String w;
    private JsonObject x;
    private boolean y;

    private void A() {
        JsonObject jsonObject = this.x;
        if (jsonObject != null) {
            l.O(this.r, B("title", jsonObject));
            this.d.setText(B("phone", jsonObject));
            this.d.setHint(B(LiveChatRichSpan.CONTENT_TYPE_CONTENT, jsonObject));
            l.O(this.e, B("btn_text", jsonObject));
            this.w = B("order_sn", jsonObject);
            this.u = B("ticket_type", jsonObject);
        }
    }

    private void C() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("channel", this.v);
            jSONObject.put("order_sn", this.w);
            jSONObject.put("type_id", 440);
            jSONObject.put("tel", this.d.getText().toString().trim());
            jSONObject.put("ticket_type", this.u);
            NetworkWrap.d("/api/colombo/customer/chat/express_complaint/create", jSONObject.toString(), new NetworkWrap.a<Object>(Object.class) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.b.a.2
                @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap.a
                public void a(NetworkWrap.b bVar, Object obj) {
                    if (bVar != null && !TextUtils.isEmpty(bVar.b)) {
                        ToastUtil.showCustomToast(bVar.b);
                    } else {
                        a.this.dismiss();
                    }
                }
            });
        } catch (Exception e) {
            PLog.e("UpdateContentDialog", "updatePost", e);
        }
    }

    private void D() {
        if (!this.y) {
            this.y = true;
            this.d.setEnabled(true);
            this.d.requestFocus();
            EditText editText = this.d;
            editText.setSelection(editText.length());
            this.s.setTextSize(1, 18.0f);
            this.s.setText("\ue7eb");
            this.t.setVisibility(8);
            return;
        }
        this.d.setText(com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.widget.b
    protected int b() {
        return ScreenUtil.dip2px(192.0f);
    }

    public a(Context context, int i) {
        super(context, R.style.pdd_res_0x7f110231);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.AbstractStandardDialog");
        this.y = false;
    }

    private String B(String str, JsonObject jsonObject) {
        return (String) m.b.a(jsonObject.get(str)).g(e.f9780a).c(com.pushsdk.a.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String i(JsonElement jsonElement) {
        if (jsonElement.isJsonPrimitive()) {
            return jsonElement.getAsString();
        }
        return com.pushsdk.a.d;
    }

    private void z() {
        this.r = (TextView) findViewById(R.id.tv_title);
        this.d = (EditText) findViewById(R.id.pdd_res_0x7f090619);
        this.e = (TextView) findViewById(R.id.pdd_res_0x7f091772);
        this.s = (IconView) findViewById(R.id.pdd_res_0x7f090a5b);
        this.t = (TextView) findViewById(R.id.pdd_res_0x7f091832);
        this.d.setEnabled(false);
        this.d.setInputType(3);
        this.d.addTextChangedListener(new TextWatcher() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.b.a.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (TextUtils.isEmpty(l.l(editable.toString()))) {
                    a.this.e.setEnabled(false);
                    a.this.d.getPaint().setFakeBoldText(false);
                    a.this.d.setTextSize(1, 16.0f);
                    return;
                }
                a.this.e.setEnabled(true);
                a.this.d.getPaint().setFakeBoldText(true);
                a.this.d.setTextSize(1, 26.0f);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        });
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.b.b

            /* renamed from: a  reason: collision with root package name */
            private final a f9777a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f9777a.l(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9777a = this;
            }
        });
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{16842919}, new int[0]}, new int[]{getContext().getResources().getColor(R.color.pdd_res_0x7f0600c0), getContext().getResources().getColor(R.color.pdd_res_0x7f0600c1)});
        this.s.setText("\ue8b7");
        this.s.setTextColor(colorStateList);
        this.t.setTextColor(colorStateList);
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.b.c

            /* renamed from: a  reason: collision with root package name */
            private final a f9778a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f9778a.k(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9778a = this;
            }
        });
        this.t.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.b.d

            /* renamed from: a  reason: collision with root package name */
            private final a f9779a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f9779a.j(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9779a = this;
            }
        });
        A();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.b, com.xunmeng.pinduoduo.widget.c, android.app.Dialog
    public void onCreate(Bundle bundle) {
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(20);
        }
        super.onCreate(bundle);
        z();
    }

    public a g(int i) {
        this.v = i;
        return this;
    }

    public a h(JsonObject jsonObject) {
        this.x = jsonObject;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(View view) {
        D();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(View view) {
        D();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(View view) {
        C();
    }

    @Override // com.xunmeng.pinduoduo.widget.b
    protected int a() {
        return R.layout.pdd_res_0x7f0c00fc;
    }

    @Override // com.xunmeng.pinduoduo.widget.c
    protected boolean f() {
        return false;
    }
}
