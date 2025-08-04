package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class jn4 {
    public static final jn4 A0;
    public static final jn4 B0;
    public static final jn4 C0;
    public static final jn4 D0;
    public static final jn4 E0;
    public static final jn4 F0;
    public static final jn4 G0;
    public static final jn4 H0;
    public static final /* synthetic */ jn4[] I0;
    public static final jn4 X;
    public static final jn4 Y;
    public static final jn4 Z;
    public static final jn4 a;
    public static final jn4 b;
    public static final jn4 c;
    public static final jn4 o;
    public static final jn4 w0;
    public static final jn4 x0;
    public static final jn4 y0;
    public static final jn4 z0;

    static {
        jn4 jn4Var = new jn4("ON_SET_HIERARCHY", 0);
        a = jn4Var;
        jn4 jn4Var2 = new jn4("ON_CLEAR_HIERARCHY", 1);
        b = jn4Var2;
        jn4 jn4Var3 = new jn4("ON_SET_CONTROLLER", 2);
        c = jn4Var3;
        jn4 jn4Var4 = new jn4("ON_CLEAR_OLD_CONTROLLER", 3);
        o = jn4Var4;
        jn4 jn4Var5 = new jn4("ON_CLEAR_CONTROLLER", 4);
        X = jn4Var5;
        jn4 jn4Var6 = new jn4("ON_INIT_CONTROLLER", 5);
        Y = jn4Var6;
        jn4 jn4Var7 = new jn4("ON_ATTACH_CONTROLLER", 6);
        Z = jn4Var7;
        jn4 jn4Var8 = new jn4("ON_DETACH_CONTROLLER", 7);
        w0 = jn4Var8;
        jn4 jn4Var9 = new jn4("ON_RELEASE_CONTROLLER", 8);
        x0 = jn4Var9;
        jn4 jn4Var10 = new jn4("ON_DATASOURCE_SUBMIT", 9);
        y0 = jn4Var10;
        jn4 jn4Var11 = new jn4("ON_DATASOURCE_RESULT", 10);
        z0 = jn4Var11;
        jn4 jn4Var12 = new jn4("ON_DATASOURCE_RESULT_INT", 11);
        A0 = jn4Var12;
        jn4 jn4Var13 = new jn4("ON_DATASOURCE_FAILURE", 12);
        B0 = jn4Var13;
        jn4 jn4Var14 = new jn4("ON_DATASOURCE_FAILURE_INT", 13);
        C0 = jn4Var14;
        jn4 jn4Var15 = new jn4("ON_HOLDER_ATTACH", 14);
        D0 = jn4Var15;
        jn4 jn4Var16 = new jn4("ON_HOLDER_DETACH", 15);
        E0 = jn4Var16;
        jn4 jn4Var17 = new jn4("ON_DRAWABLE_SHOW", 16);
        F0 = jn4Var17;
        jn4 jn4Var18 = new jn4("ON_DRAWABLE_HIDE", 17);
        G0 = jn4Var18;
        jn4 jn4Var19 = new jn4("ON_ACTIVITY_START", 18);
        jn4 jn4Var20 = new jn4("ON_ACTIVITY_STOP", 19);
        jn4 jn4Var21 = new jn4("ON_RUN_CLEAR_CONTROLLER", 20);
        jn4 jn4Var22 = new jn4("ON_SCHEDULE_CLEAR_CONTROLLER", 21);
        jn4 jn4Var23 = new jn4("ON_SAME_CONTROLLER_SKIPPED", 22);
        jn4 jn4Var24 = new jn4("ON_SUBMIT_CACHE_HIT", 23);
        H0 = jn4Var24;
        I0 = new jn4[]{jn4Var, jn4Var2, jn4Var3, jn4Var4, jn4Var5, jn4Var6, jn4Var7, jn4Var8, jn4Var9, jn4Var10, jn4Var11, jn4Var12, jn4Var13, jn4Var14, jn4Var15, jn4Var16, jn4Var17, jn4Var18, jn4Var19, jn4Var20, jn4Var21, jn4Var22, jn4Var23, jn4Var24};
    }

    public static jn4 valueOf(String str) {
        return (jn4) Enum.valueOf(jn4.class, str);
    }

    public static jn4[] values() {
        return (jn4[]) I0.clone();
    }
}
