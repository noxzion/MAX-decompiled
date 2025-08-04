package defpackage;

/* loaded from: classes2.dex */
public final class w5d extends t81 {
    public final mge b;

    public w5d(hge hgeVar) {
        super(12);
        this.b = hgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w5d) && hhd.f(this.b, ((w5d) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return me4.k(new StringBuilder("ShowError(message="), this.b, ")");
    }
}
