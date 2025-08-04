package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class j34 {
    public final String a;
    public final c34 b;
    public final Bundle c;
    public final int d;
    public final h34 e;
    public final i34 f;

    public j34(String str, c34 c34Var, Bundle bundle, int i, h34 h34Var, i34 i34Var) {
        this.a = str;
        this.b = c34Var;
        this.c = bundle;
        this.d = i;
        this.e = h34Var;
        this.f = i34Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j34)) {
            return false;
        }
        j34 j34Var = (j34) obj;
        return hhd.f(this.a, j34Var.a) && hhd.f(this.b, j34Var.b) && hhd.f(this.c, j34Var.c) && this.d == j34Var.d && hhd.f(this.e, j34Var.e) && hhd.f(this.f, j34Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + us8.h(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        String str = "DeepLinkBundle(bundle=" + this.c + ")";
        StringBuilder sb = new StringBuilder("DeepLinkScreen(name=");
        sb.append(this.a);
        sb.append(", route=");
        sb.append(this.b);
        sb.append(", deepLinkBundle=");
        sb.append(str);
        sb.append(", mode=");
        int i = this.d;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "ACTIVITY" : "FRAGMENT" : "DEFAULT");
        sb.append(", animations=");
        sb.append(this.e);
        sb.append(", screenFactory=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ j34(String str, c34 c34Var, Bundle bundle, int i, h34 h34Var, i34 i34Var, int i2) {
        this(str, c34Var, bundle, (i2 & 8) != 0 ? 1 : i, (i2 & 16) != 0 ? new h34() : h34Var, i34Var);
    }
}
