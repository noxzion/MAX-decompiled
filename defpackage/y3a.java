package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import one.me.sdk.arch.Widget;

/* loaded from: classes.dex */
public final class y3a extends v24 {
    public static final /* synthetic */ k77[] f;
    public final t97 a;
    public boolean b = true;
    public final LinkedList c = new LinkedList();
    public final x3a d = new x3a(0, false);
    public e3 e;

    static {
        hc9 hc9Var = new hc9(y3a.class, "router", "getRouter()Lone/me/sdk/arch/rootcontroller/RouterWrapper;");
        m7c.a.getClass();
        f = new k77[]{hc9Var};
    }

    public y3a(t97 t97Var) {
        this.a = t97Var;
    }

    @Override // defpackage.v24
    public final ArrayList a() {
        ArrayList arrayListE = f().C().e();
        ArrayList arrayList = new ArrayList(q23.H(arrayListE, 10));
        Iterator it = arrayListE.iterator();
        while (it.hasNext()) {
            arrayList.add(new w3a((vgc) it.next()));
        }
        return arrayList;
    }

    @Override // defpackage.v24
    public final int b() {
        if (!this.b) {
            return f().C().a.a.size();
        }
        List listE = this.c;
        if (listE.isEmpty()) {
            listE = f().C().e();
        }
        return listE.size();
    }

    @Override // defpackage.v24
    public final void c(j34 j34Var) {
        vgc vgcVarD = d(j34Var, !a().isEmpty());
        if (this.b) {
            this.c.add(vgcVarD);
            return;
        }
        f().C().R(vgcVarD);
        e3 e3Var = this.e;
        if (e3Var != null) {
            ((pv3) ((t97) e3Var.a).getValue()).getClass();
        }
    }

    public final vgc d(j34 j34Var, boolean z) {
        vgc vgcVarF = n06.f((Widget) j34Var.f.a(), null, null);
        vgcVarF.d(j34Var.a);
        if (z) {
            h34 h34Var = h34.c;
            h34 h34Var2 = j34Var.e;
            if (h34Var2 != h34Var) {
                Object objInvoke = h34Var2.a.invoke();
                wr3 wr3VarE = objInvoke instanceof wr3 ? (wr3) objInvoke : null;
                if (wr3VarE == null) {
                    wr3VarE = e();
                }
                vgcVarF.c(wr3VarE);
                Object objInvoke2 = h34Var2.b.invoke();
                wr3 wr3VarE2 = objInvoke2 instanceof wr3 ? (wr3) objInvoke2 : null;
                if (wr3VarE2 == null) {
                    wr3VarE2 = e();
                }
                vgcVarF.a(wr3VarE2);
            }
        }
        return vgcVarF;
    }

    public final ch e() {
        return ((kb5) ((jb5) this.a.getValue())).t() ? new pw7(0) : new wj6(0);
    }

    public final ygc f() {
        return this.d.z(f[0]);
    }

    public final void g(s16 s16Var) {
        this.b = true;
        s16Var.invoke();
        this.b = false;
        LinkedList linkedList = this.c;
        if (linkedList.isEmpty()) {
            return;
        }
        ArrayList arrayListE = f().C().e();
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (!((Widget) ((vgc) obj).a).getE0()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayListI0 = o23.i0(arrayListE, arrayList);
        ArrayList arrayListE2 = f().S().e();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : linkedList) {
            if (((Widget) ((vgc) obj2).a).getE0()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayListI02 = o23.i0(arrayListE2, arrayList2);
        linkedList.clear();
        f().S().P(arrayListI02, null);
        sgc sgcVarC = f().C();
        vgc vgcVar = (vgc) o23.f0(arrayListI0);
        sgcVarC.P(arrayListI0, vgcVar != null ? vgcVar.b() : null);
    }
}
