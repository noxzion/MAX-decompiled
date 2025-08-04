package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class uc6 implements wc6 {
    public final String a;
    public final mge b;
    public final List c;

    public uc6(String str, mge mgeVar, List list) {
        this.a = str;
        this.b = mgeVar;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uc6)) {
            return false;
        }
        uc6 uc6Var = (uc6) obj;
        return hhd.f(this.a, uc6Var.a) && hhd.f(this.b, uc6Var.b) && hhd.f(this.c, uc6Var.c);
    }

    public final int hashCode() {
        int iE = c3d.e(this.a.hashCode() * 31, 31, this.b);
        List list = this.c;
        return iE + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Content(conversationId=");
        sb.append(this.a);
        sb.append(", subtitle=");
        sb.append(this.b);
        sb.append(", avatarInfo=");
        return hr1.i(sb, this.c, ")");
    }
}
