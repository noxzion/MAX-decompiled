package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class nb7 {
    private static final /* synthetic */ nb7[] $VALUES;
    public static final lb7 Companion;
    public static final nb7 ON_ANY;
    public static final nb7 ON_CREATE;
    public static final nb7 ON_DESTROY;
    public static final nb7 ON_PAUSE;
    public static final nb7 ON_RESUME;
    public static final nb7 ON_START;
    public static final nb7 ON_STOP;

    static {
        nb7 nb7Var = new nb7("ON_CREATE", 0);
        ON_CREATE = nb7Var;
        nb7 nb7Var2 = new nb7("ON_START", 1);
        ON_START = nb7Var2;
        nb7 nb7Var3 = new nb7("ON_RESUME", 2);
        ON_RESUME = nb7Var3;
        nb7 nb7Var4 = new nb7("ON_PAUSE", 3);
        ON_PAUSE = nb7Var4;
        nb7 nb7Var5 = new nb7("ON_STOP", 4);
        ON_STOP = nb7Var5;
        nb7 nb7Var6 = new nb7("ON_DESTROY", 5);
        ON_DESTROY = nb7Var6;
        nb7 nb7Var7 = new nb7("ON_ANY", 6);
        ON_ANY = nb7Var7;
        $VALUES = new nb7[]{nb7Var, nb7Var2, nb7Var3, nb7Var4, nb7Var5, nb7Var6, nb7Var7};
        Companion = new lb7();
    }

    public static nb7 valueOf(String str) {
        return (nb7) Enum.valueOf(nb7.class, str);
    }

    public static nb7[] values() {
        return (nb7[]) $VALUES.clone();
    }

    public final ob7 a() {
        switch (mb7.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
                return ob7.c;
            case 3:
            case 4:
                return ob7.o;
            case 5:
                return ob7.X;
            case 6:
                return ob7.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
