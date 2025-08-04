package defpackage;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.http.HttpHost;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.cookie.ClientCookie;

/* loaded from: classes.dex */
public abstract class ok6 {
    public static final re6[] a;
    public static final Map b;

    static {
        re6 re6Var = new re6(re6.i, "");
        uu0 uu0Var = re6.f;
        re6 re6Var2 = new re6(uu0Var, HttpGet.METHOD_NAME);
        re6 re6Var3 = new re6(uu0Var, HttpPost.METHOD_NAME);
        uu0 uu0Var2 = re6.g;
        re6 re6Var4 = new re6(uu0Var2, "/");
        re6 re6Var5 = new re6(uu0Var2, "/index.html");
        uu0 uu0Var3 = re6.h;
        re6 re6Var6 = new re6(uu0Var3, HttpHost.DEFAULT_SCHEME_NAME);
        re6 re6Var7 = new re6(uu0Var3, "https");
        uu0 uu0Var4 = re6.e;
        re6[] re6VarArr = {re6Var, re6Var2, re6Var3, re6Var4, re6Var5, re6Var6, re6Var7, new re6(uu0Var4, "200"), new re6(uu0Var4, "204"), new re6(uu0Var4, "206"), new re6(uu0Var4, "304"), new re6(uu0Var4, "400"), new re6(uu0Var4, "404"), new re6(uu0Var4, "500"), new re6("accept-charset", ""), new re6("accept-encoding", "gzip, deflate"), new re6("accept-language", ""), new re6("accept-ranges", ""), new re6("accept", ""), new re6("access-control-allow-origin", ""), new re6("age", ""), new re6("allow", ""), new re6("authorization", ""), new re6("cache-control", ""), new re6("content-disposition", ""), new re6("content-encoding", ""), new re6("content-language", ""), new re6("content-length", ""), new re6("content-location", ""), new re6("content-range", ""), new re6("content-type", ""), new re6("cookie", ""), new re6("date", ""), new re6("etag", ""), new re6("expect", ""), new re6(ClientCookie.EXPIRES_ATTR, ""), new re6("from", ""), new re6("host", ""), new re6("if-match", ""), new re6("if-modified-since", ""), new re6("if-none-match", ""), new re6("if-range", ""), new re6("if-unmodified-since", ""), new re6("last-modified", ""), new re6("link", ""), new re6("location", ""), new re6("max-forwards", ""), new re6("proxy-authenticate", ""), new re6("proxy-authorization", ""), new re6("range", ""), new re6("referer", ""), new re6("refresh", ""), new re6("retry-after", ""), new re6("server", ""), new re6("set-cookie", ""), new re6("strict-transport-security", ""), new re6("transfer-encoding", ""), new re6("user-agent", ""), new re6("vary", ""), new re6("via", ""), new re6("www-authenticate", "")};
        a = re6VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(re6VarArr[i].b)) {
                linkedHashMap.put(re6VarArr[i].b, Integer.valueOf(i));
            }
        }
        b = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void a(uu0 uu0Var) throws IOException {
        int iC = uu0Var.c();
        for (int i = 0; i < iC; i++) {
            byte b2 = (byte) 65;
            byte b3 = (byte) 90;
            byte bF = uu0Var.f(i);
            if (b2 <= bF && b3 >= bF) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(uu0Var.j()));
            }
        }
    }
}
