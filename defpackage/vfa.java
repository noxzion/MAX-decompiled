package defpackage;

/* loaded from: classes2.dex */
public final class vfa extends t81 {
    public final mge b;
    public final int c;
    public final mge d;

    public vfa(int i, hge hgeVar) {
        super(8);
        this.b = hgeVar;
        this.c = i;
        this.d = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vfa)) {
            return false;
        }
        vfa vfaVar = (vfa) obj;
        return hhd.f(this.b, vfaVar.b) && this.c == vfaVar.c && hhd.f(this.d, vfaVar.d);
    }

    public final int hashCode() {
        int iD = c3d.d(this.c, this.b.hashCode() * 31, 31);
        mge mgeVar = this.d;
        return iD + (mgeVar == null ? 0 : mgeVar.hashCode());
    }

    public final String toString() {
        return "ShowSnackbar(text=" + this.b + ", icon=" + this.c + ", description=" + this.d + ")";
    }
}
