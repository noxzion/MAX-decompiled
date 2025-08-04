package defpackage;

/* loaded from: classes.dex */
public final class ja0 {
    public final s4b a;
    public final lr6 b;

    public ja0(s4b s4bVar, lr6 lr6Var) {
        if (s4bVar == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.a = s4bVar;
        this.b = lr6Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ja0)) {
            return false;
        }
        ja0 ja0Var = (ja0) obj;
        return this.a.equals(ja0Var.a) && this.b.equals(ja0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "InputPacket{processingRequest=" + this.a + ", imageProxy=" + this.b + "}";
    }
}
