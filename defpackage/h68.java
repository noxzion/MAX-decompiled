package defpackage;

import android.net.Uri;

/* loaded from: classes.dex */
public class h68 {
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public final Uri a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;

    static {
        int i2 = oze.a;
        h = Integer.toString(0, 36);
        i = Integer.toString(1, 36);
        j = Integer.toString(2, 36);
        k = Integer.toString(3, 36);
        l = Integer.toString(4, 36);
        m = Integer.toString(5, 36);
        n = Integer.toString(6, 36);
    }

    public h68(g68 g68Var) {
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
        if (!(obj instanceof h68)) {
            return false;
        }
        h68 h68Var = (h68) obj;
        return this.a.equals(h68Var.a) && oze.a(this.b, h68Var.b) && oze.a(this.c, h68Var.c) && this.d == h68Var.d && this.e == h68Var.e && oze.a(this.f, h68Var.f) && oze.a(this.g, h68Var.g);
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
