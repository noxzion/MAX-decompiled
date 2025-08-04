package defpackage;

/* loaded from: classes2.dex */
public final class l88 {
    public final k88 a;
    public final k88 b;
    public final k88 c;
    public final k88 d;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ l88() {
        k88 k88Var = k88.a;
        this(k88Var, k88Var, k88Var, k88Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l88)) {
            return false;
        }
        l88 l88Var = (l88) obj;
        return this.a == l88Var.a && this.b == l88Var.b && this.c == l88Var.c && this.d == l88Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MediaOptions(audioState=" + this.a + ", videoState=" + this.b + ", screenshareState=" + this.c + ", movieSharingState=" + this.d + ")";
    }

    public l88(k88 k88Var, k88 k88Var2, k88 k88Var3, k88 k88Var4) {
        this.a = k88Var;
        this.b = k88Var2;
        this.c = k88Var3;
        this.d = k88Var4;
    }
}
