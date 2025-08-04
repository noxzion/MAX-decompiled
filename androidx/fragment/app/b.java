package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.b;
import defpackage.c8;
import defpackage.e83;
import defpackage.fy5;
import defpackage.hx5;
import defpackage.mm;
import defpackage.nb7;
import defpackage.ob7;
import defpackage.pc7;
import defpackage.rf3;
import defpackage.vx5;
import defpackage.w73;
import defpackage.x3a;
import defpackage.x73;

/* loaded from: classes.dex */
public abstract class b extends e83 implements c8 {
    public boolean K0;
    public boolean L0;
    public final x3a I0 = new x3a(13, new hx5(this));
    public final pc7 J0 = new pc7(this);
    public boolean M0 = true;

    public b() {
        ((mm) this.o.o).f("android:support:lifecycle", new w73(1, this));
        final int i = 0;
        w(new rf3(this) { // from class: gx5
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // defpackage.rf3
            public final void accept(Object obj) {
                switch (i) {
                    case 0:
                        this.b.I0.C();
                        break;
                    default:
                        this.b.I0.C();
                        break;
                }
            }
        });
        final int i2 = 1;
        this.z0.add(new rf3(this) { // from class: gx5
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // defpackage.rf3
            public final void accept(Object obj) {
                switch (i2) {
                    case 0:
                        this.b.I0.C();
                        break;
                    default:
                        this.b.I0.C();
                        break;
                }
            }
        });
        z(new x73(this, 1));
    }

    public static boolean T(c cVar) {
        boolean zT = false;
        for (a aVar : cVar.c.f()) {
            if (aVar != null) {
                hx5 hx5Var = aVar.K0;
                if ((hx5Var == null ? null : hx5Var.E0) != null) {
                    zT |= T(aVar.d0());
                }
                fy5 fy5Var = aVar.i1;
                ob7 ob7Var = ob7.o;
                ob7 ob7Var2 = ob7.c;
                if (fy5Var != null) {
                    fy5Var.b();
                    if (fy5Var.X.d.a(ob7Var)) {
                        pc7 pc7Var = aVar.i1.X;
                        pc7Var.c("setCurrentState");
                        pc7Var.e(ob7Var2);
                        zT = true;
                    }
                }
                if (aVar.h1.d.a(ob7Var)) {
                    pc7 pc7Var2 = aVar.h1;
                    pc7Var2.c("setCurrentState");
                    pc7Var2.e(ob7Var2);
                    zT = true;
                }
            }
        }
        return zT;
    }

    public final vx5 P() {
        return ((hx5) this.I0.b).D0;
    }

    public void U() {
        this.J0.d(nb7.ON_RESUME);
        vx5 vx5Var = ((hx5) this.I0.b).D0;
        vx5Var.H = false;
        vx5Var.I = false;
        vx5Var.O.g = false;
        vx5Var.u(7);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dump(java.lang.String r5, java.io.FileDescriptor r6, java.io.PrintWriter r7, java.lang.String[] r8) {
        /*
            r4 = this;
            super.dump(r5, r6, r7, r8)
            r0 = 1
            r1 = 0
            if (r8 == 0) goto L52
            int r2 = r8.length
            if (r2 != 0) goto Lb
            goto L52
        Lb:
            r2 = r8[r1]
            int r3 = r2.hashCode()
            switch(r3) {
                case -645125871: goto L42;
                case 100470631: goto L32;
                case 472614934: goto L29;
                case 1159329357: goto L20;
                case 1455016274: goto L15;
                default: goto L14;
            }
        L14:
            goto L52
        L15:
            java.lang.String r3 = "--autofill"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L1e
            goto L52
        L1e:
            r1 = r0
            goto L52
        L20:
            java.lang.String r3 = "--contentcapture"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L1e
            goto L52
        L29:
            java.lang.String r3 = "--list-dumpables"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L3b
            goto L52
        L32:
            java.lang.String r3 = "--dump-dumpable"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L3b
            goto L52
        L3b:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 33
            if (r2 < r3) goto L52
            goto L1e
        L42:
            java.lang.String r3 = "--translation"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L4b
            goto L52
        L4b:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            if (r2 < r3) goto L52
            goto L1e
        L52:
            r0 = r0 ^ r1
            if (r0 != 0) goto L56
            return
        L56:
            r7.print(r5)
            java.lang.String r0 = "Local FragmentActivity "
            r7.print(r0)
            int r0 = java.lang.System.identityHashCode(r4)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r7.print(r0)
            java.lang.String r0 = " State:"
            r7.println(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r1 = "  "
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.print(r0)
            java.lang.String r1 = "mCreated="
            r7.print(r1)
            boolean r1 = r4.K0
            r7.print(r1)
            java.lang.String r1 = " mResumed="
            r7.print(r1)
            boolean r1 = r4.L0
            r7.print(r1)
            java.lang.String r1 = " mStopped="
            r7.print(r1)
            boolean r1 = r4.M0
            r7.print(r1)
            android.app.Application r1 = r4.getApplication()
            if (r1 == 0) goto Lb2
            androidx.loader.app.b r1 = new androidx.loader.app.b
            bbf r2 = r4.v()
            r1.<init>(r4, r2)
            r1.a(r0, r7)
        Lb2:
            x3a r4 = r4.I0
            java.lang.Object r4 = r4.b
            hx5 r4 = (defpackage.hx5) r4
            vx5 r4 = r4.D0
            r4.w(r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.b.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override // defpackage.e83, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.I0.C();
        super.onActivityResult(i, i2, intent);
    }

    @Override // defpackage.e83, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.J0.d(nb7.ON_CREATE);
        vx5 vx5Var = ((hx5) this.I0.b).D0;
        vx5Var.H = false;
        vx5Var.I = false;
        vx5Var.O.g = false;
        vx5Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((hx5) this.I0.b).D0.f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((hx5) this.I0.b).D0.l();
        this.J0.d(nb7.ON_DESTROY);
    }

    @Override // defpackage.e83, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((hx5) this.I0.b).D0.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.L0 = false;
        ((hx5) this.I0.b).D0.u(5);
        this.J0.d(nb7.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        U();
    }

    @Override // defpackage.e83, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.I0.C();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        x3a x3aVar = this.I0;
        x3aVar.C();
        super.onResume();
        this.L0 = true;
        ((hx5) x3aVar.b).D0.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        x3a x3aVar = this.I0;
        x3aVar.C();
        super.onStart();
        this.M0 = false;
        boolean z = this.K0;
        hx5 hx5Var = (hx5) x3aVar.b;
        if (!z) {
            this.K0 = true;
            vx5 vx5Var = hx5Var.D0;
            vx5Var.H = false;
            vx5Var.I = false;
            vx5Var.O.g = false;
            vx5Var.u(4);
        }
        hx5Var.D0.A(true);
        this.J0.d(nb7.ON_START);
        vx5 vx5Var2 = hx5Var.D0;
        vx5Var2.H = false;
        vx5Var2.I = false;
        vx5Var2.O.g = false;
        vx5Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.I0.C();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.M0 = true;
        while (T(P())) {
        }
        vx5 vx5Var = ((hx5) this.I0.b).D0;
        vx5Var.I = true;
        vx5Var.O.g = true;
        vx5Var.u(4);
        this.J0.d(nb7.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((hx5) this.I0.b).D0.f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }
}
