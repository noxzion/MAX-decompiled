package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class n48 implements ServiceConnection {
    public final Bundle a;
    public final /* synthetic */ o48 b;

    public n48(o48 o48Var, Bundle bundle) {
        this.b = o48Var;
        this.a = bundle;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        r38 r38Var = this.b.a;
        Objects.requireNonNull(r38Var);
        r38Var.G(new eq6(6, r38Var));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        o48 o48Var = this.b;
        try {
            try {
                boolean zEquals = o48Var.e.a.getPackageName().equals(componentName.getPackageName());
                r38 r38Var = o48Var.a;
                if (!zEquals) {
                    ez3.A("Expected connection to " + o48Var.e.a.getPackageName() + " but is connected to " + componentName);
                    Objects.requireNonNull(r38Var);
                    r38Var.G(new eq6(6, r38Var));
                    return;
                }
                pn6 pn6VarK = ud8.k(iBinder);
                if (pn6VarK != null) {
                    pn6VarK.f0(o48Var.c, new md3(o48Var.d.getPackageName(), Process.myPid(), this.a).b());
                } else {
                    ez3.A("Service interface is missing.");
                    Objects.requireNonNull(r38Var);
                    r38Var.G(new eq6(6, r38Var));
                }
            } catch (RemoteException unused) {
                ez3.j0("Service " + componentName + " has died prematurely");
                r38 r38Var2 = o48Var.a;
                Objects.requireNonNull(r38Var2);
                r38Var2.G(new eq6(6, r38Var2));
            }
        } catch (Throwable th) {
            r38 r38Var3 = o48Var.a;
            Objects.requireNonNull(r38Var3);
            r38Var3.G(new eq6(6, r38Var3));
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        r38 r38Var = this.b.a;
        Objects.requireNonNull(r38Var);
        r38Var.G(new eq6(6, r38Var));
    }
}
