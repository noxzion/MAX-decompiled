package defpackage;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class z28 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public z28(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != z28.class) {
            return false;
        }
        z28 z28Var = (z28) obj;
        return TextUtils.equals(this.a, z28Var.a) && this.b == z28Var.b && this.c == z28Var.c;
    }

    public final int hashCode() {
        return ((me4.d(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
