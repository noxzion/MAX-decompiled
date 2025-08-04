package defpackage;

/* loaded from: classes2.dex */
public final class x5d extends t81 {
    public final mge b;

    public x5d(hge hgeVar) {
        super(12);
        this.b = hgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x5d) && hhd.f(this.b, ((x5d) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return me4.k(new StringBuilder("ShowSuccess(message="), this.b, ")");
    }
}
