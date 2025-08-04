package defpackage;

/* loaded from: classes.dex */
public final class wp0 {
    public final hy7 a;
    public final hy7 b;
    public final hy7 c;
    public final l31 d;

    public wp0(hy7 hy7Var, hy7 hy7Var2, hy7 hy7Var3, l31 l31Var) {
        this.a = hy7Var;
        this.b = hy7Var2;
        this.c = hy7Var3;
        this.d = l31Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wp0)) {
            return false;
        }
        wp0 wp0Var = (wp0) obj;
        return this.a == wp0Var.a && this.b == wp0Var.b && this.c == wp0Var.c && hhd.f(this.d, wp0Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "BottomPanelState(isMicrophoneEnabled=" + this.a + ", isVideoEnabled=" + this.b + ", isRaiseHandEnabled=" + this.c + ", dynamicType=" + this.d + ")";
    }
}
