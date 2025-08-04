package defpackage;

/* loaded from: classes2.dex */
public final class f3c implements g3c {
    public final z2c a;
    public final mge b;

    public f3c(z2c z2cVar, hge hgeVar) {
        this.a = z2cVar;
        this.b = hgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f3c)) {
            return false;
        }
        f3c f3cVar = (f3c) obj;
        return this.a == f3cVar.a && hhd.f(this.b, f3cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShowTooltip(recordControlType=" + this.a + ", textSource=" + this.b + ")";
    }
}
