package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class vf4 {
    public static final vf4 X;
    public static final /* synthetic */ vf4[] Y;
    public static final int[] a;
    public static volatile vf4 b;
    public static final vf4 c;
    public static final vf4 o;

    static {
        vf4 vf4Var = new vf4("LOW", 0);
        c = vf4Var;
        vf4 vf4Var2 = new vf4("AVERAGE", 1);
        o = vf4Var2;
        vf4 vf4Var3 = new vf4("HIGH", 2);
        X = vf4Var3;
        Y = new vf4[]{vf4Var, vf4Var2, vf4Var3};
        a = new int[]{-1775228513, 802464304, 802464333, 802464302, 2067362118, 2067362060, 2067362084, 2067362241, 2067362117, 2067361998, -1853602818};
    }

    public static vf4 valueOf(String str) {
        return (vf4) Enum.valueOf(vf4.class, str);
    }

    public static vf4[] values() {
        return (vf4[]) Y.clone();
    }
}
