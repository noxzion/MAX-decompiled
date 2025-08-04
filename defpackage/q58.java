package defpackage;

import android.net.Uri;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class q58 {
    public String a;
    public Uri b;
    public String c;
    public r58 d;
    public q44 e;
    public List f;
    public String g;
    public ws6 h;
    public p58 i;
    public Object j;
    public long k;
    public z78 l;
    public x58 m;
    public d68 n;

    public final l68 a() {
        a68 a68Var;
        q44 q44Var = this.e;
        oyb.k(((Uri) q44Var.e) == null || ((UUID) q44Var.d) != null);
        Uri uri = this.b;
        if (uri != null) {
            q44 q44Var2 = this.e;
            a68Var = new a68(uri, this.c, ((UUID) q44Var2.d) != null ? q44Var2.a() : null, this.i, this.f, this.g, this.h, this.j, this.k);
        } else {
            a68Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        v58 v58VarC = this.d.c();
        z58 z58VarA = this.m.a();
        z78 z78Var = this.l;
        if (z78Var == null) {
            z78Var = z78.J;
        }
        return new l68(str2, v58VarC, a68Var, z58VarA, z78Var, this.n);
    }

    public final void b(t58 t58Var) {
        this.d = t58Var.a();
    }
}
