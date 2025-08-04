package defpackage;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public abstract class w4 {
    public final hnc a;

    public w4(hnc hncVar) {
        this.a = hncVar;
    }

    public ArrayList a(Class cls) {
        return this.a.c(cls);
    }

    public r7e b(Class cls) {
        hnc hncVar = this.a;
        hncVar.getClass();
        return new r7e(new pxa(hncVar, 3, cls));
    }

    public Object c(Class cls) {
        return this.a.d(cls, true);
    }

    public r7e d(Class cls) {
        hnc hncVar = this.a;
        hncVar.getClass();
        return new r7e(new gnc(hncVar, cls, true));
    }

    public Object e() {
        return this.a.d(tt6.class, false);
    }

    public r7e f() {
        hnc hncVar = this.a;
        hncVar.getClass();
        return new r7e(new gnc(hncVar, tt6.class, false));
    }
}
