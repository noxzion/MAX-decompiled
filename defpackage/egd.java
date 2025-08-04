package defpackage;

/* loaded from: classes2.dex */
public final class egd {
    public final ge1 a;
    public final String b;

    public egd(ge1 ge1Var, String str) {
        this.a = ge1Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof egd)) {
            return false;
        }
        egd egdVar = (egd) obj;
        return hhd.f(this.a, egdVar.a) && hhd.f(this.b, egdVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SignalingUrlSharingInfo(initiator=" + this.a + ", url=" + this.b + ")";
    }
}
