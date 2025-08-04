package defpackage;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class q24 {
    public final String a;
    public final xu5 b;
    public final xu5 c;
    public final int d;
    public final int e;

    public q24(String str, xu5 xu5Var, xu5 xu5Var2, int i, int i2) {
        oyb.d(i == 0 || i2 == 0);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.a = str;
        xu5Var.getClass();
        this.b = xu5Var;
        xu5Var2.getClass();
        this.c = xu5Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q24.class != obj.getClass()) {
            return false;
        }
        q24 q24Var = (q24) obj;
        return this.d == q24Var.d && this.e == q24Var.e && this.a.equals(q24Var.a) && this.b.equals(q24Var.b) && this.c.equals(q24Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + me4.d((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
