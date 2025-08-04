package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class mw8 {
    public final int a;
    public final int b;
    public final boolean c;

    public mw8(i22 i22Var, xm8 xm8Var, boolean z) {
        int iHashCode = xm8Var.b(i22Var).hashCode();
        List list = xm8Var.a.V0;
        int iHashCode2 = list != null ? list.hashCode() : 0;
        this.a = iHashCode;
        this.b = iHashCode2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mw8)) {
            return false;
        }
        mw8 mw8Var = (mw8) obj;
        return this.a == mw8Var.a && this.b == mw8Var.b && this.c == mw8Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + c3d.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Key(textHash=");
        sb.append(this.a);
        sb.append(", messageElementsHash=");
        sb.append(this.b);
        sb.append(", isChild=");
        return hr1.j(sb, this.c, ")");
    }
}
