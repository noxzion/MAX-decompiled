package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import scout.exception.ElementCreationFailedException;
import scout.exception.MissingObjectFactoryException;
import scout.exception.ObjectCreationFailedException;
import scout.exception.ObjectNullabilityException;

/* loaded from: classes2.dex */
public final class hnc {
    public final String a;
    public final List b;
    public final Map c;
    public final Map d;
    public final Map e;
    public final Set f;
    public final w4 g;
    public final List h;
    public final List i;
    public final List j;
    public final List k;
    public final int l;

    public hnc(String str, List list, Map map, Map map2, Map map3, Set set) {
        List listUnmodifiableList;
        this.a = str;
        this.b = list;
        this.c = map;
        this.d = map2;
        this.e = map3;
        this.f = set;
        this.g = swb.i ? new eh4(this, 0) : new eh4(this, 1);
        boolean zIsEmpty = list.isEmpty();
        List listUnmodifiableList2 = hw4.a;
        if (zIsEmpty) {
            listUnmodifiableList = listUnmodifiableList2;
        } else {
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (int iA = p23.A(list); iA >= 0; iA--) {
                hnc hncVar = (hnc) list.get(iA);
                if (hashSet.add(hncVar)) {
                    arrayList.add(hncVar);
                }
                for (hnc hncVar2 : hncVar.h) {
                    if (hashSet.add(hncVar2)) {
                        arrayList.add(hncVar2);
                    }
                }
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.h = listUnmodifiableList;
        List<hnc> list2 = this.b;
        if (!list2.isEmpty()) {
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (hnc hncVar3 : list2) {
                for (hnc hncVar4 : hncVar3.i) {
                    if (hashSet2.add(hncVar4)) {
                        arrayList2.add(hncVar4);
                    }
                }
                if (hashSet2.add(hncVar3)) {
                    arrayList2.add(hncVar3);
                }
            }
            listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
        }
        this.i = listUnmodifiableList2;
        List list3 = this.h;
        this.j = list3;
        this.k = listUnmodifiableList2;
        this.l = list3.size();
    }

    public static final void b(StringBuilder sb, hnc hncVar, int i) {
        sb.append('\n');
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("   ");
        }
        sb.append("⌞ " + hncVar + " (object factories: " + hncVar.c.size() + ", collection factories: " + hncVar.d.size() + ", association factories: " + hncVar.e.size() + ", allowed object overrides: " + hncVar.f.size() + ')');
        Iterator it = hncVar.j.iterator();
        while (it.hasNext()) {
            b(sb, (hnc) it.next(), i2);
        }
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nTree of scopes:");
        b(sb, this, 0);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    public final ArrayList c(Class cls) {
        hw4 hw4Var;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            int i2 = this.l;
            hw4Var = hw4.a;
            if (i >= i2) {
                break;
            }
            hnc hncVar = (hnc) this.k.get(i);
            ?? r5 = (List) hncVar.d.get(cls);
            if (r5 != 0) {
                hw4Var = r5;
            }
            int size = hw4Var.size();
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    arrayList.add(((wy6) hw4Var.get(i3)).a(hncVar.g));
                } catch (Exception e) {
                    throw new ElementCreationFailedException(cls, this, e);
                }
            }
            i++;
        }
        ?? r2 = (List) this.d.get(cls);
        if (r2 != 0) {
            hw4Var = r2;
        }
        int size2 = hw4Var.size();
        for (int i4 = 0; i4 < size2; i4++) {
            try {
                arrayList.add(((wy6) hw4Var.get(i4)).a(this.g));
            } catch (Exception e2) {
                throw new ElementCreationFailedException(cls, this, e2);
            }
        }
        arrayList.isEmpty();
        return arrayList;
    }

    public final Object d(Class cls, boolean z) {
        wy6 wy6Var = (wy6) this.c.get(cls);
        if (wy6Var != null) {
            try {
                Object objA = wy6Var.a(this.g);
                if (objA == null && z) {
                    throw new ObjectNullabilityException(cls, this);
                }
                return objA;
            } catch (Exception e) {
                throw new ObjectCreationFailedException(cls, this, e);
            }
        }
        for (int i = 0; i < this.l; i++) {
            hnc hncVar = (hnc) this.j.get(i);
            wy6 wy6Var2 = (wy6) hncVar.c.get(cls);
            if (wy6Var2 != null) {
                try {
                    Object objA2 = wy6Var2.a(hncVar.g);
                    if (objA2 == null && z) {
                        throw new ObjectNullabilityException(cls, this);
                    }
                    return objA2;
                } catch (Exception e2) {
                    throw new ObjectCreationFailedException(cls, this, e2);
                }
            }
        }
        if (z) {
            throw new MissingObjectFactoryException(cls, this);
        }
        return null;
    }

    public final String toString() {
        return wn6.l(new StringBuilder("Scope(name=\""), this.a, "\")");
    }
}
