package com.xunmeng.pinduoduo.basiccomponent.pquic.task;

import com.xunmeng.pinduoduo.net_base.hera.model.NetworkOptExpModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HttpRequest {
    public NetworkOptExpModel networkOptExpModel;
    public HashMap<String, String> novaExtraData;
    public String method = com.pushsdk.a.d;
    public String scheme = com.pushsdk.a.d;
    public String host = com.pushsdk.a.d;
    public String path = com.pushsdk.a.d;
    public String query = com.pushsdk.a.d;
    public HashMap<String, String> headers = new HashMap<>();
    public byte[] body = new byte[0];
    public boolean use_redirect = false;
    public String shardKey = com.pushsdk.a.d;
    public String shardValue = com.pushsdk.a.d;
    public String bizUnit = com.pushsdk.a.d;
    public List<String> preLoadBizList = null;
    public String channelHost = com.pushsdk.a.d;
    public boolean needConnectedState = false;
    public ArrayList<String> preResolvedIPs = new ArrayList<>();
    public int preResolvedIPsSource = 0;
    public boolean disable0rtt = false;
}
