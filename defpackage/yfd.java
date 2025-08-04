package defpackage;

/* loaded from: classes2.dex */
public final class yfd {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public yfd(xfd xfdVar) {
        this.a = xfdVar.a;
        this.b = xfdVar.b;
        this.c = xfdVar.c;
        this.e = xfdVar.e;
        this.d = xfdVar.d;
        this.f = xfdVar.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yfd.class != obj.getClass()) {
            return false;
        }
        yfd yfdVar = (yfd) obj;
        return this.a == yfdVar.a && this.b == yfdVar.b && this.c == yfdVar.c && this.d == yfdVar.d && this.f == yfdVar.f && this.e == yfdVar.e;
    }

    public final int hashCode() {
        return ((((((((((this.a ? 1 : 0) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0);
    }
}
