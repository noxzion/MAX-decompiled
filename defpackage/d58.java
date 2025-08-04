package defpackage;

/* loaded from: classes2.dex */
public abstract class d58 {
    public static final hnc a;

    static {
        bve bveVar = new bve("media-gallery-scope");
        hnc hncVar = at7.w0;
        if (hncVar == null) {
            throw new IllegalArgumentException("Trying to access DI graph before initialization!".toString());
        }
        bveVar.c.add(hncVar);
        a = bveVar.a();
    }
}
