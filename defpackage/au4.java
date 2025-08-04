package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class au4 {
    public final List a;
    public final int b;

    public au4(int i, List list) {
        this.a = list;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || au4.class != obj.getClass()) {
            return false;
        }
        au4 au4Var = (au4) obj;
        if (this.b != au4Var.b) {
            return false;
        }
        return this.a.equals(au4Var.a);
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }
}
