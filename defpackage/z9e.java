package defpackage;

import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class z9e implements pw5 {
    public final ArrayList X;
    public final c9 b;
    public s86 c;
    public xac o;
    public final ArrayDeque a = new ArrayDeque();
    public boolean Y = false;

    public z9e(c9 c9Var) {
        gt0.i();
        this.b = c9Var;
        this.X = new ArrayList();
    }

    @Override // defpackage.pw5
    public final void a(lr6 lr6Var) {
        pa2.A().execute(new y9e(this, 1));
    }

    public final void b() {
        gt0.i();
        ImageCaptureException imageCaptureException = new ImageCaptureException("Camera is closed.", null);
        ArrayDeque arrayDeque = this.a;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            fb0 fb0Var = (fb0) it.next();
            fb0Var.getClass();
            fb0Var.b.execute(new sbc(fb0Var, 27, imageCaptureException));
        }
        arrayDeque.clear();
        Iterator it2 = new ArrayList(this.X).iterator();
        while (it2.hasNext()) {
            xac xacVar = (xac) it2.next();
            xacVar.getClass();
            gt0.i();
            if (!xacVar.d.b.isDone()) {
                gt0.i();
                xacVar.g = true;
                ch7 ch7Var = xacVar.i;
                Objects.requireNonNull(ch7Var);
                ch7Var.cancel(true);
                xacVar.e.d(imageCaptureException);
                xacVar.f.b(null);
                gt0.i();
                fb0 fb0Var2 = xacVar.a;
                fb0Var2.getClass();
                fb0Var2.b.execute(new sbc(fb0Var2, 27, imageCaptureException));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        fb0 fb0Var;
        int i = 0;
        gt0.i();
        if (this.o == null && !this.Y) {
            s86 s86Var = this.c;
            s86Var.getClass();
            gt0.i();
            if (((j54) s86Var.c).C() == 0 || (fb0Var = (fb0) this.a.poll()) == null) {
                return;
            }
            xac xacVar = new xac(fb0Var, this);
            e07.p(null, !(this.o != null));
            this.o = xacVar;
            gt0.i();
            xacVar.c.b.c(new y9e(this, i), pa2.j());
            this.X.add(xacVar);
            gt0.i();
            xacVar.d.b.c(new sbc(this, 26, xacVar), pa2.j());
            s86 s86Var2 = this.c;
            gt0.i();
            vn1 vn1Var = xacVar.c;
            s86Var2.getClass();
            gt0.i();
            nw1 nw1Var = (nw1) ((cq6) s86Var2.a).d(cq6.o, new nw1(Arrays.asList(new xw1())));
            Objects.requireNonNull(nw1Var);
            int i2 = s86.Y;
            s86.Y = i2 + 1;
            ArrayList arrayList = new ArrayList();
            String strValueOf = String.valueOf(nw1Var.hashCode());
            List<xw1> list = nw1Var.a;
            Objects.requireNonNull(list);
            for (xw1 xw1Var : list) {
                w30 w30Var = new w30();
                pw1 pw1Var = (pw1) s86Var2.b;
                w30Var.c = pw1Var.c;
                w30Var.c(pw1Var.b);
                w30Var.a(fb0Var.i);
                x80 x80Var = (x80) s86Var2.X;
                cs6 cs6Var = x80Var.b;
                Objects.requireNonNull(cs6Var);
                ((HashSet) w30Var.e).add(cs6Var);
                w30Var.a = x80Var.c != null ? 1 : i;
                if (am7.u(x80Var.e)) {
                    if (((ImageCaptureRotationOptionQuirk) wf4.a.j(ImageCaptureRotationOptionQuirk.class)) != null) {
                        z80 z80Var = pw1.i;
                    } else {
                        ((fc9) w30Var.f).j(pw1.i, Integer.valueOf(fb0Var.f));
                    }
                    z80 z80Var2 = pw1.j;
                    hqe.b(fb0Var.d, x80Var.d);
                    ((fc9) w30Var.f).j(z80Var2, Integer.valueOf(fb0Var.g));
                }
                w30Var.c(xw1Var.a.b);
                ((nc9) w30Var.g).a.put(strValueOf, 0);
                ((nc9) w30Var.g).a.put("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i2));
                w30Var.b(x80Var.a);
                arrayList.add(w30Var.d());
                i = 0;
            }
            int i3 = i;
            qe4 qe4Var = new qe4(arrayList, 10, xacVar);
            s4b s4bVar = new s4b(nw1Var, fb0Var.d, fb0Var.f, fb0Var.g, fb0Var.e, xacVar, vn1Var, i2);
            s86 s86Var3 = this.c;
            s86Var3.getClass();
            gt0.i();
            ((x80) s86Var3.X).j.accept(s4bVar);
            gt0.i();
            bq6 bq6Var = (bq6) this.b.b;
            synchronized (bq6Var.q) {
                try {
                    if (bq6Var.q.get() == null) {
                        bq6Var.q.set(Integer.valueOf(bq6Var.H()));
                    }
                } finally {
                }
            }
            bq6 bq6Var2 = (bq6) this.b.b;
            bq6Var2.getClass();
            gt0.i();
            oy1 oy1VarN = ct0.N(bq6Var2.d().i(arrayList, bq6Var2.p, bq6Var2.r), new e3(new sr1(6)), pa2.j());
            ct0.a(oy1VarN, new f2b(this, 10, qe4Var), pa2.A());
            gt0.i();
            e07.p("CaptureRequestFuture can only be set once.", xacVar.i == null ? 1 : i3);
            xacVar.i = oy1VarN;
        }
    }
}
