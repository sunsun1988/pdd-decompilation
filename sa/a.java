package com.xunmeng.pinduoduo.sa;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.sensitive_api_impl.d.b;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static final com.xunmeng.pinduoduo.sensitive_api_impl.d.a<b> b;

    static {
        com.xunmeng.pinduoduo.sensitive_api_impl.d.a<b> aVar = new com.xunmeng.pinduoduo.sensitive_api_impl.d.a<>("sensitive_api.third_sdk_packages_6540", b.class, new String(com.xunmeng.pinduoduo.basekit.commonutil.a.b("W3sibmFtZSI6IndlY2hhdCIsImxpc3QiOlsiY29tLnRlbmNlbnQubW0ub3BlbnNkayJdfSx7Im5hbWUiOiJhbGlwYXkiLCJsaXN0IjpbImNvbS5hbGlwYXkiLCJjb20udGEudXRkaWQyIiwiY29tLnV0LmRldmljZSIsIm9yZy5qc29uLmFsaXBheSJdfSx7Im5hbWUiOiJxcSIsImxpc3QiOlsiY29tLnRlbmNlbnQubW9iaWxlcXEub3BlbnBheSIsImNvbS50ZW5jZW50LnN0YXQiLCJjb20udGVuY2VudC5jb25uZWN0Il19LHsibmFtZSI6Im9wcG9fcHVzaCIsImxpc3QiOlsiY29tLmhleXRhcCIsImNvbS5tY3MuYWlkbCJdfSx7Im5hbWUiOiJ2aXZvX3B1c2giLCJsaXN0IjpbImNvbS52aXZvLnB1c2giLCJjb20udml2by52bXMiXX0seyJuYW1lIjoieGlhb21pX3B1c2giLCJsaXN0IjpbImNvbS54aWFvbWkuY2hhbm5lbC5jb21tb251dGlscy5sb2dnZXIiLCJjb20ueGlhb21pLmNsaWVudHJlcG9ydCIsImNvbS54aWFvbWkubWlwdXNoLnNkayIsImNvbS54aWFvbWkucHVzaCJdfSx7Im5hbWUiOiJtZWl6dV9wdXNoIiwibGlzdCI6WyJjb20ubWVpenUuY2xvdWQiXX0seyJuYW1lIjoiaHVhd2VpX3B1c2giLCJsaXN0IjpbImNvbS5odWF3ZWkuaGlhbmFseXRpY3MiLCJjb20uaHVhd2VpLmhtcyIsImNvbS5odWF3ZWkudXBkYXRlc2RrIiwiY29tLmh1YXdlaS5nYW1lYm94LnBsdWdpbiIsImNvbS5odWF3ZWkuaG1zLnN1cHBvcnQuYXBpIl19LHsibmFtZSI6Imhvbm9yX3B1c2giLCJsaXN0IjpbImNvbS5oaWhvbm9yLnB1c2giXX1d")));
        b = aVar;
        aVar.a(null);
    }

    public static String a(String str) {
        for (b bVar : b.b()) {
            Iterator V = l.V(bVar.b);
            while (V.hasNext()) {
                if (str.startsWith((String) V.next())) {
                    return bVar.f20584a;
                }
            }
        }
        return null;
    }
}
