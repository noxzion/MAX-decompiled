package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class gc1 {
    public static final gc1 a;
    public static final gc1 b;
    public static final /* synthetic */ gc1[] c;

    /* JADX INFO: Fake field, exist only in values array */
    gc1 EF0;

    static {
        gc1 gc1Var = new gc1("UNDEFINE", 0);
        gc1 gc1Var2 = new gc1("MENU", 1);
        a = gc1Var2;
        gc1 gc1Var3 = new gc1("RECORD", 2);
        b = gc1Var3;
        c = new gc1[]{gc1Var, gc1Var2, gc1Var3};
    }

    public static gc1 valueOf(String str) {
        return (gc1) Enum.valueOf(gc1.class, str);
    }

    public static gc1[] values() {
        return (gc1[]) c.clone();
    }
}
