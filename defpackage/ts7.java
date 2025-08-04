package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ts7 {
    public static final ts7 a;
    public static final ts7 b;
    public static final ts7 c;
    public static final /* synthetic */ ts7[] o;

    static {
        ts7 ts7Var = new ts7("LOCAL", 0);
        a = ts7Var;
        ts7 ts7Var2 = new ts7("GLOBAL", 1);
        b = ts7Var2;
        ts7 ts7Var3 = new ts7("MESSAGES", 2);
        c = ts7Var3;
        o = new ts7[]{ts7Var, ts7Var2, ts7Var3};
    }

    public static ts7 valueOf(String str) {
        return (ts7) Enum.valueOf(ts7.class, str);
    }

    public static ts7[] values() {
        return (ts7[]) o.clone();
    }
}
