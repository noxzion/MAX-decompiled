package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class xm1 {
    public final w8f a;
    public final ge1 b;
    public final w69 c;

    public xm1(it4 it4Var) {
        this.a = (w8f) it4Var.b;
        this.b = (ge1) it4Var.a;
        this.c = (w69) it4Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xm1.class != obj.getClass()) {
            return false;
        }
        xm1 xm1Var = (xm1) obj;
        return this.a == xm1Var.a && this.b.equals(xm1Var.b) && Objects.equals(this.c, xm1Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }

    public final String toString() {
        return "CallVideoTrackParticipantKey{" + this.b + ", type=" + this.a + ", mid=" + this.c + "}";
    }
}
