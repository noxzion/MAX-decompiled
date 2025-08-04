package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class hba {
    public final WeakReference a;
    public fca b;
    public final k40 c;
    public final int d;
    public final int e;

    public hba(FrameLayout frameLayout) {
        WeakReference weakReference = new WeakReference(frameLayout);
        this.a = weakReference;
        this.b = fca.Z;
        if (frameLayout != null) {
            this.c = new k40(weakReference);
        }
    }

    public final void a(mge mgeVar) {
        ViewGroup viewGroup;
        Context context;
        fca fcaVar = this.b;
        CharSequence charSequenceA = null;
        if (mgeVar != null && (viewGroup = (ViewGroup) this.a.get()) != null && (context = viewGroup.getContext()) != null) {
            charSequenceA = mgeVar.a(context);
        }
        this.b = fca.a(fcaVar, null, null, charSequenceA, null, null, null, 59);
    }

    public final void b(CharSequence charSequence) {
        this.b = fca.a(this.b, null, null, charSequence, null, null, null, 59);
    }

    public final void c(pba pbaVar) {
        this.b = fca.a(this.b, null, null, null, null, pbaVar, null, 47);
    }

    public final void d(iba ibaVar) {
        k40 k40Var = this.c;
        if (k40Var != null) {
            k40Var.Y = ibaVar;
        }
    }

    public final void e(int i) {
        fca fcaVar = this.b;
        this.b = fca.a(fcaVar, null, null, null, null, pba.a(fcaVar.X, i, 0, 0, 6), null, 47);
    }

    public final void f(zba zbaVar) {
        fca fcaVar = this.b;
        this.b = fca.a(fcaVar, zbaVar, null, null, null, null, zbaVar instanceof yba ? sba.b : fcaVar.Y, 30);
    }

    public final void g(eca ecaVar) {
        this.b = fca.a(this.b, null, null, null, ecaVar, null, null, 55);
    }

    public final void h(mge mgeVar) {
        Context context;
        fca fcaVar = this.b;
        ViewGroup viewGroup = (ViewGroup) this.a.get();
        CharSequence charSequenceA = (viewGroup == null || (context = viewGroup.getContext()) == null) ? null : mgeVar.a(context);
        if (charSequenceA == null) {
            charSequenceA = "";
        }
        this.b = fca.a(fcaVar, null, charSequenceA, null, null, null, null, 61);
    }

    public final void i(CharSequence charSequence) {
        this.b = fca.a(this.b, null, charSequence, null, null, null, null, 61);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.gba j() {
        /*
            r11 = this;
            java.lang.ref.WeakReference r0 = r11.a
            java.lang.Object r0 = r0.get()
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            k40 r0 = r11.c
            if (r0 != 0) goto Lf
            return r1
        Lf:
            fca r2 = r11.b
            pba r3 = r2.X
            int r4 = r3.c
            int r5 = r11.d
            int r4 = r4 + r5
            int r11 = r11.e
            int r5 = r3.b
            int r5 = r5 + r11
            r11 = 0
            r10 = 1
            pba r7 = defpackage.pba.a(r3, r11, r5, r4, r10)
            r5 = 0
            r9 = 47
            r3 = 0
            r4 = 0
            r6 = 0
            r8 = 0
            fca r2 = defpackage.fca.a(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.o = r2
            java.util.concurrent.atomic.AtomicBoolean r3 = defpackage.nba.d
            boolean r4 = r3.compareAndSet(r11, r10)
            if (r4 == 0) goto L92
            mba r4 = defpackage.nba.b
            java.lang.Object r5 = r0.w0
            kba r5 = (defpackage.kba) r5
            if (r4 == 0) goto L4b
            java.lang.ref.WeakReference r4 = r4.b
            java.lang.Object r4 = r4.get()
            boolean r4 = defpackage.hhd.f(r4, r5)
            goto L4c
        L4b:
            r4 = r11
        L4c:
            if (r4 == 0) goto L60
            mba r4 = defpackage.nba.b
            if (r4 == 0) goto L54
            tba r1 = r4.a
        L54:
            qba r4 = defpackage.qba.b
            boolean r1 = defpackage.hhd.f(r1, r4)
            if (r1 == 0) goto L60
            r3.set(r11)
            goto L92
        L60:
            mba r1 = defpackage.nba.b
            if (r1 == 0) goto L6f
            java.lang.ref.WeakReference r1 = r1.b
            java.lang.Object r1 = r1.get()
            boolean r1 = defpackage.hhd.f(r1, r5)
            goto L70
        L6f:
            r1 = r11
        L70:
            if (r1 == 0) goto L7f
            android.os.Handler r1 = defpackage.nba.a
            mba r2 = defpackage.nba.b
            r1.removeCallbacksAndMessages(r2)
            mba r1 = defpackage.nba.b
            defpackage.nba.c(r1)
            goto L8f
        L7f:
            mba r1 = new mba
            tba r2 = r2.Y
            r1.<init>(r5, r2)
            defpackage.nba.c = r1
            mba r1 = defpackage.nba.b
            if (r1 != 0) goto L8f
            defpackage.nba.d()
        L8f:
            r3.set(r11)
        L92:
            gba r11 = new gba
            r11.<init>(r0)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hba.j():gba");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public hba(one.me.sdk.arch.Widget r9) {
        /*
            r8 = this;
            r0 = r9
        L1:
            rr3 r1 = r0.getParentController()
            if (r1 == 0) goto Lc
            rr3 r0 = r0.getParentController()
            goto L1
        Lc:
            android.view.View r0 = r0.getView()
            r1 = 0
            if (r0 == 0) goto L18
            android.view.ViewParent r0 = r0.getParent()
            goto L19
        L18:
            r0 = r1
        L19:
            boolean r2 = r0 instanceof android.view.View
            if (r2 == 0) goto L20
            android.view.View r0 = (android.view.View) r0
            goto L21
        L20:
            r0 = r1
        L21:
            boolean r2 = r0 instanceof android.widget.FrameLayout
            if (r2 == 0) goto L28
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            goto L29
        L28:
            r0 = r1
        L29:
            r8.<init>(r0)
            android.view.View r0 = r9.getView()
            r2 = 0
            if (r0 == 0) goto L3e
            java.lang.Integer r0 = defpackage.ek8.x(r0)
            if (r0 == 0) goto L3e
            int r0 = r0.intValue()
            goto L3f
        L3e:
            r0 = r2
        L3f:
            sy6 r3 = r9.getB()
            int r3 = r3.a
            if (r3 != 0) goto L48
            r3 = r2
        L48:
            r4 = -1
            if (r3 != 0) goto L4d
            r3 = r4
            goto L55
        L4d:
            int[] r5 = defpackage.fba.$EnumSwitchMapping$0
            int r3 = defpackage.hr1.t(r3)
            r3 = r5[r3]
        L55:
            r5 = 2
            r6 = 1
            if (r3 == r6) goto L74
            if (r3 == r5) goto L5d
        L5b:
            r3 = r2
            goto L7e
        L5d:
            android.view.View r3 = r9.getView()
            if (r3 == 0) goto L5b
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            boolean r7 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r7 == 0) goto L6e
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            goto L6f
        L6e:
            r3 = r1
        L6f:
            if (r3 == 0) goto L5b
            int r3 = r3.topMargin
            goto L7e
        L74:
            android.view.View r3 = r9.getView()
            if (r3 == 0) goto L5b
            int r3 = r3.getPaddingTop()
        L7e:
            r8.e = r3
            sy6 r3 = r9.getB()
            up0 r3 = r3.b
            if (r3 == 0) goto L8b
            int r3 = r3.a
            goto L8c
        L8b:
            r3 = r2
        L8c:
            if (r3 != 0) goto L8f
            goto L97
        L8f:
            int[] r4 = defpackage.fba.$EnumSwitchMapping$0
            int r3 = defpackage.hr1.t(r3)
            r4 = r4[r3]
        L97:
            if (r4 == r6) goto Lb3
            if (r4 == r5) goto L9c
            goto Lbd
        L9c:
            android.view.View r9 = r9.getView()
            if (r9 == 0) goto Lbd
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            boolean r0 = r9 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto Lad
            r1 = r9
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
        Lad:
            if (r1 == 0) goto Lb1
            int r2 = r1.bottomMargin
        Lb1:
            r0 = r2
            goto Lbd
        Lb3:
            android.view.View r9 = r9.getView()
            if (r9 == 0) goto Lbd
            int r0 = r9.getPaddingBottom()
        Lbd:
            r8.d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hba.<init>(one.me.sdk.arch.Widget):void");
    }
}
