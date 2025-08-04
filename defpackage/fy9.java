package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class fy9 {
    public static final fy9 a;
    public static final /* synthetic */ fy9[] b;

    static {
        fy9 fy9Var = new fy9("DISABLED", 0);
        a = fy9Var;
        b = new fy9[]{fy9Var, new fy9("SOFT", 1), new fy9("HARD", 2)};
    }

    public static fy9 valueOf(String str) {
        return (fy9) Enum.valueOf(fy9.class, str);
    }

    public static fy9[] values() {
        return (fy9[]) b.clone();
    }
}
