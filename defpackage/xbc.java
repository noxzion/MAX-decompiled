package defpackage;

import java.io.Closeable;

/* loaded from: classes.dex */
public final class xbc implements Closeable {
    public final long A0;
    public final pd B0;
    public final be6 X;
    public final ye6 Y;
    public final f1c Z;
    public final lac a;
    public final vhb b;
    public final String c;
    public final int o;
    public final xbc w0;
    public final xbc x0;
    public final xbc y0;
    public final long z0;

    public xbc(lac lacVar, vhb vhbVar, String str, int i, be6 be6Var, ye6 ye6Var, f1c f1cVar, xbc xbcVar, xbc xbcVar2, xbc xbcVar3, long j, long j2, pd pdVar) {
        this.a = lacVar;
        this.b = vhbVar;
        this.c = str;
        this.o = i;
        this.X = be6Var;
        this.Y = ye6Var;
        this.Z = f1cVar;
        this.w0 = xbcVar;
        this.x0 = xbcVar2;
        this.y0 = xbcVar3;
        this.z0 = j;
        this.A0 = j2;
        this.B0 = pdVar;
    }

    public static String a(xbc xbcVar, String str) {
        String strA = xbcVar.Y.a(str);
        if (strA != null) {
            return strA;
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        f1c f1cVar = this.Z;
        if (f1cVar == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
        }
        f1cVar.close();
    }

    public final boolean m() {
        int i = this.o;
        return 200 <= i && 299 >= i;
    }

    public final wbc n() {
        wbc wbcVar = new wbc();
        wbcVar.a = this.a;
        wbcVar.b = this.b;
        wbcVar.c = this.o;
        wbcVar.d = this.c;
        wbcVar.e = this.X;
        wbcVar.f = this.Y.c();
        wbcVar.g = this.Z;
        wbcVar.h = this.w0;
        wbcVar.i = this.x0;
        wbcVar.j = this.y0;
        wbcVar.k = this.z0;
        wbcVar.l = this.A0;
        wbcVar.m = this.B0;
        return wbcVar;
    }

    public final String toString() {
        return "Response{protocol=" + this.b + ", code=" + this.o + ", message=" + this.c + ", url=" + this.a.b + '}';
    }
}
