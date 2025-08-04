package defpackage;

/* loaded from: classes2.dex */
public final class mj1 {
    public final w2d a;
    public final q2d b;

    public mj1(w2d w2dVar, q2d q2dVar) {
        this.a = w2dVar;
        this.b = q2dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mj1)) {
            return false;
        }
        mj1 mj1Var = (mj1) obj;
        return hhd.f(this.a, mj1Var.a) && hhd.f(this.b, mj1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "UpdatedParams(roomId=" + this.a + ", room=" + this.b + ")";
    }
}
