package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class f31 {
    public final xm1 a;
    public final o3f b;

    public f31(xm1 xm1Var, o3f o3fVar) {
        this.a = xm1Var;
        this.b = o3fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f31.class != obj.getClass()) {
            return false;
        }
        f31 f31Var = (f31) obj;
        return this.a.equals(f31Var.a) && this.b.equals(f31Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        return "DisplayLayoutItem{videoTrackParticipantKey=" + this.a + ", layout=" + this.b + '}';
    }
}
