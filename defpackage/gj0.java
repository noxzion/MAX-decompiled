package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class gj0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public gj0(String str, int i, int i2, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gj0)) {
            return false;
        }
        gj0 gj0Var = (gj0) obj;
        return this.c == gj0Var.c && this.d == gj0Var.d && am7.j(this.a, gj0Var.a) && am7.j(this.b, gj0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d)});
    }
}
