package ru.ok.messages.media.trim;

import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import defpackage.al7;
import defpackage.at7;
import defpackage.b;
import defpackage.k93;
import defpackage.kjd;
import defpackage.o2a;
import defpackage.q98;
import defpackage.r5;
import defpackage.r98;
import defpackage.s98;
import defpackage.t98;
import defpackage.udd;
import defpackage.wce;
import defpackage.wf8;
import defpackage.x87;
import defpackage.yqb;
import defpackage.z40;
import defpackage.zrb;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes2.dex */
public class ActTrimVideo extends r5 implements r98 {
    public wf8 Y0;
    public q98 Z0;

    @Override // defpackage.r5
    public final String Z() {
        return null;
    }

    @Override // defpackage.r98
    public final q98 b() {
        if (this.Z0 == null) {
            this.Z0 = ((o2a) ((k93) this.O0.b)).k().m(t98.c, new z40(true, false, false));
        }
        return this.Z0;
    }

    @Override // defpackage.r98
    public final q98 i() {
        udd.s("ru.ok.messages.media.trim.ActTrimVideo", "Trim is only for video", null);
        s98 s98VarK = ((o2a) ((k93) this.O0.b)).k();
        t98 t98Var = t98.a;
        s98VarK.getClass();
        return s98VarK.m(t98Var, new z40(false, false, true));
    }

    @Override // defpackage.im, defpackage.e83, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) throws IllegalAccessException, NoSuchMethodException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onConfigurationChanged(configuration);
        at7.Q(new b(6, this), 300L);
    }

    @Override // defpackage.r5, androidx.fragment.app.b, defpackage.e83, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        this.Z0 = b();
        setContentView(zrb.act_trim_video);
        f0(t().L);
        if (bundle != null) {
            al7 al7Var = (al7) this.Z0;
            al7Var.h = bundle.getFloat(al7Var.b("MediaPlayerController.Volume"));
            al7Var.i = bundle.getBoolean(al7Var.b("MediaPlayerController.Looping"));
            al7Var.j = bundle.getBoolean(al7Var.b("MediaPlayerController.PlayWhenReady"));
            return;
        }
        Uri uri = (Uri) getIntent().getParcelableExtra("ru.ok.tamtam.extra.VIDEO_URI");
        long longExtra = getIntent().getLongExtra("ru.ok.tamtam.extra.START_POSITION", 0L);
        long longExtra2 = getIntent().getLongExtra("ru.ok.tamtam.extra.END_POSITION", -1L);
        boolean booleanExtra = getIntent().getBooleanExtra("ru.ok.tamtam.extra.MUTE", false);
        if (longExtra2 == -1) {
            longExtra2 = x87.U(this, uri);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("ru.ok.tamtam.extra.VIDEO_URI", uri);
        bundle2.putLong("ru.ok.tamtam.extra.START_POSITION", longExtra);
        bundle2.putLong("ru.ok.tamtam.extra.END_POSITION", longExtra2);
        bundle2.putBoolean("ru.ok.tamtam.extra.MUTE", booleanExtra);
        FrgTrimVideo frgTrimVideo = new FrgTrimVideo();
        frgTrimVideo.Y0(bundle2);
        kjd.c(P(), yqb.act_trim_video__container, frgTrimVideo, "ru.ok.messages.media.trim.FrgTrimVideo");
    }

    @Override // defpackage.r5, defpackage.im, androidx.fragment.app.b, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (this.Z0 != null) {
            ((o2a) ((k93) this.O0.b)).k().r(this.Z0);
        }
    }

    @Override // defpackage.r5, androidx.fragment.app.b, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.Z0 != null) {
            ((o2a) ((k93) this.O0.b)).k().n(this.Z0);
        }
    }

    @Override // defpackage.r5, androidx.fragment.app.b, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.Z0 != null) {
            ((o2a) ((k93) this.O0.b)).k().k(this.Z0);
        }
    }

    @Override // defpackage.r5, defpackage.e83, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        q98 q98Var = this.Z0;
        if (q98Var != null) {
            al7 al7Var = (al7) q98Var;
            bundle.putFloat(al7Var.b("MediaPlayerController.Volume"), al7Var.h);
            bundle.putBoolean(al7Var.b("MediaPlayerController.Looping"), al7Var.i);
            bundle.putBoolean(al7Var.b("MediaPlayerController.PlayWhenReady"), al7Var.j);
        }
    }

    @Override // defpackage.r5, defpackage.the
    public final wce t() {
        if (this.Y0 == null) {
            this.Y0 = wf8.e0;
        }
        return this.Y0;
    }
}
