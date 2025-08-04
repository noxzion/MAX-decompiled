package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class h50 {
    public static final h50 e = new h50(-1, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public h50(xu5 xu5Var) {
        this(xu5Var.C, xu5Var.B, xu5Var.D);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h50)) {
            return false;
        }
        h50 h50Var = (h50) obj;
        return this.a == h50Var.a && this.b == h50Var.b && this.c == h50Var.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioFormat[sampleRate=");
        sb.append(this.a);
        sb.append(", channelCount=");
        sb.append(this.b);
        sb.append(", encoding=");
        return hr1.h(sb, this.c, ']');
    }

    public h50(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = oze.L(i3) ? oze.D(i3, i2) : -1;
    }
}
