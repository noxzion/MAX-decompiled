package defpackage;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.exc.InputCoercionException;
import com.fasterxml.jackson.core.io.JsonEOFException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class jja extends i67 {
    public static final byte[] N0 = new byte[0];
    public static final BigInteger O0;
    public static final BigInteger P0;
    public static final BigInteger Q0;
    public static final BigInteger R0;
    public static final BigDecimal S0;
    public static final BigDecimal T0;
    public static final BigDecimal U0;
    public static final BigDecimal V0;
    public k67 A0;
    public q67 B0;
    public final bfe C0;
    public char[] D0;
    public boolean E0;
    public int F0;
    public int G0;
    public long H0;
    public double I0;
    public BigInteger J0;
    public BigDecimal K0;
    public boolean L0;
    public int M0;
    public int X;
    public int Y;
    public long Z;
    public q67 b;
    public final tn6 c;
    public boolean o;
    public int w0;
    public int x0;
    public int y0;
    public int z0;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(-2147483648L);
        O0 = bigIntegerValueOf;
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(2147483647L);
        P0 = bigIntegerValueOf2;
        BigInteger bigIntegerValueOf3 = BigInteger.valueOf(Long.MIN_VALUE);
        Q0 = bigIntegerValueOf3;
        BigInteger bigIntegerValueOf4 = BigInteger.valueOf(Long.MAX_VALUE);
        R0 = bigIntegerValueOf4;
        S0 = new BigDecimal(bigIntegerValueOf3);
        T0 = new BigDecimal(bigIntegerValueOf4);
        U0 = new BigDecimal(bigIntegerValueOf);
        V0 = new BigDecimal(bigIntegerValueOf2);
    }

    public jja(tn6 tn6Var, int i) {
        this.a = i;
        this.w0 = 1;
        this.y0 = 1;
        this.F0 = 0;
        this.c = tn6Var;
        this.C0 = new bfe(tn6Var.d);
        this.A0 = new k67(null, g67.STRICT_DUPLICATE_DETECTION.a(i) ? new nxc(this) : null, 0, 1, 0);
    }

    public static String A0(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith("-")) {
            length--;
        }
        return String.format("[Integer with %d digits]", Integer.valueOf(length));
    }

    public static String B0(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith("-")) {
            length--;
        }
        return String.format("[number with %d characters]", Integer.valueOf(length));
    }

    public static int[] N0(int i, int[] iArr) {
        return iArr == null ? new int[i] : Arrays.copyOf(iArr, iArr.length + i);
    }

    public static final String w0(int i) {
        char c = (char) i;
        if (Character.isISOControl(c)) {
            return rf0.f(i, "(CTRL-CHAR, code ", ")");
        }
        if (i <= 255) {
            return "'" + c + "' (code " + i + ")";
        }
        return "'" + c + "' (code " + i + " / 0x" + Integer.toHexString(i) + ")";
    }

    public final void C0(int i) throws JsonParseException, InputCoercionException {
        long jC;
        long jC2;
        char[] cArr;
        if (this.o) {
            E0("Internal error: _parseNumericValue called when parser instance closed");
            throw null;
        }
        q67 q67Var = this.b;
        q67 q67Var2 = q67.VALUE_NUMBER_INT;
        bfe bfeVar = this.C0;
        if (q67Var != q67Var2) {
            if (q67Var != q67.VALUE_NUMBER_FLOAT) {
                throw new JsonParseException(this, "Current token (" + q67Var + ") not numeric, can not use numeric value accessors");
            }
            try {
                if (i == 16) {
                    this.K0 = bfeVar.e();
                    this.F0 = 16;
                    return;
                } else {
                    String strG = bfeVar.g();
                    String str = yr9.a;
                    this.I0 = "2.2250738585072012e-308".equals(strG) ? Double.MIN_VALUE : Double.parseDouble(strG);
                    this.F0 = 8;
                    return;
                }
            } catch (NumberFormatException e) {
                throw new JsonParseException("Malformed numeric value (" + B0(bfeVar.g()) + ")", o(), e);
            }
        }
        int i2 = this.M0;
        if (i2 <= 9) {
            this.G0 = bfeVar.f(this.L0);
            this.F0 = 1;
            return;
        }
        if (i2 <= 18) {
            boolean z = this.L0;
            int i3 = bfeVar.d;
            if (i3 < 0 || (cArr = (char[]) bfeVar.i) == null) {
                if (z) {
                    jC2 = yr9.c((char[]) bfeVar.j, 1, bfeVar.g - 1);
                    jC = -jC2;
                } else {
                    jC = yr9.c((char[]) bfeVar.j, 0, bfeVar.g);
                }
            } else if (z) {
                jC2 = yr9.c(cArr, i3 + 1, bfeVar.e - 1);
                jC = -jC2;
            } else {
                jC = yr9.c(cArr, i3, bfeVar.e);
            }
            if (i2 == 10) {
                if (this.L0) {
                    if (jC >= -2147483648L) {
                        this.G0 = (int) jC;
                        this.F0 = 1;
                        return;
                    }
                } else if (jC <= 2147483647L) {
                    this.G0 = (int) jC;
                    this.F0 = 1;
                    return;
                }
            }
            this.H0 = jC;
            this.F0 = 2;
            return;
        }
        String strG2 = bfeVar.g();
        try {
            int i4 = this.M0;
            char[] cArrM = bfeVar.m();
            int i5 = bfeVar.d;
            if (i5 < 0) {
                i5 = 0;
            }
            boolean z2 = this.L0;
            if (z2) {
                i5++;
            }
            String str2 = z2 ? yr9.a : yr9.b;
            int length = str2.length();
            if (i4 >= length) {
                if (i4 <= length) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length) {
                            break;
                        }
                        int iCharAt = cArrM[i5 + i6] - str2.charAt(i6);
                        if (iCharAt == 0) {
                            i6++;
                        } else if (iCharAt < 0) {
                        }
                    }
                }
                if (i != 1 && i != 2) {
                    if (i != 8 && i != 32) {
                        this.J0 = new BigInteger(strG2);
                        this.F0 = 4;
                        return;
                    }
                    String str3 = yr9.a;
                    this.I0 = "2.2250738585072012e-308".equals(strG2) ? Double.MIN_VALUE : Double.parseDouble(strG2);
                    this.F0 = 8;
                    return;
                }
                if (i == 1) {
                    throw new InputCoercionException(this, String.format("Numeric value (%s) out of range of int (%d - %s)", A0(strG2), Integer.MIN_VALUE, Integer.MAX_VALUE));
                }
                O0(strG2);
                throw null;
            }
            this.H0 = Long.parseLong(strG2);
            this.F0 = 2;
        } catch (NumberFormatException e2) {
            throw new JsonParseException("Malformed numeric value (" + B0(strG2) + ")", o(), e2);
        }
    }

    public void D0() {
        char[] cArr;
        bfe bfeVar = this.C0;
        bfeVar.d = -1;
        bfeVar.g = 0;
        bfeVar.e = 0;
        bfeVar.i = null;
        bfeVar.k = null;
        if (bfeVar.b) {
            bfeVar.c();
        }
        hs0 hs0Var = (hs0) bfeVar.h;
        if (hs0Var != null && (cArr = (char[]) bfeVar.j) != null) {
            bfeVar.j = null;
            hs0Var.b.set(2, cArr);
        }
        char[] cArr2 = this.D0;
        if (cArr2 != null) {
            this.D0 = null;
            tn6 tn6Var = this.c;
            char[] cArr3 = tn6Var.h;
            if (cArr2 != cArr3 && cArr2.length < cArr3.length) {
                throw new IllegalArgumentException("Trying to release buffer smaller than original");
            }
            tn6Var.h = null;
            tn6Var.d.b.set(3, cArr2);
        }
    }

    public final void E0(String str) throws JsonParseException {
        throw new JsonParseException(this, str);
    }

    public final void F0(String str) throws JsonEOFException {
        throw new JsonEOFException(this, rf0.h("Unexpected end-of-input", str));
    }

    public final void G0(q67 q67Var) throws JsonEOFException {
        F0(q67Var != q67.VALUE_STRING ? (q67Var == q67.VALUE_NUMBER_INT || q67Var == q67.VALUE_NUMBER_FLOAT) ? " in a Number value" : " in a value" : " in a String value");
        throw null;
    }

    public final void H0(char c, int i) throws JsonParseException {
        k67 k67Var = this.A0;
        E0(String.format("Unexpected close marker '%s': expected '%c' (for %s starting at %s)", Character.valueOf((char) i), Character.valueOf(c), k67Var.e(), new e67(k67Var.g, k67Var.h, -1L, -1L, x0())));
        throw null;
    }

    public final void I0(int i, String str) throws JsonParseException {
        if (i < 0) {
            F0(" in " + this.b);
            throw null;
        }
        String strI = wn6.i("Unexpected character (", w0(i), ")");
        if (str != null) {
            strI = me4.i(strI, ": ", str);
        }
        E0(strI);
        throw null;
    }

    public final void J0(int i) throws JsonParseException {
        E0("Illegal character (" + w0((char) i) + "): only regular white space (\\r, \\n, \\t) is allowed between tokens");
        throw null;
    }

    public final void K0(int i, String str) throws JsonParseException {
        if (!g67.ALLOW_UNQUOTED_CONTROL_CHARS.a(this.a) || i > 32) {
            E0("Illegal unquoted character (" + w0((char) i) + "): has to be escaped using backslash to be included in " + str);
            throw null;
        }
    }

    public final String L0() {
        return g67.ALLOW_NON_NUMERIC_NUMBERS.a(this.a) ? "(JSON String, Number (or 'NaN'/'INF'/'+INF'), Array, Object or token 'null', 'true' or 'false')" : "(JSON String, Number, Array, Object or token 'null', 'true' or 'false')";
    }

    public final void M0() throws InputCoercionException {
        int i = this.F0;
        if ((i & 2) != 0) {
            long j = this.H0;
            int i2 = (int) j;
            if (i2 != j) {
                throw new InputCoercionException(this, String.format("Numeric value (%s) out of range of int (%d - %s)", A0(q0()), Integer.MIN_VALUE, Integer.MAX_VALUE));
            }
            this.G0 = i2;
        } else if ((i & 4) != 0) {
            if (O0.compareTo(this.J0) > 0 || P0.compareTo(this.J0) < 0) {
                throw new InputCoercionException(this, String.format("Numeric value (%s) out of range of int (%d - %s)", A0(q0()), Integer.MIN_VALUE, Integer.MAX_VALUE));
            }
            this.G0 = this.J0.intValue();
        } else if ((i & 8) != 0) {
            double d = this.I0;
            if (d < -2.147483648E9d || d > 2.147483647E9d) {
                throw new InputCoercionException(this, String.format("Numeric value (%s) out of range of int (%d - %s)", A0(q0()), Integer.MIN_VALUE, Integer.MAX_VALUE));
            }
            this.G0 = (int) d;
        } else {
            if ((i & 16) == 0) {
                f1f.a();
                throw null;
            }
            if (U0.compareTo(this.K0) > 0 || V0.compareTo(this.K0) < 0) {
                throw new InputCoercionException(this, String.format("Numeric value (%s) out of range of int (%d - %s)", A0(q0()), Integer.MIN_VALUE, Integer.MAX_VALUE));
            }
            this.G0 = this.K0.intValue();
        }
        this.F0 |= 1;
    }

    public final void O0(String str) throws InputCoercionException {
        throw new InputCoercionException(this, String.format("Numeric value (%s) out of range of long (%d - %s)", A0(str), Long.MIN_VALUE, Long.MAX_VALUE));
    }

    public final void P0(int i, String str) throws JsonParseException {
        E0(wn6.i("Unexpected character (", w0(i), ") in numeric value") + ": " + str);
        throw null;
    }

    public final q67 Q0(String str, double d) {
        bfe bfeVar = this.C0;
        bfeVar.i = null;
        bfeVar.d = -1;
        bfeVar.e = 0;
        bfeVar.c = str;
        bfeVar.k = null;
        if (bfeVar.b) {
            bfeVar.c();
        }
        bfeVar.g = 0;
        this.I0 = d;
        this.F0 = 8;
        return q67.VALUE_NUMBER_FLOAT;
    }

    public final q67 R0(int i, boolean z) {
        this.L0 = z;
        this.M0 = i;
        this.F0 = 0;
        return q67.VALUE_NUMBER_INT;
    }

    @Override // defpackage.i67
    public final String S() {
        k67 k67Var;
        q67 q67Var = this.b;
        return ((q67Var == q67.START_OBJECT || q67Var == q67.START_ARRAY) && (k67Var = this.A0.c) != null) ? k67Var.f : this.A0.f;
    }

    @Override // defpackage.i67
    public final BigDecimal U() throws JsonParseException, InputCoercionException {
        int i = this.F0;
        if ((i & 16) == 0) {
            if (i == 0) {
                C0(16);
            }
            int i2 = this.F0;
            if ((i2 & 16) == 0) {
                if ((i2 & 8) != 0) {
                    String strQ0 = q0();
                    String str = yr9.a;
                    try {
                        this.K0 = new BigDecimal(strQ0);
                    } catch (NumberFormatException unused) {
                        throw new NumberFormatException(wn6.i("Value \"", strQ0, "\" can not be represented as BigDecimal"));
                    }
                } else if ((i2 & 4) != 0) {
                    this.K0 = new BigDecimal(this.J0);
                } else if ((i2 & 2) != 0) {
                    this.K0 = BigDecimal.valueOf(this.H0);
                } else {
                    if ((i2 & 1) == 0) {
                        f1f.a();
                        throw null;
                    }
                    this.K0 = BigDecimal.valueOf(this.G0);
                }
                this.F0 |= 16;
            }
        }
        return this.K0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.o) {
            return;
        }
        this.X = Math.max(this.X, this.Y);
        this.o = true;
        try {
            v0();
        } finally {
            D0();
        }
    }

    @Override // defpackage.i67
    public final double e0() throws JsonParseException, InputCoercionException {
        int i = this.F0;
        if ((i & 8) == 0) {
            if (i == 0) {
                C0(8);
            }
            int i2 = this.F0;
            if ((i2 & 8) == 0) {
                if ((i2 & 16) != 0) {
                    this.I0 = this.K0.doubleValue();
                } else if ((i2 & 4) != 0) {
                    this.I0 = this.J0.doubleValue();
                } else if ((i2 & 2) != 0) {
                    this.I0 = this.H0;
                } else {
                    if ((i2 & 1) == 0) {
                        f1f.a();
                        throw null;
                    }
                    this.I0 = this.G0;
                }
                this.F0 |= 8;
            }
        }
        return this.I0;
    }

    @Override // defpackage.i67
    public final int m() {
        q67 q67Var = this.b;
        if (q67Var == null) {
            return 0;
        }
        return q67Var.o;
    }

    @Override // defpackage.i67
    public final int m0() throws JsonParseException, InputCoercionException {
        int i = this.F0;
        if ((i & 1) == 0) {
            if (i == 0) {
                if (this.o) {
                    E0("Internal error: _parseNumericValue called when parser instance closed");
                    throw null;
                }
                if (this.b != q67.VALUE_NUMBER_INT || this.M0 > 9) {
                    C0(1);
                    if ((this.F0 & 1) == 0) {
                        M0();
                    }
                    return this.G0;
                }
                int iF = this.C0.f(this.L0);
                this.G0 = iF;
                this.F0 = 1;
                return iF;
            }
            if ((i & 1) == 0) {
                M0();
            }
        }
        return this.G0;
    }

    @Override // defpackage.i67
    public final BigInteger n() throws JsonParseException, InputCoercionException {
        int i = this.F0;
        if ((i & 4) == 0) {
            if (i == 0) {
                C0(4);
            }
            int i2 = this.F0;
            if ((i2 & 4) == 0) {
                if ((i2 & 16) != 0) {
                    this.J0 = this.K0.toBigInteger();
                } else if ((i2 & 2) != 0) {
                    this.J0 = BigInteger.valueOf(this.H0);
                } else if ((i2 & 1) != 0) {
                    this.J0 = BigInteger.valueOf(this.G0);
                } else {
                    if ((i2 & 8) == 0) {
                        f1f.a();
                        throw null;
                    }
                    this.J0 = BigDecimal.valueOf(this.I0).toBigInteger();
                }
                this.F0 |= 4;
            }
        }
        return this.J0;
    }

    @Override // defpackage.i67
    public final long n0() throws JsonParseException, InputCoercionException {
        int i = this.F0;
        if ((i & 2) == 0) {
            if (i == 0) {
                C0(2);
            }
            int i2 = this.F0;
            if ((i2 & 2) == 0) {
                if ((i2 & 1) != 0) {
                    this.H0 = this.G0;
                } else if ((i2 & 4) != 0) {
                    if (Q0.compareTo(this.J0) > 0 || R0.compareTo(this.J0) < 0) {
                        O0(q0());
                        throw null;
                    }
                    this.H0 = this.J0.longValue();
                } else if ((i2 & 8) != 0) {
                    double d = this.I0;
                    if (d < -9.223372036854776E18d || d > 9.223372036854776E18d) {
                        O0(q0());
                        throw null;
                    }
                    this.H0 = (long) d;
                } else {
                    if ((i2 & 16) == 0) {
                        f1f.a();
                        throw null;
                    }
                    if (S0.compareTo(this.K0) > 0 || T0.compareTo(this.K0) < 0) {
                        O0(q0());
                        throw null;
                    }
                    this.H0 = this.K0.longValue();
                }
                this.F0 |= 2;
            }
        }
        return this.H0;
    }

    @Override // defpackage.i67
    public final int o0() throws JsonParseException, InputCoercionException {
        if (this.F0 == 0) {
            C0(0);
        }
        if (this.b != q67.VALUE_NUMBER_INT) {
            return (this.F0 & 16) != 0 ? 6 : 5;
        }
        int i = this.F0;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 2) != 0 ? 2 : 3;
    }

    @Override // defpackage.i67
    public final Number p0() throws JsonParseException, InputCoercionException {
        if (this.F0 == 0) {
            C0(0);
        }
        if (this.b != q67.VALUE_NUMBER_INT) {
            int i = this.F0;
            if ((i & 16) != 0) {
                return this.K0;
            }
            if ((i & 8) != 0) {
                return Double.valueOf(this.I0);
            }
            f1f.a();
            throw null;
        }
        int i2 = this.F0;
        if ((i2 & 1) != 0) {
            return Integer.valueOf(this.G0);
        }
        if ((i2 & 2) != 0) {
            return Long.valueOf(this.H0);
        }
        if ((i2 & 4) != 0) {
            return this.J0;
        }
        f1f.a();
        throw null;
    }

    public abstract void v0();

    public final Object x0() {
        if (g67.INCLUDE_SOURCE_IN_LOCATION.a(this.a)) {
            return this.c.a;
        }
        return null;
    }

    public final void y0() throws JsonEOFException {
        if (this.A0.d()) {
            return;
        }
        String str = this.A0.b() ? "Array" : "Object";
        k67 k67Var = this.A0;
        F0(": expected close marker for " + str + " (start marker at " + new e67(k67Var.g, k67Var.h, -1L, -1L, x0()) + ")");
        throw null;
    }

    public final void z0(char c) throws JsonParseException {
        g67 g67Var = g67.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER;
        int i = this.a;
        if (g67Var.a(i)) {
            return;
        }
        if (c == '\'' && g67.ALLOW_SINGLE_QUOTES.a(i)) {
            return;
        }
        E0("Unrecognized character escape " + w0(c));
        throw null;
    }
}
