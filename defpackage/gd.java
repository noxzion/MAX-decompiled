package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class gd {
    public final long a;
    public final vje b;
    public final int c;
    public final se8 d;
    public final long e;
    public final vje f;
    public final int g;
    public final se8 h;
    public final long i;
    public final long j;

    public gd(long j, vje vjeVar, int i, se8 se8Var, long j2, vje vjeVar2, int i2, se8 se8Var2, long j3, long j4) {
        this.a = j;
        this.b = vjeVar;
        this.c = i;
        this.d = se8Var;
        this.e = j2;
        this.f = vjeVar2;
        this.g = i2;
        this.h = se8Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gd.class != obj.getClass()) {
            return false;
        }
        gd gdVar = (gd) obj;
        return this.a == gdVar.a && this.c == gdVar.c && this.e == gdVar.e && this.g == gdVar.g && this.i == gdVar.i && this.j == gdVar.j && am7.j(this.b, gdVar.b) && am7.j(this.d, gdVar.d) && am7.j(this.f, gdVar.f) && am7.j(this.h, gdVar.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j)});
    }
}
