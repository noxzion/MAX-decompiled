package defpackage;

import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class tyc implements syc, gw0 {
    public final syc a;
    public final String b;
    public final Set c;

    public tyc(syc sycVar) {
        this.a = sycVar;
        this.b = sycVar.a() + '?';
        this.c = ete.i(sycVar);
    }

    @Override // defpackage.syc
    public final String a() {
        return this.b;
    }

    @Override // defpackage.gw0
    public final Set b() {
        return this.c;
    }

    @Override // defpackage.syc
    public final boolean c() {
        return true;
    }

    @Override // defpackage.syc
    public final int d(String str) {
        return this.a.d(str);
    }

    @Override // defpackage.syc
    public final d8 e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tyc) {
            return hhd.f(this.a, ((tyc) obj).a);
        }
        return false;
    }

    @Override // defpackage.syc
    public final int f() {
        return this.a.f();
    }

    @Override // defpackage.syc
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // defpackage.syc
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // defpackage.syc
    public final List h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // defpackage.syc
    public final syc i(int i) {
        return this.a.i(i);
    }

    @Override // defpackage.syc
    public final boolean isInline() {
        return this.a.isInline();
    }

    @Override // defpackage.syc
    public final boolean j(int i) {
        return this.a.j(i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
