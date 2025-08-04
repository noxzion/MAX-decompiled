package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class fx0 {
    public static final fx0 X;
    public static final fx0 Y;
    public static final /* synthetic */ fx0[] Z;
    public static final fx0 a;
    public static final fx0 b;
    public static final fx0 c;
    public static final fx0 o;

    static {
        fx0 fx0Var = new fx0("REQUIRE_AUTH_TO_JOIN", 0);
        a = fx0Var;
        fx0 fx0Var2 = new fx0("WAITING_HALL", 1);
        b = fx0Var2;
        fx0 fx0Var3 = new fx0("RECURRING", 2);
        c = fx0Var3;
        fx0 fx0Var4 = new fx0("FEEDBACK", 3);
        o = fx0Var4;
        fx0 fx0Var5 = new fx0("AUDIENCE_MODE", 4);
        X = fx0Var5;
        fx0 fx0Var6 = new fx0("ASR", 5);
        Y = fx0Var6;
        Z = new fx0[]{fx0Var, fx0Var2, fx0Var3, fx0Var4, fx0Var5, fx0Var6};
    }

    public static fx0 valueOf(String str) {
        return (fx0) Enum.valueOf(fx0.class, str);
    }

    public static fx0[] values() {
        return (fx0[]) Z.clone();
    }
}
