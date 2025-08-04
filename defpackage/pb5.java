package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes2.dex */
public final class pb5 implements ys, j2e {
    public Object X;
    public Object Y;
    public Object a;
    public Object b;
    public Object c;
    public Object o;

    public pb5(gsc gscVar, f2b f2bVar, g2b g2bVar, o2b o2bVar, t97 t97Var, h2e h2eVar) {
        this.b = gscVar;
        this.c = f2bVar;
        this.o = g2bVar;
        this.X = o2bVar;
        this.a = t97Var;
        this.Y = h2eVar;
    }

    public ra0 a() {
        String strG = ((xc4) this.a) == null ? " surface" : "";
        if (((List) this.b) == null) {
            strG = strG.concat(" sharedSurfaces");
        }
        if (((Integer) this.o) == null) {
            strG = hr1.g(strG, " mirrorMode");
        }
        if (((Integer) this.X) == null) {
            strG = hr1.g(strG, " surfaceGroupId");
        }
        if (((zq4) this.Y) == null) {
            strG = hr1.g(strG, " dynamicRange");
        }
        if (strG.isEmpty()) {
            return new ra0((xc4) this.a, (List) this.b, (String) this.c, ((Integer) this.o).intValue(), ((Integer) this.X).intValue(), (zq4) this.Y);
        }
        throw new IllegalStateException("Missing required properties:".concat(strG));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x017f A[LOOP:0: B:29:0x0179->B:31:0x017f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb5.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.j2e
    public List c() {
        return myc.U(myc.L(new vqe(myc.L(new es(2, ((h2e) this.Y).a()), new f2e(this, 0)), new f2e(this, 1)), new u1c(14)));
    }

    public void d() {
        ((le4) this.b).a = -1L;
        ((le4) this.c).a = -1L;
        ((le4) this.o).a = -1L;
        ((le4) this.X).a = -1L;
    }

    public e2e e(tf3 tf3Var, String str) {
        String strJ = tf3Var.j();
        ArrayList arrayList = new ArrayList();
        ii3 ii3VarH = tf3Var.h();
        String strA = ii3VarH != null ? ii3VarH.a() : null;
        if (strA != null) {
            arrayList.add(strA);
        }
        return ((f2b) this.c).f(tf3Var.n(), arrayList, strJ, str, tf3Var.q(((j2b) ((g2b) this.o)).a.p(), fj0.c), ((o2b) this.X).b(tf3Var.n()), ((ywc) ((t97) this.a).getValue()).a(tf3Var.n()));
    }

    @Override // defpackage.j2e
    public List g(final String str) {
        final int i = 0;
        sg5 sg5VarL = myc.L(myc.L(new es(2, ((h2e) this.Y).a()), new f2e(this, 3)), new u16(this) { // from class: g2e
            public final /* synthetic */ pb5 b;

            {
                this.b = this;
            }

            @Override // defpackage.u16
            public final Object invoke(Object obj) {
                tf3 tf3Var = (tf3) obj;
                switch (i) {
                    case 0:
                        return Boolean.valueOf(((gsc) this.b.b).g(tf3Var, str));
                    case 1:
                        return ((gsc) this.b.b).b(tf3Var, str);
                    default:
                        return this.b.e(tf3Var, str);
                }
            }
        });
        final int i2 = 1;
        sg5 sg5VarQ = myc.Q(new vqe(sg5VarL, new u16(this) { // from class: g2e
            public final /* synthetic */ pb5 b;

            {
                this.b = this;
            }

            @Override // defpackage.u16
            public final Object invoke(Object obj) {
                tf3 tf3Var = (tf3) obj;
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(((gsc) this.b.b).g(tf3Var, str));
                    case 1:
                        return ((gsc) this.b.b).b(tf3Var, str);
                    default:
                        return this.b.e(tf3Var, str);
                }
            }
        }), new u1c(15));
        final int i3 = 2;
        return myc.U(new vqe(sg5VarQ, new u16(this) { // from class: g2e
            public final /* synthetic */ pb5 b;

            {
                this.b = this;
            }

            @Override // defpackage.u16
            public final Object invoke(Object obj) {
                tf3 tf3Var = (tf3) obj;
                switch (i3) {
                    case 0:
                        return Boolean.valueOf(((gsc) this.b.b).g(tf3Var, str));
                    case 1:
                        return ((gsc) this.b.b).b(tf3Var, str);
                    default:
                        return this.b.e(tf3Var, str);
                }
            }
        }));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    @Override // defpackage.ys
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.at l(defpackage.gs4 r9, android.os.Looper r10, defpackage.zs r11, defpackage.s93 r12) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb5.l(gs4, android.os.Looper, zs, s93):at");
    }

    @Override // defpackage.j2e
    public List m(LinkedHashSet linkedHashSet) {
        return myc.U(new vqe(myc.L(new es(2, ((h2e) this.Y).a()), new lxc(linkedHashSet, 4, this)), new f2e(this, 2)));
    }

    public pb5(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.o = t97Var4;
        this.X = t97Var5;
        this.Y = t97Var6;
    }
}
