package defpackage;

import android.R;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import one.me.calls.ui.ui.indicator.CallIndicatorWidget;
import ru.ok.android.externcalls.sdk.events.destroy.ConversationDestroyedInfo;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndReason;

/* loaded from: classes.dex */
public final class w71 implements qk1 {
    public final t97 A0;
    public final t97 B0;
    public final or3 C0;
    public final t97 X;
    public final t97 Y = ez3.O(3, new a01(12));
    public Activity Z;
    public final so1 a;
    public final g85 b;
    public final qz0 c;
    public final vp1 o;
    public final t97 w0;
    public final t97 x0;
    public Drawable y0;
    public boolean z0;

    public w71(so1 so1Var, g85 g85Var, qz0 qz0Var, vp1 vp1Var, t97 t97Var, t97 t97Var2) {
        this.a = so1Var;
        this.b = g85Var;
        this.c = qz0Var;
        this.o = vp1Var;
        this.X = t97Var2;
        this.w0 = t97Var;
        t97 t97VarO = ez3.O(3, new a01(13));
        this.x0 = t97VarO;
        this.y0 = (ColorDrawable) t97VarO.getValue();
        final int i = 0;
        this.A0 = ez3.O(3, new s16(this) { // from class: q71
            public final /* synthetic */ w71 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new r71(this.b);
                    default:
                        return new s71(this.b);
                }
            }
        });
        final int i2 = 1;
        this.B0 = ez3.O(3, new s16(this) { // from class: q71
            public final /* synthetic */ w71 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new r71(this.b);
                    default:
                        return new s71(this.b);
                }
            }
        });
        this.C0 = new or3(2, this);
    }

    public static sgc c() {
        return o2a.a.o().f().C();
    }

    public static void e(w71 w71Var) {
        w71Var.z0 = false;
        ((v75) w71Var.b).c(50L);
        w71Var.C0.f(false);
    }

    public final boolean b() {
        return ((ep1) this.a).p();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0056 A[PHI: r5
  0x0056: PHI (r5v3 android.app.RemoteAction) = (r5v1 android.app.RemoteAction), (r5v4 android.app.RemoteAction) binds: [B:20:0x0095, B:11:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.app.PictureInPictureParams d() {
        /*
            r9 = this;
            android.app.PictureInPictureParams$Builder r0 = new android.app.PictureInPictureParams$Builder
            r0.<init>()
            lg7 r1 = defpackage.hwf.c()
            qz0 r2 = r9.c
            r3 = r2
            rz0 r3 = (defpackage.rz0) r3
            boolean r3 = r3.d()
            java.lang.Class<h91> r4 = defpackage.h91.class
            r5 = 0
            java.lang.String r6 = "Required value was null."
            if (r3 == 0) goto L5a
            android.app.Activity r9 = r9.Z
            if (r9 == 0) goto L54
            android.app.RemoteAction r5 = new android.app.RemoteAction
            int r3 = defpackage.n1a.e0
            android.graphics.drawable.Icon r3 = android.graphics.drawable.Icon.createWithResource(r9, r3)
            int r7 = defpackage.r1a.i0
            java.lang.String r8 = r9.getString(r7)
            java.lang.String r9 = r9.getString(r7)
            o2a r7 = defpackage.o2a.a
            w4 r7 = r7.getAccessor()
            java.lang.Object r4 = r7.c(r4)
            h91 r4 = (defpackage.h91) r4
            rz0 r2 = (defpackage.rz0) r2
            r2.d()
            android.app.PendingIntent r2 = r4.d()
            if (r2 == 0) goto L4a
            r5.<init>(r3, r8, r9, r2)
            goto L54
        L4a:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r6.toString()
            r9.<init>(r0)
            throw r9
        L54:
            if (r5 == 0) goto L98
        L56:
            r1.add(r5)
            goto L98
        L5a:
            android.app.Activity r9 = r9.Z
            if (r9 == 0) goto L95
            android.app.RemoteAction r5 = new android.app.RemoteAction
            int r3 = defpackage.n1a.f0
            android.graphics.drawable.Icon r3 = android.graphics.drawable.Icon.createWithResource(r9, r3)
            int r7 = defpackage.r1a.h0
            java.lang.String r8 = r9.getString(r7)
            java.lang.String r9 = r9.getString(r7)
            o2a r7 = defpackage.o2a.a
            w4 r7 = r7.getAccessor()
            java.lang.Object r4 = r7.c(r4)
            h91 r4 = (defpackage.h91) r4
            rz0 r2 = (defpackage.rz0) r2
            r2.d()
            android.app.PendingIntent r2 = r4.d()
            if (r2 == 0) goto L8b
            r5.<init>(r3, r8, r9, r2)
            goto L95
        L8b:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r6.toString()
            r9.<init>(r0)
            throw r9
        L95:
            if (r5 == 0) goto L98
            goto L56
        L98:
            lg7 r9 = defpackage.hwf.a(r1)
            android.app.PictureInPictureParams$Builder r9 = r0.setActions(r9)
            java.lang.String r0 = "2:3"
            android.util.Rational r0 = android.util.Rational.parseRational(r0)
            android.app.PictureInPictureParams$Builder r9 = r9.setAspectRatio(r0)
            android.app.PictureInPictureParams r9 = r9.build()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w71.d():android.app.PictureInPictureParams");
    }

    public final void f(boolean z) {
        Activity activity = this.Z;
        if (activity == null) {
            return;
        }
        boolean zB = o2a.a.o().f().B(z);
        udd.q("PipAppController", "try to hide call indicator hasCall=" + b());
        if (zB) {
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
            boolean z2 = false;
            View childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
            if (childAt != null && km4.y0.r(childAt).getName().equals("one.me.sdk.design.OneMeThemeDark")) {
                z2 = true;
            }
            kjd.l(activity, z2);
        }
    }

    public final void g(boolean z) {
        Activity activity = this.Z;
        if (activity == null) {
            return;
        }
        boolean zB = b();
        vgc vgcVar = (vgc) o23.f0(c().e());
        rr3 rr3Var = vgcVar != null ? vgcVar.a : null;
        boolean z2 = !((rr3Var instanceof dk9) || rr3Var == null);
        udd.q("PipAppController", "try to show call indicator hasCall=" + zB + " canShow=" + z2 + ".");
        if (z2 && zB && o2a.a.o().f().b(new CallIndicatorWidget(), z)) {
            kjd.l(activity, true);
        }
        if (zB) {
            return;
        }
        udd.q("PipAppController", "can't show indicator due to call is absent, try to force close indicator.");
        f(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h() {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w71.h():void");
    }

    public final void i(boolean z) {
        Activity activity = this.Z;
        if (activity == null) {
            return;
        }
        if (!z) {
            activity.getWindow().setBackgroundDrawable(this.y0);
        } else {
            this.y0 = activity.getWindow().getDecorView().getBackground();
            activity.getWindow().setBackgroundDrawable((ColorDrawable) this.x0.getValue());
        }
    }

    public final void j() {
        Activity activity = this.Z;
        if (activity == null) {
            return;
        }
        vgc vgcVar = (vgc) o23.f0(c().e());
        boolean z = (vgcVar != null ? vgcVar.a : null) instanceof dk9;
        vgc vgcVar2 = (vgc) o23.f0(c().e());
        Object obj = vgcVar2 != null ? vgcVar2.a : null;
        hoc hocVar = obj instanceof hoc ? (hoc) obj : null;
        boolean z2 = hocVar != null && hocVar.O();
        if (z) {
            kjd.l(activity, true);
            kjd.k(activity, true);
        } else if (!z && !b() && !z2) {
            kjd.l(activity, false);
            kjd.k(activity, false);
        } else if (b()) {
            kjd.l(activity, true);
            kjd.k(activity, false);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onDestroyed(ConversationDestroyedInfo conversationDestroyedInfo) throws Throwable {
        super.onDestroyed(conversationDestroyedInfo);
        this.C0.f(false);
        ConversationEndReason reason = conversationDestroyedInfo.getReason();
        if ((reason instanceof ConversationEndReason.Hangup) || (reason instanceof ConversationEndReason.EndedForAll)) {
            xs7.M(bw4.a, new v71(2, null));
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onParticipantsChanged(List list) {
        Activity activity = this.Z;
        if (activity == null) {
            return;
        }
        if (activity != null ? activity.isInPictureInPictureMode() : false) {
            activity.setPictureInPictureParams(d());
        }
    }
}
