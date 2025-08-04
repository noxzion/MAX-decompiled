package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class u83 extends yh0 {
    public final HashMap h = new HashMap();
    public Handler i;
    public bqe j;

    @Override // defpackage.yh0
    public final void c() {
        for (s83 s83Var : this.h.values()) {
            s83Var.a.b(s83Var.b);
        }
    }

    @Override // defpackage.yh0
    public final void e() {
        for (s83 s83Var : this.h.values()) {
            s83Var.a.d(s83Var.b);
        }
    }

    @Override // defpackage.yh0
    public void g() {
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((s83) it.next()).a.g();
        }
    }

    @Override // defpackage.yh0
    public void m() {
        HashMap map = this.h;
        for (s83 s83Var : map.values()) {
            s83Var.a.l(s83Var.b);
            yh0 yh0Var = s83Var.a;
            j8e j8eVar = s83Var.c;
            yh0Var.o(j8eVar);
            yh0Var.n(j8eVar);
        }
        map.clear();
    }

    public re8 p(Object obj, re8 re8Var) {
        return re8Var;
    }

    public abstract void q(Integer num, yh0 yh0Var, uje ujeVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [q83, te8] */
    public final void r(final Integer num, yh0 yh0Var) {
        HashMap map = this.h;
        swb.e(!map.containsKey(num));
        ?? r1 = new te8() { // from class: q83
            @Override // defpackage.te8
            public final void a(yh0 yh0Var2, uje ujeVar) {
                this.a.q((Integer) num, yh0Var2, ujeVar);
            }
        };
        j8e j8eVar = new j8e();
        j8eVar.o = this;
        j8eVar.b = new af8((CopyOnWriteArrayList) this.c.d, 0, null, 0L);
        j8eVar.c = new eo4(this.d.c, 0, null);
        j8eVar.a = num;
        map.put(num, new s83(yh0Var, r1, j8eVar));
        Handler handler = this.i;
        handler.getClass();
        yh0Var.getClass();
        af8 af8Var = yh0Var.c;
        af8Var.getClass();
        ye8 ye8Var = new ye8();
        ye8Var.a = handler;
        ye8Var.b = j8eVar;
        ((CopyOnWriteArrayList) af8Var.d).add(ye8Var);
        Handler handler2 = this.i;
        handler2.getClass();
        eo4 eo4Var = yh0Var.d;
        eo4Var.getClass();
        co4 co4Var = new co4();
        co4Var.a = handler2;
        co4Var.b = j8eVar;
        eo4Var.c.add(co4Var);
        bqe bqeVar = this.j;
        bza bzaVar = this.g;
        swb.i(bzaVar);
        yh0Var.h(r1, bqeVar, bzaVar);
        if (!this.b.isEmpty()) {
            return;
        }
        yh0Var.b(r1);
    }
}
