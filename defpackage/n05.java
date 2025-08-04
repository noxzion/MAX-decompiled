package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.PlaybackException;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

/* loaded from: classes.dex */
public final class n05 implements hd {
    public static final NumberFormat o;
    public final tje a = new tje();
    public final qje b = new qje();
    public final long c = SystemClock.elapsedRealtime();

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        o = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public static String a(z50 z50Var) {
        return z50Var.a + "," + z50Var.c + "," + z50Var.b + "," + z50Var.d + "," + z50Var.e + "," + z50Var.f;
    }

    public static String d(long j) {
        if (j == -9223372036854775807L) {
            return "?";
        }
        return o.format(j / 1000.0f);
    }

    @Override // defpackage.hd
    public final void A(gd gdVar, boolean z) {
        f(gdVar, "skipSilenceEnabled", Boolean.toString(z));
    }

    @Override // defpackage.hd
    public final void A0(gd gdVar, spe speVar) {
        a39 a39Var;
        ez3.v("tracks [" + c(gdVar));
        ws6 ws6VarA = speVar.a();
        for (int i = 0; i < ws6VarA.size(); i++) {
            rpe rpeVar = (rpe) ws6VarA.get(i);
            ez3.v("  group [");
            for (int i2 = 0; i2 < rpeVar.a; i2++) {
                String str = rpeVar.g(i2) ? "[X]" : "[ ]";
                ez3.v("    " + str + " Track:" + i2 + ", " + xu5.e(rpeVar.c(i2)) + ", supported=" + oze.z(rpeVar.d(i2)));
            }
            ez3.v("  ]");
        }
        boolean z = false;
        for (int i3 = 0; !z && i3 < ws6VarA.size(); i3++) {
            rpe rpeVar2 = (rpe) ws6VarA.get(i3);
            for (int i4 = 0; !z && i4 < rpeVar2.a; i4++) {
                if (rpeVar2.g(i4) && (a39Var = rpeVar2.c(i4).k) != null && a39Var.d() > 0) {
                    ez3.v("  Metadata [");
                    g(a39Var, "    ");
                    ez3.v("  ]");
                    z = true;
                }
            }
        }
        ez3.v("]");
    }

    @Override // defpackage.hd
    public final void B(gd gdVar, jya jyaVar, jya jyaVar2, int i) {
        String str;
        StringBuilder sb = new StringBuilder("reason=");
        switch (i) {
            case 0:
                str = "AUTO_TRANSITION";
                break;
            case 1:
                str = "SEEK";
                break;
            case 2:
                str = "SEEK_ADJUSTMENT";
                break;
            case 3:
                str = "SKIP";
                break;
            case 4:
                str = "REMOVE";
                break;
            case 5:
                str = "INTERNAL";
                break;
            case 6:
                str = "SILENCE_SKIP";
                break;
            default:
                str = "?";
                break;
        }
        sb.append(str);
        sb.append(", PositionInfo:old [mediaItem=");
        sb.append(jyaVar.b);
        sb.append(", period=");
        sb.append(jyaVar.e);
        sb.append(", pos=");
        sb.append(jyaVar.f);
        int i2 = jyaVar.h;
        if (i2 != -1) {
            sb.append(", contentPos=");
            sb.append(jyaVar.g);
            sb.append(", adGroup=");
            sb.append(i2);
            sb.append(", ad=");
            sb.append(jyaVar.i);
        }
        sb.append("], PositionInfo:new [mediaItem=");
        sb.append(jyaVar2.b);
        sb.append(", period=");
        sb.append(jyaVar2.e);
        sb.append(", pos=");
        sb.append(jyaVar2.f);
        int i3 = jyaVar2.h;
        if (i3 != -1) {
            sb.append(", contentPos=");
            sb.append(jyaVar2.g);
            sb.append(", adGroup=");
            sb.append(i3);
            sb.append(", ad=");
            sb.append(jyaVar2.i);
        }
        sb.append("]");
        f(gdVar, "positionDiscontinuity", sb.toString());
    }

    @Override // defpackage.hd
    public final void B0(gd gdVar, Exception exc) {
        ez3.A(b(gdVar, "internalError", "drmSessionManagerError", exc));
    }

    @Override // defpackage.hd
    public final void C(gd gdVar, wxa wxaVar) {
        f(gdVar, "playbackParameters", wxaVar.toString());
    }

    @Override // defpackage.hd
    public final void C0(gd gdVar, int i) {
        f(gdVar, "playbackSuppressionReason", i != 0 ? i != 1 ? "?" : "TRANSIENT_AUDIO_FOCUS_LOSS" : "NONE");
    }

    @Override // defpackage.hd
    public final void D(gd gdVar, String str) {
        f(gdVar, "audioDecoderInitialized", str);
    }

    @Override // defpackage.hd
    public final void D0(gd gdVar) {
        e(gdVar, "drmKeysRestored");
    }

    @Override // defpackage.hd
    public final void E(gd gdVar, a39 a39Var) {
        ez3.v("metadata [" + c(gdVar));
        g(a39Var, "  ");
        ez3.v("]");
    }

    @Override // defpackage.hd
    public final void E0(gd gdVar, i78 i78Var) {
        f(gdVar, "upstreamDiscarded", xu5.e((xu5) i78Var.g));
    }

    @Override // defpackage.hd
    public final void F(gd gdVar, int i) {
        f(gdVar, "state", i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "ENDED" : "READY" : "BUFFERING" : "IDLE");
    }

    @Override // defpackage.hd
    public final void G(gd gdVar, int i) {
        f(gdVar, "droppedFrames", Integer.toString(i));
    }

    @Override // defpackage.hd
    public final void I(gd gdVar, xu5 xu5Var) {
        f(gdVar, "audioInputFormat", xu5.e(xu5Var));
    }

    @Override // defpackage.hd
    public final void J(gd gdVar, int i, int i2) {
        f(gdVar, "surfaceSize", i + ", " + i2);
    }

    @Override // defpackage.hd
    public final void K(gd gdVar, l24 l24Var) {
        e(gdVar, "videoDisabled");
    }

    @Override // defpackage.hd
    public final void L(gd gdVar, int i) {
        f(gdVar, "repeatMode", i != 0 ? i != 1 ? i != 2 ? "?" : "ALL" : "ONE" : "OFF");
    }

    @Override // defpackage.hd
    public final void M(gd gdVar, int i, long j) {
    }

    @Override // defpackage.hd
    public final void N(gd gdVar, k20 k20Var) {
        f(gdVar, "audioAttributes", k20Var.a + "," + k20Var.b + "," + k20Var.c + "," + k20Var.d);
    }

    @Override // defpackage.hd
    public final void P(gd gdVar, z50 z50Var) {
        f(gdVar, "audioTrackInit", a(z50Var));
    }

    @Override // defpackage.hd
    public final void Q(gd gdVar) {
        e(gdVar, "videoEnabled");
    }

    @Override // defpackage.hd
    public final void R(gd gdVar, i78 i78Var, IOException iOException, boolean z) {
        ez3.A(b(gdVar, "internalError", "loadError", iOException));
    }

    @Override // defpackage.hd
    public final void T(gd gdVar, r8f r8fVar) {
        f(gdVar, "videoSize", r8fVar.a + ", " + r8fVar.b);
    }

    @Override // defpackage.hd
    public final void U(gd gdVar, int i) {
        vje vjeVar = gdVar.b;
        int i2 = vjeVar.i();
        int iP = vjeVar.p();
        StringBuilder sb = new StringBuilder("timeline [");
        sb.append(c(gdVar));
        sb.append(", periodCount=");
        sb.append(i2);
        sb.append(", windowCount=");
        sb.append(iP);
        sb.append(", reason=");
        sb.append(i != 0 ? i != 1 ? "?" : "SOURCE_UPDATE" : "PLAYLIST_CHANGED");
        ez3.v(sb.toString());
        for (int i3 = 0; i3 < Math.min(i2, 3); i3++) {
            qje qjeVar = this.b;
            vjeVar.g(i3, qjeVar, false);
            ez3.v("  period [" + d(oze.h0(qjeVar.d)) + "]");
        }
        if (i2 > 3) {
            ez3.v("  ...");
        }
        for (int i4 = 0; i4 < Math.min(iP, 3); i4++) {
            tje tjeVar = this.a;
            vjeVar.o(i4, tjeVar);
            ez3.v("  window [" + d(oze.h0(tjeVar.m)) + ", seekable=" + tjeVar.h + ", dynamic=" + tjeVar.i + "]");
        }
        if (iP > 3) {
            ez3.v("  ...");
        }
        ez3.v("]");
    }

    @Override // defpackage.hd
    public final void V(gd gdVar, xu5 xu5Var) {
        f(gdVar, "videoInputFormat", xu5.e(xu5Var));
    }

    @Override // defpackage.hd
    public final void W(gd gdVar, i78 i78Var) {
        f(gdVar, "downstreamFormat", xu5.e((xu5) i78Var.g));
    }

    @Override // defpackage.hd
    public final void Z(gd gdVar, int i) {
        StringBuilder sb = new StringBuilder("mediaItem [");
        sb.append(c(gdVar));
        sb.append(", reason=");
        sb.append(i != 0 ? i != 1 ? i != 2 ? i != 3 ? "?" : "PLAYLIST_CHANGED" : "SEEK" : "AUTO" : "REPEAT");
        sb.append("]");
        ez3.v(sb.toString());
    }

    public final String b(gd gdVar, String str, String str2, Throwable th) {
        StringBuilder sbN = me4.n(str, " [");
        sbN.append(c(gdVar));
        String string = sbN.toString();
        if (th instanceof PlaybackException) {
            StringBuilder sbN2 = me4.n(string, ", errorCode=");
            sbN2.append(((PlaybackException) th).b());
            string = sbN2.toString();
        }
        if (str2 != null) {
            string = me4.i(string, ", ", str2);
        }
        String strL = ez3.L(th);
        if (!TextUtils.isEmpty(strL)) {
            StringBuilder sbN3 = me4.n(string, "\n  ");
            sbN3.append(strL.replace("\n", "\n  "));
            sbN3.append('\n');
            string = sbN3.toString();
        }
        return hr1.g(string, "]");
    }

    public final String c(gd gdVar) {
        String string = "window=" + gdVar.c;
        se8 se8Var = gdVar.d;
        if (se8Var != null) {
            StringBuilder sbN = me4.n(string, ", period=");
            sbN.append(gdVar.b.b(se8Var.a));
            string = sbN.toString();
            if (se8Var.b()) {
                StringBuilder sbN2 = me4.n(string, ", adGroup=");
                sbN2.append(se8Var.b);
                StringBuilder sbN3 = me4.n(sbN2.toString(), ", ad=");
                sbN3.append(se8Var.c);
                string = sbN3.toString();
            }
        }
        return "eventTime=" + d(gdVar.a - this.c) + ", mediaPos=" + d(gdVar.e) + ", " + string;
    }

    public final void e(gd gdVar, String str) {
        ez3.v(b(gdVar, str, null, null));
    }

    @Override // defpackage.hd
    public final void e0(gd gdVar, Object obj, long j) {
        f(gdVar, "renderedFirstFrame", String.valueOf(obj));
    }

    public final void f(gd gdVar, String str, String str2) {
        ez3.v(b(gdVar, str, str2, null));
    }

    public final void g(a39 a39Var, String str) {
        for (int i = 0; i < a39Var.a.length; i++) {
            StringBuilder sbL = hr1.l(str);
            sbL.append(a39Var.a[i]);
            ez3.v(sbL.toString());
        }
    }

    @Override // defpackage.hd
    public final void g0(gd gdVar, String str) {
        f(gdVar, "videoDecoderReleased", str);
    }

    @Override // defpackage.hd
    public final void h0(gd gdVar, z50 z50Var) {
        f(gdVar, "audioTrackReleased", a(z50Var));
    }

    @Override // defpackage.hd
    public final void j0(gd gdVar) {
        e(gdVar, "audioEnabled");
    }

    @Override // defpackage.hd
    public final void k0(gd gdVar, int i) {
        f(gdVar, "drmSessionAcquired", "state=" + i);
    }

    @Override // defpackage.hd
    public final void l0(gd gdVar) {
        e(gdVar, "audioDisabled");
    }

    @Override // defpackage.hd
    public final void m0(gd gdVar, PlaybackException playbackException) {
        ez3.A(b(gdVar, "playerFailed", null, playbackException));
    }

    @Override // defpackage.hd
    public final void n0(gd gdVar, float f) {
        f(gdVar, "volume", Float.toString(f));
    }

    @Override // defpackage.hd
    public final void o0(gd gdVar, int i, long j, long j2) {
        ez3.A(b(gdVar, "audioTrackUnderrun", i + ", " + j + ", " + j2, null));
    }

    @Override // defpackage.hd
    public final void r(gd gdVar, boolean z) {
        f(gdVar, "shuffleModeEnabled", Boolean.toString(z));
    }

    @Override // defpackage.hd
    public final void s(gd gdVar) {
        e(gdVar, "drmKeysLoaded");
    }

    @Override // defpackage.hd
    public final void t(gd gdVar, boolean z) {
        f(gdVar, "isPlaying", Boolean.toString(z));
    }

    @Override // defpackage.hd
    public final void v0(gd gdVar) {
        e(gdVar, "drmSessionReleased");
    }

    @Override // defpackage.hd
    public final void w0(gd gdVar, String str) {
        f(gdVar, "videoDecoderInitialized", str);
    }

    @Override // defpackage.hd
    public final void x(gd gdVar) {
        e(gdVar, "drmKeysRemoved");
    }

    @Override // defpackage.hd
    public final void y(gd gdVar, String str) {
        f(gdVar, "audioDecoderReleased", str);
    }

    @Override // defpackage.hd
    public final void y0(gd gdVar, boolean z) {
        f(gdVar, "loading", Boolean.toString(z));
    }

    @Override // defpackage.hd
    public final void z0(gd gdVar, boolean z, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(z);
        sb.append(", ");
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "?" : "END_OF_MEDIA_ITEM" : "REMOTE" : "AUDIO_BECOMING_NOISY" : "AUDIO_FOCUS_LOSS" : "USER_REQUEST");
        f(gdVar, "playWhenReady", sb.toString());
    }
}
