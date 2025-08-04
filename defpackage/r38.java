package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import androidx.media3.common.PlaybackException;
import java.util.List;

/* loaded from: classes.dex */
public final class r38 implements kya {
    public final Handler X;
    public final long Y;
    public boolean Z;
    public final tje a;
    public boolean b;
    public final q38 c;
    public final p38 o;
    public final o38 w0;

    public r38(Context context, m3d m3dVar, Bundle bundle, p38 p38Var, Looper looper, z38 z38Var, mn mnVar) {
        q38 o48Var;
        oyb.h(context, "context must not be null");
        oyb.h(m3dVar, "token must not be null");
        ez3.M("Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + oze.e + "]");
        this.a = new tje();
        this.Y = -9223372036854775807L;
        this.o = p38Var;
        this.X = new Handler(looper);
        this.w0 = z38Var;
        if (m3dVar.a.e()) {
            mnVar.getClass();
            o48Var = new u48(context, this, m3dVar, looper, mnVar);
        } else {
            o48Var = new o48(context, this, m3dVar, bundle, looper);
        }
        this.c = o48Var;
        o48Var.connect();
    }

    @Override // defpackage.kya
    public final long A() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.A();
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.kya
    public final void A0(int i, l68 l68Var) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.A0(i, l68Var);
        } else {
            ez3.j0("The controller is not connected. Ignoring replaceMediaItem().");
        }
    }

    @Override // defpackage.kya
    public final int B() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.B();
        }
        return -1;
    }

    @Override // defpackage.kya
    public final r8f C() {
        K();
        q38 q38Var = this.c;
        return q38Var.isConnected() ? q38Var.C() : r8f.e;
    }

    @Override // defpackage.kya
    public final void C0(l68 l68Var) {
        K();
        oyb.h(l68Var, "mediaItems must not be null");
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.C0(l68Var);
        } else {
            ez3.j0("The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // defpackage.kya
    public final void D() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.D();
        } else {
            ez3.j0("The controller is not connected. Ignoring seekToPreviousMediaItem().");
        }
    }

    @Override // defpackage.kya
    public final void D0() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.D0();
        } else {
            ez3.j0("The controller is not connected. Ignoring increaseDeviceVolume().");
        }
    }

    @Override // defpackage.kya
    public final void E() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.E();
        } else {
            ez3.j0("The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // defpackage.kya
    public final boolean E0() {
        K();
        q38 q38Var = this.c;
        return q38Var.isConnected() && q38Var.E0();
    }

    @Override // defpackage.kya
    public final k20 F() {
        K();
        q38 q38Var = this.c;
        return !q38Var.isConnected() ? k20.g : q38Var.F();
    }

    @Override // defpackage.kya
    public final mpe F0() {
        K();
        q38 q38Var = this.c;
        return !q38Var.isConnected() ? mpe.C : q38Var.F0();
    }

    public final void G(Runnable runnable) {
        oze.W(this.X, runnable);
    }

    @Override // defpackage.kya
    public final long G0() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.G0();
        }
        return 0L;
    }

    @Override // defpackage.kya
    public final void H(int i, boolean z) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.H(i, z);
        } else {
            ez3.j0("The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    @Override // defpackage.kya
    public final void H0(int i, long j, List list) {
        K();
        oyb.h(list, "mediaItems must not be null");
        for (int i2 = 0; i2 < list.size(); i2++) {
            oyb.c("items must not contain null, index=" + i2, list.get(i2) != null);
        }
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.H0(i, j, list);
        } else {
            ez3.j0("The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // defpackage.kya
    public final uf4 I() {
        K();
        q38 q38Var = this.c;
        return !q38Var.isConnected() ? uf4.e : q38Var.I();
    }

    @Override // defpackage.kya
    public final void I0(int i) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.I0(i);
        } else {
            ez3.j0("The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // defpackage.kya
    public final void J() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.J();
        } else {
            ez3.j0("The controller is not connected. Ignoring decreaseDeviceVolume().");
        }
    }

    @Override // defpackage.kya
    public final void J0() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.J0();
        } else {
            ez3.j0("The controller is not connected. Ignoring seekToNext().");
        }
    }

    public final void K() {
        oyb.j("MediaController method is called from a wrong thread. See javadoc of MediaController for details.", Looper.myLooper() == this.X.getLooper());
    }

    @Override // defpackage.kya
    public final void K0() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.K0();
        } else {
            ez3.j0("The controller is not connected. Ignoring seekForward().");
        }
    }

    @Override // defpackage.kya
    public final boolean K1() {
        K();
        vje vjeVarX0 = x0();
        return !vjeVarX0.q() && vjeVarX0.n(p0(), this.a, 0L).a();
    }

    @Override // defpackage.kya
    public final void L(int i, int i2) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.L(i, i2);
        } else {
            ez3.j0("The controller is not connected. Ignoring setDeviceVolume().");
        }
    }

    @Override // defpackage.kya
    public final void L0() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.L0();
        } else {
            ez3.j0("The controller is not connected. Ignoring seekBack().");
        }
    }

    @Override // defpackage.kya
    public final boolean M() {
        K();
        q38 q38Var = this.c;
        return q38Var.isConnected() && q38Var.M();
    }

    @Override // defpackage.kya
    public final void N(int i) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.N(i);
        } else {
            ez3.j0("The controller is not connected. Ignoring increaseDeviceVolume().");
        }
    }

    @Override // defpackage.kya
    public final z78 N0() {
        K();
        q38 q38Var = this.c;
        return q38Var.isConnected() ? q38Var.N0() : z78.J;
    }

    @Override // defpackage.kya
    public final int O() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.O();
        }
        return -1;
    }

    @Override // defpackage.kya
    public final void O0(List list) {
        K();
        oyb.h(list, "mediaItems must not be null");
        for (int i = 0; i < list.size(); i++) {
            oyb.c("items must not contain null, index=" + i, list.get(i) != null);
        }
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.O0(list);
        } else {
            ez3.j0("The controller is not connected. Ignoring setMediaItems().");
        }
    }

    @Override // defpackage.kya
    public final long P0() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.P0();
        }
        return 0L;
    }

    @Override // defpackage.kya
    public final void Q(mpe mpeVar) {
        K();
        q38 q38Var = this.c;
        if (!q38Var.isConnected()) {
            ez3.j0("The controller is not connected. Ignoring setTrackSelectionParameters().");
        }
        q38Var.Q(mpeVar);
    }

    @Override // defpackage.kya
    public final l68 R0() {
        vje vjeVarX0 = x0();
        if (vjeVarX0.q()) {
            return null;
        }
        return vjeVarX0.n(p0(), this.a, 0L).c;
    }

    @Override // defpackage.kya
    public final void S(int i) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.S(i);
        } else {
            ez3.j0("The controller is not connected. Ignoring removeMediaItem().");
        }
    }

    @Override // defpackage.kya
    public final void U(int i, int i2) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.U(i, i2);
        } else {
            ez3.j0("The controller is not connected. Ignoring removeMediaItems().");
        }
    }

    @Override // defpackage.kya
    public final void V() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.V();
        } else {
            ez3.j0("The controller is not connected. Ignoring seekToPrevious().");
        }
    }

    @Override // defpackage.kya
    public final PlaybackException X() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.X();
        }
        return null;
    }

    @Override // defpackage.kya
    public final void Y(boolean z) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.Y(z);
        }
    }

    @Override // defpackage.kya
    public final void Z(int i) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.Z(i);
        } else {
            ez3.j0("The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // defpackage.kya, defpackage.fe9
    public final boolean a() {
        K();
        q38 q38Var = this.c;
        return q38Var.isConnected() && q38Var.a();
    }

    @Override // defpackage.kya
    public final long a0() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.a0();
        }
        return 0L;
    }

    @Override // defpackage.kya
    public final boolean b() {
        K();
        q38 q38Var = this.c;
        return q38Var.isConnected() && q38Var.b();
    }

    @Override // defpackage.kya
    public final long b0() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.b0();
        }
        return 0L;
    }

    @Override // defpackage.kya, defpackage.fe9
    public final long c() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.c();
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.kya
    public final wxa d() {
        K();
        q38 q38Var = this.c;
        return q38Var.isConnected() ? q38Var.d() : wxa.d;
    }

    @Override // defpackage.kya
    public final void d0(int i, List list) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.d0(i, list);
        } else {
            ez3.j0("The controller is not connected. Ignoring addMediaItems().");
        }
    }

    @Override // defpackage.kya
    public final float e() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.e();
        }
        return 1.0f;
    }

    @Override // defpackage.kya
    public final long e0() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.e0();
        }
        return 0L;
    }

    @Override // defpackage.kya
    public final void f(wxa wxaVar) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.f(wxaVar);
        } else {
            ez3.j0("The controller is not connected. Ignoring setPlaybackParameters().");
        }
    }

    @Override // defpackage.kya
    public final void f0() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.f0();
        } else {
            ez3.j0("The controller is not connected. Ignoring seekToNextMediaItem().");
        }
    }

    @Override // defpackage.kya
    public final void g(float f) {
        K();
        oyb.c("volume must be between 0 and 1", f >= 0.0f && f <= 1.0f);
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.g(f);
        } else {
            ez3.j0("The controller is not connected. Ignoring setVolume().");
        }
    }

    @Override // defpackage.kya
    public final void g0(int i) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.g0(i);
        } else {
            ez3.j0("The controller is not connected. Ignoring decreaseDeviceVolume().");
        }
    }

    @Override // defpackage.kya
    public final int getPlaybackState() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.getPlaybackState();
        }
        return 1;
    }

    @Override // defpackage.kya
    public final int getRepeatMode() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.getRepeatMode();
        }
        return 0;
    }

    public final int h() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.T0();
        }
        return -1;
    }

    @Override // defpackage.kya
    public final spe h0() {
        K();
        q38 q38Var = this.c;
        return q38Var.isConnected() ? q38Var.h0() : spe.b;
    }

    public final int i() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.R0();
        }
        return -1;
    }

    public final void j() {
        oyb.k(Looper.myLooper() == this.X.getLooper());
        oyb.k(!this.Z);
        this.Z = true;
        z38 z38Var = (z38) this.w0;
        z38Var.y0 = true;
        r38 r38Var = z38Var.x0;
        if (r38Var != null) {
            z38Var.l(r38Var);
        }
    }

    @Override // defpackage.kya
    public final boolean j0() {
        K();
        q38 q38Var = this.c;
        return q38Var.isConnected() && q38Var.j0();
    }

    @Override // defpackage.kya, defpackage.fe9
    public final long k() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.k();
        }
        return 0L;
    }

    @Override // defpackage.kya
    public final z78 k0() {
        K();
        q38 q38Var = this.c;
        return q38Var.isConnected() ? q38Var.k0() : z78.J;
    }

    @Override // defpackage.kya
    public final int l() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.l();
        }
        return 0;
    }

    @Override // defpackage.kya
    public final vw3 l0() {
        K();
        q38 q38Var = this.c;
        return q38Var.isConnected() ? q38Var.l0() : vw3.c;
    }

    @Override // defpackage.kya
    public final void m(Surface surface) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.m(surface);
        } else {
            ez3.j0("The controller is not connected. Ignoring setVideoSurface().");
        }
    }

    @Override // defpackage.kya
    public final void m0(k20 k20Var, boolean z) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.m0(k20Var, z);
        } else {
            ez3.j0("The controller is not connected. Ignoring setAudioAttributes().");
        }
    }

    @Override // defpackage.kya
    public final boolean n() {
        K();
        q38 q38Var = this.c;
        return q38Var.isConnected() && q38Var.n();
    }

    @Override // defpackage.kya
    public final void n0(z78 z78Var) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.n0(z78Var);
        } else {
            ez3.j0("The controller is not connected. Ignoring setPlaylistMetadata().");
        }
    }

    @Override // defpackage.kya
    public final boolean n1() {
        K();
        vje vjeVarX0 = x0();
        return !vjeVarX0.q() && vjeVarX0.n(p0(), this.a, 0L).h;
    }

    public final void o(nf3 nf3Var) {
        oyb.k(Looper.myLooper() == this.X.getLooper());
        nf3Var.accept(this.o);
    }

    @Override // defpackage.kya
    public final int o0() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.o0();
        }
        return -1;
    }

    @Override // defpackage.kya
    public final long p() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.p();
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.kya
    public final int p0() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.p0();
        }
        return -1;
    }

    @Override // defpackage.kya
    public final void pause() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.pause();
        } else {
            ez3.j0("The controller is not connected. Ignoring pause().");
        }
    }

    @Override // defpackage.kya
    public final void play() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.play();
        } else {
            ez3.j0("The controller is not connected. Ignoring play().");
        }
    }

    @Override // defpackage.kya
    public final void prepare() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.prepare();
        } else {
            ez3.j0("The controller is not connected. Ignoring prepare().");
        }
    }

    @Override // defpackage.kya
    public final long q() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.q();
        }
        return 0L;
    }

    @Override // defpackage.kya
    public final void q0(boolean z) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.q0(z);
        } else {
            ez3.j0("The controller is not connected. Ignoring setDeviceMuted().");
        }
    }

    @Override // defpackage.kya
    public final void r(int i, long j) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.r(i, j);
        } else {
            ez3.j0("The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // defpackage.kya
    public final void r0(hya hyaVar) {
        K();
        oyb.h(hyaVar, "listener must not be null");
        this.c.r0(hyaVar);
    }

    @Override // defpackage.kya
    public final void release() {
        K();
        if (this.b) {
            return;
        }
        ez3.M("Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + oze.e + "] [" + g78.b() + "]");
        this.b = true;
        Handler handler = this.X;
        handler.removeCallbacksAndMessages(null);
        try {
            this.c.release();
        } catch (Exception e) {
            ez3.u(e, "Exception while releasing impl");
        }
        if (this.Z) {
            oyb.k(Looper.myLooper() == handler.getLooper());
            this.o.onDisconnected();
        } else {
            this.Z = true;
            z38 z38Var = (z38) this.w0;
            z38Var.getClass();
            z38Var.m(new SecurityException("Session rejected the connection request."));
        }
    }

    @Override // defpackage.kya
    public final eya s() {
        K();
        q38 q38Var = this.c;
        return !q38Var.isConnected() ? eya.b : q38Var.s();
    }

    @Override // defpackage.kya
    public final void s0(List list, int i, int i2) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.s0(list, i, i2);
        } else {
            ez3.j0("The controller is not connected. Ignoring replaceMediaItems().");
        }
    }

    @Override // defpackage.kya
    public final void seekTo(long j) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.seekTo(j);
        } else {
            ez3.j0("The controller is not connected. Ignoring seekTo().");
        }
    }

    @Override // defpackage.kya
    public final void setPlaybackSpeed(float f) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.setPlaybackSpeed(f);
        } else {
            ez3.j0("The controller is not connected. Ignoring setPlaybackSpeed().");
        }
    }

    @Override // defpackage.kya
    public final void setRepeatMode(int i) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.setRepeatMode(i);
        } else {
            ez3.j0("The controller is not connected. Ignoring setRepeatMode().");
        }
    }

    @Override // defpackage.kya
    public final void stop() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.stop();
        } else {
            ez3.j0("The controller is not connected. Ignoring stop().");
        }
    }

    @Override // defpackage.kya
    public final void t(l68 l68Var, long j) {
        K();
        oyb.h(l68Var, "mediaItems must not be null");
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.t(l68Var, j);
        } else {
            ez3.j0("The controller is not connected. Ignoring setMediaItem().");
        }
    }

    @Override // defpackage.kya
    public final void t0(int i, int i2) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.t0(i, i2);
        } else {
            ez3.j0("The controller is not connected. Ignoring moveMediaItem().");
        }
    }

    @Override // defpackage.kya
    public final boolean t1(int i) {
        return s().a(i);
    }

    @Override // defpackage.kya
    public final boolean u() {
        K();
        q38 q38Var = this.c;
        return q38Var.isConnected() && q38Var.u();
    }

    @Override // defpackage.kya
    public final void u0(int i, int i2, int i3) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.u0(i, i2, i3);
        } else {
            ez3.j0("The controller is not connected. Ignoring moveMediaItems().");
        }
    }

    @Override // defpackage.kya
    public final void v() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.v();
        } else {
            ez3.j0("The controller is not connected. Ignoring clearMediaItems().");
        }
    }

    @Override // defpackage.kya
    public final int v0() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.v0();
        }
        return 0;
    }

    @Override // defpackage.kya
    public final void w(boolean z) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.w(z);
        } else {
            ez3.j0("The controller is not connected. Ignoring setShuffleMode().");
        }
    }

    @Override // defpackage.kya
    public final void w0(List list) {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            q38Var.w0(list);
        } else {
            ez3.j0("The controller is not connected. Ignoring addMediaItems().");
        }
    }

    @Override // defpackage.kya
    public final int x() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.x();
        }
        return 0;
    }

    @Override // defpackage.kya
    public final vje x0() {
        K();
        q38 q38Var = this.c;
        return q38Var.isConnected() ? q38Var.x0() : vje.a;
    }

    @Override // defpackage.kya
    public final long y() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.y();
        }
        return 0L;
    }

    @Override // defpackage.kya
    public final boolean y1() {
        K();
        vje vjeVarX0 = x0();
        return !vjeVarX0.q() && vjeVarX0.n(p0(), this.a, 0L).i;
    }

    @Override // defpackage.kya
    public final void z(hya hyaVar) {
        this.c.z(hyaVar);
    }

    @Override // defpackage.kya
    public final boolean z0() {
        K();
        q38 q38Var = this.c;
        if (q38Var.isConnected()) {
            return q38Var.z0();
        }
        return false;
    }

    @Override // defpackage.kya
    public final Looper z1() {
        return this.X.getLooper();
    }
}
