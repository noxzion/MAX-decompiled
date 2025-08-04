package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class zeb extends cfb {
    public final long a;
    public final List b;
    public final int c;

    public zeb(long j, lg7 lg7Var, int i) {
        this.a = j;
        this.b = lg7Var;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zeb)) {
            return false;
        }
        zeb zebVar = (zeb) obj;
        return this.a == zebVar.a && hhd.f(this.b, zebVar.b) && this.c == zebVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + c3d.f(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "ShowParticipantActionsMenu(id=" + this.a + ", actions=" + this.b + ", position=" + this.c + ")";
    }
}
