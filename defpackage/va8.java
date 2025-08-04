package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class va8 {
    public final Bundle a;
    public qb8 b;

    public va8(qb8 qb8Var, boolean z) {
        if (qb8Var == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        Bundle bundle = new Bundle();
        this.a = bundle;
        this.b = qb8Var;
        bundle.putBundle("selector", qb8Var.a);
        bundle.putBoolean("activeScan", z);
    }

    public final void a() {
        if (this.b == null) {
            Bundle bundle = this.a.getBundle("selector");
            qb8 qb8Var = null;
            if (bundle != null) {
                qb8Var = new qb8(null, bundle);
            } else {
                qb8 qb8Var2 = qb8.c;
            }
            this.b = qb8Var;
            if (qb8Var == null) {
                this.b = qb8.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof va8)) {
            return false;
        }
        va8 va8Var = (va8) obj;
        a();
        qb8 qb8Var = this.b;
        va8Var.a();
        return qb8Var.equals(va8Var.b) && b() == va8Var.b();
    }

    public final int hashCode() {
        a();
        return (b() ? 1 : 0) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoveryRequest{ selector=");
        a();
        sb.append(this.b);
        sb.append(", activeScan=");
        sb.append(b());
        sb.append(", isValid=");
        a();
        this.b.a();
        return hr1.j(sb, !r2.b.contains(null), " }");
    }
}
