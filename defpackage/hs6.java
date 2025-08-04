package defpackage;

import java.math.BigInteger;
import org.msgpack.core.MessageIntegerOverflowException;

/* loaded from: classes2.dex */
public final class hs6 extends n1 implements ss6 {
    public static final BigInteger X;
    public static final BigInteger b;
    public static final BigInteger c;
    public static final BigInteger o;
    public final BigInteger a;

    static {
        BigInteger.valueOf(-128L);
        BigInteger.valueOf(127L);
        BigInteger.valueOf(-32768L);
        BigInteger.valueOf(32767L);
        b = BigInteger.valueOf(-2147483648L);
        c = BigInteger.valueOf(2147483647L);
        o = BigInteger.valueOf(Long.MIN_VALUE);
        X = BigInteger.valueOf(Long.MAX_VALUE);
    }

    public hs6(BigInteger bigInteger) {
        this.a = bigInteger;
    }

    @Override // defpackage.uze
    public final String a() {
        return this.a.toString();
    }

    @Override // defpackage.bs9
    public final long b() {
        return this.a.longValue();
    }

    @Override // defpackage.ss6
    public final int d() {
        BigInteger bigInteger = b;
        BigInteger bigInteger2 = this.a;
        if (bigInteger2.compareTo(bigInteger) < 0 || bigInteger2.compareTo(c) > 0) {
            throw new MessageIntegerOverflowException(bigInteger2);
        }
        return bigInteger2.intValue();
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
        return this.a.equals(n1Var.f().h());
    }

    @Override // defpackage.n1, defpackage.uze
    public final ss6 f() {
        return this;
    }

    @Override // defpackage.bs9
    public final BigInteger h() {
        return this.a;
    }

    public final int hashCode() {
        long jLongValue;
        BigInteger bigInteger = b;
        BigInteger bigInteger2 = this.a;
        if (bigInteger.compareTo(bigInteger2) <= 0 && bigInteger2.compareTo(c) <= 0) {
            jLongValue = bigInteger2.longValue();
        } else {
            if (o.compareTo(bigInteger2) > 0 || bigInteger2.compareTo(X) > 0) {
                return bigInteger2.hashCode();
            }
            long jLongValue2 = bigInteger2.longValue();
            jLongValue = jLongValue2 ^ (jLongValue2 >>> 32);
        }
        return (int) jLongValue;
    }

    @Override // defpackage.ss6
    public final long i() {
        boolean zJ = j();
        BigInteger bigInteger = this.a;
        if (zJ) {
            return bigInteger.longValue();
        }
        throw new MessageIntegerOverflowException(bigInteger);
    }

    @Override // defpackage.ss6
    public final boolean j() {
        BigInteger bigInteger = o;
        BigInteger bigInteger2 = this.a;
        return bigInteger2.compareTo(bigInteger) >= 0 && bigInteger2.compareTo(X) <= 0;
    }

    @Override // defpackage.n1, defpackage.ot6
    /* renamed from: k */
    public final ss6 f() {
        return this;
    }

    public final String toString() {
        return this.a.toString();
    }
}
