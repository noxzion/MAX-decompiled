package defpackage;

/* loaded from: classes2.dex */
public final class ih2 {
    public final int a;
    public final mge b;
    public final boolean c;

    public ih2(int i, fge fgeVar, boolean z) {
        this.a = i;
        this.b = fgeVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ih2)) {
            return false;
        }
        ih2 ih2Var = (ih2) obj;
        return this.a == ih2Var.a && hhd.f(this.b, ih2Var.b) && this.c == ih2Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + c3d.e(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatMembersInfo(titleRes=");
        sb.append(this.a);
        sb.append(", subtitle=");
        sb.append(this.b);
        sb.append(", isAdminWithPermission=");
        return hr1.j(sb, this.c, ")");
    }
}
