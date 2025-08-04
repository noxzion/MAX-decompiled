package defpackage;

import android.net.Uri;

/* loaded from: classes.dex */
public final class e68 {
    public final Uri a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;

    public e68(g68 g68Var) {
        this.a = (Uri) g68Var.a;
        this.b = g68Var.b;
        this.c = (String) g68Var.c;
        this.d = g68Var.d;
        this.e = g68Var.e;
        this.f = (String) g68Var.f;
        this.g = (String) g68Var.g;
    }

    public final g68 a() {
        g68 g68Var = new g68();
        g68Var.a = this.a;
        g68Var.b = this.b;
        g68Var.c = this.c;
        g68Var.d = this.d;
        g68Var.e = this.e;
        g68Var.f = this.f;
        g68Var.g = this.g;
        return g68Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e68)) {
            return false;
        }
        e68 e68Var = (e68) obj;
        return this.a.equals(e68Var.a) && mze.a(this.b, e68Var.b) && mze.a(this.c, e68Var.c) && this.d == e68Var.d && this.e == e68Var.e && mze.a(this.f, e68Var.f) && mze.a(this.g, e68Var.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.d) * 31) + this.e) * 31;
        String str3 = this.f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }
}
