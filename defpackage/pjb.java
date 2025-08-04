package defpackage;

/* loaded from: classes.dex */
public final class pjb {
    public final Class a;
    public final Class b;

    public pjb(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static pjb a(Class cls) {
        return new pjb(ojb.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pjb.class != obj.getClass()) {
            return false;
        }
        pjb pjbVar = (pjb) obj;
        if (this.b.equals(pjbVar.b)) {
            return this.a.equals(pjbVar.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == ojb.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
