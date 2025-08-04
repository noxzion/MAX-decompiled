package defpackage;

/* loaded from: classes2.dex */
public final class wda implements bea, dea {
    public final u16 a;

    public wda(u16 u16Var) {
        this.a = u16Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wda) && hhd.f(this.a, ((wda) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Close(onClick=" + this.a + ")";
    }
}
