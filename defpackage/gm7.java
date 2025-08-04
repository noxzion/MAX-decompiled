package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'o' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes2.dex */
public final class gm7 {
    public static final gm7 X;
    public static final gm7 Y;
    public static final gm7 Z;
    public static final gm7 c;
    public static final gm7 o;
    public static final /* synthetic */ gm7[] w0;
    public final long a;
    public final long b;

    static {
        gm7 gm7Var = new gm7(0, 20L, TimeUnit.MINUTES.toSeconds(20L), "MIN_20");
        c = gm7Var;
        TimeUnit timeUnit = TimeUnit.HOURS;
        gm7 gm7Var2 = new gm7(1, 1L, timeUnit.toSeconds(1L), "HOUR_1");
        o = gm7Var2;
        gm7 gm7Var3 = new gm7(2, 3L, timeUnit.toSeconds(3L), "HOUR_3");
        X = gm7Var3;
        gm7 gm7Var4 = new gm7(3, 24L, timeUnit.toSeconds(24L), "HOUR_24");
        Y = gm7Var4;
        gm7 gm7Var5 = new gm7(4, Long.MAX_VALUE, Long.MAX_VALUE, "NO_LIMIT");
        Z = gm7Var5;
        w0 = new gm7[]{gm7Var, gm7Var2, gm7Var3, gm7Var4, gm7Var5};
    }

    public gm7(int i, long j, long j2, String str) {
        this.a = j;
        this.b = j2;
    }

    public static gm7 valueOf(String str) {
        return (gm7) Enum.valueOf(gm7.class, str);
    }

    public static gm7[] values() {
        return (gm7[]) w0.clone();
    }
}
