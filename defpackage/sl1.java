package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.work.WorkRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.webrtc.SessionDescription;

/* loaded from: classes2.dex */
public abstract class sl1 implements qx0, wm1, bc9, iy7 {
    public final ob1 A0;
    public final py7 B0;
    public rl1 C0;
    public boolean E0;
    public ema F0;
    public final onc G0;
    public final axb X;
    public final xwb Y;
    public final sh5 Z;
    public boolean b;
    public Runnable c;
    public final fe1 o;
    public final d w0;
    public final cc9 y0;
    public final pe1 z0;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final ArrayList x0 = new ArrayList();
    public int D0 = 0;

    public sl1(pe1 pe1Var, cc9 cc9Var, fe1 fe1Var, xwb xwbVar, axb axbVar, sh5 sh5Var, d dVar, ob1 ob1Var, py7 py7Var, onc oncVar) {
        d59.e();
        this.o = fe1Var;
        this.Y = xwbVar;
        this.X = axbVar;
        this.Z = sh5Var;
        this.z0 = pe1Var;
        this.y0 = cc9Var;
        this.A0 = ob1Var;
        ob1Var.a.a.add(this);
        ob1Var.l.a.add(this);
        cc9Var.a.add(this);
        this.w0 = dVar;
        this.B0 = py7Var;
        this.G0 = oncVar;
    }

    public static String B(int i) {
        return i == 0 ? "PASSIVE" : "ACTIVE";
    }

    public Map A() {
        return null;
    }

    public void C(jsd jsdVar) {
    }

    public abstract String D();

    public void E(ge1 ge1Var, List list, boolean z, rw0 rw0Var) {
    }

    public void F() {
    }

    public void G() {
    }

    public final boolean H(ane aneVar) {
        return y().equals(aneVar);
    }

    public final boolean I() {
        return this.D0 == 1;
    }

    public final void J() {
        if (this.b) {
            return;
        }
        fe1 fe1Var = this.o;
        fe1Var.b.getClass();
        if (this.c == null) {
            this.c = w();
        }
        Runnable runnable = this.c;
        if (runnable != null) {
            Handler handler = this.a;
            fe1Var.b.getClass();
            handler.postDelayed(runnable, WorkRequest.MIN_BACKOFF_MILLIS);
        }
    }

    public void K(ge1 ge1Var, w2d w2dVar, boolean z, sw0 sw0Var) {
    }

    public void L() {
        d59.e();
        py7 py7Var = this.B0;
        if (py7Var != null) {
            py7Var.d.log("MediaAdaptation", "Releasing media adaptation controller");
            py7Var.a.j.remove(py7Var);
        }
        this.y0.a.remove(this);
        this.A0.a.a.remove(this);
        this.C0 = null;
        Runnable runnable = this.c;
        if (runnable != null) {
            this.a.removeCallbacks(runnable);
        }
    }

    public void M(long j, long j2) {
    }

    public void N(zwb zwbVar) {
    }

    public void O(boolean z) {
    }

    public void P(zrd zrdVar) {
    }

    public void Q(List list) {
        d59.e();
        ArrayList arrayList = this.x0;
        arrayList.clear();
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    public void R(xm1 xm1Var, List list) {
    }

    public final void S(String str) {
        this.Y.log(D(), str);
    }

    public void T(List list) {
    }

    public abstract void U(ema emaVar);

    public final void V(String str) {
        this.Y.log(D(), str);
    }

    public void a(mod modVar) {
    }

    public void j(cc9 cc9Var) {
    }

    @Override // defpackage.qx0
    public void onActiveParticipantUpdated(px0 px0Var) {
    }

    @Override // defpackage.qx0
    public void onActiveParticipantsAdded(lx0 lx0Var) {
    }

    @Override // defpackage.qx0
    public void onActiveParticipantsChanged(mx0 mx0Var) {
    }

    @Override // defpackage.qx0
    public void onActiveParticipantsDeAnonimized(nx0 nx0Var) {
    }

    @Override // defpackage.qx0
    public void onActiveParticipantsRemoved(ox0 ox0Var) {
    }

    @Override // defpackage.iy7
    public final void q(jy7 jy7Var) {
        if (I()) {
            ema emaVar = jy7Var.b;
            if (emaVar == null) {
                emaVar = this.F0;
            }
            U(emaVar);
        }
    }

    public void s() {
    }

    public void t(ge1 ge1Var, SessionDescription sessionDescription) {
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(D());
        sb.append('@');
        boolean z = d59.a;
        sb.append(Integer.toString(System.identityHashCode(this)));
        sb.append('{');
        sb.append(B(this.D0));
        sb.append('}');
        return sb.toString();
    }

    public void u(ke1 ke1Var, boolean z) {
    }

    public final void v(String str) {
        this.Y.log(D(), str);
    }

    public abstract Runnable w();

    public long x() {
        return -1L;
    }

    public abstract ane y();

    public final ke1 z(ge1 ge1Var) {
        if (ge1Var != null) {
            return this.z0.j(ge1Var);
        }
        return null;
    }
}
