package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import ru.ok.messages.media.mediabar.ActLocalMedias;

/* loaded from: classes2.dex */
public final class vd9 extends u2 implements nwc, mwc {
    public final pwc A0;
    public final bf5 B0;
    public final f94 C0;
    public final g15 D0;
    public final boolean E0;
    public final boolean F0;
    public pn1 G0;
    public pn1 H0;
    public tk7 X;
    public final n2f Y;
    public List Z;
    public final nd9 c;
    public ol7 o;
    public long w0;
    public f3f x0;
    public kpa y0;
    public final bd z0;

    public vd9(ze9 ze9Var, nd9 nd9Var, boolean z, boolean z2, bd bdVar, pwc pwcVar, mg5 mg5Var, f94 f94Var, g15 g15Var, n2f n2fVar) {
        super(0, ze9Var);
        this.c = nd9Var;
        this.E0 = z;
        this.F0 = z2;
        this.A0 = pwcVar;
        this.z0 = bdVar;
        this.B0 = mg5Var;
        this.C0 = f94Var;
        this.D0 = g15Var;
        this.Y = n2fVar;
        ze9Var.t(this);
        nl7 nl7Var = new nl7();
        nl7Var.b = false;
        nl7Var.d = z;
        nl7Var.e = false;
        nl7Var.a();
        nl7Var.j = qjb.P_2160;
        nl7Var.l = 0;
        nl7Var.p = false;
        if (pwcVar.l == 2) {
            nl7Var.b = false;
        }
        ol7 ol7Var = new ol7(nl7Var);
        this.o = ol7Var;
        ze9Var.A(ol7Var);
    }

    @Override // defpackage.nwc
    public final void B1(Set set) {
        f2(new od9(this, 4));
    }

    public final boolean Z1() {
        tk7 tk7Var = this.X;
        return (tk7Var == null || tk7Var.a != 1 || tk7Var.d()) ? false : true;
    }

    public final void a2(tk7 tk7Var) {
        int i = 4;
        int i2 = 14;
        int i3 = 2;
        int i4 = 1;
        udd.p("vd9", "setLocalMedia: %s", tk7Var.c);
        this.X = tk7Var;
        this.y0 = this.A0.e(tk7Var);
        tic.b(this.G0);
        tic.b(this.H0);
        if (tk7Var.b()) {
            f2(new od9(this, i3));
            udd.q("vd9", "setupVideoLocalMedia");
            tic.b(this.G0);
            if (!((tk7Var instanceof mz) && r1g.p(((mz) tk7Var).y0.r)) && this.F0) {
                f2(new sr1(14));
                udd.q("vd9", "initVideoLocalMedias");
                mhd mhdVar = new mhd(new mv9(1, new qd9(this, i4)).m(cnc.a()).i(de.a()), new qd9(this, i), i3);
                f5 f5Var = new f5(i2, this);
                pn1 pn1Var = new pn1(z3d.j, 2, z3d.k);
                Objects.requireNonNull(pn1Var, "observer is null");
                try {
                    mhdVar.k(new i73(pn1Var, 7, f5Var));
                    this.G0 = pn1Var;
                } catch (NullPointerException e) {
                    throw e;
                } catch (Throwable th) {
                    ek8.a0(th);
                    NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                    nullPointerException.initCause(th);
                    throw nullPointerException;
                }
            } else {
                udd.q("vd9", "localMedia instanceof EditAttachLocalMedia -> can't edit video -> hide controls");
                f2(new sr1(13));
            }
        } else if (tk7Var.a != 1 || tk7Var.d()) {
            f2(new sr1(12));
        } else {
            f2(new od9(this, 3));
            f2(new od9(this, 5));
            f2(new od9(this, i4));
            f2(new od9(this, 0));
        }
        f2(new od9(this, i));
    }

    public final void b2(Uri uri, File file, Uri uri2, File file2, jw3 jw3Var) {
        int i = 21;
        udd.q("vd9", "startCrop()");
        kpa kpaVar = this.y0;
        Uri uri3 = kpaVar != null ? kpaVar.X : null;
        if (uri3 == null) {
            ((ActLocalMedias) this.c).r0(uri, file, uri2, file2, jw3Var);
            return;
        }
        udd.q("vd9", "startCrop() media has overlay, processing");
        f94 f94Var = this.C0;
        f94Var.getClass();
        new o73(new dhd[]{new mv9(1, new xz(f94Var, uri, uri3, i)), uri2 != null ? new mv9(1, new xz(f94Var, uri2, uri3, i)) : dhd.g(Uri.EMPTY)}, 6, new mb1(11, new dd9(5))).k(new pn1(new xz(this, file, file2, 20), 2, new qd9(this, 3)));
    }

    public final void c2() {
        Set set;
        tk7 tk7Var = this.X;
        if (tk7Var == null) {
            return;
        }
        boolean zB = tk7Var.b();
        pwc pwcVar = this.A0;
        if (zB) {
            if (pwcVar.j(this.X)) {
                pwcVar.r(this.X);
                return;
            } else {
                e2();
                return;
            }
        }
        tk7 tk7Var2 = this.X;
        if (tk7Var2.a != 1) {
            pwcVar.r(tk7Var2);
            return;
        }
        if (!pwcVar.j(tk7Var2)) {
            pwcVar.r(this.X);
            return;
        }
        rwc rwcVarH = pwcVar.h(this.X);
        if (rwcVarH != null) {
            rwcVarH.f = false;
        }
        pwcVar.n();
        if (rwcVarH == null || (set = pwcVar.e) == null) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            try {
                ((d66) it.next()).a(rwcVarH);
            } catch (Throwable th) {
                throw new RuntimeException(th);
            }
        }
    }

    public final void d2() {
        tk7 tk7Var = this.X;
        kpa kpaVar = this.y0;
        pwc pwcVar = this.A0;
        pwcVar.a(tk7Var, pwcVar.a.size());
        rwc rwcVarH = pwcVar.h(tk7Var);
        if (rwcVarH != null) {
            rwcVarH.c = kpaVar;
        }
        pwcVar.b.put(Long.valueOf(tk7Var.b), kpaVar);
        pwcVar.m(rwcVarH);
    }

    public final void e2() {
        Object next;
        f3f f3fVar = this.x0;
        pwc pwcVar = this.A0;
        if (f3fVar == null) {
            pwcVar.q(this.X, null);
            return;
        }
        List list = this.Z;
        if (list == null) {
            next = null;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                next = it.next();
                try {
                    if (((rjb) next).a == this.x0.a) {
                        break;
                    }
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
            }
            next = null;
        }
        rjb rjbVar = (rjb) next;
        if (rjbVar == null || rjbVar.f) {
            f3f f3fVar2 = this.x0;
            if (f3fVar2.b == 0.0f && f3fVar2.c == 1.0f && !f3fVar2.d) {
                pwcVar.q(this.X, null);
                return;
            }
        }
        pwcVar.q(this.X, this.x0);
    }

    public final void f2(t26 t26Var) {
        ol7 ol7Var = this.o;
        nl7 nl7Var = new nl7();
        nl7Var.a = ol7Var.a;
        nl7Var.b = ol7Var.b;
        nl7Var.c = ol7Var.c;
        nl7Var.d = ol7Var.o;
        nl7Var.e = ol7Var.X;
        nl7Var.f = ol7Var.Y;
        nl7Var.g = ol7Var.Z;
        nl7Var.h = ol7Var.w0;
        nl7Var.i = ol7Var.x0;
        nl7Var.j = ol7Var.y0;
        nl7Var.k = ol7Var.z0;
        nl7Var.l = ol7Var.A0;
        nl7Var.m = ol7Var.B0;
        nl7Var.n = ol7Var.C0;
        nl7Var.o = ol7Var.D0;
        nl7Var.p = ol7Var.E0;
        nl7Var.q = ol7Var.F0;
        nl7 nl7Var2 = (nl7) t26Var.apply(nl7Var);
        nl7Var2.getClass();
        ol7 ol7Var2 = new ol7(nl7Var2);
        if (ol7Var2.equals(this.o)) {
            return;
        }
        udd.p("vd9", "updateViewState: %s", this.o);
        this.o = ol7Var2;
        ((ze9) ((ge9) this.b)).A(ol7Var2);
    }

    @Override // defpackage.mwc
    public final void s1(rwc rwcVar) {
        f2(new od9(this, 0));
        f2(new od9(this, 1));
        f2(new od9(this, 5));
    }
}
