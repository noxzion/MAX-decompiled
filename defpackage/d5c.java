package defpackage;

/* loaded from: classes.dex */
public final class d5c {
    public final long a;
    public final mge b;
    public final u0a c;

    public d5c(long j, hge hgeVar, u0a u0aVar) {
        this.a = j;
        this.b = hgeVar;
        this.c = u0aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d5c)) {
            return false;
        }
        d5c d5cVar = (d5c) obj;
        return this.a == d5cVar.a && hhd.f(this.b, d5cVar.b) && this.c == d5cVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + c3d.e(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "ButtonState(id=" + this.a + ", textSource=" + this.b + ", mode=" + this.c + ")";
    }
}
