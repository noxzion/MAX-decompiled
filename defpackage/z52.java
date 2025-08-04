package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class z52 {
    public static final /* synthetic */ z52[] X;
    public static final z52 a;
    public static final z52 b;
    public static final z52 c;
    public static final z52 o;

    static {
        z52 z52Var = new z52("TITLE", 0);
        a = z52Var;
        z52 z52Var2 = new z52("ICON", 1);
        b = z52Var2;
        z52 z52Var3 = new z52("CHANGE_PARTICIPANT", 2);
        c = z52Var3;
        z52 z52Var4 = new z52("PIN_MESSAGE", 3);
        o = z52Var4;
        X = new z52[]{z52Var, z52Var2, z52Var3, z52Var4};
    }

    public static z52 valueOf(String str) {
        return (z52) Enum.valueOf(z52.class, str);
    }

    public static z52[] values() {
        return (z52[]) X.clone();
    }
}
