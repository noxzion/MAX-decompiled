package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class iq0 {
    public static final iq0 a;
    public static final iq0 b;
    public static final iq0 c;
    public static final /* synthetic */ iq0[] o;

    static {
        iq0 iq0Var = new iq0("INPUT", 0);
        a = iq0Var;
        iq0 iq0Var2 = new iq0("SEARCH", 1);
        b = iq0Var2;
        iq0 iq0Var3 = new iq0("CHAT_STATUS", 2);
        c = iq0Var3;
        o = new iq0[]{iq0Var, iq0Var2, iq0Var3};
    }

    public static iq0 valueOf(String str) {
        return (iq0) Enum.valueOf(iq0.class, str);
    }

    public static iq0[] values() {
        return (iq0[]) o.clone();
    }
}
