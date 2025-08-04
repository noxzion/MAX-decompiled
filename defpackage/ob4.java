package defpackage;

import android.content.Context;
import android.os.Looper;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.accessibility.CaptioningManager;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class ob4 extends jpe {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean J;
    public boolean K;
    public boolean L;
    public final SparseArray M;
    public final SparseBooleanArray N;
    public boolean z;

    public ob4() {
        this.M = new SparseArray();
        this.N = new SparseBooleanArray();
        b();
    }

    @Override // defpackage.jpe
    public final jpe a(int i, int i2) {
        super.a(i, i2);
        return this;
    }

    public final void b() {
        this.z = true;
        this.A = false;
        this.B = true;
        this.C = false;
        this.D = true;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = 0;
        this.J = true;
        this.K = false;
        this.L = true;
    }

    public final jpe c(String[] strArr) {
        ts6 ts6VarI = ws6.i();
        for (String str : strArr) {
            str.getClass();
            ts6VarI.a(mze.E(str));
        }
        this.n = ts6VarI.j();
        return this;
    }

    public final void d(Context context) {
        CaptioningManager captioningManager;
        int i = mze.a;
        if (i >= 19) {
            if ((i >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.t = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.s = ws6.n(i >= 21 ? locale.toLanguageTag() : locale.toString());
                }
            }
        }
    }

    public final void e(int i, voe voeVar, pb4 pb4Var) {
        SparseArray sparseArray = this.M;
        Map map = (Map) sparseArray.get(i);
        if (map == null) {
            map = new HashMap();
            sparseArray.put(i, map);
        }
        if (map.containsKey(voeVar) && mze.a(map.get(voeVar), pb4Var)) {
            return;
        }
        map.put(voeVar, pb4Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(android.content.Context r9) throws java.lang.NumberFormatException {
        /*
            r8 = this;
            int r0 = defpackage.mze.a
            r1 = 0
            r2 = 17
            if (r0 < r2) goto L16
            java.lang.String r3 = "display"
            java.lang.Object r3 = r9.getSystemService(r3)
            android.hardware.display.DisplayManager r3 = (android.hardware.display.DisplayManager) r3
            if (r3 == 0) goto L16
            android.view.Display r3 = r3.getDisplay(r1)
            goto L17
        L16:
            r3 = 0
        L17:
            if (r3 != 0) goto L28
            java.lang.String r3 = "window"
            java.lang.Object r3 = r9.getSystemService(r3)
            android.view.WindowManager r3 = (android.view.WindowManager) r3
            r3.getClass()
            android.view.Display r3 = r3.getDefaultDisplay()
        L28:
            int r4 = r3.getDisplayId()
            if (r4 != 0) goto Laa
            boolean r4 = defpackage.mze.C(r9)
            if (r4 == 0) goto Laa
            r4 = 28
            if (r0 >= r4) goto L3f
            java.lang.String r4 = "sys.display-size"
            java.lang.String r4 = defpackage.mze.z(r4)
            goto L45
        L3f:
            java.lang.String r4 = "vendor.display-size"
            java.lang.String r4 = defpackage.mze.z(r4)
        L45:
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L80
            java.lang.String r5 = r4.trim()     // Catch: java.lang.NumberFormatException -> L71
            java.lang.String r6 = "x"
            r7 = -1
            java.lang.String[] r5 = r5.split(r6, r7)     // Catch: java.lang.NumberFormatException -> L71
            int r6 = r5.length     // Catch: java.lang.NumberFormatException -> L71
            r7 = 2
            if (r6 != r7) goto L71
            r1 = r5[r1]     // Catch: java.lang.NumberFormatException -> L71
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L71
            r6 = 1
            r5 = r5[r6]     // Catch: java.lang.NumberFormatException -> L71
            int r5 = java.lang.Integer.parseInt(r5)     // Catch: java.lang.NumberFormatException -> L71
            if (r1 <= 0) goto L71
            if (r5 <= 0) goto L71
            android.graphics.Point r6 = new android.graphics.Point     // Catch: java.lang.NumberFormatException -> L71
            r6.<init>(r1, r5)     // Catch: java.lang.NumberFormatException -> L71
            goto Lcd
        L71:
            java.lang.String r1 = java.lang.String.valueOf(r4)
            int r4 = r1.length()
            if (r4 == 0) goto L80
            java.lang.String r4 = "Invalid display size: "
            r4.concat(r1)
        L80:
            java.lang.String r1 = "Sony"
            java.lang.String r4 = defpackage.mze.c
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto Laa
            java.lang.String r1 = defpackage.mze.d
            java.lang.String r4 = "BRAVIA"
            boolean r1 = r1.startsWith(r4)
            if (r1 == 0) goto Laa
            android.content.pm.PackageManager r9 = r9.getPackageManager()
            java.lang.String r1 = "com.sony.dtv.hardware.panel.qfhd"
            boolean r9 = r9.hasSystemFeature(r1)
            if (r9 == 0) goto Laa
            android.graphics.Point r6 = new android.graphics.Point
            r9 = 3840(0xf00, float:5.381E-42)
            r0 = 2160(0x870, float:3.027E-42)
            r6.<init>(r9, r0)
            goto Lcd
        Laa:
            android.graphics.Point r6 = new android.graphics.Point
            r6.<init>()
            r9 = 23
            if (r0 < r9) goto Lc4
            android.view.Display$Mode r9 = r3.getMode()
            int r0 = r9.getPhysicalWidth()
            r6.x = r0
            int r9 = r9.getPhysicalHeight()
            r6.y = r9
            goto Lcd
        Lc4:
            if (r0 < r2) goto Lca
            r3.getRealSize(r6)
            goto Lcd
        Lca:
            r3.getSize(r6)
        Lcd:
            int r9 = r6.x
            int r0 = r6.y
            r8.a(r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob4.f(android.content.Context):void");
    }

    public ob4(Context context) throws NumberFormatException {
        d(context);
        f(context);
        this.M = new SparseArray();
        this.N = new SparseBooleanArray();
        b();
    }

    public ob4(mb4 mb4Var) {
        this.a = mb4Var.a;
        this.b = mb4Var.b;
        this.c = mb4Var.c;
        this.d = mb4Var.o;
        this.e = mb4Var.X;
        this.f = mb4Var.Y;
        this.g = mb4Var.Z;
        this.h = mb4Var.w0;
        this.i = mb4Var.x0;
        this.j = mb4Var.y0;
        this.k = mb4Var.z0;
        this.l = mb4Var.A0;
        this.m = mb4Var.B0;
        this.n = mb4Var.C0;
        this.o = mb4Var.D0;
        this.p = mb4Var.E0;
        this.q = mb4Var.F0;
        this.r = mb4Var.G0;
        this.s = mb4Var.H0;
        this.t = mb4Var.I0;
        this.u = mb4Var.J0;
        this.v = mb4Var.K0;
        this.w = mb4Var.L0;
        this.x = mb4Var.M0;
        this.y = mb4Var.N0;
        this.I = mb4Var.O0;
        this.z = mb4Var.P0;
        this.A = mb4Var.Q0;
        this.B = mb4Var.R0;
        this.C = mb4Var.S0;
        this.D = mb4Var.T0;
        this.E = mb4Var.U0;
        this.F = mb4Var.V0;
        this.G = mb4Var.W0;
        this.H = mb4Var.X0;
        this.J = mb4Var.Y0;
        this.K = mb4Var.Z0;
        this.L = mb4Var.a1;
        SparseArray sparseArray = new SparseArray();
        int i = 0;
        while (true) {
            SparseArray sparseArray2 = mb4Var.b1;
            if (i < sparseArray2.size()) {
                sparseArray.put(sparseArray2.keyAt(i), new HashMap((Map) sparseArray2.valueAt(i)));
                i++;
            } else {
                this.M = sparseArray;
                this.N = mb4Var.c1.clone();
                return;
            }
        }
    }
}
