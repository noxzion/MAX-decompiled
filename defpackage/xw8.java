package defpackage;

/* loaded from: classes2.dex */
public abstract class xw8 {
    public static final hnc a;

    static {
        bve bveVar = new bve("messages-list-scope");
        hnc hncVar = at7.w0;
        if (hncVar == null) {
            throw new IllegalArgumentException("Trying to access DI graph before initialization!".toString());
        }
        bveVar.c.add(hncVar);
        bveVar.e(vw8.class, new ja7(20));
        bveVar.e(ww8.class, new ho7(7));
        bveVar.e(y76.class, new ho7(8));
        bveVar.e(h29.class, new ho7(9));
        a = bveVar.a();
    }
}
