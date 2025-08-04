package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class ded implements zw8 {
    public final List a;
    public final mge b;
    public final mge c;
    public final List d;

    public ded(List list, mge mgeVar, hge hgeVar, List list2) {
        this.a = list;
        this.b = mgeVar;
        this.c = hgeVar;
        this.d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ded)) {
            return false;
        }
        ded dedVar = (ded) obj;
        return hhd.f(this.a, dedVar.a) && hhd.f(this.b, dedVar.b) && hhd.f(this.c, dedVar.c) && hhd.f(this.d, dedVar.d);
    }

    public final int hashCode() {
        int iE = c3d.e(this.a.hashCode() * 31, 31, this.b);
        mge mgeVar = this.c;
        return this.d.hashCode() + ((iE + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31);
    }

    public final String toString() {
        return "ShowConfirmation(messageIds=" + this.a + ", title=" + this.b + ", description=" + this.c + ", buttons=" + this.d + ")";
    }
}
