package com.xunmeng.pinduoduo.lego.dependency;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.MessageQueue;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.lego.debug.ILegoDebugServiceCore;
import com.xunmeng.pinduoduo.lego.v8.core.ao;
import com.xunmeng.pinduoduo.m2.m2function.y;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface j {
    int A();

    com.xunmeng.pinduoduo.lego.v8.list.b B(RecyclerView recyclerView, com.xunmeng.pinduoduo.lego.v8.list.d dVar);

    View C(ViewGroup viewGroup);

    void D(Context context, View view, int i);

    RecyclerView E(Context context, ViewGroup viewGroup);

    RecyclerView F(Context context);

    RecyclerView G(Context context);

    Typeface H(com.xunmeng.pinduoduo.lego.v8.core.c cVar, String str);

    void I(com.xunmeng.pinduoduo.lego.v8.core.c cVar);

    void J(com.xunmeng.pinduoduo.lego.v8.core.c cVar);

    boolean K();

    String L(String str, String str2);

    String M(String str);

    String N(String str);

    InputStream O(String str) throws IOException;

    boolean P(Context context, String str);

    String Q(Context context);

    SharedPreferences R();

    void S(String str, Map<String, String> map, boolean z, com.xunmeng.pinduoduo.lego.dependency.a.a<JSONObject> aVar, ao aoVar);

    @Deprecated
    ILegoDebugServiceCore T();

    boolean U(File file, String str);

    byte[] V(String str);

    boolean W(String str);

    String X(String str, String str2);

    void Y(com.xunmeng.pinduoduo.lego.v8.core.c cVar, String str);

    void Z(com.xunmeng.pinduoduo.lego.v8.core.c cVar, int i);

    Typeface a(Context context);

    void aA(Object obj, Runnable runnable);

    File aB();

    void aa(Context context, String str, Map<String, Long> map);

    void ab(long j, Map<String, String> map, Map<String, String> map2, Map<String, Long> map3, Map<String, Float> map4, String str, String str2);

    void ac(com.xunmeng.pinduoduo.lego.v8.core.c cVar, int i, int i2, Map<String, String> map, String str);

    void ad(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Integer num, String str, Integer num2, String str2, String str3, String str4, Map<String, String> map, String str5, String str6, Integer num3);

    void ae(String str, String str2, JSONObject jSONObject, Boolean bool, String str3, boolean z, boolean z2, long j, String str4, String str5, com.xunmeng.pinduoduo.lego.dependency.a.a<String> aVar);

    void af(String str, Runnable runnable);

    void ag(com.xunmeng.pinduoduo.lego.v8.core.c cVar, JSONObject jSONObject);

    void ah(com.xunmeng.pinduoduo.lego.v8.core.c cVar, JSONObject jSONObject);

    void ai(com.xunmeng.pinduoduo.lego.v8.core.c cVar);

    com.xunmeng.pinduoduo.lego.dependency.b.a aj();

    void ak(String str, Runnable runnable, long j);

    IMMKVProvider al(String str);

    void am(String str);

    double an();

    JSONObject ao();

    JSONObject ap();

    void aq(View view, String str, Runnable runnable);

    Runnable ar(Runnable runnable);

    void as(List<y.c> list, String str);

    void at(String str);

    void au(String str);

    void av(String str);

    String aw();

    String ax();

    boolean ay();

    String az(String str);

    void b(TextView textView);

    Typeface c(Context context);

    boolean d(String str, boolean z);

    boolean e();

    boolean f();

    boolean g();

    String h(com.xunmeng.pinduoduo.lego.v8.core.c cVar);

    Object i();

    void j(Object obj, String str);

    void k(com.xunmeng.pinduoduo.lego.v8.core.c cVar, String str);

    Application l();

    Activity m();

    void n(String str, Runnable runnable, long j);

    void o(String str, Runnable runnable);

    void p(String str, Runnable runnable);

    void q(String str, MessageQueue.IdleHandler idleHandler);

    void r(String str, Runnable runnable);

    long s();

    String t(Context context);

    String u();

    String v(String str, String str2);

    String w(String str, String str2, boolean z, e eVar);

    boolean x(String str, boolean z);

    boolean y(com.xunmeng.pinduoduo.lego.v8.core.c cVar, JSONObject jSONObject);

    void z(com.xunmeng.pinduoduo.lego.v8.core.c cVar, String str);
}
