package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c33 {
    public static final c33 a;
    public static final c33 b;
    public static final c33 c;
    public static final /* synthetic */ c33[] o;

    static {
        c33 c33Var = new c33("LIGHT", 0);
        a = c33Var;
        c33 c33Var2 = new c33("DARK", 1);
        b = c33Var2;
        c33 c33Var3 = new c33("UNIVERSAL", 2);
        c = c33Var3;
        o = new c33[]{c33Var, c33Var2, c33Var3};
    }

    public static c33 valueOf(String str) {
        return (c33) Enum.valueOf(c33.class, str);
    }

    public static c33[] values() {
        return (c33[]) o.clone();
    }
}
