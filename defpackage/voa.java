package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.provider.ContactsContract;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class voa implements noa, pp7 {
    public final t97 X;
    public final t97 Y;
    public final CopyOnWriteArraySet Z = new CopyOnWriteArraySet();
    public final Context a;
    public final tt0 b;
    public final g15 c;
    public final t97 o;
    public final AtomicInteger w0;
    public final grd x0;
    public final ContextScope y0;
    public boolean z0;

    public voa(Context context, t97 t97Var, t97 t97Var2, t97 t97Var3, tt0 tt0Var, pae paeVar, g15 g15Var) {
        this.a = context;
        this.b = tt0Var;
        this.c = g15Var;
        this.o = t97Var;
        this.X = t97Var2;
        this.Y = t97Var3;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.w0 = atomicInteger;
        grd grdVarA = hrd.a(Integer.valueOf(atomicInteger.get()));
        this.x0 = grdVarA;
        ContextScope contextScopeA = n1g.a(new s15(((n3a) paeVar).d().e(1, "phonebook", 1, 1)).plus(new qj(this)));
        this.y0 = contextScopeA;
        d();
        u09 u09Var = new u09(grdVarA, 13);
        int i = zp4.o;
        ez3.N(new ck5(vx3.M(u09Var, mt0.P(5, eq4.SECONDS)), new poa(this, null), 5), contextScopeA);
    }

    public static final ioa b(voa voaVar, ioa ioaVar, List list) {
        Object next;
        voaVar.getClass();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (hhd.f(ioaVar.X, ((ioa) next).X)) {
                break;
            }
        }
        return (ioa) next;
    }

    @Override // defpackage.pp7
    public final void a() {
        n1g.c(this.y0, null);
    }

    public final void c() {
        Object value;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "Phonebook", "call checkUpdates from: ".concat(jjd.Q(new RuntimeException())), null);
        }
        grd grdVar = this.x0;
        do {
            value = grdVar.getValue();
            ((Number) value).intValue();
        } while (!grdVar.b(value, Integer.valueOf(this.w0.incrementAndGet())));
    }

    public final void d() {
        if (!((qna) ((zz9) this.X.getValue()).a.getValue()).b(qna.f)) {
            udd.q("Phonebook", "subscribeOnSystemChanges: no permissions, return");
        } else {
            if (this.z0) {
                return;
            }
            this.z0 = true;
            this.a.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new bx3(this, new Handler(Looper.getMainLooper())));
        }
    }
}
