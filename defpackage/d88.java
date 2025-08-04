package defpackage;

import android.content.Context;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.PlaybackException;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class d88 implements hd {
    public PlaybackException C0;
    public jn D0;
    public jn E0;
    public jn F0;
    public xu5 G0;
    public xu5 H0;
    public xu5 I0;
    public boolean J0;
    public int K0;
    public boolean L0;
    public int M0;
    public int N0;
    public int O0;
    public boolean P0;
    public final Context a;
    public final y94 b;
    public final PlaybackSession c;
    public String x0;
    public PlaybackMetrics.Builder y0;
    public int z0;
    public final tje X = new tje();
    public final qje Y = new qje();
    public final HashMap w0 = new HashMap();
    public final HashMap Z = new HashMap();
    public final long o = SystemClock.elapsedRealtime();
    public int A0 = 0;
    public int B0 = 0;

    public d88(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.c = playbackSession;
        y94 y94Var = new y94();
        this.b = y94Var;
        y94Var.d = this;
    }

    @Override // defpackage.hd
    public final void B(gd gdVar, jya jyaVar, jya jyaVar2, int i) {
        if (i == 1) {
            this.J0 = true;
        }
        this.z0 = i;
    }

    @Override // defpackage.hd
    public final void K(gd gdVar, l24 l24Var) {
        this.M0 += l24Var.h;
        this.N0 += l24Var.f;
    }

    @Override // defpackage.hd
    public final void M(gd gdVar, int i, long j) {
        se8 se8Var = gdVar.d;
        if (se8Var != null) {
            String strC = this.b.c(gdVar.b, se8Var);
            HashMap map = this.w0;
            Long l = (Long) map.get(strC);
            HashMap map2 = this.Z;
            Long l2 = (Long) map2.get(strC);
            map.put(strC, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            map2.put(strC, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    @Override // defpackage.hd
    public final void R(gd gdVar, i78 i78Var, IOException iOException, boolean z) {
        this.K0 = i78Var.a;
    }

    @Override // defpackage.hd
    public final void T(gd gdVar, r8f r8fVar) {
        jn jnVar = this.D0;
        if (jnVar != null) {
            xu5 xu5Var = (xu5) jnVar.c;
            if (xu5Var.u == -1) {
                uu5 uu5VarA = xu5Var.a();
                uu5VarA.s = r8fVar.a;
                uu5VarA.t = r8fVar.b;
                int i = 15;
                this.D0 = new jn(jnVar.b, i, uu5VarA.a(), (String) jnVar.o);
            }
        }
    }

    @Override // defpackage.hd
    public final void W(gd gdVar, i78 i78Var) {
        se8 se8Var = gdVar.d;
        if (se8Var == null) {
            return;
        }
        xu5 xu5Var = (xu5) i78Var.g;
        xu5Var.getClass();
        se8Var.getClass();
        jn jnVar = new jn(i78Var.c, 15, xu5Var, this.b.c(gdVar.b, se8Var));
        int i = i78Var.b;
        if (i != 0) {
            if (i == 1) {
                this.E0 = jnVar;
                return;
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                this.F0 = jnVar;
                return;
            }
        }
        this.D0 = jnVar;
    }

    public final boolean a(jn jnVar) {
        String str;
        if (jnVar != null) {
            String str2 = (String) jnVar.o;
            y94 y94Var = this.b;
            synchronized (y94Var) {
                str = y94Var.f;
            }
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public final void b() {
        PlaybackMetrics.Builder builder = this.y0;
        if (builder != null && this.P0) {
            builder.setAudioUnderrunCount(this.O0);
            this.y0.setVideoFramesDropped(this.M0);
            this.y0.setVideoFramesPlayed(this.N0);
            Long l = (Long) this.Z.get(this.x0);
            this.y0.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.w0.get(this.x0);
            this.y0.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.y0.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            this.c.reportPlaybackMetrics(this.y0.build());
        }
        this.y0 = null;
        this.x0 = null;
        this.O0 = 0;
        this.M0 = 0;
        this.N0 = 0;
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.P0 = false;
    }

    public final void c(vje vjeVar, se8 se8Var) {
        int iB;
        PlaybackMetrics.Builder builder = this.y0;
        if (se8Var == null || (iB = vjeVar.b(se8Var.a)) == -1) {
            return;
        }
        qje qjeVar = this.Y;
        int i = 0;
        vjeVar.g(iB, qjeVar, false);
        int i2 = qjeVar.c;
        tje tjeVar = this.X;
        vjeVar.o(i2, tjeVar);
        a68 a68Var = tjeVar.c.b;
        if (a68Var != null) {
            int iJ = oze.J(a68Var.a, a68Var.b);
            i = iJ != 0 ? iJ != 1 ? iJ != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (tjeVar.m != -9223372036854775807L && !tjeVar.k && !tjeVar.i && !tjeVar.a()) {
            builder.setMediaDurationMillis(oze.h0(tjeVar.m));
        }
        builder.setPlaybackType(tjeVar.a() ? 2 : 1);
        this.P0 = true;
    }

    public final void d(gd gdVar, String str) {
        se8 se8Var = gdVar.d;
        if ((se8Var == null || !se8Var.b()) && str.equals(this.x0)) {
            b();
        }
        this.Z.remove(str);
        this.w0.remove(str);
    }

    public final void e(int i, long j, xu5 xu5Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = c88.i(i).setTimeSinceCreatedMillis(j - this.o);
        if (xu5Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i2 != 1) {
                i3 = 3;
                if (i2 != 2) {
                    i3 = i2 != 3 ? 1 : 4;
                }
            } else {
                i3 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i3);
            String str = xu5Var.m;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = xu5Var.n;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = xu5Var.j;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = xu5Var.i;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = xu5Var.t;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = xu5Var.u;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = xu5Var.B;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = xu5Var.C;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = xu5Var.d;
            if (str4 != null) {
                int i9 = oze.a;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = xu5Var.v;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.P0 = true;
        this.c.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }

    @Override // defpackage.hd
    public final void m0(gd gdVar, PlaybackException playbackException) {
        this.C0 = playbackException;
    }

    /* JADX WARN: Removed duplicated region for block: B:256:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04ca  */
    @Override // defpackage.hd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(defpackage.kya r25, defpackage.b2b r26) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1748
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d88.u(kya, b2b):void");
    }
}
