package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class d51 {
    public static final d51 a;
    public static final d51 b;
    public static final d51 c;
    public static final /* synthetic */ d51[] o;

    /* JADX INFO: Fake field, exist only in values array */
    d51 EF0;

    static {
        d51 d51Var = new d51("FEASIBLE", 0);
        d51 d51Var2 = new d51("CALLER_IS_BLOCKED", 1);
        d51 d51Var3 = new d51("NOT_FRIENDS", 2);
        d51 d51Var4 = new d51("CALLEE_IS_OFFLINE", 3);
        d51 d51Var5 = new d51("UNKNOWN_ERROR", 4);
        a = d51Var5;
        d51 d51Var6 = new d51("UNSUPPORTED", 5);
        b = d51Var6;
        d51 d51Var7 = new d51("OLD_VERSION", 6);
        c = d51Var7;
        o = new d51[]{d51Var, d51Var2, d51Var3, d51Var4, d51Var5, d51Var6, d51Var7};
    }

    public static d51 valueOf(String str) {
        return (d51) Enum.valueOf(d51.class, str);
    }

    public static d51[] values() {
        return (d51[]) o.clone();
    }
}
