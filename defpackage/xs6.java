package defpackage;

import java.math.BigInteger;
import org.msgpack.core.MessageIntegerOverflowException;

/* loaded from: classes2.dex */
public final class xs6 extends n1 implements ss6 {
    public final long a;

    public xs6(long j) {
        this.a = j;
    }

    @Override // defpackage.uze
    public final String a() {
        return Long.toString(this.a);
    }

    @Override // defpackage.bs9
    public final long b() {
        return this.a;
    }

    @Override // defpackage.ss6
    public final int d() {
        long j = this.a;
        if (-2147483648L > j || j > 2147483647L) {
            throw new MessageIntegerOverflowException(BigInteger.valueOf(j));
        }
        return (int) j;
    }

    @Override // defpackage.uze
    public final int e() {
        return 3;
    }

    @Override // defpackage.uze
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uze)) {
            return false;
        }
        n1 n1Var = (n1) ((uze) obj);
        if (n1Var.e() != 3) {
            return false;
        }
        ss6 ss6VarF = n1Var.f();
        return ss6VarF.j() && this.a == ss6VarF.b();
    }

    @Override // defpackage.n1, defpackage.uze
    public final ss6 f() {
        return this;
    }

    @Override // defpackage.bs9
    public final BigInteger h() {
        return BigInteger.valueOf(this.a);
    }

    public final int hashCode() {
        long j = this.a;
        return (-2147483648L > j || j > 2147483647L) ? (int) ((j >>> 32) ^ j) : (int) j;
    }

    @Override // defpackage.ss6
    public final long i() {
        return this.a;
    }

    @Override // defpackage.ss6
    public final boolean j() {
        return true;
    }

    @Override // defpackage.n1, defpackage.ot6
    /* renamed from: k */
    public final ss6 f() {
        return this;
    }

    public final String toString() {
        return Long.toString(this.a);
    }
}
