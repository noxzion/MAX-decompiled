package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ru3 {
    public static final /* synthetic */ ru3[] X;
    public static final ru3 a;
    public static final ru3 b;
    public static final ru3 c;
    public static final ru3 o;

    static {
        ru3 ru3Var = new ru3("DEFAULT", 0);
        a = ru3Var;
        ru3 ru3Var2 = new ru3("LAZY", 1);
        b = ru3Var2;
        ru3 ru3Var3 = new ru3("ATOMIC", 2);
        c = ru3Var3;
        ru3 ru3Var4 = new ru3("UNDISPATCHED", 3);
        o = ru3Var4;
        X = new ru3[]{ru3Var, ru3Var2, ru3Var3, ru3Var4};
    }

    public static ru3 valueOf(String str) {
        return (ru3) Enum.valueOf(ru3.class, str);
    }

    public static ru3[] values() {
        return (ru3[]) X.clone();
    }
}
