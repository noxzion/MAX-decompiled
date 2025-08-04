package defpackage;

/* loaded from: classes2.dex */
public final class rr4 implements es4 {
    public final String a;
    public final long b;
    public final CharSequence c;
    public final String d;
    public final r33 e;
    public final String f;
    public final int g;

    public rr4(String str, long j, CharSequence charSequence, String str2, r33 r33Var, String str3, int i) {
        this.a = str;
        this.b = j;
        this.c = charSequence;
        this.d = str2;
        this.e = r33Var;
        this.f = str3;
        this.g = i;
    }

    public static rr4 c(rr4 rr4Var, String str, r33 r33Var, String str2, int i) {
        if ((i & 8) != 0) {
            str = rr4Var.d;
        }
        String str3 = str;
        if ((i & 16) != 0) {
            r33Var = rr4Var.e;
        }
        r33 r33Var2 = r33Var;
        if ((i & 32) != 0) {
            str2 = rr4Var.f;
        }
        return new rr4(rr4Var.a, rr4Var.b, rr4Var.c, str3, r33Var2, str2, rr4Var.g);
    }

    @Override // defpackage.es4
    public final boolean a(es4 es4Var) {
        if (es4Var == null || !(es4Var instanceof rr4)) {
            return false;
        }
        rr4 rr4Var = (rr4) es4Var;
        return (hhd.f(this.d, rr4Var.d) && hhd.f(this.f, rr4Var.f) && this.g == rr4Var.g) ? false : true;
    }

    @Override // defpackage.es4
    public final boolean b(es4 es4Var) {
        if (es4Var == null || !(es4Var instanceof rr4)) {
            return false;
        }
        return this.g != ((rr4) es4Var).g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rr4)) {
            return false;
        }
        rr4 rr4Var = (rr4) obj;
        return hhd.f(this.a, rr4Var.a) && this.b == rr4Var.b && hhd.f(this.c, rr4Var.c) && hhd.f(this.d, rr4Var.d) && hhd.f(this.e, rr4Var.e) && hhd.f(this.f, rr4Var.f) && this.g == rr4Var.g;
    }

    public final int hashCode() {
        String str = this.a;
        int iF = me4.f(this.c, sxe.m((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31);
        String str2 = this.d;
        int iHashCode = (iF + (str2 == null ? 0 : str2.hashCode())) * 31;
        r33 r33Var = this.e;
        int iHashCode2 = (iHashCode + (r33Var == null ? 0 : r33Var.a.hashCode())) * 31;
        String str3 = this.f;
        return hr1.t(this.g) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EditChatProfileUiModel(avatarUrl=");
        sb.append(this.a);
        sb.append(", avatarSourceId=");
        sb.append(this.b);
        sb.append(", abbreviation=");
        sb.append((Object) this.c);
        sb.append(", title=");
        sb.append(this.d);
        sb.append(", titleError=");
        sb.append(this.e);
        sb.append(", description=");
        sb.append(this.f);
        sb.append(", chatType=");
        int i = this.g;
        sb.append(i != 1 ? i != 2 ? "null" : "PRIVATE" : "PUBLIC");
        sb.append(")");
        return sb.toString();
    }
}
