package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class pd3 {
    public static final pd3 e;
    public static final pd3 f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        ky2 ky2Var = ky2.q;
        ky2 ky2Var2 = ky2.r;
        ky2 ky2Var3 = ky2.s;
        ky2 ky2Var4 = ky2.k;
        ky2 ky2Var5 = ky2.m;
        ky2 ky2Var6 = ky2.l;
        ky2 ky2Var7 = ky2.n;
        ky2 ky2Var8 = ky2.p;
        ky2 ky2Var9 = ky2.o;
        ky2[] ky2VarArr = {ky2Var, ky2Var2, ky2Var3, ky2Var4, ky2Var5, ky2Var6, ky2Var7, ky2Var8, ky2Var9, ky2.i, ky2.j, ky2.g, ky2.h, ky2.e, ky2.f, ky2.d};
        od3 od3Var = new od3(0);
        od3Var.b((ky2[]) Arrays.copyOf(new ky2[]{ky2Var, ky2Var2, ky2Var3, ky2Var4, ky2Var5, ky2Var6, ky2Var7, ky2Var8, ky2Var9}, 9));
        jle jleVar = jle.TLS_1_3;
        jle jleVar2 = jle.TLS_1_2;
        od3Var.e(jleVar, jleVar2);
        od3Var.d();
        od3Var.a();
        od3 od3Var2 = new od3(0);
        od3Var2.b((ky2[]) Arrays.copyOf(ky2VarArr, 16));
        od3Var2.e(jleVar, jleVar2);
        od3Var2.d();
        e = od3Var2.a();
        od3 od3Var3 = new od3(0);
        od3Var3.b((ky2[]) Arrays.copyOf(ky2VarArr, 16));
        od3Var3.e(jleVar, jleVar2, jle.TLS_1_1, jle.TLS_1_0);
        od3Var3.d();
        od3Var3.a();
        f = new pd3(false, false, null, null);
    }

    public pd3(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final List a() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(ky2.t.f(str));
        }
        return o23.s0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !nze.i(strArr, sSLSocket.getEnabledProtocols(), ng9.b)) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || nze.i(strArr2, sSLSocket.getEnabledCipherSuites(), ky2.b);
    }

    public final List c() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(a24.A(str));
        }
        return o23.s0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pd3)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        pd3 pd3Var = (pd3) obj;
        boolean z = pd3Var.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        return !z2 || (Arrays.equals(this.c, pd3Var.c) && Arrays.equals(this.d, pd3Var.d) && this.b == pd3Var.b);
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.b + ')';
    }
}
