package defpackage;

/* loaded from: classes2.dex */
public abstract class qh {
    public static final y76 a = nh.a;
    public static final boolean b;
    public static final fj c;

    static {
        Boolean boolA0;
        String property = System.getProperty("animoji.debug", "false");
        b = (property == null || (boolA0 = h0e.A0(property)) == null) ? false : boolA0.booleanValue();
        c = new fj();
        ez3.O(3, new m(5));
    }
}
