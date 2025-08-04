package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class i46 extends n46 {
    public final String a;
    public final List b;
    public final e46 c;

    public i46(String str, String str2, List list) {
        e46 e46Var = new e46(str2);
        this.a = str;
        this.b = list;
        this.c = e46Var;
    }

    @Override // defpackage.n46
    public final String[] a(h46 h46Var) {
        return new String[]{this.a};
    }

    @Override // defpackage.n46
    public final String b() {
        return this.a;
    }

    @Override // defpackage.n46
    public final o3 c() {
        return this.c;
    }

    @Override // defpackage.n46
    public final List d() {
        return this.b;
    }

    @Override // defpackage.n46
    public final String e(h46 h46Var) {
        return h46Var.a + " AND " + h46Var.b() + " = ?";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i46)) {
            return false;
        }
        i46 i46Var = (i46) obj;
        return hhd.f(this.a, i46Var.a) && hhd.f(this.b, i46Var.b) && hhd.f(this.c, i46Var.c);
    }

    public final int hashCode() {
        return this.c.a.hashCode() + c3d.f(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Real(id=" + this.a + ", queryParams=" + this.b + ", name=" + this.c + ")";
    }
}
