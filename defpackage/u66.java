package defpackage;

import java.math.BigDecimal;

/* loaded from: classes.dex */
public abstract class u66 extends b67 {
    public int a;
    public boolean b;
    public s67 c;

    static {
        int i = a67.WRITE_NUMBERS_AS_STRINGS.b;
        int i2 = a67.ESCAPE_NON_ASCII.b;
        int i3 = a67.STRICT_DUPLICATE_DETECTION.b;
    }

    public final String t0(BigDecimal bigDecimal) {
        if (!a67.WRITE_BIGDECIMAL_AS_PLAIN.a(this.a)) {
            return bigDecimal.toString();
        }
        int iScale = bigDecimal.scale();
        if (iScale >= -9999 && iScale <= 9999) {
            return bigDecimal.toPlainString();
        }
        b67.d(String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", Integer.valueOf(iScale), 9999, 9999));
        throw null;
    }

    public final boolean u0(a67 a67Var) {
        return (this.a & a67Var.b) != 0;
    }
}
