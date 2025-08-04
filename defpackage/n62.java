package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class n62 {
    public static final /* synthetic */ n62[] X;
    public static final n62 a;
    public static final n62 b;
    public static final n62 c;
    public static final n62 o;

    static {
        n62 n62Var = new n62("DIALOG", 0);
        a = n62Var;
        n62 n62Var2 = new n62("CHAT", 1);
        b = n62Var2;
        n62 n62Var3 = new n62("CHANNEL", 2);
        c = n62Var3;
        n62 n62Var4 = new n62("GROUP_CHAT", 3);
        o = n62Var4;
        X = new n62[]{n62Var, n62Var2, n62Var3, n62Var4};
    }

    public static n62 valueOf(String str) {
        return (n62) Enum.valueOf(n62.class, str);
    }

    public static n62[] values() {
        return (n62[]) X.clone();
    }
}
