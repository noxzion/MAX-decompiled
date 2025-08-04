package defpackage;

/* loaded from: classes2.dex */
public abstract class jj0 implements u2f {
    public final long a;
    public final long b;
    public final boolean c;
    public final String d;
    public final long e;
    public final xx f;
    public final boolean g;
    public final int h;
    public final int i;

    public jj0(int i, int i2, long j, long j2, long j3, xx xxVar, String str, boolean z, boolean z2) {
        this.d = str;
        this.a = j;
        this.b = j2;
        this.c = z;
        this.e = j3;
        this.f = xxVar;
        this.g = z2;
        this.h = i;
        this.i = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        jj0 jj0Var = (jj0) obj;
        if (this.a != jj0Var.a || this.b != jj0Var.b || this.c != jj0Var.c || this.e != jj0Var.e || this.g != jj0Var.g || this.h != jj0Var.h || this.i != jj0Var.i) {
            return false;
        }
        String str = jj0Var.d;
        String str2 = this.d;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        xx xxVar = jj0Var.f;
        xx xxVar2 = this.f;
        return xxVar2 != null ? xxVar2.equals(xxVar) : xxVar == null;
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = ((((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.c ? 1 : 0)) * 31;
        String str = this.d;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        long j3 = this.e;
        int i2 = (iHashCode + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        xx xxVar = this.f;
        return ((((((i2 + (xxVar != null ? xxVar.hashCode() : 0)) * 31) + (this.g ? 1 : 0)) * 31) + this.h) * 31) + this.i;
    }

    @Override // defpackage.u2f
    public long k() {
        return this.a;
    }

    @Override // defpackage.u2f
    public long m() {
        return 0L;
    }
}
