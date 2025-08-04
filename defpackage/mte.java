package defpackage;

/* loaded from: classes2.dex */
public final class mte {
    public final uq7 a;

    public mte(uq7 uq7Var) {
        this.a = uq7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mte) && hhd.f(this.a, ((mte) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "TypingState(typing=" + this.a + ")";
    }
}
