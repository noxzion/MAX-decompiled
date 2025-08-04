package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class ced extends jk3 {
    public final long a;
    public final mge b;
    public final mge c;
    public final List d;

    public ced(long j, mge mgeVar, hge hgeVar, List list) {
        this.a = j;
        this.b = mgeVar;
        this.c = hgeVar;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ced)) {
            return false;
        }
        ced cedVar = (ced) obj;
        return this.a == cedVar.a && hhd.f(this.b, cedVar.b) && hhd.f(this.c, cedVar.c) && hhd.f(this.d, cedVar.d);
    }

    public final int hashCode() {
        int iE = c3d.e(Long.hashCode(this.a) * 31, 31, this.b);
        mge mgeVar = this.c;
        return this.d.hashCode() + ((iE + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31);
    }

    public final String toString() {
        return "ShowConfirmation(contactServerId=" + this.a + ", title=" + this.b + ", description=" + this.c + ", buttons=" + this.d + ")";
    }
}
