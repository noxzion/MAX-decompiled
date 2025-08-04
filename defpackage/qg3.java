package defpackage;

/* loaded from: classes2.dex */
public final class qg3 implements ug3 {
    public final mge a;
    public final boolean b;

    public qg3(hge hgeVar, boolean z) {
        this.a = hgeVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qg3)) {
            return false;
        }
        qg3 qg3Var = (qg3) obj;
        return hhd.f(this.a, qg3Var.a) && this.b == qg3Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyUser(text=");
        sb.append(this.a);
        sb.append(", isError=");
        return hr1.j(sb, this.b, ")");
    }
}
