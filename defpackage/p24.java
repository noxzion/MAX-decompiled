package defpackage;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class p24 {
    public final String a;
    public final vu5 b;
    public final vu5 c;
    public final int d;
    public final int e;

    public p24(String str, vu5 vu5Var, vu5 vu5Var2, int i, int i2) {
        swb.e(i == 0 || i2 == 0);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.a = str;
        vu5Var.getClass();
        this.b = vu5Var;
        vu5Var2.getClass();
        this.c = vu5Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p24.class != obj.getClass()) {
            return false;
        }
        p24 p24Var = (p24) obj;
        return this.d == p24Var.d && this.e == p24Var.e && this.a.equals(p24Var.a) && this.b.equals(p24Var.b) && this.c.equals(p24Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + me4.d((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
