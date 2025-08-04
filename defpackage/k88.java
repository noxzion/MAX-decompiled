package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class k88 {
    public static final /* synthetic */ k88[] X;
    public static final k88 a;
    public static final k88 b;
    public static final k88 c;
    public static final k88 o;

    static {
        k88 k88Var = new k88("UNMUTED", 0);
        a = k88Var;
        k88 k88Var2 = new k88("UNMUTED_BUT_MUTED_ONCE", 1);
        b = k88Var2;
        k88 k88Var3 = new k88("MUTED_PERMANENT", 2);
        c = k88Var3;
        k88 k88Var4 = new k88("MUTED_PERMANENT_BUT_UNMUTED_ONCE", 3);
        o = k88Var4;
        X = new k88[]{k88Var, k88Var2, k88Var3, k88Var4};
    }

    public static k88 valueOf(String str) {
        return (k88) Enum.valueOf(k88.class, str);
    }

    public static k88[] values() {
        return (k88[]) X.clone();
    }
}
