package defpackage;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.internal.CameraUseCaseAdapter$CameraException;
import com.google.firebase.components.DependencyException;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public final class uwb implements f83 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009d A[Catch: NumberFormatException -> 0x0053, TRY_LEAVE, TryCatch #1 {NumberFormatException -> 0x0053, blocks: (B:9:0x002d, B:40:0x007f, B:41:0x0089, B:42:0x0093, B:43:0x009d, B:18:0x0049, B:23:0x0055, B:26:0x005f, B:29:0x0069), top: B:88:0x002d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public uwb(defpackage.xwb r17, org.webrtc.StatsReport[] r18) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 567
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uwb.<init>(xwb, org.webrtc.StatsReport[]):void");
    }

    @Override // defpackage.f83
    public Object a(Class cls) {
        if (!((Set) this.b).contains(pjb.a(cls))) {
            throw new DependencyException("Attempting to request an undeclared dependency " + cls + ".");
        }
        Object objA = ((f83) this.f).a(cls);
        if (!cls.equals(cjb.class)) {
            return objA;
        }
        return new gcc();
    }

    @Override // defpackage.f83
    public Set b(pjb pjbVar) {
        if (((Set) this.d).contains(pjbVar)) {
            return ((f83) this.f).b(pjbVar);
        }
        throw new DependencyException("Attempting to request an undeclared dependency Set<" + pjbVar + ">.");
    }

    @Override // defpackage.f83
    public jib c(Class cls) {
        return e(pjb.a(cls));
    }

    @Override // defpackage.f83
    public jib d(pjb pjbVar) {
        if (((Set) this.e).contains(pjbVar)) {
            return ((f83) this.f).d(pjbVar);
        }
        throw new DependencyException("Attempting to request an undeclared dependency Provider<Set<" + pjbVar + ">>.");
    }

    @Override // defpackage.f83
    public jib e(pjb pjbVar) {
        if (((Set) this.c).contains(pjbVar)) {
            return ((f83) this.f).e(pjbVar);
        }
        throw new DependencyException("Attempting to request an undeclared dependency Provider<" + pjbVar + ">.");
    }

    @Override // defpackage.f83
    public Object f(pjb pjbVar) {
        if (((Set) this.b).contains(pjbVar)) {
            return ((f83) this.f).f(pjbVar);
        }
        throw new DependencyException("Attempting to request an undeclared dependency " + pjbVar + ".");
    }

    public long g(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            ((xwb) this.b).logException("RTCDeprecatedStat", "stat.parse", e);
            return -1L;
        }
    }

    public void h(qb7 qb7Var, ybf ybfVar, List list, List list2, ope opeVar) {
        synchronized (this.b) {
            try {
                e07.k(!list2.isEmpty());
                this.f = opeVar;
                nc7 nc7VarC = qb7Var.c();
                sb7 sb7VarK = k(nc7VarC);
                if (sb7VarK == null) {
                    return;
                }
                Set set = (Set) ((HashMap) this.d).get(sb7VarK);
                ope opeVar2 = (ope) this.f;
                if (opeVar2 == null || opeVar2.b != 2) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        qb7 qb7Var2 = (qb7) ((HashMap) this.c).get((v90) it.next());
                        qb7Var2.getClass();
                        if (!qb7Var2.equals(qb7Var) && !qb7Var2.e().isEmpty()) {
                            throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                        }
                    }
                }
                try {
                    ev1 ev1Var = qb7Var.c;
                    synchronized (ev1Var.A0) {
                        ev1Var.x0 = ybfVar;
                    }
                    ev1 ev1Var2 = qb7Var.c;
                    synchronized (ev1Var2.A0) {
                        ev1Var2.y0 = list;
                    }
                    synchronized (qb7Var.a) {
                        qb7Var.c.c(list2);
                    }
                    if (nc7VarC.R().d.a(ob7.o)) {
                        n(nc7VarC);
                    }
                } catch (CameraUseCaseAdapter$CameraException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public va0 i() {
        String strG = ((Size) this.b) == null ? " resolution" : "";
        if (((zq4) this.c) == null) {
            strG = strG.concat(" dynamicRange");
        }
        if (((Range) this.d) == null) {
            strG = hr1.g(strG, " expectedFrameRateRange");
        }
        if (((Boolean) this.f) == null) {
            strG = hr1.g(strG, " zslDisabled");
        }
        if (strG.isEmpty()) {
            return new va0((Size) this.b, (zq4) this.c, (Range) this.d, (ia3) this.e, ((Boolean) this.f).booleanValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(strG));
    }

    public qb7 j(nc7 nc7Var, ev1 ev1Var) {
        synchronized (this.b) {
            try {
                e07.j("LifecycleCamera already exists for the given LifecycleOwner and set of cameras", ((HashMap) this.c).get(new v90(nc7Var, ev1Var.X)) == null);
                qb7 qb7Var = new qb7(nc7Var, ev1Var);
                if (((ArrayList) ev1Var.w()).isEmpty()) {
                    qb7Var.i();
                }
                if (nc7Var.R().d == ob7.a) {
                    return qb7Var;
                }
                m(qb7Var);
                return qb7Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public sb7 k(nc7 nc7Var) {
        synchronized (this.b) {
            try {
                for (sb7 sb7Var : ((HashMap) this.d).keySet()) {
                    if (nc7Var.equals(sb7Var.b)) {
                        return sb7Var;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean l(nc7 nc7Var) {
        synchronized (this.b) {
            try {
                sb7 sb7VarK = k(nc7Var);
                if (sb7VarK == null) {
                    return false;
                }
                Iterator it = ((Set) ((HashMap) this.d).get(sb7VarK)).iterator();
                while (it.hasNext()) {
                    qb7 qb7Var = (qb7) ((HashMap) this.c).get((v90) it.next());
                    qb7Var.getClass();
                    if (!qb7Var.e().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m(qb7 qb7Var) {
        synchronized (this.b) {
            try {
                nc7 nc7VarC = qb7Var.c();
                ev1 ev1Var = qb7Var.c;
                v90 v90Var = new v90(nc7VarC, ev1.t(ev1Var.G0, ev1Var.H0));
                sb7 sb7VarK = k(nc7VarC);
                Set hashSet = sb7VarK != null ? (Set) ((HashMap) this.d).get(sb7VarK) : new HashSet();
                hashSet.add(v90Var);
                ((HashMap) this.c).put(v90Var, qb7Var);
                if (sb7VarK == null) {
                    sb7 sb7Var = new sb7(nc7VarC, this);
                    ((HashMap) this.d).put(sb7Var, hashSet);
                    nc7VarC.R().a(sb7Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n(nc7 nc7Var) {
        synchronized (this.b) {
            try {
                if (l(nc7Var)) {
                    if (((ArrayDeque) this.e).isEmpty()) {
                        ((ArrayDeque) this.e).push(nc7Var);
                    } else {
                        ope opeVar = (ope) this.f;
                        if (opeVar == null || opeVar.b != 2) {
                            nc7 nc7Var2 = (nc7) ((ArrayDeque) this.e).peek();
                            if (!nc7Var.equals(nc7Var2)) {
                                p(nc7Var2);
                                ((ArrayDeque) this.e).remove(nc7Var);
                                ((ArrayDeque) this.e).push(nc7Var);
                            }
                        }
                    }
                    s(nc7Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o(nc7 nc7Var) {
        synchronized (this.b) {
            try {
                ((ArrayDeque) this.e).remove(nc7Var);
                p(nc7Var);
                if (!((ArrayDeque) this.e).isEmpty()) {
                    s((nc7) ((ArrayDeque) this.e).peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void p(nc7 nc7Var) {
        synchronized (this.b) {
            try {
                sb7 sb7VarK = k(nc7Var);
                if (sb7VarK == null) {
                    return;
                }
                Iterator it = ((Set) ((HashMap) this.d).get(sb7VarK)).iterator();
                while (it.hasNext()) {
                    qb7 qb7Var = (qb7) ((HashMap) this.c).get((v90) it.next());
                    qb7Var.getClass();
                    qb7Var.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q(List list) {
        synchronized (this.b) {
            Iterator it = ((HashMap) this.c).keySet().iterator();
            while (it.hasNext()) {
                qb7 qb7Var = (qb7) ((HashMap) this.c).get((v90) it.next());
                boolean z = !qb7Var.e().isEmpty();
                synchronized (qb7Var.a) {
                    ArrayList arrayList = new ArrayList(list);
                    arrayList.retainAll(qb7Var.c.w());
                    qb7Var.c.z(arrayList);
                }
                if (z && qb7Var.e().isEmpty()) {
                    o(qb7Var.c());
                }
            }
        }
    }

    public void r() {
        synchronized (this.b) {
            Iterator it = ((HashMap) this.c).keySet().iterator();
            while (it.hasNext()) {
                qb7 qb7Var = (qb7) ((HashMap) this.c).get((v90) it.next());
                synchronized (qb7Var.a) {
                    ev1 ev1Var = qb7Var.c;
                    ev1Var.z((ArrayList) ev1Var.w());
                }
                o(qb7Var.c());
            }
        }
    }

    public void s(nc7 nc7Var) {
        synchronized (this.b) {
            try {
                Iterator it = ((Set) ((HashMap) this.d).get(k(nc7Var))).iterator();
                while (it.hasNext()) {
                    qb7 qb7Var = (qb7) ((HashMap) this.c).get((v90) it.next());
                    qb7Var.getClass();
                    if (!qb7Var.e().isEmpty()) {
                        qb7Var.q();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder(super.toString());
                sb.append('\n');
                for (Field field : uwb.class.getDeclaredFields()) {
                    try {
                        sb.append(field.getName());
                        sb.append('=');
                        sb.append(field.get(this));
                        sb.append('\n');
                    } catch (IllegalAccessException e) {
                        sb.append("\nCaught ");
                        sb.append(e.getMessage());
                        sb.append('\n');
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public uwb(t73 t73Var, f83 f83Var) {
        this.a = 3;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (oe4 oe4Var : t73Var.c) {
            int i = oe4Var.c;
            boolean z = i == 0;
            int i2 = oe4Var.b;
            pjb pjbVar = oe4Var.a;
            if (z) {
                if (i2 == 2) {
                    hashSet4.add(pjbVar);
                } else {
                    hashSet.add(pjbVar);
                }
            } else if (i == 2) {
                hashSet3.add(pjbVar);
            } else if (i2 == 2) {
                hashSet5.add(pjbVar);
            } else {
                hashSet2.add(pjbVar);
            }
        }
        if (!t73Var.g.isEmpty()) {
            hashSet.add(pjb.a(cjb.class));
        }
        this.b = Collections.unmodifiableSet(hashSet);
        this.c = Collections.unmodifiableSet(hashSet2);
        Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = f83Var;
    }

    public uwb(int i) {
        this.a = i;
        switch (i) {
            case 2:
                this.b = new Object();
                this.c = new HashMap();
                this.d = new HashMap();
                this.e = new ArrayDeque();
                break;
        }
    }
}
