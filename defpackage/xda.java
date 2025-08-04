package defpackage;

/* loaded from: classes2.dex */
public final class xda implements dea {
    public final u16 a;

    public xda(u16 u16Var) {
        this.a = u16Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xda) && hhd.f(this.a, ((xda) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Done(onClick=" + this.a + ")";
    }
}
