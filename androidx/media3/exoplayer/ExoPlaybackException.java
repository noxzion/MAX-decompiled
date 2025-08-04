package androidx.media3.exoplayer;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.PlaybackException;
import defpackage.hr1;
import defpackage.oyb;
import defpackage.oze;
import defpackage.se8;
import defpackage.xu5;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes.dex */
public final class ExoPlaybackException extends PlaybackException {
    public static final String F0;
    public static final String G0;
    public static final String H0;
    public static final String I0;
    public static final String J0;
    public static final String K0;
    public final int A0;
    public final xu5 B0;
    public final int C0;
    public final se8 D0;
    public final boolean E0;
    public final int y0;
    public final String z0;

    static {
        int i = oze.a;
        F0 = Integer.toString(MultiFileUploader.MSG_TRY_UPLOAD_NEXT, 36);
        G0 = Integer.toString(1002, 36);
        H0 = Integer.toString(1003, 36);
        I0 = Integer.toString(1004, 36);
        J0 = Integer.toString(1005, 36);
        K0 = Integer.toString(1006, 36);
    }

    public ExoPlaybackException(int i, Throwable th, int i2) {
        this(i, th, i2, null, -1, null, 4, false);
    }

    @Override // androidx.media3.common.PlaybackException
    public final boolean a(PlaybackException playbackException) {
        if (!super.a(playbackException)) {
            return false;
        }
        int i = oze.a;
        ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
        return this.y0 == exoPlaybackException.y0 && oze.a(this.z0, exoPlaybackException.z0) && this.A0 == exoPlaybackException.A0 && oze.a(this.B0, exoPlaybackException.B0) && this.C0 == exoPlaybackException.C0 && oze.a(this.D0, exoPlaybackException.D0) && this.E0 == exoPlaybackException.E0;
    }

    @Override // androidx.media3.common.PlaybackException
    public final Bundle c() {
        Bundle bundleC = super.c();
        bundleC.putInt(F0, this.y0);
        bundleC.putString(G0, this.z0);
        bundleC.putInt(H0, this.A0);
        xu5 xu5Var = this.B0;
        if (xu5Var != null) {
            bundleC.putBundle(I0, xu5Var.d(false));
        }
        bundleC.putInt(J0, this.C0);
        bundleC.putBoolean(K0, this.E0);
        return bundleC;
    }

    public final ExoPlaybackException d(se8 se8Var) {
        String message = getMessage();
        int i = oze.a;
        return new ExoPlaybackException(message, getCause(), this.a, this.y0, this.z0, this.A0, this.B0, this.C0, se8Var, this.b, this.E0);
    }

    public ExoPlaybackException(String str, Throwable th, int i, int i2, String str2, int i3, xu5 xu5Var, int i4, se8 se8Var, long j, boolean z) {
        super(str, th, i, Bundle.EMPTY, j);
        oyb.d(!z || i2 == 1);
        oyb.d(th != null || i2 == 3);
        this.y0 = i2;
        this.z0 = str2;
        this.A0 = i3;
        this.B0 = xu5Var;
        this.C0 = i4;
        this.D0 = se8Var;
        this.E0 = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExoPlaybackException(int i, Throwable th, int i2, String str, int i3, xu5 xu5Var, int i4, boolean z) {
        String str2;
        if (i == 0) {
            str2 = "Source error";
        } else if (i == 1) {
            str2 = str + " error, index=" + i3 + ", format=" + xu5Var + ", format_supported=" + oze.z(i4);
        } else if (i != 3) {
            str2 = "Unexpected runtime error";
        } else {
            str2 = "Remote error";
        }
        this(TextUtils.isEmpty(null) ? str2 : hr1.g(str2, ": null"), th, i2, i, str, i3, xu5Var, i4, null, SystemClock.elapsedRealtime(), z);
    }
}
