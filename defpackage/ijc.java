package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class ijc implements Iterable {
    public fjc a;
    public fjc b;
    public final WeakHashMap c = new WeakHashMap();
    public int o = 0;

    public fjc a(Object obj) {
        fjc fjcVar = this.a;
        while (fjcVar != null && !fjcVar.a.equals(obj)) {
            fjcVar = fjcVar.c;
        }
        return fjcVar;
    }

    public Object b(Object obj, Object obj2) {
        fjc fjcVarA = a(obj);
        if (fjcVarA != null) {
            return fjcVarA.b;
        }
        fjc fjcVar = new fjc(obj, obj2);
        this.o++;
        fjc fjcVar2 = this.b;
        if (fjcVar2 == null) {
            this.a = fjcVar;
            this.b = fjcVar;
            return null;
        }
        fjcVar2.c = fjcVar;
        fjcVar.o = fjcVar2;
        this.b = fjcVar;
        return null;
    }

    public Object c(Object obj) {
        fjc fjcVarA = a(obj);
        if (fjcVarA == null) {
            return null;
        }
        this.o--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((hjc) it.next()).a(fjcVarA);
            }
        }
        fjc fjcVar = fjcVarA.o;
        if (fjcVar != null) {
            fjcVar.c = fjcVarA.c;
        } else {
            this.a = fjcVarA.c;
        }
        fjc fjcVar2 = fjcVarA.c;
        if (fjcVar2 != null) {
            fjcVar2.o = fjcVar;
        } else {
            this.b = fjcVar;
        }
        fjcVarA.c = null;
        fjcVarA.o = null;
        return fjcVarA.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
    
        if (((defpackage.ejc) r6).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 1
            if (r6 != r5) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof defpackage.ijc
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            ijc r6 = (defpackage.ijc) r6
            int r1 = r5.o
            int r3 = r6.o
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r5 = r5.iterator()
            java.util.Iterator r6 = r6.iterator()
        L1b:
            r1 = r5
            ejc r1 = (defpackage.ejc) r1
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L44
            r3 = r6
            ejc r3 = (defpackage.ejc) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            java.lang.Object r1 = r1.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r3.next()
            if (r1 != 0) goto L3b
            if (r3 != 0) goto L43
        L3b:
            if (r1 == 0) goto L1b
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r5 = r1.hasNext()
            if (r5 != 0) goto L53
            ejc r6 = (defpackage.ejc) r6
            boolean r5 = r6.hasNext()
            if (r5 != 0) goto L53
            goto L54
        L53:
            r0 = r2
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ijc.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            ejc ejcVar = (ejc) it;
            if (!ejcVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) ejcVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ejc ejcVar = new ejc(this.a, this.b, 0);
        this.c.put(ejcVar, Boolean.FALSE);
        return ejcVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            ejc ejcVar = (ejc) it;
            if (!ejcVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) ejcVar.next()).toString());
            if (ejcVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
