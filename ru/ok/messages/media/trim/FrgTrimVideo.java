package ru.ok.messages.media.trim;

import android.content.res.Configuration;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a;
import defpackage.al7;
import defpackage.de9;
import defpackage.ge9;
import defpackage.jf9;
import defpackage.k93;
import defpackage.mn;
import defpackage.o2a;
import defpackage.r98;
import defpackage.tic;
import defpackage.udd;
import ru.ok.messages.views.fragments.base.FrgBase;

/* loaded from: classes2.dex */
public class FrgTrimVideo extends FrgBase {
    public MediaMetadataRetriever F1;
    public de9 G1;
    public Uri H1;

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void I0() {
        super.I0();
        de9 de9Var = this.G1;
        if (de9Var != null) {
            de9Var.pause();
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void M0(Bundle bundle) {
        super.M0(bundle);
        de9 de9Var = this.G1;
        if (de9Var != null) {
            bundle.putLong("ru.ok.tamtam.extra.POINTER_POSITION", de9Var.y0);
            bundle.putLong("ru.ok.tamtam.extra.START_POSITION", de9Var.w0);
            bundle.putLong("ru.ok.tamtam.extra.END_POSITION", de9Var.x0);
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final String g1() {
        return "TRIM_VIDEO";
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final boolean o1() {
        s1();
        return false;
    }

    @Override // androidx.fragment.app.a, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.W0 = true;
        de9 de9Var = this.G1;
        ((jf9) ((ge9) de9Var.b)).A(de9Var.y0, de9Var.w0, de9Var.x0, de9Var.Z);
    }

    public final void s1() {
        MediaMetadataRetriever mediaMetadataRetriever = this.F1;
        if (mediaMetadataRetriever != null) {
            try {
                mediaMetadataRetriever.release();
            } catch (Throwable th) {
                udd.s("ru.ok.messages.media.trim.FrgTrimVideo", "fail to release", th);
            }
            this.F1 = null;
        }
        de9 de9Var = this.G1;
        if (de9Var != null) {
            ((jf9) ((ge9) de9Var.b)).x0.b();
            al7 al7Var = (al7) de9Var.Y;
            if (al7Var.g == de9Var) {
                al7Var.t();
                al7Var.e = null;
                al7Var.q(null);
                al7Var.g = null;
            }
            tic.b(de9Var.B0);
            de9Var.B0 = null;
            tic.b(de9Var.A0);
            de9Var.A0 = null;
            this.G1 = null;
        }
    }

    @Override // androidx.fragment.app.a
    public final View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.H1 = (Uri) this.Z.getParcelable("ru.ok.tamtam.extra.VIDEO_URI");
        ((ActTrimVideo) c0()).g0(null);
        jf9 jf9Var = new jf9(layoutInflater.getContext(), viewGroup, this, new mn((a) this), this, ((o2a) ((k93) this.t1.b)).c());
        de9 de9Var = new de9(jf9Var, this, ((o2a) ((k93) this.t1.b)).b(), this.H1.toString(), ((r98) c0()).b(), this.Z.getLong("ru.ok.tamtam.extra.START_POSITION", 0L), this.Z.getLong("ru.ok.tamtam.extra.END_POSITION", 0L), this.Z.getBoolean("ru.ok.tamtam.extra.MUTE"));
        this.G1 = de9Var;
        if (bundle != null) {
            de9Var.y0 = bundle.getLong("ru.ok.tamtam.extra.POINTER_POSITION");
            de9Var.w0 = bundle.getLong("ru.ok.tamtam.extra.START_POSITION");
            long j = bundle.getLong("ru.ok.tamtam.extra.END_POSITION");
            de9Var.x0 = j;
            jf9Var.A(de9Var.y0, de9Var.w0, j, de9Var.Z);
            de9Var.c2();
        }
        return (View) jf9Var.c;
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void z0() {
        super.z0();
        s1();
    }
}
