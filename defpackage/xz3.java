package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpPost;

/* loaded from: classes.dex */
public final class xz3 {
    public static final /* synthetic */ int k = 0;
    public final Uri a;
    public final long b;
    public final int c;
    public final byte[] d;
    public final Map e;
    public final long f;
    public final long g;
    public final String h;
    public final int i;
    public final Object j;

    static {
        a55.a("goog.exo.datasource");
    }

    public xz3(Uri uri, long j, int i, byte[] bArr, Map map, long j2, long j3, String str, int i2, Object obj) {
        byte[] bArr2 = bArr;
        swb.e(j + j2 >= 0);
        swb.e(j2 >= 0);
        swb.e(j3 > 0 || j3 == -1);
        this.a = uri;
        this.b = j;
        this.c = i;
        this.d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.e = Collections.unmodifiableMap(new HashMap(map));
        this.f = j2;
        this.g = j3;
        this.h = str;
        this.i = i2;
        this.j = obj;
    }

    public final wz3 a() {
        wz3 wz3Var = new wz3(false, 0);
        wz3Var.b = this.a;
        wz3Var.c = this.b;
        wz3Var.d = this.c;
        wz3Var.e = this.d;
        wz3Var.f = this.e;
        wz3Var.g = this.f;
        wz3Var.h = this.g;
        wz3Var.i = this.h;
        wz3Var.j = this.i;
        wz3Var.k = this.j;
        return wz3Var;
    }

    public final xz3 b(long j) {
        long j2 = this.g;
        return c(j, j2 != -1 ? j2 - j : -1L);
    }

    public final xz3 c(long j, long j2) {
        if (j == 0 && this.g == j2) {
            return this;
        }
        return new xz3(this.a, this.b, this.c, this.d, this.e, this.f + j, j2, this.h, this.i, this.j);
    }

    public final String toString() {
        String str;
        int i = this.c;
        if (i == 1) {
            str = HttpGet.METHOD_NAME;
        } else if (i == 2) {
            str = HttpPost.METHOD_NAME;
        } else {
            if (i != 3) {
                throw new IllegalStateException();
            }
            str = HttpHead.METHOD_NAME;
        }
        String strValueOf = String.valueOf(this.a);
        int length = strValueOf.length() + str.length() + 70;
        String str2 = this.h;
        StringBuilder sb = new StringBuilder(me4.e(length, str2));
        sb.append("DataSpec[");
        sb.append(str);
        sb.append(" ");
        sb.append(strValueOf);
        sb.append(", ");
        sb.append(this.f);
        sb.append(", ");
        sb.append(this.g);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        return wn6.j(sb, this.i, "]");
    }
}
