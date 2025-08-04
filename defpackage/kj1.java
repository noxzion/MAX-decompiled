package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class kj1 {
    public final ke1 a;
    public final w2d b;
    public final q2d c;

    public kj1(ke1 ke1Var, w2d w2dVar, q2d q2dVar) {
        this.a = ke1Var;
        this.b = w2dVar;
        this.c = q2dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kj1)) {
            return false;
        }
        kj1 kj1Var = (kj1) obj;
        return hhd.f(this.a, kj1Var.a) && hhd.f(this.b, kj1Var.b) && hhd.f(this.c, kj1Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Objects.hashCode(this.a.a) * 31)) * 31;
        q2d q2dVar = this.c;
        return iHashCode + (q2dVar == null ? 0 : q2dVar.hashCode());
    }

    public final String toString() {
        return "InvitedParams(me=" + this.a + ", roomId=" + this.b + ", room=" + this.c + ")";
    }
}
