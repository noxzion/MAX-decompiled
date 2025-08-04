package defpackage;

import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class hz3 implements a04 {
    public final c9a a;
    public final xdc b;
    public final nec c;
    public final ydc d;
    public final oec e;
    public final bfc f;
    public final zec g;
    public final afc h;
    public final l3f i;
    public final bye j;
    public final ft8 k;
    public final om4 l;
    public final zl3 m;
    public final oa2 n;
    public final nb1 o;
    public final nud p;
    public final p95 q;
    public final a95 r;
    public final n2c s;
    public final j74 t;
    public final gj u;

    public hz3(c9a c9aVar, g15 g15Var, zpc zpcVar, f03 f03Var, t97 t97Var, pk pkVar, pae paeVar, rj rjVar, t97 t97Var2) {
        this.a = c9aVar;
        this.b = new xdc(c9aVar, t97Var2);
        this.c = new nec(c9aVar, zpcVar, new rw6(paeVar), t97Var);
        this.d = new ydc(c9aVar);
        this.e = new oec(c9aVar);
        this.f = new bfc(c9aVar, g15Var);
        this.g = new zec(paeVar, c9aVar);
        afc afcVar = new afc();
        afcVar.a = c9aVar;
        afcVar.b = new r7e(new u5b(13, afcVar));
        this.h = afcVar;
        ft8 ft8Var = new ft8();
        ft8Var.a = c9aVar;
        this.k = ft8Var;
        this.l = new om4(c9aVar);
        this.j = new bye(new r7e(new gz3(0, c9aVar)));
        this.i = new l3f(c9aVar);
        this.m = new zl3();
        this.n = new oa2();
        this.o = new nb1(c9aVar);
        this.p = new nud(c9aVar);
        this.q = new p95(c9aVar);
        this.r = new a95(c9aVar);
        this.s = new n2c(c9aVar, f03Var);
        this.t = new j74(c9aVar);
        this.u = new gj(pkVar, c9aVar, f03Var, paeVar, rjVar, g15Var);
    }

    public final void a() {
        ((OneMeRoomDatabase) this.a.m()).c();
    }

    public final void b() {
        ((OneMeRoomDatabase) this.a.m()).l();
    }

    public final void c() {
        ((OneMeRoomDatabase) this.a.m()).r();
    }
}
