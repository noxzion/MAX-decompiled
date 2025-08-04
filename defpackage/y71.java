package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class y71 {
    public static final y71 a;
    public static final y71 b;
    public static final y71 c;
    public static final /* synthetic */ y71[] o;

    static {
        y71 y71Var = new y71("CALLING", 0);
        a = y71Var;
        y71 y71Var2 = new y71("ACTIVE", 1);
        b = y71Var2;
        y71 y71Var3 = new y71("NO_CONNECTION", 2);
        c = y71Var3;
        o = new y71[]{y71Var, y71Var2, y71Var3};
    }

    public static y71 valueOf(String str) {
        return (y71) Enum.valueOf(y71.class, str);
    }

    public static y71[] values() {
        return (y71[]) o.clone();
    }
}
