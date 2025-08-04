package defpackage;

/* loaded from: classes2.dex */
public final class mkb implements pkb {
    public final tk7 a;
    public final int b;

    public mkb(tk7 tk7Var, int i) {
        this.a = tk7Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mkb)) {
            return false;
        }
        mkb mkbVar = (mkb) obj;
        return hhd.f(this.a, mkbVar.a) && this.b == mkbVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OpenFullScreenMedia(localMedia=" + this.a + ", position=" + this.b + ")";
    }
}
