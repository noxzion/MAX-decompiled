package ru.ok.messages.media.mediabar;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import androidx.fragment.app.b;
import defpackage.at7;
import defpackage.bl7;
import defpackage.cl7;
import defpackage.f16;
import defpackage.hq3;
import defpackage.js;
import defpackage.k93;
import defpackage.kp;
import defpackage.mif;
import defpackage.o2a;
import defpackage.pl7;
import defpackage.pwc;
import defpackage.qk7;
import defpackage.r5;
import defpackage.tk7;
import defpackage.xhc;
import defpackage.y7;
import defpackage.yqb;
import java.lang.reflect.InvocationTargetException;
import ru.ok.messages.views.fragments.FrgSlideOut;

/* loaded from: classes2.dex */
public abstract class FrgLocalMedia extends FrgSlideOut implements pl7 {
    public tk7 G1;
    public boolean H1;
    public cl7 I1;
    public ProgressBar J1;
    public View K1;
    public boolean L1;

    public static Bundle t1(tk7 tk7Var, boolean z, qk7 qk7Var) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("ru.ok.messages.extra.LOCAL_MEDIA", tk7Var);
        bundle.putBoolean("ru.ok.messages.extra.ANIMATED_FRAGMENT", z);
        bundle.putParcelable("ru.ok.messages.extra.OPTIONS", qk7Var);
        return bundle;
    }

    @Override // defpackage.pl7
    public final void C(boolean z) {
        ProgressBar progressBar = this.J1;
        if (progressBar == null || this.K1 == null) {
            this.L1 = z;
            return;
        }
        boolean z2 = !z;
        at7.A(progressBar, z2);
        at7.A(this.K1, z2);
    }

    @Override // ru.ok.messages.views.fragments.FrgSlideOut, defpackage.ojd
    public final boolean D() {
        return !this.H1;
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public void I0() {
        super.I0();
        cl7 cl7Var = this.I1;
        pwc pwcVar = cl7Var.b;
        pwcVar.f.remove(cl7Var);
        pwcVar.g.remove(cl7Var);
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public void L0() {
        super.L0();
        cl7 cl7Var = this.I1;
        pwc pwcVar = cl7Var.b;
        pwcVar.f.add(cl7Var);
        pwcVar.g.add(cl7Var);
    }

    @Override // ru.ok.messages.views.fragments.FrgSlideOut, defpackage.ojd
    public final void N(int i) {
        f16 f16Var = (f16) h1();
        if (f16Var != null) {
            ActLocalMedias actLocalMedias = (ActLocalMedias) f16Var;
            if (!actLocalMedias.c1.y0) {
                pwc pwcVar = actLocalMedias.l0().f;
                pwcVar.a.clear();
                pwcVar.n();
                pwcVar.b.clear();
                if (((kp) pwcVar.h).g.getBoolean("app.send.media.as.collage", true)) {
                    pwcVar.l = 3;
                } else {
                    pwcVar.l = 1;
                }
            }
        }
        if (!this.H1) {
            super.N(i);
            return;
        }
        b bVarC0 = c0();
        bVarC0.getClass();
        y7.a(bVarC0);
    }

    @Override // androidx.fragment.app.a
    public void P0(View view, Bundle bundle) {
        view.setBackgroundColor(-16777216);
        this.J1 = (ProgressBar) view.findViewById(yqb.frg_local_media__progress_bar);
        this.K1 = view.findViewById(yqb.frg_local_media__progress_background);
        js.E(this.J1, hq3.a(e0(), xhc.f));
        at7.A(this.J1, !this.L1);
        at7.A(this.K1, !this.L1);
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final String g1() {
        return null;
    }

    @Override // ru.ok.messages.views.fragments.FrgSlideOut, ru.ok.messages.views.fragments.base.FrgBase
    public final void n1(r5 r5Var) {
        super.n1(r5Var);
        if (!(c0() instanceof f16)) {
            throw new IllegalStateException("Parent activity must implement FrgLocalMedia.Listener interface");
        }
    }

    public void u1() {
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void w0(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.w0(bundle);
        mif mifVarI1 = i1();
        Z0(true);
        if (mifVarI1 != null) {
            mifVarI1.m();
        }
        Bundle bundle2 = this.Z;
        this.G1 = (tk7) bundle2.getParcelable("ru.ok.messages.extra.LOCAL_MEDIA");
        this.H1 = bundle2.getBoolean("ru.ok.messages.extra.ANIMATED_FRAGMENT");
        this.I1 = ((bl7) ((o2a) ((k93) this.t1.b)).getAccessor().c(bl7.class)).a(this, this.G1);
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public void z0() {
        super.z0();
        this.I1.a();
    }
}
