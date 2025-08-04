package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c62 {
    public static final c62 a;
    public static final c62 b;
    public static final c62 c;
    public static final /* synthetic */ c62[] o;

    static {
        c62 c62Var = new c62("SOUND", 0);
        a = c62Var;
        c62 c62Var2 = new c62("VIBRATION", 1);
        b = c62Var2;
        c62 c62Var3 = new c62("LED", 2);
        c = c62Var3;
        o = new c62[]{c62Var, c62Var2, c62Var3};
    }

    public static c62 valueOf(String str) {
        return (c62) Enum.valueOf(c62.class, str);
    }

    public static c62[] values() {
        return (c62[]) o.clone();
    }
}
