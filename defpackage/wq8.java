package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class wq8 {
    public static final wq8 X;
    public static final wq8 Y;
    public static final /* synthetic */ wq8[] Z;
    public static final wq8 a;
    public static final wq8 b;
    public static final wq8 c;
    public static final wq8 o;

    static {
        wq8 wq8Var = new wq8("SIMPLE", 0);
        a = wq8Var;
        wq8 wq8Var2 = new wq8("CONTACT", 1);
        b = wq8Var2;
        wq8 wq8Var3 = new wq8("MEDIA", 2);
        c = wq8Var3;
        wq8 wq8Var4 = new wq8("SIMPLE_FORWARD", 3);
        o = wq8Var4;
        wq8 wq8Var5 = new wq8("MEDIA_FORWARD", 4);
        X = wq8Var5;
        wq8 wq8Var6 = new wq8("FORWARD", 5);
        Y = wq8Var6;
        Z = new wq8[]{wq8Var, wq8Var2, wq8Var3, wq8Var4, wq8Var5, wq8Var6};
    }

    public static wq8 valueOf(String str) {
        return (wq8) Enum.valueOf(wq8.class, str);
    }

    public static wq8[] values() {
        return (wq8[]) Z.clone();
    }
}
