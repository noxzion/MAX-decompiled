package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class v83 extends zh0 {
    public final HashMap h = new HashMap();
    public Handler i;
    public cqe j;

    @Override // defpackage.zh0
    public final void e() {
        for (t83 t83Var : this.h.values()) {
            t83Var.a.d(t83Var.b);
        }
    }

    @Override // defpackage.zh0
    public final void g() {
        for (t83 t83Var : this.h.values()) {
            t83Var.a.f(t83Var.b);
        }
    }

    @Override // defpackage.zh0
    public void k() {
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((t83) it.next()).a.k();
        }
    }

    @Override // defpackage.zh0
    public void q() {
        HashMap map = this.h;
        for (t83 t83Var : map.values()) {
            t83Var.a.p(t83Var.b);
            zh0 zh0Var = t83Var.a;
            stf stfVar = t83Var.c;
            zh0Var.s(stfVar);
            zh0Var.r(stfVar);
        }
        map.clear();
    }

    public abstract se8 u(Object obj, se8 se8Var);

    public long v(long j, Object obj) {
        return j;
    }

    public int w(int i, Object obj) {
        return i;
    }

    public abstract void x(Object obj, zh0 zh0Var, vje vjeVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [r83, ue8] */
    public final void y(final Object obj, zh0 zh0Var) {
        HashMap map = this.h;
        oyb.d(!map.containsKey(obj));
        ?? r1 = new ue8() { // from class: r83
            @Override // defpackage.ue8
            public final void a(zh0 zh0Var2, vje vjeVar) {
                this.a.x(obj, zh0Var2, vjeVar);
            }
        };
        stf stfVar = new stf();
        stfVar.o = this;
        stfVar.b = b(null);
        stfVar.c = new fo4(this.d.c, 0, null);
        stfVar.a = obj;
        map.put(obj, new t83(zh0Var, r1, stfVar));
        Handler handler = this.i;
        handler.getClass();
        zh0Var.getClass();
        jn jnVar = zh0Var.c;
        jnVar.getClass();
        ze8 ze8Var = new ze8();
        ze8Var.a = handler;
        ze8Var.b = stfVar;
        ((CopyOnWriteArrayList) jnVar.o).add(ze8Var);
        Handler handler2 = this.i;
        handler2.getClass();
        fo4 fo4Var = zh0Var.d;
        fo4Var.getClass();
        do4 do4Var = new do4();
        do4Var.a = handler2;
        do4Var.b = stfVar;
        fo4Var.c.add(do4Var);
        cqe cqeVar = this.j;
        cza czaVar = this.g;
        oyb.l(czaVar);
        zh0Var.l(r1, cqeVar, czaVar);
        if (!this.b.isEmpty()) {
            return;
        }
        zh0Var.d(r1);
    }
}
