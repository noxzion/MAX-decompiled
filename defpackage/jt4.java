package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class jt4 {
    public static final jt4 X;
    public static final jt4 Y;
    public static final jt4 Z;
    public static final m54 o;
    public static final /* synthetic */ jt4[] w0;
    public static final /* synthetic */ pz4 x0;
    public final int a;
    public final mge b;
    public final int c;

    static {
        jt4 jt4Var = new jt4("RECENT", 0, -1, new hge(y5a.l), phc.d2);
        X = jt4Var;
        jt4 jt4Var2 = new jt4("CLASSIC", 1, 0, new hge(y5a.b), phc.Y0);
        Y = jt4Var2;
        jt4 jt4Var3 = new jt4("GESTURES_AND_PEOPLE", 2, 1, new hge(y5a.e), phc.T);
        jt4 jt4Var4 = new jt4("ANIMALS_AND_PLANTS", 3, 2, new hge(y5a.a), w5a.h);
        jt4 jt4Var5 = new jt4("FOOD_AND_DRINK", 4, 3, new hge(y5a.d), w5a.b);
        jt4 jt4Var6 = new jt4("SPORT_AND_ACTIVITY", 5, 4, new hge(y5a.g), w5a.c);
        jt4 jt4Var7 = new jt4("TRAVELS_AND_TRANSPORT", 6, 5, new hge(y5a.i), w5a.d);
        jt4 jt4Var8 = new jt4("OBJECTS", 7, 6, new hge(y5a.f), w5a.g);
        jt4 jt4Var9 = new jt4("SYMBOLS", 8, 7, new hge(y5a.h), w5a.j);
        jt4 jt4Var10 = new jt4("FLAGS", 9, 8, new hge(y5a.c), w5a.f);
        jt4 jt4Var11 = new jt4("ANIMOJI", 10, 9, mge.a, 0);
        Z = jt4Var11;
        jt4[] jt4VarArr = {jt4Var, jt4Var2, jt4Var3, jt4Var4, jt4Var5, jt4Var6, jt4Var7, jt4Var8, jt4Var9, jt4Var10, jt4Var11};
        w0 = jt4VarArr;
        x0 = new pz4(jt4VarArr);
        o = new m54();
    }

    public jt4(String str, int i, int i2, mge mgeVar, int i3) {
        this.a = i2;
        this.b = mgeVar;
        this.c = i3;
    }

    public static jt4 valueOf(String str) {
        return (jt4) Enum.valueOf(jt4.class, str);
    }

    public static jt4[] values() {
        return (jt4[]) w0.clone();
    }
}
