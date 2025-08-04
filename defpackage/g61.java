package defpackage;

/* loaded from: classes.dex */
public final class g61 implements i61 {
    public final m21 a;

    public g61(m21 m21Var) {
        this.a = m21Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g61) && hhd.f(this.a, ((g61) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CreateJoinLinkEvent(event=" + this.a + ")";
    }
}
