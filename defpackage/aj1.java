package defpackage;

import android.content.Intent;
import android.graphics.Point;
import androidx.recyclerview.widget.b;
import java.util.LinkedHashMap;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.video.CameraManager;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class aj1 extends taf {
    public final t0c A0;
    public final grd B0;
    public final r7e C0;
    public final r7e D0;
    public final r7e E0;
    public final r7e F0;
    public final t0c G0;
    public final grd H0;
    public final grd I0;
    public final grd J0;
    public final t0c K0;
    public final grd L0;
    public final grd M0;
    public final grd N0;
    public final t0c O0;
    public final r7e P0;
    public final l05 Q0;
    public final t0c R0;
    public final t97 S0;
    public final t97 T0;
    public final kv2 X;
    public final xk1 Y;
    public final yl1 Z;
    public final fna b;
    public final po1 c;
    public final tz0 o;
    public final l11 w0;
    public final ync x0;
    public final t97 y0;
    public final t97 z0;

    public aj1(t97 t97Var, fna fnaVar, po1 po1Var, tz0 tz0Var, kv2 kv2Var, xk1 xk1Var, yl1 yl1Var, l11 l11Var, ync yncVar, t97 t97Var2) {
        int i = 29;
        final int i2 = 1;
        final int i3 = 4;
        final int i4 = 3;
        final int i5 = 2;
        final int i6 = 0;
        t97 t97Var3 = mqc.l;
        this.b = fnaVar;
        this.c = po1Var;
        this.o = tz0Var;
        this.X = kv2Var;
        this.Y = xk1Var;
        this.Z = yl1Var;
        this.w0 = l11Var;
        this.x0 = yncVar;
        this.y0 = t97Var2;
        this.z0 = t97Var;
        t0c t0cVar = po1Var.o;
        this.A0 = t0cVar;
        grd grdVarA = hrd.a(new u81());
        this.B0 = grdVarA;
        this.C0 = new r7e(new s16(this) { // from class: ci1
            public final /* synthetic */ aj1 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        return Boolean.valueOf(((kb5) ((jb5) this.b.y0.getValue())).r());
                    case 1:
                        kb5 kb5Var = (kb5) ((jb5) this.b.y0.getValue());
                        kb5Var.getClass();
                        return Boolean.valueOf(kb5Var.m(PmsKey.gsse, false));
                    case 2:
                        kb5 kb5Var2 = (kb5) ((jb5) this.b.y0.getValue());
                        kb5Var2.getClass();
                        return Boolean.valueOf(kb5Var2.m(PmsKey.sse, false));
                    case 3:
                        kb5 kb5Var3 = (kb5) ((jb5) this.b.y0.getValue());
                        kb5Var3.getClass();
                        return Boolean.valueOf(kb5Var3.m(PmsKey.grse, false));
                    default:
                        int i7 = this.b.x0.e ? 6 : 8;
                        b bVar = new b();
                        bVar.setMaxRecycledViews(1, i7);
                        return bVar;
                }
            }
        });
        this.D0 = new r7e(new s16(this) { // from class: ci1
            public final /* synthetic */ aj1 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(((kb5) ((jb5) this.b.y0.getValue())).r());
                    case 1:
                        kb5 kb5Var = (kb5) ((jb5) this.b.y0.getValue());
                        kb5Var.getClass();
                        return Boolean.valueOf(kb5Var.m(PmsKey.gsse, false));
                    case 2:
                        kb5 kb5Var2 = (kb5) ((jb5) this.b.y0.getValue());
                        kb5Var2.getClass();
                        return Boolean.valueOf(kb5Var2.m(PmsKey.sse, false));
                    case 3:
                        kb5 kb5Var3 = (kb5) ((jb5) this.b.y0.getValue());
                        kb5Var3.getClass();
                        return Boolean.valueOf(kb5Var3.m(PmsKey.grse, false));
                    default:
                        int i7 = this.b.x0.e ? 6 : 8;
                        b bVar = new b();
                        bVar.setMaxRecycledViews(1, i7);
                        return bVar;
                }
            }
        });
        this.E0 = new r7e(new s16(this) { // from class: ci1
            public final /* synthetic */ aj1 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        return Boolean.valueOf(((kb5) ((jb5) this.b.y0.getValue())).r());
                    case 1:
                        kb5 kb5Var = (kb5) ((jb5) this.b.y0.getValue());
                        kb5Var.getClass();
                        return Boolean.valueOf(kb5Var.m(PmsKey.gsse, false));
                    case 2:
                        kb5 kb5Var2 = (kb5) ((jb5) this.b.y0.getValue());
                        kb5Var2.getClass();
                        return Boolean.valueOf(kb5Var2.m(PmsKey.sse, false));
                    case 3:
                        kb5 kb5Var3 = (kb5) ((jb5) this.b.y0.getValue());
                        kb5Var3.getClass();
                        return Boolean.valueOf(kb5Var3.m(PmsKey.grse, false));
                    default:
                        int i7 = this.b.x0.e ? 6 : 8;
                        b bVar = new b();
                        bVar.setMaxRecycledViews(1, i7);
                        return bVar;
                }
            }
        });
        this.F0 = new r7e(new s16(this) { // from class: ci1
            public final /* synthetic */ aj1 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return Boolean.valueOf(((kb5) ((jb5) this.b.y0.getValue())).r());
                    case 1:
                        kb5 kb5Var = (kb5) ((jb5) this.b.y0.getValue());
                        kb5Var.getClass();
                        return Boolean.valueOf(kb5Var.m(PmsKey.gsse, false));
                    case 2:
                        kb5 kb5Var2 = (kb5) ((jb5) this.b.y0.getValue());
                        kb5Var2.getClass();
                        return Boolean.valueOf(kb5Var2.m(PmsKey.sse, false));
                    case 3:
                        kb5 kb5Var3 = (kb5) ((jb5) this.b.y0.getValue());
                        kb5Var3.getClass();
                        return Boolean.valueOf(kb5Var3.m(PmsKey.grse, false));
                    default:
                        int i7 = this.b.x0.e ? 6 : 8;
                        b bVar = new b();
                        bVar.setMaxRecycledViews(1, i7);
                        return bVar;
                }
            }
        });
        t0c t0cVar2 = new t0c(grdVarA);
        this.G0 = t0cVar2;
        this.H0 = hrd.a(iw4.a);
        raf rafVar = raf.a;
        grd grdVarA2 = hrd.a(new s21(new bn1(rafVar, hw4.a, null, null, false, null)));
        this.I0 = grdVarA2;
        this.J0 = grdVarA2;
        v11 v11Var = new v11(t0cVar, grdVarA, new c3(this, null, 5), 4);
        vye vyeVar = vye.o;
        qr4 qr4Var = ucd.a;
        this.K0 = ez3.d0(v11Var, this.a, qr4Var, vyeVar);
        Boolean bool = Boolean.FALSE;
        this.L0 = hrd.a(bool);
        this.M0 = hrd.a(bool);
        grd grdVarA3 = hrd.a(yk1.d);
        this.N0 = grdVarA3;
        this.O0 = new t0c(grdVarA3);
        r7e r7eVar = new r7e(new a01(i));
        this.P0 = r7eVar;
        this.Q0 = new l05(0);
        this.R0 = ez3.d0(new uv(t0cVar, 28), this.a, qr4Var, rafVar);
        this.S0 = ez3.O(3, new s16(this) { // from class: ci1
            public final /* synthetic */ aj1 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return Boolean.valueOf(((kb5) ((jb5) this.b.y0.getValue())).r());
                    case 1:
                        kb5 kb5Var = (kb5) ((jb5) this.b.y0.getValue());
                        kb5Var.getClass();
                        return Boolean.valueOf(kb5Var.m(PmsKey.gsse, false));
                    case 2:
                        kb5 kb5Var2 = (kb5) ((jb5) this.b.y0.getValue());
                        kb5Var2.getClass();
                        return Boolean.valueOf(kb5Var2.m(PmsKey.sse, false));
                    case 3:
                        kb5 kb5Var3 = (kb5) ((jb5) this.b.y0.getValue());
                        kb5Var3.getClass();
                        return Boolean.valueOf(kb5Var3.m(PmsKey.grse, false));
                    default:
                        int i7 = this.b.x0.e ? 6 : 8;
                        b bVar = new b();
                        bVar.setMaxRecycledViews(1, i7);
                        return bVar;
                }
            }
        });
        this.T0 = ez3.O(3, new di1(0));
        ez3.N(new ck5(((f5f) r7eVar.getValue()).d, new gi1(2, null), 5), this.a);
        ez3.N(new ck5(yl1Var.j, new hi1(this, null), 5), this.a);
        ez3.N(ez3.r(po1Var.c.e, t0cVar2, new uv(po1Var.e(), i), new bc(po1Var.e(), 8, this), new ii1(this, null)), this.a);
        ez3.N(new ck5(new zi1(po1Var.f(), i6), new ji1(this, null), 5), this.a);
        xs7.E(this.a, ((n3a) ((pae) t97Var3.getValue())).a(), null, new li1(this, null), 2);
        xs7.E(this.a, ((n3a) ((pae) t97Var3.getValue())).a(), null, new ni1(this, null), 2);
        ez3.N(new bc(new pj5[]{po1Var.e(), new uv(t0cVar, 24), new uv(t0cVar2, 25), new uv(t0cVar2, 26), new uv(t0cVar2, 27)}, 21, new ti1(this, null)), this.a);
        ez3.N(new ck5(((py0) po1Var.l).D0, new oi1(this, null), 5), this.a);
    }

    public final boolean q(boolean z) {
        return !(s().g || z) || s().g || s().t;
    }

    public final void r() {
        Object value;
        grd grdVar = this.c.n;
        do {
            value = grdVar.getValue();
        } while (!grdVar.b(value, lm1.a((lm1) value, null, null, null, null, false, null, 119)));
    }

    public final u81 s() {
        return (u81) this.G0.a.getValue();
    }

    public final void t(boolean z) {
        grd grdVar;
        Object value;
        do {
            grdVar = this.L0;
            value = grdVar.getValue();
            ((Boolean) value).getClass();
        } while (!grdVar.b(value, Boolean.valueOf(z)));
    }

    public final boolean u() {
        return ((Boolean) this.C0.getValue()).booleanValue();
    }

    public final void v(le1 le1Var) {
        qja qjaVarD = this.c.d();
        if (le1Var.equals(qjaVarD.a.getId()) || qjaVarD.a.m()) {
            taf.o(this.Q0, new lh1(le1Var));
        }
    }

    public final void w(boolean z, Intent intent) {
        Conversation conversationA;
        po1 po1Var = this.c;
        nnc nncVar = po1Var.h;
        if (!z || !nncVar.c()) {
            if (z && (conversationA = ((bt3) nncVar.a.getValue()).a()) != null && !conversationA.isDestroyed() && intent != null) {
                CameraManager cameraManagerA = po1Var.e.a();
                if (cameraManagerA != null) {
                    cameraManagerA.setCameraEnabled(false);
                }
                po1Var.g.a = intent;
                nncVar.b(true);
            } else if (!z && nncVar.c()) {
                nncVar.b(false);
            }
        }
        iq1 iq1Var = (iq1) this.z0.getValue();
        boolean z2 = ((u81) this.G0.a.getValue()).g;
        iq1Var.getClass();
        iq1.c(iq1Var, "SCREEN_SHARE", null, null, Integer.valueOf(z ? 1 : 0), null, null, z2, 54);
    }

    public final void x(le1 le1Var, Point point) {
        g21 g21VarA = this.Z.a(le1Var, point);
        if (g21VarA == null) {
            return;
        }
        ((iq1) this.z0.getValue()).a(le1Var.a, (LinkedHashMap) g21VarA.c);
        taf.o(this.Q0, new th1(g21VarA));
    }
}
