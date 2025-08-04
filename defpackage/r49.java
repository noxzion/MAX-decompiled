package defpackage;

import java.util.Set;

/* loaded from: classes2.dex */
public final class r49 {
    public final String a;
    public final CharSequence b;
    public final dv3 c;
    public final Set d;

    public r49(String str, CharSequence charSequence, dv3 dv3Var, Set set) {
        this.a = str;
        this.b = charSequence;
        this.c = dv3Var;
        this.d = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r49)) {
            return false;
        }
        r49 r49Var = (r49) obj;
        return hhd.f(this.a, r49Var.a) && hhd.f(this.b, r49Var.b) && hhd.f(this.c, r49Var.c) && hhd.f(this.d, r49Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + c3d.d(this.c.a, me4.f(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "MiniFolder(id=" + this.a + ", name=" + ((Object) this.b) + ", counter=" + this.c + ", options=" + this.d + ")";
    }
}
