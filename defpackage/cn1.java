package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class cn1 {
    public final dn1 a;
    public final y41 b;

    public cn1(dn1 dn1Var, y41 y41Var) {
        this.a = dn1Var;
        this.b = y41Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cn1.class != obj.getClass()) {
            return false;
        }
        cn1 cn1Var = (cn1) obj;
        return this.a.equals(cn1Var.a) && Objects.equals(this.b, cn1Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        return "WaitingParticipant{waitingParticipantId=" + this.a + ", externalId=" + this.b + '}';
    }
}
