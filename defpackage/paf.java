package defpackage;

import android.util.Log;
import android.view.View;

/* loaded from: classes2.dex */
public abstract class paf {
    public static final oaf a = new oaf();
    public static final boolean b = Log.isLoggable("shared.ViewLifecycle", 3);

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.nc7 a(android.view.View r4) {
        /*
            x51 r0 = defpackage.x51.E0
            if (r4 != 0) goto L7
            pw4 r0 = defpackage.pw4.a
            goto L14
        L7:
            ij4 r1 = new ij4
            ke r2 = new ke
            r3 = 6
            r2.<init>(r3, r4)
            r3 = 1
            r1.<init>(r2, r3, r0)
            r0 = r1
        L14:
            x51 r1 = defpackage.x51.F0
            sg5 r0 = defpackage.myc.Q(r0, r1)
            java.lang.Object r0 = defpackage.myc.O(r0)
            nc7 r0 = (defpackage.nc7) r0
            if (r0 != 0) goto L66
            int r0 = defpackage.erb.view_custom_attach_lifecycle_owner
            java.lang.Object r0 = r4.getTag(r0)
            boolean r1 = r0 instanceof defpackage.kc7
            if (r1 == 0) goto L2f
            kc7 r0 = (defpackage.kc7) r0
            goto L30
        L2f:
            r0 = 0
        L30:
            if (r0 == 0) goto L44
            pc7 r1 = r0.a
            if (r1 == 0) goto L44
            ob7 r1 = r1.d
            if (r1 == 0) goto L44
            ob7 r2 = defpackage.ob7.c
            boolean r1 = r1.a(r2)
            r2 = 1
            if (r1 != r2) goto L44
            goto L66
        L44:
            kc7 r0 = new kc7
            r0.<init>()
            pc7 r1 = new pc7
            r1.<init>(r0)
            r0.a = r1
            nb7 r2 = defpackage.nb7.ON_CREATE
            r1.d(r2)
            r4.addOnAttachStateChangeListener(r0)
            boolean r1 = r4.isAttachedToWindow()
            if (r1 == 0) goto L61
            r0.onViewAttachedToWindow(r4)
        L61:
            int r1 = defpackage.erb.view_custom_attach_lifecycle_owner
            r4.setTag(r1, r0)
        L66:
            boolean r4 = defpackage.paf.b
            if (r4 == 0) goto L7a
            pc7 r4 = r0.R()
            oaf r1 = defpackage.paf.a
            r4.f(r1)
            pc7 r4 = r0.R()
            r4.a(r1)
        L7a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.paf.a(android.view.View):nc7");
    }

    public static final ac7 b(View view) {
        return xs7.A(a(view));
    }
}
