package defpackage;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class y28 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public y28(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != y28.class) {
            return false;
        }
        y28 y28Var = (y28) obj;
        return TextUtils.equals(this.a, y28Var.a) && this.b == y28Var.b && this.c == y28Var.c;
    }

    public final int hashCode() {
        return ((me4.d(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
