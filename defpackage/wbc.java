package defpackage;

/* loaded from: classes.dex */
public final class wbc {
    public lac a;
    public vhb b;
    public String d;
    public be6 e;
    public f1c g;
    public xbc h;
    public xbc i;
    public xbc j;
    public long k;
    public long l;
    public pd m;
    public int c = -1;
    public xe6 f = new xe6(0);

    public static void b(xbc xbcVar, String str) {
        if (xbcVar != null) {
            if (xbcVar.Z != null) {
                throw new IllegalArgumentException(str.concat(".body != null").toString());
            }
            if (xbcVar.w0 != null) {
                throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
            }
            if (xbcVar.x0 != null) {
                throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
            }
            if (xbcVar.y0 != null) {
                throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
            }
        }
    }

    public final xbc a() {
        int i = this.c;
        if (!(i >= 0)) {
            throw new IllegalStateException(("code < 0: " + this.c).toString());
        }
        lac lacVar = this.a;
        if (lacVar == null) {
            throw new IllegalStateException("request == null".toString());
        }
        vhb vhbVar = this.b;
        if (vhbVar == null) {
            throw new IllegalStateException("protocol == null".toString());
        }
        String str = this.d;
        if (str != null) {
            return new xbc(lacVar, vhbVar, str, i, this.e, this.f.h(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }
        throw new IllegalStateException("message == null".toString());
    }
}
