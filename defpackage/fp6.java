package defpackage;

import androidx.camera.core.ImageCaptureException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public final /* synthetic */ class fp6 implements a2d {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fp6(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.a2d
    public final void a(c2d c2dVar) {
        switch (this.a) {
            case 0:
                kp6 kp6Var = (kp6) this.b;
                if (kp6Var.c() == null) {
                    return;
                }
                gt0.i();
                z1d z1dVar = kp6Var.t;
                if (z1dVar != null) {
                    z1dVar.b();
                    kp6Var.t = null;
                }
                cs6 cs6Var = kp6Var.s;
                if (cs6Var != null) {
                    cs6Var.a();
                    kp6Var.s = null;
                }
                kp6Var.p.c();
                kp6Var.e();
                np6 np6Var = (np6) kp6Var.f;
                va0 va0Var = kp6Var.g;
                va0Var.getClass();
                y1d y1dVarF = kp6Var.F(np6Var, va0Var);
                kp6Var.r = y1dVarF;
                Object[] objArr = {y1dVarF.c()};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                kp6Var.E(Collections.unmodifiableList(arrayList));
                kp6Var.q();
                return;
            case 1:
                bq6 bq6Var = (bq6) this.b;
                if (bq6Var.c() == null) {
                    return;
                }
                z9e z9eVar = bq6Var.x;
                z9eVar.getClass();
                gt0.i();
                z9eVar.Y = true;
                xac xacVar = z9eVar.o;
                if (xacVar != null) {
                    gt0.i();
                    if (!xacVar.d.b.isDone()) {
                        ImageCaptureException imageCaptureException = new ImageCaptureException("The request is aborted silently and retried.", null);
                        gt0.i();
                        xacVar.g = true;
                        ch7 ch7Var = xacVar.i;
                        Objects.requireNonNull(ch7Var);
                        ch7Var.cancel(true);
                        xacVar.e.d(imageCaptureException);
                        xacVar.f.b(null);
                        z9e z9eVar2 = xacVar.b;
                        z9eVar2.getClass();
                        gt0.i();
                        z9eVar2.a.addFirst(xacVar.a);
                        z9eVar2.c();
                    }
                }
                bq6Var.F(true);
                String strE = bq6Var.e();
                cq6 cq6Var = (cq6) bq6Var.f;
                va0 va0Var2 = bq6Var.g;
                va0Var2.getClass();
                y1d y1dVarG = bq6Var.G(strE, cq6Var, va0Var2);
                bq6Var.v = y1dVarG;
                Object[] objArr2 = {y1dVarG.c()};
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = objArr2[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                bq6Var.E(Collections.unmodifiableList(arrayList2));
                bq6Var.q();
                z9e z9eVar3 = bq6Var.x;
                z9eVar3.getClass();
                gt0.i();
                z9eVar3.Y = false;
                z9eVar3.c();
                return;
            case 2:
                s39 s39Var = (s39) this.b;
                s39Var.b = s39Var.c();
                ar1 ar1Var = (ar1) s39Var.e;
                if (ar1Var != null) {
                    lr1 lr1Var = ar1Var.b;
                    lr1Var.getClass();
                    try {
                        if (((Boolean) hwf.f(new ar1(lr1Var, 0)).b.get()).booleanValue()) {
                            s39 s39Var2 = lr1Var.L0;
                            c2d c2dVar2 = (c2d) s39Var2.b;
                            lr1Var.c.execute(new cr1(lr1Var, lr1.w(s39Var2), c2dVar2, (r39) s39Var2.c, null, Collections.singletonList(rye.Y), 0));
                            return;
                        }
                        return;
                    } catch (InterruptedException | ExecutionException e) {
                        throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e);
                    }
                }
                return;
            case 3:
                b3b b3bVar = (b3b) this.b;
                if (b3bVar.c() == null) {
                    return;
                }
                b3bVar.H((c3b) b3bVar.f, b3bVar.g);
                b3bVar.q();
                return;
            case 4:
                Iterator it = ((b2d) this.b).m.iterator();
                while (it.hasNext()) {
                    ((a2d) it.next()).a(c2dVar);
                }
                return;
            default:
                ((h2f) this.b).N();
                return;
        }
    }
}
