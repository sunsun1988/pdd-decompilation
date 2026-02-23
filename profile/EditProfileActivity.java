package com.xunmeng.pinduoduo.profile;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.interfaces.o;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class EditProfileActivity extends BaseActivity implements View.OnClickListener, o {
    private TextView A;
    private com.xunmeng.pinduoduo.base.widget.loading.a B;
    private String C = com.pushsdk.a.d;
    private TextWatcher D = new TextWatcher() { // from class: com.xunmeng.pinduoduo.profile.EditProfileActivity.3
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            EditProfileActivity editProfileActivity = EditProfileActivity.this;
            editProfileActivity.as(editable, editProfileActivity.r);
            EditProfileActivity.this.au(editable);
            EditProfileActivity.this.C = editable.toString();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    };
    private String q;
    private int r;
    private String s;
    private String t;
    private String u;
    private String v;
    private FrameLayout w;
    private RelativeLayout x;
    private EditText y;
    private TextView z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a implements InputFilter {

        /* renamed from: a  reason: collision with root package name */
        private final int f19593a;

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            int length = this.f19593a - (spanned.length() - (i4 - i3));
            if (length <= 0) {
                ToastUtil.showCustomToast("最多可输入50个字");
                return com.pushsdk.a.d;
            } else if (length >= i2 - i) {
                return null;
            } else {
                int i5 = length + i;
                if (Character.isHighSurrogate(charSequence.charAt(i5 - 1)) && i5 - 1 == i) {
                    return com.pushsdk.a.d;
                }
                return com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, i, i5);
            }
        }

        public a(int i) {
            this.f19593a = i;
        }
    }

    private boolean F(View view, MotionEvent motionEvent) {
        if (view == null || !(view instanceof EditText)) {
            return false;
        }
        int[] iArr = {0, 0};
        view.getLocationInWindow(iArr);
        int b = l.b(iArr, 0);
        int b2 = l.b(iArr, 1);
        return motionEvent.getX() <= ((float) b) || motionEvent.getX() >= ((float) (view.getWidth() + b)) || motionEvent.getY() <= ((float) b2) || motionEvent.getY() >= ((float) (view.getHeight() + b2));
    }

    private void E() {
        if (l.R("introduction", this.q)) {
            Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(99932);
            l.I(pageMap, "page_section", "main");
            l.I(pageMap, "page_element", "sign_save");
            EventTrackSafetyUtils.trackEvent(this, EventStat.Event.PROFILE_CLICK, pageMap);
        }
    }

    private void G() {
        String str;
        Logger.logI("Pdd.EditProfile", "save text: " + this.C, "0");
        if (!TextUtils.isEmpty(this.u) && !TextUtils.isEmpty(this.v) && (str = this.C) != null) {
            String replaceAll = l.l(str).replaceAll("\n", " ");
            if (!l.R("introduction", this.q) && TextUtils.isEmpty(replaceAll) && this.C.contains(" ")) {
                ToastUtil.showCustomToast(ImString.get(R.string.profile_moto_enter_space_hint));
            } else {
                H(replaceAll);
            }
        }
    }

    private void I() {
        com.xunmeng.pinduoduo.base.widget.loading.a aVar = new com.xunmeng.pinduoduo.base.widget.loading.a();
        this.B = aVar;
        aVar.d(this.w, com.pushsdk.a.d);
        this.B.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        com.xunmeng.pinduoduo.base.widget.loading.a aVar = this.B;
        if (aVar != null) {
            aVar.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void au(CharSequence charSequence) {
        if (l.R("introduction", this.q)) {
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.A.setEnabled(false);
        } else {
            this.A.setEnabled(true);
        }
    }

    private void H(final String str) {
        E();
        I();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(this.v, str);
        HttpCall.get().method("post").tag(requestTag()).url(this.u).header(com.xunmeng.pinduoduo.profile.a.a.c()).params(jsonObject.toString()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.profile.EditProfileActivity.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, String str2) {
                EditProfileActivity.this.J();
                Intent intent = new Intent();
                intent.putExtra(EditProfileActivity.this.v, str);
                EditProfileActivity.this.setResult(-1, intent);
                EditProfileActivity.this.finish();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                Logger.i("Pdd.EditProfile", exc);
                EditProfileActivity.this.J();
                ToastUtil.showToast(EditProfileActivity.this, ImString.get(R.string.profile_moto_save_failed_hint));
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
            /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onResponseError(int r3, com.xunmeng.pinduoduo.basekit.http.entity.HttpError r4) {
                /*
                    r2 = this;
                    com.xunmeng.pinduoduo.profile.EditProfileActivity r3 = com.xunmeng.pinduoduo.profile.EditProfileActivity.this
                    com.xunmeng.pinduoduo.profile.EditProfileActivity.a(r3)
                    r3 = 1
                    if (r4 == 0) goto L3e
                    int r0 = r4.getError_code()
                    r1 = 43024(0xa810, float:6.029E-41)
                    if (r0 != r1) goto L1c
                    r4 = 2131759167(0x7f10103f, float:1.9149319E38)
                    java.lang.String r4 = com.xunmeng.pinduoduo.util.ImString.get(r4)
                    com.aimi.android.common.util.ToastUtil.showCustomToast(r4)
                    goto L3f
                L1c:
                    r1 = 43100(0xa85c, float:6.0396E-41)
                    if (r0 != r1) goto L2c
                    r4 = 2131756810(0x7f10070a, float:1.9144538E38)
                    java.lang.String r4 = com.xunmeng.pinduoduo.util.ImString.get(r4)
                    com.aimi.android.common.util.ToastUtil.showCustomToast(r4)
                    goto L3f
                L2c:
                    r1 = 43035(0xa81b, float:6.0305E-41)
                    if (r0 == r1) goto L36
                    r1 = 43105(0xa861, float:6.0403E-41)
                    if (r0 != r1) goto L3e
                L36:
                    java.lang.String r4 = r4.getError_msg()
                    com.aimi.android.common.util.ToastUtil.showCustomToast(r4)
                    goto L3f
                L3e:
                    r3 = 0
                L3f:
                    if (r3 != 0) goto L4d
                    com.xunmeng.pinduoduo.profile.EditProfileActivity r3 = com.xunmeng.pinduoduo.profile.EditProfileActivity.this
                    r4 = 2131759166(0x7f10103e, float:1.9149317E38)
                    java.lang.String r4 = com.xunmeng.pinduoduo.util.ImString.get(r4)
                    com.aimi.android.common.util.ToastUtil.showToast(r3, r4)
                L4d:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.profile.EditProfileActivity.AnonymousClass1.onResponseError(int, com.xunmeng.pinduoduo.basekit.http.entity.HttpError):void");
            }
        }).build().execute();
    }

    private void K() {
        Intent intent = getIntent();
        this.q = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "profile_edit_type");
        this.s = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "profile_edit_text");
        Map<? extends String, ? extends String> map = (Map) com.xunmeng.pinduoduo.aop_defensor.j.i(intent, BaseFragment.EXTRA_KEY_REFERER);
        if (map != null) {
            this.ag.putAll(map);
        }
        if (!TextUtils.isEmpty(this.s)) {
            this.C = this.s;
        }
        if (l.R("introduction", this.q)) {
            this.r = 50;
            this.t = ImString.get(R.string.app_profile_text_signature);
            this.u = com.xunmeng.pinduoduo.profile.a.a.e("personalized_signature");
            this.v = "personalized_signature";
            return;
        }
        setResult(0);
        finish();
    }

    private void ar() {
        this.x = (RelativeLayout) findViewById(R.id.pdd_res_0x7f0913cf);
        this.y = (EditText) findViewById(R.id.pdd_res_0x7f090617);
        this.z = (TextView) findViewById(R.id.pdd_res_0x7f091831);
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f090389);
        this.A = textView;
        textView.setOnClickListener(this);
        this.x.setVisibility(0);
        this.y.setText(this.s);
        this.y.setFilters(new InputFilter[]{new a(this.r)});
        this.y.addTextChangedListener(this.D);
        this.y.requestFocus();
        this.y.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.xunmeng.pinduoduo.profile.EditProfileActivity.2
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                if (keyEvent != null && keyEvent.getKeyCode() == 66) {
                    return true;
                }
                return false;
            }
        });
        as(this.s, this.r);
        au(this.s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void as(CharSequence charSequence, int i) {
        int t;
        int i2;
        if (TextUtils.isEmpty(charSequence)) {
            t = 0;
        } else {
            t = l.t(charSequence);
        }
        if (t > 0) {
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(-10987173);
            SpannableString spannableString = new SpannableString(t + "/" + i);
            if (t > 9) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            spannableString.setSpan(foregroundColorSpan, 0, i2, 33);
            l.O(this.z, spannableString);
            return;
        }
        TextView textView = this.z;
        l.O(textView, t + "/" + i);
    }

    private void at() {
        l.O((TextView) findViewById(R.id.tv_title), this.t);
        ((IconSVGView) findViewById(R.id.pdd_res_0x7f090afc)).setVisibility(0);
        ((LinearLayout) findViewById(R.id.pdd_res_0x7f090dd7)).setOnClickListener(this);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (F(getCurrentFocus(), motionEvent)) {
                showKeyboard(false);
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, com.aimi.android.common.interfaces.c
    public Map<String, String> getPageContext() {
        return getReferPageContext();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090dd7) {
            onBackPressed();
        } else if (id == R.id.pdd_res_0x7f090389) {
            G();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(R.layout.pdd_res_0x7f0c0418, (ViewGroup) null);
        this.w = frameLayout;
        setContentView(frameLayout);
        K();
        ar();
        at();
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.xunmeng.pdd_av_foundation.a.a.f();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public void onReceive(Message0 message0) {
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    protected int getStatusBarColor() {
        return -1;
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    protected boolean isChangeStatusBarColor() {
        return true;
    }
}
