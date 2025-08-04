package defpackage;

import android.net.Uri;
import java.util.Collections;

/* loaded from: classes.dex */
public final class j68 implements lt0 {
    public static final x48 Y;
    public final u58 X;
    public final String a;
    public final c68 b;
    public final y58 c;
    public final y78 o;

    static {
        r58 r58Var = new r58();
        po5 po5Var = ws6.b;
        e8c e8cVar = e8c.X;
        Collections.emptyList();
        e8c e8cVar2 = e8c.X;
        r58Var.b();
        y78 y78Var = y78.W0;
        Y = new x48(1);
    }

    public j68(String str, u58 u58Var, c68 c68Var, y58 y58Var, y78 y78Var) {
        this.a = str;
        this.b = c68Var;
        this.c = y58Var;
        this.o = y78Var;
        this.X = u58Var;
    }

    public static j68 a(Uri uri) {
        r58 r58Var = new r58();
        po5 po5Var = ws6.b;
        e8c e8cVar = e8c.X;
        return new j68("", new u58(r58Var), uri != null ? new c68(uri, null, Collections.emptyList(), e8c.X) : null, new y58(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), y78.W0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j68)) {
            return false;
        }
        j68 j68Var = (j68) obj;
        return mze.a(this.a, j68Var.a) && this.X.equals(j68Var.X) && mze.a(this.b, j68Var.b) && mze.a(this.c, j68Var.c) && mze.a(this.o, j68Var.o);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        c68 c68Var = this.b;
        return this.o.hashCode() + ((this.X.hashCode() + ((this.c.hashCode() + ((iHashCode + (c68Var != null ? c68Var.hashCode() : 0)) * 31)) * 31)) * 31);
    }
}
