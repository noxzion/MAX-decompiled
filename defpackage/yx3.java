package defpackage;

/* loaded from: classes.dex */
public final class yx3 {
    public final pjb a;
    public final boolean b;

    public yx3(pjb pjbVar, boolean z) {
        this.a = pjbVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yx3)) {
            return false;
        }
        yx3 yx3Var = (yx3) obj;
        return yx3Var.a.equals(this.a) && yx3Var.b == this.b;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.b).hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }
}
