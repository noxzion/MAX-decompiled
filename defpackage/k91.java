package defpackage;

/* loaded from: classes.dex */
public final class k91 extends r91 {
    public final mc0 a;

    public k91(mc0 mc0Var) {
        this.a = mc0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k91) && hhd.f(this.a, ((k91) obj).a);
    }

    public final int hashCode() {
        mc0 mc0Var = this.a;
        if (mc0Var == null) {
            return 0;
        }
        return mc0Var.hashCode();
    }

    public final String toString() {
        return "Avatar(avatarInfo=" + this.a + ")";
    }
}
