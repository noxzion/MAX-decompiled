package defpackage;

/* loaded from: classes2.dex */
public final class a3f {
    public final String a;
    public final f3f b;

    public a3f(f2b f2bVar) {
        this.a = (String) f2bVar.b;
        this.b = (f3f) f2bVar.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a3f.class != obj.getClass()) {
            return false;
        }
        a3f a3fVar = (a3f) obj;
        String str = a3fVar.a;
        String str2 = this.a;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        f3f f3fVar = a3fVar.b;
        f3f f3fVar2 = this.b;
        return f3fVar2 != null ? f3fVar2.equals(f3fVar) : f3fVar == null;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        f3f f3fVar = this.b;
        return iHashCode + (f3fVar != null ? f3fVar.hashCode() : 0);
    }

    public final String toString() {
        return "VideoConversionData{sourceUri='" + this.a + "', convertOptions=" + this.b + '}';
    }
}
