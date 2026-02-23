package com.xunmeng.pinduoduo.search.recharge.internal;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import com.xunmeng.pinduoduo.util.aa;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j extends RecyclerView.ViewHolder {
    private TextView c;
    private TextView d;
    private TextView e;
    private a f;
    private d g;
    private float h;
    private float i;

    public void a(d dVar, Map<String, String> map) {
        int i;
        if (dVar != null) {
            this.g = dVar;
            String a2 = dVar.a();
            if (!TextUtils.isEmpty(a2)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, a2);
            }
            String b = dVar.b();
            if (map != null && !TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(map, a2))) {
                b = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, a2);
            }
            if (!TextUtils.isEmpty(b)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, b);
            }
            TextView textView = this.e;
            if (dVar.c()) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public j(View view, a aVar) {
        super(view);
        this.f = aVar;
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091bb9);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091bb8);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091bb7);
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.search.recharge.internal.j.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return j.this.b(view2, motionEvent);
            }
        });
    }

    private void j() {
        a aVar;
        if (!aa.a() && (aVar = this.f) != null) {
            aVar.selectHistoryMobile(this.g);
        }
    }

    public boolean b(View view, MotionEvent motionEvent) {
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    j();
                }
            } else {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float f = scaledTouchSlop;
                if (Math.abs(x - this.h) < f && Math.abs(y - this.i) < f) {
                    j();
                }
            }
        } else {
            this.h = motionEvent.getX();
            this.i = motionEvent.getY();
        }
        return true;
    }
}
