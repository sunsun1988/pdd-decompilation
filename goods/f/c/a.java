package com.xunmeng.pinduoduo.goods.f.c;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.xunmeng.pinduoduo.goods.m.a.c;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends LayoutInflater {

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f15847a = {"android.widget.", "android.webkit.", "android.app."};

    @Override // android.view.LayoutInflater
    public LayoutInflater cloneInContext(Context context) {
        return new a(context);
    }

    @Override // android.view.LayoutInflater
    protected View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
        String[] strArr;
        View createView;
        for (String str2 : f15847a) {
            try {
                createView = createView(str, str2, attributeSet);
            } catch (ClassNotFoundException unused) {
            } catch (Exception e) {
                c.a(60599, "create_view_error", str2 + str + ", " + e);
            }
            if (createView != null) {
                return createView;
            }
        }
        return super.onCreateView(str, attributeSet);
    }

    public a(Context context) {
        super(context);
    }
}
