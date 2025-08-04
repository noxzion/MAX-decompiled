package defpackage;

import java.util.Locale;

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
public final class cn7 {
    public static final cn7 X;
    public static final cn7 Y;
    public static final cn7 Z;
    public static final cn7 c;
    public static final cn7 o;
    public static final cn7 w0;
    public static final cn7 x0;
    public static final /* synthetic */ cn7[] y0;
    public final tn7 a;
    public final String b;

    static {
        cn7 cn7Var = new cn7("SEND", 0);
        c = cn7Var;
        tn7 tn7Var = tn7.w0;
        cn7 cn7Var2 = new cn7("EXCEPTION", 1, tn7Var);
        o = cn7Var2;
        cn7 cn7Var3 = new cn7("SEND_ACK", 2);
        X = cn7Var3;
        cn7 cn7Var4 = new cn7("QUEUE", 3);
        Y = cn7Var4;
        cn7 cn7Var5 = new cn7("ERROR", 4, tn7Var);
        Z = cn7Var5;
        cn7 cn7Var6 = new cn7("RECEIVE", 5);
        w0 = cn7Var6;
        cn7 cn7Var7 = new cn7("NOTIF", 6);
        x0 = cn7Var7;
        y0 = new cn7[]{cn7Var, cn7Var2, cn7Var3, cn7Var4, cn7Var5, cn7Var6, cn7Var7};
    }

    public /* synthetic */ cn7(String str, int i) {
        this(str, i, tn7.X);
    }

    public static cn7 valueOf(String str) {
        return (cn7) Enum.valueOf(cn7.class, str);
    }

    public static cn7[] values() {
        return (cn7[]) y0.clone();
    }

    public cn7(String str, int i, tn7 tn7Var) {
        this.a = tn7Var;
        this.b = name().toLowerCase(Locale.ROOT);
    }
}
