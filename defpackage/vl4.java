package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class vl4 {
    public static final vl4 a;
    public static final vl4 b;
    public static final vl4 c;
    public static final /* synthetic */ vl4[] o;

    static {
        vl4 vl4Var = new vl4("ALWAYS", 0);
        a = vl4Var;
        vl4 vl4Var2 = new vl4("AUTO", 1);
        b = vl4Var2;
        vl4 vl4Var3 = new vl4("NEVER", 2);
        c = vl4Var3;
        o = new vl4[]{vl4Var, vl4Var2, vl4Var3};
    }

    public static vl4 valueOf(String str) {
        return (vl4) Enum.valueOf(vl4.class, str);
    }

    public static vl4[] values() {
        return (vl4[]) o.clone();
    }
}
