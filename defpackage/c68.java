package defpackage;

import android.net.Uri;
import java.util.List;

/* loaded from: classes.dex */
public final class c68 {
    public final Uri a;
    public final List c;
    public final ws6 e;
    public final Object f;
    public final String b = null;
    public final String d = null;

    public c68(Uri uri, jjd jjdVar, List list, e8c e8cVar) {
        this.a = uri;
        this.c = list;
        this.e = e8cVar;
        ts6 ts6VarI = ws6.i();
        for (int i = 0; i < e8cVar.size(); i++) {
            ts6VarI.d(new e68(((e68) e8cVar.get(i)).a()));
        }
        ts6VarI.j();
        this.f = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c68)) {
            return false;
        }
        c68 c68Var = (c68) obj;
        if (this.a.equals(c68Var.a) && mze.a(this.b, c68Var.b)) {
            c68Var.getClass();
            if (mze.a(null, null) && mze.a(null, null) && this.c.equals(c68Var.c) && mze.a(this.d, c68Var.d) && this.e.equals(c68Var.e) && mze.a(this.f, c68Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (this.c.hashCode() + ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + 0) * 961)) * 31;
        String str2 = this.d;
        int iHashCode3 = (this.e.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        Object obj = this.f;
        return iHashCode3 + (obj != null ? obj.hashCode() : 0);
    }
}
