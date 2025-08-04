package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class hj0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public hj0(String str, int i, int i2, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hj0)) {
            return false;
        }
        hj0 hj0Var = (hj0) obj;
        return this.c == hj0Var.c && this.d == hj0Var.d && am7.j(this.a, hj0Var.a) && am7.j(this.b, hj0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d)});
    }
}
