package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class fd {
    public final long a;
    public final uje b;
    public final int c;
    public final re8 d;
    public final long e;
    public final uje f;
    public final int g;
    public final re8 h;
    public final long i;
    public final long j;

    public fd(long j, uje ujeVar, int i, re8 re8Var, long j2, uje ujeVar2, int i2, re8 re8Var2, long j3, long j4) {
        this.a = j;
        this.b = ujeVar;
        this.c = i;
        this.d = re8Var;
        this.e = j2;
        this.f = ujeVar2;
        this.g = i2;
        this.h = re8Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fd.class != obj.getClass()) {
            return false;
        }
        fd fdVar = (fd) obj;
        return this.a == fdVar.a && this.c == fdVar.c && this.e == fdVar.e && this.g == fdVar.g && this.i == fdVar.i && this.j == fdVar.j && am7.j(this.b, fdVar.b) && am7.j(this.d, fdVar.d) && am7.j(this.f, fdVar.f) && am7.j(this.h, fdVar.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j)});
    }
}
