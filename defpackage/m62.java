package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class m62 {
    public static final m62 X;
    public static final m62 Y;
    public static final m62 Z;
    public static final m62 a;
    public static final m62 b;
    public static final m62 c;
    public static final m62 o;
    public static final /* synthetic */ m62[] w0;

    static {
        m62 m62Var = new m62("ACTIVE", 0);
        a = m62Var;
        m62 m62Var2 = new m62("LEFT", 1);
        b = m62Var2;
        m62 m62Var3 = new m62("LEAVING", 2);
        c = m62Var3;
        m62 m62Var4 = new m62("REMOVED", 3);
        o = m62Var4;
        m62 m62Var5 = new m62("REMOVING", 4);
        X = m62Var5;
        m62 m62Var6 = new m62("CLOSED", 5);
        Y = m62Var6;
        m62 m62Var7 = new m62("HIDDEN", 6);
        Z = m62Var7;
        w0 = new m62[]{m62Var, m62Var2, m62Var3, m62Var4, m62Var5, m62Var6, m62Var7};
    }

    public static m62 valueOf(String str) {
        return (m62) Enum.valueOf(m62.class, str);
    }

    public static m62[] values() {
        return (m62[]) w0.clone();
    }
}
