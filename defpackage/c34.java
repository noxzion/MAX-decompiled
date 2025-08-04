package defpackage;

import android.net.Uri;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class c34 {
    public final Uri a;
    public final int b;
    public final Set c;
    public final boolean d;
    public final Set e;

    public c34(Uri uri, int i, LinkedHashSet linkedHashSet, boolean z, Set set) {
        this.a = uri;
        this.b = i;
        this.c = linkedHashSet;
        this.d = z;
        this.e = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c34)) {
            return false;
        }
        c34 c34Var = (c34) obj;
        return hhd.f(this.a, c34Var.a) && this.b == c34Var.b && hhd.f(this.c, c34Var.c) && this.d == c34Var.d && hhd.f(this.e, c34Var.e);
    }

    public final int hashCode() {
        int iF = th2.f((this.c.hashCode() + us8.h(this.b, this.a.hashCode() * 31, 31)) * 31, 31, this.d);
        Set set = this.e;
        return iF + (set == null ? 0 : set.hashCode());
    }

    public final String toString() {
        StringBuilder sbM = hr1.m("DeepLinkRoute(deepLinkUri=", this.a.toString(), ", constraint=");
        int i = this.b;
        sbM.append(i != 1 ? i != 2 ? "null" : "LOGGED_IN" : "NOT_LOGGED_IN");
        sbM.append(", requiredParams=");
        sbM.append(this.c);
        sbM.append(", supportRoot=");
        sbM.append(this.d);
        sbM.append(", bundleRequiredParams=");
        sbM.append(this.e);
        sbM.append(")");
        return sbM.toString();
    }
}
