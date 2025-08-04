package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ki3 {
    public static final /* synthetic */ ki3[] X;
    public static final ki3 a;
    public static final ki3 b;
    public static final ki3 c;
    public static final ki3 o;

    static {
        ki3 ki3Var = new ki3("OFFICIAL", 0);
        a = ki3Var;
        ki3 ki3Var2 = new ki3("BOT", 1);
        b = ki3Var2;
        ki3 ki3Var3 = new ki3("SERVICE_ACCOUNT", 2);
        c = ki3Var3;
        ki3 ki3Var4 = new ki3("HAS_WEBAPP", 3);
        o = ki3Var4;
        X = new ki3[]{ki3Var, ki3Var2, ki3Var3, ki3Var4};
    }

    public static ki3 valueOf(String str) {
        return (ki3) Enum.valueOf(ki3.class, str);
    }

    public static ki3[] values() {
        return (ki3[]) X.clone();
    }
}
