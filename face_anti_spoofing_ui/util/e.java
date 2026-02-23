package com.xunmeng.pinduoduo.face_anti_spoofing_ui.util;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<Integer, String> f14868a;

    static {
        HashMap hashMap = new HashMap();
        f14868a = hashMap;
        l.I(hashMap, 10000, "打开相机失败");
        l.I(hashMap, 10001, "创建文件夹失败");
        l.I(hashMap, 10002, "zip压缩失败");
        l.I(hashMap, 10003, "没有回调错误给业务方，在activity onDestroy补偿回调");
        l.I(hashMap, 10005, "摄像头数据异常");
        l.I(hashMap, 10007, "活体后端验证失败，上报具体错误");
        l.I(hashMap, 10008, "上传zip文件失败");
        l.I(hashMap, 10009, "初始化模型失败");
        l.I(hashMap, 10010, "获取盐值失败");
        l.I(hashMap, 10011, "动作超时");
        l.I(hashMap, 10012, "认证接口网络请求失败");
        l.I(hashMap, 10015, "加密秘钥为空");
        l.I(hashMap, 10014, "加密请求失败");
        l.I(hashMap, 10016, "pddId不合法");
        l.I(hashMap, 10017, "视频录制失败");
        l.I(hashMap, 10018, "边界状态");
        l.I(hashMap, 10019, "活体检测类型不支持");
    }

    private static int d(int i) {
        if (i != 10012) {
            if (i != 10013) {
                if (i != 10020) {
                    if (i != 10060) {
                        if (i != 10031 && i != 10032) {
                            return -1;
                        }
                        return 10009;
                    }
                    return 10002;
                }
                return 10001;
            }
            return 10005;
        }
        return 10000;
    }

    public static com.xunmeng.core.track.api.b b(int i) {
        return ITracker.error().e(30089).d(i).f((String) l.h(f14868a, Integer.valueOf(i)));
    }

    public static void c(int i) {
        int d = d(i);
        if (d != -1) {
            b(d).l();
        }
    }
}
