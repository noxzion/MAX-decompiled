package defpackage;

/* loaded from: classes.dex */
public final class ttc {
    public final ztc a;
    public final ztc b;

    public ttc(ztc ztcVar, ztc ztcVar2) {
        this.a = ztcVar;
        this.b = ztcVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ttc.class != obj.getClass()) {
            return false;
        }
        ttc ttcVar = (ttc) obj;
        return this.a.equals(ttcVar.a) && this.b.equals(ttcVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        ztc ztcVar = this.a;
        sb.append(ztcVar);
        ztc ztcVar2 = this.b;
        if (ztcVar.equals(ztcVar2)) {
            str = "";
        } else {
            str = ", " + ztcVar2;
        }
        return wn6.l(sb, str, "]");
    }
}
