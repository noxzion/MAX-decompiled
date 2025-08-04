package defpackage;

import android.net.Uri;
import java.util.List;

/* loaded from: classes.dex */
public final class a68 {
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public final Uri a;
    public final String b;
    public final w58 c;
    public final p58 d;
    public final List e;
    public final String f;
    public final ws6 g;
    public final Object h;
    public final long i;

    static {
        int i = oze.a;
        j = Integer.toString(0, 36);
        k = Integer.toString(1, 36);
        l = Integer.toString(2, 36);
        m = Integer.toString(3, 36);
        n = Integer.toString(4, 36);
        o = Integer.toString(5, 36);
        p = Integer.toString(6, 36);
        q = Integer.toString(7, 36);
    }

    public a68(Uri uri, String str, w58 w58Var, p58 p58Var, List list, String str2, ws6 ws6Var, Object obj, long j2) {
        this.a = uri;
        this.b = c49.l(str);
        this.c = w58Var;
        this.d = p58Var;
        this.e = list;
        this.f = str2;
        this.g = ws6Var;
        ts6 ts6VarI = ws6.i();
        for (int i = 0; i < ws6Var.size(); i++) {
            ts6VarI.d(new f68(((h68) ws6Var.get(i)).a()));
        }
        ts6VarI.j();
        this.h = obj;
        this.i = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a68)) {
            return false;
        }
        a68 a68Var = (a68) obj;
        return this.a.equals(a68Var.a) && oze.a(this.b, a68Var.b) && oze.a(this.c, a68Var.c) && oze.a(this.d, a68Var.d) && this.e.equals(a68Var.e) && oze.a(this.f, a68Var.f) && this.g.equals(a68Var.g) && oze.a(this.h, a68Var.h) && Long.valueOf(this.i).equals(Long.valueOf(a68Var.i));
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        w58 w58Var = this.c;
        int iHashCode3 = (iHashCode2 + (w58Var == null ? 0 : w58Var.hashCode())) * 31;
        p58 p58Var = this.d;
        int iHashCode4 = (this.e.hashCode() + ((iHashCode3 + (p58Var == null ? 0 : p58Var.hashCode())) * 31)) * 31;
        String str2 = this.f;
        int iHashCode5 = (this.g.hashCode() + ((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        return (int) (((iHashCode5 + (this.h != null ? r2.hashCode() : 0)) * 31) + this.i);
    }
}
