package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ay5 {
    public static final ay5 X;
    public static final ay5 Y;
    public static final ay5 Z;
    public static final ay5 a;
    public static final ay5 b;
    public static final ay5 c;
    public static final ay5 o;
    public static final /* synthetic */ ay5[] w0;

    /* JADX INFO: Fake field, exist only in values array */
    ay5 EF0;

    static {
        ay5 ay5Var = new ay5("PENALTY_LOG", 0);
        ay5 ay5Var2 = new ay5("PENALTY_DEATH", 1);
        ay5 ay5Var3 = new ay5("DETECT_FRAGMENT_REUSE", 2);
        a = ay5Var3;
        ay5 ay5Var4 = new ay5("DETECT_FRAGMENT_TAG_USAGE", 3);
        b = ay5Var4;
        ay5 ay5Var5 = new ay5("DETECT_WRONG_NESTED_HIERARCHY", 4);
        c = ay5Var5;
        ay5 ay5Var6 = new ay5("DETECT_RETAIN_INSTANCE_USAGE", 5);
        o = ay5Var6;
        ay5 ay5Var7 = new ay5("DETECT_SET_USER_VISIBLE_HINT", 6);
        X = ay5Var7;
        ay5 ay5Var8 = new ay5("DETECT_TARGET_FRAGMENT_USAGE", 7);
        Y = ay5Var8;
        ay5 ay5Var9 = new ay5("DETECT_WRONG_FRAGMENT_CONTAINER", 8);
        Z = ay5Var9;
        w0 = new ay5[]{ay5Var, ay5Var2, ay5Var3, ay5Var4, ay5Var5, ay5Var6, ay5Var7, ay5Var8, ay5Var9};
    }

    public static ay5 valueOf(String str) {
        return (ay5) Enum.valueOf(ay5.class, str);
    }

    public static ay5[] values() {
        return (ay5[]) w0.clone();
    }
}
