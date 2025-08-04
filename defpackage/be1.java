package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class be1 {
    public static final be1 g;
    public final List a;
    public final List b;
    public final List c;
    public final boolean d;
    public final CharSequence e;
    public final boolean f;

    static {
        hw4 hw4Var = hw4.a;
        g = new be1(hw4Var, hw4Var, hw4Var, true, "", false);
    }

    public be1(List list, List list2, List list3, boolean z, CharSequence charSequence, boolean z2) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = z;
        this.e = charSequence;
        this.f = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    public static be1 a(be1 be1Var, List list, lg7 lg7Var, List list2, boolean z, CharSequence charSequence, boolean z2, int i) {
        if ((i & 1) != 0) {
            list = be1Var.a;
        }
        List list3 = list;
        lg7 lg7Var2 = lg7Var;
        if ((i & 2) != 0) {
            lg7Var2 = be1Var.b;
        }
        lg7 lg7Var3 = lg7Var2;
        if ((i & 4) != 0) {
            list2 = be1Var.c;
        }
        List list4 = list2;
        if ((i & 8) != 0) {
            z = be1Var.d;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            charSequence = be1Var.e;
        }
        CharSequence charSequence2 = charSequence;
        if ((i & 32) != 0) {
            z2 = be1Var.f;
        }
        be1Var.getClass();
        return new be1(list3, lg7Var3, list4, z3, charSequence2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof be1)) {
            return false;
        }
        be1 be1Var = (be1) obj;
        return hhd.f(this.a, be1Var.a) && hhd.f(this.b, be1Var.b) && hhd.f(this.c, be1Var.c) && this.d == be1Var.d && hhd.f(this.e, be1Var.e) && this.f == be1Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + me4.f(this.e, th2.f(c3d.f(this.c, c3d.f(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d), 31);
    }

    public final String toString() {
        return "CallOpponentsState(opponents=" + this.a + ", buttons=" + this.b + ", contextMenuButtons=" + this.c + ", isMoreButtonEnabled=" + this.d + ", title=" + ((Object) this.e) + ", canOpenSettings=" + this.f + ")";
    }
}
