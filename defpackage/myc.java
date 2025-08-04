package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class myc extends nyc {
    public static int J(dyc dycVar) {
        Iterator it = dycVar.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                p23.F();
                throw null;
            }
        }
        return i;
    }

    public static dyc K(dyc dycVar, int i) {
        if (i >= 0) {
            return i == 0 ? dycVar : dycVar instanceof ip4 ? ((ip4) dycVar).b(i) : new hp4(dycVar, i, 0);
        }
        throw new IllegalArgumentException(rf0.f(i, "Requested element count ", " is less than zero.").toString());
    }

    public static sg5 L(dyc dycVar, u16 u16Var) {
        return new sg5(dycVar, true, u16Var);
    }

    public static sg5 M(dyc dycVar, u16 u16Var) {
        return new sg5(dycVar, false, u16Var);
    }

    public static Object N(vqe vqeVar) {
        Iterator it = vqeVar.a.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        return vqeVar.b.invoke(it.next());
    }

    public static Object O(dyc dycVar) {
        Iterator it = dycVar.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static final xi5 P(dyc dycVar, u16 u16Var) {
        if (!(dycVar instanceof vqe)) {
            return new xi5(dycVar, x51.y0, u16Var);
        }
        vqe vqeVar = (vqe) dycVar;
        return new xi5(vqeVar.a, vqeVar.b, u16Var);
    }

    public static sg5 Q(dyc dycVar, u16 u16Var) {
        return M(new vqe(dycVar, u16Var), x51.z0);
    }

    public static vqe R(dyc dycVar, u16 u16Var) {
        return new vqe(dycVar, new c0(8, u16Var));
    }

    public static dyc S(dyc dycVar, int i) {
        if (i >= 0) {
            return i == 0 ? pw4.a : dycVar instanceof ip4 ? ((ip4) dycVar).a(i) : new hp4(dycVar, i, 1);
        }
        throw new IllegalArgumentException(rf0.f(i, "Requested element count ", " is less than zero.").toString());
    }

    public static void T(dyc dycVar, Collection collection) {
        Iterator it = dycVar.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    public static List U(dyc dycVar) {
        Iterator it = dycVar.iterator();
        if (!it.hasNext()) {
            return hw4.a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return Collections.singletonList(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
