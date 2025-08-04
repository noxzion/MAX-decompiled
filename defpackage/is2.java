package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class is2 {
    public static final is2 X;
    public static final /* synthetic */ is2[] Y;
    public static final is2 a;
    public static final is2 b;
    public static final is2 c;
    public static final is2 o;

    static {
        is2 is2Var = new is2("LOADING", 0);
        a = is2Var;
        is2 is2Var2 = new is2("LOADING_NEXT_PAGE", 1);
        b = is2Var2;
        is2 is2Var3 = new is2("IDLE_SEARCH", 2);
        c = is2Var3;
        is2 is2Var4 = new is2("SEARCH_RESULT", 3);
        o = is2Var4;
        is2 is2Var5 = new is2("EMPTY_SEARCH_RESULT", 4);
        X = is2Var5;
        Y = new is2[]{is2Var, is2Var2, is2Var3, is2Var4, is2Var5};
    }

    public static is2 valueOf(String str) {
        return (is2) Enum.valueOf(is2.class, str);
    }

    public static is2[] values() {
        return (is2[]) Y.clone();
    }
}
