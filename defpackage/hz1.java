package defpackage;

/* loaded from: classes2.dex */
public final class hz1 extends iz1 {
    public final mge a;

    public hz1(hge hgeVar) {
        this.a = hgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hz1) && hhd.f(this.a, ((hz1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return me4.k(new StringBuilder("SomethingWentWrong(text="), this.a, ")");
    }
}
