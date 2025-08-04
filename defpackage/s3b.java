package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class s3b implements syc {
    public final String a;
    public final r3b b;

    public s3b(String str, r3b r3bVar) {
        this.a = str;
        this.b = r3bVar;
    }

    @Override // defpackage.syc
    public final String a() {
        return this.a;
    }

    @Override // defpackage.syc
    public final boolean c() {
        return false;
    }

    @Override // defpackage.syc
    public final int d(String str) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // defpackage.syc
    public final d8 e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s3b)) {
            return false;
        }
        s3b s3bVar = (s3b) obj;
        if (hhd.f(this.a, s3bVar.a)) {
            if (hhd.f(this.b, s3bVar.b)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.syc
    public final int f() {
        return 0;
    }

    @Override // defpackage.syc
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // defpackage.syc
    public final List getAnnotations() {
        return hw4.a;
    }

    @Override // defpackage.syc
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // defpackage.syc
    public final syc i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // defpackage.syc
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.syc
    public final boolean j(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final String toString() {
        return me4.l(new StringBuilder("PrimitiveDescriptor("), this.a, ')');
    }
}
