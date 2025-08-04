package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class nv6 implements o3e {
    public final List a;
    public final boolean b;

    public nv6(List list, boolean z) {
        ez3.k("List of suppliers is empty!", !list.isEmpty());
        this.a = list;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nv6) {
            return at7.o(this.a, ((nv6) obj).a);
        }
        return false;
    }

    @Override // defpackage.o3e
    public final Object get() {
        return new mv6(this);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        jg8 jg8VarX = at7.X(this);
        jg8VarX.h(this.a, "list");
        return jg8VarX.toString();
    }
}
