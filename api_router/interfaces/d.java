package com.xunmeng.pinduoduo.api_router.interfaces;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    private String H;
    private Context I;
    private Map<String, String> J;
    private Fragment K;
    private Map<String, String> L;
    private Map<String, String> M;
    private Bundle O;
    private Bundle P;
    private JSONObject Q;
    private Fragment R;
    private RouterService.b V;
    private RouterService.a W;
    private boolean X;
    private boolean Y;
    private int N = -1;
    private int S = 0;
    private int T = -1;
    private int U = -1;

    public d E() {
        this.X = true;
        return this;
    }

    public d F() {
        this.Y = true;
        return this;
    }

    public d A(Bundle bundle) {
        if (this.O == null) {
            this.O = new Bundle();
        }
        this.O.putAll(bundle);
        return this;
    }

    public d C(int i, int i2) {
        this.T = i;
        this.U = i2;
        return this;
    }

    public d x(int i, Fragment fragment) {
        this.N = i;
        this.R = fragment;
        return this;
    }

    private d() {
    }

    public d(Context context, String str) {
        this.I = context;
        this.H = str;
    }

    public boolean r() {
        return RouterService.getInstance().go(this);
    }

    public d B(int i) {
        this.S = i;
        return this;
    }

    public d D(RouterService.b bVar) {
        this.V = bVar;
        return this;
    }

    public d G(Map<String, String> map) {
        this.L = map;
        return this;
    }

    public d s(JSONObject jSONObject) {
        this.Q = jSONObject;
        return this;
    }

    public d t(Map<String, String> map) {
        this.J = map;
        return this;
    }

    public d u(Fragment fragment) {
        this.K = fragment;
        return this;
    }

    public d v(Map<String, String> map) {
        this.M = map;
        return this;
    }

    public d w(int i) {
        this.N = i;
        return this;
    }

    public d y(RouterService.a aVar) {
        this.W = aVar;
        return this;
    }

    public String a() {
        return this.H;
    }

    public Context b() {
        return this.I;
    }

    public Map<String, String> c() {
        return this.J;
    }

    public Fragment d() {
        return this.K;
    }

    public Map<String, String> e() {
        return this.L;
    }

    public Map<String, String> f() {
        return this.M;
    }

    public int g() {
        return this.N;
    }

    public JSONObject h() {
        return this.Q;
    }

    public Bundle i() {
        return this.O;
    }

    public Fragment j() {
        return this.R;
    }

    public int k() {
        return this.S;
    }

    public int l() {
        return this.T;
    }

    public int m() {
        return this.U;
    }

    public RouterService.b n() {
        return this.V;
    }

    public boolean o() {
        return this.X;
    }

    public boolean p() {
        return this.Y;
    }

    public Bundle q() {
        return this.P;
    }

    public RouterService.a z() {
        return this.W;
    }
}
