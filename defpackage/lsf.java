package defpackage;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* loaded from: classes.dex */
public class lsf {
    public static final nsf b;
    public final nsf a;

    static {
        b = (Build.VERSION.SDK_INT >= 30 ? new dsf() : new csf()).b().a.a().a.b().a.c();
    }

    public lsf(nsf nsfVar) {
        this.a = nsfVar;
    }

    public nsf a() {
        return this.a;
    }

    public nsf b() {
        return this.a;
    }

    public nsf c() {
        return this.a;
    }

    public void d(View view) {
    }

    public ri4 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lsf)) {
            return false;
        }
        lsf lsfVar = (lsf) obj;
        return n() == lsfVar.n() && m() == lsfVar.m() && Objects.equals(j(), lsfVar.j()) && Objects.equals(h(), lsfVar.h()) && Objects.equals(e(), lsfVar.e());
    }

    public qy6 f(int i) {
        return qy6.e;
    }

    public qy6 g() {
        return j();
    }

    public qy6 h() {
        return qy6.e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(n()), Boolean.valueOf(m()), j(), h(), e());
    }

    public qy6 i() {
        return j();
    }

    public qy6 j() {
        return qy6.e;
    }

    public qy6 k() {
        return j();
    }

    public nsf l(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public boolean o(int i) {
        return true;
    }

    public void p(qy6[] qy6VarArr) {
    }

    public void q(nsf nsfVar) {
    }
}
