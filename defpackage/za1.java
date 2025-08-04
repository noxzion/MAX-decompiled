package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class za1 {
    public static final za1 j = new za1(null, null, null, new wa1(new lge("")), new hge(j1a.k), new hge(j1a.f), p23.B(qa1.a, ra1.a, sa1.a), ta1.a, true);
    public final String a;
    public final ub0 b;
    public final CharSequence c;
    public final ya1 d;
    public final mge e;
    public final mge f;
    public final List g;
    public final ua1 h;
    public final boolean i;

    public za1(String str, ub0 ub0Var, CharSequence charSequence, ya1 ya1Var, mge mgeVar, mge mgeVar2, List list, ua1 ua1Var, boolean z) {
        this.a = str;
        this.b = ub0Var;
        this.c = charSequence;
        this.d = ya1Var;
        this.e = mgeVar;
        this.f = mgeVar2;
        this.g = list;
        this.h = ua1Var;
        this.i = z;
    }

    public static za1 a(za1 za1Var, ub0 ub0Var, String str, ya1 ya1Var, mge mgeVar, boolean z, int i) {
        String str2 = za1Var.a;
        ub0 ub0Var2 = (i & 2) != 0 ? za1Var.b : ub0Var;
        mge mgeVar2 = (i & 16) != 0 ? za1Var.e : mgeVar;
        mge mgeVar3 = za1Var.f;
        List list = za1Var.g;
        ua1 ua1Var = za1Var.h;
        boolean z2 = (i & 256) != 0 ? za1Var.i : z;
        za1Var.getClass();
        return new za1(str2, ub0Var2, str, ya1Var, mgeVar2, mgeVar3, list, ua1Var, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof za1)) {
            return false;
        }
        za1 za1Var = (za1) obj;
        return hhd.f(this.a, za1Var.a) && hhd.f(this.b, za1Var.b) && hhd.f(this.c, za1Var.c) && hhd.f(this.d, za1Var.d) && hhd.f(this.e, za1Var.e) && hhd.f(this.f, za1Var.f) && hhd.f(this.g, za1Var.g) && hhd.f(this.h, za1Var.h) && this.i == za1Var.i;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ub0 ub0Var = this.b;
        int iHashCode2 = (iHashCode + (ub0Var == null ? 0 : ub0Var.hashCode())) * 31;
        CharSequence charSequence = this.c;
        return Boolean.hashCode(this.i) + ((this.h.hashCode() + c3d.f(this.g, c3d.e(c3d.e((this.d.hashCode() + ((iHashCode2 + (charSequence != null ? charSequence.hashCode() : 0)) * 31)) * 31, 31, this.e), 31, this.f), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CallLinkInfo(icon=");
        sb.append(this.a);
        sb.append(", avatarAbbreviationModel=");
        sb.append(this.b);
        sb.append(", callLink=");
        sb.append((Object) this.c);
        sb.append(", linkInfo=");
        sb.append(this.d);
        sb.append(", title=");
        sb.append(this.e);
        sb.append(", description=");
        sb.append(this.f);
        sb.append(", action=");
        sb.append(this.g);
        sb.append(", button=");
        sb.append(this.h);
        sb.append(", isNew=");
        return hr1.j(sb, this.i, ")");
    }
}
