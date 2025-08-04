package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ke0 {
    public static final ke0 X;
    public static final /* synthetic */ ke0[] Y;
    public static final ke0 a;
    public static final ke0 b;
    public static final ke0 c;
    public static final ke0 o;

    static {
        ke0 ke0Var = new ke0("REMOTE", 0);
        a = ke0Var;
        ke0 ke0Var2 = new ke0("LOCAL_RTT", 1);
        b = ke0Var2;
        ke0 ke0Var3 = new ke0("LOCAL_LOSS", 2);
        c = ke0Var3;
        ke0 ke0Var4 = new ke0("REMOTE_RTT", 3);
        o = ke0Var4;
        ke0 ke0Var5 = new ke0("REMOTE_LOSS", 4);
        X = ke0Var5;
        Y = new ke0[]{ke0Var, ke0Var2, ke0Var3, ke0Var4, ke0Var5};
    }

    public static ke0 valueOf(String str) {
        return (ke0) Enum.valueOf(ke0.class, str);
    }

    public static ke0[] values() {
        return (ke0[]) Y.clone();
    }
}
