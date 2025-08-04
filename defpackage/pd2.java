package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class pd2 extends qd2 {
    public final rh8 b;
    public final mge c;
    public final mge d;
    public final List e;

    public pd2(rh8 rh8Var, mge mgeVar, mge mgeVar2, List list) {
        this.b = rh8Var;
        this.c = mgeVar;
        this.d = mgeVar2;
        this.e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pd2)) {
            return false;
        }
        pd2 pd2Var = (pd2) obj;
        return hhd.f(this.b, pd2Var.b) && hhd.f(this.c, pd2Var.c) && hhd.f(this.d, pd2Var.d) && hhd.f(this.e, pd2Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + c3d.e(c3d.e(this.b.hashCode() * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        return "ShowConfirmationBottomSheet(model=" + this.b + ", title=" + this.c + ", description=" + this.d + ", actions=" + this.e + ")";
    }
}
