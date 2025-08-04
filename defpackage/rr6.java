package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class rr6 {
    public static final rr6 a;
    public static final rr6 b;
    public static final rr6 c;
    public static final /* synthetic */ rr6[] o;

    static {
        rr6 rr6Var = new rr6("SMALL", 0);
        a = rr6Var;
        rr6 rr6Var2 = new rr6("DEFAULT", 1);
        b = rr6Var2;
        rr6 rr6Var3 = new rr6("DYNAMIC", 2);
        c = rr6Var3;
        o = new rr6[]{rr6Var, rr6Var2, rr6Var3};
    }

    public static rr6 valueOf(String str) {
        return (rr6) Enum.valueOf(rr6.class, str);
    }

    public static rr6[] values() {
        return (rr6[]) o.clone();
    }
}
