package defpackage;

/* loaded from: classes.dex */
public final class jb implements kb {
    public final le1 a;

    public jb(le1 le1Var) {
        this.a = le1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jb) {
            return hhd.f(this.a, ((jb) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DisableScreenSharingForParticipant(id=" + this.a + ", isSuccess=true)";
    }
}
