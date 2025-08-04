package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class dn1 {
    public final long a;
    public final ge1 b;

    public dn1(ge1 ge1Var, long j) {
        this.a = j;
        this.b = ge1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dn1.class != obj.getClass()) {
            return false;
        }
        dn1 dn1Var = (dn1) obj;
        return this.a == dn1Var.a && Objects.equals(this.b, dn1Var.b);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b);
    }

    public final String toString() {
        return "WaitingParticipantId{addedTs=" + this.a + ", participantId=" + this.b + '}';
    }
}
