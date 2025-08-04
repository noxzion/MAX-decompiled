package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zc8 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ cd8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc8(cd8 cd8Var, Looper looper) {
        super(looper);
        this.c = cd8Var;
        this.a = true;
        this.b = true;
    }

    public final void a(boolean z, boolean z2) {
        boolean z3 = false;
        this.a = this.a && z;
        if (this.b && z2) {
            z3 = true;
        }
        this.b = z3;
        if (hasMessages(1)) {
            return;
        }
        sendEmptyMessage(1);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        ic8 ic8Var;
        int i;
        ws6 ws6Var;
        int i2;
        if (message.what != 1) {
            throw new IllegalStateException("Invalid message what=" + message.what);
        }
        cd8 cd8Var = this.c;
        fza fzaVarN = cd8Var.r.n(cd8Var.s.c0(), cd8Var.s.K(), cd8Var.r.k);
        cd8Var.r = fzaVarN;
        boolean z = this.a;
        boolean z2 = this.b;
        me8 me8Var = cd8Var.g;
        fza fzaVarG0 = me8Var.G0(fzaVarN);
        nxc nxcVar = me8Var.e;
        ws6 ws6VarT = nxcVar.t();
        int i3 = 0;
        while (i3 < ws6VarT.size()) {
            ic8 ic8Var2 = (ic8) ws6VarT.get(i3);
            try {
                k96 k96VarB = nxcVar.B(ic8Var2);
                if (k96VarB != null) {
                    i2 = k96VarB.i();
                } else {
                    if (!(me8Var.e.J(ic8Var2) || cd8Var.h.e.J(ic8Var2))) {
                        break;
                    } else {
                        i2 = 0;
                    }
                }
                eya eyaVarS = am7.s(nxcVar.s(ic8Var2), cd8Var.s.s());
                hc8 hc8Var = ic8Var2.d;
                oyb.l(hc8Var);
                ic8Var = ic8Var2;
                i = i3;
                ws6Var = ws6VarT;
                try {
                    hc8Var.d(i2, fzaVarG0, eyaVarS, z, z2, ic8Var2.c);
                } catch (DeadObjectException unused) {
                    me8Var.e.V(ic8Var);
                    i3 = i + 1;
                    ws6VarT = ws6Var;
                } catch (RemoteException e) {
                    e = e;
                    ez3.k0("Exception in " + ic8Var.toString(), e);
                    i3 = i + 1;
                    ws6VarT = ws6Var;
                }
            } catch (DeadObjectException unused2) {
                ic8Var = ic8Var2;
                i = i3;
                ws6Var = ws6VarT;
            } catch (RemoteException e2) {
                e = e2;
                ic8Var = ic8Var2;
                i = i3;
                ws6Var = ws6VarT;
            }
            i3 = i + 1;
            ws6VarT = ws6Var;
        }
        this.a = true;
        this.b = true;
    }
}
