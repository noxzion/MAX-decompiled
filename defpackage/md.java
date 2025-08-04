package defpackage;

/* loaded from: classes.dex */
public final class md {
    public static final md b = new md();
    public static final int c;
    public static final int d;
    public final mh4 a = new mh4(3);

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        c = iAvailableProcessors + 1;
        d = (iAvailableProcessors * 2) + 1;
    }
}
