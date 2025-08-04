package defpackage;

/* loaded from: classes2.dex */
public final class r53 {
    public final q53 a;

    public r53(q53 q53Var) {
        this.a = q53Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r53) && hhd.f(this.a, ((r53) obj).a);
    }

    public final int hashCode() {
        return Integer.hashCode(this.a.a);
    }

    public final String toString() {
        return "CommonStatesBackgroundActiveColors(action=" + this.a + ")";
    }
}
